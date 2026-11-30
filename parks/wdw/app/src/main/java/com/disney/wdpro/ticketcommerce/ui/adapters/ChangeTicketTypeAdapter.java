package com.disney.wdpro.ticketcommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.commercecheckout.ui.model.DivideLineItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ItemEditTicketTypeDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ModificationTotalDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NoMarginDividingLineDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.NoAgeGroupAddonItem;
import com.disney.wdpro.ticketcommerce.ui.model.NoMarginDivideLineItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeTicketTypeAdapter extends BaseCommerceRecyclerViewAdapter implements ItemEditTicketTypeDelegateAdapter.ItemEditTicketTypeListener, com.disney.wdpro.support.accessibility.e<NoAgeGroupAddonItem> {
    private ButtonItem checkoutButtonItem;
    private ButtonDelegateAdapter confirmButtonDelegateAdapter;
    private ChangeTicketTypeAdapterListener listener;
    private final String loadingMessage;
    private ButtonItem makeMoreChangesButtonItem;
    private ButtonDelegateAdapter moreChangesButtonDelegateAdapter;
    private VistaLoaderAdapter vistaLoaderAdapter;
    private ModificationTotalDelegateAdapter modificationTotalDelegateAdapter = new ModificationTotalDelegateAdapter();
    private PricePerCountDelegateAdapter pricePerCountDelegateAdapter = new PricePerCountDelegateAdapter();
    private ItemEditTicketTypeDelegateAdapter itemEditTicketTypeDelegateAdapter = new ItemEditTicketTypeDelegateAdapter(this, this);

    public interface ChangeTicketTypeAdapterListener {
        void onCheckoutButtonSelected();

        void onDescriptionSelected(GeneralDynamicDescription generalDynamicDescription);

        void onItemTicketTypeSelected(int i);

        void onMakeMoreChangesButtonSelected();
    }

    public ChangeTicketTypeAdapter(final ChangeTicketTypeAdapterListener changeTicketTypeAdapterListener, String str) {
        this.listener = changeTicketTypeAdapterListener;
        this.loadingMessage = str;
        this.confirmButtonDelegateAdapter = new ButtonDelegateAdapter(R.layout.item_cta_checkout_button, R.id.btn_checkout, new ButtonDelegateAdapter.ButtonAdapterListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.j
            @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter.ButtonAdapterListener
            public final void onButtonSelected() {
                changeTicketTypeAdapterListener.onCheckoutButtonSelected();
            }
        }, TicketCommerceConstants.TIME_TO_REACTIVATE);
        this.moreChangesButtonDelegateAdapter = new ButtonDelegateAdapter(R.layout.item_cta_make_more_changes_button, R.id.btn_make_more_changes, new ButtonDelegateAdapter.ButtonAdapterListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.k
            @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter.ButtonAdapterListener
            public final void onButtonSelected() {
                changeTicketTypeAdapterListener.onMakeMoreChangesButtonSelected();
            }
        });
        initDelegateAdapters();
        initAccessibilityDelegates();
    }

    private void clear() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        notifyDataSetChanged();
    }

    private int getItemPositionByViewType(int i, int i2) {
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            if (getItemViewType(i4) == i2) {
                i3++;
            }
        }
        return i3;
    }

    private int getTotalNumberOfItemsByViewType(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < getItemCount(); i3++) {
            if (getItemViewType(i3) == i) {
                i2++;
            }
        }
        return i2;
    }

    private void initAccessibilityDelegates() {
        m1 m1Var = new m1();
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = m1Var;
        m1Var.k(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, this.pricePerCountDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.NO_AGE_GROUP_ADD_ON_ITEM, this.itemEditTicketTypeDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM, this.modificationTotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.confirmButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.moreChangesButtonDelegateAdapter);
    }

    private void initDelegateAdapters() {
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1();
        this.vistaLoaderAdapter = new VistaLoaderAdapter(R.layout.item_vista_loader, this.loadingMessage, getClass().getSimpleName());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(210, new TextDelegateAdapter(R.layout.item_generic_text, R.id.textView));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2, new com.disney.wdpro.commons.adapter.f(R.layout.dividing_line_no_margin));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(11, new NoMarginDividingLineDelegateAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE, new HeaderTitleAndDescriptionDelegateAdapter(R.layout.item_selected_ticket_title_and_description));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, this.pricePerCountDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.NO_AGE_GROUP_ADD_ON_ITEM, this.itemEditTicketTypeDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM, this.modificationTotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.confirmButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.moreChangesButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(10, this.vistaLoaderAdapter);
    }

    public void addAddonItems(List<NoAgeGroupAddonItem> list) {
        int size = list.size();
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    public void addChangeTicketTypeDescription(TextItem textItem) {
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

    public void addMakeMoreChangesButton(ButtonItem buttonItem) {
        this.makeMoreChangesButtonItem = buttonItem;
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

    public void addSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        if (iIndexOf == -1) {
            iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.size();
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(iIndexOf, list);
        notifyItemRangeInserted(iIndexOf, list.size());
    }

    public void addSelectedTicketTitleAndDescription(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        headerTitleAndDescriptionItem.setViewType(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        if (iIndexOf == -1) {
            addViewTypeOnceAndNotify(headerTitleAndDescriptionItem);
        } else {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf, headerTitleAndDescriptionItem);
            notifyItemInserted(iIndexOf);
        }
    }

    public TotalModuleItem getTotalModuleItem() {
        return (TotalModuleItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM));
    }

    public void hideLoader() {
        this.vistaLoaderAdapter.stopVistaSpinner();
        clear();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.ItemEditTicketTypeDelegateAdapter.ItemEditTicketTypeListener
    public void onDescriptionSelected(GeneralDynamicDescription generalDynamicDescription) {
        this.listener.onDescriptionSelected(generalDynamicDescription);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.ItemEditTicketTypeDelegateAdapter.ItemEditTicketTypeListener
    public void onItemTicketTypeSelected(int i) {
        this.listener.onItemTicketTypeSelected(i);
    }

    public void removeDividingLine() {
        int iIndexOf = indexOf(2);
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

    public void removePrice(boolean z, boolean z2) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
            this.checkoutButtonItem.setEnable(z);
            notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.checkoutButtonItem));
            this.makeMoreChangesButtonItem.setEnable(z2);
            notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.makeMoreChangesButtonItem));
        }
    }

    public void removeSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.removeAll(list);
            notifyItemRangeRemoved(iIndexOf, list.size());
        }
    }

    public void removeSelectedTicketTitleAndDescription() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }

    public NoAgeGroupAddonItem setCurrentAddonItem(int i) {
        int i2 = 0;
        while (i2 < ((com.disney.wdpro.commons.adapter.e) this).items.size()) {
            com.disney.wdpro.commons.adapter.g gVar = (com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(i2);
            if (gVar.getViewType() == 707) {
                ((NoAgeGroupAddonItem) gVar).setSelected(i2 == i);
                notifyItemChanged(i2);
            }
            i2++;
        }
        return (NoAgeGroupAddonItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(i);
    }

    public void setPrice(TotalModuleItem totalModuleItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        if (iIndexOf == -1) {
            addViewTypeOnceAndNotify(totalModuleItem);
        } else {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf, totalModuleItem);
            notifyItemInserted(iIndexOf);
        }
        int iIndexOf2 = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.checkoutButtonItem);
        if (iIndexOf2 != -1 && !this.checkoutButtonItem.isEnable()) {
            this.checkoutButtonItem.setEnable(true);
            notifyItemChanged(iIndexOf2);
        }
        int iIndexOf3 = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.makeMoreChangesButtonItem);
        if (iIndexOf3 == -1 || this.makeMoreChangesButtonItem.isEnable()) {
            return;
        }
        this.makeMoreChangesButtonItem.setEnable(true);
        notifyItemChanged(iIndexOf3);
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

    public void updateMakeMoreChangesButton(boolean z, String str) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES);
        if (iIndexOf != -1) {
            ButtonItem buttonItem = (ButtonItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
            buttonItem.setText(str);
            buttonItem.setEnable(z);
            notifyItemChanged(iIndexOf);
        }
    }

    public void updateRecyclerViewType(com.disney.wdpro.commons.adapter.g gVar) {
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(gVar);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }

    public void updateSelectedTicketTitleAndDescription(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        if (iIndexOf != -1) {
            HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem2 = (HeaderTitleAndDescriptionItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
            headerTitleAndDescriptionItem2.setTitle(headerTitleAndDescriptionItem.getTitle());
            headerTitleAndDescriptionItem2.setDescription(headerTitleAndDescriptionItem.getDescription());
            notifyItemChanged(iIndexOf);
        }
    }

    public int positionInGroup(NoAgeGroupAddonItem noAgeGroupAddonItem) {
        return getItemPositionByViewType(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(noAgeGroupAddonItem), noAgeGroupAddonItem.getViewType());
    }

    public int size(NoAgeGroupAddonItem noAgeGroupAddonItem) {
        return getTotalNumberOfItemsByViewType(noAgeGroupAddonItem.getViewType());
    }
}
