package com.disney.wdpro.bookingservices.model.response;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.bookingservices.checkout.IdWithType;
import com.disney.wdpro.bookingservices.model.GuestType;
import com.disney.wdpro.bookingservices.model.Price;
import com.disney.wdpro.bookingservices.model.Pricing;
import com.disney.wdpro.bookingservices.model.PricingModal;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0006STUVWXBå\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00150\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017\u0012\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u00109\u001a\u00020\u0003HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\nHÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0015\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0017\u0010H\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014HÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u008b\u0002\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00150\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00142\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÆ\u0001J\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010OHÖ\u0003J\t\u0010P\u001a\u00020QHÖ\u0001J\t\u0010R\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010#R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b4\u00102R\u001f\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b5\u00100R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010#R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006Y"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;", "Ljava/io/Serializable;", CheckoutConstants.ANALYTICS_ORDER_ID, "", "orderItems", "", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$OrderItem;", "bookingTermsAndConditions", "status", "pricing", "Lcom/disney/wdpro/bookingservices/model/Pricing;", "generalPolicies", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$Policy;", "confirmationPolicies", "fastPassPolicies", "maxPassPolicies", "flexPolicies", "paymentSession", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$PaymentSession;", "guests", "", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$GuestInOrder;", "monthlyPaymentAmount", "Lcom/disney/wdpro/bookingservices/model/Price;", "downPaymentAmount", "totalDepositDue", "nameTitles", "confirmationRenewalsPolicies", "pricingModal", "Lcom/disney/wdpro/bookingservices/model/PricingModal;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Pricing;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$PaymentSession;Ljava/util/Map;Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;Ljava/util/Map;Ljava/util/List;Lcom/disney/wdpro/bookingservices/model/PricingModal;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItems", "()Ljava/util/List;", "getBookingTermsAndConditions", "getStatus", "getPricing", "()Lcom/disney/wdpro/bookingservices/model/Pricing;", "getGeneralPolicies", "getConfirmationPolicies", "getFastPassPolicies", "getMaxPassPolicies", "getFlexPolicies", "getPaymentSession", "()Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$PaymentSession;", "getGuests", "()Ljava/util/Map;", "getMonthlyPaymentAmount", "()Lcom/disney/wdpro/bookingservices/model/Price;", "getDownPaymentAmount", "getTotalDepositDue", "getNameTitles", "getConfirmationRenewalsPolicies", "getPricingModal", "()Lcom/disney/wdpro/bookingservices/model/PricingModal;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "", "other", "", "hashCode", "", "toString", "OrderItem", "TicketProductComponents", "Policy", "FastPassItem", "PaymentSession", "GuestInOrder", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateOrderModel implements Serializable {

    @NotNull
    private final String bookingTermsAndConditions;

    @NotNull
    private final List<Policy> confirmationPolicies;

    @NotNull
    private final List<Policy> confirmationRenewalsPolicies;

    @Nullable
    private final Price downPaymentAmount;

    @NotNull
    private final List<Policy> fastPassPolicies;

    @NotNull
    private final List<Policy> flexPolicies;

    @NotNull
    private final List<Policy> generalPolicies;

    @NotNull
    private final Map<String, GuestInOrder> guests;

    @NotNull
    private final List<Policy> maxPassPolicies;

    @Nullable
    private final Price monthlyPaymentAmount;

    @Nullable
    private final Map<String, String> nameTitles;

    @NotNull
    private final String orderId;

    @NotNull
    private final List<OrderItem> orderItems;

    @Nullable
    private final PaymentSession paymentSession;

    @NotNull
    private final Pricing pricing;

    @Nullable
    private final PricingModal pricingModal;

    @NotNull
    private final String status;

    @Nullable
    private final Price totalDepositDue;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002/0Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\tHÆ\u0003J\t\u0010&\u001a\u00020\u000fHÆ\u0003Ju\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00061"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$FastPassItem;", "Ljava/io/Serializable;", DineConstants.DEEP_LINK_PARAMETER_ID, "", "productTypeId", "validityStartDate", "name", "park", "policyIds", "", "facilities", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$FastPassItem$FacilityItem;", "guests", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$FastPassItem$GuestModel;", "unitPriceSubtotal", "Lcom/disney/wdpro/bookingservices/model/Price;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/bookingservices/model/Price;)V", "getId", "()Ljava/lang/String;", "getProductTypeId", "getValidityStartDate", "getName", "getPark", "getPolicyIds", "()Ljava/util/List;", "getFacilities", "getGuests", "getUnitPriceSubtotal", "()Lcom/disney/wdpro/bookingservices/model/Price;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FacilityItem", "GuestModel", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FastPassItem implements Serializable {

        @NotNull
        private final List<FacilityItem> facilities;

        @NotNull
        private final List<GuestModel> guests;

        @NotNull
        private final String id;

        @NotNull
        private final String name;

        @NotNull
        private final String park;

        @NotNull
        private final List<String> policyIds;

        @NotNull
        private final String productTypeId;

        @NotNull
        private final Price unitPriceSubtotal;

        @NotNull
        private final String validityStartDate;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$FastPassItem$FacilityItem;", "Ljava/io/Serializable;", DineConstants.DEEP_LINK_PARAMETER_ID, "", "name", "parkId", "endDateTime", "startDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getParkId", "getEndDateTime", "getStartDateTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FacilityItem implements Serializable {

            @NotNull
            private final String endDateTime;

            @NotNull
            private final String id;

            @NotNull
            private final String name;

            @NotNull
            private final String parkId;

            @NotNull
            private final String startDateTime;

            public FacilityItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
                Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(str2, "name");
                Intrinsics.checkNotNullParameter(str3, "parkId");
                Intrinsics.checkNotNullParameter(str4, "endDateTime");
                Intrinsics.checkNotNullParameter(str5, "startDateTime");
                this.id = str;
                this.name = str2;
                this.parkId = str3;
                this.endDateTime = str4;
                this.startDateTime = str5;
            }

            public static /* synthetic */ FacilityItem copy$default(FacilityItem facilityItem, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = facilityItem.id;
                }
                if ((i & 2) != 0) {
                    str2 = facilityItem.name;
                }
                if ((i & 4) != 0) {
                    str3 = facilityItem.parkId;
                }
                if ((i & 8) != 0) {
                    str4 = facilityItem.endDateTime;
                }
                if ((i & 16) != 0) {
                    str5 = facilityItem.startDateTime;
                }
                String str6 = str5;
                String str7 = str3;
                return facilityItem.copy(str, str2, str7, str4, str6);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getName() {
                return this.name;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getParkId() {
                return this.parkId;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getEndDateTime() {
                return this.endDateTime;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getStartDateTime() {
                return this.startDateTime;
            }

            @NotNull
            public final FacilityItem copy(@NotNull String id, @NotNull String name, @NotNull String parkId, @NotNull String endDateTime, @NotNull String startDateTime) {
                Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(parkId, "parkId");
                Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
                Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
                return new FacilityItem(id, name, parkId, endDateTime, startDateTime);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FacilityItem)) {
                    return false;
                }
                FacilityItem facilityItem = (FacilityItem) other;
                return Intrinsics.areEqual(this.id, facilityItem.id) && Intrinsics.areEqual(this.name, facilityItem.name) && Intrinsics.areEqual(this.parkId, facilityItem.parkId) && Intrinsics.areEqual(this.endDateTime, facilityItem.endDateTime) && Intrinsics.areEqual(this.startDateTime, facilityItem.startDateTime);
            }

            @NotNull
            public final String getEndDateTime() {
                return this.endDateTime;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }

            @NotNull
            public final String getName() {
                return this.name;
            }

            @NotNull
            public final String getParkId() {
                return this.parkId;
            }

            @NotNull
            public final String getStartDateTime() {
                return this.startDateTime;
            }

            public int hashCode() {
                return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.endDateTime.hashCode()) * 31) + this.startDateTime.hashCode();
            }

            @NotNull
            public String toString() {
                return "FacilityItem(id=" + this.id + ", name=" + this.name + ", parkId=" + this.parkId + ", endDateTime=" + this.endDateTime + ", startDateTime=" + this.startDateTime + ")";
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$FastPassItem$GuestModel;", "Ljava/io/Serializable;", DineConstants.DEEP_LINK_PARAMETER_ID, "", "typeId", "Lcom/disney/wdpro/bookingservices/model/GuestType;", "fullName", "firstName", "lastName", "avatarImage", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/GuestType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTypeId", "()Lcom/disney/wdpro/bookingservices/model/GuestType;", "getFullName", "getFirstName", "getLastName", "getAvatarImage", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestModel implements Serializable {

            @NotNull
            private final String avatarImage;

            @NotNull
            private final String firstName;

            @NotNull
            private final String fullName;

            @NotNull
            private final String id;

            @NotNull
            private final String lastName;

            @NotNull
            private final GuestType typeId;

            public GuestModel(@NotNull String str, @NotNull GuestType guestType, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
                Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(guestType, "typeId");
                Intrinsics.checkNotNullParameter(str2, "fullName");
                Intrinsics.checkNotNullParameter(str3, "firstName");
                Intrinsics.checkNotNullParameter(str4, "lastName");
                Intrinsics.checkNotNullParameter(str5, "avatarImage");
                this.id = str;
                this.typeId = guestType;
                this.fullName = str2;
                this.firstName = str3;
                this.lastName = str4;
                this.avatarImage = str5;
            }

            public static /* synthetic */ GuestModel copy$default(GuestModel guestModel, String str, GuestType guestType, String str2, String str3, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = guestModel.id;
                }
                if ((i & 2) != 0) {
                    guestType = guestModel.typeId;
                }
                if ((i & 4) != 0) {
                    str2 = guestModel.fullName;
                }
                if ((i & 8) != 0) {
                    str3 = guestModel.firstName;
                }
                if ((i & 16) != 0) {
                    str4 = guestModel.lastName;
                }
                if ((i & 32) != 0) {
                    str5 = guestModel.avatarImage;
                }
                String str6 = str4;
                String str7 = str5;
                return guestModel.copy(str, guestType, str2, str3, str6, str7);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final GuestType getTypeId() {
                return this.typeId;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getFullName() {
                return this.fullName;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getFirstName() {
                return this.firstName;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getLastName() {
                return this.lastName;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getAvatarImage() {
                return this.avatarImage;
            }

            @NotNull
            public final GuestModel copy(@NotNull String id, @NotNull GuestType typeId, @NotNull String fullName, @NotNull String firstName, @NotNull String lastName, @NotNull String avatarImage) {
                Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(typeId, "typeId");
                Intrinsics.checkNotNullParameter(fullName, "fullName");
                Intrinsics.checkNotNullParameter(firstName, "firstName");
                Intrinsics.checkNotNullParameter(lastName, "lastName");
                Intrinsics.checkNotNullParameter(avatarImage, "avatarImage");
                return new GuestModel(id, typeId, fullName, firstName, lastName, avatarImage);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestModel)) {
                    return false;
                }
                GuestModel guestModel = (GuestModel) other;
                return Intrinsics.areEqual(this.id, guestModel.id) && this.typeId == guestModel.typeId && Intrinsics.areEqual(this.fullName, guestModel.fullName) && Intrinsics.areEqual(this.firstName, guestModel.firstName) && Intrinsics.areEqual(this.lastName, guestModel.lastName) && Intrinsics.areEqual(this.avatarImage, guestModel.avatarImage);
            }

            @NotNull
            public final String getAvatarImage() {
                return this.avatarImage;
            }

            @NotNull
            public final String getFirstName() {
                return this.firstName;
            }

            @NotNull
            public final String getFullName() {
                return this.fullName;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }

            @NotNull
            public final String getLastName() {
                return this.lastName;
            }

            @NotNull
            public final GuestType getTypeId() {
                return this.typeId;
            }

            public int hashCode() {
                return (((((((((this.id.hashCode() * 31) + this.typeId.hashCode()) * 31) + this.fullName.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.avatarImage.hashCode();
            }

            @NotNull
            public String toString() {
                return "GuestModel(id=" + this.id + ", typeId=" + this.typeId + ", fullName=" + this.fullName + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", avatarImage=" + this.avatarImage + ")";
            }
        }

        public FastPassItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<String> list, @NotNull List<FacilityItem> list2, @NotNull List<GuestModel> list3, @NotNull Price price) {
            Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(str2, "productTypeId");
            Intrinsics.checkNotNullParameter(str3, "validityStartDate");
            Intrinsics.checkNotNullParameter(str4, "name");
            Intrinsics.checkNotNullParameter(str5, "park");
            Intrinsics.checkNotNullParameter(list, "policyIds");
            Intrinsics.checkNotNullParameter(list2, "facilities");
            Intrinsics.checkNotNullParameter(list3, "guests");
            Intrinsics.checkNotNullParameter(price, "unitPriceSubtotal");
            this.id = str;
            this.productTypeId = str2;
            this.validityStartDate = str3;
            this.name = str4;
            this.park = str5;
            this.policyIds = list;
            this.facilities = list2;
            this.guests = list3;
            this.unitPriceSubtotal = price;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FastPassItem copy$default(FastPassItem fastPassItem, String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, Price price, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fastPassItem.id;
            }
            if ((i & 2) != 0) {
                str2 = fastPassItem.productTypeId;
            }
            if ((i & 4) != 0) {
                str3 = fastPassItem.validityStartDate;
            }
            if ((i & 8) != 0) {
                str4 = fastPassItem.name;
            }
            if ((i & 16) != 0) {
                str5 = fastPassItem.park;
            }
            if ((i & 32) != 0) {
                list = fastPassItem.policyIds;
            }
            if ((i & 64) != 0) {
                list2 = fastPassItem.facilities;
            }
            if ((i & 128) != 0) {
                list3 = fastPassItem.guests;
            }
            if ((i & 256) != 0) {
                price = fastPassItem.unitPriceSubtotal;
            }
            List list4 = list3;
            Price price2 = price;
            List list5 = list;
            List list6 = list2;
            String str6 = str5;
            String str7 = str3;
            return fastPassItem.copy(str, str2, str7, str4, str6, list5, list6, list4, price2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductTypeId() {
            return this.productTypeId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getValidityStartDate() {
            return this.validityStartDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPark() {
            return this.park;
        }

        @NotNull
        public final List<String> component6() {
            return this.policyIds;
        }

        @NotNull
        public final List<FacilityItem> component7() {
            return this.facilities;
        }

        @NotNull
        public final List<GuestModel> component8() {
            return this.guests;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Price getUnitPriceSubtotal() {
            return this.unitPriceSubtotal;
        }

        @NotNull
        public final FastPassItem copy(@NotNull String id, @NotNull String productTypeId, @NotNull String validityStartDate, @NotNull String name, @NotNull String park, @NotNull List<String> policyIds, @NotNull List<FacilityItem> facilities, @NotNull List<GuestModel> guests, @NotNull Price unitPriceSubtotal) {
            Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(productTypeId, "productTypeId");
            Intrinsics.checkNotNullParameter(validityStartDate, "validityStartDate");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(park, "park");
            Intrinsics.checkNotNullParameter(policyIds, "policyIds");
            Intrinsics.checkNotNullParameter(facilities, "facilities");
            Intrinsics.checkNotNullParameter(guests, "guests");
            Intrinsics.checkNotNullParameter(unitPriceSubtotal, "unitPriceSubtotal");
            return new FastPassItem(id, productTypeId, validityStartDate, name, park, policyIds, facilities, guests, unitPriceSubtotal);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FastPassItem)) {
                return false;
            }
            FastPassItem fastPassItem = (FastPassItem) other;
            return Intrinsics.areEqual(this.id, fastPassItem.id) && Intrinsics.areEqual(this.productTypeId, fastPassItem.productTypeId) && Intrinsics.areEqual(this.validityStartDate, fastPassItem.validityStartDate) && Intrinsics.areEqual(this.name, fastPassItem.name) && Intrinsics.areEqual(this.park, fastPassItem.park) && Intrinsics.areEqual(this.policyIds, fastPassItem.policyIds) && Intrinsics.areEqual(this.facilities, fastPassItem.facilities) && Intrinsics.areEqual(this.guests, fastPassItem.guests) && Intrinsics.areEqual(this.unitPriceSubtotal, fastPassItem.unitPriceSubtotal);
        }

        @NotNull
        public final List<FacilityItem> getFacilities() {
            return this.facilities;
        }

        @NotNull
        public final List<GuestModel> getGuests() {
            return this.guests;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getPark() {
            return this.park;
        }

        @NotNull
        public final List<String> getPolicyIds() {
            return this.policyIds;
        }

        @NotNull
        public final String getProductTypeId() {
            return this.productTypeId;
        }

        @NotNull
        public final Price getUnitPriceSubtotal() {
            return this.unitPriceSubtotal;
        }

        @NotNull
        public final String getValidityStartDate() {
            return this.validityStartDate;
        }

        public int hashCode() {
            return (((((((((((((((this.id.hashCode() * 31) + this.productTypeId.hashCode()) * 31) + this.validityStartDate.hashCode()) * 31) + this.name.hashCode()) * 31) + this.park.hashCode()) * 31) + this.policyIds.hashCode()) * 31) + this.facilities.hashCode()) * 31) + this.guests.hashCode()) * 31) + this.unitPriceSubtotal.hashCode();
        }

        @NotNull
        public String toString() {
            return "FastPassItem(id=" + this.id + ", productTypeId=" + this.productTypeId + ", validityStartDate=" + this.validityStartDate + ", name=" + this.name + ", park=" + this.park + ", policyIds=" + this.policyIds + ", facilities=" + this.facilities + ", guests=" + this.guests + ", unitPriceSubtotal=" + this.unitPriceSubtotal + ")";
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00013Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00064"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$GuestInOrder;", "Ljava/io/Serializable;", "avatarImageUrl", "", "personName", "Lcom/disney/wdpro/service/model/PersonName;", "assignedEntitlementId", "address", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$GuestInOrder$Address;", "email", "idWithType", "Lcom/disney/wdpro/bookingservices/checkout/IdWithType;", "phone", "Lcom/disney/wdpro/service/model/Phone;", "birthDate", "Ljava/util/Calendar;", "participantId", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/PersonName;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$GuestInOrder$Address;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/checkout/IdWithType;Lcom/disney/wdpro/service/model/Phone;Ljava/util/Calendar;Ljava/lang/String;)V", "getAvatarImageUrl", "()Ljava/lang/String;", "getPersonName", "()Lcom/disney/wdpro/service/model/PersonName;", "getAssignedEntitlementId", "getAddress", "()Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$GuestInOrder$Address;", "getEmail", "getIdWithType", "()Lcom/disney/wdpro/bookingservices/checkout/IdWithType;", "getPhone", "()Lcom/disney/wdpro/service/model/Phone;", "getBirthDate", "()Ljava/util/Calendar;", "getParticipantId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Address", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuestInOrder implements Serializable {

        @Nullable
        private final Address address;

        @Nullable
        private final String assignedEntitlementId;

        @Nullable
        private final String avatarImageUrl;

        @Nullable
        private final Calendar birthDate;

        @Nullable
        private final String email;

        @Nullable
        private final IdWithType idWithType;

        @Nullable
        private final String participantId;

        @Nullable
        private final PersonName personName;

        @Nullable
        private final Phone phone;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$GuestInOrder$Address;", "Ljava/io/Serializable;", "line1", "", "city", "stateOrProvince", "postalCode", "country", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLine1", "()Ljava/lang/String;", "getCity", "getStateOrProvince", "getPostalCode", "getCountry", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Address implements Serializable {

            @NotNull
            private final String city;

            @NotNull
            private final String country;

            @NotNull
            private final String line1;

            @NotNull
            private final String postalCode;

            @NotNull
            private final String stateOrProvince;

            public Address(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
                Intrinsics.checkNotNullParameter(str, "line1");
                Intrinsics.checkNotNullParameter(str2, "city");
                Intrinsics.checkNotNullParameter(str3, "stateOrProvince");
                Intrinsics.checkNotNullParameter(str4, "postalCode");
                Intrinsics.checkNotNullParameter(str5, "country");
                this.line1 = str;
                this.city = str2;
                this.stateOrProvince = str3;
                this.postalCode = str4;
                this.country = str5;
            }

            public static /* synthetic */ Address copy$default(Address address, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = address.line1;
                }
                if ((i & 2) != 0) {
                    str2 = address.city;
                }
                if ((i & 4) != 0) {
                    str3 = address.stateOrProvince;
                }
                if ((i & 8) != 0) {
                    str4 = address.postalCode;
                }
                if ((i & 16) != 0) {
                    str5 = address.country;
                }
                String str6 = str5;
                String str7 = str3;
                return address.copy(str, str2, str7, str4, str6);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLine1() {
                return this.line1;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCity() {
                return this.city;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getStateOrProvince() {
                return this.stateOrProvince;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getPostalCode() {
                return this.postalCode;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getCountry() {
                return this.country;
            }

            @NotNull
            public final Address copy(@NotNull String line1, @NotNull String city, @NotNull String stateOrProvince, @NotNull String postalCode, @NotNull String country) {
                Intrinsics.checkNotNullParameter(line1, "line1");
                Intrinsics.checkNotNullParameter(city, "city");
                Intrinsics.checkNotNullParameter(stateOrProvince, "stateOrProvince");
                Intrinsics.checkNotNullParameter(postalCode, "postalCode");
                Intrinsics.checkNotNullParameter(country, "country");
                return new Address(line1, city, stateOrProvince, postalCode, country);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Address)) {
                    return false;
                }
                Address address = (Address) other;
                return Intrinsics.areEqual(this.line1, address.line1) && Intrinsics.areEqual(this.city, address.city) && Intrinsics.areEqual(this.stateOrProvince, address.stateOrProvince) && Intrinsics.areEqual(this.postalCode, address.postalCode) && Intrinsics.areEqual(this.country, address.country);
            }

            @NotNull
            public final String getCity() {
                return this.city;
            }

            @NotNull
            public final String getCountry() {
                return this.country;
            }

            @NotNull
            public final String getLine1() {
                return this.line1;
            }

            @NotNull
            public final String getPostalCode() {
                return this.postalCode;
            }

            @NotNull
            public final String getStateOrProvince() {
                return this.stateOrProvince;
            }

            public int hashCode() {
                return (((((((this.line1.hashCode() * 31) + this.city.hashCode()) * 31) + this.stateOrProvince.hashCode()) * 31) + this.postalCode.hashCode()) * 31) + this.country.hashCode();
            }

            @NotNull
            public String toString() {
                return "Address(line1=" + this.line1 + ", city=" + this.city + ", stateOrProvince=" + this.stateOrProvince + ", postalCode=" + this.postalCode + ", country=" + this.country + ")";
            }
        }

        public GuestInOrder(@Nullable String str, @Nullable PersonName personName, @Nullable String str2, @Nullable Address address, @Nullable String str3, @Nullable IdWithType idWithType, @Nullable Phone phone, @Nullable Calendar calendar, @Nullable String str4) {
            this.avatarImageUrl = str;
            this.personName = personName;
            this.assignedEntitlementId = str2;
            this.address = address;
            this.email = str3;
            this.idWithType = idWithType;
            this.phone = phone;
            this.birthDate = calendar;
            this.participantId = str4;
        }

        public static /* synthetic */ GuestInOrder copy$default(GuestInOrder guestInOrder, String str, PersonName personName, String str2, Address address, String str3, IdWithType idWithType, Phone phone, Calendar calendar, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = guestInOrder.avatarImageUrl;
            }
            if ((i & 2) != 0) {
                personName = guestInOrder.personName;
            }
            if ((i & 4) != 0) {
                str2 = guestInOrder.assignedEntitlementId;
            }
            if ((i & 8) != 0) {
                address = guestInOrder.address;
            }
            if ((i & 16) != 0) {
                str3 = guestInOrder.email;
            }
            if ((i & 32) != 0) {
                idWithType = guestInOrder.idWithType;
            }
            if ((i & 64) != 0) {
                phone = guestInOrder.phone;
            }
            if ((i & 128) != 0) {
                calendar = guestInOrder.birthDate;
            }
            if ((i & 256) != 0) {
                str4 = guestInOrder.participantId;
            }
            Calendar calendar2 = calendar;
            String str5 = str4;
            IdWithType idWithType2 = idWithType;
            Phone phone2 = phone;
            String str6 = str3;
            String str7 = str2;
            return guestInOrder.copy(str, personName, str7, address, str6, idWithType2, phone2, calendar2, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAvatarImageUrl() {
            return this.avatarImageUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PersonName getPersonName() {
            return this.personName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAssignedEntitlementId() {
            return this.assignedEntitlementId;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Address getAddress() {
            return this.address;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final IdWithType getIdWithType() {
            return this.idWithType;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Phone getPhone() {
            return this.phone;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Calendar getBirthDate() {
            return this.birthDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getParticipantId() {
            return this.participantId;
        }

        @NotNull
        public final GuestInOrder copy(@Nullable String avatarImageUrl, @Nullable PersonName personName, @Nullable String assignedEntitlementId, @Nullable Address address, @Nullable String email, @Nullable IdWithType idWithType, @Nullable Phone phone, @Nullable Calendar birthDate, @Nullable String participantId) {
            return new GuestInOrder(avatarImageUrl, personName, assignedEntitlementId, address, email, idWithType, phone, birthDate, participantId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestInOrder)) {
                return false;
            }
            GuestInOrder guestInOrder = (GuestInOrder) other;
            return Intrinsics.areEqual(this.avatarImageUrl, guestInOrder.avatarImageUrl) && Intrinsics.areEqual(this.personName, guestInOrder.personName) && Intrinsics.areEqual(this.assignedEntitlementId, guestInOrder.assignedEntitlementId) && Intrinsics.areEqual(this.address, guestInOrder.address) && Intrinsics.areEqual(this.email, guestInOrder.email) && Intrinsics.areEqual(this.idWithType, guestInOrder.idWithType) && Intrinsics.areEqual(this.phone, guestInOrder.phone) && Intrinsics.areEqual(this.birthDate, guestInOrder.birthDate) && Intrinsics.areEqual(this.participantId, guestInOrder.participantId);
        }

        @Nullable
        public final Address getAddress() {
            return this.address;
        }

        @Nullable
        public final String getAssignedEntitlementId() {
            return this.assignedEntitlementId;
        }

        @Nullable
        public final String getAvatarImageUrl() {
            return this.avatarImageUrl;
        }

        @Nullable
        public final Calendar getBirthDate() {
            return this.birthDate;
        }

        @Nullable
        public final String getEmail() {
            return this.email;
        }

        @Nullable
        public final IdWithType getIdWithType() {
            return this.idWithType;
        }

        @Nullable
        public final String getParticipantId() {
            return this.participantId;
        }

        @Nullable
        public final PersonName getPersonName() {
            return this.personName;
        }

        @Nullable
        public final Phone getPhone() {
            return this.phone;
        }

        public int hashCode() {
            String str = this.avatarImageUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            PersonName personName = this.personName;
            int iHashCode2 = (iHashCode + (personName == null ? 0 : personName.hashCode())) * 31;
            String str2 = this.assignedEntitlementId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Address address = this.address;
            int iHashCode4 = (iHashCode3 + (address == null ? 0 : address.hashCode())) * 31;
            String str3 = this.email;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            IdWithType idWithType = this.idWithType;
            int iHashCode6 = (iHashCode5 + (idWithType == null ? 0 : idWithType.hashCode())) * 31;
            Phone phone = this.phone;
            int iHashCode7 = (iHashCode6 + (phone == null ? 0 : phone.hashCode())) * 31;
            Calendar calendar = this.birthDate;
            int iHashCode8 = (iHashCode7 + (calendar == null ? 0 : calendar.hashCode())) * 31;
            String str4 = this.participantId;
            return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GuestInOrder(avatarImageUrl=" + this.avatarImageUrl + ", personName=" + this.personName + ", assignedEntitlementId=" + this.assignedEntitlementId + ", address=" + this.address + ", email=" + this.email + ", idWithType=" + this.idWithType + ", phone=" + this.phone + ", birthDate=" + this.birthDate + ", participantId=" + this.participantId + ")";
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$OrderItem;", "Ljava/io/Serializable;", DineConstants.DEEP_LINK_PARAMETER_ID, "", "guestParticipantIdsWithThisOrderItem", "", "orderItemComponents", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$TicketProductComponents;", "fastPassProductItem", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$FastPassItem;", CheckoutConstants.COMPONENT_ANNUAL_PASS, "Lcom/disney/wdpro/bookingservices/model/response/AnnualPass;", "ageGroup", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$TicketProductComponents;Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$FastPassItem;Lcom/disney/wdpro/bookingservices/model/response/AnnualPass;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getGuestParticipantIdsWithThisOrderItem", "()Ljava/util/List;", "getOrderItemComponents", "()Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$TicketProductComponents;", "getFastPassProductItem", "()Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$FastPassItem;", "getAnnualPass", "()Lcom/disney/wdpro/bookingservices/model/response/AnnualPass;", "getAgeGroup", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderItem implements Serializable {

        @Nullable
        private final String ageGroup;

        @Nullable
        private final AnnualPass annualPass;

        @Nullable
        private final FastPassItem fastPassProductItem;

        @NotNull
        private final List<String> guestParticipantIdsWithThisOrderItem;

        @NotNull
        private final String id;

        @NotNull
        private final TicketProductComponents orderItemComponents;

        public OrderItem(@NotNull String str, @NotNull List<String> list, @NotNull TicketProductComponents ticketProductComponents, @Nullable FastPassItem fastPassItem, @Nullable AnnualPass annualPass, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(list, "guestParticipantIdsWithThisOrderItem");
            Intrinsics.checkNotNullParameter(ticketProductComponents, "orderItemComponents");
            this.id = str;
            this.guestParticipantIdsWithThisOrderItem = list;
            this.orderItemComponents = ticketProductComponents;
            this.fastPassProductItem = fastPassItem;
            this.annualPass = annualPass;
            this.ageGroup = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderItem copy$default(OrderItem orderItem, String str, List list, TicketProductComponents ticketProductComponents, FastPassItem fastPassItem, AnnualPass annualPass, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orderItem.id;
            }
            if ((i & 2) != 0) {
                list = orderItem.guestParticipantIdsWithThisOrderItem;
            }
            if ((i & 4) != 0) {
                ticketProductComponents = orderItem.orderItemComponents;
            }
            if ((i & 8) != 0) {
                fastPassItem = orderItem.fastPassProductItem;
            }
            if ((i & 16) != 0) {
                annualPass = orderItem.annualPass;
            }
            if ((i & 32) != 0) {
                str2 = orderItem.ageGroup;
            }
            AnnualPass annualPass2 = annualPass;
            String str3 = str2;
            return orderItem.copy(str, list, ticketProductComponents, fastPassItem, annualPass2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final List<String> component2() {
            return this.guestParticipantIdsWithThisOrderItem;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TicketProductComponents getOrderItemComponents() {
            return this.orderItemComponents;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final FastPassItem getFastPassProductItem() {
            return this.fastPassProductItem;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnnualPass getAnnualPass() {
            return this.annualPass;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getAgeGroup() {
            return this.ageGroup;
        }

        @NotNull
        public final OrderItem copy(@NotNull String id, @NotNull List<String> guestParticipantIdsWithThisOrderItem, @NotNull TicketProductComponents orderItemComponents, @Nullable FastPassItem fastPassProductItem, @Nullable AnnualPass annualPass, @Nullable String ageGroup) {
            Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(guestParticipantIdsWithThisOrderItem, "guestParticipantIdsWithThisOrderItem");
            Intrinsics.checkNotNullParameter(orderItemComponents, "orderItemComponents");
            return new OrderItem(id, guestParticipantIdsWithThisOrderItem, orderItemComponents, fastPassProductItem, annualPass, ageGroup);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderItem)) {
                return false;
            }
            OrderItem orderItem = (OrderItem) other;
            return Intrinsics.areEqual(this.id, orderItem.id) && Intrinsics.areEqual(this.guestParticipantIdsWithThisOrderItem, orderItem.guestParticipantIdsWithThisOrderItem) && Intrinsics.areEqual(this.orderItemComponents, orderItem.orderItemComponents) && Intrinsics.areEqual(this.fastPassProductItem, orderItem.fastPassProductItem) && Intrinsics.areEqual(this.annualPass, orderItem.annualPass) && Intrinsics.areEqual(this.ageGroup, orderItem.ageGroup);
        }

        @Nullable
        public final String getAgeGroup() {
            return this.ageGroup;
        }

        @Nullable
        public final AnnualPass getAnnualPass() {
            return this.annualPass;
        }

        @Nullable
        public final FastPassItem getFastPassProductItem() {
            return this.fastPassProductItem;
        }

        @NotNull
        public final List<String> getGuestParticipantIdsWithThisOrderItem() {
            return this.guestParticipantIdsWithThisOrderItem;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final TicketProductComponents getOrderItemComponents() {
            return this.orderItemComponents;
        }

        public int hashCode() {
            int iHashCode = ((((this.id.hashCode() * 31) + this.guestParticipantIdsWithThisOrderItem.hashCode()) * 31) + this.orderItemComponents.hashCode()) * 31;
            FastPassItem fastPassItem = this.fastPassProductItem;
            int iHashCode2 = (iHashCode + (fastPassItem == null ? 0 : fastPassItem.hashCode())) * 31;
            AnnualPass annualPass = this.annualPass;
            int iHashCode3 = (iHashCode2 + (annualPass == null ? 0 : annualPass.hashCode())) * 31;
            String str = this.ageGroup;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrderItem(id=" + this.id + ", guestParticipantIdsWithThisOrderItem=" + this.guestParticipantIdsWithThisOrderItem + ", orderItemComponents=" + this.orderItemComponents + ", fastPassProductItem=" + this.fastPassProductItem + ", annualPass=" + this.annualPass + ", ageGroup=" + this.ageGroup + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$PaymentSession;", "Ljava/io/Serializable;", DineCrashHelper.DINE_APP_SESSION_TOKEN, "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$PaymentSession$SessionToken;", "appClientId", "", DineCrashHelper.DINE_APP_HMAC_HASH, "<init>", "(Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$PaymentSession$SessionToken;Ljava/lang/String;Ljava/lang/String;)V", "getSessionToken", "()Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$PaymentSession$SessionToken;", "getAppClientId", "()Ljava/lang/String;", "getHmacHash", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "SessionToken", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentSession implements Serializable {

        @NotNull
        private final String appClientId;

        @NotNull
        private final String hmacHash;

        @NotNull
        private final SessionToken sessionToken;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$PaymentSession$SessionToken;", "Ljava/io/Serializable;", "tokenValue", "", "<init>", "(Ljava/lang/String;)V", "getTokenValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SessionToken implements Serializable {

            @NotNull
            private final String tokenValue;

            public SessionToken(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "tokenValue");
                this.tokenValue = str;
            }

            public static /* synthetic */ SessionToken copy$default(SessionToken sessionToken, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sessionToken.tokenValue;
                }
                return sessionToken.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTokenValue() {
                return this.tokenValue;
            }

            @NotNull
            public final SessionToken copy(@NotNull String tokenValue) {
                Intrinsics.checkNotNullParameter(tokenValue, "tokenValue");
                return new SessionToken(tokenValue);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SessionToken) && Intrinsics.areEqual(this.tokenValue, ((SessionToken) other).tokenValue);
            }

            @NotNull
            public final String getTokenValue() {
                return this.tokenValue;
            }

            public int hashCode() {
                return this.tokenValue.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionToken(tokenValue=" + this.tokenValue + ")";
            }
        }

        public PaymentSession(@NotNull SessionToken sessionToken, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(sessionToken, DineCrashHelper.DINE_APP_SESSION_TOKEN);
            Intrinsics.checkNotNullParameter(str, "appClientId");
            Intrinsics.checkNotNullParameter(str2, DineCrashHelper.DINE_APP_HMAC_HASH);
            this.sessionToken = sessionToken;
            this.appClientId = str;
            this.hmacHash = str2;
        }

        public static /* synthetic */ PaymentSession copy$default(PaymentSession paymentSession, SessionToken sessionToken, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                sessionToken = paymentSession.sessionToken;
            }
            if ((i & 2) != 0) {
                str = paymentSession.appClientId;
            }
            if ((i & 4) != 0) {
                str2 = paymentSession.hmacHash;
            }
            return paymentSession.copy(sessionToken, str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SessionToken getSessionToken() {
            return this.sessionToken;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAppClientId() {
            return this.appClientId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHmacHash() {
            return this.hmacHash;
        }

        @NotNull
        public final PaymentSession copy(@NotNull SessionToken sessionToken, @NotNull String appClientId, @NotNull String hmacHash) {
            Intrinsics.checkNotNullParameter(sessionToken, DineCrashHelper.DINE_APP_SESSION_TOKEN);
            Intrinsics.checkNotNullParameter(appClientId, "appClientId");
            Intrinsics.checkNotNullParameter(hmacHash, DineCrashHelper.DINE_APP_HMAC_HASH);
            return new PaymentSession(sessionToken, appClientId, hmacHash);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentSession)) {
                return false;
            }
            PaymentSession paymentSession = (PaymentSession) other;
            return Intrinsics.areEqual(this.sessionToken, paymentSession.sessionToken) && Intrinsics.areEqual(this.appClientId, paymentSession.appClientId) && Intrinsics.areEqual(this.hmacHash, paymentSession.hmacHash);
        }

        @NotNull
        public final String getAppClientId() {
            return this.appClientId;
        }

        @NotNull
        public final String getHmacHash() {
            return this.hmacHash;
        }

        @NotNull
        public final SessionToken getSessionToken() {
            return this.sessionToken;
        }

        public int hashCode() {
            return (((this.sessionToken.hashCode() * 31) + this.appClientId.hashCode()) * 31) + this.hmacHash.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentSession(sessionToken=" + this.sessionToken + ", appClientId=" + this.appClientId + ", hmacHash=" + this.hmacHash + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\f\"\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$Policy;", "Ljava/io/Serializable;", DineConstants.DEEP_LINK_PARAMETER_ID, "", "policyTitle", "descriptions", "", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$Policy$Description;", "policyCategory", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getPolicyTitle", "setPolicyTitle", "(Ljava/lang/String;)V", "getDescriptions", "()Ljava/util/List;", "getPolicyCategory", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Description", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Policy implements Serializable {

        @NotNull
        private final List<Description> descriptions;

        @NotNull
        private final String id;

        @NotNull
        private final String policyCategory;

        @NotNull
        private String policyTitle;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$Policy$Description;", "Ljava/io/Serializable;", DineConstants.DEEP_LINK_PARAMETER_ID, "", "key", "text", DineCrashHelper.DINE_RESERVATION_TYPE, "usageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getKey", "getText", "getType", "getUsageType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Description implements Serializable {

            @NotNull
            private final String id;

            @NotNull
            private final String key;

            @NotNull
            private final String text;

            @NotNull
            private final String type;

            @NotNull
            private final String usageType;

            public Description(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
                Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(str2, "key");
                Intrinsics.checkNotNullParameter(str3, "text");
                Intrinsics.checkNotNullParameter(str4, DineCrashHelper.DINE_RESERVATION_TYPE);
                Intrinsics.checkNotNullParameter(str5, "usageType");
                this.id = str;
                this.key = str2;
                this.text = str3;
                this.type = str4;
                this.usageType = str5;
            }

            public static /* synthetic */ Description copy$default(Description description, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = description.id;
                }
                if ((i & 2) != 0) {
                    str2 = description.key;
                }
                if ((i & 4) != 0) {
                    str3 = description.text;
                }
                if ((i & 8) != 0) {
                    str4 = description.type;
                }
                if ((i & 16) != 0) {
                    str5 = description.usageType;
                }
                String str6 = str5;
                String str7 = str3;
                return description.copy(str, str2, str7, str4, str6);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getKey() {
                return this.key;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getType() {
                return this.type;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getUsageType() {
                return this.usageType;
            }

            @NotNull
            public final Description copy(@NotNull String id, @NotNull String key, @NotNull String text, @NotNull String type, @NotNull String usageType) {
                Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                Intrinsics.checkNotNullParameter(usageType, "usageType");
                return new Description(id, key, text, type, usageType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Description)) {
                    return false;
                }
                Description description = (Description) other;
                return Intrinsics.areEqual(this.id, description.id) && Intrinsics.areEqual(this.key, description.key) && Intrinsics.areEqual(this.text, description.text) && Intrinsics.areEqual(this.type, description.type) && Intrinsics.areEqual(this.usageType, description.usageType);
            }

            @NotNull
            public final String getId() {
                return this.id;
            }

            @NotNull
            public final String getKey() {
                return this.key;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            @NotNull
            public final String getType() {
                return this.type;
            }

            @NotNull
            public final String getUsageType() {
                return this.usageType;
            }

            public int hashCode() {
                return (((((((this.id.hashCode() * 31) + this.key.hashCode()) * 31) + this.text.hashCode()) * 31) + this.type.hashCode()) * 31) + this.usageType.hashCode();
            }

            @NotNull
            public String toString() {
                return "Description(id=" + this.id + ", key=" + this.key + ", text=" + this.text + ", type=" + this.type + ", usageType=" + this.usageType + ")";
            }
        }

        public Policy(@NotNull String str, @NotNull String str2, @NotNull List<Description> list, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(str2, "policyTitle");
            Intrinsics.checkNotNullParameter(list, "descriptions");
            Intrinsics.checkNotNullParameter(str3, "policyCategory");
            this.id = str;
            this.policyTitle = str2;
            this.descriptions = list;
            this.policyCategory = str3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Policy copy$default(Policy policy, String str, String str2, List list, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = policy.id;
            }
            if ((i & 2) != 0) {
                str2 = policy.policyTitle;
            }
            if ((i & 4) != 0) {
                list = policy.descriptions;
            }
            if ((i & 8) != 0) {
                str3 = policy.policyCategory;
            }
            return policy.copy(str, str2, list, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPolicyTitle() {
            return this.policyTitle;
        }

        @NotNull
        public final List<Description> component3() {
            return this.descriptions;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPolicyCategory() {
            return this.policyCategory;
        }

        @NotNull
        public final Policy copy(@NotNull String id, @NotNull String policyTitle, @NotNull List<Description> descriptions, @NotNull String policyCategory) {
            Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(policyTitle, "policyTitle");
            Intrinsics.checkNotNullParameter(descriptions, "descriptions");
            Intrinsics.checkNotNullParameter(policyCategory, "policyCategory");
            return new Policy(id, policyTitle, descriptions, policyCategory);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Policy)) {
                return false;
            }
            Policy policy = (Policy) other;
            return Intrinsics.areEqual(this.id, policy.id) && Intrinsics.areEqual(this.policyTitle, policy.policyTitle) && Intrinsics.areEqual(this.descriptions, policy.descriptions) && Intrinsics.areEqual(this.policyCategory, policy.policyCategory);
        }

        @NotNull
        public final List<Description> getDescriptions() {
            return this.descriptions;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getPolicyCategory() {
            return this.policyCategory;
        }

        @NotNull
        public final String getPolicyTitle() {
            return this.policyTitle;
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.policyTitle.hashCode()) * 31) + this.descriptions.hashCode()) * 31) + this.policyCategory.hashCode();
        }

        public final void setPolicyTitle(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.policyTitle = str;
        }

        @NotNull
        public String toString() {
            return "Policy(id=" + this.id + ", policyTitle=" + this.policyTitle + ", descriptions=" + this.descriptions + ", policyCategory=" + this.policyCategory + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$TicketProductComponents;", "Ljava/io/Serializable;", "quantity", "", "productInstanceIdsSet", "", "", "validityStartDate", "validityEndDate", "<init>", "(ILjava/util/Set;Ljava/lang/String;Ljava/lang/String;)V", "getQuantity", "()I", "getProductInstanceIdsSet", "()Ljava/util/Set;", "getValidityStartDate", "()Ljava/lang/String;", "getValidityEndDate", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TicketProductComponents implements Serializable {

        @NotNull
        private final Set<String> productInstanceIdsSet;
        private final int quantity;

        @Nullable
        private final String validityEndDate;

        @Nullable
        private final String validityStartDate;

        public TicketProductComponents(int i, @NotNull Set<String> set, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(set, "productInstanceIdsSet");
            this.quantity = i;
            this.productInstanceIdsSet = set;
            this.validityStartDate = str;
            this.validityEndDate = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TicketProductComponents copy$default(TicketProductComponents ticketProductComponents, int i, Set set, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = ticketProductComponents.quantity;
            }
            if ((i2 & 2) != 0) {
                set = ticketProductComponents.productInstanceIdsSet;
            }
            if ((i2 & 4) != 0) {
                str = ticketProductComponents.validityStartDate;
            }
            if ((i2 & 8) != 0) {
                str2 = ticketProductComponents.validityEndDate;
            }
            return ticketProductComponents.copy(i, set, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getQuantity() {
            return this.quantity;
        }

        @NotNull
        public final Set<String> component2() {
            return this.productInstanceIdsSet;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getValidityStartDate() {
            return this.validityStartDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getValidityEndDate() {
            return this.validityEndDate;
        }

        @NotNull
        public final TicketProductComponents copy(int quantity, @NotNull Set<String> productInstanceIdsSet, @Nullable String validityStartDate, @Nullable String validityEndDate) {
            Intrinsics.checkNotNullParameter(productInstanceIdsSet, "productInstanceIdsSet");
            return new TicketProductComponents(quantity, productInstanceIdsSet, validityStartDate, validityEndDate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TicketProductComponents)) {
                return false;
            }
            TicketProductComponents ticketProductComponents = (TicketProductComponents) other;
            return this.quantity == ticketProductComponents.quantity && Intrinsics.areEqual(this.productInstanceIdsSet, ticketProductComponents.productInstanceIdsSet) && Intrinsics.areEqual(this.validityStartDate, ticketProductComponents.validityStartDate) && Intrinsics.areEqual(this.validityEndDate, ticketProductComponents.validityEndDate);
        }

        @NotNull
        public final Set<String> getProductInstanceIdsSet() {
            return this.productInstanceIdsSet;
        }

        public final int getQuantity() {
            return this.quantity;
        }

        @Nullable
        public final String getValidityEndDate() {
            return this.validityEndDate;
        }

        @Nullable
        public final String getValidityStartDate() {
            return this.validityStartDate;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.quantity) * 31) + this.productInstanceIdsSet.hashCode()) * 31;
            String str = this.validityStartDate;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.validityEndDate;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TicketProductComponents(quantity=" + this.quantity + ", productInstanceIdsSet=" + this.productInstanceIdsSet + ", validityStartDate=" + this.validityStartDate + ", validityEndDate=" + this.validityEndDate + ")";
        }
    }

    public CreateOrderModel(@NotNull String str, @NotNull List<OrderItem> list, @NotNull String str2, @NotNull String str3, @NotNull Pricing pricing, @NotNull List<Policy> list2, @NotNull List<Policy> list3, @NotNull List<Policy> list4, @NotNull List<Policy> list5, @NotNull List<Policy> list6, @Nullable PaymentSession paymentSession, @NotNull Map<String, GuestInOrder> map, @Nullable Price price, @Nullable Price price2, @Nullable Price price3, @Nullable Map<String, String> map2, @NotNull List<Policy> list7, @Nullable PricingModal pricingModal) {
        Intrinsics.checkNotNullParameter(str, CheckoutConstants.ANALYTICS_ORDER_ID);
        Intrinsics.checkNotNullParameter(list, "orderItems");
        Intrinsics.checkNotNullParameter(str2, "bookingTermsAndConditions");
        Intrinsics.checkNotNullParameter(str3, "status");
        Intrinsics.checkNotNullParameter(pricing, "pricing");
        Intrinsics.checkNotNullParameter(list2, "generalPolicies");
        Intrinsics.checkNotNullParameter(list3, "confirmationPolicies");
        Intrinsics.checkNotNullParameter(list4, "fastPassPolicies");
        Intrinsics.checkNotNullParameter(list5, "maxPassPolicies");
        Intrinsics.checkNotNullParameter(list6, "flexPolicies");
        Intrinsics.checkNotNullParameter(map, "guests");
        Intrinsics.checkNotNullParameter(list7, "confirmationRenewalsPolicies");
        this.orderId = str;
        this.orderItems = list;
        this.bookingTermsAndConditions = str2;
        this.status = str3;
        this.pricing = pricing;
        this.generalPolicies = list2;
        this.confirmationPolicies = list3;
        this.fastPassPolicies = list4;
        this.maxPassPolicies = list5;
        this.flexPolicies = list6;
        this.paymentSession = paymentSession;
        this.guests = map;
        this.monthlyPaymentAmount = price;
        this.downPaymentAmount = price2;
        this.totalDepositDue = price3;
        this.nameTitles = map2;
        this.confirmationRenewalsPolicies = list7;
        this.pricingModal = pricingModal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateOrderModel copy$default(CreateOrderModel createOrderModel, String str, List list, String str2, String str3, Pricing pricing, List list2, List list3, List list4, List list5, List list6, PaymentSession paymentSession, Map map, Price price, Price price2, Price price3, Map map2, List list7, PricingModal pricingModal, int i, Object obj) {
        PricingModal pricingModal2;
        List list8;
        String str4 = (i & 1) != 0 ? createOrderModel.orderId : str;
        List list9 = (i & 2) != 0 ? createOrderModel.orderItems : list;
        String str5 = (i & 4) != 0 ? createOrderModel.bookingTermsAndConditions : str2;
        String str6 = (i & 8) != 0 ? createOrderModel.status : str3;
        Pricing pricing2 = (i & 16) != 0 ? createOrderModel.pricing : pricing;
        List list10 = (i & 32) != 0 ? createOrderModel.generalPolicies : list2;
        List list11 = (i & 64) != 0 ? createOrderModel.confirmationPolicies : list3;
        List list12 = (i & 128) != 0 ? createOrderModel.fastPassPolicies : list4;
        List list13 = (i & 256) != 0 ? createOrderModel.maxPassPolicies : list5;
        List list14 = (i & 512) != 0 ? createOrderModel.flexPolicies : list6;
        PaymentSession paymentSession2 = (i & 1024) != 0 ? createOrderModel.paymentSession : paymentSession;
        Map map3 = (i & 2048) != 0 ? createOrderModel.guests : map;
        Price price4 = (i & 4096) != 0 ? createOrderModel.monthlyPaymentAmount : price;
        Price price5 = (i & 8192) != 0 ? createOrderModel.downPaymentAmount : price2;
        String str7 = str4;
        Price price6 = (i & 16384) != 0 ? createOrderModel.totalDepositDue : price3;
        Map map4 = (i & 32768) != 0 ? createOrderModel.nameTitles : map2;
        List list15 = (i & ImageMetadata.CONTROL_AE_ANTIBANDING_MODE) != 0 ? createOrderModel.confirmationRenewalsPolicies : list7;
        if ((i & 131072) != 0) {
            list8 = list15;
            pricingModal2 = createOrderModel.pricingModal;
        } else {
            pricingModal2 = pricingModal;
            list8 = list15;
        }
        return createOrderModel.copy(str7, list9, str5, str6, pricing2, list10, list11, list12, list13, list14, paymentSession2, map3, price4, price5, price6, map4, list8, pricingModal2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final List<Policy> component10() {
        return this.flexPolicies;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    @NotNull
    public final Map<String, GuestInOrder> component12() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Price getMonthlyPaymentAmount() {
        return this.monthlyPaymentAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Price getDownPaymentAmount() {
        return this.downPaymentAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Price getTotalDepositDue() {
        return this.totalDepositDue;
    }

    @Nullable
    public final Map<String, String> component16() {
        return this.nameTitles;
    }

    @NotNull
    public final List<Policy> component17() {
        return this.confirmationRenewalsPolicies;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final PricingModal getPricingModal() {
        return this.pricingModal;
    }

    @NotNull
    public final List<OrderItem> component2() {
        return this.orderItems;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBookingTermsAndConditions() {
        return this.bookingTermsAndConditions;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Pricing getPricing() {
        return this.pricing;
    }

    @NotNull
    public final List<Policy> component6() {
        return this.generalPolicies;
    }

    @NotNull
    public final List<Policy> component7() {
        return this.confirmationPolicies;
    }

    @NotNull
    public final List<Policy> component8() {
        return this.fastPassPolicies;
    }

    @NotNull
    public final List<Policy> component9() {
        return this.maxPassPolicies;
    }

    @NotNull
    public final CreateOrderModel copy(@NotNull String orderId, @NotNull List<OrderItem> orderItems, @NotNull String bookingTermsAndConditions, @NotNull String status, @NotNull Pricing pricing, @NotNull List<Policy> generalPolicies, @NotNull List<Policy> confirmationPolicies, @NotNull List<Policy> fastPassPolicies, @NotNull List<Policy> maxPassPolicies, @NotNull List<Policy> flexPolicies, @Nullable PaymentSession paymentSession, @NotNull Map<String, GuestInOrder> guests, @Nullable Price monthlyPaymentAmount, @Nullable Price downPaymentAmount, @Nullable Price totalDepositDue, @Nullable Map<String, String> nameTitles, @NotNull List<Policy> confirmationRenewalsPolicies, @Nullable PricingModal pricingModal) {
        Intrinsics.checkNotNullParameter(orderId, CheckoutConstants.ANALYTICS_ORDER_ID);
        Intrinsics.checkNotNullParameter(orderItems, "orderItems");
        Intrinsics.checkNotNullParameter(bookingTermsAndConditions, "bookingTermsAndConditions");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(pricing, "pricing");
        Intrinsics.checkNotNullParameter(generalPolicies, "generalPolicies");
        Intrinsics.checkNotNullParameter(confirmationPolicies, "confirmationPolicies");
        Intrinsics.checkNotNullParameter(fastPassPolicies, "fastPassPolicies");
        Intrinsics.checkNotNullParameter(maxPassPolicies, "maxPassPolicies");
        Intrinsics.checkNotNullParameter(flexPolicies, "flexPolicies");
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(confirmationRenewalsPolicies, "confirmationRenewalsPolicies");
        return new CreateOrderModel(orderId, orderItems, bookingTermsAndConditions, status, pricing, generalPolicies, confirmationPolicies, fastPassPolicies, maxPassPolicies, flexPolicies, paymentSession, guests, monthlyPaymentAmount, downPaymentAmount, totalDepositDue, nameTitles, confirmationRenewalsPolicies, pricingModal);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateOrderModel)) {
            return false;
        }
        CreateOrderModel createOrderModel = (CreateOrderModel) other;
        return Intrinsics.areEqual(this.orderId, createOrderModel.orderId) && Intrinsics.areEqual(this.orderItems, createOrderModel.orderItems) && Intrinsics.areEqual(this.bookingTermsAndConditions, createOrderModel.bookingTermsAndConditions) && Intrinsics.areEqual(this.status, createOrderModel.status) && Intrinsics.areEqual(this.pricing, createOrderModel.pricing) && Intrinsics.areEqual(this.generalPolicies, createOrderModel.generalPolicies) && Intrinsics.areEqual(this.confirmationPolicies, createOrderModel.confirmationPolicies) && Intrinsics.areEqual(this.fastPassPolicies, createOrderModel.fastPassPolicies) && Intrinsics.areEqual(this.maxPassPolicies, createOrderModel.maxPassPolicies) && Intrinsics.areEqual(this.flexPolicies, createOrderModel.flexPolicies) && Intrinsics.areEqual(this.paymentSession, createOrderModel.paymentSession) && Intrinsics.areEqual(this.guests, createOrderModel.guests) && Intrinsics.areEqual(this.monthlyPaymentAmount, createOrderModel.monthlyPaymentAmount) && Intrinsics.areEqual(this.downPaymentAmount, createOrderModel.downPaymentAmount) && Intrinsics.areEqual(this.totalDepositDue, createOrderModel.totalDepositDue) && Intrinsics.areEqual(this.nameTitles, createOrderModel.nameTitles) && Intrinsics.areEqual(this.confirmationRenewalsPolicies, createOrderModel.confirmationRenewalsPolicies) && Intrinsics.areEqual(this.pricingModal, createOrderModel.pricingModal);
    }

    @NotNull
    public final String getBookingTermsAndConditions() {
        return this.bookingTermsAndConditions;
    }

    @NotNull
    public final List<Policy> getConfirmationPolicies() {
        return this.confirmationPolicies;
    }

    @NotNull
    public final List<Policy> getConfirmationRenewalsPolicies() {
        return this.confirmationRenewalsPolicies;
    }

    @Nullable
    public final Price getDownPaymentAmount() {
        return this.downPaymentAmount;
    }

    @NotNull
    public final List<Policy> getFastPassPolicies() {
        return this.fastPassPolicies;
    }

    @NotNull
    public final List<Policy> getFlexPolicies() {
        return this.flexPolicies;
    }

    @NotNull
    public final List<Policy> getGeneralPolicies() {
        return this.generalPolicies;
    }

    @NotNull
    public final Map<String, GuestInOrder> getGuests() {
        return this.guests;
    }

    @NotNull
    public final List<Policy> getMaxPassPolicies() {
        return this.maxPassPolicies;
    }

    @Nullable
    public final Price getMonthlyPaymentAmount() {
        return this.monthlyPaymentAmount;
    }

    @Nullable
    public final Map<String, String> getNameTitles() {
        return this.nameTitles;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final List<OrderItem> getOrderItems() {
        return this.orderItems;
    }

    @Nullable
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    @NotNull
    public final Pricing getPricing() {
        return this.pricing;
    }

    @Nullable
    public final PricingModal getPricingModal() {
        return this.pricingModal;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final Price getTotalDepositDue() {
        return this.totalDepositDue;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.orderId.hashCode() * 31) + this.orderItems.hashCode()) * 31) + this.bookingTermsAndConditions.hashCode()) * 31) + this.status.hashCode()) * 31) + this.pricing.hashCode()) * 31) + this.generalPolicies.hashCode()) * 31) + this.confirmationPolicies.hashCode()) * 31) + this.fastPassPolicies.hashCode()) * 31) + this.maxPassPolicies.hashCode()) * 31) + this.flexPolicies.hashCode()) * 31;
        PaymentSession paymentSession = this.paymentSession;
        int iHashCode2 = (((iHashCode + (paymentSession == null ? 0 : paymentSession.hashCode())) * 31) + this.guests.hashCode()) * 31;
        Price price = this.monthlyPaymentAmount;
        int iHashCode3 = (iHashCode2 + (price == null ? 0 : price.hashCode())) * 31;
        Price price2 = this.downPaymentAmount;
        int iHashCode4 = (iHashCode3 + (price2 == null ? 0 : price2.hashCode())) * 31;
        Price price3 = this.totalDepositDue;
        int iHashCode5 = (iHashCode4 + (price3 == null ? 0 : price3.hashCode())) * 31;
        Map<String, String> map = this.nameTitles;
        int iHashCode6 = (((iHashCode5 + (map == null ? 0 : map.hashCode())) * 31) + this.confirmationRenewalsPolicies.hashCode()) * 31;
        PricingModal pricingModal = this.pricingModal;
        return iHashCode6 + (pricingModal != null ? pricingModal.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateOrderModel(orderId=" + this.orderId + ", orderItems=" + this.orderItems + ", bookingTermsAndConditions=" + this.bookingTermsAndConditions + ", status=" + this.status + ", pricing=" + this.pricing + ", generalPolicies=" + this.generalPolicies + ", confirmationPolicies=" + this.confirmationPolicies + ", fastPassPolicies=" + this.fastPassPolicies + ", maxPassPolicies=" + this.maxPassPolicies + ", flexPolicies=" + this.flexPolicies + ", paymentSession=" + this.paymentSession + ", guests=" + this.guests + ", monthlyPaymentAmount=" + this.monthlyPaymentAmount + ", downPaymentAmount=" + this.downPaymentAmount + ", totalDepositDue=" + this.totalDepositDue + ", nameTitles=" + this.nameTitles + ", confirmationRenewalsPolicies=" + this.confirmationRenewalsPolicies + ", pricingModal=" + this.pricingModal + ")";
    }
}
