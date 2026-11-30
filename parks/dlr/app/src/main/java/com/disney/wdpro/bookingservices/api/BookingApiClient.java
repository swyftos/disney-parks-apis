package com.disney.wdpro.bookingservices.api;

import com.disney.wdpro.bookingservices.CacheRegion;
import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.bookingservices.checkout.models.ContractResponse;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.exception.ModelFactoryException;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.Calendar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J<\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH'J*\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH&J*\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/bookingservices/api/BookingApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "createOrder", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;", "checkoutBody", "Lcom/disney/wdpro/bookingservices/model/CheckoutBody;", "pathExtension", "", "sessionId", "sellableOnDate", "Ljava/util/Calendar;", CheckoutConstants.SWID, "appWidgetEnabled", "", "expressCheckout", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel;", "request", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest;", CheckoutConstants.ANALYTICS_ORDER_ID, "fetchContract", "Lcom/disney/wdpro/bookingservices/checkout/models/ContractResponse;", "expressCheckoutRequest", "validatePricing", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BookingApiClient extends CacheContextModifier<BookingApiClient> {
    @Cacheable(region = CacheRegion.COMMERCE_BOOKING_SERVICES)
    @NotNull
    CreateOrderModel createOrder(@NotNull CheckoutBody checkoutBody, @Nullable String pathExtension, @NotNull String sessionId, @Nullable Calendar sellableOnDate, @NotNull String swid, boolean appWidgetEnabled) throws JsonParseException, IOException, ModelFactoryException;

    @NotNull
    ExpressCheckoutModel expressCheckout(@NotNull ExpressCheckoutRequest request, @NotNull String sessionId, @NotNull String orderId, @Nullable Calendar sellableOnDate) throws JsonParseException, IOException, ModelFactoryException;

    @NotNull
    ContractResponse fetchContract(@NotNull ExpressCheckoutRequest expressCheckoutRequest, @NotNull String sessionId, @NotNull String orderId, @Nullable Calendar sellableOnDate) throws JsonParseException, IOException;

    @NotNull
    CreateOrderModel validatePricing(@NotNull String orderId, @NotNull String sessionId) throws JsonParseException, IOException;
}
