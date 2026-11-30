package com.disney.wdpro.ticket_sales_managers;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.base_sales_ui_lib.checkout.manager.TicketOrderFormImpl;
import com.disney.wdpro.base_sales_ui_lib.checkout.manager.TicketSalesCheckoutManagerImpl;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlement;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.ticket_sales_base_lib.FetchFPTicketEvent;
import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.calendar.TieredTicketCalendarMap;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.DataStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.DeliveryOption;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentUsed;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedPaymentType;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductType;
import com.disney.wdpro.ticket_sales_base_lib.business.tiers.MonthlyPaymentAmount;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiClient;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiSession;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.DirtyWordFoundException;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.ListServiceApiClient;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.PurchaseConfirmation;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.TicketOrderResponse;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.ProductAssemblerApiClient;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketAssemblerResponse;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.google.common.base.l;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.d3;
import com.google.common.collect.e1;
import com.google.common.collect.n1;
import com.google.common.collect.v0;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class GeneralTicketSalesCheckoutManagerImpl extends TicketSalesCheckoutManagerImpl implements GeneralTicketSalesCheckoutManager {
    private static final int MAX_POLLING_ATTEMPTS = 8;
    private static final int WAIT_TIME = 4;
    protected final Context appContext;
    protected final com.disney.wdpro.commons.utils.a appVersionUtils;
    private final o crashHelper;
    protected final Creator creator;
    private final ListServiceApiClient listServiceApiClient;
    private final ProductAssemblerApiClient productAssemblerApiClient;
    protected final RemoteConfiguration remoteConfiguration;
    protected final BookingApiSessionStore sessionStore;

    public static class Creator {
        private final BookingApiClient bookingApiClient;

        @Inject
        public Creator(BookingApiClient bookingApiClient) {
            this.bookingApiClient = bookingApiClient;
        }

        public BookingApiClient getBookingApiClient() {
            return this.bookingApiClient;
        }

        public CreateTicketOrderEvent newCreateTicketOrderEvent(TicketOrderForm ticketOrderForm, DataStatus dataStatus) {
            return new CreateTicketOrderEvent(ticketOrderForm, dataStatus);
        }

        public PurchaseTicketOrderEvent newPurchaseTicketOrderEvent(TicketOrderForm ticketOrderForm, DataStatus dataStatus) {
            return new PurchaseTicketOrderEvent(ticketOrderForm, dataStatus);
        }
    }

    @Inject
    public GeneralTicketSalesCheckoutManagerImpl(Context context, Creator creator, BookingApiSessionStore bookingApiSessionStore, o oVar, ProductAssemblerApiClient productAssemblerApiClient, ListServiceApiClient listServiceApiClient, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        this.appContext = context;
        this.creator = creator;
        this.sessionStore = bookingApiSessionStore;
        this.crashHelper = oVar;
        this.productAssemblerApiClient = productAssemblerApiClient;
        this.listServiceApiClient = listServiceApiClient;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    private void createAndSaveOrderResponse(TicketOrderForm ticketOrderForm, ProductCategoryDetails productCategoryDetails) throws JsonParseException, IOException {
        TicketOrderResponse ticketOrderResponseCreateOrderWithProducts = this.creator.getBookingApiClient().createOrderWithProducts(ticketOrderForm, productCategoryDetails);
        this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, "BookingServiceOrders");
        if (ticketOrderResponseCreateOrderWithProducts == null) {
            throw new JsonParseException("Failed to parse response from server: createOrderResponse");
        }
        BookingApiSession bookingApiSession = new BookingApiSession(ticketOrderResponseCreateOrderWithProducts, ticketOrderForm);
        bookingApiSession.setCurrentBookingStatus(ticketOrderResponseCreateOrderWithProducts.getBookingStatus());
        if (!bookingApiSession.mapOrderItemsToLocalTickets(ticketOrderForm)) {
            throw new JsonParseException("Order did not return the expected tickets");
        }
        this.sessionStore.writeApiSession(bookingApiSession.getFormId(), bookingApiSession);
    }

    private String createGuestFirstNames(TicketOrderForm ticketOrderForm) {
        e1 usersWithAssignedTickets = ticketOrderForm.getUsersWithAssignedTickets();
        ArrayList arrayListI = n1.i();
        d3 d3VarJ = usersWithAssignedTickets.j();
        while (d3VarJ.hasNext()) {
            UserDataContainer userDataContainer = (UserDataContainer) d3VarJ.next();
            String str = (String) userDataContainer.getPersonName().getGuestName().h();
            if (!y.b(str)) {
                arrayListI.add(str);
            }
            p firstName = userDataContainer.getPersonName().getFirstName();
            if (firstName.d()) {
                arrayListI.add((String) firstName.c());
            }
        }
        return l.k(",").f(arrayListI);
    }

    private String createGuestLastNames(TicketOrderForm ticketOrderForm) {
        e1 usersWithAssignedTickets = ticketOrderForm.getUsersWithAssignedTickets();
        ArrayList arrayListI = n1.i();
        d3 d3VarJ = usersWithAssignedTickets.j();
        while (d3VarJ.hasNext()) {
            UserDataContainer userDataContainer = (UserDataContainer) d3VarJ.next();
            String str = (String) userDataContainer.getPersonName().getGuestName().h();
            if (!y.b(str)) {
                arrayListI.add(str);
            }
            p lastName = userDataContainer.getPersonName().getLastName();
            if (lastName.d()) {
                arrayListI.add((String) lastName.c());
            }
        }
        return l.k(",").f(arrayListI);
    }

    private SelectedTicketProducts fetchFPSelectedTickets(String str, ProductCategoryDetails productCategoryDetails, DestinationId destinationId, Calendar calendar, int i, WebStoreId webStoreId, AffiliationType affiliationType, String str2) throws JsonParseException, IOException {
        TicketAssemblerResponse ticketProducts = this.productAssemblerApiClient.getTicketProducts(productCategoryDetails.getProductCategoryType(), destinationId, webStoreId, n1.l(new String[]{affiliationType.getId()}), str, calendar, Boolean.TRUE.equals(this.remoteConfiguration.getAsType("useLexVASForCommerce", Boolean.class)), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAllGuestResidentOffersAndroid", String.class), false));
        return new TicketProductServiceResponseImpl(ticketProducts).getSelectedTicketProducts(TicketProductParameters.builder().setTicketProductType(new TicketProductType((String) productCategoryDetails.getProductIds().iterator().next())).setDiscountGroupType(str2).setNumberOfDays(1).setNumAllAgesTickets(i).build());
    }

    private TicketOrderForm populateOrderBuilderForUpgrades(TicketOrderFormImpl ticketOrderFormImpl, SelectedTicketProducts selectedTicketProducts, List<TicketUpgradeEntitlement> list) {
        TicketOrderFormImpl.Builder builderWithOldTicketOrderForm = new TicketOrderFormImpl.Builder(selectedTicketProducts.getWebStoreId(), selectedTicketProducts.getProductCategoryType()).withOldTicketOrderForm(ticketOrderFormImpl);
        builderWithOldTicketOrderForm.setTicketDisplayName((DisplayNames) selectedTicketProducts.getTicketDisplayNames().h());
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<TicketUpgradeEntitlement> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new TicketItem.TicketItemBuilder().withProductInstanceId((String) selectedTicketProducts.getAllAgesProductInstanceId().c()).withCategoryId((String) selectedTicketProducts.getAllAgesCategoryId().c()).withDtiStoreId(selectedTicketProducts.getDtiStoreId()).withEntitlementId(it.next().getEntitlementId()).build());
            }
            builderWithOldTicketOrderForm.addTickets(arrayList);
        }
        return builderWithOldTicketOrderForm.build();
    }

    private TicketOrderResponse tryPollingAfterTimeout(String str, String str2, Calendar calendar, ProductCategoryType productCategoryType) {
        String str3;
        String str4;
        Calendar calendar2;
        ProductCategoryType productCategoryType2;
        BookingApiClient bookingApiClient = this.creator.getBookingApiClient();
        TicketOrderResponse ticketOrderResponse = null;
        int i = 0;
        while (i < MAX_POLLING_ATTEMPTS && ticketOrderResponse == null) {
            try {
                TimeUnit.SECONDS.sleep(4L);
                str3 = str;
                str4 = str2;
                calendar2 = calendar;
                productCategoryType2 = productCategoryType;
                try {
                    TicketOrderResponse ticketOrderResponseFetchOrder = bookingApiClient.fetchOrder(str3, str4, false, calendar2, productCategoryType2);
                    if (ticketOrderResponseFetchOrder != null && ticketOrderResponseFetchOrder.getBookingStatus() != BookingStatus.IN_PROGRESS) {
                        ticketOrderResponse = ticketOrderResponseFetchOrder;
                    }
                } catch (IOException e) {
                    e = e;
                    this.crashHelper.logHandledException(e);
                } catch (InterruptedException e2) {
                    e = e2;
                    this.crashHelper.logHandledException(e);
                } catch (Exception e3) {
                    e = e3;
                    this.crashHelper.logHandledException(e);
                }
            } catch (IOException e4) {
                e = e4;
                str3 = str;
                str4 = str2;
                calendar2 = calendar;
                productCategoryType2 = productCategoryType;
            } catch (InterruptedException e5) {
                e = e5;
                str3 = str;
                str4 = str2;
                calendar2 = calendar;
                productCategoryType2 = productCategoryType;
            } catch (Exception e6) {
                e = e6;
                str3 = str;
                str4 = str2;
                calendar2 = calendar;
                productCategoryType2 = productCategoryType;
            }
            i++;
            str = str3;
            str2 = str4;
            calendar = calendar2;
            productCategoryType = productCategoryType2;
        }
        return ticketOrderResponse;
    }

    @Override // com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager
    public boolean cancelOldOrders(String str, Calendar calendar) {
        try {
            Iterator<String> it = this.sessionStore.getAllIds().iterator();
            while (it.hasNext()) {
                BookingApiSession apiSession = this.sessionStore.readApiSession(it.next());
                if (str != null && apiSession != null) {
                    try {
                        this.creator.getBookingApiClient().cancelOrder(str, calendar, apiSession);
                        this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, "DeleteBookingServiceOrders");
                    } catch (IOException e) {
                        this.crashHelper.logHandledException(e);
                    }
                }
            }
        } catch (Exception e2) {
            this.crashHelper.logHandledException(e2);
        }
        this.sessionStore.clear();
        return true;
    }

    @Override // com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager
    @UIEvent
    public synchronized CreateTicketOrderEvent createTicketOrder(TicketOrderForm ticketOrderForm, ProductCategoryDetails productCategoryDetails) {
        CreateTicketOrderEvent createTicketOrderEventNewCreateTicketOrderEvent;
        createTicketOrderEventNewCreateTicketOrderEvent = this.creator.newCreateTicketOrderEvent(ticketOrderForm, DataStatus.FAIL);
        try {
            s.t(ticketOrderForm, "order must not be null");
            s.e(ticketOrderForm instanceof TicketOrderFormImpl, "Unexpected order type");
            try {
                try {
                    createAndSaveOrderResponse(ticketOrderForm, productCategoryDetails);
                    createTicketOrderEventNewCreateTicketOrderEvent.setResult(DataStatus.SUCCESS);
                } catch (IOException e) {
                    this.crashHelper.logHandledException(e);
                    createTicketOrderEventNewCreateTicketOrderEvent.setException(e);
                } catch (Exception e2) {
                    this.crashHelper.logHandledException(e2);
                    createTicketOrderEventNewCreateTicketOrderEvent.setException(e2);
                }
            } catch (JsonParseException e3) {
                this.crashHelper.logHandledException(e3);
                createTicketOrderEventNewCreateTicketOrderEvent.setException(e3);
            } catch (j0 e4) {
                this.crashHelper.logHandledException(e4);
                createTicketOrderEventNewCreateTicketOrderEvent.setException(e4);
            }
        } catch (RuntimeException e5) {
            this.crashHelper.logHandledException(e5);
            createTicketOrderEventNewCreateTicketOrderEvent.setException(e5);
            return createTicketOrderEventNewCreateTicketOrderEvent;
        }
        return createTicketOrderEventNewCreateTicketOrderEvent;
    }

    @Override // com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager
    @UIEvent
    public synchronized FetchFPTicketEvent fetchFPTicketsAndCreateUpgradeTicketOrder(TicketOrderForm ticketOrderForm, String str, DestinationId destinationId, WebStoreId webStoreId, AffiliationType affiliationType, String str2, ProductCategoryDetails productCategoryDetails, List<TicketUpgradeEntitlement> list, Calendar calendar) {
        FetchFPTicketEvent fetchFPTicketEvent;
        try {
            try {
                s.t(ticketOrderForm, "order must not be null");
                s.e(ticketOrderForm instanceof TicketOrderFormImpl, "Unexpected order type");
                SelectedTicketProducts selectedTicketProductsFetchFPSelectedTickets = fetchFPSelectedTickets(str, productCategoryDetails, destinationId, calendar, list.size(), webStoreId, affiliationType, str2);
                TicketOrderForm ticketOrderFormPopulateOrderBuilderForUpgrades = populateOrderBuilderForUpgrades((TicketOrderFormImpl) ticketOrderForm, selectedTicketProductsFetchFPSelectedTickets, list);
                createAndSaveOrderResponse(ticketOrderFormPopulateOrderBuilderForUpgrades, productCategoryDetails);
                fetchFPTicketEvent = new FetchFPTicketEvent(selectedTicketProductsFetchFPSelectedTickets, ticketOrderFormPopulateOrderBuilderForUpgrades);
            } catch (IOException e) {
                fetchFPTicketEvent = new FetchFPTicketEvent((SelectedTicketProducts) null, (TicketOrderForm) null);
                fetchFPTicketEvent.setException(e);
            }
        } catch (JsonParseException e2) {
            fetchFPTicketEvent = new FetchFPTicketEvent((SelectedTicketProducts) null, (TicketOrderForm) null);
            fetchFPTicketEvent.setException(e2);
        } catch (Exception e3) {
            fetchFPTicketEvent = new FetchFPTicketEvent((SelectedTicketProducts) null, (TicketOrderForm) null);
            fetchFPTicketEvent.setException(e3);
        }
        return fetchFPTicketEvent;
    }

    @Override // com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager
    public p<String> getCalendarIds(Long l) {
        s.t(l, "ticketOrderFormId == null");
        BookingApiSession apiSession = this.sessionStore.readApiSession(l.longValue());
        if (apiSession != null) {
            return apiSession.getCalendarIds();
        }
        throw new IllegalArgumentException("BookingApiSession was not found");
    }

    @Override // com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager
    public BookingStatus getCurrentBookingStatus(TicketOrderForm ticketOrderForm) throws IllegalArgumentException {
        s.t(ticketOrderForm, "TicketOrderForm == null");
        BookingApiSession apiSession = this.sessionStore.readApiSession(ticketOrderForm.getFormId());
        if (apiSession != null) {
            return apiSession.getCurrentBookingStatus();
        }
        throw new IllegalArgumentException("Order was not found.");
    }

    public String getOrderId(Long l) throws IllegalArgumentException {
        s.t(l, "ticketOrderFormId == null");
        BookingApiSession apiSession = this.sessionStore.readApiSession(l.longValue());
        if (apiSession != null) {
            return apiSession.getOrderId();
        }
        throw new IllegalArgumentException("BookingApiSession was not found");
    }

    @Override // com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager
    public PurchaseConfirmation getPurchaseConfirmation(Long l) throws IllegalArgumentException {
        s.t(l, "ticketOrderFormId == null");
        BookingApiSession apiSession = this.sessionStore.readApiSession(l.longValue());
        if (apiSession == null) {
            throw new IllegalArgumentException("Order was not found");
        }
        TicketOrderResponse purchaseTicketOrderResponse = apiSession.getPurchaseTicketOrderResponse();
        Price total = purchaseTicketOrderResponse.getPricing().getTotal();
        Calendar calendar = purchaseTicketOrderResponse.getBookingDate().d() ? (Calendar) purchaseTicketOrderResponse.getBookingDate().c() : Calendar.getInstance();
        BookingStatus currentBookingStatus = apiSession.getCurrentBookingStatus();
        String orderId = apiSession.getOrderId();
        PurchaseConfirmation.Builder builder = new PurchaseConfirmation.Builder();
        builder.setSelectedDeliveryOption((DeliveryOption) getSelectedDeliveryOption(l).h()).setOrderId(orderId).setPaymentCard((PaymentUsed) purchaseTicketOrderResponse.getPaymentUsed().h()).setAmountPaid(total).setBookingDate(calendar).setBookingStatus(currentBookingStatus).setTicketEntitlements((v0) purchaseTicketOrderResponse.getTicketEntitlements().h()).setConfirmationEmail(purchaseTicketOrderResponse.getConfirmationEmail()).setTieredTicketCalendarMap((TieredTicketCalendarMap) purchaseTicketOrderResponse.getCalendars().h()).setCalendarNamesMap((Map) purchaseTicketOrderResponse.getCalendarNames().h()).setOrderItems(purchaseTicketOrderResponse.getOrderItems()).setConfirmationPolicy((List) purchaseTicketOrderResponse.getConfirmationPolicies().h()).setMonthlyPrice(purchaseTicketOrderResponse.isGuestOnMonthlyPaymentPlan() ? ((MonthlyPaymentAmount) purchaseTicketOrderResponse.getMonthlyPaymentAmount().c()).getPrice() : null);
        return builder.build();
    }

    public p<DeliveryOption> getSelectedDeliveryOption(Long l) throws IllegalArgumentException {
        s.t(l, "ticketOrderFormId == null");
        BookingApiSession apiSession = this.sessionStore.readApiSession(l.longValue());
        if (apiSession == null || !(apiSession.getCurrentBookingStatus() == BookingStatus.BOOKED || apiSession.getCurrentBookingStatus() == BookingStatus.PENDED)) {
            throw new IllegalArgumentException("Order was not found or Booking status was neither booked nor pended");
        }
        return p.b(apiSession.getSelectedDeliveryOption());
    }

    @Override // com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager
    @UIEvent
    public synchronized PurchaseTicketOrderEvent purchaseTicketOrder(TicketOrderForm ticketOrderForm, HashMap<SupportedPaymentType, Class<?>> map, ProductCategoryDetails productCategoryDetails) {
        TicketOrderResponse ticketOrderResponseTryPollingAfterTimeout = null;
        try {
            s.t(ticketOrderForm, "order must not be null");
            s.e(ticketOrderForm instanceof TicketOrderFormImpl, "Unexpected order type");
            Set setValidateForPurchase = ticketOrderForm.validateForPurchase(map.keySet());
            s.e(setValidateForPurchase.isEmpty(), "Validation Error(s): " + setValidateForPurchase.toString());
            BookingApiSession apiSession = this.sessionStore.readApiSession(ticketOrderForm.getFormId());
            PurchaseTicketOrderEvent purchaseTicketOrderEventNewPurchaseTicketOrderEvent = this.creator.newPurchaseTicketOrderEvent(ticketOrderForm, DataStatus.FAIL);
            BookingApiClient bookingApiClient = this.creator.getBookingApiClient();
            String iSO3Country = "";
            try {
                iSO3Country = this.appContext.getResources().getConfiguration().locale.getISO3Country();
            } catch (Exception unused) {
            }
            try {
                try {
                    try {
                        try {
                            boolean zIsDirtyWordFoundInText = this.listServiceApiClient.isDirtyWordFoundInText(createGuestFirstNames(ticketOrderForm));
                            boolean zIsDirtyWordFoundInText2 = this.listServiceApiClient.isDirtyWordFoundInText(createGuestLastNames(ticketOrderForm));
                            this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, "DirtyWordCheck");
                            if (zIsDirtyWordFoundInText2) {
                                throw new DirtyWordFoundException(this.appContext.getString(R.string.dirty_word_found_in_last_name));
                            }
                            if (zIsDirtyWordFoundInText) {
                                throw new DirtyWordFoundException(this.appContext.getString(R.string.dirty_word_found_in_first_name));
                            }
                            ticketOrderResponseTryPollingAfterTimeout = bookingApiClient.expressCheckout(ticketOrderForm, apiSession, iSO3Country, productCategoryDetails);
                            this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, "BookingServiceUpdateAndSubmit");
                            if (ticketOrderResponseTryPollingAfterTimeout == null) {
                                return purchaseTicketOrderEventNewPurchaseTicketOrderEvent;
                            }
                            apiSession.setPurchaseTicketOrderResponse(ticketOrderResponseTryPollingAfterTimeout);
                            apiSession.setCurrentBookingStatus(ticketOrderResponseTryPollingAfterTimeout.getBookingStatus());
                            this.sessionStore.writeApiSession(apiSession.getFormId(), apiSession);
                            purchaseTicketOrderEventNewPurchaseTicketOrderEvent.setResult(DataStatus.SUCCESS);
                            return purchaseTicketOrderEventNewPurchaseTicketOrderEvent;
                        } catch (SocketTimeoutException e) {
                            this.crashHelper.logHandledException(e);
                            ticketOrderResponseTryPollingAfterTimeout = tryPollingAfterTimeout(ticketOrderForm.getSessionId(), apiSession.getOrderId(), (Calendar) ticketOrderForm.getSellableOnDate().h(), ticketOrderForm.getProductCategoryType());
                            if (ticketOrderResponseTryPollingAfterTimeout == null) {
                                purchaseTicketOrderEventNewPurchaseTicketOrderEvent.setException(e);
                            }
                        }
                    } catch (j0 e2) {
                        this.crashHelper.logHandledException(e2);
                        ticketOrderResponseTryPollingAfterTimeout = e2.getStatusCode() == 409 ? tryPollingAfterTimeout(ticketOrderForm.getSessionId(), apiSession.getOrderId(), (Calendar) ticketOrderForm.getSellableOnDate().h(), ticketOrderForm.getProductCategoryType()) : null;
                        if (ticketOrderResponseTryPollingAfterTimeout == null) {
                            purchaseTicketOrderEventNewPurchaseTicketOrderEvent.setException(e2);
                        }
                    }
                } catch (Exception e3) {
                    this.crashHelper.logHandledException(e3);
                    purchaseTicketOrderEventNewPurchaseTicketOrderEvent.setException(e3);
                } catch (JsonParseException e4) {
                    this.crashHelper.logHandledException(e4);
                    purchaseTicketOrderEventNewPurchaseTicketOrderEvent.setException(e4);
                }
            } catch (IOException e5) {
                this.crashHelper.logHandledException(e5);
                purchaseTicketOrderEventNewPurchaseTicketOrderEvent.setException(e5);
            } catch (DirtyWordFoundException e6) {
                this.crashHelper.logHandledException(e6);
                purchaseTicketOrderEventNewPurchaseTicketOrderEvent.setException(e6);
            }
        } catch (RuntimeException e7) {
            this.crashHelper.logHandledException(e7);
            PurchaseTicketOrderEvent purchaseTicketOrderEventNewPurchaseTicketOrderEvent2 = this.creator.newPurchaseTicketOrderEvent(null, DataStatus.FAIL);
            purchaseTicketOrderEventNewPurchaseTicketOrderEvent2.setException(e7);
            return purchaseTicketOrderEventNewPurchaseTicketOrderEvent2;
        }
    }

    @Override // com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager
    public void removeSessionFromStorage(long j) {
        this.sessionStore.deleteAPISession(j);
    }

    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public GeneralTicketSalesCheckoutManager m1noCache() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }

    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public GeneralTicketSalesCheckoutManager m2preload() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }
}
