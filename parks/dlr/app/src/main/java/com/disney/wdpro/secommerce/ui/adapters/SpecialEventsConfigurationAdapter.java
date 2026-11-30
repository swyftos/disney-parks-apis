package com.disney.wdpro.secommerce.ui.adapters;

import android.view.View;
import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.d;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.ui.accessibility.adapters.GenericButtonAccessibilityAdapter;
import com.disney.wdpro.secommerce.ui.calendar.model.PriceCellMap;
import com.disney.wdpro.secommerce.ui.delegates.AuthenticationCTADelegateAdapter;
import com.disney.wdpro.secommerce.ui.delegates.CalendarDelegateAdapter;
import com.disney.wdpro.secommerce.ui.delegates.EventDateDelegateAdapter;
import com.disney.wdpro.secommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.secommerce.ui.delegates.ItemPickerDelegateAdapter;
import com.disney.wdpro.secommerce.ui.delegates.PartyMixTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.secommerce.ui.delegates.PricePerCountListDelegateAdapter;
import com.disney.wdpro.secommerce.ui.delegates.SingleCTADelegateAdapter;
import com.disney.wdpro.secommerce.ui.delegates.SingleDateDelegateAdapter;
import com.disney.wdpro.secommerce.ui.delegates.SubtotalDelegateAdapter;
import com.disney.wdpro.secommerce.ui.delegates.TicketItemDelegateAdapter;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.model.AuthenticationCTAItem;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.secommerce.ui.model.CalendarItem;
import com.disney.wdpro.secommerce.ui.model.EventDateItem;
import com.disney.wdpro.secommerce.ui.model.GeneralLoaderItem;
import com.disney.wdpro.secommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.secommerce.ui.model.PricePerCountListItem;
import com.disney.wdpro.secommerce.ui.model.SingleDateItem;
import com.disney.wdpro.secommerce.ui.model.SpecialEventPartyMixItem;
import com.disney.wdpro.secommerce.ui.model.SubtotalItem;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.support.accessibility.e;
import com.disney.wdpro.support.views.n;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventsConfigurationAdapter extends BaseSpecialEventCommerceRecyclerViewAdapter implements CalendarDelegateAdapter.CalendarDelegateListener, ItemPickerDelegateAdapter.ItemPickerListener, TicketItemDelegateAdapter.LearnMoreClickListener, AuthenticationCTADelegateAdapter.AuthenticationListener, e<EventDateItem> {
    private CalendarDelegateAdapter calendarDelegateAdapter;
    private final CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;
    private final SpecialEventCommerceConfiguration configuration;
    private final SpecialEventsConfigurationListener configurationListener;
    private final EventDateDelegateAdapter.EventDateListener eventDateListener;
    private List<EventDateItem> eventDatesList;
    private final Locale locale;
    private final SpecialEventCommerceResourceProvider resourceProvider;
    private String selectedAffiliation;
    private BrickItem selectedBrickItem;
    private SubtotalDelegateAdapter subtotalDelegateAdapter;
    private TicketItemDelegateAdapter ticketItemDelegateAdapter;

    public interface SpecialEventsConfigurationListener {
        void onAuthenticationCTASelected();

        void onCalendarDateSelected(Calendar calendar);

        void onClickImportantDetails();

        void onClickLearnMore();

        void onContinueToReviewAndPurchase();

        void onItemPickerValueChanged(SpecialEventPartyMixItem specialEventPartyMixItem, int i);
    }

    public SpecialEventsConfigurationAdapter(SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager, SpecialEventsConfigurationListener specialEventsConfigurationListener, EventDateDelegateAdapter.EventDateListener eventDateListener, String str) {
        this.configuration = specialEventCommerceConfiguration;
        this.resourceProvider = specialEventCommerceResourceProvider;
        this.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
        this.configurationListener = specialEventsConfigurationListener;
        this.eventDateListener = eventDateListener;
        this.selectedAffiliation = str;
        this.locale = specialEventCommerceConfiguration.getThemePark().getLocale();
        initDelegateAdapters();
        initAccessibilityDelegates();
    }

    private void initAccessibilityDelegates() {
        m1<com.disney.wdpro.commons.adapter.a> m1Var = new m1<>();
        this.accessibilityDelegateAdapters = m1Var;
        m1Var.k(11, this.subtotalDelegateAdapter);
        String configString = this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.DOUBLE_TAP_TO_ACTIVATE_ACCESSIBILITY);
        this.accessibilityDelegateAdapters.k(13, new GenericButtonAccessibilityAdapter(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.CONTINUE_LABEL), R.id.btn_continue, configString));
        this.accessibilityDelegateAdapters.k(6, new GenericButtonAccessibilityAdapter(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.SEE_IMPORTANT_DETAILS_LABEL), R.id.se_ticket_brick_view_see_important_details, configString));
    }

    private void initDelegateAdapters() {
        this.ticketItemDelegateAdapter = new TicketItemDelegateAdapter(this, this.configuration, this.resourceProvider, this.selectedAffiliation);
        this.calendarDelegateAdapter = new CalendarDelegateAdapter(this, this.configuration, this.cbCommerceSpecialEventsManager);
        this.subtotalDelegateAdapter = new SubtotalDelegateAdapter(this.locale);
        m1 m1Var = new m1();
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.k(3, new GeneralLoaderItemAdapter(R.layout.se_item_general_loader, R.id.general_loader_message));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(14, new AuthenticationCTADelegateAdapter(this));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(1, this.ticketItemDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(12, new PartyMixTitleAndDescriptionDelegateAdapter(R.layout.se_item_party_mix_header_text_and_description));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(8, new ItemPickerDelegateAdapter(this));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(20, new f(R.layout.se_item_buffer_space));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(16, new HeaderTitleAndDescriptionDelegateAdapter(R.layout.se_item_calendar_header_text_and_description));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(7, this.calendarDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(15, new SingleDateDelegateAdapter(this.locale));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(17, new EventDateDelegateAdapter(this.eventDateListener, this));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(5, new f(R.layout.dividing_line_no_margin));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(6, new SingleCTADelegateAdapter(R.layout.se_item_important_details, R.id.se_ticket_brick_view_see_important_details, this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.SEE_IMPORTANT_DETAILS_LABEL), new View.OnClickListener() { // from class: com.disney.wdpro.secommerce.ui.adapters.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initDelegateAdapters$0(view);
            }
        }));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(9, new HeaderTitleAndDescriptionDelegateAdapter(R.layout.se_item_header_text_and_description));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(10, new PricePerCountListDelegateAdapter(this.configuration));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(11, this.subtotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(13, new SingleCTADelegateAdapter(R.layout.se_item_cta_continue_button, R.id.btn_continue, this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.CONTINUE_LABEL), new n(1700L) { // from class: com.disney.wdpro.secommerce.ui.adapters.SpecialEventsConfigurationAdapter.1
            @Override // com.disney.wdpro.support.views.n
            public void onDebouncedClick(View view) {
                SpecialEventsConfigurationAdapter.this.configurationListener.onContinueToReviewAndPurchase();
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initDelegateAdapters$0(View view) {
        this.configurationListener.onClickImportantDetails();
    }

    public void addCalendar(CalendarItem calendarItem) {
        addViewTypeOnceAndNotify(calendarItem);
    }

    public void addErrorLoader(String str) {
        addViewTypeOnceAndNotify(new GeneralLoaderItem(str));
    }

    public void addEventDates(List<EventDateItem> list) {
        int size = list.size();
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        this.eventDatesList = list;
        notifyItemRangeInserted(size, list.size());
    }

    public void addEventDatesTitle(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        addViewTypeOnceAndNotify(new d(5));
        addViewTypeOnceAndNotify(headerTitleAndDescriptionItem);
    }

    public void addImportantDetails() {
        addViewTypeOnceAndNotify(new d(6));
        addViewTypeOnceAndNotify(new d(5));
    }

    public void addSingleDate(SingleDateItem singleDateItem) {
        addViewTypeOnceAndNotify(new d(5));
        addViewTypeOnceAndNotify(singleDateItem);
    }

    public void addSubtotal(SubtotalItem subtotalItem) {
        int size = ((com.disney.wdpro.commons.adapter.e) this).items.size();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(size, subtotalItem);
        notifyItemInserted(size);
    }

    public void displayAuthenticationCTA(AuthenticationCTAItem authenticationCTAItem) {
        addViewTypeOnceAndNotify(authenticationCTAItem);
    }

    public void displayContinueButton() {
        addViewTypeOnceAndNotify(new d(13));
    }

    public void displaySelectedBrick(BrickItem brickItem) {
        this.selectedBrickItem = brickItem;
        addViewTypeOnceAndNotify(brickItem);
    }

    public CalendarItem getCalendarItem() {
        return (CalendarItem) getViewTypeByPosition(indexOf(7));
    }

    public int getCalendarItemPosition() {
        return indexOf(7);
    }

    public int getEventDatesItemPosition() {
        return indexOf(17);
    }

    public List<SpecialEventPartyMixItem> getPartyMixItems() {
        ArrayList arrayListI = n1.i();
        for (g gVar : ((com.disney.wdpro.commons.adapter.e) this).items) {
            if (gVar.getViewType() == 8) {
                arrayListI.add((SpecialEventPartyMixItem) gVar);
            }
        }
        return arrayListI;
    }

    public PricePerCountListItem getPricePerCountItems() {
        PricePerCountListItem.Builder builder = new PricePerCountListItem.Builder();
        builder.setPricePerCountItemList(Collections.EMPTY_LIST);
        for (g gVar : ((com.disney.wdpro.commons.adapter.e) this).items) {
            if (gVar.getViewType() == 10) {
                builder.setPricePerCountItemList(((PricePerCountListItem) gVar).getPricePerCountItemList());
            }
        }
        return builder.build();
    }

    public int getSelectedTicketTitleItemPosition() {
        return indexOf(9);
    }

    public int getSingleDateItemPosition() {
        return indexOf(15);
    }

    public SubtotalItem getSubtotalItem() {
        return (SubtotalItem) getViewTypeByPosition(indexOf(11));
    }

    @Override // com.disney.wdpro.secommerce.ui.delegates.AuthenticationCTADelegateAdapter.AuthenticationListener
    public void navigateToAuthentication() {
        this.configurationListener.onAuthenticationCTASelected();
    }

    @Override // com.disney.wdpro.secommerce.ui.delegates.CalendarDelegateAdapter.CalendarDelegateListener
    public void onCalendarDateSelected(Calendar calendar) {
        this.configurationListener.onCalendarDateSelected(calendar);
    }

    @Override // com.disney.wdpro.secommerce.ui.delegates.ItemPickerDelegateAdapter.ItemPickerListener
    public void onItemPickerValueChanged(int i, int i2) {
        this.configurationListener.onItemPickerValueChanged((SpecialEventPartyMixItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(i), i2);
    }

    @Override // com.disney.wdpro.secommerce.ui.delegates.TicketItemDelegateAdapter.LearnMoreClickListener
    public void openDetails() {
        this.configurationListener.onClickLearnMore();
    }

    public void removeContinueButton() {
        removeItemViewPosition(indexOf(13));
    }

    public void removeErrorLoader() {
        removeItemViewPosition(indexOf(3));
    }

    public void removeProductTypeList() {
        Iterator it = ((com.disney.wdpro.commons.adapter.e) this).items.iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
        notifyDataSetChanged();
    }

    public void removeTicketSummary() {
        removeListView(10);
    }

    public void removedCalendarEvents() {
        removeItemViewPosition(indexOf(16));
        removeItemViewPosition(indexOf(7));
        removeItemViewPosition(indexOf(15));
        removeItemViewPosition(indexOf(6));
        removeListView(17);
        removeListView(5);
    }

    public void setBufferSpacing(boolean z) {
        if (z) {
            addViewTypeOnceAndNotify(new d(20));
        } else {
            removeItemViewPosition(indexOf(20));
        }
    }

    public void setCalendarStartEndDate(Calendar calendar, Calendar calendar2) {
        this.calendarDelegateAdapter.setEventDates(calendar, calendar2);
    }

    public void setCalendarTitle(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem, boolean z) {
        if (z) {
            addViewTypeOnceAndNotify(new d(5));
            addViewTypeOnceAndNotify(headerTitleAndDescriptionItem);
        } else {
            removeItemViewPosition(indexOf(5));
            removeItemViewPosition(indexOf(16));
        }
    }

    public void setPartyMix(List<SpecialEventPartyMixItem> list) {
        if (-1 == indexOf(13)) {
            int size = ((com.disney.wdpro.commons.adapter.e) this).items.size();
            ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
            notifyItemRangeInserted(size, list.size());
        }
    }

    public void setPartyMixTicketTitle(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        addViewTypeOnceAndNotify(headerTitleAndDescriptionItem);
    }

    public EventDateItem setSelectedEventDate(int i) {
        int i2 = 0;
        while (i2 < ((com.disney.wdpro.commons.adapter.e) this).items.size()) {
            g gVar = (g) ((com.disney.wdpro.commons.adapter.e) this).items.get(i2);
            if (gVar.getViewType() == 17) {
                ((EventDateItem) gVar).setSelected(i2 == i);
                notifyItemChanged(i2);
            }
            i2++;
        }
        return (EventDateItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(i);
    }

    public void setSelectedTicketPricePerCount(PricePerCountListItem pricePerCountListItem) {
        int size = ((com.disney.wdpro.commons.adapter.e) this).items.size();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(size, pricePerCountListItem);
        notifyItemInserted(size);
    }

    public void setSelectedTicketTitle(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        addViewTypeOnceAndNotify(headerTitleAndDescriptionItem);
    }

    public void updateCalendarPrices(PriceCellMap priceCellMap, boolean z) {
        this.calendarDelegateAdapter.setPrices(priceCellMap, z);
    }

    public void updatePartyMix(List<SpecialEventPartyMixItem> list) {
        notifyItemRangeChanged(indexOf(8), list.size());
    }

    public void updateSelectedAffiliation(String str) {
        this.ticketItemDelegateAdapter.setSelectedAffiliation(str);
    }

    public void updateSelectedTicketPricePerCount(PricePerCountListItem pricePerCountListItem) {
        notifyItemChanged(indexOf(10));
    }

    public void updateSelectedTicketTitle(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem2 = (HeaderTitleAndDescriptionItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(getSelectedTicketTitleItemPosition());
        headerTitleAndDescriptionItem2.setViewType(9);
        headerTitleAndDescriptionItem2.setTitle(headerTitleAndDescriptionItem.getTitle());
        headerTitleAndDescriptionItem2.setDescription(headerTitleAndDescriptionItem.getDescription());
        notifyItemChanged(getSelectedTicketTitleItemPosition());
    }

    public void updateSubtotal(SubtotalItem subtotalItem) {
        int iIndexOf = indexOf(11);
        if (subtotalItem.isVisible()) {
            notifyItemChanged(iIndexOf);
        } else {
            removeItemViewPosition(iIndexOf);
        }
    }

    @Override // com.disney.wdpro.support.accessibility.e
    public int positionInGroup(EventDateItem eventDateItem) {
        return this.eventDatesList.indexOf(eventDateItem) + 1;
    }

    @Override // com.disney.wdpro.support.accessibility.e
    public int size(EventDateItem eventDateItem) {
        return this.eventDatesList.size();
    }
}
