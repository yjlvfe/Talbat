package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.model.GroceryCategory
import com.example.data.model.GroceryItem

@Database(
    entities = [GroceryCategory::class, GroceryItem::class],
    version = 5,
    exportSchema = false
)
abstract class MaqadiDatabase : RoomDatabase() {
    abstract fun groceryDao(): GroceryDao

    companion object {
        @Volatile
        private var INSTANCE: MaqadiDatabase? = null

        private fun rebuildGroceryItemsTableToV5(db: SupportSQLiteDatabase) {
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS grocery_items_v5 (
                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    categoryId INTEGER NOT NULL,
                    name TEXT NOT NULL,
                    quantity INTEGER NOT NULL DEFAULT 0,
                    unit TEXT NOT NULL DEFAULT '',
                    note TEXT NOT NULL DEFAULT '',
                    sortOrder INTEGER NOT NULL DEFAULT 0,
                    isCustom INTEGER NOT NULL DEFAULT 0,
                    iconEmoji TEXT NOT NULL DEFAULT '🛍️',
                    badgeText TEXT NOT NULL DEFAULT '',
                    artKey TEXT NOT NULL DEFAULT '',
                    FOREIGN KEY(categoryId) REFERENCES categories(id) ON UPDATE NO ACTION ON DELETE CASCADE
                )
                """.trimIndent()
            )
            db.execSQL(
                """
                INSERT INTO grocery_items_v5 (
                    id, categoryId, name, quantity, unit, note, sortOrder, isCustom,
                    iconEmoji, badgeText, artKey
                )
                SELECT
                    id, categoryId, name, quantity, unit, note, sortOrder, isCustom,
                    iconEmoji, badgeText, ''
                FROM grocery_items
                """.trimIndent()
            )
            db.execSQL("DROP TABLE grocery_items")
            db.execSQL("ALTER TABLE grocery_items_v5 RENAME TO grocery_items")
            db.execSQL("CREATE INDEX IF NOT EXISTS index_grocery_items_categoryId ON grocery_items(categoryId)")
        }

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE grocery_items ADD COLUMN iconEmoji TEXT NOT NULL DEFAULT '🛍️'")
                db.execSQL("ALTER TABLE grocery_items ADD COLUMN badgeText TEXT NOT NULL DEFAULT ''")
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE grocery_items ADD COLUMN imageUrl TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE grocery_items ADD COLUMN wikiTitle TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE grocery_items ADD COLUMN commonsFile TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE grocery_items ADD COLUMN photoQuery TEXT NOT NULL DEFAULT ''")
            }
        }

        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                rebuildGroceryItemsTableToV5(db)
            }
        }

        private val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                rebuildGroceryItemsTableToV5(db)
            }
        }

        private val MIGRATION_2_5 = object : Migration(2, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                rebuildGroceryItemsTableToV5(db)
            }
        }

        private val MIGRATION_3_5 = object : Migration(3, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                rebuildGroceryItemsTableToV5(db)
            }
        }

        fun getInstance(context: Context): MaqadiDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    MaqadiDatabase::class.java,
                    "maqadi_grocery_db"
                )
                    .addMigrations(
                        MIGRATION_1_2,
                        MIGRATION_2_3,
                        MIGRATION_3_4,
                        MIGRATION_4_5,
                        MIGRATION_2_5,
                        MIGRATION_3_5
                    )
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
