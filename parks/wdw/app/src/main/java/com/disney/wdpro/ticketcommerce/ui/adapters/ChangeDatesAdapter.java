package com.disney.wdpro.ticketcommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.commercecheckout.ui.model.DivideLineItem;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.delegates.CalendarErrorDrawerDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ChangeDatesCalendarDrawerDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.DisclaimerDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.FlexibleDateOptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ImportantDetailsTitleDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ImportantInformationDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ModificationTotalDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NoMarginDividingLineDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarErrorDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarItem;
import com.disney.wdpro.ticketcommerce.ui.model.ChangeDatesCalendarDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.CheckboxOptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.DisclaimerItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantDetailsTitleItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.ticketcommerce.ui.model.NoMarginDivideLineItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeDatesAdapter extends BaseCommerceRecyclerViewAdapter implements CalendarDelegateAdapter.CalendarDelegateListener, FlexibleDateOptionDelegateAdapter.FlexibleDatesOptionListener, ImportantDetailsTitleDelegateAdapter.ImportantDetailsTitleDelegateListener, ImportantInformationDelegateAdapter.OnAvailCalendarLinkClickListener, ChangeDatesCalendarDrawerDelegateAdapter.TrayLinkListener {
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private ChangeDatesCalendarDrawerDelegateAdapter changeDatesCalendarDrawerDelegateAdapter;
    private ButtonDelegateAdapter confirmButtonDelegateAdapter;
    private DisclaimerDelegateAdapter disclaimerDelegateAdapter;
    private ImportantDetailsTitleDelegateAdapter importantDetailsTitleDelegateAdapter;
    private boolean isIotaTicket;
    private ChangeDatesAdapterListener listener;
    private ModificationTotalDelegateAdapter modificationTotalDelegateAdapter;
    private ButtonDelegateAdapter moreChangesButtonDelegateAdapter;
    private PricePerCountDelegateAdapter pricePerCountDelegateAdapter;
    private final RemoteConfiguration remoteConfiguration;
    private final x time;

    public interface ChangeDatesAdapterListener {
        void onAvailCalendarLinkClicked(String str, String str2);

        void onCalendarDateSelected(Calendar calendar);

        void onChangedMonth(Calendar calendar);

        void onCheckoutButtonSelected();

        void onFlexibleOptionSelected(boolean z);

        void onImportantDetailsSelected();

        void onMakeMoreChangesButtonSelected();

        void onTrayLinkClicked();
    }

    public ChangeDatesAdapter(final ChangeDatesAdapterListener changeDatesAdapterListener, x xVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, String str, boolean z, boolean z2) {
        this.listener = changeDatesAdapterListener;
        this.time = xVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.isIotaTicket = z2;
        Objects.requireNonNull(changeDatesAdapterListener);
        this.changeDatesCalendarDrawerDelegateAdapter = new ChangeDatesCalendarDrawerDelegateAdapter(new ChangeDatesCalendarDrawerDelegateAdapter.TrayLinkListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.c
            @Override // com.disney.wdpro.ticketcommerce.ui.delegates.ChangeDatesCalendarDrawerDelegateAdapter.TrayLinkListener
            public final void onTrayLinkClicked() {
                changeDatesAdapterListener.onTrayLinkClicked();
            }
        }, xVar);
        this.confirmButtonDelegateAdapter = new ButtonDelegateAdapter(R.layout.item_cta_checkout_button, R.id.btn_checkout, new ButtonDelegateAdapter.ButtonAdapterListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.d
            @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter.ButtonAdapterListener
            public final void onButtonSelected() {
                changeDatesAdapterListener.onCheckoutButtonSelected();
            }
        }, TicketCommerceConstants.TIME_TO_REACTIVATE);
        this.moreChangesButtonDelegateAdapter = new ButtonDelegateAdapter(R.layout.item_cta_make_more_changes_button, R.id.btn_make_more_changes, new ButtonDelegateAdapter.ButtonAdapterListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.e
            @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter.ButtonAdapterListener
            public final void onButtonSelected() {
                changeDatesAdapterListener.onMakeMoreChangesButtonSelected();
            }
        });
        this.pricePerCountDelegateAdapter = new PricePerCountDelegateAdapter();
        this.modificationTotalDelegateAdapter = new ModificationTotalDelegateAdapter();
        this.disclaimerDelegateAdapter = new DisclaimerDelegateAdapter();
        initDelegateAdapters(str);
        if (z) {
            initAccessibilityDelegates();
        }
    }

    private ButtonItem getCheckOutButtonItem() {
        return (ButtonItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT));
    }

    private ButtonItem getMakeMoreChangesButtonItem() {
        return (ButtonItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES));
    }

    private void initAccessibilityDelegates() {
        m1 m1Var = new m1();
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = m1Var;
        m1Var.k(RecyclerViewConstants.MODS_CHANGE_DATES_CALENDAR_DRAWER_ITEM, this.changeDatesCalendarDrawerDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.IMPORTANT_TICKET_DETAILS, this.importantDetailsTitleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.confirmButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.moreChangesButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, this.pricePerCountDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM, this.modificationTotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_DISCLAIMER_ITEM, this.disclaimerDelegateAdapter);
    }

    private void initDelegateAdapters(String str) {
        m1 m1Var = new m1();
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.k(RecyclerViewConstants.IMPORTANT_INFORMATION_SECTION_ITEM, new ImportantInformationDelegateAdapter(this, false));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(5, new CalendarDelegateAdapter(this, this.time, this.remoteConfiguration, this.appVersionUtils, str, this.isIotaTicket));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_FLEXIBLE_DATES_OPTION_ITEM, new FlexibleDateOptionDelegateAdapter(this));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.CALENDAR_ERROR_DRAWER_ITEM, new CalendarErrorDrawerDelegateAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODS_CHANGE_DATES_CALENDAR_DRAWER_ITEM, this.changeDatesCalendarDrawerDelegateAdapter);
        ImportantDetailsTitleDelegateAdapter importantDetailsTitleDelegateAdapter = new ImportantDetailsTitleDelegateAdapter(this);
        this.importantDetailsTitleDelegateAdapter = importantDetailsTitleDelegateAdapter;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.IMPORTANT_TICKET_DETAILS, importantDetailsTitleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODS_CHANGE_DATES_DESCRIPTIONS, new TextDelegateAdapter(R.layout.item_generic_text, R.id.textView));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2, new com.disney.wdpro.commons.adapter.f(R.layout.dividing_line_no_margin));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(11, new NoMarginDividingLineDelegateAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE, new HeaderTitleAndDescriptionDelegateAdapter(R.layout.item_selected_ticket_title_and_description));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, this.pricePerCountDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM, this.modificationTotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.confirmButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.moreChangesButtonDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODIFICATIONS_DISCLAIMER_ITEM, this.disclaimerDelegateAdapter);
    }

    public void addCalendar(CalendarItem calendarItem) {
        addViewTypeOnceAndNotify(calendarItem);
    }

    public void addCalendarDrawer(ChangeDatesCalendarDrawerItem changeDatesCalendarDrawerItem) {
        int iIndexOf = indexOf(5);
        int i = iIndexOf + 1;
        if (iIndexOf != -1) {
            addViewTypeOnceAndNotify(i, changeDatesCalendarDrawerItem);
        }
    }

    public void addCalendarErrorDrawer(CalendarErrorDrawerItem calendarErrorDrawerItem) {
        int iIndexOf = indexOf(5);
        int i = iIndexOf + 1;
        if (iIndexOf != -1) {
            addViewTypeOnceAndNotify(i, calendarErrorDrawerItem);
        }
    }

    public void addCheckoutButton(ButtonItem buttonItem) {
        if (indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT) == -1) {
            addViewTypeOnceAndNotify(buttonItem);
        }
    }

    public void addDisclaimer(DisclaimerItem disclaimerItem) {
        if (indexOf(RecyclerViewConstants.MODIFICATIONS_DISCLAIMER_ITEM) == -1) {
            addViewTypeOnceAndNotify(disclaimerItem);
        }
    }

    public void addDividingLine() {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_FLEXIBLE_DATES_OPTION_ITEM);
        int iIndexOf2 = indexOf(2);
        if (iIndexOf != -1 && iIndexOf2 == -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf, new DivideLineItem());
            notifyItemInserted(iIndexOf);
            return;
        }
        int iIndexOf3 = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        if (iIndexOf3 != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf3, new DivideLineItem());
            notifyItemInserted(iIndexOf3);
        }
    }

    public void addFlexibleDatesOption(CheckboxOptionItem checkboxOptionItem) {
        if (indexOf(12) == -1) {
            addViewTypeOnceAndNotify(checkboxOptionItem);
        }
    }

    public void addImportantDetailsTitle(ImportantDetailsTitleItem importantDetailsTitleItem) {
        if (indexOf(RecyclerViewConstants.IMPORTANT_TICKET_DETAILS) == -1) {
            addViewTypeOnceAndNotify(importantDetailsTitleItem);
        }
    }

    public void addImportantInformation(ImportantInformationSectionItem importantInformationSectionItem) {
        addViewTypeOnceAndNotify(importantInformationSectionItem);
    }

    public void addMakeMoreChangesButton(ButtonItem buttonItem) {
        if (indexOf(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES) == -1) {
            addViewTypeOnceAndNotify(buttonItem);
        }
    }

    public void addNoMarginDividingLine() {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_FLEXIBLE_DATES_OPTION_ITEM);
        if (iIndexOf == -1) {
            iIndexOf = indexOf(RecyclerViewConstants.IMPORTANT_TICKET_DETAILS);
        }
        if (iIndexOf != -1) {
            int i = iIndexOf + 1;
            ((com.disney.wdpro.commons.adapter.e) this).items.add(i, new NoMarginDivideLineItem());
            notifyItemInserted(i);
        }
    }

    public void addPrice(TotalModuleItem totalModuleItem) {
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(getCheckOutButtonItem());
        if (iIndexOf != -1) {
            addViewTypeOnceAndNotify(iIndexOf, totalModuleItem);
        }
    }

    public void addSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_FLEXIBLE_DATES_OPTION_ITEM);
        if (iIndexOf == -1) {
            iIndexOf = indexOf(RecyclerViewConstants.IMPORTANT_TICKET_DETAILS);
        }
        int i = iIndexOf + 1;
        if (i == -1) {
            addViewTypeOnceAndNotify(headerTitleAndDescriptionItem);
        } else {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(i, headerTitleAndDescriptionItem);
            notifyItemInserted(i);
        }
    }

    public void addSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        if (iIndexOf != -1) {
            int i = iIndexOf + 1;
            ((com.disney.wdpro.commons.adapter.e) this).items.addAll(i, list);
            notifyItemRangeInserted(i, list.size());
        }
    }

    public void addSubtitle(TextItem textItem) {
        addViewTypeOnceAndNotify(textItem);
    }

    public ChangeDatesCalendarDrawerItem getCalendarDrawerItem() {
        return (ChangeDatesCalendarDrawerItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.MODS_CHANGE_DATES_CALENDAR_DRAWER_ITEM));
    }

    public CalendarErrorDrawerItem getCalendarErrorDrawerItem() {
        return (CalendarErrorDrawerItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.CALENDAR_ERROR_DRAWER_ITEM));
    }

    public CalendarItem getCalendarItem() {
        return (CalendarItem) getViewTypeByPosition(indexOf(5));
    }

    public ChangeDatesCalendarDrawerItem getChangeDatesCalendarDrawerItem() {
        return (ChangeDatesCalendarDrawerItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.MODS_CHANGE_DATES_CALENDAR_DRAWER_ITEM));
    }

    public CalendarErrorDrawerItem getChangeDatesCalendarErrorDrawerItem() {
        return (CalendarErrorDrawerItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.CALENDAR_ERROR_DRAWER_ITEM));
    }

    public HeaderTitleAndDescriptionItem getSelectedTicketNameAndValidDateItem() {
        return (HeaderTitleAndDescriptionItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE));
    }

    public TotalModuleItem getTotalModuleItem() {
        return (TotalModuleItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.MODIFICATION_TOTAL_ITEM));
    }

    public boolean isFlexSelected() {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_FLEXIBLE_DATES_OPTION_ITEM);
        if (iIndexOf == -1 || !(((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf) instanceof CheckboxOptionItem)) {
            return false;
        }
        return ((CheckboxOptionItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf)).isChecked();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.ImportantInformationDelegateAdapter.OnAvailCalendarLinkClickListener
    public void onAvailCalendarLinkClicked(String str, String str2) {
        this.listener.onAvailCalendarLinkClicked(str, str2);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.CalendarDelegateAdapter.CalendarDelegateListener
    public void onCalendarDateSelected(Calendar calendar) {
        ChangeDatesAdapterListener changeDatesAdapterListener = this.listener;
        if (changeDatesAdapterListener != null) {
            changeDatesAdapterListener.onCalendarDateSelected(calendar);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.CalendarDelegateAdapter.CalendarDelegateListener
    public void onChangedMonth(Calendar calendar) {
        this.listener.onChangedMonth(calendar);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.FlexibleDateOptionDelegateAdapter.FlexibleDatesOptionListener
    public void onFlexibleDateSelected(int i, boolean z) {
        if (this.listener == null || i == -1) {
            return;
        }
        ((CheckboxOptionItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(i)).setChecked(z);
        this.listener.onFlexibleOptionSelected(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.ImportantDetailsTitleDelegateAdapter.ImportantDetailsTitleDelegateListener
    public void onImportantDetailsTitleSelected() {
        this.listener.onImportantDetailsSelected();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.ChangeDatesCalendarDrawerDelegateAdapter.TrayLinkListener
    public void onTrayLinkClicked() {
        this.listener.onTrayLinkClicked();
    }

    public void removeCalendarDrawer() {
        removeElement(indexOf(RecyclerViewConstants.MODS_CHANGE_DATES_CALENDAR_DRAWER_ITEM));
    }

    public void removeCalendarErrorDrawer() {
        removeElement(indexOf(RecyclerViewConstants.CALENDAR_ERROR_DRAWER_ITEM));
    }

    public void removeElement(int i) {
        if (i != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(i);
            notifyItemRemoved(i);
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
        if (getTotalModuleItem() != null) {
            removeViewTypeAndNotify(getTotalModuleItem());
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

    public void removeViewsBelowCalendar() {
        int iIndexOf = indexOf(RecyclerViewConstants.MODS_CHANGE_DATES_CALENDAR_DRAWER_ITEM);
        if (iIndexOf == -1) {
            iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_DISCLAIMER_ITEM);
        }
        if (iIndexOf != -1) {
            while (((com.disney.wdpro.commons.adapter.e) this).items.size() > iIndexOf) {
                ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            }
            notifyDataSetChanged();
        }
    }

    public void updateCalendar() {
        try {
            notifyItemChanged(indexOf(5));
        } catch (Exception unused) {
        }
    }

    public void updateCalendarDrawer() {
        int iIndexOf = indexOf(RecyclerViewConstants.MODS_CHANGE_DATES_CALENDAR_DRAWER_ITEM);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }

    public void updateCalendarErrorDrawer() {
        int iIndexOf = indexOf(RecyclerViewConstants.CALENDAR_ERROR_DRAWER_ITEM);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }

    public void updateCheckoutButton(boolean z, String str) {
        int iIndexOf = indexOf(RecyclerViewConstants.MODIFICATIONS_CHECKOUT);
        if (getCheckOutButtonItem() != null) {
            ButtonItem buttonItem = (ButtonItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
            buttonItem.setText(str);
            buttonItem.setEnable(z);
            notifyItemChanged(iIndexOf);
        }
    }

    public void updateMakeMoreChangesButton(boolean z) {
        if (getMakeMoreChangesButtonItem() != null) {
            getMakeMoreChangesButtonItem().setEnable(z);
            notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(getMakeMoreChangesButtonItem()));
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

    public void updateSelectedTicketNameAndValidDate() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }
}
