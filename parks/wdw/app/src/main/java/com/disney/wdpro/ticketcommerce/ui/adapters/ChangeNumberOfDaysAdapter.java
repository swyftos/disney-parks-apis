package com.disney.wdpro.ticketcommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.commercecheckout.ui.model.DivideLineItem;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ModificationTotalDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NoMarginDividingLineDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.NoMarginDivideLineItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.NumberOfDaysItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeNumberOfDaysAdapter extends BaseCommerceRecyclerViewAdapter implements NumberOfDaysDelegateAdapter.NumberOfDaysDelegateListener {
    private ButtonDelegateAdapter checkOutButtonDelegateAdapter;
    private CouchbaseResourceManager couchbaseResourceManager;
    private ChangeNumberOfDaysAdapterListener listener;
    private final String loadingMessage;
    private ModificationTotalDelegateAdapter modificationTotalDelegateAdapter;
    private ButtonDelegateAdapter moreChangesButtonDelegateAdapter;
    private PricePerCountDelegateAdapter pricePerCountDelegateAdapter;
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;
    private VistaLoaderAdapter vistaLoaderAdapter;

    public interface ChangeNumberOfDaysAdapterListener {
        void onCheckoutButtonSelected();

        void onMakeMoreChangesButtonSelected();

        void onNumberOfDaysSelected(DayItem dayItem);
    }

    public ChangeNumberOfDaysAdapter(ChangeNumberOfDaysAdapterListener changeNumberOfDaysAdapterListener, TicketCommerceResourceProvider ticketCommerceResourceProvider, CouchbaseResourceManager couchbaseResourceManager, String str) {
        com.google.common.base.s.t(changeNumberOfDaysAdapterListener, "listener must not be null");
        this.listener = changeNumberOfDaysAdapterListener;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.loadingMessage = str;
        this.modificationTotalDelegateAdapter = new ModificationTotalDelegateAdapter();
        this.pricePerCountDelegateAdapter = new PricePerCountDelegateAdapter();
        this.checkOutButtonDelegateAdapter = new ButtonDelegateAdapter(R.layout.item_cta_checkout_button, R.id.btn_checkout, new ButtonDelegateAdapter.ButtonAdapterListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.f
            @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter.ButtonAdapterListener
            public final void onButtonSelected() {
                this.a.lambda$new$0();
            }
        }, TicketCommerceConstants.TIME_TO_REACTIVATE);
        this.moreChangesButtonDelegateAdapter = new ButtonDelegateAdapter(R.layout.item_cta_make_more_changes_button, R.id.btn_make_more_changes, new ButtonDelegateAdapter.ButtonAdapterListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.g
            @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter.ButtonAdapterListener
            public final void onButtonSelected() {
                this.a.lambda$new$1();
            }
        });
        initDelegateAdapters();
        initAccessibilityDelegates();
    }

    private void initAccessibilityDelegates() {
        m1 m1Var = new m1();
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = m1Var;
        m1Var.k(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM, this.modificationTotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, this.pricePerCountDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.checkOutButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.moreChangesButtonDelegateAdapter);
    }

    private void initDelegateAdapters() {
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1();
        this.vistaLoaderAdapter = new VistaLoaderAdapter(R.layout.item_vista_loader, this.loadingMessage, getClass().getSimpleName());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM, this.modificationTotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODS_CHANGE_NUM_OF_DAYS_DESCRIPTION_ITEM, new TextDelegateAdapter(R.layout.item_generic_text, R.id.textView));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.NUMBER_OF_DAYS_ITEM, new NumberOfDaysDelegateAdapter(this, this.ticketCommerceResourceProvider, this.couchbaseResourceManager, R.dimen.zero_dimen, R.dimen.margin_small));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2, new com.disney.wdpro.commons.adapter.f(R.layout.dividing_line_no_margin));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(11, new NoMarginDividingLineDelegateAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE, new HeaderTitleAndDescriptionDelegateAdapter(R.layout.item_selected_ticket_title_and_description));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, this.pricePerCountDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.checkOutButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(10, this.vistaLoaderAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.moreChangesButtonDelegateAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        this.listener.onCheckoutButtonSelected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        this.listener.onMakeMoreChangesButtonSelected();
    }

    public void addCheckoutButton(ButtonItem buttonItem) {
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

    public void addNumberOfDays(NumberOfDaysItem numberOfDaysItem) {
        addViewTypeOnceAndNotify(numberOfDaysItem);
    }

    public void addNumberOfDaysDescription(TextItem textItem) {
        addViewTypeOnceAndNotify(textItem);
    }

    public void addSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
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

    public void addTotalModule(TotalModuleItem totalModuleItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        if (iIndexOf == -1) {
            addViewTypeOnceAndNotify(totalModuleItem);
        } else {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf, totalModuleItem);
            notifyItemInserted(iIndexOf);
        }
    }

    public void clear() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        notifyDataSetChanged();
    }

    public ButtonItem getCheckOutButtonItem() {
        return (ButtonItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT));
    }

    public TotalModuleItem getModificationsTotalItem() {
        return (TotalModuleItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM));
    }

    public DayItem getSelectedDayItem() {
        int iIndexOf = indexOf(RecyclerViewConstants.NUMBER_OF_DAYS_ITEM);
        if (iIndexOf == -1) {
            return null;
        }
        for (DayItem dayItem : ((NumberOfDaysItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf)).getDayItemList()) {
            if (dayItem.isSelected()) {
                return dayItem;
            }
        }
        return null;
    }

    public void hideLoader() {
        this.vistaLoaderAdapter.stopVistaSpinner();
        clear();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.NumberOfDaysDelegateAdapter.NumberOfDaysDelegateListener
    public void onDaySelected(DayItem dayItem, int i) {
        setSelectedDayItem(dayItem);
        this.listener.onNumberOfDaysSelected(dayItem);
    }

    public void removeCheckoutButton() {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }

    public void removeDividingLine() {
        int iIndexOf = indexOf(2);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }

    public void removeMakeMoreChangesButton() {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }

    public void removeNoMarginDividingLine() {
        int iIndexOf = indexOf(11);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }

    public void removeSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.removeAll(list);
            notifyItemRangeRemoved(iIndexOf, list.size());
        }
    }

    public void removeSelectedTicketValidNameAndDate() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }

    public void removeTotalModule() {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }

    public void setSelectedDayItem(DayItem dayItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.NUMBER_OF_DAYS_ITEM);
        if (iIndexOf != -1) {
            for (DayItem dayItem2 : ((NumberOfDaysItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf)).getDayItemList()) {
                if (dayItem2.isSelected()) {
                    dayItem2.setSelected(false);
                }
                if (dayItem2.equals(dayItem)) {
                    dayItem2.setSelected(true);
                }
            }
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
            ((ButtonItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf)).setEnable(z);
            notifyItemChanged(iIndexOf);
        }
    }

    public void updateRecyclerViewType(com.disney.wdpro.commons.adapter.g gVar) {
        notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(gVar));
    }

    public void updateSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        if (iIndexOf != -1) {
            HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem2 = (HeaderTitleAndDescriptionItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
            headerTitleAndDescriptionItem2.setTitle(headerTitleAndDescriptionItem.getTitle());
            headerTitleAndDescriptionItem2.setDescription(headerTitleAndDescriptionItem.getDescription());
            notifyItemChanged(iIndexOf);
        }
    }

    public void updateSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT);
        if (iIndexOf != -1) {
            notifyItemRangeChanged(iIndexOf, list.size());
        }
    }
}
