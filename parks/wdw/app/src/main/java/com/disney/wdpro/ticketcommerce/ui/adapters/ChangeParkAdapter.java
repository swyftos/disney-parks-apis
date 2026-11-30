package com.disney.wdpro.ticketcommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.commercecheckout.ui.model.DivideLineItem;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ModificationTotalDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NoMarginDividingLineDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantDetailsTitleItem;
import com.disney.wdpro.ticketcommerce.ui.model.NoAgeGroupAddonItem;
import com.disney.wdpro.ticketcommerce.ui.model.NoMarginDivideLineItem;
import com.disney.wdpro.ticketcommerce.ui.model.ParkAdapterOptions;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ChangeParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeParkAdapter extends BaseCommerceRecyclerViewAdapter implements ParkDelegateAdapter.ParkDelegateListener {
    private final ButtonDelegateAdapter checkOutButtonDelegateAdapter;
    private ButtonItem checkoutButtonItem;
    private final HeaderTitleAndDescriptionDelegateAdapter headerTitleAndDescriptionDelegateAdapter;
    private final AddChangeParkAdapterListener listener;
    private final String loadingMessage;
    private ButtonItem makeMoreChangesButtonItem;
    private final ModificationTotalDelegateAdapter modificationTotalDelegateAdapter;
    private final ButtonDelegateAdapter moreChangesButtonDelegateAdapter;
    private final ParkAdapterOptions parkAdapterOptions = new ParkAdapterOptions(false, false, false);
    private final PricePerCountDelegateAdapter pricePerCountDelegateAdapter;
    private final TicketCommerceResourceProvider ticketCommerceResourceProvider;
    private final x time;
    private VistaLoaderAdapter vistaLoaderAdapter;

    public interface AddChangeParkAdapterListener {
        void onCheckoutButtonSelected();

        void onMakeMoreChangesButtonSelected();

        void onParkSelected(ParkItem parkItem);
    }

    public ChangeParkAdapter(final AddChangeParkAdapterListener addChangeParkAdapterListener, TicketCommerceResourceProvider ticketCommerceResourceProvider, x xVar, String str) {
        this.listener = addChangeParkAdapterListener;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.time = xVar;
        this.loadingMessage = str;
        int i = R.layout.item_cta_checkout_button;
        int i2 = R.id.btn_checkout;
        Objects.requireNonNull(addChangeParkAdapterListener);
        this.checkOutButtonDelegateAdapter = new ButtonDelegateAdapter(i, i2, new ButtonDelegateAdapter.ButtonAdapterListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.h
            @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter.ButtonAdapterListener
            public final void onButtonSelected() {
                addChangeParkAdapterListener.onCheckoutButtonSelected();
            }
        }, TicketCommerceConstants.TIME_TO_REACTIVATE);
        this.moreChangesButtonDelegateAdapter = new ButtonDelegateAdapter(R.layout.item_cta_make_more_changes_button, R.id.btn_make_more_changes, new ButtonDelegateAdapter.ButtonAdapterListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.i
            @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter.ButtonAdapterListener
            public final void onButtonSelected() {
                addChangeParkAdapterListener.onMakeMoreChangesButtonSelected();
            }
        });
        this.pricePerCountDelegateAdapter = new PricePerCountDelegateAdapter();
        this.modificationTotalDelegateAdapter = new ModificationTotalDelegateAdapter();
        this.headerTitleAndDescriptionDelegateAdapter = new HeaderTitleAndDescriptionDelegateAdapter(R.layout.item_selected_ticket_title_and_description);
        initDelegateAdapters();
        initAccessibilityAdapters();
    }

    private void clear() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        notifyDataSetChanged();
    }

    private ButtonItem getCheckOutButtonItem() {
        return (ButtonItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT));
    }

    private void initAccessibilityAdapters() {
        m1 m1Var = new m1();
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = m1Var;
        m1Var.k(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.checkOutButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.moreChangesButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE, this.headerTitleAndDescriptionDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, this.pricePerCountDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM, this.modificationTotalDelegateAdapter);
    }

    private void initDelegateAdapters() {
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1();
        this.vistaLoaderAdapter = new VistaLoaderAdapter(R.layout.item_vista_loader, this.loadingMessage, getClass().getSimpleName());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODS_CHANGE_PARK_DESCRIPTION_ITEM, new TextDelegateAdapter(R.layout.item_generic_text, R.id.textView));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.PARK_ITEM, new ParkDelegateAdapter(this, this.ticketCommerceResourceProvider, this.parkAdapterOptions, this.time));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2, new com.disney.wdpro.commons.adapter.f(R.layout.dividing_line_no_margin));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(11, new NoMarginDividingLineDelegateAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.checkOutButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.moreChangesButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE, this.headerTitleAndDescriptionDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, this.pricePerCountDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM, this.modificationTotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(10, this.vistaLoaderAdapter);
    }

    public void addAddonItems(List<NoAgeGroupAddonItem> list) {
        int size = list.size();
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    public void addChangeParkDescription(TextItem textItem) {
        addViewTypeOnceAndNotify(textItem);
    }

    public void addCheckoutButton(ButtonItem buttonItem) {
        this.checkoutButtonItem = buttonItem;
        addViewTypeOnceAndNotify(buttonItem);
    }

    public void addDividingLine() {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        if (iIndexOf == -1) {
            addViewTypeOnceAndNotify(new DivideLineItem());
        } else {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf, new DivideLineItem());
            notifyItemInserted(iIndexOf);
        }
    }

    public void addImportantDetailsTitle(ImportantDetailsTitleItem importantDetailsTitleItem) {
        addViewTypeOnceAndNotify(importantDetailsTitleItem);
    }

    public void addLearnMoreTitle(ButtonItem buttonItem) {
        addViewTypeOnceAndNotify(buttonItem);
    }

    public void addMakeMoreChangesButton(ButtonItem buttonItem) {
        addViewTypeOnceAndNotify(buttonItem);
    }

    public void addNoMarginDividingLine() {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        if (iIndexOf == -1) {
            addViewTypeOnceAndNotify(new NoMarginDivideLineItem());
        } else {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf, new NoMarginDivideLineItem());
            notifyItemInserted(iIndexOf);
        }
    }

    public void addParkSelection(ChangeParkItem changeParkItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.PARK_ITEM);
        if (changeParkItem == null || indexOf(iIndexOf) != -1) {
            return;
        }
        addViewTypeOnceAndNotify(changeParkItem);
    }

    public void addPrice(TotalModuleItem totalModuleItem) {
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(getCheckOutButtonItem());
        if (iIndexOf != -1) {
            addViewTypeOnceAndNotify(iIndexOf, totalModuleItem);
        }
    }

    public void addSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        headerTitleAndDescriptionItem.setViewType(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        if (iIndexOf == -1) {
            addViewTypeOnceAndNotify(headerTitleAndDescriptionItem);
        } else {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf, headerTitleAndDescriptionItem);
            notifyItemInserted(iIndexOf);
        }
    }

    public void addSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        if (iIndexOf == -1) {
            iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.size();
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(iIndexOf, list);
        notifyItemRangeInserted(iIndexOf, list.size());
    }

    public HeaderTitleAndDescriptionItem getSelectedTicketNameAndValidDateItem() {
        return (HeaderTitleAndDescriptionItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE));
    }

    public TotalModuleItem getTotalModuleItem() {
        return (TotalModuleItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM));
    }

    public void hideLoader() {
        this.vistaLoaderAdapter.stopVistaSpinner();
        clear();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ParkDelegateAdapter.ParkDelegateListener
    public void onParkSelected(ParkItem parkItem, int i) {
        this.listener.onParkSelected(parkItem);
    }

    public void removeDividingLine(int i) {
        int iIndexOf = indexOf(2, i);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }

    public void removeLastDividingLine() {
        int iIndexOfLastItem = indexOfLastItem(2);
        if (iIndexOfLastItem != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOfLastItem);
            notifyItemRemoved(iIndexOfLastItem);
        }
    }

    public void removeNoMarginDividingLine() {
        int iIndexOf = indexOf(11);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }

    public void removePrice() {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }

    public void removeSelectedTicketNameAndValidDate() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }

    public void removeSelectedTicketPricePerCount() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT);
        while (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
            iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT);
        }
    }

    public void showLoader() {
        clear();
        addViewTypeOnceAndNotify(new com.disney.wdpro.commons.adapter.d(10));
    }

    public void updateCheckoutButton(boolean z, String str) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        if (iIndexOf != -1) {
            ButtonItem buttonItem = (ButtonItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
            buttonItem.setText(str);
            buttonItem.setEnable(z);
            notifyItemChanged(iIndexOf);
        }
    }

    public void updateMakeMoreChangesButton(boolean z) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES);
        if (iIndexOf != -1) {
            ButtonItem buttonItem = (ButtonItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
            if (buttonItem.isEnable() != z) {
                buttonItem.setEnable(z);
                notifyItemChanged(iIndexOf);
            }
        }
    }

    public void updatePrice(TotalModuleItem totalModuleItem) {
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(getCheckOutButtonItem());
        if (iIndexOf != -1) {
            int i = iIndexOf - 1;
            ((com.disney.wdpro.commons.adapter.e) this).items.set(i, totalModuleItem);
            notifyItemChanged(i);
        }
    }

    public void updateRecyclerViewType(com.disney.wdpro.commons.adapter.g gVar) {
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(gVar);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }

    public void updateSelectedTicketNameAndValidDate() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }

    public void updateSelectedTicketTitleAndDescription() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }
}
