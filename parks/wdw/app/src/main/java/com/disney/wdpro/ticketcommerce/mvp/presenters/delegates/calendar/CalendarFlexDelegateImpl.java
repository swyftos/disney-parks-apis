package com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInfoHelper;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.model.ConfigureTicketSelection;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.TicketDay;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarFlexDelegateImpl extends CalendarDelegateImpl {

    /* JADX INFO: Access modifiers changed from: private */
    @FunctionalInterface
    interface PartyMixItemsDelegate {
        void buildPartyMixItems(List<PartyMixItem> list, TicketDay ticketDay, AgeGroup ageGroup);
    }

    @Inject
    public CalendarFlexDelegateImpl(CalendarInteractor calendarInteractor, TicketCommerceResourceProvider ticketCommerceResourceProvider, x xVar, CouchbaseResourceManager couchbaseResourceManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        super(calendarInteractor, ticketCommerceResourceProvider, xVar, couchbaseResourceManager, remoteConfiguration, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPartyMixItems(List<PartyMixItem> list, TicketDay ticketDay, AgeGroup ageGroup) {
        list.add(createPartyMixItem(ticketDay, ageGroup));
    }

    private ProductPricing buildProductPricing(TicketDay ticketDay) {
        ProductPricing.Builder builder = new ProductPricing.Builder();
        builder.setCurrency(ticketDay.getStartingFromPrice().getCurrency());
        builder.setSubtotal(new BigDecimal(ticketDay.getStartingFromPrice().getSubtotal()));
        builder.setPricePerDay(new BigDecimal((String) ticketDay.getStartingFromPrice().getPricePerDay().c()));
        builder.setTax(new BigDecimal(ticketDay.getStartingFromPrice().getTax()));
        builder.setTotal(new BigDecimal(ticketDay.getStartingFromPrice().getTotal()));
        return builder.build();
    }

    private PartyMixItem createPartyMixItem(TicketDay ticketDay, AgeGroup ageGroup) {
        PartyMixItem partyMixItem = new PartyMixItem(ageGroup, this.ticketCommerceResourceProvider.provideAgeGroupText(ageGroup), new BigDecimal(ticketDay.getStartingFromPrice().getSubtotal()), buildProductPricing(ticketDay), ageGroup.getStartAge());
        partyMixItem.setProductInstanceId(ticketDay.getProductInstanceId());
        return partyMixItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void modifyPartyMixItems(List<PartyMixItem> list, TicketDay ticketDay, AgeGroup ageGroup) {
        for (PartyMixItem partyMixItem : list) {
            if (partyMixItem.getAgeGroup().getStartAge() == ageGroup.getStartAge()) {
                ProductPricing productPricingBuildProductPricing = buildProductPricing(ticketDay);
                partyMixItem.setVisualPrice(productPricingBuildProductPricing.getSubtotal());
                partyMixItem.setProductPricing(productPricingBuildProductPricing);
                partyMixItem.setProductInstanceId(ticketDay.getProductInstanceId());
            }
        }
    }

    public List<PartyMixItem> createPartyMixItemList(CalendarParams calendarParams, PartyMixItemsDelegate partyMixItemsDelegate) {
        SellableProduct sellableProduct = calendarParams.getSellableProduct();
        List<PartyMixItem> partyMixItemList = calendarParams.getPartyMixItemList();
        Iterator<ProductInformation> it = sellableProduct.getProductInformationList().iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, List<TicketDay>> entry : it.next().getTicketDays().entrySet()) {
                for (TicketDay ticketDay : entry.getValue()) {
                    if (ticketDay.getNumDays() == calendarParams.getNumberOfDays()) {
                        partyMixItemsDelegate.buildPartyMixItems(partyMixItemList, ticketDay, getAgeGroup(entry.getKey()));
                    }
                }
            }
        }
        return partyMixItemList;
    }

    public AgeGroup getAgeGroup(String str) {
        return AgeGroup.fromString(str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl, com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public List<PartyMixItem> getPartyMixItems(CalendarParams calendarParams) {
        return createPartyMixItemList(calendarParams, new PartyMixItemsDelegate() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.a
            @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarFlexDelegateImpl.PartyMixItemsDelegate
            public final void buildPartyMixItems(List list, TicketDay ticketDay, AgeGroup ageGroup) {
                this.a.addPartyMixItems(list, ticketDay, ageGroup);
            }
        });
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl, com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public String getValidDateTextCalendar(DayItem dayItem, String str) {
        return "";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl, com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public void onCalendarDateSelected(Calendar calendar, CalendarDelegateImpl.ScreenListener screenListener) {
        updateCurrentCalendar(calendar);
        screenListener.onRefreshWithoutCalendar();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl, com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public void setupCalendar(CalendarParams calendarParams, CalendarDelegateImpl.SetupCalendarListener setupCalendarListener) {
        setupCalendarListener.onContinueFlow();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl, com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public void setupSelectedTicket(CalendarParams calendarParams, CalendarDelegateImpl.SelectedTicketListener selectedTicketListener, DisneyThemePark disneyThemePark, ProductInfoHelper productInfoHelper) {
        selectedTicketListener.onSelectedFlexTicket(new ConfigureTicketSelection.Builder().setNumberOfDays(calendarParams.getNumberOfDays()).setPartyMixItemList(calendarParams.getPartyMixItemList()).setTax(calendarParams.getTax()).setSpecialOffer().setPrice(calendarParams.getSubtotal()).setProductInfoHelper(productInfoHelper).setSellableProduct(calendarParams.getSellableProduct()).build());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl, com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public List<PartyMixItem> updatePartyMixItems(CalendarParams calendarParams) {
        return createPartyMixItemList(calendarParams, new PartyMixItemsDelegate() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.b
            @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarFlexDelegateImpl.PartyMixItemsDelegate
            public final void buildPartyMixItems(List list, TicketDay ticketDay, AgeGroup ageGroup) {
                this.a.modifyPartyMixItems(list, ticketDay, ageGroup);
            }
        });
    }
}
