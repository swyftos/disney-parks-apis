package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.content.Context;
import androidx.collection.m1;
import com.disney.wdpro.commercecheckout.ui.model.DivideLineItem;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.HubModuleDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ImportantInformationDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ModificationTotalDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NoMarginDividingLineDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.SelectedPartyDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.HubModuleItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.ticketcommerce.ui.model.NoMarginDivideLineItem;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItemList;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes28.dex */
public class HubAdapter extends BaseCommerceRecyclerViewAdapter implements HubModuleDelegateAdapter.HubModuleEditButtonDelegateListener, ImportantInformationDelegateAdapter.OnAvailCalendarLinkClickListener {
    private HubModuleDelegateAdapter annualPassUpgradeHubModuleDelegateAdapter;
    private HubModuleDelegateAdapter changeParkModuleDelegateAdapter;
    private ButtonDelegateAdapter checkoutButtonDelegateAdapter;
    private Context context;
    private final HubAdapterListener hubAdapterListener;
    private final String loadingMessage;
    private ModificationTotalDelegateAdapter modificationTotalDelegateAdapter = new ModificationTotalDelegateAdapter();
    private HubModuleDelegateAdapter numberOfDaysHubModuleDelegateAdapter;
    private HubModuleDelegateAdapter ticketTypeHubModuleDelegateAdapter;
    private ButtonDelegateAdapter undoChangesButtonDelegateAdapter;
    private HubModuleDelegateAdapter validTicketDateHubModuleDelegateAdapter;
    private VistaLoaderAdapter vistaLoaderAdapter;

    public interface HubAdapterListener {
        void onAnnualPassesClicked();

        void onAvailCalendarLinkClicked(String str, String str2);

        void onChangeDatesClicked();

        void onChangeParkClicked();

        void onCheckoutButtonClicked();

        void onNumberOfDaysClicked();

        void onTicketTypeModuleClicked();

        void onUndoChangesButtonClicked(boolean z);
    }

    public HubAdapter(TicketCommerceConfiguration ticketCommerceConfiguration, final HubAdapterListener hubAdapterListener, Context context, String str) {
        this.hubAdapterListener = hubAdapterListener;
        this.context = context;
        this.loadingMessage = str;
        this.validTicketDateHubModuleDelegateAdapter = new HubModuleDelegateAdapter(this, context.getString(R.string.accessibility_hub_valid_ticket_dates_edit_button_name));
        this.numberOfDaysHubModuleDelegateAdapter = new HubModuleDelegateAdapter(this, context.getString(R.string.accessibility_hub_number_of_days_edit_button_name));
        this.ticketTypeHubModuleDelegateAdapter = new HubModuleDelegateAdapter(this, context.getString(R.string.accessibility_hub_ticket_type_edit_button_name));
        this.changeParkModuleDelegateAdapter = new HubModuleDelegateAdapter(this, context.getString(R.string.accessibility_hub_change_park_edit_button_name));
        this.annualPassUpgradeHubModuleDelegateAdapter = new HubModuleDelegateAdapter(this, context.getString(R.string.accessibility_hub_annual_passes_edit_button_name));
        this.checkoutButtonDelegateAdapter = new ButtonDelegateAdapter(R.layout.item_cta_checkout_button, R.id.btn_checkout, new ButtonDelegateAdapter.ButtonAdapterListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.l
            @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter.ButtonAdapterListener
            public final void onButtonSelected() {
                hubAdapterListener.onCheckoutButtonClicked();
            }
        }, TicketCommerceConstants.TIME_TO_REACTIVATE);
        this.undoChangesButtonDelegateAdapter = new ButtonDelegateAdapter(R.layout.item_cta_make_more_changes_button, R.id.btn_make_more_changes, new ButtonDelegateAdapter.ButtonAdapterListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.m
            @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter.ButtonAdapterListener
            public final void onButtonSelected() {
                hubAdapterListener.onUndoChangesButtonClicked(true);
            }
        });
        initDelegateAdapters(ticketCommerceConfiguration);
        initAccessibilityDelegates(ticketCommerceConfiguration);
    }

    private void clear() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        notifyDataSetChanged();
    }

    private void initAccessibilityDelegates(TicketCommerceConfiguration ticketCommerceConfiguration) {
        m1 m1Var = new m1();
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = m1Var;
        m1Var.k(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM, this.modificationTotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.HUB_PARTY_MEMBER_ITEM_LIST, new SelectedPartyDelegateAdapter(ticketCommerceConfiguration));
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.HUB_VALID_TICKET_DATES_ITEM, this.validTicketDateHubModuleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.HUB_NUMBER_OF_DAYS_ITEM, this.numberOfDaysHubModuleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.HUB_TICKET_TYPE_ITEM, this.ticketTypeHubModuleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.HUB_CHANGE_PARK_ITEM, this.changeParkModuleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.HUB_ANNUAL_PASSES_ITEM, this.annualPassUpgradeHubModuleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.checkoutButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_UNDO_CHANGES, this.undoChangesButtonDelegateAdapter);
    }

    private void initDelegateAdapters(TicketCommerceConfiguration ticketCommerceConfiguration) {
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1();
        this.vistaLoaderAdapter = new VistaLoaderAdapter(R.layout.item_vista_loader, this.loadingMessage, getClass().getSimpleName());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.HUB_WARNING_ITEM, new HeaderTitleAndDescriptionDelegateAdapter(R.layout.item_selected_ticket_title_and_description));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.IMPORTANT_INFORMATION_SECTION_ITEM, new ImportantInformationDelegateAdapter(this, false));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.HUB_PARTY_MEMBER_ITEM_LIST, new SelectedPartyDelegateAdapter(ticketCommerceConfiguration));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2, new com.disney.wdpro.commons.adapter.f(R.layout.dividing_line_no_margin));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(11, new NoMarginDividingLineDelegateAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.DIVIDE_LINE_ITEM_SUBTOTAL_MODULE, new com.disney.wdpro.commons.adapter.f(R.layout.dividing_line_no_margin));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.HUB_VALID_TICKET_DATES_ITEM, this.validTicketDateHubModuleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.HUB_NUMBER_OF_DAYS_ITEM, this.numberOfDaysHubModuleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.HUB_TICKET_TYPE_ITEM, this.ticketTypeHubModuleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.HUB_CHANGE_PARK_ITEM, this.changeParkModuleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.HUB_ANNUAL_PASSES_ITEM, this.annualPassUpgradeHubModuleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.HUB_CHANGE_PARK_DIVIDE_LINE_ITEM, new com.disney.wdpro.commons.adapter.f(R.layout.dividing_line));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM, this.modificationTotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.checkoutButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_UNDO_CHANGES, this.undoChangesButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(10, this.vistaLoaderAdapter);
    }

    private String removePrefix(String str, String str2) {
        return str2.startsWith(str.substring(0, str.length() + (-1))) ? str2.substring(str.length(), str2.length()) : str2;
    }

    public void addAnnualPassesModule(HubModuleItem hubModuleItem) {
        addViewTypeOnceAndNotify(hubModuleItem);
    }

    public void addChangeForPartyModule(PartyMemberItemList partyMemberItemList) {
        addViewTypeOnceAndNotify(partyMemberItemList);
    }

    public void addChangeParkDividingLine() {
        int iIndexOf = indexOf(11);
        DivideLineItem divideLineItem = new DivideLineItem();
        divideLineItem.setViewType(RecyclerViewConstants.HUB_CHANGE_PARK_DIVIDE_LINE_ITEM);
        if (iIndexOf == -1) {
            addViewTypeOnceAndNotify(divideLineItem);
        } else {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf, divideLineItem);
            notifyItemChanged(iIndexOf);
        }
    }

    public void addChangeParkModule(HubModuleItem hubModuleItem) {
        int iIndexOf = indexOf(11);
        if (iIndexOf == -1) {
            addViewTypeOnceAndNotify(hubModuleItem);
        } else {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf, hubModuleItem);
            notifyItemChanged(iIndexOf);
        }
    }

    public void addCheckoutButton(ButtonItem buttonItem) {
        addViewTypeOnceAndNotify(buttonItem);
    }

    public void addDividingLine() {
        addViewTypeOnceAndNotify(new DivideLineItem());
    }

    public void addDividingLineSubTotalModule() {
        DivideLineItem divideLineItem = new DivideLineItem();
        divideLineItem.setViewType(RecyclerViewConstants.DIVIDE_LINE_ITEM_SUBTOTAL_MODULE);
        addViewTypeOnceAndNotify(divideLineItem);
    }

    public void addImportantInformation(ImportantInformationSectionItem importantInformationSectionItem) {
        addViewTypeOnceAndNotify(importantInformationSectionItem);
    }

    public void addNoMarginDividingLine() {
        addViewTypeOnceAndNotify(new NoMarginDivideLineItem());
    }

    public void addNumberOfDaysModule(HubModuleItem hubModuleItem) {
        addViewTypeOnceAndNotify(hubModuleItem);
    }

    public void addTicketTypeModule(HubModuleItem hubModuleItem) {
        addViewTypeOnceAndNotify(hubModuleItem);
    }

    public void addTotalModuleItem(TotalModuleItem totalModuleItem) {
        addViewTypeOnceAndNotify(totalModuleItem);
    }

    public void addUndoChangesButton(ButtonItem buttonItem) {
        addViewTypeOnceAndNotify(buttonItem);
    }

    public void addValidTicketModule(HubModuleItem hubModuleItem) {
        addViewTypeOnceAndNotify(hubModuleItem);
    }

    public void addWarningText(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        addViewTypeOnceAndNotify(headerTitleAndDescriptionItem);
    }

    public HubModuleItem getChangeParkModule() {
        return (HubModuleItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.HUB_CHANGE_PARK_ITEM));
    }

    public void hideLoader() {
        this.vistaLoaderAdapter.stopVistaSpinner();
        clear();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.ImportantInformationDelegateAdapter.OnAvailCalendarLinkClickListener
    public void onAvailCalendarLinkClicked(String str, String str2) {
        this.hubAdapterListener.onAvailCalendarLinkClicked(str, str2);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.HubModuleDelegateAdapter.HubModuleEditButtonDelegateListener
    public void onHubModuleEditButtonClicked(int i) {
        if (i == 710) {
            this.hubAdapterListener.onChangeParkClicked();
            return;
        }
        if (i == 811) {
            this.hubAdapterListener.onAnnualPassesClicked();
            return;
        }
        switch (i) {
            case RecyclerViewConstants.HUB_VALID_TICKET_DATES_ITEM /* 701 */:
                this.hubAdapterListener.onChangeDatesClicked();
                break;
            case RecyclerViewConstants.HUB_NUMBER_OF_DAYS_ITEM /* 702 */:
                this.hubAdapterListener.onNumberOfDaysClicked();
                break;
            case RecyclerViewConstants.HUB_TICKET_TYPE_ITEM /* 703 */:
                this.hubAdapterListener.onTicketTypeModuleClicked();
                break;
        }
    }

    public void removeChangeParkDividingLine() {
        int iIndexOf = indexOf(RecyclerViewConstants.HUB_CHANGE_PARK_DIVIDE_LINE_ITEM);
        if (iIndexOf != -1) {
            removeViewTypeAndNotify((DivideLineItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf));
        }
    }

    public void removeChangeParkModule() {
        int iIndexOf = indexOf(RecyclerViewConstants.HUB_CHANGE_PARK_ITEM);
        if (iIndexOf != -1) {
            removeViewTypeAndNotify((HubModuleItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf));
        }
    }

    public void showLoader() {
        clear();
        addViewTypeOnceAndNotify(new com.disney.wdpro.commons.adapter.d(10));
    }

    public void undoChangesButtonClicked(String str, boolean z, boolean z2, String str2, String str3) {
        int iIndexOf = indexOf(RecyclerViewConstants.HUB_NUMBER_OF_DAYS_ITEM);
        int iIndexOf2 = indexOf(RecyclerViewConstants.HUB_TICKET_TYPE_ITEM);
        int iIndexOf3 = indexOf(RecyclerViewConstants.HUB_CHANGE_PARK_ITEM);
        int iIndexOf4 = indexOf(RecyclerViewConstants.HUB_VALID_TICKET_DATES_ITEM);
        int iIndexOf5 = indexOf(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM);
        int iIndexOf6 = indexOf(RecyclerViewConstants.DIVIDE_LINE_ITEM_SUBTOTAL_MODULE);
        if (iIndexOf != -1) {
            HubModuleItem hubModuleItem = (HubModuleItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
            if (!y.b(hubModuleItem.getPreviousSelection())) {
                hubModuleItem.setCurrentSelection(removePrefix(str, hubModuleItem.getPreviousSelection()));
                hubModuleItem.setPreviousSelection("");
            }
            hubModuleItem.setEditButtonEnabled(z);
            hubModuleItem.setEditButtonIcon(z ? str2 : str3);
            notifyItemChanged(iIndexOf);
        }
        if (iIndexOf2 != -1) {
            HubModuleItem hubModuleItem2 = (HubModuleItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf2);
            if (!y.b(hubModuleItem2.getPreviousSelection())) {
                hubModuleItem2.setCurrentSelection(removePrefix(str, hubModuleItem2.getPreviousSelection()));
                hubModuleItem2.setPreviousSelection("");
            }
            hubModuleItem2.setEditButtonEnabled(z2);
            if (!z2) {
                str2 = str3;
            }
            hubModuleItem2.setEditButtonIcon(str2);
            notifyItemChanged(iIndexOf2);
        }
        if (iIndexOf3 != -1) {
            HubModuleItem hubModuleItem3 = (HubModuleItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf3);
            if (!y.b(hubModuleItem3.getPreviousSelection())) {
                hubModuleItem3.setCurrentSelection(removePrefix(str, hubModuleItem3.getPreviousSelection()));
                hubModuleItem3.setPreviousSelection("");
                notifyItemChanged(iIndexOf3);
            }
        }
        if (iIndexOf4 != -1) {
            HubModuleItem hubModuleItem4 = (HubModuleItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf4);
            if (!y.b(hubModuleItem4.getPreviousSelection())) {
                hubModuleItem4.setCurrentSelection(removePrefix(str, hubModuleItem4.getPreviousSelection()));
                hubModuleItem4.setPreviousSelection("");
                notifyItemChanged(iIndexOf4);
            }
        }
        if (iIndexOf5 != -1) {
            removeViewTypeAndNotify((TotalModuleItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf5));
        }
        if (iIndexOf6 != -1) {
            removeViewTypeAndNotify((DivideLineItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf6));
        }
    }

    public void updateCheckoutButton(boolean z) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        if (iIndexOf != -1) {
            ButtonItem buttonItem = (ButtonItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
            if (buttonItem.isEnable() != z) {
                buttonItem.setEnable(z);
                notifyItemChanged(iIndexOf);
            }
        }
    }

    public void updateUndoChangesButton(boolean z) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_UNDO_CHANGES);
        if (iIndexOf != -1) {
            ButtonItem buttonItem = (ButtonItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
            if (buttonItem.isEnable() != z) {
                buttonItem.setEnable(z);
                notifyItemChanged(iIndexOf);
            }
        }
    }
}
