package com.disney.wdpro.ticket_sales_managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.payment.CardPaymentMethod;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.TotalDepositDue;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserData;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentCard;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_base_lib.business.httpclient.ConversationIdInterceptor;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.utils.ServiceDateFormatter;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiClient;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiCreateOrderRequest;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiExpressCheckoutRequest;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiSession;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.CancelOrderEvent;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.TicketSalesHttpHeader;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ContractResponse;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.GuestEntry.ApUpgradesGuestEntry;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.GuestEntry.GeneralAdmissionGuestEntry;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.GuestEntry.IGuestEntry;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.TicketOrderResponse;
import com.disney.wdpro.ticket_sales_booking_lib.business.utils.ResponseUtils;
import com.google.common.base.y;
import com.google.common.collect.h1;
import com.google.common.collect.i3;
import com.google.common.collect.q1;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes13.dex */
public class TicketSalesBookingApiClientImpl implements BookingApiClient {
    private o crashHelper;
    private final ServiceDateFormatter dateFormatter;
    private final x httpApiClient;
    private final n parkAppConfiguration;
    private final TicketSalesEnvironment ticketSalesEnvironment;
    private final TicketSalesHttpHeader ticketSalesHttpHeader;

    /* JADX INFO: renamed from: com.disney.wdpro.ticket_sales_managers.TicketSalesBookingApiClientImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType;

        static {
            int[] iArr = new int[ProductCategoryType.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType = iArr;
            try {
                iArr[ProductCategoryType.ANNUAL_PASS_RENEWALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.ANNUAL_PASS_UPGRADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.MAX_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.ANNUAL_PASS_SALES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Inject
    public TicketSalesBookingApiClientImpl(x xVar, TicketSalesEnvironment ticketSalesEnvironment, n nVar, TicketSalesHttpHeader ticketSalesHttpHeader, o oVar) {
        this(xVar, ticketSalesEnvironment, new ServiceDateFormatter(new com.disney.wdpro.commons.x(TimeZone.getTimeZone("Zulu"), Locale.US)), nVar, ticketSalesHttpHeader, oVar);
    }

    private void addFlatTickets(BookingApiCreateOrderRequest.Builder builder, TicketOrderForm ticketOrderForm) {
        int ticketCount = ticketOrderForm.getTicketCount();
        for (int i = 0; i < ticketCount; i++) {
            TicketItem ticket = ticketOrderForm.getTicket(i);
            builder.addTicketProduct(ticket.getProductInstanceId(), 1, ticket.getDtiStoreId(), ticket.getCategoryId(), ticket.getMediaId(), ticket.getEntitlementId(), ticket.getAvatarImageUrl(), ticket.getGuestId(), ticket.getGuestIdType());
        }
    }

    private void addTicketsGroupByProductInstanceIds(BookingApiCreateOrderRequest.Builder builder, TicketOrderForm ticketOrderForm) {
        com.google.common.collect.o oVarK = com.google.common.collect.o.K();
        int ticketCount = ticketOrderForm.getTicketCount();
        for (int i = 0; i < ticketCount; i++) {
            TicketItem ticket = ticketOrderForm.getTicket(i);
            oVarK.put(ticket.getProductInstanceId(), ticket);
        }
        for (String str : oVarK.keySet()) {
            ArrayList arrayListJ = q1.j(oVarK.get(str));
            TicketItem ticketItem = (TicketItem) arrayListJ.get(0);
            builder.addTicketProduct(str, arrayListJ.size(), ticketItem.getDtiStoreId(), ticketItem.getCategoryId(), ticketItem.getMediaId());
        }
    }

    private BookingApiExpressCheckoutRequest getBookingApiExpressCheckoutRequest(TicketOrderForm ticketOrderForm, BookingApiSession bookingApiSession, String str, ProductCategoryDetails productCategoryDetails) {
        PaymentCard paymentCard;
        BookingApiExpressCheckoutRequest.Builder builder = BookingApiExpressCheckoutRequest.builder();
        h1 usersWithAssignedTickets = ticketOrderForm.getUsersWithAssignedTickets();
        UserData userDataFromContainer = ((UserDataContainer) ticketOrderForm.getPurchaser().c()).getUserDataFromContainer();
        String str2 = (String) userDataFromContainer.getSwid().c();
        PersonName name = userDataFromContainer.getName();
        i3 i3VarJ = usersWithAssignedTickets.j();
        int i = 0;
        while (i3VarJ.hasNext()) {
            UserDataContainer userDataContainer = (UserDataContainer) i3VarJ.next();
            UserData userDataFromContainer2 = userDataContainer.getUserDataFromContainer();
            ArrayList arrayListI = q1.i();
            boolean zEquals = userDataFromContainer2.getSwid().d() ? ((String) userDataFromContainer2.getSwid().c()).equals(str2) : false;
            i3 i3VarJ2 = ticketOrderForm.getTicketsAssignedToUser(userDataContainer).j();
            while (i3VarJ2.hasNext()) {
                arrayListI.add(bookingApiSession.getRemoteOrderItemIdForLocalTicketItem((TicketItem) i3VarJ2.next()));
            }
            builder.addGuest(getGuestEntry(userDataFromContainer2, zEquals, Integer.toString(i), arrayListI, (String) userDataContainer.getPersonName().getGuestName().h(), productCategoryDetails));
            i++;
        }
        builder.setPurchaserName(name);
        Price total = bookingApiSession.getCreateOrderResponse().isGuestOnMonthlyPaymentPlan() ? ((TotalDepositDue) bookingApiSession.getCreateOrderResponse().getTotalDepositDue().c()).getTotal() : bookingApiSession.getCreateOrderResponse().getPricing().getTotal();
        String str3 = (String) userDataFromContainer.getEmail().h();
        String bookingTermsAndConditionsId = bookingApiSession.getBookingTermsAndConditionsId();
        if (y.b(bookingTermsAndConditionsId)) {
            throw new IllegalStateException("Booking Terms and Conditions Id is required to process order but is missing.");
        }
        Phone paymentBillingPhone = ticketOrderForm.getPaymentBillingPhone();
        CardPaymentMethod cardPaymentMethod = null;
        if (ticketOrderForm.getPaymentCard().d()) {
            paymentCard = (PaymentCard) ticketOrderForm.getPaymentCard().c();
        } else if (ticketOrderForm.getCardPaymentMethod().d()) {
            cardPaymentMethod = (CardPaymentMethod) ticketOrderForm.getCardPaymentMethod().c();
            paymentCard = null;
        } else {
            paymentCard = null;
        }
        builder.addPayment(paymentCard, cardPaymentMethod, str3, total, paymentBillingPhone, ticketOrderForm.isCreditCardScanned()).addEmail(str3, str3).setBookingTermsAndConditions(bookingTermsAndConditionsId).setGeoLocationCountry(str);
        return builder.build();
    }

    private IGuestEntry getGuestEntry(UserData userData, boolean z, String str, List<String> list, String str2, ProductCategoryDetails productCategoryDetails) {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[productCategoryDetails.getProductCategoryType().ordinal()];
        return (i == 2 || i == 4) ? new ApUpgradesGuestEntry(userData, z, str, list) : new GeneralAdmissionGuestEntry(userData, z, str, list, str2);
    }

    public CancelOrderEvent cancelOrder(String str, Calendar calendar, BookingApiSession bookingApiSession) throws IOException {
        String orderId = bookingApiSession.getOrderId();
        String zuluDateStringForServiceRequest = this.dateFormatter.getZuluDateStringForServiceRequest(calendar);
        l.d dVarD = this.httpApiClient.b(this.ticketSalesEnvironment.getTicketSalesCancelOrderUrl(), Void.class).b().t("User-Agent", this.ticketSalesHttpHeader.getHttpHeader()).x(new ConversationIdInterceptor(str)).f(orderId).d();
        if (!y.b(zuluDateStringForServiceRequest)) {
            dVarD.t("X-Disney-Internal-SystemDateOverride", zuluDateStringForServiceRequest);
        }
        j0 j0VarG = j0.s(this.ticketSalesEnvironment.getTicketSalesCancelOrderUrl()).a().a(orderId).g();
        HashMap map = new HashMap();
        map.put("flow", "Checkout");
        map.put("endpoint", j0VarG.toString());
        this.crashHelper.trackTimedActionStart("DeleteBookingServiceOrders", map);
        e0 e0VarI = null;
        try {
            e0VarI = dVarD.i();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, e);
        map.put("statusCode", Integer.valueOf(statusCode));
        if (!d.a(conversationIdHeader)) {
            map.put("conversationId", conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate("DeleteBookingServiceOrders", map);
        if (e == null) {
            return new CancelOrderEvent();
        }
        throw e;
    }

    public TicketOrderResponse createOrderWithProducts(TicketOrderForm ticketOrderForm, ProductCategoryDetails productCategoryDetails) throws JsonParseException, IOException {
        BookingApiCreateOrderRequest.Builder builder = BookingApiCreateOrderRequest.builder();
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[productCategoryDetails.getProductCategoryType().ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            addFlatTickets(builder, ticketOrderForm);
        } else {
            addTicketsGroupByProductInstanceIds(builder, ticketOrderForm);
        }
        String sessionId = ticketOrderForm.getSessionId();
        Calendar calendar = (Calendar) ticketOrderForm.getSellableOnDate().h();
        String zuluDateStringForServiceRequest = this.dateFormatter.getZuluDateStringForServiceRequest(calendar);
        builder.setDestinationId(ticketOrderForm.getDestinationId()).setWebStoreId(ticketOrderForm.getWebStoreId().getId()).setPurchaserSwid(ticketOrderForm.getPurchaserSwid()).setIsGuestOnPaymentPlan(ticketOrderForm.isGuestOnPaymentPlan());
        BookingApiCreateOrderRequest bookingApiCreateOrderRequestBuild = builder.build();
        String ticketSalesCreateOrderUrl = this.ticketSalesEnvironment.getTicketSalesCreateOrderUrl();
        l.d dVarY = this.httpApiClient.d(ticketSalesCreateOrderUrl, TicketOrderResponse.class).b().m().p(bookingApiCreateOrderRequestBuild).t("User-Agent", this.ticketSalesHttpHeader.getHttpHeader()).x(new ConversationIdInterceptor(sessionId)).r(h0.class).y(TicketOrderResponse.getDecoder(sessionId, calendar, ticketOrderForm.getProductCategoryType()));
        if (!y.b(zuluDateStringForServiceRequest)) {
            dVarY.t("X-Disney-Internal-SystemDateOverride", zuluDateStringForServiceRequest);
        }
        j0 j0VarG = j0.s(ticketSalesCreateOrderUrl).a().g();
        HashMap map = new HashMap();
        map.put("flow", "Checkout");
        map.put("endpoint", j0VarG.toString());
        this.crashHelper.trackTimedActionStart("BookingServiceOrders", map);
        e0 e0VarI = null;
        try {
            e0VarI = dVarY.i();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, e);
        map.put("statusCode", Integer.valueOf(statusCode));
        if (!d.a(conversationIdHeader)) {
            map.put("conversationId", conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate("BookingServiceOrders", map);
        if (e != null) {
            throw e;
        }
        TicketOrderResponse ticketOrderResponse = (TicketOrderResponse) e0VarI.c();
        if (ticketOrderResponse != null) {
            return ticketOrderResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(e0VarI.d())));
    }

    public TicketOrderResponse expressCheckout(TicketOrderForm ticketOrderForm, BookingApiSession bookingApiSession, String str, ProductCategoryDetails productCategoryDetails) throws JsonParseException, IOException {
        BookingApiExpressCheckoutRequest bookingApiExpressCheckoutRequest = getBookingApiExpressCheckoutRequest(ticketOrderForm, bookingApiSession, str, productCategoryDetails);
        String str2 = String.format(this.ticketSalesEnvironment.getTicketSalesExpressCheckoutUrl(), bookingApiSession.getOrderId());
        String sessionId = ticketOrderForm.getSessionId();
        Calendar calendar = (Calendar) ticketOrderForm.getSellableOnDate().h();
        String zuluDateStringForServiceRequest = this.dateFormatter.getZuluDateStringForServiceRequest(calendar);
        l.d dVarY = this.httpApiClient.d(str2, TicketOrderResponse.class).b().m().p(bookingApiExpressCheckoutRequest).t("User-Agent", this.ticketSalesHttpHeader.getHttpHeader()).x(new ConversationIdInterceptor(sessionId)).w(BookingApiExpressCheckoutRequest.getEncoder()).y(TicketOrderResponse.getDecoder(sessionId, calendar, ticketOrderForm.getProductCategoryType()));
        if (!y.b(zuluDateStringForServiceRequest)) {
            dVarY.t("X-Disney-Internal-SystemDateOverride", zuluDateStringForServiceRequest);
        }
        j0 j0VarG = j0.s(str2).a().g();
        HashMap map = new HashMap();
        map.put("flow", "Checkout");
        map.put("endpoint", j0VarG.toString());
        this.crashHelper.trackTimedActionStart("BookingServiceUpdateAndSubmit", map);
        e0 e0VarI = null;
        try {
            e0VarI = dVarY.i();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, e);
        map.put("statusCode", Integer.valueOf(statusCode));
        if (!d.a(conversationIdHeader)) {
            map.put("conversationId", conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate("BookingServiceUpdateAndSubmit", map);
        if (e != null) {
            throw e;
        }
        TicketOrderResponse ticketOrderResponse = (TicketOrderResponse) e0VarI.c();
        if (ticketOrderResponse != null) {
            return ticketOrderResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(e0VarI.d())));
    }

    public ContractResponse fetchContract(TicketOrderForm ticketOrderForm, BookingApiSession bookingApiSession, String str, String str2, ProductCategoryDetails productCategoryDetails) throws JsonParseException, IOException {
        BookingApiExpressCheckoutRequest bookingApiExpressCheckoutRequest = getBookingApiExpressCheckoutRequest(ticketOrderForm, bookingApiSession, str, productCategoryDetails);
        String orderId = bookingApiSession.getOrderId();
        String sessionId = ticketOrderForm.getSessionId();
        String str3 = String.format(this.ticketSalesEnvironment.getTicketSalesMonthlyContractUrl(), orderId);
        l.d dVarY = this.httpApiClient.d(str3, ContractResponse.class).b().t("Accept", "application/json").m().p(bookingApiExpressCheckoutRequest).t("User-Agent", this.ticketSalesHttpHeader.getHttpHeader()).x(new ConversationIdInterceptor(sessionId)).y(new h.a());
        if (!y.b(str2)) {
            dVarY.t("X-Disney-Internal-SystemDateOverride", str2);
        }
        j0 j0VarG = j0.s(str3).a().g();
        HashMap map = new HashMap();
        map.put("flow", "Checkout");
        map.put("endpoint", j0VarG.toString());
        this.crashHelper.trackTimedActionStart("ViewAndSignAgreementContactPreview", map);
        e0 e0VarI = null;
        try {
            e0VarI = dVarY.i();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, e);
        map.put("statusCode", Integer.valueOf(statusCode));
        if (!d.a(conversationIdHeader)) {
            map.put("conversationId", conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate("ViewAndSignAgreementContactPreview", map);
        if (e == null) {
            return (ContractResponse) e0VarI.c();
        }
        throw e;
    }

    public TicketOrderResponse fetchOrder(String str, String str2, boolean z, Calendar calendar, ProductCategoryType productCategoryType) throws IOException {
        String ticketSalesCreateOrderUrl = this.ticketSalesEnvironment.getTicketSalesCreateOrderUrl();
        String zuluDateStringForServiceRequest = this.dateFormatter.getZuluDateStringForServiceRequest(calendar);
        l.d dVarY = this.httpApiClient.c(ticketSalesCreateOrderUrl, TicketOrderResponse.class).b().f(str2).m().t("User-Agent", this.ticketSalesHttpHeader.getHttpHeader()).x(new ConversationIdInterceptor(str)).y(TicketOrderResponse.getDecoder(str, calendar, productCategoryType));
        if (!y.b(zuluDateStringForServiceRequest)) {
            dVarY.t("X-Disney-Internal-SystemDateOverride", zuluDateStringForServiceRequest);
        }
        return (TicketOrderResponse) dVarY.i().c();
    }

    TicketSalesBookingApiClientImpl(x xVar, TicketSalesEnvironment ticketSalesEnvironment, ServiceDateFormatter serviceDateFormatter, n nVar, TicketSalesHttpHeader ticketSalesHttpHeader, o oVar) {
        this.httpApiClient = xVar;
        this.ticketSalesEnvironment = ticketSalesEnvironment;
        this.dateFormatter = serviceDateFormatter;
        this.parkAppConfiguration = nVar;
        this.ticketSalesHttpHeader = ticketSalesHttpHeader;
        this.crashHelper = oVar;
    }
}
