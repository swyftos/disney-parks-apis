package com.disney.wdpro.bookingservices.dto.response;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.bookingservices.dto.AnnualPassDto;
import com.disney.wdpro.bookingservices.dto.DownPaymentAmountDto;
import com.disney.wdpro.bookingservices.dto.EntitlementAssignmentDto;
import com.disney.wdpro.bookingservices.dto.LinkDto;
import com.disney.wdpro.bookingservices.dto.MonthlyPaymentAmountDto;
import com.disney.wdpro.bookingservices.dto.PricingDto;
import com.disney.wdpro.bookingservices.dto.PricingModalDto;
import com.disney.wdpro.bookingservices.dto.UnitPriceDto;
import com.disney.wdpro.bookingservices.model.Currency;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b`\b\u0086\b\u0018\u00002\u00020\u0001:\u0010\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001B»\u0002\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u0004\u0012\u0006\u0010\u001e\u001a\u00020\u0014\u0012\u0006\u0010\u001f\u001a\u00020\u0014\u0012\u0006\u0010 \u001a\u00020\u0014\u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010#\u001a\u00020$\u0012\u0006\u0010%\u001a\u00020\u0014\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020\u0014\u0012\u0006\u0010)\u001a\u00020\u0004\u0012\u0006\u0010*\u001a\u00020\u0014\u0012\u0006\u0010+\u001a\u00020\u0014\u0012\u0006\u0010,\u001a\u00020\u0014\u0012\u0006\u0010-\u001a\u00020\u0014\u0012\b\u0010.\u001a\u0004\u0018\u00010/\u0012\b\u00100\u001a\u0004\u0018\u000101\u0012\b\u00102\u001a\u0004\u0018\u000103\u0012\b\u00104\u001a\u0004\u0018\u000105¢\u0006\u0004\b6\u00107J%\u0010g\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010h\u001a\u00020\bHÆ\u0003J\t\u0010i\u001a\u00020\nHÆ\u0003J\t\u0010j\u001a\u00020\u0004HÆ\u0003J\t\u0010k\u001a\u00020\u0004HÆ\u0003J\t\u0010l\u001a\u00020\u0004HÆ\u0003J\t\u0010m\u001a\u00020\u0004HÆ\u0003J\t\u0010n\u001a\u00020\u0010HÆ\u0003J\t\u0010o\u001a\u00020\u0004HÆ\u0003J\t\u0010p\u001a\u00020\u0004HÆ\u0003J\t\u0010q\u001a\u00020\u0014HÆ\u0003J\t\u0010r\u001a\u00020\u0014HÆ\u0003J\t\u0010s\u001a\u00020\u0017HÆ\u0003J\t\u0010t\u001a\u00020\u0019HÆ\u0003J\u0011\u0010u\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bHÆ\u0003J\t\u0010v\u001a\u00020\u0004HÆ\u0003J\t\u0010w\u001a\u00020\u0014HÆ\u0003J\t\u0010x\u001a\u00020\u0014HÆ\u0003J\t\u0010y\u001a\u00020\u0014HÆ\u0003J\t\u0010z\u001a\u00020\"HÆ\u0003J\t\u0010{\u001a\u00020$HÆ\u0003J\t\u0010|\u001a\u00020\u0014HÆ\u0003J\t\u0010}\u001a\u00020'HÆ\u0003J\t\u0010~\u001a\u00020\u0014HÆ\u0003J\t\u0010\u007f\u001a\u00020\u0004HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0014HÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0014HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u0014HÆ\u0003J\n\u0010\u0083\u0001\u001a\u00020\u0014HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010/HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u000101HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u000103HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u000105HÆ\u0003J\u0080\u0003\u0010\u0088\u0001\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00142\b\b\u0002\u0010\u001f\u001a\u00020\u00142\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u00142\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u00142\b\b\u0002\u0010)\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\u00142\b\b\u0002\u0010+\u001a\u00020\u00142\b\b\u0002\u0010,\u001a\u00020\u00142\b\b\u0002\u0010-\u001a\u00020\u00142\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\n\b\u0002\u00102\u001a\u0004\u0018\u0001032\n\b\u0002\u00104\u001a\u0004\u0018\u000105HÆ\u0001J\u0015\u0010\u0089\u0001\u001a\u00020\u00142\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u008b\u0001\u001a\u00020'HÖ\u0001J\n\u0010\u008c\u0001\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0011\u0010\f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010?R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010?R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010?R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0011\u0010\u0011\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010?R\u0011\u0010\u0012\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010?R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bI\u0010HR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0019\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0011\u0010\u001d\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010?R\u0011\u0010\u001e\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010HR\u0011\u0010\u001f\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bR\u0010HR\u0011\u0010 \u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bS\u0010HR\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u0011\u0010%\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bX\u0010HR\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u0011\u0010(\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b[\u0010HR\u0011\u0010)\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010?R\u0011\u0010*\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b]\u0010HR\u0011\u0010+\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b^\u0010HR\u0011\u0010,\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b,\u0010HR\u0011\u0010-\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010HR\u0013\u0010.\u001a\u0004\u0018\u00010/¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u0013\u00100\u001a\u0004\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u0013\u00102\u001a\u0004\u0018\u000103¢\u0006\b\n\u0000\u001a\u0004\bc\u0010dR\u0013\u00104\u001a\u0004\u0018\u000105¢\u0006\b\n\u0000\u001a\u0004\be\u0010f¨\u0006\u0095\u0001"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "pricing", "Lcom/disney/wdpro/bookingservices/dto/PricingDto;", "remainingBalance", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$RemainingBalanceDto;", "totalNumberOfItems", "status", DineCrashHelper.DINE_RESERVATION_TYPE, "bookingTermsAndConditions", "totalDepositDue", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TotalDepositDueDto;", "balanceDueDate", "depositDueDate", "prepayAnyway", "", "diningPlanEligible", "diningPlanInformation", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$DiningPlanInformationDto;", "termsAndConditions", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto;", "guests", "", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto;", PhotoPassConstants.STORE_ID_KEY, "supportsInsurance", "insuranceSellable", "supportsDeliverySkip", "submissionContext", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$SubmissionContextDto;", "orderItems", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto;", "holdEligible", "maxHoldDays", "", "soCalAffiliation", "orderType", "taxExemptOrganization", "dtg", "isGift", "isGiftable", "paymentSession", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$PaymentSession;", "monthlyPaymentAmount", "Lcom/disney/wdpro/bookingservices/dto/MonthlyPaymentAmountDto;", "downPaymentAmount", "Lcom/disney/wdpro/bookingservices/dto/DownPaymentAmountDto;", "pricingModal", "Lcom/disney/wdpro/bookingservices/dto/PricingModalDto;", "<init>", "(Ljava/util/HashMap;Lcom/disney/wdpro/bookingservices/dto/PricingDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$RemainingBalanceDto;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TotalDepositDueDto;Ljava/lang/String;Ljava/lang/String;ZZLcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$DiningPlanInformationDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto;Ljava/util/List;Ljava/lang/String;ZZZLcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$SubmissionContextDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto;ZIZLjava/lang/String;ZZZZLcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$PaymentSession;Lcom/disney/wdpro/bookingservices/dto/MonthlyPaymentAmountDto;Lcom/disney/wdpro/bookingservices/dto/DownPaymentAmountDto;Lcom/disney/wdpro/bookingservices/dto/PricingModalDto;)V", "getLinks", "()Ljava/util/HashMap;", "getPricing", "()Lcom/disney/wdpro/bookingservices/dto/PricingDto;", "getRemainingBalance", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$RemainingBalanceDto;", "getTotalNumberOfItems", "()Ljava/lang/String;", "getStatus", "getType", "getBookingTermsAndConditions", "getTotalDepositDue", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TotalDepositDueDto;", "getBalanceDueDate", "getDepositDueDate", "getPrepayAnyway", "()Z", "getDiningPlanEligible", "getDiningPlanInformation", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$DiningPlanInformationDto;", "getTermsAndConditions", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto;", "getGuests", "()Ljava/util/List;", "getStoreId", "getSupportsInsurance", "getInsuranceSellable", "getSupportsDeliverySkip", "getSubmissionContext", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$SubmissionContextDto;", "getOrderItems", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto;", "getHoldEligible", "getMaxHoldDays", "()I", "getSoCalAffiliation", "getOrderType", "getTaxExemptOrganization", "getDtg", "getPaymentSession", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$PaymentSession;", "getMonthlyPaymentAmount", "()Lcom/disney/wdpro/bookingservices/dto/MonthlyPaymentAmountDto;", "getDownPaymentAmount", "()Lcom/disney/wdpro/bookingservices/dto/DownPaymentAmountDto;", "getPricingModal", "()Lcom/disney/wdpro/bookingservices/dto/PricingModalDto;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "copy", "equals", "other", "hashCode", "toString", "TermsAndConditionsDto", "RemainingBalanceDto", "DiningPlanInformationDto", "TotalDepositDueDto", "OrderItemsDto", "SubmissionContextDto", "PaymentSession", "GuestDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateOrderResponseDto {

    @NotNull
    private final String balanceDueDate;

    @NotNull
    private final String bookingTermsAndConditions;

    @NotNull
    private final String depositDueDate;
    private final boolean diningPlanEligible;

    @NotNull
    private final DiningPlanInformationDto diningPlanInformation;

    @Nullable
    private final DownPaymentAmountDto downPaymentAmount;
    private final boolean dtg;

    @Nullable
    private final List<GuestDto> guests;
    private final boolean holdEligible;
    private final boolean insuranceSellable;
    private final boolean isGift;
    private final boolean isGiftable;

    @NotNull
    private final HashMap<String, LinkDto> links;
    private final int maxHoldDays;

    @Nullable
    private final MonthlyPaymentAmountDto monthlyPaymentAmount;

    @NotNull
    private final OrderItemsDto orderItems;

    @NotNull
    private final String orderType;

    @Nullable
    private final PaymentSession paymentSession;
    private final boolean prepayAnyway;

    @NotNull
    private final PricingDto pricing;

    @Nullable
    private final PricingModalDto pricingModal;

    @NotNull
    private final RemainingBalanceDto remainingBalance;
    private final boolean soCalAffiliation;

    @NotNull
    private final String status;

    @NotNull
    private final String storeId;

    @NotNull
    private final SubmissionContextDto submissionContext;
    private final boolean supportsDeliverySkip;
    private final boolean supportsInsurance;
    private final boolean taxExemptOrganization;

    @NotNull
    private final TermsAndConditionsDto termsAndConditions;

    @NotNull
    private final TotalDepositDueDto totalDepositDue;

    @NotNull
    private final String totalNumberOfItems;

    @NotNull
    private final String type;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$DiningPlanInformationDto;", "", "diningPlanEligible", "", "includeFullInfo", "usingDiningPlan", "<init>", "(ZZZ)V", "getDiningPlanEligible", "()Z", "getIncludeFullInfo", "getUsingDiningPlan", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DiningPlanInformationDto {
        private final boolean diningPlanEligible;
        private final boolean includeFullInfo;
        private final boolean usingDiningPlan;

        public DiningPlanInformationDto(boolean z, boolean z2, boolean z3) {
            this.diningPlanEligible = z;
            this.includeFullInfo = z2;
            this.usingDiningPlan = z3;
        }

        public static /* synthetic */ DiningPlanInformationDto copy$default(DiningPlanInformationDto diningPlanInformationDto, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = diningPlanInformationDto.diningPlanEligible;
            }
            if ((i & 2) != 0) {
                z2 = diningPlanInformationDto.includeFullInfo;
            }
            if ((i & 4) != 0) {
                z3 = diningPlanInformationDto.usingDiningPlan;
            }
            return diningPlanInformationDto.copy(z, z2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getDiningPlanEligible() {
            return this.diningPlanEligible;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIncludeFullInfo() {
            return this.includeFullInfo;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getUsingDiningPlan() {
            return this.usingDiningPlan;
        }

        @NotNull
        public final DiningPlanInformationDto copy(boolean diningPlanEligible, boolean includeFullInfo, boolean usingDiningPlan) {
            return new DiningPlanInformationDto(diningPlanEligible, includeFullInfo, usingDiningPlan);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiningPlanInformationDto)) {
                return false;
            }
            DiningPlanInformationDto diningPlanInformationDto = (DiningPlanInformationDto) other;
            return this.diningPlanEligible == diningPlanInformationDto.diningPlanEligible && this.includeFullInfo == diningPlanInformationDto.includeFullInfo && this.usingDiningPlan == diningPlanInformationDto.usingDiningPlan;
        }

        public final boolean getDiningPlanEligible() {
            return this.diningPlanEligible;
        }

        public final boolean getIncludeFullInfo() {
            return this.includeFullInfo;
        }

        public final boolean getUsingDiningPlan() {
            return this.usingDiningPlan;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.diningPlanEligible) * 31) + Boolean.hashCode(this.includeFullInfo)) * 31) + Boolean.hashCode(this.usingDiningPlan);
        }

        @NotNull
        public String toString() {
            return "DiningPlanInformationDto(diningPlanEligible=" + this.diningPlanEligible + ", includeFullInfo=" + this.includeFullInfo + ", usingDiningPlan=" + this.usingDiningPlan + ")";
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003BCDB©\u0001\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010.\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0004HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0004HÆ\u0003JÇ\u0001\u0010<\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010=\u001a\u00020\t2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001d¨\u0006E"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "participantId", "primary", "", "name", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$NameDto;", "phoneNumber", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$PhoneNumberDto;", "avatarImage", "birthDate", "gender", "emailAddress", "address", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$AddressDto;", "assignedEntitlementId", CheckoutConstants.SWID, "guid", "xid", "<init>", "(Ljava/util/HashMap;Ljava/lang/String;ZLcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$NameDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$PhoneNumberDto;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$AddressDto;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLinks", "()Ljava/util/HashMap;", "getParticipantId", "()Ljava/lang/String;", "getPrimary", "()Z", "getName", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$NameDto;", "getPhoneNumber", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$PhoneNumberDto;", "getAvatarImage", "getBirthDate", "getGender", "getEmailAddress", "getAddress", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$AddressDto;", "getAssignedEntitlementId", "getSwid", "getGuid", "getXid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "", "toString", "NameDto", "PhoneNumberDto", "AddressDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuestDto {

        @Nullable
        private final AddressDto address;

        @Nullable
        private final String assignedEntitlementId;

        @Nullable
        private final String avatarImage;

        @Nullable
        private final String birthDate;

        @Nullable
        private final String emailAddress;

        @Nullable
        private final String gender;

        @Nullable
        private final String guid;

        @NotNull
        private final HashMap<String, LinkDto> links;

        @Nullable
        private final NameDto name;

        @NotNull
        private final String participantId;

        @Nullable
        private final PhoneNumberDto phoneNumber;
        private final boolean primary;

        @Nullable
        private final String swid;

        @Nullable
        private final String xid;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$AddressDto;", "", "readOnly", "", "line1", "", "city", "stateOrProvince", "postalCode", "country", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReadOnly", "()Z", "getLine1", "()Ljava/lang/String;", "getCity", "getStateOrProvince", "getPostalCode", "getCountry", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AddressDto {

            @NotNull
            private final String city;

            @NotNull
            private final String country;

            @NotNull
            private final String line1;

            @NotNull
            private final String postalCode;
            private final boolean readOnly;

            @NotNull
            private final String stateOrProvince;

            public AddressDto(boolean z, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
                Intrinsics.checkNotNullParameter(str, "line1");
                Intrinsics.checkNotNullParameter(str2, "city");
                Intrinsics.checkNotNullParameter(str3, "stateOrProvince");
                Intrinsics.checkNotNullParameter(str4, "postalCode");
                Intrinsics.checkNotNullParameter(str5, "country");
                this.readOnly = z;
                this.line1 = str;
                this.city = str2;
                this.stateOrProvince = str3;
                this.postalCode = str4;
                this.country = str5;
            }

            public static /* synthetic */ AddressDto copy$default(AddressDto addressDto, boolean z, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = addressDto.readOnly;
                }
                if ((i & 2) != 0) {
                    str = addressDto.line1;
                }
                if ((i & 4) != 0) {
                    str2 = addressDto.city;
                }
                if ((i & 8) != 0) {
                    str3 = addressDto.stateOrProvince;
                }
                if ((i & 16) != 0) {
                    str4 = addressDto.postalCode;
                }
                if ((i & 32) != 0) {
                    str5 = addressDto.country;
                }
                String str6 = str4;
                String str7 = str5;
                return addressDto.copy(z, str, str2, str3, str6, str7);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getReadOnly() {
                return this.readOnly;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getLine1() {
                return this.line1;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getCity() {
                return this.city;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getStateOrProvince() {
                return this.stateOrProvince;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getPostalCode() {
                return this.postalCode;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getCountry() {
                return this.country;
            }

            @NotNull
            public final AddressDto copy(boolean readOnly, @NotNull String line1, @NotNull String city, @NotNull String stateOrProvince, @NotNull String postalCode, @NotNull String country) {
                Intrinsics.checkNotNullParameter(line1, "line1");
                Intrinsics.checkNotNullParameter(city, "city");
                Intrinsics.checkNotNullParameter(stateOrProvince, "stateOrProvince");
                Intrinsics.checkNotNullParameter(postalCode, "postalCode");
                Intrinsics.checkNotNullParameter(country, "country");
                return new AddressDto(readOnly, line1, city, stateOrProvince, postalCode, country);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AddressDto)) {
                    return false;
                }
                AddressDto addressDto = (AddressDto) other;
                return this.readOnly == addressDto.readOnly && Intrinsics.areEqual(this.line1, addressDto.line1) && Intrinsics.areEqual(this.city, addressDto.city) && Intrinsics.areEqual(this.stateOrProvince, addressDto.stateOrProvince) && Intrinsics.areEqual(this.postalCode, addressDto.postalCode) && Intrinsics.areEqual(this.country, addressDto.country);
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

            public final boolean getReadOnly() {
                return this.readOnly;
            }

            @NotNull
            public final String getStateOrProvince() {
                return this.stateOrProvince;
            }

            public int hashCode() {
                return (((((((((Boolean.hashCode(this.readOnly) * 31) + this.line1.hashCode()) * 31) + this.city.hashCode()) * 31) + this.stateOrProvince.hashCode()) * 31) + this.postalCode.hashCode()) * 31) + this.country.hashCode();
            }

            @NotNull
            public String toString() {
                return "AddressDto(readOnly=" + this.readOnly + ", line1=" + this.line1 + ", city=" + this.city + ", stateOrProvince=" + this.stateOrProvince + ", postalCode=" + this.postalCode + ", country=" + this.country + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$NameDto;", "", "title", "", "firstName", "lastName", "middleName", "suffix", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getFirstName", "getLastName", "getMiddleName", "getSuffix", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NameDto {

            @NotNull
            private final String firstName;

            @NotNull
            private final String lastName;

            @Nullable
            private final String middleName;

            @Nullable
            private final String suffix;

            @Nullable
            private final String title;

            public NameDto(@Nullable String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5) {
                Intrinsics.checkNotNullParameter(str2, "firstName");
                Intrinsics.checkNotNullParameter(str3, "lastName");
                this.title = str;
                this.firstName = str2;
                this.lastName = str3;
                this.middleName = str4;
                this.suffix = str5;
            }

            public static /* synthetic */ NameDto copy$default(NameDto nameDto, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = nameDto.title;
                }
                if ((i & 2) != 0) {
                    str2 = nameDto.firstName;
                }
                if ((i & 4) != 0) {
                    str3 = nameDto.lastName;
                }
                if ((i & 8) != 0) {
                    str4 = nameDto.middleName;
                }
                if ((i & 16) != 0) {
                    str5 = nameDto.suffix;
                }
                String str6 = str5;
                String str7 = str3;
                return nameDto.copy(str, str2, str7, str4, str6);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getFirstName() {
                return this.firstName;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getLastName() {
                return this.lastName;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getMiddleName() {
                return this.middleName;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getSuffix() {
                return this.suffix;
            }

            @NotNull
            public final NameDto copy(@Nullable String title, @NotNull String firstName, @NotNull String lastName, @Nullable String middleName, @Nullable String suffix) {
                Intrinsics.checkNotNullParameter(firstName, "firstName");
                Intrinsics.checkNotNullParameter(lastName, "lastName");
                return new NameDto(title, firstName, lastName, middleName, suffix);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NameDto)) {
                    return false;
                }
                NameDto nameDto = (NameDto) other;
                return Intrinsics.areEqual(this.title, nameDto.title) && Intrinsics.areEqual(this.firstName, nameDto.firstName) && Intrinsics.areEqual(this.lastName, nameDto.lastName) && Intrinsics.areEqual(this.middleName, nameDto.middleName) && Intrinsics.areEqual(this.suffix, nameDto.suffix);
            }

            @NotNull
            public final String getFirstName() {
                return this.firstName;
            }

            @NotNull
            public final String getLastName() {
                return this.lastName;
            }

            @Nullable
            public final String getMiddleName() {
                return this.middleName;
            }

            @Nullable
            public final String getSuffix() {
                return this.suffix;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31;
                String str2 = this.middleName;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.suffix;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "NameDto(title=" + this.title + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", middleName=" + this.middleName + ", suffix=" + this.suffix + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ:\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$PhoneNumberDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "number", "phoneId", "preferred", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getType", "()Ljava/lang/String;", "getNumber", "getPhoneId", "getPreferred", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$PhoneNumberDto;", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PhoneNumberDto {

            @NotNull
            private final String number;

            @Nullable
            private final String phoneId;

            @Nullable
            private final Boolean preferred;

            @NotNull
            private final String type;

            public PhoneNumberDto(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable Boolean bool) {
                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                Intrinsics.checkNotNullParameter(str2, "number");
                this.type = str;
                this.number = str2;
                this.phoneId = str3;
                this.preferred = bool;
            }

            public static /* synthetic */ PhoneNumberDto copy$default(PhoneNumberDto phoneNumberDto, String str, String str2, String str3, Boolean bool, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = phoneNumberDto.type;
                }
                if ((i & 2) != 0) {
                    str2 = phoneNumberDto.number;
                }
                if ((i & 4) != 0) {
                    str3 = phoneNumberDto.phoneId;
                }
                if ((i & 8) != 0) {
                    bool = phoneNumberDto.preferred;
                }
                return phoneNumberDto.copy(str, str2, str3, bool);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getType() {
                return this.type;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getNumber() {
                return this.number;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getPhoneId() {
                return this.phoneId;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Boolean getPreferred() {
                return this.preferred;
            }

            @NotNull
            public final PhoneNumberDto copy(@NotNull String type, @NotNull String number, @Nullable String phoneId, @Nullable Boolean preferred) {
                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                Intrinsics.checkNotNullParameter(number, "number");
                return new PhoneNumberDto(type, number, phoneId, preferred);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PhoneNumberDto)) {
                    return false;
                }
                PhoneNumberDto phoneNumberDto = (PhoneNumberDto) other;
                return Intrinsics.areEqual(this.type, phoneNumberDto.type) && Intrinsics.areEqual(this.number, phoneNumberDto.number) && Intrinsics.areEqual(this.phoneId, phoneNumberDto.phoneId) && Intrinsics.areEqual(this.preferred, phoneNumberDto.preferred);
            }

            @NotNull
            public final String getNumber() {
                return this.number;
            }

            @Nullable
            public final String getPhoneId() {
                return this.phoneId;
            }

            @Nullable
            public final Boolean getPreferred() {
                return this.preferred;
            }

            @NotNull
            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                int iHashCode = ((this.type.hashCode() * 31) + this.number.hashCode()) * 31;
                String str = this.phoneId;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Boolean bool = this.preferred;
                return iHashCode2 + (bool != null ? bool.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "PhoneNumberDto(type=" + this.type + ", number=" + this.number + ", phoneId=" + this.phoneId + ", preferred=" + this.preferred + ")";
            }
        }

        public GuestDto(@NotNull HashMap<String, LinkDto> map, @NotNull String str, boolean z, @Nullable NameDto nameDto, @Nullable PhoneNumberDto phoneNumberDto, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable AddressDto addressDto, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
            Intrinsics.checkNotNullParameter(map, "links");
            Intrinsics.checkNotNullParameter(str, "participantId");
            this.links = map;
            this.participantId = str;
            this.primary = z;
            this.name = nameDto;
            this.phoneNumber = phoneNumberDto;
            this.avatarImage = str2;
            this.birthDate = str3;
            this.gender = str4;
            this.emailAddress = str5;
            this.address = addressDto;
            this.assignedEntitlementId = str6;
            this.swid = str7;
            this.guid = str8;
            this.xid = str9;
        }

        @NotNull
        public final HashMap<String, LinkDto> component1() {
            return this.links;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final AddressDto getAddress() {
            return this.address;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getAssignedEntitlementId() {
            return this.assignedEntitlementId;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getGuid() {
            return this.guid;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getXid() {
            return this.xid;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParticipantId() {
            return this.participantId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getPrimary() {
            return this.primary;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final NameDto getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final PhoneNumberDto getPhoneNumber() {
            return this.phoneNumber;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getAvatarImage() {
            return this.avatarImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getBirthDate() {
            return this.birthDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getGender() {
            return this.gender;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getEmailAddress() {
            return this.emailAddress;
        }

        @NotNull
        public final GuestDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull String participantId, boolean primary, @Nullable NameDto name, @Nullable PhoneNumberDto phoneNumber, @Nullable String avatarImage, @Nullable String birthDate, @Nullable String gender, @Nullable String emailAddress, @Nullable AddressDto address, @Nullable String assignedEntitlementId, @Nullable String swid, @Nullable String guid, @Nullable String xid) {
            Intrinsics.checkNotNullParameter(links, "links");
            Intrinsics.checkNotNullParameter(participantId, "participantId");
            return new GuestDto(links, participantId, primary, name, phoneNumber, avatarImage, birthDate, gender, emailAddress, address, assignedEntitlementId, swid, guid, xid);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestDto)) {
                return false;
            }
            GuestDto guestDto = (GuestDto) other;
            return Intrinsics.areEqual(this.links, guestDto.links) && Intrinsics.areEqual(this.participantId, guestDto.participantId) && this.primary == guestDto.primary && Intrinsics.areEqual(this.name, guestDto.name) && Intrinsics.areEqual(this.phoneNumber, guestDto.phoneNumber) && Intrinsics.areEqual(this.avatarImage, guestDto.avatarImage) && Intrinsics.areEqual(this.birthDate, guestDto.birthDate) && Intrinsics.areEqual(this.gender, guestDto.gender) && Intrinsics.areEqual(this.emailAddress, guestDto.emailAddress) && Intrinsics.areEqual(this.address, guestDto.address) && Intrinsics.areEqual(this.assignedEntitlementId, guestDto.assignedEntitlementId) && Intrinsics.areEqual(this.swid, guestDto.swid) && Intrinsics.areEqual(this.guid, guestDto.guid) && Intrinsics.areEqual(this.xid, guestDto.xid);
        }

        @Nullable
        public final AddressDto getAddress() {
            return this.address;
        }

        @Nullable
        public final String getAssignedEntitlementId() {
            return this.assignedEntitlementId;
        }

        @Nullable
        public final String getAvatarImage() {
            return this.avatarImage;
        }

        @Nullable
        public final String getBirthDate() {
            return this.birthDate;
        }

        @Nullable
        public final String getEmailAddress() {
            return this.emailAddress;
        }

        @Nullable
        public final String getGender() {
            return this.gender;
        }

        @Nullable
        public final String getGuid() {
            return this.guid;
        }

        @NotNull
        public final HashMap<String, LinkDto> getLinks() {
            return this.links;
        }

        @Nullable
        public final NameDto getName() {
            return this.name;
        }

        @NotNull
        public final String getParticipantId() {
            return this.participantId;
        }

        @Nullable
        public final PhoneNumberDto getPhoneNumber() {
            return this.phoneNumber;
        }

        public final boolean getPrimary() {
            return this.primary;
        }

        @Nullable
        public final String getSwid() {
            return this.swid;
        }

        @Nullable
        public final String getXid() {
            return this.xid;
        }

        public int hashCode() {
            int iHashCode = ((((this.links.hashCode() * 31) + this.participantId.hashCode()) * 31) + Boolean.hashCode(this.primary)) * 31;
            NameDto nameDto = this.name;
            int iHashCode2 = (iHashCode + (nameDto == null ? 0 : nameDto.hashCode())) * 31;
            PhoneNumberDto phoneNumberDto = this.phoneNumber;
            int iHashCode3 = (iHashCode2 + (phoneNumberDto == null ? 0 : phoneNumberDto.hashCode())) * 31;
            String str = this.avatarImage;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.birthDate;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.gender;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.emailAddress;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            AddressDto addressDto = this.address;
            int iHashCode8 = (iHashCode7 + (addressDto == null ? 0 : addressDto.hashCode())) * 31;
            String str5 = this.assignedEntitlementId;
            int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.swid;
            int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.guid;
            int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.xid;
            return iHashCode11 + (str8 != null ? str8.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GuestDto(links=" + this.links + ", participantId=" + this.participantId + ", primary=" + this.primary + ", name=" + this.name + ", phoneNumber=" + this.phoneNumber + ", avatarImage=" + this.avatarImage + ", birthDate=" + this.birthDate + ", gender=" + this.gender + ", emailAddress=" + this.emailAddress + ", address=" + this.address + ", assignedEntitlementId=" + this.assignedEntitlementId + ", swid=" + this.swid + ", guid=" + this.guid + ", xid=" + this.xid + ")";
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#BQ\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J]\u0010\u001d\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\bHÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "offset", "", "limit", "total", "entries", "", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto;", "<init>", "(Ljava/util/HashMap;IIILjava/util/List;)V", "getLinks", "()Ljava/util/HashMap;", "getOffset", "()I", "getLimit", "getTotal", "getEntries", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "EntryDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderItemsDto {

        @NotNull
        private final List<EntryDto> entries;
        private final int limit;

        @NotNull
        private final HashMap<String, LinkDto> links;
        private final int offset;
        private final int total;

        @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001:\u0004;<=>Bw\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010,\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010-\u001a\u00020\u0004HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003J\t\u00101\u001a\u00020\u000fHÆ\u0003J\t\u00102\u001a\u00020\u0011HÆ\u0003J\t\u00103\u001a\u00020\u0013HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u008d\u0001\u00106\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001J\u0013\u00107\u001a\u00020\u00112\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0013HÖ\u0001J\t\u0010:\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006?"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", DineCrashHelper.DINE_RESERVATION_TYPE, "components", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto;", "pricing", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$PricingDto;", "guestInfoForm", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto;", DineConstants.PARTICIPANTS, "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ParticipantsDto;", "guestsEditable", "", "timeToThaw", "", "confirmationNumber", "entitlementAssignment", "Lcom/disney/wdpro/bookingservices/dto/EntitlementAssignmentDto;", "<init>", "(Ljava/util/HashMap;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$PricingDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ParticipantsDto;ZILjava/lang/String;Lcom/disney/wdpro/bookingservices/dto/EntitlementAssignmentDto;)V", "getLinks", "()Ljava/util/HashMap;", "getType", "()Ljava/lang/String;", "getComponents", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto;", "getPricing", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$PricingDto;", "getGuestInfoForm", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto;", "getParticipants", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ParticipantsDto;", "getGuestsEditable", "()Z", "getTimeToThaw", "()I", "getConfirmationNumber", "getEntitlementAssignment", "()Lcom/disney/wdpro/bookingservices/dto/EntitlementAssignmentDto;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "GuestInfoFormDto", "ComponentsDto", "ParticipantsDto", "PricingDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class EntryDto {

            @NotNull
            private final ComponentsDto components;

            @Nullable
            private final String confirmationNumber;

            @Nullable
            private final EntitlementAssignmentDto entitlementAssignment;

            @NotNull
            private final GuestInfoFormDto guestInfoForm;
            private final boolean guestsEditable;

            @NotNull
            private final HashMap<String, LinkDto> links;

            @NotNull
            private final ParticipantsDto participants;

            @NotNull
            private final PricingDto pricing;
            private final int timeToThaw;

            @NotNull
            private final String type;

            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto;", "", CheckoutConstants.COMPONENT_TICKET, "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$TicketDto;", CheckoutConstants.COMPONENT_FASTPASS, "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto;", "annualpass", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$TicketDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto;)V", "getTicket", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$TicketDto;", "getFastpass", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto;", "getAnnualpass", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "TicketDto", "FastPassDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ComponentsDto {

                @Nullable
                private final AnnualPassDto annualpass;

                @Nullable
                private final FastPassDto fastpass;

                @Nullable
                private final TicketDto ticket;

                @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto;", "", "products", "", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto$ProductDto;", "<init>", "(Ljava/util/List;)V", "getProducts", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ProductDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class FastPassDto {

                    @NotNull
                    private final List<ProductDto> products;

                    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0002EFB\u00ad\u0001\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0004\u0012\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ%\u00100\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0004HÆ\u0003J\t\u00102\u001a\u00020\u0004HÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\t\u00104\u001a\u00020\u0004HÆ\u0003J\t\u00105\u001a\u00020\rHÆ\u0003J\t\u00106\u001a\u00020\u0004HÆ\u0003J\t\u00107\u001a\u00020\u0004HÆ\u0003J\t\u00108\u001a\u00020\u0004HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012HÆ\u0003J\t\u0010<\u001a\u00020\u0004HÆ\u0003J\t\u0010=\u001a\u00020\u0004HÆ\u0003J\t\u0010>\u001a\u00020\u0004HÆ\u0003JÍ\u0001\u0010?\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00122\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u0004HÆ\u0001J\u0013\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020\nHÖ\u0001J\t\u0010D\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\u0017\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0011\u0010\u0018\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0011\u0010\u0019\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001f¨\u0006G"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto$ProductDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", DineConstants.DEEP_LINK_PARAMETER_ID, "sku", "quantity", "", "pahsku", "unitPrice", "Lcom/disney/wdpro/bookingservices/dto/UnitPriceDto;", "productTypeId", "productTypeName", "validityStartDate", "policyIds", "", "facilities", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto$ProductDto$FacilityDto;", "guest", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto$ProductDto$GuestDto;", "name", "park", "offerId", "<init>", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/disney/wdpro/bookingservices/dto/UnitPriceDto;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLinks", "()Ljava/util/HashMap;", "getId", "()Ljava/lang/String;", "getSku", "getQuantity", "()I", "getPahsku", "getUnitPrice", "()Lcom/disney/wdpro/bookingservices/dto/UnitPriceDto;", "getProductTypeId", "getProductTypeName", "getValidityStartDate", "getPolicyIds", "()Ljava/util/List;", "getFacilities", "getGuest", "getName", "getPark", "getOfferId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "hashCode", "toString", "FacilityDto", "GuestDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                    public static final /* data */ class ProductDto {

                        @NotNull
                        private final List<FacilityDto> facilities;

                        @NotNull
                        private final List<GuestDto> guest;

                        @NotNull
                        private final String id;

                        @NotNull
                        private final HashMap<String, LinkDto> links;

                        @NotNull
                        private final String name;

                        @NotNull
                        private final String offerId;

                        @NotNull
                        private final String pahsku;

                        @NotNull
                        private final String park;

                        @NotNull
                        private final List<String> policyIds;

                        @NotNull
                        private final String productTypeId;

                        @NotNull
                        private final String productTypeName;
                        private final int quantity;

                        @NotNull
                        private final String sku;

                        @NotNull
                        private final UnitPriceDto unitPrice;

                        @NotNull
                        private final String validityStartDate;

                        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto$ProductDto$FacilityDto;", "", "endDateTime", "", DineConstants.DEEP_LINK_PARAMETER_ID, "name", "parkId", "startDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEndDateTime", "()Ljava/lang/String;", "getId", "getName", "getParkId", "getStartDateTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class FacilityDto {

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

                            public FacilityDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
                                Intrinsics.checkNotNullParameter(str, "endDateTime");
                                Intrinsics.checkNotNullParameter(str2, DineConstants.DEEP_LINK_PARAMETER_ID);
                                Intrinsics.checkNotNullParameter(str3, "name");
                                Intrinsics.checkNotNullParameter(str4, "parkId");
                                Intrinsics.checkNotNullParameter(str5, "startDateTime");
                                this.endDateTime = str;
                                this.id = str2;
                                this.name = str3;
                                this.parkId = str4;
                                this.startDateTime = str5;
                            }

                            public static /* synthetic */ FacilityDto copy$default(FacilityDto facilityDto, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = facilityDto.endDateTime;
                                }
                                if ((i & 2) != 0) {
                                    str2 = facilityDto.id;
                                }
                                if ((i & 4) != 0) {
                                    str3 = facilityDto.name;
                                }
                                if ((i & 8) != 0) {
                                    str4 = facilityDto.parkId;
                                }
                                if ((i & 16) != 0) {
                                    str5 = facilityDto.startDateTime;
                                }
                                String str6 = str5;
                                String str7 = str3;
                                return facilityDto.copy(str, str2, str7, str4, str6);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getEndDateTime() {
                                return this.endDateTime;
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final String getId() {
                                return this.id;
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final String getName() {
                                return this.name;
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component4, reason: from getter */
                            public final String getParkId() {
                                return this.parkId;
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component5, reason: from getter */
                            public final String getStartDateTime() {
                                return this.startDateTime;
                            }

                            @NotNull
                            public final FacilityDto copy(@NotNull String endDateTime, @NotNull String id, @NotNull String name, @NotNull String parkId, @NotNull String startDateTime) {
                                Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
                                Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                                Intrinsics.checkNotNullParameter(name, "name");
                                Intrinsics.checkNotNullParameter(parkId, "parkId");
                                Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
                                return new FacilityDto(endDateTime, id, name, parkId, startDateTime);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof FacilityDto)) {
                                    return false;
                                }
                                FacilityDto facilityDto = (FacilityDto) other;
                                return Intrinsics.areEqual(this.endDateTime, facilityDto.endDateTime) && Intrinsics.areEqual(this.id, facilityDto.id) && Intrinsics.areEqual(this.name, facilityDto.name) && Intrinsics.areEqual(this.parkId, facilityDto.parkId) && Intrinsics.areEqual(this.startDateTime, facilityDto.startDateTime);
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
                                return (((((((this.endDateTime.hashCode() * 31) + this.id.hashCode()) * 31) + this.name.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.startDateTime.hashCode();
                            }

                            @NotNull
                            public String toString() {
                                return "FacilityDto(endDateTime=" + this.endDateTime + ", id=" + this.id + ", name=" + this.name + ", parkId=" + this.parkId + ", startDateTime=" + this.startDateTime + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto$ProductDto$GuestDto;", "", "avatarImage", "", "name", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto$ProductDto$GuestDto$NameDto;", "xid", CheckoutConstants.SWID, "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto$ProductDto$GuestDto$NameDto;Ljava/lang/String;Ljava/lang/String;)V", "getAvatarImage", "()Ljava/lang/String;", "getName", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto$ProductDto$GuestDto$NameDto;", "getXid", "getSwid", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "NameDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class GuestDto {

                            @NotNull
                            private final String avatarImage;

                            @NotNull
                            private final NameDto name;

                            @Nullable
                            private final String swid;

                            @NotNull
                            private final String xid;

                            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto$ProductDto$GuestDto$NameDto;", "", "firstName", "", "fullName", "lastName", "nullOrEmpty", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getFirstName", "()Ljava/lang/String;", "getFullName", "getLastName", "getNullOrEmpty", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                            public static final /* data */ class NameDto {

                                @NotNull
                                private final String firstName;

                                @NotNull
                                private final String fullName;

                                @NotNull
                                private final String lastName;
                                private final boolean nullOrEmpty;

                                public NameDto(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z) {
                                    Intrinsics.checkNotNullParameter(str, "firstName");
                                    Intrinsics.checkNotNullParameter(str2, "fullName");
                                    Intrinsics.checkNotNullParameter(str3, "lastName");
                                    this.firstName = str;
                                    this.fullName = str2;
                                    this.lastName = str3;
                                    this.nullOrEmpty = z;
                                }

                                public static /* synthetic */ NameDto copy$default(NameDto nameDto, String str, String str2, String str3, boolean z, int i, Object obj) {
                                    if ((i & 1) != 0) {
                                        str = nameDto.firstName;
                                    }
                                    if ((i & 2) != 0) {
                                        str2 = nameDto.fullName;
                                    }
                                    if ((i & 4) != 0) {
                                        str3 = nameDto.lastName;
                                    }
                                    if ((i & 8) != 0) {
                                        z = nameDto.nullOrEmpty;
                                    }
                                    return nameDto.copy(str, str2, str3, z);
                                }

                                @NotNull
                                /* JADX INFO: renamed from: component1, reason: from getter */
                                public final String getFirstName() {
                                    return this.firstName;
                                }

                                @NotNull
                                /* JADX INFO: renamed from: component2, reason: from getter */
                                public final String getFullName() {
                                    return this.fullName;
                                }

                                @NotNull
                                /* JADX INFO: renamed from: component3, reason: from getter */
                                public final String getLastName() {
                                    return this.lastName;
                                }

                                /* JADX INFO: renamed from: component4, reason: from getter */
                                public final boolean getNullOrEmpty() {
                                    return this.nullOrEmpty;
                                }

                                @NotNull
                                public final NameDto copy(@NotNull String firstName, @NotNull String fullName, @NotNull String lastName, boolean nullOrEmpty) {
                                    Intrinsics.checkNotNullParameter(firstName, "firstName");
                                    Intrinsics.checkNotNullParameter(fullName, "fullName");
                                    Intrinsics.checkNotNullParameter(lastName, "lastName");
                                    return new NameDto(firstName, fullName, lastName, nullOrEmpty);
                                }

                                public boolean equals(@Nullable Object other) {
                                    if (this == other) {
                                        return true;
                                    }
                                    if (!(other instanceof NameDto)) {
                                        return false;
                                    }
                                    NameDto nameDto = (NameDto) other;
                                    return Intrinsics.areEqual(this.firstName, nameDto.firstName) && Intrinsics.areEqual(this.fullName, nameDto.fullName) && Intrinsics.areEqual(this.lastName, nameDto.lastName) && this.nullOrEmpty == nameDto.nullOrEmpty;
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
                                public final String getLastName() {
                                    return this.lastName;
                                }

                                public final boolean getNullOrEmpty() {
                                    return this.nullOrEmpty;
                                }

                                public int hashCode() {
                                    return (((((this.firstName.hashCode() * 31) + this.fullName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + Boolean.hashCode(this.nullOrEmpty);
                                }

                                @NotNull
                                public String toString() {
                                    return "NameDto(firstName=" + this.firstName + ", fullName=" + this.fullName + ", lastName=" + this.lastName + ", nullOrEmpty=" + this.nullOrEmpty + ")";
                                }
                            }

                            public GuestDto(@NotNull String str, @NotNull NameDto nameDto, @NotNull String str2, @Nullable String str3) {
                                Intrinsics.checkNotNullParameter(str, "avatarImage");
                                Intrinsics.checkNotNullParameter(nameDto, "name");
                                Intrinsics.checkNotNullParameter(str2, "xid");
                                this.avatarImage = str;
                                this.name = nameDto;
                                this.xid = str2;
                                this.swid = str3;
                            }

                            public static /* synthetic */ GuestDto copy$default(GuestDto guestDto, String str, NameDto nameDto, String str2, String str3, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = guestDto.avatarImage;
                                }
                                if ((i & 2) != 0) {
                                    nameDto = guestDto.name;
                                }
                                if ((i & 4) != 0) {
                                    str2 = guestDto.xid;
                                }
                                if ((i & 8) != 0) {
                                    str3 = guestDto.swid;
                                }
                                return guestDto.copy(str, nameDto, str2, str3);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getAvatarImage() {
                                return this.avatarImage;
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final NameDto getName() {
                                return this.name;
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final String getXid() {
                                return this.xid;
                            }

                            @Nullable
                            /* JADX INFO: renamed from: component4, reason: from getter */
                            public final String getSwid() {
                                return this.swid;
                            }

                            @NotNull
                            public final GuestDto copy(@NotNull String avatarImage, @NotNull NameDto name, @NotNull String xid, @Nullable String swid) {
                                Intrinsics.checkNotNullParameter(avatarImage, "avatarImage");
                                Intrinsics.checkNotNullParameter(name, "name");
                                Intrinsics.checkNotNullParameter(xid, "xid");
                                return new GuestDto(avatarImage, name, xid, swid);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof GuestDto)) {
                                    return false;
                                }
                                GuestDto guestDto = (GuestDto) other;
                                return Intrinsics.areEqual(this.avatarImage, guestDto.avatarImage) && Intrinsics.areEqual(this.name, guestDto.name) && Intrinsics.areEqual(this.xid, guestDto.xid) && Intrinsics.areEqual(this.swid, guestDto.swid);
                            }

                            @NotNull
                            public final String getAvatarImage() {
                                return this.avatarImage;
                            }

                            @NotNull
                            public final NameDto getName() {
                                return this.name;
                            }

                            @Nullable
                            public final String getSwid() {
                                return this.swid;
                            }

                            @NotNull
                            public final String getXid() {
                                return this.xid;
                            }

                            public int hashCode() {
                                int iHashCode = ((((this.avatarImage.hashCode() * 31) + this.name.hashCode()) * 31) + this.xid.hashCode()) * 31;
                                String str = this.swid;
                                return iHashCode + (str == null ? 0 : str.hashCode());
                            }

                            @NotNull
                            public String toString() {
                                return "GuestDto(avatarImage=" + this.avatarImage + ", name=" + this.name + ", xid=" + this.xid + ", swid=" + this.swid + ")";
                            }
                        }

                        public ProductDto(@NotNull HashMap<String, LinkDto> map, @NotNull String str, @NotNull String str2, int i, @NotNull String str3, @NotNull UnitPriceDto unitPriceDto, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull List<String> list, @NotNull List<FacilityDto> list2, @NotNull List<GuestDto> list3, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
                            Intrinsics.checkNotNullParameter(map, "links");
                            Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
                            Intrinsics.checkNotNullParameter(str2, "sku");
                            Intrinsics.checkNotNullParameter(str3, "pahsku");
                            Intrinsics.checkNotNullParameter(unitPriceDto, "unitPrice");
                            Intrinsics.checkNotNullParameter(str4, "productTypeId");
                            Intrinsics.checkNotNullParameter(str5, "productTypeName");
                            Intrinsics.checkNotNullParameter(str6, "validityStartDate");
                            Intrinsics.checkNotNullParameter(list, "policyIds");
                            Intrinsics.checkNotNullParameter(list2, "facilities");
                            Intrinsics.checkNotNullParameter(list3, "guest");
                            Intrinsics.checkNotNullParameter(str7, "name");
                            Intrinsics.checkNotNullParameter(str8, "park");
                            Intrinsics.checkNotNullParameter(str9, "offerId");
                            this.links = map;
                            this.id = str;
                            this.sku = str2;
                            this.quantity = i;
                            this.pahsku = str3;
                            this.unitPrice = unitPriceDto;
                            this.productTypeId = str4;
                            this.productTypeName = str5;
                            this.validityStartDate = str6;
                            this.policyIds = list;
                            this.facilities = list2;
                            this.guest = list3;
                            this.name = str7;
                            this.park = str8;
                            this.offerId = str9;
                        }

                        @NotNull
                        public final HashMap<String, LinkDto> component1() {
                            return this.links;
                        }

                        @NotNull
                        public final List<String> component10() {
                            return this.policyIds;
                        }

                        @NotNull
                        public final List<FacilityDto> component11() {
                            return this.facilities;
                        }

                        @NotNull
                        public final List<GuestDto> component12() {
                            return this.guest;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component13, reason: from getter */
                        public final String getName() {
                            return this.name;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component14, reason: from getter */
                        public final String getPark() {
                            return this.park;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component15, reason: from getter */
                        public final String getOfferId() {
                            return this.offerId;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component2, reason: from getter */
                        public final String getId() {
                            return this.id;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component3, reason: from getter */
                        public final String getSku() {
                            return this.sku;
                        }

                        /* JADX INFO: renamed from: component4, reason: from getter */
                        public final int getQuantity() {
                            return this.quantity;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component5, reason: from getter */
                        public final String getPahsku() {
                            return this.pahsku;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component6, reason: from getter */
                        public final UnitPriceDto getUnitPrice() {
                            return this.unitPrice;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component7, reason: from getter */
                        public final String getProductTypeId() {
                            return this.productTypeId;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component8, reason: from getter */
                        public final String getProductTypeName() {
                            return this.productTypeName;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component9, reason: from getter */
                        public final String getValidityStartDate() {
                            return this.validityStartDate;
                        }

                        @NotNull
                        public final ProductDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull String id, @NotNull String sku, int quantity, @NotNull String pahsku, @NotNull UnitPriceDto unitPrice, @NotNull String productTypeId, @NotNull String productTypeName, @NotNull String validityStartDate, @NotNull List<String> policyIds, @NotNull List<FacilityDto> facilities, @NotNull List<GuestDto> guest, @NotNull String name, @NotNull String park, @NotNull String offerId) {
                            Intrinsics.checkNotNullParameter(links, "links");
                            Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                            Intrinsics.checkNotNullParameter(sku, "sku");
                            Intrinsics.checkNotNullParameter(pahsku, "pahsku");
                            Intrinsics.checkNotNullParameter(unitPrice, "unitPrice");
                            Intrinsics.checkNotNullParameter(productTypeId, "productTypeId");
                            Intrinsics.checkNotNullParameter(productTypeName, "productTypeName");
                            Intrinsics.checkNotNullParameter(validityStartDate, "validityStartDate");
                            Intrinsics.checkNotNullParameter(policyIds, "policyIds");
                            Intrinsics.checkNotNullParameter(facilities, "facilities");
                            Intrinsics.checkNotNullParameter(guest, "guest");
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(park, "park");
                            Intrinsics.checkNotNullParameter(offerId, "offerId");
                            return new ProductDto(links, id, sku, quantity, pahsku, unitPrice, productTypeId, productTypeName, validityStartDate, policyIds, facilities, guest, name, park, offerId);
                        }

                        public boolean equals(@Nullable Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof ProductDto)) {
                                return false;
                            }
                            ProductDto productDto = (ProductDto) other;
                            return Intrinsics.areEqual(this.links, productDto.links) && Intrinsics.areEqual(this.id, productDto.id) && Intrinsics.areEqual(this.sku, productDto.sku) && this.quantity == productDto.quantity && Intrinsics.areEqual(this.pahsku, productDto.pahsku) && Intrinsics.areEqual(this.unitPrice, productDto.unitPrice) && Intrinsics.areEqual(this.productTypeId, productDto.productTypeId) && Intrinsics.areEqual(this.productTypeName, productDto.productTypeName) && Intrinsics.areEqual(this.validityStartDate, productDto.validityStartDate) && Intrinsics.areEqual(this.policyIds, productDto.policyIds) && Intrinsics.areEqual(this.facilities, productDto.facilities) && Intrinsics.areEqual(this.guest, productDto.guest) && Intrinsics.areEqual(this.name, productDto.name) && Intrinsics.areEqual(this.park, productDto.park) && Intrinsics.areEqual(this.offerId, productDto.offerId);
                        }

                        @NotNull
                        public final List<FacilityDto> getFacilities() {
                            return this.facilities;
                        }

                        @NotNull
                        public final List<GuestDto> getGuest() {
                            return this.guest;
                        }

                        @NotNull
                        public final String getId() {
                            return this.id;
                        }

                        @NotNull
                        public final HashMap<String, LinkDto> getLinks() {
                            return this.links;
                        }

                        @NotNull
                        public final String getName() {
                            return this.name;
                        }

                        @NotNull
                        public final String getOfferId() {
                            return this.offerId;
                        }

                        @NotNull
                        public final String getPahsku() {
                            return this.pahsku;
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
                        public final String getProductTypeName() {
                            return this.productTypeName;
                        }

                        public final int getQuantity() {
                            return this.quantity;
                        }

                        @NotNull
                        public final String getSku() {
                            return this.sku;
                        }

                        @NotNull
                        public final UnitPriceDto getUnitPrice() {
                            return this.unitPrice;
                        }

                        @NotNull
                        public final String getValidityStartDate() {
                            return this.validityStartDate;
                        }

                        public int hashCode() {
                            return (((((((((((((((((((((((((((this.links.hashCode() * 31) + this.id.hashCode()) * 31) + this.sku.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + this.pahsku.hashCode()) * 31) + this.unitPrice.hashCode()) * 31) + this.productTypeId.hashCode()) * 31) + this.productTypeName.hashCode()) * 31) + this.validityStartDate.hashCode()) * 31) + this.policyIds.hashCode()) * 31) + this.facilities.hashCode()) * 31) + this.guest.hashCode()) * 31) + this.name.hashCode()) * 31) + this.park.hashCode()) * 31) + this.offerId.hashCode();
                        }

                        @NotNull
                        public String toString() {
                            return "ProductDto(links=" + this.links + ", id=" + this.id + ", sku=" + this.sku + ", quantity=" + this.quantity + ", pahsku=" + this.pahsku + ", unitPrice=" + this.unitPrice + ", productTypeId=" + this.productTypeId + ", productTypeName=" + this.productTypeName + ", validityStartDate=" + this.validityStartDate + ", policyIds=" + this.policyIds + ", facilities=" + this.facilities + ", guest=" + this.guest + ", name=" + this.name + ", park=" + this.park + ", offerId=" + this.offerId + ")";
                        }
                    }

                    public FastPassDto(@NotNull List<ProductDto> list) {
                        Intrinsics.checkNotNullParameter(list, "products");
                        this.products = list;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static /* synthetic */ FastPassDto copy$default(FastPassDto fastPassDto, List list, int i, Object obj) {
                        if ((i & 1) != 0) {
                            list = fastPassDto.products;
                        }
                        return fastPassDto.copy(list);
                    }

                    @NotNull
                    public final List<ProductDto> component1() {
                        return this.products;
                    }

                    @NotNull
                    public final FastPassDto copy(@NotNull List<ProductDto> products) {
                        Intrinsics.checkNotNullParameter(products, "products");
                        return new FastPassDto(products);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof FastPassDto) && Intrinsics.areEqual(this.products, ((FastPassDto) other).products);
                    }

                    @NotNull
                    public final List<ProductDto> getProducts() {
                        return this.products;
                    }

                    public int hashCode() {
                        return this.products.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "FastPassDto(products=" + this.products + ")";
                    }
                }

                @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$TicketDto;", "", "products", "", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$TicketDto$ProductDto;", "<init>", "(Ljava/util/List;)V", "getProducts", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ProductDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class TicketDto {

                    @NotNull
                    private final List<ProductDto> products;

                    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0004HÆ\u0003J\t\u0010 \u001a\u00020\u0004HÆ\u0003Jk\u0010!\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\nHÖ\u0001J\t\u0010&\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013¨\u0006'"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$TicketDto$ProductDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", DineConstants.DEEP_LINK_PARAMETER_ID, "contextId", "quantity", "", "pahsku", "validityStartDate", "validityEndDate", "<init>", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLinks", "()Ljava/util/HashMap;", "getId", "()Ljava/lang/String;", "getContextId", "getQuantity", "()I", "getPahsku", "getValidityStartDate", "getValidityEndDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                    public static final /* data */ class ProductDto {

                        @NotNull
                        private final String contextId;

                        @NotNull
                        private final String id;

                        @NotNull
                        private final HashMap<String, LinkDto> links;

                        @NotNull
                        private final String pahsku;
                        private final int quantity;

                        @NotNull
                        private final String validityEndDate;

                        @NotNull
                        private final String validityStartDate;

                        public ProductDto(@NotNull HashMap<String, LinkDto> map, @NotNull String str, @NotNull String str2, int i, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
                            Intrinsics.checkNotNullParameter(map, "links");
                            Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
                            Intrinsics.checkNotNullParameter(str2, "contextId");
                            Intrinsics.checkNotNullParameter(str3, "pahsku");
                            Intrinsics.checkNotNullParameter(str4, "validityStartDate");
                            Intrinsics.checkNotNullParameter(str5, "validityEndDate");
                            this.links = map;
                            this.id = str;
                            this.contextId = str2;
                            this.quantity = i;
                            this.pahsku = str3;
                            this.validityStartDate = str4;
                            this.validityEndDate = str5;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public static /* synthetic */ ProductDto copy$default(ProductDto productDto, HashMap map, String str, String str2, int i, String str3, String str4, String str5, int i2, Object obj) {
                            if ((i2 & 1) != 0) {
                                map = productDto.links;
                            }
                            if ((i2 & 2) != 0) {
                                str = productDto.id;
                            }
                            if ((i2 & 4) != 0) {
                                str2 = productDto.contextId;
                            }
                            if ((i2 & 8) != 0) {
                                i = productDto.quantity;
                            }
                            if ((i2 & 16) != 0) {
                                str3 = productDto.pahsku;
                            }
                            if ((i2 & 32) != 0) {
                                str4 = productDto.validityStartDate;
                            }
                            if ((i2 & 64) != 0) {
                                str5 = productDto.validityEndDate;
                            }
                            String str6 = str4;
                            String str7 = str5;
                            String str8 = str3;
                            String str9 = str2;
                            return productDto.copy(map, str, str9, i, str8, str6, str7);
                        }

                        @NotNull
                        public final HashMap<String, LinkDto> component1() {
                            return this.links;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component2, reason: from getter */
                        public final String getId() {
                            return this.id;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component3, reason: from getter */
                        public final String getContextId() {
                            return this.contextId;
                        }

                        /* JADX INFO: renamed from: component4, reason: from getter */
                        public final int getQuantity() {
                            return this.quantity;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component5, reason: from getter */
                        public final String getPahsku() {
                            return this.pahsku;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component6, reason: from getter */
                        public final String getValidityStartDate() {
                            return this.validityStartDate;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component7, reason: from getter */
                        public final String getValidityEndDate() {
                            return this.validityEndDate;
                        }

                        @NotNull
                        public final ProductDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull String id, @NotNull String contextId, int quantity, @NotNull String pahsku, @NotNull String validityStartDate, @NotNull String validityEndDate) {
                            Intrinsics.checkNotNullParameter(links, "links");
                            Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                            Intrinsics.checkNotNullParameter(contextId, "contextId");
                            Intrinsics.checkNotNullParameter(pahsku, "pahsku");
                            Intrinsics.checkNotNullParameter(validityStartDate, "validityStartDate");
                            Intrinsics.checkNotNullParameter(validityEndDate, "validityEndDate");
                            return new ProductDto(links, id, contextId, quantity, pahsku, validityStartDate, validityEndDate);
                        }

                        public boolean equals(@Nullable Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof ProductDto)) {
                                return false;
                            }
                            ProductDto productDto = (ProductDto) other;
                            return Intrinsics.areEqual(this.links, productDto.links) && Intrinsics.areEqual(this.id, productDto.id) && Intrinsics.areEqual(this.contextId, productDto.contextId) && this.quantity == productDto.quantity && Intrinsics.areEqual(this.pahsku, productDto.pahsku) && Intrinsics.areEqual(this.validityStartDate, productDto.validityStartDate) && Intrinsics.areEqual(this.validityEndDate, productDto.validityEndDate);
                        }

                        @NotNull
                        public final String getContextId() {
                            return this.contextId;
                        }

                        @NotNull
                        public final String getId() {
                            return this.id;
                        }

                        @NotNull
                        public final HashMap<String, LinkDto> getLinks() {
                            return this.links;
                        }

                        @NotNull
                        public final String getPahsku() {
                            return this.pahsku;
                        }

                        public final int getQuantity() {
                            return this.quantity;
                        }

                        @NotNull
                        public final String getValidityEndDate() {
                            return this.validityEndDate;
                        }

                        @NotNull
                        public final String getValidityStartDate() {
                            return this.validityStartDate;
                        }

                        public int hashCode() {
                            return (((((((((((this.links.hashCode() * 31) + this.id.hashCode()) * 31) + this.contextId.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + this.pahsku.hashCode()) * 31) + this.validityStartDate.hashCode()) * 31) + this.validityEndDate.hashCode();
                        }

                        @NotNull
                        public String toString() {
                            return "ProductDto(links=" + this.links + ", id=" + this.id + ", contextId=" + this.contextId + ", quantity=" + this.quantity + ", pahsku=" + this.pahsku + ", validityStartDate=" + this.validityStartDate + ", validityEndDate=" + this.validityEndDate + ")";
                        }
                    }

                    public TicketDto(@NotNull List<ProductDto> list) {
                        Intrinsics.checkNotNullParameter(list, "products");
                        this.products = list;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static /* synthetic */ TicketDto copy$default(TicketDto ticketDto, List list, int i, Object obj) {
                        if ((i & 1) != 0) {
                            list = ticketDto.products;
                        }
                        return ticketDto.copy(list);
                    }

                    @NotNull
                    public final List<ProductDto> component1() {
                        return this.products;
                    }

                    @NotNull
                    public final TicketDto copy(@NotNull List<ProductDto> products) {
                        Intrinsics.checkNotNullParameter(products, "products");
                        return new TicketDto(products);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof TicketDto) && Intrinsics.areEqual(this.products, ((TicketDto) other).products);
                    }

                    @NotNull
                    public final List<ProductDto> getProducts() {
                        return this.products;
                    }

                    public int hashCode() {
                        return this.products.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "TicketDto(products=" + this.products + ")";
                    }
                }

                public ComponentsDto(@Nullable TicketDto ticketDto, @Nullable FastPassDto fastPassDto, @Nullable AnnualPassDto annualPassDto) {
                    this.ticket = ticketDto;
                    this.fastpass = fastPassDto;
                    this.annualpass = annualPassDto;
                }

                public static /* synthetic */ ComponentsDto copy$default(ComponentsDto componentsDto, TicketDto ticketDto, FastPassDto fastPassDto, AnnualPassDto annualPassDto, int i, Object obj) {
                    if ((i & 1) != 0) {
                        ticketDto = componentsDto.ticket;
                    }
                    if ((i & 2) != 0) {
                        fastPassDto = componentsDto.fastpass;
                    }
                    if ((i & 4) != 0) {
                        annualPassDto = componentsDto.annualpass;
                    }
                    return componentsDto.copy(ticketDto, fastPassDto, annualPassDto);
                }

                @Nullable
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final TicketDto getTicket() {
                    return this.ticket;
                }

                @Nullable
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final FastPassDto getFastpass() {
                    return this.fastpass;
                }

                @Nullable
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final AnnualPassDto getAnnualpass() {
                    return this.annualpass;
                }

                @NotNull
                public final ComponentsDto copy(@Nullable TicketDto ticket, @Nullable FastPassDto fastpass, @Nullable AnnualPassDto annualpass) {
                    return new ComponentsDto(ticket, fastpass, annualpass);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ComponentsDto)) {
                        return false;
                    }
                    ComponentsDto componentsDto = (ComponentsDto) other;
                    return Intrinsics.areEqual(this.ticket, componentsDto.ticket) && Intrinsics.areEqual(this.fastpass, componentsDto.fastpass) && Intrinsics.areEqual(this.annualpass, componentsDto.annualpass);
                }

                @Nullable
                public final AnnualPassDto getAnnualpass() {
                    return this.annualpass;
                }

                @Nullable
                public final FastPassDto getFastpass() {
                    return this.fastpass;
                }

                @Nullable
                public final TicketDto getTicket() {
                    return this.ticket;
                }

                public int hashCode() {
                    TicketDto ticketDto = this.ticket;
                    int iHashCode = (ticketDto == null ? 0 : ticketDto.hashCode()) * 31;
                    FastPassDto fastPassDto = this.fastpass;
                    int iHashCode2 = (iHashCode + (fastPassDto == null ? 0 : fastPassDto.hashCode())) * 31;
                    AnnualPassDto annualPassDto = this.annualpass;
                    return iHashCode2 + (annualPassDto != null ? annualPassDto.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "ComponentsDto(ticket=" + this.ticket + ", fastpass=" + this.fastpass + ", annualpass=" + this.annualpass + ")";
                }
            }

            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B3\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u0010\u001a\u00020\bHÆ\u0003J9\u0010\u0011\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "form", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto;", "<init>", "(Ljava/util/HashMap;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto;)V", "getLinks", "()Ljava/util/HashMap;", "getForm", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FormDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class GuestInfoFormDto {

                @NotNull
                private final FormDto form;

                @NotNull
                private final HashMap<String, LinkDto> links;

                @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto;", "", "guestInfo", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto;)V", "getGuestInfo", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GuestInfoDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class FormDto {

                    @SerializedName("guestInfo1")
                    @NotNull
                    private final GuestInfoDto guestInfo;

                    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u000bCDEFGHIJKLMB_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\tHÆ\u0003J\t\u00104\u001a\u00020\u000bHÆ\u0003J\t\u00105\u001a\u00020\rHÆ\u0003J\t\u00106\u001a\u00020\u000fHÆ\u0003J\t\u00107\u001a\u00020\u0011HÆ\u0003J\t\u00108\u001a\u00020\u0013HÆ\u0003J\t\u00109\u001a\u00020\u0015HÆ\u0003J\t\u0010:\u001a\u00020\u0017HÆ\u0003Jw\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020BHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006N"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto;", "", "guid", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$GuidDto;", "lastName", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$LastNameDto;", "age", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$AgeDto;", "prefix", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$PrefixDto;", "participantId", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$ParticipantIdDto;", "middleInitial", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$MiddleInitialDto;", "firstName", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$FirstNameDto;", "profileLink", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$ProfileLinkDto;", "suffix", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$SuffixDto;", CheckoutConstants.SWID, "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$SwidDto;", "ageGroup", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$AgeGroupDto;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$GuidDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$LastNameDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$AgeDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$PrefixDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$ParticipantIdDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$MiddleInitialDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$FirstNameDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$ProfileLinkDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$SuffixDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$SwidDto;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$AgeGroupDto;)V", "getGuid", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$GuidDto;", "getLastName", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$LastNameDto;", "getAge", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$AgeDto;", "getPrefix", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$PrefixDto;", "getParticipantId", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$ParticipantIdDto;", "getMiddleInitial", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$MiddleInitialDto;", "getFirstName", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$FirstNameDto;", "getProfileLink", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$ProfileLinkDto;", "getSuffix", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$SuffixDto;", "getSwid", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$SwidDto;", "getAgeGroup", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$AgeGroupDto;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LastNameDto", "SuffixDto", "MiddleInitialDto", "AgeDto", "ParticipantIdDto", "ProfileLinkDto", "FirstNameDto", "GuidDto", "SwidDto", "AgeGroupDto", "PrefixDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                    public static final /* data */ class GuestInfoDto {

                        @NotNull
                        private final AgeDto age;

                        @NotNull
                        private final AgeGroupDto ageGroup;

                        @NotNull
                        private final FirstNameDto firstName;

                        @NotNull
                        private final GuidDto guid;

                        @NotNull
                        private final LastNameDto lastName;

                        @NotNull
                        private final MiddleInitialDto middleInitial;

                        @NotNull
                        private final ParticipantIdDto participantId;

                        @NotNull
                        private final PrefixDto prefix;

                        @NotNull
                        private final ProfileLinkDto profileLink;

                        @NotNull
                        private final SuffixDto suffix;

                        @NotNull
                        private final SwidDto swid;

                        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$AgeDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "value", "required", "", "readOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getValue", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class AgeDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            @NotNull
                            private final String value;

                            public AgeDto(@NotNull String str, @NotNull String str2, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(str2, "value");
                                this.type = str;
                                this.value = str2;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ AgeDto copy$default(AgeDto ageDto, String str, String str2, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = ageDto.type;
                                }
                                if ((i & 2) != 0) {
                                    str2 = ageDto.value;
                                }
                                if ((i & 4) != 0) {
                                    z = ageDto.required;
                                }
                                if ((i & 8) != 0) {
                                    z2 = ageDto.readOnly;
                                }
                                return ageDto.copy(str, str2, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final String getValue() {
                                return this.value;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component4, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final AgeDto copy(@NotNull String type, @NotNull String value, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(value, "value");
                                return new AgeDto(type, value, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof AgeDto)) {
                                    return false;
                                }
                                AgeDto ageDto = (AgeDto) other;
                                return Intrinsics.areEqual(this.type, ageDto.type) && Intrinsics.areEqual(this.value, ageDto.value) && this.required == ageDto.required && this.readOnly == ageDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            @NotNull
                            public final String getValue() {
                                return this.value;
                            }

                            public int hashCode() {
                                return (((((this.type.hashCode() * 31) + this.value.hashCode()) * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "AgeDto(type=" + this.type + ", value=" + this.value + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$AgeGroupDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "value", "required", "", "readOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getValue", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class AgeGroupDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            @NotNull
                            private final String value;

                            public AgeGroupDto(@NotNull String str, @NotNull String str2, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(str2, "value");
                                this.type = str;
                                this.value = str2;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ AgeGroupDto copy$default(AgeGroupDto ageGroupDto, String str, String str2, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = ageGroupDto.type;
                                }
                                if ((i & 2) != 0) {
                                    str2 = ageGroupDto.value;
                                }
                                if ((i & 4) != 0) {
                                    z = ageGroupDto.required;
                                }
                                if ((i & 8) != 0) {
                                    z2 = ageGroupDto.readOnly;
                                }
                                return ageGroupDto.copy(str, str2, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final String getValue() {
                                return this.value;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component4, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final AgeGroupDto copy(@NotNull String type, @NotNull String value, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(value, "value");
                                return new AgeGroupDto(type, value, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof AgeGroupDto)) {
                                    return false;
                                }
                                AgeGroupDto ageGroupDto = (AgeGroupDto) other;
                                return Intrinsics.areEqual(this.type, ageGroupDto.type) && Intrinsics.areEqual(this.value, ageGroupDto.value) && this.required == ageGroupDto.required && this.readOnly == ageGroupDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            @NotNull
                            public final String getValue() {
                                return this.value;
                            }

                            public int hashCode() {
                                return (((((this.type.hashCode() * 31) + this.value.hashCode()) * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "AgeGroupDto(type=" + this.type + ", value=" + this.value + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$FirstNameDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class FirstNameDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            public FirstNameDto(@NotNull String str, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ FirstNameDto copy$default(FirstNameDto firstNameDto, String str, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = firstNameDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = firstNameDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = firstNameDto.readOnly;
                                }
                                return firstNameDto.copy(str, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final FirstNameDto copy(@NotNull String type, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new FirstNameDto(type, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof FirstNameDto)) {
                                    return false;
                                }
                                FirstNameDto firstNameDto = (FirstNameDto) other;
                                return Intrinsics.areEqual(this.type, firstNameDto.type) && this.required == firstNameDto.required && this.readOnly == firstNameDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "FirstNameDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$GuidDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class GuidDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            public GuidDto(@NotNull String str, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ GuidDto copy$default(GuidDto guidDto, String str, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = guidDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = guidDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = guidDto.readOnly;
                                }
                                return guidDto.copy(str, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final GuidDto copy(@NotNull String type, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new GuidDto(type, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof GuidDto)) {
                                    return false;
                                }
                                GuidDto guidDto = (GuidDto) other;
                                return Intrinsics.areEqual(this.type, guidDto.type) && this.required == guidDto.required && this.readOnly == guidDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "GuidDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$LastNameDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class LastNameDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            public LastNameDto(@NotNull String str, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ LastNameDto copy$default(LastNameDto lastNameDto, String str, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = lastNameDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = lastNameDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = lastNameDto.readOnly;
                                }
                                return lastNameDto.copy(str, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final LastNameDto copy(@NotNull String type, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new LastNameDto(type, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof LastNameDto)) {
                                    return false;
                                }
                                LastNameDto lastNameDto = (LastNameDto) other;
                                return Intrinsics.areEqual(this.type, lastNameDto.type) && this.required == lastNameDto.required && this.readOnly == lastNameDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "LastNameDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$MiddleInitialDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class MiddleInitialDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            public MiddleInitialDto(@NotNull String str, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ MiddleInitialDto copy$default(MiddleInitialDto middleInitialDto, String str, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = middleInitialDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = middleInitialDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = middleInitialDto.readOnly;
                                }
                                return middleInitialDto.copy(str, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final MiddleInitialDto copy(@NotNull String type, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new MiddleInitialDto(type, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof MiddleInitialDto)) {
                                    return false;
                                }
                                MiddleInitialDto middleInitialDto = (MiddleInitialDto) other;
                                return Intrinsics.areEqual(this.type, middleInitialDto.type) && this.required == middleInitialDto.required && this.readOnly == middleInitialDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "MiddleInitialDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$ParticipantIdDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "value", "required", "", "readOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getValue", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class ParticipantIdDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            @NotNull
                            private final String value;

                            public ParticipantIdDto(@NotNull String str, @NotNull String str2, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(str2, "value");
                                this.type = str;
                                this.value = str2;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ ParticipantIdDto copy$default(ParticipantIdDto participantIdDto, String str, String str2, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = participantIdDto.type;
                                }
                                if ((i & 2) != 0) {
                                    str2 = participantIdDto.value;
                                }
                                if ((i & 4) != 0) {
                                    z = participantIdDto.required;
                                }
                                if ((i & 8) != 0) {
                                    z2 = participantIdDto.readOnly;
                                }
                                return participantIdDto.copy(str, str2, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final String getValue() {
                                return this.value;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component4, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final ParticipantIdDto copy(@NotNull String type, @NotNull String value, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(value, "value");
                                return new ParticipantIdDto(type, value, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof ParticipantIdDto)) {
                                    return false;
                                }
                                ParticipantIdDto participantIdDto = (ParticipantIdDto) other;
                                return Intrinsics.areEqual(this.type, participantIdDto.type) && Intrinsics.areEqual(this.value, participantIdDto.value) && this.required == participantIdDto.required && this.readOnly == participantIdDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            @NotNull
                            public final String getValue() {
                                return this.value;
                            }

                            public int hashCode() {
                                return (((((this.type.hashCode() * 31) + this.value.hashCode()) * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "ParticipantIdDto(type=" + this.type + ", value=" + this.value + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$PrefixDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "multi", "options", "", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$PrefixDto$Option;", "<init>", "(Ljava/lang/String;ZZZLjava/util/List;)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "getMulti", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Option", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class PrefixDto {
                            private final boolean multi;

                            @Nullable
                            private final List<Option> options;
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$PrefixDto$Option;", "", "value", "", "text", "checked", "info", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$PrefixDto$Option$InfoDto;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$PrefixDto$Option$InfoDto;)V", "getValue", "()Ljava/lang/String;", "getText", "getChecked", "getInfo", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$PrefixDto$Option$InfoDto;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "InfoDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                            public static final /* data */ class Option {

                                @Nullable
                                private final String checked;

                                @Nullable
                                private final InfoDto info;

                                @NotNull
                                private final String text;

                                @NotNull
                                private final String value;

                                @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$PrefixDto$Option$InfoDto;", "", "gender", "", "<init>", "(Ljava/lang/String;)V", "getGender", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                                public static final /* data */ class InfoDto {

                                    @Nullable
                                    private final String gender;

                                    public InfoDto(@Nullable String str) {
                                        this.gender = str;
                                    }

                                    public static /* synthetic */ InfoDto copy$default(InfoDto infoDto, String str, int i, Object obj) {
                                        if ((i & 1) != 0) {
                                            str = infoDto.gender;
                                        }
                                        return infoDto.copy(str);
                                    }

                                    @Nullable
                                    /* JADX INFO: renamed from: component1, reason: from getter */
                                    public final String getGender() {
                                        return this.gender;
                                    }

                                    @NotNull
                                    public final InfoDto copy(@Nullable String gender) {
                                        return new InfoDto(gender);
                                    }

                                    public boolean equals(@Nullable Object other) {
                                        if (this == other) {
                                            return true;
                                        }
                                        return (other instanceof InfoDto) && Intrinsics.areEqual(this.gender, ((InfoDto) other).gender);
                                    }

                                    @Nullable
                                    public final String getGender() {
                                        return this.gender;
                                    }

                                    public int hashCode() {
                                        String str = this.gender;
                                        if (str == null) {
                                            return 0;
                                        }
                                        return str.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "InfoDto(gender=" + this.gender + ")";
                                    }
                                }

                                public Option(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable InfoDto infoDto) {
                                    Intrinsics.checkNotNullParameter(str, "value");
                                    Intrinsics.checkNotNullParameter(str2, "text");
                                    this.value = str;
                                    this.text = str2;
                                    this.checked = str3;
                                    this.info = infoDto;
                                }

                                public static /* synthetic */ Option copy$default(Option option, String str, String str2, String str3, InfoDto infoDto, int i, Object obj) {
                                    if ((i & 1) != 0) {
                                        str = option.value;
                                    }
                                    if ((i & 2) != 0) {
                                        str2 = option.text;
                                    }
                                    if ((i & 4) != 0) {
                                        str3 = option.checked;
                                    }
                                    if ((i & 8) != 0) {
                                        infoDto = option.info;
                                    }
                                    return option.copy(str, str2, str3, infoDto);
                                }

                                @NotNull
                                /* JADX INFO: renamed from: component1, reason: from getter */
                                public final String getValue() {
                                    return this.value;
                                }

                                @NotNull
                                /* JADX INFO: renamed from: component2, reason: from getter */
                                public final String getText() {
                                    return this.text;
                                }

                                @Nullable
                                /* JADX INFO: renamed from: component3, reason: from getter */
                                public final String getChecked() {
                                    return this.checked;
                                }

                                @Nullable
                                /* JADX INFO: renamed from: component4, reason: from getter */
                                public final InfoDto getInfo() {
                                    return this.info;
                                }

                                @NotNull
                                public final Option copy(@NotNull String value, @NotNull String text, @Nullable String checked, @Nullable InfoDto info) {
                                    Intrinsics.checkNotNullParameter(value, "value");
                                    Intrinsics.checkNotNullParameter(text, "text");
                                    return new Option(value, text, checked, info);
                                }

                                public boolean equals(@Nullable Object other) {
                                    if (this == other) {
                                        return true;
                                    }
                                    if (!(other instanceof Option)) {
                                        return false;
                                    }
                                    Option option = (Option) other;
                                    return Intrinsics.areEqual(this.value, option.value) && Intrinsics.areEqual(this.text, option.text) && Intrinsics.areEqual(this.checked, option.checked) && Intrinsics.areEqual(this.info, option.info);
                                }

                                @Nullable
                                public final String getChecked() {
                                    return this.checked;
                                }

                                @Nullable
                                public final InfoDto getInfo() {
                                    return this.info;
                                }

                                @NotNull
                                public final String getText() {
                                    return this.text;
                                }

                                @NotNull
                                public final String getValue() {
                                    return this.value;
                                }

                                public int hashCode() {
                                    int iHashCode = ((this.value.hashCode() * 31) + this.text.hashCode()) * 31;
                                    String str = this.checked;
                                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                                    InfoDto infoDto = this.info;
                                    return iHashCode2 + (infoDto != null ? infoDto.hashCode() : 0);
                                }

                                @NotNull
                                public String toString() {
                                    return "Option(value=" + this.value + ", text=" + this.text + ", checked=" + this.checked + ", info=" + this.info + ")";
                                }
                            }

                            public PrefixDto(@NotNull String str, boolean z, boolean z2, boolean z3, @Nullable List<Option> list) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                                this.multi = z3;
                                this.options = list;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public static /* synthetic */ PrefixDto copy$default(PrefixDto prefixDto, String str, boolean z, boolean z2, boolean z3, List list, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = prefixDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = prefixDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = prefixDto.readOnly;
                                }
                                if ((i & 8) != 0) {
                                    z3 = prefixDto.multi;
                                }
                                if ((i & 16) != 0) {
                                    list = prefixDto.options;
                                }
                                List list2 = list;
                                boolean z4 = z2;
                                return prefixDto.copy(str, z, z4, z3, list2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            /* JADX INFO: renamed from: component4, reason: from getter */
                            public final boolean getMulti() {
                                return this.multi;
                            }

                            @Nullable
                            public final List<Option> component5() {
                                return this.options;
                            }

                            @NotNull
                            public final PrefixDto copy(@NotNull String type, boolean required, boolean readOnly, boolean multi, @Nullable List<Option> options) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new PrefixDto(type, required, readOnly, multi, options);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof PrefixDto)) {
                                    return false;
                                }
                                PrefixDto prefixDto = (PrefixDto) other;
                                return Intrinsics.areEqual(this.type, prefixDto.type) && this.required == prefixDto.required && this.readOnly == prefixDto.readOnly && this.multi == prefixDto.multi && Intrinsics.areEqual(this.options, prefixDto.options);
                            }

                            public final boolean getMulti() {
                                return this.multi;
                            }

                            @Nullable
                            public final List<Option> getOptions() {
                                return this.options;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                int iHashCode = ((((((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly)) * 31) + Boolean.hashCode(this.multi)) * 31;
                                List<Option> list = this.options;
                                return iHashCode + (list == null ? 0 : list.hashCode());
                            }

                            @NotNull
                            public String toString() {
                                return "PrefixDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ", multi=" + this.multi + ", options=" + this.options + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$ProfileLinkDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class ProfileLinkDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            public ProfileLinkDto(@NotNull String str, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ ProfileLinkDto copy$default(ProfileLinkDto profileLinkDto, String str, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = profileLinkDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = profileLinkDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = profileLinkDto.readOnly;
                                }
                                return profileLinkDto.copy(str, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final ProfileLinkDto copy(@NotNull String type, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new ProfileLinkDto(type, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof ProfileLinkDto)) {
                                    return false;
                                }
                                ProfileLinkDto profileLinkDto = (ProfileLinkDto) other;
                                return Intrinsics.areEqual(this.type, profileLinkDto.type) && this.required == profileLinkDto.required && this.readOnly == profileLinkDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "ProfileLinkDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$SuffixDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "multi", "options", "", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$SuffixDto$Option;", "<init>", "(Ljava/lang/String;ZZZLjava/util/List;)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "getMulti", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Option", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class SuffixDto {
                            private final boolean multi;

                            @NotNull
                            private final List<Option> options;
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$SuffixDto$Option;", "", "value", "", "text", "checked", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "getText", "getChecked", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                            public static final /* data */ class Option {

                                @Nullable
                                private final String checked;

                                @NotNull
                                private final String text;

                                @NotNull
                                private final String value;

                                public Option(@NotNull String str, @NotNull String str2, @Nullable String str3) {
                                    Intrinsics.checkNotNullParameter(str, "value");
                                    Intrinsics.checkNotNullParameter(str2, "text");
                                    this.value = str;
                                    this.text = str2;
                                    this.checked = str3;
                                }

                                public static /* synthetic */ Option copy$default(Option option, String str, String str2, String str3, int i, Object obj) {
                                    if ((i & 1) != 0) {
                                        str = option.value;
                                    }
                                    if ((i & 2) != 0) {
                                        str2 = option.text;
                                    }
                                    if ((i & 4) != 0) {
                                        str3 = option.checked;
                                    }
                                    return option.copy(str, str2, str3);
                                }

                                @NotNull
                                /* JADX INFO: renamed from: component1, reason: from getter */
                                public final String getValue() {
                                    return this.value;
                                }

                                @NotNull
                                /* JADX INFO: renamed from: component2, reason: from getter */
                                public final String getText() {
                                    return this.text;
                                }

                                @Nullable
                                /* JADX INFO: renamed from: component3, reason: from getter */
                                public final String getChecked() {
                                    return this.checked;
                                }

                                @NotNull
                                public final Option copy(@NotNull String value, @NotNull String text, @Nullable String checked) {
                                    Intrinsics.checkNotNullParameter(value, "value");
                                    Intrinsics.checkNotNullParameter(text, "text");
                                    return new Option(value, text, checked);
                                }

                                public boolean equals(@Nullable Object other) {
                                    if (this == other) {
                                        return true;
                                    }
                                    if (!(other instanceof Option)) {
                                        return false;
                                    }
                                    Option option = (Option) other;
                                    return Intrinsics.areEqual(this.value, option.value) && Intrinsics.areEqual(this.text, option.text) && Intrinsics.areEqual(this.checked, option.checked);
                                }

                                @Nullable
                                public final String getChecked() {
                                    return this.checked;
                                }

                                @NotNull
                                public final String getText() {
                                    return this.text;
                                }

                                @NotNull
                                public final String getValue() {
                                    return this.value;
                                }

                                public int hashCode() {
                                    int iHashCode = ((this.value.hashCode() * 31) + this.text.hashCode()) * 31;
                                    String str = this.checked;
                                    return iHashCode + (str == null ? 0 : str.hashCode());
                                }

                                @NotNull
                                public String toString() {
                                    return "Option(value=" + this.value + ", text=" + this.text + ", checked=" + this.checked + ")";
                                }
                            }

                            public SuffixDto(@NotNull String str, boolean z, boolean z2, boolean z3, @NotNull List<Option> list) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(list, "options");
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                                this.multi = z3;
                                this.options = list;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public static /* synthetic */ SuffixDto copy$default(SuffixDto suffixDto, String str, boolean z, boolean z2, boolean z3, List list, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = suffixDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = suffixDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = suffixDto.readOnly;
                                }
                                if ((i & 8) != 0) {
                                    z3 = suffixDto.multi;
                                }
                                if ((i & 16) != 0) {
                                    list = suffixDto.options;
                                }
                                List list2 = list;
                                boolean z4 = z2;
                                return suffixDto.copy(str, z, z4, z3, list2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            /* JADX INFO: renamed from: component4, reason: from getter */
                            public final boolean getMulti() {
                                return this.multi;
                            }

                            @NotNull
                            public final List<Option> component5() {
                                return this.options;
                            }

                            @NotNull
                            public final SuffixDto copy(@NotNull String type, boolean required, boolean readOnly, boolean multi, @NotNull List<Option> options) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(options, "options");
                                return new SuffixDto(type, required, readOnly, multi, options);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof SuffixDto)) {
                                    return false;
                                }
                                SuffixDto suffixDto = (SuffixDto) other;
                                return Intrinsics.areEqual(this.type, suffixDto.type) && this.required == suffixDto.required && this.readOnly == suffixDto.readOnly && this.multi == suffixDto.multi && Intrinsics.areEqual(this.options, suffixDto.options);
                            }

                            public final boolean getMulti() {
                                return this.multi;
                            }

                            @NotNull
                            public final List<Option> getOptions() {
                                return this.options;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((((((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly)) * 31) + Boolean.hashCode(this.multi)) * 31) + this.options.hashCode();
                            }

                            @NotNull
                            public String toString() {
                                return "SuffixDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ", multi=" + this.multi + ", options=" + this.options + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfoDto$SwidDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class SwidDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            public SwidDto(@NotNull String str, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ SwidDto copy$default(SwidDto swidDto, String str, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = swidDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = swidDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = swidDto.readOnly;
                                }
                                return swidDto.copy(str, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final SwidDto copy(@NotNull String type, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new SwidDto(type, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof SwidDto)) {
                                    return false;
                                }
                                SwidDto swidDto = (SwidDto) other;
                                return Intrinsics.areEqual(this.type, swidDto.type) && this.required == swidDto.required && this.readOnly == swidDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "SwidDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        public GuestInfoDto(@NotNull GuidDto guidDto, @NotNull LastNameDto lastNameDto, @NotNull AgeDto ageDto, @NotNull PrefixDto prefixDto, @NotNull ParticipantIdDto participantIdDto, @NotNull MiddleInitialDto middleInitialDto, @NotNull FirstNameDto firstNameDto, @NotNull ProfileLinkDto profileLinkDto, @NotNull SuffixDto suffixDto, @NotNull SwidDto swidDto, @NotNull AgeGroupDto ageGroupDto) {
                            Intrinsics.checkNotNullParameter(guidDto, "guid");
                            Intrinsics.checkNotNullParameter(lastNameDto, "lastName");
                            Intrinsics.checkNotNullParameter(ageDto, "age");
                            Intrinsics.checkNotNullParameter(prefixDto, "prefix");
                            Intrinsics.checkNotNullParameter(participantIdDto, "participantId");
                            Intrinsics.checkNotNullParameter(middleInitialDto, "middleInitial");
                            Intrinsics.checkNotNullParameter(firstNameDto, "firstName");
                            Intrinsics.checkNotNullParameter(profileLinkDto, "profileLink");
                            Intrinsics.checkNotNullParameter(suffixDto, "suffix");
                            Intrinsics.checkNotNullParameter(swidDto, CheckoutConstants.SWID);
                            Intrinsics.checkNotNullParameter(ageGroupDto, "ageGroup");
                            this.guid = guidDto;
                            this.lastName = lastNameDto;
                            this.age = ageDto;
                            this.prefix = prefixDto;
                            this.participantId = participantIdDto;
                            this.middleInitial = middleInitialDto;
                            this.firstName = firstNameDto;
                            this.profileLink = profileLinkDto;
                            this.suffix = suffixDto;
                            this.swid = swidDto;
                            this.ageGroup = ageGroupDto;
                        }

                        public static /* synthetic */ GuestInfoDto copy$default(GuestInfoDto guestInfoDto, GuidDto guidDto, LastNameDto lastNameDto, AgeDto ageDto, PrefixDto prefixDto, ParticipantIdDto participantIdDto, MiddleInitialDto middleInitialDto, FirstNameDto firstNameDto, ProfileLinkDto profileLinkDto, SuffixDto suffixDto, SwidDto swidDto, AgeGroupDto ageGroupDto, int i, Object obj) {
                            if ((i & 1) != 0) {
                                guidDto = guestInfoDto.guid;
                            }
                            if ((i & 2) != 0) {
                                lastNameDto = guestInfoDto.lastName;
                            }
                            if ((i & 4) != 0) {
                                ageDto = guestInfoDto.age;
                            }
                            if ((i & 8) != 0) {
                                prefixDto = guestInfoDto.prefix;
                            }
                            if ((i & 16) != 0) {
                                participantIdDto = guestInfoDto.participantId;
                            }
                            if ((i & 32) != 0) {
                                middleInitialDto = guestInfoDto.middleInitial;
                            }
                            if ((i & 64) != 0) {
                                firstNameDto = guestInfoDto.firstName;
                            }
                            if ((i & 128) != 0) {
                                profileLinkDto = guestInfoDto.profileLink;
                            }
                            if ((i & 256) != 0) {
                                suffixDto = guestInfoDto.suffix;
                            }
                            if ((i & 512) != 0) {
                                swidDto = guestInfoDto.swid;
                            }
                            if ((i & 1024) != 0) {
                                ageGroupDto = guestInfoDto.ageGroup;
                            }
                            SwidDto swidDto2 = swidDto;
                            AgeGroupDto ageGroupDto2 = ageGroupDto;
                            ProfileLinkDto profileLinkDto2 = profileLinkDto;
                            SuffixDto suffixDto2 = suffixDto;
                            MiddleInitialDto middleInitialDto2 = middleInitialDto;
                            FirstNameDto firstNameDto2 = firstNameDto;
                            ParticipantIdDto participantIdDto2 = participantIdDto;
                            AgeDto ageDto2 = ageDto;
                            return guestInfoDto.copy(guidDto, lastNameDto, ageDto2, prefixDto, participantIdDto2, middleInitialDto2, firstNameDto2, profileLinkDto2, suffixDto2, swidDto2, ageGroupDto2);
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component1, reason: from getter */
                        public final GuidDto getGuid() {
                            return this.guid;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component10, reason: from getter */
                        public final SwidDto getSwid() {
                            return this.swid;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component11, reason: from getter */
                        public final AgeGroupDto getAgeGroup() {
                            return this.ageGroup;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component2, reason: from getter */
                        public final LastNameDto getLastName() {
                            return this.lastName;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component3, reason: from getter */
                        public final AgeDto getAge() {
                            return this.age;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component4, reason: from getter */
                        public final PrefixDto getPrefix() {
                            return this.prefix;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component5, reason: from getter */
                        public final ParticipantIdDto getParticipantId() {
                            return this.participantId;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component6, reason: from getter */
                        public final MiddleInitialDto getMiddleInitial() {
                            return this.middleInitial;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component7, reason: from getter */
                        public final FirstNameDto getFirstName() {
                            return this.firstName;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component8, reason: from getter */
                        public final ProfileLinkDto getProfileLink() {
                            return this.profileLink;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component9, reason: from getter */
                        public final SuffixDto getSuffix() {
                            return this.suffix;
                        }

                        @NotNull
                        public final GuestInfoDto copy(@NotNull GuidDto guid, @NotNull LastNameDto lastName, @NotNull AgeDto age, @NotNull PrefixDto prefix, @NotNull ParticipantIdDto participantId, @NotNull MiddleInitialDto middleInitial, @NotNull FirstNameDto firstName, @NotNull ProfileLinkDto profileLink, @NotNull SuffixDto suffix, @NotNull SwidDto swid, @NotNull AgeGroupDto ageGroup) {
                            Intrinsics.checkNotNullParameter(guid, "guid");
                            Intrinsics.checkNotNullParameter(lastName, "lastName");
                            Intrinsics.checkNotNullParameter(age, "age");
                            Intrinsics.checkNotNullParameter(prefix, "prefix");
                            Intrinsics.checkNotNullParameter(participantId, "participantId");
                            Intrinsics.checkNotNullParameter(middleInitial, "middleInitial");
                            Intrinsics.checkNotNullParameter(firstName, "firstName");
                            Intrinsics.checkNotNullParameter(profileLink, "profileLink");
                            Intrinsics.checkNotNullParameter(suffix, "suffix");
                            Intrinsics.checkNotNullParameter(swid, CheckoutConstants.SWID);
                            Intrinsics.checkNotNullParameter(ageGroup, "ageGroup");
                            return new GuestInfoDto(guid, lastName, age, prefix, participantId, middleInitial, firstName, profileLink, suffix, swid, ageGroup);
                        }

                        public boolean equals(@Nullable Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof GuestInfoDto)) {
                                return false;
                            }
                            GuestInfoDto guestInfoDto = (GuestInfoDto) other;
                            return Intrinsics.areEqual(this.guid, guestInfoDto.guid) && Intrinsics.areEqual(this.lastName, guestInfoDto.lastName) && Intrinsics.areEqual(this.age, guestInfoDto.age) && Intrinsics.areEqual(this.prefix, guestInfoDto.prefix) && Intrinsics.areEqual(this.participantId, guestInfoDto.participantId) && Intrinsics.areEqual(this.middleInitial, guestInfoDto.middleInitial) && Intrinsics.areEqual(this.firstName, guestInfoDto.firstName) && Intrinsics.areEqual(this.profileLink, guestInfoDto.profileLink) && Intrinsics.areEqual(this.suffix, guestInfoDto.suffix) && Intrinsics.areEqual(this.swid, guestInfoDto.swid) && Intrinsics.areEqual(this.ageGroup, guestInfoDto.ageGroup);
                        }

                        @NotNull
                        public final AgeDto getAge() {
                            return this.age;
                        }

                        @NotNull
                        public final AgeGroupDto getAgeGroup() {
                            return this.ageGroup;
                        }

                        @NotNull
                        public final FirstNameDto getFirstName() {
                            return this.firstName;
                        }

                        @NotNull
                        public final GuidDto getGuid() {
                            return this.guid;
                        }

                        @NotNull
                        public final LastNameDto getLastName() {
                            return this.lastName;
                        }

                        @NotNull
                        public final MiddleInitialDto getMiddleInitial() {
                            return this.middleInitial;
                        }

                        @NotNull
                        public final ParticipantIdDto getParticipantId() {
                            return this.participantId;
                        }

                        @NotNull
                        public final PrefixDto getPrefix() {
                            return this.prefix;
                        }

                        @NotNull
                        public final ProfileLinkDto getProfileLink() {
                            return this.profileLink;
                        }

                        @NotNull
                        public final SuffixDto getSuffix() {
                            return this.suffix;
                        }

                        @NotNull
                        public final SwidDto getSwid() {
                            return this.swid;
                        }

                        public int hashCode() {
                            return (((((((((((((((((((this.guid.hashCode() * 31) + this.lastName.hashCode()) * 31) + this.age.hashCode()) * 31) + this.prefix.hashCode()) * 31) + this.participantId.hashCode()) * 31) + this.middleInitial.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.profileLink.hashCode()) * 31) + this.suffix.hashCode()) * 31) + this.swid.hashCode()) * 31) + this.ageGroup.hashCode();
                        }

                        @NotNull
                        public String toString() {
                            return "GuestInfoDto(guid=" + this.guid + ", lastName=" + this.lastName + ", age=" + this.age + ", prefix=" + this.prefix + ", participantId=" + this.participantId + ", middleInitial=" + this.middleInitial + ", firstName=" + this.firstName + ", profileLink=" + this.profileLink + ", suffix=" + this.suffix + ", swid=" + this.swid + ", ageGroup=" + this.ageGroup + ")";
                        }
                    }

                    public FormDto(@NotNull GuestInfoDto guestInfoDto) {
                        Intrinsics.checkNotNullParameter(guestInfoDto, "guestInfo");
                        this.guestInfo = guestInfoDto;
                    }

                    public static /* synthetic */ FormDto copy$default(FormDto formDto, GuestInfoDto guestInfoDto, int i, Object obj) {
                        if ((i & 1) != 0) {
                            guestInfoDto = formDto.guestInfo;
                        }
                        return formDto.copy(guestInfoDto);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final GuestInfoDto getGuestInfo() {
                        return this.guestInfo;
                    }

                    @NotNull
                    public final FormDto copy(@NotNull GuestInfoDto guestInfo) {
                        Intrinsics.checkNotNullParameter(guestInfo, "guestInfo");
                        return new FormDto(guestInfo);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof FormDto) && Intrinsics.areEqual(this.guestInfo, ((FormDto) other).guestInfo);
                    }

                    @NotNull
                    public final GuestInfoDto getGuestInfo() {
                        return this.guestInfo;
                    }

                    public int hashCode() {
                        return this.guestInfo.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "FormDto(guestInfo=" + this.guestInfo + ")";
                    }
                }

                public GuestInfoFormDto(@NotNull HashMap<String, LinkDto> map, @NotNull FormDto formDto) {
                    Intrinsics.checkNotNullParameter(map, "links");
                    Intrinsics.checkNotNullParameter(formDto, "form");
                    this.links = map;
                    this.form = formDto;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ GuestInfoFormDto copy$default(GuestInfoFormDto guestInfoFormDto, HashMap map, FormDto formDto, int i, Object obj) {
                    if ((i & 1) != 0) {
                        map = guestInfoFormDto.links;
                    }
                    if ((i & 2) != 0) {
                        formDto = guestInfoFormDto.form;
                    }
                    return guestInfoFormDto.copy(map, formDto);
                }

                @NotNull
                public final HashMap<String, LinkDto> component1() {
                    return this.links;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final FormDto getForm() {
                    return this.form;
                }

                @NotNull
                public final GuestInfoFormDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull FormDto form) {
                    Intrinsics.checkNotNullParameter(links, "links");
                    Intrinsics.checkNotNullParameter(form, "form");
                    return new GuestInfoFormDto(links, form);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof GuestInfoFormDto)) {
                        return false;
                    }
                    GuestInfoFormDto guestInfoFormDto = (GuestInfoFormDto) other;
                    return Intrinsics.areEqual(this.links, guestInfoFormDto.links) && Intrinsics.areEqual(this.form, guestInfoFormDto.form);
                }

                @NotNull
                public final FormDto getForm() {
                    return this.form;
                }

                @NotNull
                public final HashMap<String, LinkDto> getLinks() {
                    return this.links;
                }

                public int hashCode() {
                    return (this.links.hashCode() * 31) + this.form.hashCode();
                }

                @NotNull
                public String toString() {
                    return "GuestInfoFormDto(links=" + this.links + ", form=" + this.form + ")";
                }
            }

            @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#BQ\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J]\u0010\u001d\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\bHÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ParticipantsDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "offset", "", "limit", "total", "entries", "", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ParticipantsDto$EntryDto;", "<init>", "(Ljava/util/HashMap;IIILjava/util/List;)V", "getLinks", "()Ljava/util/HashMap;", "getOffset", "()I", "getLimit", "getTotal", "getEntries", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "EntryDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ParticipantsDto {

                @NotNull
                private final List<EntryDto> entries;
                private final int limit;

                @NotNull
                private final HashMap<String, LinkDto> links;
                private final int offset;
                private final int total;

                @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B3\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u0010\u001a\u00020\bHÆ\u0003J9\u0010\u0011\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ParticipantsDto$EntryDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "participant", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ParticipantsDto$EntryDto$ParticipantDto;", "<init>", "(Ljava/util/HashMap;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ParticipantsDto$EntryDto$ParticipantDto;)V", "getLinks", "()Ljava/util/HashMap;", "getParticipant", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ParticipantsDto$EntryDto$ParticipantDto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ParticipantDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class EntryDto {

                    @NotNull
                    private final HashMap<String, LinkDto> links;

                    @NotNull
                    private final ParticipantDto participant;

                    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ParticipantsDto$EntryDto$ParticipantDto;", "", "participantId", "", "primary", "", "age", "", "infantSittingWithAdult", "<init>", "(Ljava/lang/String;ZIZ)V", "getParticipantId", "()Ljava/lang/String;", "getPrimary", "()Z", "getAge", "()I", "getInfantSittingWithAdult", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                    public static final /* data */ class ParticipantDto {
                        private final int age;
                        private final boolean infantSittingWithAdult;

                        @NotNull
                        private final String participantId;
                        private final boolean primary;

                        public ParticipantDto(@NotNull String str, boolean z, int i, boolean z2) {
                            Intrinsics.checkNotNullParameter(str, "participantId");
                            this.participantId = str;
                            this.primary = z;
                            this.age = i;
                            this.infantSittingWithAdult = z2;
                        }

                        public static /* synthetic */ ParticipantDto copy$default(ParticipantDto participantDto, String str, boolean z, int i, boolean z2, int i2, Object obj) {
                            if ((i2 & 1) != 0) {
                                str = participantDto.participantId;
                            }
                            if ((i2 & 2) != 0) {
                                z = participantDto.primary;
                            }
                            if ((i2 & 4) != 0) {
                                i = participantDto.age;
                            }
                            if ((i2 & 8) != 0) {
                                z2 = participantDto.infantSittingWithAdult;
                            }
                            return participantDto.copy(str, z, i, z2);
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component1, reason: from getter */
                        public final String getParticipantId() {
                            return this.participantId;
                        }

                        /* JADX INFO: renamed from: component2, reason: from getter */
                        public final boolean getPrimary() {
                            return this.primary;
                        }

                        /* JADX INFO: renamed from: component3, reason: from getter */
                        public final int getAge() {
                            return this.age;
                        }

                        /* JADX INFO: renamed from: component4, reason: from getter */
                        public final boolean getInfantSittingWithAdult() {
                            return this.infantSittingWithAdult;
                        }

                        @NotNull
                        public final ParticipantDto copy(@NotNull String participantId, boolean primary, int age, boolean infantSittingWithAdult) {
                            Intrinsics.checkNotNullParameter(participantId, "participantId");
                            return new ParticipantDto(participantId, primary, age, infantSittingWithAdult);
                        }

                        public boolean equals(@Nullable Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof ParticipantDto)) {
                                return false;
                            }
                            ParticipantDto participantDto = (ParticipantDto) other;
                            return Intrinsics.areEqual(this.participantId, participantDto.participantId) && this.primary == participantDto.primary && this.age == participantDto.age && this.infantSittingWithAdult == participantDto.infantSittingWithAdult;
                        }

                        public final int getAge() {
                            return this.age;
                        }

                        public final boolean getInfantSittingWithAdult() {
                            return this.infantSittingWithAdult;
                        }

                        @NotNull
                        public final String getParticipantId() {
                            return this.participantId;
                        }

                        public final boolean getPrimary() {
                            return this.primary;
                        }

                        public int hashCode() {
                            return (((((this.participantId.hashCode() * 31) + Boolean.hashCode(this.primary)) * 31) + Integer.hashCode(this.age)) * 31) + Boolean.hashCode(this.infantSittingWithAdult);
                        }

                        @NotNull
                        public String toString() {
                            return "ParticipantDto(participantId=" + this.participantId + ", primary=" + this.primary + ", age=" + this.age + ", infantSittingWithAdult=" + this.infantSittingWithAdult + ")";
                        }
                    }

                    public EntryDto(@NotNull HashMap<String, LinkDto> map, @NotNull ParticipantDto participantDto) {
                        Intrinsics.checkNotNullParameter(map, "links");
                        Intrinsics.checkNotNullParameter(participantDto, "participant");
                        this.links = map;
                        this.participant = participantDto;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static /* synthetic */ EntryDto copy$default(EntryDto entryDto, HashMap map, ParticipantDto participantDto, int i, Object obj) {
                        if ((i & 1) != 0) {
                            map = entryDto.links;
                        }
                        if ((i & 2) != 0) {
                            participantDto = entryDto.participant;
                        }
                        return entryDto.copy(map, participantDto);
                    }

                    @NotNull
                    public final HashMap<String, LinkDto> component1() {
                        return this.links;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final ParticipantDto getParticipant() {
                        return this.participant;
                    }

                    @NotNull
                    public final EntryDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull ParticipantDto participant) {
                        Intrinsics.checkNotNullParameter(links, "links");
                        Intrinsics.checkNotNullParameter(participant, "participant");
                        return new EntryDto(links, participant);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof EntryDto)) {
                            return false;
                        }
                        EntryDto entryDto = (EntryDto) other;
                        return Intrinsics.areEqual(this.links, entryDto.links) && Intrinsics.areEqual(this.participant, entryDto.participant);
                    }

                    @NotNull
                    public final HashMap<String, LinkDto> getLinks() {
                        return this.links;
                    }

                    @NotNull
                    public final ParticipantDto getParticipant() {
                        return this.participant;
                    }

                    public int hashCode() {
                        return (this.links.hashCode() * 31) + this.participant.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "EntryDto(links=" + this.links + ", participant=" + this.participant + ")";
                    }
                }

                public ParticipantsDto(@NotNull HashMap<String, LinkDto> map, int i, int i2, int i3, @NotNull List<EntryDto> list) {
                    Intrinsics.checkNotNullParameter(map, "links");
                    Intrinsics.checkNotNullParameter(list, "entries");
                    this.links = map;
                    this.offset = i;
                    this.limit = i2;
                    this.total = i3;
                    this.entries = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ ParticipantsDto copy$default(ParticipantsDto participantsDto, HashMap map, int i, int i2, int i3, List list, int i4, Object obj) {
                    if ((i4 & 1) != 0) {
                        map = participantsDto.links;
                    }
                    if ((i4 & 2) != 0) {
                        i = participantsDto.offset;
                    }
                    if ((i4 & 4) != 0) {
                        i2 = participantsDto.limit;
                    }
                    if ((i4 & 8) != 0) {
                        i3 = participantsDto.total;
                    }
                    if ((i4 & 16) != 0) {
                        list = participantsDto.entries;
                    }
                    List list2 = list;
                    int i5 = i2;
                    return participantsDto.copy(map, i, i5, i3, list2);
                }

                @NotNull
                public final HashMap<String, LinkDto> component1() {
                    return this.links;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final int getOffset() {
                    return this.offset;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final int getLimit() {
                    return this.limit;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final int getTotal() {
                    return this.total;
                }

                @NotNull
                public final List<EntryDto> component5() {
                    return this.entries;
                }

                @NotNull
                public final ParticipantsDto copy(@NotNull HashMap<String, LinkDto> links, int offset, int limit, int total, @NotNull List<EntryDto> entries) {
                    Intrinsics.checkNotNullParameter(links, "links");
                    Intrinsics.checkNotNullParameter(entries, "entries");
                    return new ParticipantsDto(links, offset, limit, total, entries);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ParticipantsDto)) {
                        return false;
                    }
                    ParticipantsDto participantsDto = (ParticipantsDto) other;
                    return Intrinsics.areEqual(this.links, participantsDto.links) && this.offset == participantsDto.offset && this.limit == participantsDto.limit && this.total == participantsDto.total && Intrinsics.areEqual(this.entries, participantsDto.entries);
                }

                @NotNull
                public final List<EntryDto> getEntries() {
                    return this.entries;
                }

                public final int getLimit() {
                    return this.limit;
                }

                @NotNull
                public final HashMap<String, LinkDto> getLinks() {
                    return this.links;
                }

                public final int getOffset() {
                    return this.offset;
                }

                public final int getTotal() {
                    return this.total;
                }

                public int hashCode() {
                    return (((((((this.links.hashCode() * 31) + Integer.hashCode(this.offset)) * 31) + Integer.hashCode(this.limit)) * 31) + Integer.hashCode(this.total)) * 31) + this.entries.hashCode();
                }

                @NotNull
                public String toString() {
                    return "ParticipantsDto(links=" + this.links + ", offset=" + this.offset + ", limit=" + this.limit + ", total=" + this.total + ", entries=" + this.entries + ")";
                }
            }

            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$PricingDto;", "", "totalPrice", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$PricingDto$TotalPriceDto;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$PricingDto$TotalPriceDto;)V", "getTotalPrice", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$PricingDto$TotalPriceDto;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "TotalPriceDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class PricingDto {

                @NotNull
                private final TotalPriceDto totalPrice;

                @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$PricingDto$TotalPriceDto;", "", "subtotal", "", "tax", "gratuity", "total", "currency", "taxIncluded", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getSubtotal", "()Ljava/lang/String;", "getTax", "getGratuity", "getTotal", "getCurrency", "getTaxIncluded", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class TotalPriceDto {

                    @NotNull
                    private final String currency;

                    @NotNull
                    private final String gratuity;

                    @NotNull
                    private final String subtotal;

                    @NotNull
                    private final String tax;
                    private final boolean taxIncluded;

                    @NotNull
                    private final String total;

                    public TotalPriceDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, boolean z) {
                        Intrinsics.checkNotNullParameter(str, "subtotal");
                        Intrinsics.checkNotNullParameter(str2, "tax");
                        Intrinsics.checkNotNullParameter(str3, "gratuity");
                        Intrinsics.checkNotNullParameter(str4, "total");
                        Intrinsics.checkNotNullParameter(str5, "currency");
                        this.subtotal = str;
                        this.tax = str2;
                        this.gratuity = str3;
                        this.total = str4;
                        this.currency = str5;
                        this.taxIncluded = z;
                    }

                    public static /* synthetic */ TotalPriceDto copy$default(TotalPriceDto totalPriceDto, String str, String str2, String str3, String str4, String str5, boolean z, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = totalPriceDto.subtotal;
                        }
                        if ((i & 2) != 0) {
                            str2 = totalPriceDto.tax;
                        }
                        if ((i & 4) != 0) {
                            str3 = totalPriceDto.gratuity;
                        }
                        if ((i & 8) != 0) {
                            str4 = totalPriceDto.total;
                        }
                        if ((i & 16) != 0) {
                            str5 = totalPriceDto.currency;
                        }
                        if ((i & 32) != 0) {
                            z = totalPriceDto.taxIncluded;
                        }
                        String str6 = str5;
                        boolean z2 = z;
                        return totalPriceDto.copy(str, str2, str3, str4, str6, z2);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getSubtotal() {
                        return this.subtotal;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getTax() {
                        return this.tax;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getGratuity() {
                        return this.gratuity;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final String getTotal() {
                        return this.total;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component5, reason: from getter */
                    public final String getCurrency() {
                        return this.currency;
                    }

                    /* JADX INFO: renamed from: component6, reason: from getter */
                    public final boolean getTaxIncluded() {
                        return this.taxIncluded;
                    }

                    @NotNull
                    public final TotalPriceDto copy(@NotNull String subtotal, @NotNull String tax, @NotNull String gratuity, @NotNull String total, @NotNull String currency, boolean taxIncluded) {
                        Intrinsics.checkNotNullParameter(subtotal, "subtotal");
                        Intrinsics.checkNotNullParameter(tax, "tax");
                        Intrinsics.checkNotNullParameter(gratuity, "gratuity");
                        Intrinsics.checkNotNullParameter(total, "total");
                        Intrinsics.checkNotNullParameter(currency, "currency");
                        return new TotalPriceDto(subtotal, tax, gratuity, total, currency, taxIncluded);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof TotalPriceDto)) {
                            return false;
                        }
                        TotalPriceDto totalPriceDto = (TotalPriceDto) other;
                        return Intrinsics.areEqual(this.subtotal, totalPriceDto.subtotal) && Intrinsics.areEqual(this.tax, totalPriceDto.tax) && Intrinsics.areEqual(this.gratuity, totalPriceDto.gratuity) && Intrinsics.areEqual(this.total, totalPriceDto.total) && Intrinsics.areEqual(this.currency, totalPriceDto.currency) && this.taxIncluded == totalPriceDto.taxIncluded;
                    }

                    @NotNull
                    public final String getCurrency() {
                        return this.currency;
                    }

                    @NotNull
                    public final String getGratuity() {
                        return this.gratuity;
                    }

                    @NotNull
                    public final String getSubtotal() {
                        return this.subtotal;
                    }

                    @NotNull
                    public final String getTax() {
                        return this.tax;
                    }

                    public final boolean getTaxIncluded() {
                        return this.taxIncluded;
                    }

                    @NotNull
                    public final String getTotal() {
                        return this.total;
                    }

                    public int hashCode() {
                        return (((((((((this.subtotal.hashCode() * 31) + this.tax.hashCode()) * 31) + this.gratuity.hashCode()) * 31) + this.total.hashCode()) * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.taxIncluded);
                    }

                    @NotNull
                    public String toString() {
                        return "TotalPriceDto(subtotal=" + this.subtotal + ", tax=" + this.tax + ", gratuity=" + this.gratuity + ", total=" + this.total + ", currency=" + this.currency + ", taxIncluded=" + this.taxIncluded + ")";
                    }
                }

                public PricingDto(@NotNull TotalPriceDto totalPriceDto) {
                    Intrinsics.checkNotNullParameter(totalPriceDto, "totalPrice");
                    this.totalPrice = totalPriceDto;
                }

                public static /* synthetic */ PricingDto copy$default(PricingDto pricingDto, TotalPriceDto totalPriceDto, int i, Object obj) {
                    if ((i & 1) != 0) {
                        totalPriceDto = pricingDto.totalPrice;
                    }
                    return pricingDto.copy(totalPriceDto);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final TotalPriceDto getTotalPrice() {
                    return this.totalPrice;
                }

                @NotNull
                public final PricingDto copy(@NotNull TotalPriceDto totalPrice) {
                    Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
                    return new PricingDto(totalPrice);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof PricingDto) && Intrinsics.areEqual(this.totalPrice, ((PricingDto) other).totalPrice);
                }

                @NotNull
                public final TotalPriceDto getTotalPrice() {
                    return this.totalPrice;
                }

                public int hashCode() {
                    return this.totalPrice.hashCode();
                }

                @NotNull
                public String toString() {
                    return "PricingDto(totalPrice=" + this.totalPrice + ")";
                }
            }

            public EntryDto(@NotNull HashMap<String, LinkDto> map, @NotNull String str, @NotNull ComponentsDto componentsDto, @NotNull PricingDto pricingDto, @NotNull GuestInfoFormDto guestInfoFormDto, @NotNull ParticipantsDto participantsDto, boolean z, int i, @Nullable String str2, @Nullable EntitlementAssignmentDto entitlementAssignmentDto) {
                Intrinsics.checkNotNullParameter(map, "links");
                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                Intrinsics.checkNotNullParameter(componentsDto, "components");
                Intrinsics.checkNotNullParameter(pricingDto, "pricing");
                Intrinsics.checkNotNullParameter(guestInfoFormDto, "guestInfoForm");
                Intrinsics.checkNotNullParameter(participantsDto, DineConstants.PARTICIPANTS);
                this.links = map;
                this.type = str;
                this.components = componentsDto;
                this.pricing = pricingDto;
                this.guestInfoForm = guestInfoFormDto;
                this.participants = participantsDto;
                this.guestsEditable = z;
                this.timeToThaw = i;
                this.confirmationNumber = str2;
                this.entitlementAssignment = entitlementAssignmentDto;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ EntryDto copy$default(EntryDto entryDto, HashMap map, String str, ComponentsDto componentsDto, PricingDto pricingDto, GuestInfoFormDto guestInfoFormDto, ParticipantsDto participantsDto, boolean z, int i, String str2, EntitlementAssignmentDto entitlementAssignmentDto, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    map = entryDto.links;
                }
                if ((i2 & 2) != 0) {
                    str = entryDto.type;
                }
                if ((i2 & 4) != 0) {
                    componentsDto = entryDto.components;
                }
                if ((i2 & 8) != 0) {
                    pricingDto = entryDto.pricing;
                }
                if ((i2 & 16) != 0) {
                    guestInfoFormDto = entryDto.guestInfoForm;
                }
                if ((i2 & 32) != 0) {
                    participantsDto = entryDto.participants;
                }
                if ((i2 & 64) != 0) {
                    z = entryDto.guestsEditable;
                }
                if ((i2 & 128) != 0) {
                    i = entryDto.timeToThaw;
                }
                if ((i2 & 256) != 0) {
                    str2 = entryDto.confirmationNumber;
                }
                if ((i2 & 512) != 0) {
                    entitlementAssignmentDto = entryDto.entitlementAssignment;
                }
                String str3 = str2;
                EntitlementAssignmentDto entitlementAssignmentDto2 = entitlementAssignmentDto;
                boolean z2 = z;
                int i3 = i;
                GuestInfoFormDto guestInfoFormDto2 = guestInfoFormDto;
                ParticipantsDto participantsDto2 = participantsDto;
                return entryDto.copy(map, str, componentsDto, pricingDto, guestInfoFormDto2, participantsDto2, z2, i3, str3, entitlementAssignmentDto2);
            }

            @NotNull
            public final HashMap<String, LinkDto> component1() {
                return this.links;
            }

            @Nullable
            /* JADX INFO: renamed from: component10, reason: from getter */
            public final EntitlementAssignmentDto getEntitlementAssignment() {
                return this.entitlementAssignment;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getType() {
                return this.type;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final ComponentsDto getComponents() {
                return this.components;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final PricingDto getPricing() {
                return this.pricing;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final GuestInfoFormDto getGuestInfoForm() {
                return this.guestInfoForm;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final ParticipantsDto getParticipants() {
                return this.participants;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final boolean getGuestsEditable() {
                return this.guestsEditable;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final int getTimeToThaw() {
                return this.timeToThaw;
            }

            @Nullable
            /* JADX INFO: renamed from: component9, reason: from getter */
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @NotNull
            public final EntryDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull String type, @NotNull ComponentsDto components, @NotNull PricingDto pricing, @NotNull GuestInfoFormDto guestInfoForm, @NotNull ParticipantsDto participants, boolean guestsEditable, int timeToThaw, @Nullable String confirmationNumber, @Nullable EntitlementAssignmentDto entitlementAssignment) {
                Intrinsics.checkNotNullParameter(links, "links");
                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                Intrinsics.checkNotNullParameter(components, "components");
                Intrinsics.checkNotNullParameter(pricing, "pricing");
                Intrinsics.checkNotNullParameter(guestInfoForm, "guestInfoForm");
                Intrinsics.checkNotNullParameter(participants, DineConstants.PARTICIPANTS);
                return new EntryDto(links, type, components, pricing, guestInfoForm, participants, guestsEditable, timeToThaw, confirmationNumber, entitlementAssignment);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof EntryDto)) {
                    return false;
                }
                EntryDto entryDto = (EntryDto) other;
                return Intrinsics.areEqual(this.links, entryDto.links) && Intrinsics.areEqual(this.type, entryDto.type) && Intrinsics.areEqual(this.components, entryDto.components) && Intrinsics.areEqual(this.pricing, entryDto.pricing) && Intrinsics.areEqual(this.guestInfoForm, entryDto.guestInfoForm) && Intrinsics.areEqual(this.participants, entryDto.participants) && this.guestsEditable == entryDto.guestsEditable && this.timeToThaw == entryDto.timeToThaw && Intrinsics.areEqual(this.confirmationNumber, entryDto.confirmationNumber) && Intrinsics.areEqual(this.entitlementAssignment, entryDto.entitlementAssignment);
            }

            @NotNull
            public final ComponentsDto getComponents() {
                return this.components;
            }

            @Nullable
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @Nullable
            public final EntitlementAssignmentDto getEntitlementAssignment() {
                return this.entitlementAssignment;
            }

            @NotNull
            public final GuestInfoFormDto getGuestInfoForm() {
                return this.guestInfoForm;
            }

            public final boolean getGuestsEditable() {
                return this.guestsEditable;
            }

            @NotNull
            public final HashMap<String, LinkDto> getLinks() {
                return this.links;
            }

            @NotNull
            public final ParticipantsDto getParticipants() {
                return this.participants;
            }

            @NotNull
            public final PricingDto getPricing() {
                return this.pricing;
            }

            public final int getTimeToThaw() {
                return this.timeToThaw;
            }

            @NotNull
            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                int iHashCode = ((((((((((((((this.links.hashCode() * 31) + this.type.hashCode()) * 31) + this.components.hashCode()) * 31) + this.pricing.hashCode()) * 31) + this.guestInfoForm.hashCode()) * 31) + this.participants.hashCode()) * 31) + Boolean.hashCode(this.guestsEditable)) * 31) + Integer.hashCode(this.timeToThaw)) * 31;
                String str = this.confirmationNumber;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                EntitlementAssignmentDto entitlementAssignmentDto = this.entitlementAssignment;
                return iHashCode2 + (entitlementAssignmentDto != null ? entitlementAssignmentDto.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "EntryDto(links=" + this.links + ", type=" + this.type + ", components=" + this.components + ", pricing=" + this.pricing + ", guestInfoForm=" + this.guestInfoForm + ", participants=" + this.participants + ", guestsEditable=" + this.guestsEditable + ", timeToThaw=" + this.timeToThaw + ", confirmationNumber=" + this.confirmationNumber + ", entitlementAssignment=" + this.entitlementAssignment + ")";
            }
        }

        public OrderItemsDto(@NotNull HashMap<String, LinkDto> map, int i, int i2, int i3, @NotNull List<EntryDto> list) {
            Intrinsics.checkNotNullParameter(map, "links");
            Intrinsics.checkNotNullParameter(list, "entries");
            this.links = map;
            this.offset = i;
            this.limit = i2;
            this.total = i3;
            this.entries = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderItemsDto copy$default(OrderItemsDto orderItemsDto, HashMap map, int i, int i2, int i3, List list, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                map = orderItemsDto.links;
            }
            if ((i4 & 2) != 0) {
                i = orderItemsDto.offset;
            }
            if ((i4 & 4) != 0) {
                i2 = orderItemsDto.limit;
            }
            if ((i4 & 8) != 0) {
                i3 = orderItemsDto.total;
            }
            if ((i4 & 16) != 0) {
                list = orderItemsDto.entries;
            }
            List list2 = list;
            int i5 = i2;
            return orderItemsDto.copy(map, i, i5, i3, list2);
        }

        @NotNull
        public final HashMap<String, LinkDto> component1() {
            return this.links;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getOffset() {
            return this.offset;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getLimit() {
            return this.limit;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        @NotNull
        public final List<EntryDto> component5() {
            return this.entries;
        }

        @NotNull
        public final OrderItemsDto copy(@NotNull HashMap<String, LinkDto> links, int offset, int limit, int total, @NotNull List<EntryDto> entries) {
            Intrinsics.checkNotNullParameter(links, "links");
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new OrderItemsDto(links, offset, limit, total, entries);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderItemsDto)) {
                return false;
            }
            OrderItemsDto orderItemsDto = (OrderItemsDto) other;
            return Intrinsics.areEqual(this.links, orderItemsDto.links) && this.offset == orderItemsDto.offset && this.limit == orderItemsDto.limit && this.total == orderItemsDto.total && Intrinsics.areEqual(this.entries, orderItemsDto.entries);
        }

        @NotNull
        public final List<EntryDto> getEntries() {
            return this.entries;
        }

        public final int getLimit() {
            return this.limit;
        }

        @NotNull
        public final HashMap<String, LinkDto> getLinks() {
            return this.links;
        }

        public final int getOffset() {
            return this.offset;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((((((this.links.hashCode() * 31) + Integer.hashCode(this.offset)) * 31) + Integer.hashCode(this.limit)) * 31) + Integer.hashCode(this.total)) * 31) + this.entries.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrderItemsDto(links=" + this.links + ", offset=" + this.offset + ", limit=" + this.limit + ", total=" + this.total + ", entries=" + this.entries + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$PaymentSession;", "", DineCrashHelper.DINE_APP_SESSION_TOKEN, "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$PaymentSession$SessionToken;", "appClientId", "", DineCrashHelper.DINE_APP_HMAC_HASH, "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$PaymentSession$SessionToken;Ljava/lang/String;Ljava/lang/String;)V", "getSessionToken", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$PaymentSession$SessionToken;", "getAppClientId", "()Ljava/lang/String;", "getHmacHash", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "SessionToken", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentSession {

        @Nullable
        private final String appClientId;

        @Nullable
        private final String hmacHash;

        @NotNull
        private final SessionToken sessionToken;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$PaymentSession$SessionToken;", "", "tokenValue", "", "<init>", "(Ljava/lang/String;)V", "getTokenValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SessionToken {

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

        public PaymentSession(@NotNull SessionToken sessionToken, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(sessionToken, DineCrashHelper.DINE_APP_SESSION_TOKEN);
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

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAppClientId() {
            return this.appClientId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHmacHash() {
            return this.hmacHash;
        }

        @NotNull
        public final PaymentSession copy(@NotNull SessionToken sessionToken, @Nullable String appClientId, @Nullable String hmacHash) {
            Intrinsics.checkNotNullParameter(sessionToken, DineCrashHelper.DINE_APP_SESSION_TOKEN);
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

        @Nullable
        public final String getAppClientId() {
            return this.appClientId;
        }

        @Nullable
        public final String getHmacHash() {
            return this.hmacHash;
        }

        @NotNull
        public final SessionToken getSessionToken() {
            return this.sessionToken;
        }

        public int hashCode() {
            int iHashCode = this.sessionToken.hashCode() * 31;
            String str = this.appClientId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.hmacHash;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PaymentSession(sessionToken=" + this.sessionToken + ", appClientId=" + this.appClientId + ", hmacHash=" + this.hmacHash + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$RemainingBalanceDto;", "", "total", "", "currency", "taxIncluded", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTotal", "()Ljava/lang/String;", "getCurrency", "getTaxIncluded", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RemainingBalanceDto {

        @NotNull
        private final String currency;
        private final boolean taxIncluded;

        @NotNull
        private final String total;

        public RemainingBalanceDto(@NotNull String str, @NotNull String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "total");
            Intrinsics.checkNotNullParameter(str2, "currency");
            this.total = str;
            this.currency = str2;
            this.taxIncluded = z;
        }

        public static /* synthetic */ RemainingBalanceDto copy$default(RemainingBalanceDto remainingBalanceDto, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = remainingBalanceDto.total;
            }
            if ((i & 2) != 0) {
                str2 = remainingBalanceDto.currency;
            }
            if ((i & 4) != 0) {
                z = remainingBalanceDto.taxIncluded;
            }
            return remainingBalanceDto.copy(str, str2, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTotal() {
            return this.total;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCurrency() {
            return this.currency;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getTaxIncluded() {
            return this.taxIncluded;
        }

        @NotNull
        public final RemainingBalanceDto copy(@NotNull String total, @NotNull String currency, boolean taxIncluded) {
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new RemainingBalanceDto(total, currency, taxIncluded);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RemainingBalanceDto)) {
                return false;
            }
            RemainingBalanceDto remainingBalanceDto = (RemainingBalanceDto) other;
            return Intrinsics.areEqual(this.total, remainingBalanceDto.total) && Intrinsics.areEqual(this.currency, remainingBalanceDto.currency) && this.taxIncluded == remainingBalanceDto.taxIncluded;
        }

        @NotNull
        public final String getCurrency() {
            return this.currency;
        }

        public final boolean getTaxIncluded() {
            return this.taxIncluded;
        }

        @NotNull
        public final String getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((this.total.hashCode() * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.taxIncluded);
        }

        @NotNull
        public String toString() {
            return "RemainingBalanceDto(total=" + this.total + ", currency=" + this.currency + ", taxIncluded=" + this.taxIncluded + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$SubmissionContextDto;", "", "requiresName", "", "requiresPhone", "<init>", "(ZZ)V", "getRequiresName", "()Z", "getRequiresPhone", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SubmissionContextDto {
        private final boolean requiresName;
        private final boolean requiresPhone;

        public SubmissionContextDto(boolean z, boolean z2) {
            this.requiresName = z;
            this.requiresPhone = z2;
        }

        public static /* synthetic */ SubmissionContextDto copy$default(SubmissionContextDto submissionContextDto, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = submissionContextDto.requiresName;
            }
            if ((i & 2) != 0) {
                z2 = submissionContextDto.requiresPhone;
            }
            return submissionContextDto.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getRequiresName() {
            return this.requiresName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getRequiresPhone() {
            return this.requiresPhone;
        }

        @NotNull
        public final SubmissionContextDto copy(boolean requiresName, boolean requiresPhone) {
            return new SubmissionContextDto(requiresName, requiresPhone);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubmissionContextDto)) {
                return false;
            }
            SubmissionContextDto submissionContextDto = (SubmissionContextDto) other;
            return this.requiresName == submissionContextDto.requiresName && this.requiresPhone == submissionContextDto.requiresPhone;
        }

        public final boolean getRequiresName() {
            return this.requiresName;
        }

        public final boolean getRequiresPhone() {
            return this.requiresPhone;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.requiresName) * 31) + Boolean.hashCode(this.requiresPhone);
        }

        @NotNull
        public String toString() {
            return "SubmissionContextDto(requiresName=" + this.requiresName + ", requiresPhone=" + this.requiresPhone + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001)Bi\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\t\u0010!\u001a\u00020\u0004HÆ\u0003Jy\u0010\"\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u0004HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014¨\u0006*"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", DineConstants.DEEP_LINK_PARAMETER_ID, DineCrashHelper.DINE_RESERVATION_TYPE, "name", "policies", "", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto;", "confirmationPolicies", "bookingTermsAndConditions", "<init>", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getLinks", "()Ljava/util/HashMap;", "getId", "()Ljava/lang/String;", "getType", "getName", "getPolicies", "()Ljava/util/List;", "getConfirmationPolicies", "getBookingTermsAndConditions", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "PolicyDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TermsAndConditionsDto {

        @NotNull
        private final String bookingTermsAndConditions;

        @Nullable
        private final List<PolicyDto> confirmationPolicies;

        @NotNull
        private final String id;

        @NotNull
        private final HashMap<String, LinkDto> links;

        @NotNull
        private final String name;

        @NotNull
        private final List<PolicyDto> policies;

        @NotNull
        private final String type;

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002&'BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012(\u0010\u0005\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b`\t0\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J+\u0010\u001b\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b`\t0\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\rHÆ\u0003Jg\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032*\b\u0002\u0010\u0005\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b`\t0\u00062\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R3\u0010\u0005\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b`\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto;", "", DineConstants.DEEP_LINK_PARAMETER_ID, "", "name", "descriptions", "", "Ljava/util/HashMap;", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto$DescriptionDto;", "Lkotlin/collections/HashMap;", PhotoPassConstants.CATEGORY_KEY, "source", "media", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto;)V", "getId", "()Ljava/lang/String;", "getName", "getDescriptions", "()Ljava/util/List;", "getCategory", "getSource", "getMedia", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "DescriptionDto", "MediaDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PolicyDto {

            @NotNull
            private final String category;

            @NotNull
            private final List<HashMap<String, DescriptionDto>> descriptions;

            @NotNull
            private final String id;

            @NotNull
            private final MediaDto media;

            @NotNull
            private final String name;

            @NotNull
            private final String source;

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto$DescriptionDto;", "", DineConstants.DEEP_LINK_PARAMETER_ID, "", "key", "text", DineCrashHelper.DINE_RESERVATION_TYPE, "usageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getKey", "getText", "getType", "getUsageType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class DescriptionDto {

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

                public DescriptionDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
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

                public static /* synthetic */ DescriptionDto copy$default(DescriptionDto descriptionDto, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = descriptionDto.id;
                    }
                    if ((i & 2) != 0) {
                        str2 = descriptionDto.key;
                    }
                    if ((i & 4) != 0) {
                        str3 = descriptionDto.text;
                    }
                    if ((i & 8) != 0) {
                        str4 = descriptionDto.type;
                    }
                    if ((i & 16) != 0) {
                        str5 = descriptionDto.usageType;
                    }
                    String str6 = str5;
                    String str7 = str3;
                    return descriptionDto.copy(str, str2, str7, str4, str6);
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
                public final DescriptionDto copy(@NotNull String id, @NotNull String key, @NotNull String text, @NotNull String type, @NotNull String usageType) {
                    Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                    Intrinsics.checkNotNullParameter(usageType, "usageType");
                    return new DescriptionDto(id, key, text, type, usageType);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof DescriptionDto)) {
                        return false;
                    }
                    DescriptionDto descriptionDto = (DescriptionDto) other;
                    return Intrinsics.areEqual(this.id, descriptionDto.id) && Intrinsics.areEqual(this.key, descriptionDto.key) && Intrinsics.areEqual(this.text, descriptionDto.text) && Intrinsics.areEqual(this.type, descriptionDto.type) && Intrinsics.areEqual(this.usageType, descriptionDto.usageType);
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
                    return "DescriptionDto(id=" + this.id + ", key=" + this.key + ", text=" + this.text + ", type=" + this.type + ", usageType=" + this.usageType + ")";
                }
            }

            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto;", "", "webFont", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto$WebFontDto;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto$WebFontDto;)V", "getWebFont", "()Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto$WebFontDto;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "WebFontDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class MediaDto {

                @SerializedName("webfont")
                @NotNull
                private final WebFontDto webFont;

                @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto$WebFontDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "hexCharacter", "htmlCharacter", "fontName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getHexCharacter", "getHtmlCharacter", "getFontName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class WebFontDto {

                    @NotNull
                    private final String fontName;

                    @NotNull
                    private final String hexCharacter;

                    @NotNull
                    private final String htmlCharacter;

                    @NotNull
                    private final String type;

                    public WebFontDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
                        Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                        Intrinsics.checkNotNullParameter(str2, "hexCharacter");
                        Intrinsics.checkNotNullParameter(str3, "htmlCharacter");
                        Intrinsics.checkNotNullParameter(str4, "fontName");
                        this.type = str;
                        this.hexCharacter = str2;
                        this.htmlCharacter = str3;
                        this.fontName = str4;
                    }

                    public static /* synthetic */ WebFontDto copy$default(WebFontDto webFontDto, String str, String str2, String str3, String str4, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = webFontDto.type;
                        }
                        if ((i & 2) != 0) {
                            str2 = webFontDto.hexCharacter;
                        }
                        if ((i & 4) != 0) {
                            str3 = webFontDto.htmlCharacter;
                        }
                        if ((i & 8) != 0) {
                            str4 = webFontDto.fontName;
                        }
                        return webFontDto.copy(str, str2, str3, str4);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getType() {
                        return this.type;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getHexCharacter() {
                        return this.hexCharacter;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getHtmlCharacter() {
                        return this.htmlCharacter;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final String getFontName() {
                        return this.fontName;
                    }

                    @NotNull
                    public final WebFontDto copy(@NotNull String type, @NotNull String hexCharacter, @NotNull String htmlCharacter, @NotNull String fontName) {
                        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                        Intrinsics.checkNotNullParameter(hexCharacter, "hexCharacter");
                        Intrinsics.checkNotNullParameter(htmlCharacter, "htmlCharacter");
                        Intrinsics.checkNotNullParameter(fontName, "fontName");
                        return new WebFontDto(type, hexCharacter, htmlCharacter, fontName);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof WebFontDto)) {
                            return false;
                        }
                        WebFontDto webFontDto = (WebFontDto) other;
                        return Intrinsics.areEqual(this.type, webFontDto.type) && Intrinsics.areEqual(this.hexCharacter, webFontDto.hexCharacter) && Intrinsics.areEqual(this.htmlCharacter, webFontDto.htmlCharacter) && Intrinsics.areEqual(this.fontName, webFontDto.fontName);
                    }

                    @NotNull
                    public final String getFontName() {
                        return this.fontName;
                    }

                    @NotNull
                    public final String getHexCharacter() {
                        return this.hexCharacter;
                    }

                    @NotNull
                    public final String getHtmlCharacter() {
                        return this.htmlCharacter;
                    }

                    @NotNull
                    public final String getType() {
                        return this.type;
                    }

                    public int hashCode() {
                        return (((((this.type.hashCode() * 31) + this.hexCharacter.hashCode()) * 31) + this.htmlCharacter.hashCode()) * 31) + this.fontName.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "WebFontDto(type=" + this.type + ", hexCharacter=" + this.hexCharacter + ", htmlCharacter=" + this.htmlCharacter + ", fontName=" + this.fontName + ")";
                    }
                }

                public MediaDto(@NotNull WebFontDto webFontDto) {
                    Intrinsics.checkNotNullParameter(webFontDto, "webFont");
                    this.webFont = webFontDto;
                }

                public static /* synthetic */ MediaDto copy$default(MediaDto mediaDto, WebFontDto webFontDto, int i, Object obj) {
                    if ((i & 1) != 0) {
                        webFontDto = mediaDto.webFont;
                    }
                    return mediaDto.copy(webFontDto);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final WebFontDto getWebFont() {
                    return this.webFont;
                }

                @NotNull
                public final MediaDto copy(@NotNull WebFontDto webFont) {
                    Intrinsics.checkNotNullParameter(webFont, "webFont");
                    return new MediaDto(webFont);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof MediaDto) && Intrinsics.areEqual(this.webFont, ((MediaDto) other).webFont);
                }

                @NotNull
                public final WebFontDto getWebFont() {
                    return this.webFont;
                }

                public int hashCode() {
                    return this.webFont.hashCode();
                }

                @NotNull
                public String toString() {
                    return "MediaDto(webFont=" + this.webFont + ")";
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public PolicyDto(@NotNull String str, @NotNull String str2, @NotNull List<? extends HashMap<String, DescriptionDto>> list, @NotNull String str3, @NotNull String str4, @NotNull MediaDto mediaDto) {
                Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(str2, "name");
                Intrinsics.checkNotNullParameter(list, "descriptions");
                Intrinsics.checkNotNullParameter(str3, PhotoPassConstants.CATEGORY_KEY);
                Intrinsics.checkNotNullParameter(str4, "source");
                Intrinsics.checkNotNullParameter(mediaDto, "media");
                this.id = str;
                this.name = str2;
                this.descriptions = list;
                this.category = str3;
                this.source = str4;
                this.media = mediaDto;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PolicyDto copy$default(PolicyDto policyDto, String str, String str2, List list, String str3, String str4, MediaDto mediaDto, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = policyDto.id;
                }
                if ((i & 2) != 0) {
                    str2 = policyDto.name;
                }
                if ((i & 4) != 0) {
                    list = policyDto.descriptions;
                }
                if ((i & 8) != 0) {
                    str3 = policyDto.category;
                }
                if ((i & 16) != 0) {
                    str4 = policyDto.source;
                }
                if ((i & 32) != 0) {
                    mediaDto = policyDto.media;
                }
                String str5 = str4;
                MediaDto mediaDto2 = mediaDto;
                return policyDto.copy(str, str2, list, str3, str5, mediaDto2);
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
            public final List<HashMap<String, DescriptionDto>> component3() {
                return this.descriptions;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCategory() {
                return this.category;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getSource() {
                return this.source;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final MediaDto getMedia() {
                return this.media;
            }

            @NotNull
            public final PolicyDto copy(@NotNull String id, @NotNull String name, @NotNull List<? extends HashMap<String, DescriptionDto>> descriptions, @NotNull String category, @NotNull String source, @NotNull MediaDto media) {
                Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(descriptions, "descriptions");
                Intrinsics.checkNotNullParameter(category, PhotoPassConstants.CATEGORY_KEY);
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(media, "media");
                return new PolicyDto(id, name, descriptions, category, source, media);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PolicyDto)) {
                    return false;
                }
                PolicyDto policyDto = (PolicyDto) other;
                return Intrinsics.areEqual(this.id, policyDto.id) && Intrinsics.areEqual(this.name, policyDto.name) && Intrinsics.areEqual(this.descriptions, policyDto.descriptions) && Intrinsics.areEqual(this.category, policyDto.category) && Intrinsics.areEqual(this.source, policyDto.source) && Intrinsics.areEqual(this.media, policyDto.media);
            }

            @NotNull
            public final String getCategory() {
                return this.category;
            }

            @NotNull
            public final List<HashMap<String, DescriptionDto>> getDescriptions() {
                return this.descriptions;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }

            @NotNull
            public final MediaDto getMedia() {
                return this.media;
            }

            @NotNull
            public final String getName() {
                return this.name;
            }

            @NotNull
            public final String getSource() {
                return this.source;
            }

            public int hashCode() {
                return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.descriptions.hashCode()) * 31) + this.category.hashCode()) * 31) + this.source.hashCode()) * 31) + this.media.hashCode();
            }

            @NotNull
            public String toString() {
                return "PolicyDto(id=" + this.id + ", name=" + this.name + ", descriptions=" + this.descriptions + ", category=" + this.category + ", source=" + this.source + ", media=" + this.media + ")";
            }
        }

        public TermsAndConditionsDto(@NotNull HashMap<String, LinkDto> map, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<PolicyDto> list, @Nullable List<PolicyDto> list2, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(map, "links");
            Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(str2, DineCrashHelper.DINE_RESERVATION_TYPE);
            Intrinsics.checkNotNullParameter(str3, "name");
            Intrinsics.checkNotNullParameter(list, "policies");
            Intrinsics.checkNotNullParameter(str4, "bookingTermsAndConditions");
            this.links = map;
            this.id = str;
            this.type = str2;
            this.name = str3;
            this.policies = list;
            this.confirmationPolicies = list2;
            this.bookingTermsAndConditions = str4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TermsAndConditionsDto copy$default(TermsAndConditionsDto termsAndConditionsDto, HashMap map, String str, String str2, String str3, List list, List list2, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                map = termsAndConditionsDto.links;
            }
            if ((i & 2) != 0) {
                str = termsAndConditionsDto.id;
            }
            if ((i & 4) != 0) {
                str2 = termsAndConditionsDto.type;
            }
            if ((i & 8) != 0) {
                str3 = termsAndConditionsDto.name;
            }
            if ((i & 16) != 0) {
                list = termsAndConditionsDto.policies;
            }
            if ((i & 32) != 0) {
                list2 = termsAndConditionsDto.confirmationPolicies;
            }
            if ((i & 64) != 0) {
                str4 = termsAndConditionsDto.bookingTermsAndConditions;
            }
            List list3 = list2;
            String str5 = str4;
            List list4 = list;
            String str6 = str2;
            return termsAndConditionsDto.copy(map, str, str6, str3, list4, list3, str5);
        }

        @NotNull
        public final HashMap<String, LinkDto> component1() {
            return this.links;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final List<PolicyDto> component5() {
            return this.policies;
        }

        @Nullable
        public final List<PolicyDto> component6() {
            return this.confirmationPolicies;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getBookingTermsAndConditions() {
            return this.bookingTermsAndConditions;
        }

        @NotNull
        public final TermsAndConditionsDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull String id, @NotNull String type, @NotNull String name, @NotNull List<PolicyDto> policies, @Nullable List<PolicyDto> confirmationPolicies, @NotNull String bookingTermsAndConditions) {
            Intrinsics.checkNotNullParameter(links, "links");
            Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(policies, "policies");
            Intrinsics.checkNotNullParameter(bookingTermsAndConditions, "bookingTermsAndConditions");
            return new TermsAndConditionsDto(links, id, type, name, policies, confirmationPolicies, bookingTermsAndConditions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TermsAndConditionsDto)) {
                return false;
            }
            TermsAndConditionsDto termsAndConditionsDto = (TermsAndConditionsDto) other;
            return Intrinsics.areEqual(this.links, termsAndConditionsDto.links) && Intrinsics.areEqual(this.id, termsAndConditionsDto.id) && Intrinsics.areEqual(this.type, termsAndConditionsDto.type) && Intrinsics.areEqual(this.name, termsAndConditionsDto.name) && Intrinsics.areEqual(this.policies, termsAndConditionsDto.policies) && Intrinsics.areEqual(this.confirmationPolicies, termsAndConditionsDto.confirmationPolicies) && Intrinsics.areEqual(this.bookingTermsAndConditions, termsAndConditionsDto.bookingTermsAndConditions);
        }

        @NotNull
        public final String getBookingTermsAndConditions() {
            return this.bookingTermsAndConditions;
        }

        @Nullable
        public final List<PolicyDto> getConfirmationPolicies() {
            return this.confirmationPolicies;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final HashMap<String, LinkDto> getLinks() {
            return this.links;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final List<PolicyDto> getPolicies() {
            return this.policies;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.links.hashCode() * 31) + this.id.hashCode()) * 31) + this.type.hashCode()) * 31) + this.name.hashCode()) * 31) + this.policies.hashCode()) * 31;
            List<PolicyDto> list = this.confirmationPolicies;
            return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.bookingTermsAndConditions.hashCode();
        }

        @NotNull
        public String toString() {
            return "TermsAndConditionsDto(links=" + this.links + ", id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", policies=" + this.policies + ", confirmationPolicies=" + this.confirmationPolicies + ", bookingTermsAndConditions=" + this.bookingTermsAndConditions + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TotalDepositDueDto;", "", "total", "", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "taxIncluded", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Currency;Z)V", "getTotal", "()Ljava/lang/String;", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getTaxIncluded", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TotalDepositDueDto {

        @NotNull
        private final Currency currency;
        private final boolean taxIncluded;

        @NotNull
        private final String total;

        public TotalDepositDueDto(@NotNull String str, @NotNull Currency currency, boolean z) {
            Intrinsics.checkNotNullParameter(str, "total");
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.total = str;
            this.currency = currency;
            this.taxIncluded = z;
        }

        public static /* synthetic */ TotalDepositDueDto copy$default(TotalDepositDueDto totalDepositDueDto, String str, Currency currency, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = totalDepositDueDto.total;
            }
            if ((i & 2) != 0) {
                currency = totalDepositDueDto.currency;
            }
            if ((i & 4) != 0) {
                z = totalDepositDueDto.taxIncluded;
            }
            return totalDepositDueDto.copy(str, currency, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTotal() {
            return this.total;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Currency getCurrency() {
            return this.currency;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getTaxIncluded() {
            return this.taxIncluded;
        }

        @NotNull
        public final TotalDepositDueDto copy(@NotNull String total, @NotNull Currency currency, boolean taxIncluded) {
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new TotalDepositDueDto(total, currency, taxIncluded);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TotalDepositDueDto)) {
                return false;
            }
            TotalDepositDueDto totalDepositDueDto = (TotalDepositDueDto) other;
            return Intrinsics.areEqual(this.total, totalDepositDueDto.total) && this.currency == totalDepositDueDto.currency && this.taxIncluded == totalDepositDueDto.taxIncluded;
        }

        @NotNull
        public final Currency getCurrency() {
            return this.currency;
        }

        public final boolean getTaxIncluded() {
            return this.taxIncluded;
        }

        @NotNull
        public final String getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((this.total.hashCode() * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.taxIncluded);
        }

        @NotNull
        public String toString() {
            return "TotalDepositDueDto(total=" + this.total + ", currency=" + this.currency + ", taxIncluded=" + this.taxIncluded + ")";
        }
    }

    public CreateOrderResponseDto(@NotNull HashMap<String, LinkDto> map, @NotNull PricingDto pricingDto, @NotNull RemainingBalanceDto remainingBalanceDto, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull TotalDepositDueDto totalDepositDueDto, @NotNull String str5, @NotNull String str6, boolean z, boolean z2, @NotNull DiningPlanInformationDto diningPlanInformationDto, @NotNull TermsAndConditionsDto termsAndConditionsDto, @Nullable List<GuestDto> list, @NotNull String str7, boolean z3, boolean z4, boolean z5, @NotNull SubmissionContextDto submissionContextDto, @NotNull OrderItemsDto orderItemsDto, boolean z6, int i, boolean z7, @NotNull String str8, boolean z8, boolean z9, boolean z10, boolean z11, @Nullable PaymentSession paymentSession, @Nullable MonthlyPaymentAmountDto monthlyPaymentAmountDto, @Nullable DownPaymentAmountDto downPaymentAmountDto, @Nullable PricingModalDto pricingModalDto) {
        Intrinsics.checkNotNullParameter(map, "links");
        Intrinsics.checkNotNullParameter(pricingDto, "pricing");
        Intrinsics.checkNotNullParameter(remainingBalanceDto, "remainingBalance");
        Intrinsics.checkNotNullParameter(str, "totalNumberOfItems");
        Intrinsics.checkNotNullParameter(str2, "status");
        Intrinsics.checkNotNullParameter(str3, DineCrashHelper.DINE_RESERVATION_TYPE);
        Intrinsics.checkNotNullParameter(str4, "bookingTermsAndConditions");
        Intrinsics.checkNotNullParameter(totalDepositDueDto, "totalDepositDue");
        Intrinsics.checkNotNullParameter(str5, "balanceDueDate");
        Intrinsics.checkNotNullParameter(str6, "depositDueDate");
        Intrinsics.checkNotNullParameter(diningPlanInformationDto, "diningPlanInformation");
        Intrinsics.checkNotNullParameter(termsAndConditionsDto, "termsAndConditions");
        Intrinsics.checkNotNullParameter(str7, PhotoPassConstants.STORE_ID_KEY);
        Intrinsics.checkNotNullParameter(submissionContextDto, "submissionContext");
        Intrinsics.checkNotNullParameter(orderItemsDto, "orderItems");
        Intrinsics.checkNotNullParameter(str8, "orderType");
        this.links = map;
        this.pricing = pricingDto;
        this.remainingBalance = remainingBalanceDto;
        this.totalNumberOfItems = str;
        this.status = str2;
        this.type = str3;
        this.bookingTermsAndConditions = str4;
        this.totalDepositDue = totalDepositDueDto;
        this.balanceDueDate = str5;
        this.depositDueDate = str6;
        this.prepayAnyway = z;
        this.diningPlanEligible = z2;
        this.diningPlanInformation = diningPlanInformationDto;
        this.termsAndConditions = termsAndConditionsDto;
        this.guests = list;
        this.storeId = str7;
        this.supportsInsurance = z3;
        this.insuranceSellable = z4;
        this.supportsDeliverySkip = z5;
        this.submissionContext = submissionContextDto;
        this.orderItems = orderItemsDto;
        this.holdEligible = z6;
        this.maxHoldDays = i;
        this.soCalAffiliation = z7;
        this.orderType = str8;
        this.taxExemptOrganization = z8;
        this.dtg = z9;
        this.isGift = z10;
        this.isGiftable = z11;
        this.paymentSession = paymentSession;
        this.monthlyPaymentAmount = monthlyPaymentAmountDto;
        this.downPaymentAmount = downPaymentAmountDto;
        this.pricingModal = pricingModalDto;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateOrderResponseDto copy$default(CreateOrderResponseDto createOrderResponseDto, HashMap map, PricingDto pricingDto, RemainingBalanceDto remainingBalanceDto, String str, String str2, String str3, String str4, TotalDepositDueDto totalDepositDueDto, String str5, String str6, boolean z, boolean z2, DiningPlanInformationDto diningPlanInformationDto, TermsAndConditionsDto termsAndConditionsDto, List list, String str7, boolean z3, boolean z4, boolean z5, SubmissionContextDto submissionContextDto, OrderItemsDto orderItemsDto, boolean z6, int i, boolean z7, String str8, boolean z8, boolean z9, boolean z10, boolean z11, PaymentSession paymentSession, MonthlyPaymentAmountDto monthlyPaymentAmountDto, DownPaymentAmountDto downPaymentAmountDto, PricingModalDto pricingModalDto, int i2, int i3, Object obj) {
        PricingModalDto pricingModalDto2;
        DownPaymentAmountDto downPaymentAmountDto2;
        HashMap map2 = (i2 & 1) != 0 ? createOrderResponseDto.links : map;
        PricingDto pricingDto2 = (i2 & 2) != 0 ? createOrderResponseDto.pricing : pricingDto;
        RemainingBalanceDto remainingBalanceDto2 = (i2 & 4) != 0 ? createOrderResponseDto.remainingBalance : remainingBalanceDto;
        String str9 = (i2 & 8) != 0 ? createOrderResponseDto.totalNumberOfItems : str;
        String str10 = (i2 & 16) != 0 ? createOrderResponseDto.status : str2;
        String str11 = (i2 & 32) != 0 ? createOrderResponseDto.type : str3;
        String str12 = (i2 & 64) != 0 ? createOrderResponseDto.bookingTermsAndConditions : str4;
        TotalDepositDueDto totalDepositDueDto2 = (i2 & 128) != 0 ? createOrderResponseDto.totalDepositDue : totalDepositDueDto;
        String str13 = (i2 & 256) != 0 ? createOrderResponseDto.balanceDueDate : str5;
        String str14 = (i2 & 512) != 0 ? createOrderResponseDto.depositDueDate : str6;
        boolean z12 = (i2 & 1024) != 0 ? createOrderResponseDto.prepayAnyway : z;
        boolean z13 = (i2 & 2048) != 0 ? createOrderResponseDto.diningPlanEligible : z2;
        DiningPlanInformationDto diningPlanInformationDto2 = (i2 & 4096) != 0 ? createOrderResponseDto.diningPlanInformation : diningPlanInformationDto;
        TermsAndConditionsDto termsAndConditionsDto2 = (i2 & 8192) != 0 ? createOrderResponseDto.termsAndConditions : termsAndConditionsDto;
        HashMap map3 = map2;
        List list2 = (i2 & 16384) != 0 ? createOrderResponseDto.guests : list;
        String str15 = (i2 & 32768) != 0 ? createOrderResponseDto.storeId : str7;
        boolean z14 = (i2 & ImageMetadata.CONTROL_AE_ANTIBANDING_MODE) != 0 ? createOrderResponseDto.supportsInsurance : z3;
        boolean z15 = (i2 & 131072) != 0 ? createOrderResponseDto.insuranceSellable : z4;
        boolean z16 = (i2 & 262144) != 0 ? createOrderResponseDto.supportsDeliverySkip : z5;
        SubmissionContextDto submissionContextDto2 = (i2 & ImageMetadata.LENS_APERTURE) != 0 ? createOrderResponseDto.submissionContext : submissionContextDto;
        OrderItemsDto orderItemsDto2 = (i2 & ImageMetadata.SHADING_MODE) != 0 ? createOrderResponseDto.orderItems : orderItemsDto;
        boolean z17 = (i2 & 2097152) != 0 ? createOrderResponseDto.holdEligible : z6;
        int i4 = (i2 & 4194304) != 0 ? createOrderResponseDto.maxHoldDays : i;
        boolean z18 = (i2 & 8388608) != 0 ? createOrderResponseDto.soCalAffiliation : z7;
        String str16 = (i2 & 16777216) != 0 ? createOrderResponseDto.orderType : str8;
        boolean z19 = (i2 & 33554432) != 0 ? createOrderResponseDto.taxExemptOrganization : z8;
        boolean z20 = (i2 & 67108864) != 0 ? createOrderResponseDto.dtg : z9;
        boolean z21 = (i2 & 134217728) != 0 ? createOrderResponseDto.isGift : z10;
        boolean z22 = (i2 & 268435456) != 0 ? createOrderResponseDto.isGiftable : z11;
        PaymentSession paymentSession2 = (i2 & 536870912) != 0 ? createOrderResponseDto.paymentSession : paymentSession;
        MonthlyPaymentAmountDto monthlyPaymentAmountDto2 = (i2 & 1073741824) != 0 ? createOrderResponseDto.monthlyPaymentAmount : monthlyPaymentAmountDto;
        DownPaymentAmountDto downPaymentAmountDto3 = (i2 & Integer.MIN_VALUE) != 0 ? createOrderResponseDto.downPaymentAmount : downPaymentAmountDto;
        if ((i3 & 1) != 0) {
            downPaymentAmountDto2 = downPaymentAmountDto3;
            pricingModalDto2 = createOrderResponseDto.pricingModal;
        } else {
            pricingModalDto2 = pricingModalDto;
            downPaymentAmountDto2 = downPaymentAmountDto3;
        }
        return createOrderResponseDto.copy(map3, pricingDto2, remainingBalanceDto2, str9, str10, str11, str12, totalDepositDueDto2, str13, str14, z12, z13, diningPlanInformationDto2, termsAndConditionsDto2, list2, str15, z14, z15, z16, submissionContextDto2, orderItemsDto2, z17, i4, z18, str16, z19, z20, z21, z22, paymentSession2, monthlyPaymentAmountDto2, downPaymentAmountDto2, pricingModalDto2);
    }

    @NotNull
    public final HashMap<String, LinkDto> component1() {
        return this.links;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDepositDueDate() {
        return this.depositDueDate;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getPrepayAnyway() {
        return this.prepayAnyway;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getDiningPlanEligible() {
        return this.diningPlanEligible;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final DiningPlanInformationDto getDiningPlanInformation() {
        return this.diningPlanInformation;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TermsAndConditionsDto getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @Nullable
    public final List<GuestDto> component15() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getSupportsInsurance() {
        return this.supportsInsurance;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getInsuranceSellable() {
        return this.insuranceSellable;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getSupportsDeliverySkip() {
        return this.supportsDeliverySkip;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PricingDto getPricing() {
        return this.pricing;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final SubmissionContextDto getSubmissionContext() {
        return this.submissionContext;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final OrderItemsDto getOrderItems() {
        return this.orderItems;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getHoldEligible() {
        return this.holdEligible;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getMaxHoldDays() {
        return this.maxHoldDays;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getSoCalAffiliation() {
        return this.soCalAffiliation;
    }

    @NotNull
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getTaxExemptOrganization() {
        return this.taxExemptOrganization;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getDtg() {
        return this.dtg;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getIsGift() {
        return this.isGift;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final boolean getIsGiftable() {
        return this.isGiftable;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RemainingBalanceDto getRemainingBalance() {
        return this.remainingBalance;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final MonthlyPaymentAmountDto getMonthlyPaymentAmount() {
        return this.monthlyPaymentAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final DownPaymentAmountDto getDownPaymentAmount() {
        return this.downPaymentAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final PricingModalDto getPricingModal() {
        return this.pricingModal;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotalNumberOfItems() {
        return this.totalNumberOfItems;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBookingTermsAndConditions() {
        return this.bookingTermsAndConditions;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TotalDepositDueDto getTotalDepositDue() {
        return this.totalDepositDue;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBalanceDueDate() {
        return this.balanceDueDate;
    }

    @NotNull
    public final CreateOrderResponseDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull PricingDto pricing, @NotNull RemainingBalanceDto remainingBalance, @NotNull String totalNumberOfItems, @NotNull String status, @NotNull String type, @NotNull String bookingTermsAndConditions, @NotNull TotalDepositDueDto totalDepositDue, @NotNull String balanceDueDate, @NotNull String depositDueDate, boolean prepayAnyway, boolean diningPlanEligible, @NotNull DiningPlanInformationDto diningPlanInformation, @NotNull TermsAndConditionsDto termsAndConditions, @Nullable List<GuestDto> guests, @NotNull String storeId, boolean supportsInsurance, boolean insuranceSellable, boolean supportsDeliverySkip, @NotNull SubmissionContextDto submissionContext, @NotNull OrderItemsDto orderItems, boolean holdEligible, int maxHoldDays, boolean soCalAffiliation, @NotNull String orderType, boolean taxExemptOrganization, boolean dtg, boolean isGift, boolean isGiftable, @Nullable PaymentSession paymentSession, @Nullable MonthlyPaymentAmountDto monthlyPaymentAmount, @Nullable DownPaymentAmountDto downPaymentAmount, @Nullable PricingModalDto pricingModal) {
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(pricing, "pricing");
        Intrinsics.checkNotNullParameter(remainingBalance, "remainingBalance");
        Intrinsics.checkNotNullParameter(totalNumberOfItems, "totalNumberOfItems");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
        Intrinsics.checkNotNullParameter(bookingTermsAndConditions, "bookingTermsAndConditions");
        Intrinsics.checkNotNullParameter(totalDepositDue, "totalDepositDue");
        Intrinsics.checkNotNullParameter(balanceDueDate, "balanceDueDate");
        Intrinsics.checkNotNullParameter(depositDueDate, "depositDueDate");
        Intrinsics.checkNotNullParameter(diningPlanInformation, "diningPlanInformation");
        Intrinsics.checkNotNullParameter(termsAndConditions, "termsAndConditions");
        Intrinsics.checkNotNullParameter(storeId, PhotoPassConstants.STORE_ID_KEY);
        Intrinsics.checkNotNullParameter(submissionContext, "submissionContext");
        Intrinsics.checkNotNullParameter(orderItems, "orderItems");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        return new CreateOrderResponseDto(links, pricing, remainingBalance, totalNumberOfItems, status, type, bookingTermsAndConditions, totalDepositDue, balanceDueDate, depositDueDate, prepayAnyway, diningPlanEligible, diningPlanInformation, termsAndConditions, guests, storeId, supportsInsurance, insuranceSellable, supportsDeliverySkip, submissionContext, orderItems, holdEligible, maxHoldDays, soCalAffiliation, orderType, taxExemptOrganization, dtg, isGift, isGiftable, paymentSession, monthlyPaymentAmount, downPaymentAmount, pricingModal);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateOrderResponseDto)) {
            return false;
        }
        CreateOrderResponseDto createOrderResponseDto = (CreateOrderResponseDto) other;
        return Intrinsics.areEqual(this.links, createOrderResponseDto.links) && Intrinsics.areEqual(this.pricing, createOrderResponseDto.pricing) && Intrinsics.areEqual(this.remainingBalance, createOrderResponseDto.remainingBalance) && Intrinsics.areEqual(this.totalNumberOfItems, createOrderResponseDto.totalNumberOfItems) && Intrinsics.areEqual(this.status, createOrderResponseDto.status) && Intrinsics.areEqual(this.type, createOrderResponseDto.type) && Intrinsics.areEqual(this.bookingTermsAndConditions, createOrderResponseDto.bookingTermsAndConditions) && Intrinsics.areEqual(this.totalDepositDue, createOrderResponseDto.totalDepositDue) && Intrinsics.areEqual(this.balanceDueDate, createOrderResponseDto.balanceDueDate) && Intrinsics.areEqual(this.depositDueDate, createOrderResponseDto.depositDueDate) && this.prepayAnyway == createOrderResponseDto.prepayAnyway && this.diningPlanEligible == createOrderResponseDto.diningPlanEligible && Intrinsics.areEqual(this.diningPlanInformation, createOrderResponseDto.diningPlanInformation) && Intrinsics.areEqual(this.termsAndConditions, createOrderResponseDto.termsAndConditions) && Intrinsics.areEqual(this.guests, createOrderResponseDto.guests) && Intrinsics.areEqual(this.storeId, createOrderResponseDto.storeId) && this.supportsInsurance == createOrderResponseDto.supportsInsurance && this.insuranceSellable == createOrderResponseDto.insuranceSellable && this.supportsDeliverySkip == createOrderResponseDto.supportsDeliverySkip && Intrinsics.areEqual(this.submissionContext, createOrderResponseDto.submissionContext) && Intrinsics.areEqual(this.orderItems, createOrderResponseDto.orderItems) && this.holdEligible == createOrderResponseDto.holdEligible && this.maxHoldDays == createOrderResponseDto.maxHoldDays && this.soCalAffiliation == createOrderResponseDto.soCalAffiliation && Intrinsics.areEqual(this.orderType, createOrderResponseDto.orderType) && this.taxExemptOrganization == createOrderResponseDto.taxExemptOrganization && this.dtg == createOrderResponseDto.dtg && this.isGift == createOrderResponseDto.isGift && this.isGiftable == createOrderResponseDto.isGiftable && Intrinsics.areEqual(this.paymentSession, createOrderResponseDto.paymentSession) && Intrinsics.areEqual(this.monthlyPaymentAmount, createOrderResponseDto.monthlyPaymentAmount) && Intrinsics.areEqual(this.downPaymentAmount, createOrderResponseDto.downPaymentAmount) && Intrinsics.areEqual(this.pricingModal, createOrderResponseDto.pricingModal);
    }

    @NotNull
    public final String getBalanceDueDate() {
        return this.balanceDueDate;
    }

    @NotNull
    public final String getBookingTermsAndConditions() {
        return this.bookingTermsAndConditions;
    }

    @NotNull
    public final String getDepositDueDate() {
        return this.depositDueDate;
    }

    public final boolean getDiningPlanEligible() {
        return this.diningPlanEligible;
    }

    @NotNull
    public final DiningPlanInformationDto getDiningPlanInformation() {
        return this.diningPlanInformation;
    }

    @Nullable
    public final DownPaymentAmountDto getDownPaymentAmount() {
        return this.downPaymentAmount;
    }

    public final boolean getDtg() {
        return this.dtg;
    }

    @Nullable
    public final List<GuestDto> getGuests() {
        return this.guests;
    }

    public final boolean getHoldEligible() {
        return this.holdEligible;
    }

    public final boolean getInsuranceSellable() {
        return this.insuranceSellable;
    }

    @NotNull
    public final HashMap<String, LinkDto> getLinks() {
        return this.links;
    }

    public final int getMaxHoldDays() {
        return this.maxHoldDays;
    }

    @Nullable
    public final MonthlyPaymentAmountDto getMonthlyPaymentAmount() {
        return this.monthlyPaymentAmount;
    }

    @NotNull
    public final OrderItemsDto getOrderItems() {
        return this.orderItems;
    }

    @NotNull
    public final String getOrderType() {
        return this.orderType;
    }

    @Nullable
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    public final boolean getPrepayAnyway() {
        return this.prepayAnyway;
    }

    @NotNull
    public final PricingDto getPricing() {
        return this.pricing;
    }

    @Nullable
    public final PricingModalDto getPricingModal() {
        return this.pricingModal;
    }

    @NotNull
    public final RemainingBalanceDto getRemainingBalance() {
        return this.remainingBalance;
    }

    public final boolean getSoCalAffiliation() {
        return this.soCalAffiliation;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    public final SubmissionContextDto getSubmissionContext() {
        return this.submissionContext;
    }

    public final boolean getSupportsDeliverySkip() {
        return this.supportsDeliverySkip;
    }

    public final boolean getSupportsInsurance() {
        return this.supportsInsurance;
    }

    public final boolean getTaxExemptOrganization() {
        return this.taxExemptOrganization;
    }

    @NotNull
    public final TermsAndConditionsDto getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @NotNull
    public final TotalDepositDueDto getTotalDepositDue() {
        return this.totalDepositDue;
    }

    @NotNull
    public final String getTotalNumberOfItems() {
        return this.totalNumberOfItems;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((this.links.hashCode() * 31) + this.pricing.hashCode()) * 31) + this.remainingBalance.hashCode()) * 31) + this.totalNumberOfItems.hashCode()) * 31) + this.status.hashCode()) * 31) + this.type.hashCode()) * 31) + this.bookingTermsAndConditions.hashCode()) * 31) + this.totalDepositDue.hashCode()) * 31) + this.balanceDueDate.hashCode()) * 31) + this.depositDueDate.hashCode()) * 31) + Boolean.hashCode(this.prepayAnyway)) * 31) + Boolean.hashCode(this.diningPlanEligible)) * 31) + this.diningPlanInformation.hashCode()) * 31) + this.termsAndConditions.hashCode()) * 31;
        List<GuestDto> list = this.guests;
        int iHashCode2 = (((((((((((((((((((((((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.storeId.hashCode()) * 31) + Boolean.hashCode(this.supportsInsurance)) * 31) + Boolean.hashCode(this.insuranceSellable)) * 31) + Boolean.hashCode(this.supportsDeliverySkip)) * 31) + this.submissionContext.hashCode()) * 31) + this.orderItems.hashCode()) * 31) + Boolean.hashCode(this.holdEligible)) * 31) + Integer.hashCode(this.maxHoldDays)) * 31) + Boolean.hashCode(this.soCalAffiliation)) * 31) + this.orderType.hashCode()) * 31) + Boolean.hashCode(this.taxExemptOrganization)) * 31) + Boolean.hashCode(this.dtg)) * 31) + Boolean.hashCode(this.isGift)) * 31) + Boolean.hashCode(this.isGiftable)) * 31;
        PaymentSession paymentSession = this.paymentSession;
        int iHashCode3 = (iHashCode2 + (paymentSession == null ? 0 : paymentSession.hashCode())) * 31;
        MonthlyPaymentAmountDto monthlyPaymentAmountDto = this.monthlyPaymentAmount;
        int iHashCode4 = (iHashCode3 + (monthlyPaymentAmountDto == null ? 0 : monthlyPaymentAmountDto.hashCode())) * 31;
        DownPaymentAmountDto downPaymentAmountDto = this.downPaymentAmount;
        int iHashCode5 = (iHashCode4 + (downPaymentAmountDto == null ? 0 : downPaymentAmountDto.hashCode())) * 31;
        PricingModalDto pricingModalDto = this.pricingModal;
        return iHashCode5 + (pricingModalDto != null ? pricingModalDto.hashCode() : 0);
    }

    public final boolean isGift() {
        return this.isGift;
    }

    public final boolean isGiftable() {
        return this.isGiftable;
    }

    @NotNull
    public String toString() {
        return "CreateOrderResponseDto(links=" + this.links + ", pricing=" + this.pricing + ", remainingBalance=" + this.remainingBalance + ", totalNumberOfItems=" + this.totalNumberOfItems + ", status=" + this.status + ", type=" + this.type + ", bookingTermsAndConditions=" + this.bookingTermsAndConditions + ", totalDepositDue=" + this.totalDepositDue + ", balanceDueDate=" + this.balanceDueDate + ", depositDueDate=" + this.depositDueDate + ", prepayAnyway=" + this.prepayAnyway + ", diningPlanEligible=" + this.diningPlanEligible + ", diningPlanInformation=" + this.diningPlanInformation + ", termsAndConditions=" + this.termsAndConditions + ", guests=" + this.guests + ", storeId=" + this.storeId + ", supportsInsurance=" + this.supportsInsurance + ", insuranceSellable=" + this.insuranceSellable + ", supportsDeliverySkip=" + this.supportsDeliverySkip + ", submissionContext=" + this.submissionContext + ", orderItems=" + this.orderItems + ", holdEligible=" + this.holdEligible + ", maxHoldDays=" + this.maxHoldDays + ", soCalAffiliation=" + this.soCalAffiliation + ", orderType=" + this.orderType + ", taxExemptOrganization=" + this.taxExemptOrganization + ", dtg=" + this.dtg + ", isGift=" + this.isGift + ", isGiftable=" + this.isGiftable + ", paymentSession=" + this.paymentSession + ", monthlyPaymentAmount=" + this.monthlyPaymentAmount + ", downPaymentAmount=" + this.downPaymentAmount + ", pricingModal=" + this.pricingModal + ")";
    }
}
