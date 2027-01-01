package com.example.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.GroceryCategory
import com.example.data.model.GroceryItem
import com.example.ui.components.AddItemOrCategoryBottomSheet
import com.example.ui.components.ConfirmDestructiveDialog
import com.example.ui.components.EditItemDialog
import com.example.ui.components.ItemNoteDialog
import com.example.ui.components.UnitPickerBottomSheet
import com.example.ui.screens.CartScreen
import com.example.ui.screens.CatalogScreen
import com.example.ui.util.ShareHelper
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.MaqadiViewModel
import kotlinx.coroutines.launch

@Composable
fun MaqadiApp(
    viewModel: MaqadiViewModel,
    modifier: Modifier = Modifier
) {
    // Enforce native Arabic Right-to-Left direction regardless of device locale
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        val context = LocalContext.current
        val scope = rememberCoroutineScope()
        val snackbarHostState = remember { SnackbarHostState() }

        // Active modal/dialog states
        var unitPickerItem by remember { mutableStateOf<GroceryItem?>(null) }
        var noteDialogItem by remember { mutableStateOf<GroceryItem?>(null) }
        var editDialogItem by remember { mutableStateOf<GroceryItem?>(null) }
        var deleteDialogItem by remember { mutableStateOf<GroceryItem?>(null) }
        var deleteDialogCategory by remember { mutableStateOf<GroceryCategory?>(null) }
        var showAddSheet by remember { mutableStateOf(false) }
        var addSheetPrefillName by remember { mutableStateOf("") }
        var showClearCartConfirm by remember { mutableStateOf(false) }

        val chooserTitle = stringResource(R.string.share_chooser_title)
        val copiedMessage = stringResource(R.string.copied_snackbar)
        val whatsappFallbackMsg = stringResource(R.string.whatsapp_not_found)
        val appNameLabel = stringResource(R.string.app_name)
        val cartClearedMsg = stringResource(R.string.cart_cleared_snackbar)
        val itemUpdatedMsg = stringResource(R.string.item_updated_snackbar)
        val itemDeletedMsg = stringResource(R.string.item_deleted_snackbar)

        fun showToastSnackbar(message: String) {
            scope.launch {
                snackbarHostState.currentSnackbarData?.dismiss()
                snackbarHostState.showSnackbar(
                    message = message,
                    duration = SnackbarDuration.Short
                )
            }
        }

        val handleShareSystem = {
            ShareHelper.shareViaSystemSheet(
                context = context,
                text = uiState.formattedShareMessage,
                chooserTitle = chooserTitle
            )
        }

        val handleShareWhatsApp = {
            ShareHelper.shareDirectlyToWhatsApp(
                context = context,
                text = uiState.formattedShareMessage,
                chooserTitle = chooserTitle,
                onWhatsAppNotInstalled = { showToastSnackbar(whatsappFallbackMsg) }
            )
        }

        val handleCopyText = {
            ShareHelper.copyToClipboard(
                context = context,
                label = appNameLabel,
                text = uiState.formattedShareMessage
            )
            showToastSnackbar(copiedMessage)
        }

        Box(modifier = modifier.fillMaxSize()) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val isExpandedLayout = maxWidth >= 840.dp

                if (isExpandedLayout) {
                    // Canonical Two-Pane Layout for Tablets & Foldables
                    Row(modifier = Modifier.fillMaxSize()) {
                        CatalogScreen(
                            uiState = uiState,
                            showFloatingCartBar = false,
                            onSearchQueryChange = viewModel::updateSearchQuery,
                            onCategorySelected = viewModel::selectCategory,
                            onIncrementItem = viewModel::incrementQuantity,
                            onDecrementItem = viewModel::decrementQuantity,
                            onOpenUnitPicker = { unitPickerItem = it },
                            onOpenNoteDialog = { noteDialogItem = it },
                            onOpenEditDialog = { editDialogItem = it },
                            onRequestDeleteItem = { deleteDialogItem = it },
                            onRequestDeleteCategory = { deleteDialogCategory = it },
                            onOpenAddSheet = { prefill ->
                                addSheetPrefillName = prefill
                                showAddSheet = true
                            },
                            onOpenCart = viewModel::openCart,
                            modifier = Modifier
                                .weight(1.35f)
                                .fillMaxHeight()
                        )

                        VerticalDivider(
                            modifier = Modifier
                                .fillMaxHeight()
                                .width(1.dp),
                            color = MaterialTheme.colorScheme.outlineVariant
                        )

                        CartScreen(
                            uiState = uiState,
                            showBackButton = false,
                            onBack = viewModel::openCatalog,
                            onIncrementItem = viewModel::incrementQuantity,
                            onDecrementItem = viewModel::decrementQuantity,
                            onOpenUnitPicker = { unitPickerItem = it },
                            onOpenNoteDialog = { noteDialogItem = it },
                            onRemoveFromCart = viewModel::removeFromCart,
                            onRequestClearCart = { showClearCartConfirm = true },
                            onToggleGroupedShare = viewModel::setShareGroupedByCategory,
                            onShareSystem = handleShareSystem,
                            onShareWhatsApp = handleShareWhatsApp,
                            onCopyText = handleCopyText,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        )
                    }
                } else {
                    // Mobile-First Single-Pane Layout with Smooth Screen Transition
                    AnimatedContent(
                        targetState = uiState.currentScreen,
                        transitionSpec = {
                            if (targetState == AppScreen.CART) {
                                (slideInHorizontally { -it / 3 } + fadeIn()) togetherWith
                                    (slideOutHorizontally { it / 3 } + fadeOut())
                            } else {
                                (slideInHorizontally { it / 3 } + fadeIn()) togetherWith
                                    (slideOutHorizontally { -it / 3 } + fadeOut())
                            }
                        },
                        label = "screenTransition"
                    ) { screen ->
                        when (screen) {
                            AppScreen.CATALOG -> {
                                CatalogScreen(
                                    uiState = uiState,
                                    showFloatingCartBar = true,
                                    onSearchQueryChange = viewModel::updateSearchQuery,
                                    onCategorySelected = viewModel::selectCategory,
                                    onIncrementItem = viewModel::incrementQuantity,
                                    onDecrementItem = viewModel::decrementQuantity,
                                    onOpenUnitPicker = { unitPickerItem = it },
                                    onOpenNoteDialog = { noteDialogItem = it },
                                    onOpenEditDialog = { editDialogItem = it },
                                    onRequestDeleteItem = { deleteDialogItem = it },
                                    onRequestDeleteCategory = { deleteDialogCategory = it },
                                    onOpenAddSheet = { prefill ->
                                        addSheetPrefillName = prefill
                                        showAddSheet = true
                                    },
                                    onOpenCart = viewModel::openCart
                                )
                            }

                            AppScreen.CART -> {
                                CartScreen(
                                    uiState = uiState,
                                    showBackButton = true,
                                    onBack = viewModel::openCatalog,
                                    onIncrementItem = viewModel::incrementQuantity,
                                    onDecrementItem = viewModel::decrementQuantity,
                                    onOpenUnitPicker = { unitPickerItem = it },
                                    onOpenNoteDialog = { noteDialogItem = it },
                                    onRemoveFromCart = viewModel::removeFromCart,
                                    onRequestClearCart = { showClearCartConfirm = true },
                                    onToggleGroupedShare = viewModel::setShareGroupedByCategory,
                                    onShareSystem = handleShareSystem,
                                    onShareWhatsApp = handleShareWhatsApp,
                                    onCopyText = handleCopyText
                                )
                            }
                        }
                    }
                }
            }

            // Snackbar Host positioned above navigation bar
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 16.dp)
            ) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = MaterialTheme.colorScheme.inverseSurface,
                    contentColor = MaterialTheme.colorScheme.inverseOnSurface
                )
            }
        }

        // Unit Picker Bottom Sheet
        unitPickerItem?.let { item ->
            UnitPickerBottomSheet(
                item = item,
                onSelectUnit = { newUnit -> viewModel.updateUnit(item, newUnit) },
                onDismiss = { unitPickerItem = null }
            )
        }

        // Quick Note Dialog
        noteDialogItem?.let { item ->
            ItemNoteDialog(
                item = item,
                onSaveNote = { newNote -> viewModel.updateNote(item, newNote) },
                onDismiss = { noteDialogItem = null }
            )
        }

        // Add Item / Category Bottom Sheet
        if (showAddSheet) {
            AddItemOrCategoryBottomSheet(
                categories = uiState.categories,
                defaultCategoryId = uiState.selectedCategoryId,
                initialItemName = addSheetPrefillName,
                onAddItem = { catId, name, unit, iconEmoji, initialQty ->
                    viewModel.addItem(catId, name, unit, iconEmoji, initialQty)
                    if (addSheetPrefillName.isNotBlank()) {
                        viewModel.updateSearchQuery("")
                    }
                    showToastSnackbar(context.getString(R.string.item_added_snackbar, name))
                },
                onAddCategory = { name, emoji ->
                    viewModel.addCategory(name, emoji)
                    showToastSnackbar(context.getString(R.string.category_added_snackbar, name))
                },
                onDismiss = {
                    showAddSheet = false
                    addSheetPrefillName = ""
                }
            )
        }

        // Edit Item Dialog
        editDialogItem?.let { item ->
            EditItemDialog(
                item = item,
                categories = uiState.categories,
                onConfirmEdit = { newName, newCategoryId, newUnit, newIconEmoji ->
                    viewModel.editItem(item, newName, newCategoryId, newUnit, newIconEmoji)
                    showToastSnackbar(itemUpdatedMsg)
                },
                onDismiss = { editDialogItem = null }
            )
        }

        // Delete Item Confirmation Dialog
        deleteDialogItem?.let { item ->
            ConfirmDestructiveDialog(
                title = stringResource(R.string.delete_item_title),
                message = stringResource(R.string.delete_item_confirm, item.name),
                confirmText = stringResource(R.string.delete_action),
                onConfirm = {
                    viewModel.deleteItem(item)
                    showToastSnackbar(itemDeletedMsg)
                },
                onDismiss = { deleteDialogItem = null }
            )
        }

        // Delete Custom Category Confirmation Dialog
        deleteDialogCategory?.let { category ->
            ConfirmDestructiveDialog(
                title = stringResource(R.string.delete_category_title),
                message = stringResource(R.string.delete_category_confirm, category.name),
                confirmText = stringResource(R.string.delete_action),
                onConfirm = { viewModel.deleteCategory(category) },
                onDismiss = { deleteDialogCategory = null }
            )
        }

        // Clear Cart Confirmation Dialog
        if (showClearCartConfirm) {
            ConfirmDestructiveDialog(
                title = stringResource(R.string.clear_cart_title),
                message = stringResource(R.string.clear_cart_confirm),
                confirmText = stringResource(R.string.clear_cart_button),
                onConfirm = {
                    viewModel.clearCart()
                    showToastSnackbar(cartClearedMsg)
                },
                onDismiss = { showClearCartConfirm = false }
            )
        }
    }
}
