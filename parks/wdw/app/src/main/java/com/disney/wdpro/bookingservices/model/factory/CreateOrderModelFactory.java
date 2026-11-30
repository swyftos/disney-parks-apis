package com.disney.wdpro.bookingservices.model.factory;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.bookingservices.checkout.IdWithType;
import com.disney.wdpro.bookingservices.checkout.UserDataContainer;
import com.disney.wdpro.bookingservices.dto.AnnualPassDto;
import com.disney.wdpro.bookingservices.dto.DownPaymentAmountDto;
import com.disney.wdpro.bookingservices.dto.EntitlementAssignmentDto;
import com.disney.wdpro.bookingservices.dto.MonthlyPaymentAmountDto;
import com.disney.wdpro.bookingservices.dto.PricingDto;
import com.disney.wdpro.bookingservices.dto.PricingModalDto;
import com.disney.wdpro.bookingservices.dto.response.CreateOrderResponseDto;
import com.disney.wdpro.bookingservices.model.Currency;
import com.disney.wdpro.bookingservices.model.GuestType;
import com.disney.wdpro.bookingservices.model.Price;
import com.disney.wdpro.bookingservices.model.Pricing;
import com.disney.wdpro.bookingservices.model.PricingModal;
import com.disney.wdpro.bookingservices.model.exception.ModelFactoryException;
import com.disney.wdpro.bookingservices.model.response.AnnualPass;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.bookingservices.utils.FactoryUtilsKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0010H\u0002¢\u0006\u0004\b#\u0010$J#\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u00102\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0010H\u0002¢\u0006\u0004\b(\u0010$J\u0017\u0010)\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010\u000fJ\u0017\u0010+\u001a\u00020*2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010,J^\u00107\u001a\b\u0012\u0004\u0012\u0002060\u00102\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\u00102!\u00104\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u0004\u0012\u0002030/2\u0014\b\u0002\u00105\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002030/H\u0002¢\u0006\u0004\b7\u00108J-\u0010;\u001a\u0002062\u0006\u00109\u001a\u00020-2\u0014\b\u0002\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002030/H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u0002032\u0006\u0010=\u001a\u00020\rH\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u0002032\u0006\u0010=\u001a\u00020\rH\u0002¢\u0006\u0004\b@\u0010?J\u0019\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bB\u0010CJ#\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020E0D2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010FJ\u001b\u0010J\u001a\u0004\u0018\u00010I2\b\u0010H\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0004\bJ\u0010KJ\u001b\u0010N\u001a\u0004\u0018\u00010M2\b\u0010L\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\bN\u0010OJ\u001b\u0010S\u001a\u0004\u0018\u00010R2\b\u0010Q\u001a\u0004\u0018\u00010PH\u0002¢\u0006\u0004\bS\u0010TJ\u0019\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bX\u0010YJ\u001b\u0010]\u001a\u0004\u0018\u00010\\2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0002¢\u0006\u0004\b]\u0010^J\u0019\u0010`\u001a\u0004\u0018\u00010_2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b`\u0010aJ\u0019\u0010b\u001a\u0004\u0018\u00010_2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bb\u0010aJ\u0019\u0010c\u001a\u0004\u0018\u00010_2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bc\u0010aJ%\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010D2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bd\u0010FJ\u0015\u0010f\u001a\u00020e2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\bf\u0010gR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010h\u001a\u0004\bi\u0010j¨\u0006k"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/factory/CreateOrderModelFactory;", "", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "<init>", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/bookingservices/dto/PricingModalDto;", "pricingModalDto", "Lcom/disney/wdpro/bookingservices/model/PricingModal;", "getPricingModal", "(Lcom/disney/wdpro/bookingservices/dto/PricingModalDto;)Lcom/disney/wdpro/bookingservices/model/PricingModal;", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto;", "dto", "", "getOrderId", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto;)Ljava/lang/String;", "", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$OrderItem;", "getOrderItems", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto;)Ljava/util/List;", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto;", "componentsDto", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$TicketProductComponents;", "getOrderItemsComponents", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto;)Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$TicketProductComponents;", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$FastPassItem;", "getFastPassItem", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto;)Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$FastPassItem;", "components", "Lcom/disney/wdpro/bookingservices/model/response/AnnualPass;", "getAnnualPass", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto;)Lcom/disney/wdpro/bookingservices/model/response/AnnualPass;", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto$ProductDto$GuestDto;", "guestDtoList", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$FastPassItem$GuestModel;", "getGuests", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$OrderItemsDto$EntryDto$ComponentsDto$FastPassDto$ProductDto$FacilityDto;", "facilityDtoList", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$FastPassItem$FacilityItem;", "getFacilities", "getBookingTermsAndConditions", "Lcom/disney/wdpro/bookingservices/model/Pricing;", "getPricing", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto;)Lcom/disney/wdpro/bookingservices/model/Pricing;", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto;", "policies", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", PhotoPassConstants.CATEGORY_KEY, "", "filterPolicy", "filterPolicyText", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$Policy;", "filterPolicies", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "policyDto", "filter", "getPolicy", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$TermsAndConditionsDto$PolicyDto;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$Policy;", "usageType", "filterFastPassPolicyText", "(Ljava/lang/String;)Z", "filterMaxPassPolicyText", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$PaymentSession;", "getPaymentSession", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto;)Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$PaymentSession;", "", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$GuestInOrder;", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto;)Ljava/util/Map;", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$AddressDto;", "address", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$GuestInOrder$Address;", "getAddress", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$AddressDto;)Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$GuestInOrder$Address;", "birthDate", "Ljava/util/Calendar;", "getBirthDate", "(Ljava/lang/String;)Ljava/util/Calendar;", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$PhoneNumberDto;", "phoneNumber", "Lcom/disney/wdpro/service/model/Phone;", "getPhone", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$PhoneNumberDto;)Lcom/disney/wdpro/service/model/Phone;", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto;", "guestDto", "Lcom/disney/wdpro/bookingservices/checkout/IdWithType;", "getIdWithType", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto;)Lcom/disney/wdpro/bookingservices/checkout/IdWithType;", "Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$NameDto;", "nameDto", "Lcom/disney/wdpro/service/model/PersonName;", "getName", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto$GuestDto$NameDto;)Lcom/disney/wdpro/service/model/PersonName;", "Lcom/disney/wdpro/bookingservices/model/Price;", "getMonthlyPayment", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto;)Lcom/disney/wdpro/bookingservices/model/Price;", "getDownPaymentAmount", "getTotalDepositDue", "getNameTitles", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;", "getOrderResponseModel", "(Lcom/disney/wdpro/bookingservices/dto/response/CreateOrderResponseDto;)Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreateOrderModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateOrderModelFactory.kt\ncom/disney/wdpro/bookingservices/model/factory/CreateOrderModelFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,437:1\n1563#2:438\n1634#2,2:439\n1563#2:441\n1634#2,2:442\n1563#2:444\n1634#2,3:445\n1563#2:448\n1634#2,3:449\n1563#2:452\n1634#2,3:453\n1636#2:456\n1563#2:457\n1634#2,3:458\n1563#2:461\n1634#2,3:462\n1636#2:465\n1563#2:466\n1634#2,3:467\n1563#2:471\n1634#2,3:472\n1563#2:475\n1634#2,3:476\n1563#2:479\n1634#2,3:480\n1563#2:483\n1634#2,3:484\n774#2:487\n865#2,2:488\n1563#2:490\n1634#2,3:491\n1374#2:494\n1460#2,5:495\n1869#2,2:500\n1563#2:502\n1634#2,3:503\n774#2:506\n865#2,2:507\n1563#2:509\n1634#2,3:510\n1#3:470\n*S KotlinDebug\n*F\n+ 1 CreateOrderModelFactory.kt\ncom/disney/wdpro/bookingservices/model/factory/CreateOrderModelFactory\n*L\n79#1:438\n79#1:439,2\n81#1:441\n81#1:442,2\n83#1:444\n83#1:445,3\n88#1:448\n88#1:449,3\n99#1:452\n99#1:453,3\n81#1:456\n129#1:457\n129#1:458,3\n141#1:461\n141#1:462,3\n79#1:465\n179#1:466\n179#1:467,3\n193#1:471\n193#1:472,3\n195#1:475\n195#1:476,3\n240#1:479\n240#1:480,3\n252#1:483\n252#1:484,3\n288#1:487\n288#1:488,2\n290#1:490\n290#1:491,3\n300#1:494\n300#1:495,5\n300#1:500,2\n340#1:502\n340#1:503,3\n427#1:506\n427#1:507,2\n429#1:509\n429#1:510,3\n*E\n"})
public final class CreateOrderModelFactory {

    @NotNull
    private final x time;

    /* JADX INFO: renamed from: com.disney.wdpro.bookingservices.model.factory.CreateOrderModelFactory$getOrderResponseModel$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, FactoryUtilsKt.class, "isGeneralPolicy", "isGeneralPolicy(Ljava/lang/String;)Z", 1);
        }

        public final Boolean invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            return Boolean.valueOf(FactoryUtilsKt.isGeneralPolicy(str));
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.bookingservices.model.factory.CreateOrderModelFactory$getOrderResponseModel$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(1, FactoryUtilsKt.class, "isConfirmationPolicy", "isConfirmationPolicy(Ljava/lang/String;)Z", 1);
        }

        public final Boolean invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            return Boolean.valueOf(FactoryUtilsKt.isConfirmationPolicy(str));
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.bookingservices.model.factory.CreateOrderModelFactory$getOrderResponseModel$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(1, FactoryUtilsKt.class, "isFastPassPolicy", "isFastPassPolicy(Ljava/lang/String;)Z", 1);
        }

        public final Boolean invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            return Boolean.valueOf(FactoryUtilsKt.isFastPassPolicy(str));
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.bookingservices.model.factory.CreateOrderModelFactory$getOrderResponseModel$4, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        AnonymousClass4(Object obj) {
            super(1, obj, CreateOrderModelFactory.class, "filterFastPassPolicyText", "filterFastPassPolicyText(Ljava/lang/String;)Z", 0);
        }

        public final Boolean invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            return Boolean.valueOf(((CreateOrderModelFactory) ((CallableReference) this).receiver).filterFastPassPolicyText(str));
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.bookingservices.model.factory.CreateOrderModelFactory$getOrderResponseModel$5, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        AnonymousClass5() {
            super(1, FactoryUtilsKt.class, "isConfirmationPolicy", "isConfirmationPolicy(Ljava/lang/String;)Z", 1);
        }

        public final Boolean invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            return Boolean.valueOf(FactoryUtilsKt.isConfirmationPolicy(str));
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.bookingservices.model.factory.CreateOrderModelFactory$getOrderResponseModel$6, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        AnonymousClass6(Object obj) {
            super(1, obj, CreateOrderModelFactory.class, "filterMaxPassPolicyText", "filterMaxPassPolicyText(Ljava/lang/String;)Z", 0);
        }

        public final Boolean invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            return Boolean.valueOf(((CreateOrderModelFactory) ((CallableReference) this).receiver).filterMaxPassPolicyText(str));
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.bookingservices.model.factory.CreateOrderModelFactory$getOrderResponseModel$7, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        public static final AnonymousClass7 INSTANCE = new AnonymousClass7();

        AnonymousClass7() {
            super(1, FactoryUtilsKt.class, "isFlexPolicy", "isFlexPolicy(Ljava/lang/String;)Z", 1);
        }

        public final Boolean invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            return Boolean.valueOf(FactoryUtilsKt.isFlexPolicy(str));
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.bookingservices.model.factory.CreateOrderModelFactory$getOrderResponseModel$8, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        public static final AnonymousClass8 INSTANCE = new AnonymousClass8();

        AnonymousClass8() {
            super(1, FactoryUtilsKt.class, "isConfirmationPolicy", "isConfirmationPolicy(Ljava/lang/String;)Z", 1);
        }

        public final Boolean invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            return Boolean.valueOf(FactoryUtilsKt.isConfirmationPolicy(str));
        }
    }

    @Inject
    public CreateOrderModelFactory(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        this.time = xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean filterFastPassPolicyText(String usageType) {
        return Intrinsics.areEqual(usageType, CheckoutConstants.USAGE_TYPE_WDPRO_MOBILE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean filterMaxPassPolicyText(String usageType) {
        return Intrinsics.areEqual(usageType, CheckoutConstants.USAGE_TYPE_WDPRO);
    }

    private final List<CreateOrderModel.Policy> filterPolicies(List<CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto> policies, Function1<? super String, Boolean> filterPolicy, Function1<? super String, Boolean> filterPolicyText) {
        if (policies == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : policies) {
            if (((Boolean) filterPolicy.invoke(getPolicy((CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto) obj, filterPolicyText).getPolicyCategory())).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(getPolicy((CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto) it.next(), filterPolicyText));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ List filterPolicies$default(CreateOrderModelFactory createOrderModelFactory, List list, Function1 function1, Function1 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            function2 = new Function1() { // from class: com.disney.wdpro.bookingservices.model.factory.b
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(CreateOrderModelFactory.filterPolicies$lambda$0((String) obj2));
                }
            };
        }
        return createOrderModelFactory.filterPolicies(list, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filterPolicies$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return true;
    }

    private final CreateOrderModel.GuestInOrder.Address getAddress(CreateOrderResponseDto.GuestDto.AddressDto address) {
        if (address == null) {
            return null;
        }
        return new CreateOrderModel.GuestInOrder.Address(address.getLine1(), address.getCity(), address.getStateOrProvince(), address.getPostalCode(), address.getCountry());
    }

    private final AnnualPass getAnnualPass(CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto components) {
        String text;
        AnnualPassDto.NamesDto.WDPROCartPlusTicketOnlyDto wDPROCartPlusTicketOnly;
        AnnualPassDto.NamesDto.StandardNameDto standardName;
        AnnualPassDto.NamesDto.WdproNameDto wdproName;
        AnnualPassDto.NamesDto.WdproMobileTicketBrickAgeGroupLabelDto wdproMobileTicketBrickAgeGroupLabel;
        AnnualPassDto annualpass = components.getAnnualpass();
        String text2 = null;
        if (annualpass == null) {
            return null;
        }
        String id = annualpass.getId();
        AnnualPassDto.NamesDto names = annualpass.getNames();
        if (names == null || (wdproMobileTicketBrickAgeGroupLabel = names.getWdproMobileTicketBrickAgeGroupLabel()) == null || (text = wdproMobileTicketBrickAgeGroupLabel.getText()) == null) {
            AnnualPassDto.NamesDto names2 = annualpass.getNames();
            text = (names2 == null || (wDPROCartPlusTicketOnly = names2.getWDPROCartPlusTicketOnly()) == null) ? "" : wDPROCartPlusTicketOnly.getText();
        }
        AnnualPassDto.NamesDto names3 = annualpass.getNames();
        String text3 = (names3 == null || (wdproName = names3.getWdproName()) == null) ? null : wdproName.getText();
        AnnualPassDto.NamesDto names4 = annualpass.getNames();
        if (names4 != null && (standardName = names4.getStandardName()) != null) {
            text2 = standardName.getText();
        }
        return new AnnualPass(id, text, text3, text2, annualpass.getQuantity(), FactoryUtilsKt.getTicketUpgradeDataMap(annualpass.getTicketUpgradeData()), annualpass.getPaymentPlan(), FactoryUtilsKt.getDeposit(annualpass), FactoryUtilsKt.getPricePerMonth(annualpass), FactoryUtilsKt.getBaseUnitPrice(annualpass));
    }

    private final Calendar getBirthDate(String birthDate) throws ModelFactoryException {
        if (birthDate == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormatY = this.time.y();
            Calendar calendarI = this.time.i();
            Date date = simpleDateFormatY.parse(birthDate);
            Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
            if (calendarI != null) {
                calendarI.setTime(date);
            }
            return calendarI;
        } catch (ParseException unused) {
            throw new ModelFactoryException("could not parse the guest birth date parameter", null, 2, null);
        }
    }

    private final String getBookingTermsAndConditions(CreateOrderResponseDto dto) {
        return dto.getBookingTermsAndConditions();
    }

    private final Price getDownPaymentAmount(CreateOrderResponseDto dto) {
        DownPaymentAmountDto downPaymentAmount = dto.getDownPaymentAmount();
        if (downPaymentAmount != null) {
            return new Price(downPaymentAmount.getCurrency(), new BigDecimal(downPaymentAmount.getValue()));
        }
        return null;
    }

    private final List<CreateOrderModel.FastPassItem.FacilityItem> getFacilities(List<CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.FastPassDto.ProductDto.FacilityDto> facilityDtoList) {
        List<CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.FastPassDto.ProductDto.FacilityDto> list = facilityDtoList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.FastPassDto.ProductDto.FacilityDto facilityDto : list) {
            arrayList.add(new CreateOrderModel.FastPassItem.FacilityItem(facilityDto.getId(), facilityDto.getName(), facilityDto.getParkId(), facilityDto.getEndDateTime(), facilityDto.getStartDateTime()));
        }
        return CollectionsKt.toList(arrayList);
    }

    private final CreateOrderModel.FastPassItem getFastPassItem(CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto componentsDto) {
        List<CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.FastPassDto.ProductDto> products;
        CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.FastPassDto.ProductDto productDto;
        CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.FastPassDto fastpass = componentsDto.getFastpass();
        if (fastpass == null || (products = fastpass.getProducts()) == null || (productDto = (CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.FastPassDto.ProductDto) CollectionsKt.first(products)) == null) {
            return null;
        }
        return new CreateOrderModel.FastPassItem(productDto.getId(), productDto.getProductTypeId(), productDto.getValidityStartDate(), productDto.getName(), productDto.getPark(), productDto.getPolicyIds(), getFacilities(productDto.getFacilities()), getGuests(productDto.getGuest()), new Price(productDto.getUnitPrice().getCurrency(), new BigDecimal(productDto.getUnitPrice().getSubtotal())));
    }

    private final List<CreateOrderModel.FastPassItem.GuestModel> getGuests(List<CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.FastPassDto.ProductDto.GuestDto> guestDtoList) {
        GuestType guestType;
        List<CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.FastPassDto.ProductDto.GuestDto> list = guestDtoList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.FastPassDto.ProductDto.GuestDto guestDto : list) {
            String swid = guestDto.getSwid();
            if (swid == null) {
                swid = guestDto.getXid();
            }
            String str = swid;
            if (guestDto.getSwid() == null || (guestType = GuestType.SWID) == null) {
                guestType = GuestType.XID;
            }
            arrayList.add(new CreateOrderModel.FastPassItem.GuestModel(str, guestType, guestDto.getName().getFullName(), guestDto.getName().getFirstName(), guestDto.getName().getLastName(), guestDto.getAvatarImage()));
        }
        return CollectionsKt.toList(arrayList);
    }

    private final IdWithType getIdWithType(CreateOrderResponseDto.GuestDto guestDto) {
        String xid;
        String guid;
        UserDataContainer.IdType idType;
        String swid = guestDto.getSwid();
        UserDataContainer.IdType idType2 = null;
        if ((swid == null || swid.length() == 0) && (((xid = guestDto.getXid()) == null || xid.length() == 0) && ((guid = guestDto.getGuid()) == null || guid.length() == 0))) {
            return null;
        }
        if (guestDto.getSwid() != null && (idType = UserDataContainer.IdType.SWID) != null) {
            idType2 = idType;
        } else if (guestDto.getXid() != null) {
            idType2 = UserDataContainer.IdType.XID;
        } else if (guestDto.getGuid() != null) {
            idType2 = UserDataContainer.IdType.GUID;
        }
        String swid2 = guestDto.getSwid();
        if (swid2 == null && (swid2 = guestDto.getXid()) == null) {
            swid2 = guestDto.getGuid();
        }
        return new IdWithType(idType2, swid2);
    }

    private final Price getMonthlyPayment(CreateOrderResponseDto dto) {
        MonthlyPaymentAmountDto monthlyPaymentAmount = dto.getMonthlyPaymentAmount();
        if (monthlyPaymentAmount != null) {
            return new Price(monthlyPaymentAmount.getCurrency(), new BigDecimal(monthlyPaymentAmount.getValue()));
        }
        return null;
    }

    private final PersonName getName(CreateOrderResponseDto.GuestDto.NameDto nameDto) {
        if (nameDto != null) {
            return new PersonName(nameDto.getTitle(), nameDto.getFirstName(), nameDto.getMiddleName(), nameDto.getLastName(), nameDto.getSuffix());
        }
        return null;
    }

    private final Map<String, String> getNameTitles(CreateOrderResponseDto dto) {
        List<CreateOrderResponseDto.OrderItemsDto.EntryDto> entries;
        CreateOrderResponseDto.OrderItemsDto.EntryDto entryDto;
        CreateOrderResponseDto.OrderItemsDto.EntryDto.GuestInfoFormDto guestInfoForm;
        CreateOrderResponseDto.OrderItemsDto.EntryDto.GuestInfoFormDto.FormDto form;
        CreateOrderResponseDto.OrderItemsDto.EntryDto.GuestInfoFormDto.FormDto.GuestInfoDto guestInfo;
        CreateOrderResponseDto.OrderItemsDto.EntryDto.GuestInfoFormDto.FormDto.GuestInfoDto.PrefixDto prefix;
        List<CreateOrderResponseDto.OrderItemsDto.EntryDto.GuestInfoFormDto.FormDto.GuestInfoDto.PrefixDto.Option> options;
        CreateOrderResponseDto.OrderItemsDto orderItems = dto.getOrderItems();
        Map<String, String> mutableMap = null;
        if (orderItems != null && (entries = orderItems.getEntries()) != null && (entryDto = (CreateOrderResponseDto.OrderItemsDto.EntryDto) CollectionsKt.firstOrNull(entries)) != null && (guestInfoForm = entryDto.getGuestInfoForm()) != null && (form = guestInfoForm.getForm()) != null && (guestInfo = form.getGuestInfo()) != null && (prefix = guestInfo.getPrefix()) != null && (options = prefix.getOptions()) != null) {
            ArrayList<CreateOrderResponseDto.OrderItemsDto.EntryDto.GuestInfoFormDto.FormDto.GuestInfoDto.PrefixDto.Option> arrayList = new ArrayList();
            for (Object obj : options) {
                if (!(((CreateOrderResponseDto.OrderItemsDto.EntryDto.GuestInfoFormDto.FormDto.GuestInfoDto.PrefixDto.Option) obj).getText().length() == 0)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (CreateOrderResponseDto.OrderItemsDto.EntryDto.GuestInfoFormDto.FormDto.GuestInfoDto.PrefixDto.Option option : arrayList) {
                String text = option.getText();
                CreateOrderResponseDto.OrderItemsDto.EntryDto.GuestInfoFormDto.FormDto.GuestInfoDto.PrefixDto.Option.InfoDto info = option.getInfo();
                String gender = info != null ? info.getGender() : null;
                if (gender == null) {
                    gender = "";
                }
                arrayList2.add(TuplesKt.to(text, gender));
            }
            Map map = MapsKt.toMap(arrayList2);
            if (map != null) {
                mutableMap = MapsKt.toMutableMap(map);
            }
        }
        if (mutableMap != null) {
            mutableMap.put("Mx.", "Male");
        }
        return mutableMap;
    }

    private final String getOrderId(CreateOrderResponseDto dto) {
        return FactoryUtilsKt.getInstanceId$default(dto.getLinks(), null, 2, null);
    }

    private final List<CreateOrderModel.OrderItem> getOrderItems(CreateOrderResponseDto dto) {
        List<String> listEmptyList;
        List<CreateOrderResponseDto.OrderItemsDto.EntryDto> entries = dto.getOrderItems().getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (CreateOrderResponseDto.OrderItemsDto.EntryDto entryDto : entries) {
            String instanceId$default = FactoryUtilsKt.getInstanceId$default(entryDto.getLinks(), null, 2, null);
            EntitlementAssignmentDto entitlementAssignment = entryDto.getEntitlementAssignment();
            if (entitlementAssignment == null || (listEmptyList = entitlementAssignment.getGuestReferenceIds()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            arrayList.add(new CreateOrderModel.OrderItem(instanceId$default, listEmptyList, getOrderItemsComponents(entryDto.getComponents()), getFastPassItem(entryDto.getComponents()), getAnnualPass(entryDto.getComponents()), entryDto.getGuestInfoForm().getForm().getGuestInfo().getAgeGroup().getValue()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0072  */
    private final CreateOrderModel.TicketProductComponents getOrderItemsComponents(CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto componentsDto) {
        int iSumOfInt;
        Set set;
        List<CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto> products;
        CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto productDto;
        List<CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto> products2;
        CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto productDto2;
        CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto ticket = componentsDto.getTicket();
        if (ticket != null) {
            List<CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto> products3 = ticket.getProducts();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(products3, 10));
            Iterator<T> it = products3.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto) it.next()).getQuantity()));
            }
            iSumOfInt = CollectionsKt.sumOfInt(arrayList);
        } else {
            iSumOfInt = 0;
        }
        CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto ticket2 = componentsDto.getTicket();
        String validityEndDate = null;
        if (ticket2 != null) {
            List<CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto> products4 = ticket2.getProducts();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(products4, 10));
            Iterator<T> it2 = products4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(FactoryUtilsKt.getInstanceId$default(((CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto) it2.next()).getLinks(), null, 2, null));
            }
            set = CollectionsKt.toSet(arrayList2);
            if (set == null) {
                set = Collections.EMPTY_SET;
                Intrinsics.checkNotNullExpressionValue(set, "emptySet(...)");
            }
        } else {
            set = Collections.EMPTY_SET;
            Intrinsics.checkNotNullExpressionValue(set, "emptySet(...)");
        }
        CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto ticket3 = componentsDto.getTicket();
        String validityStartDate = (ticket3 == null || (products2 = ticket3.getProducts()) == null || (productDto2 = (CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto) CollectionsKt.first(products2)) == null) ? null : productDto2.getValidityStartDate();
        CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto ticket4 = componentsDto.getTicket();
        if (ticket4 != null && (products = ticket4.getProducts()) != null && (productDto = (CreateOrderResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto) CollectionsKt.first(products)) != null) {
            validityEndDate = productDto.getValidityEndDate();
        }
        return new CreateOrderModel.TicketProductComponents(iSumOfInt, set, validityStartDate, validityEndDate);
    }

    private final CreateOrderModel.PaymentSession getPaymentSession(CreateOrderResponseDto dto) {
        CreateOrderResponseDto.PaymentSession paymentSession = dto.getPaymentSession();
        if (paymentSession == null) {
            return null;
        }
        CreateOrderModel.PaymentSession.SessionToken sessionToken = new CreateOrderModel.PaymentSession.SessionToken(paymentSession.getSessionToken().getTokenValue());
        String appClientId = paymentSession.getAppClientId();
        if (appClientId == null) {
            appClientId = "";
        }
        String hmacHash = paymentSession.getHmacHash();
        return new CreateOrderModel.PaymentSession(sessionToken, appClientId, hmacHash != null ? hmacHash : "");
    }

    private final Phone getPhone(CreateOrderResponseDto.GuestDto.PhoneNumberDto phoneNumber) {
        if (phoneNumber == null) {
            return null;
        }
        String phoneId = phoneNumber.getPhoneId();
        String number = phoneNumber.getNumber();
        String type = phoneNumber.getType();
        Boolean preferred = phoneNumber.getPreferred();
        return new Phone(phoneId, number, type, Boolean.valueOf(preferred != null ? preferred.booleanValue() : false));
    }

    private final CreateOrderModel.Policy getPolicy(CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto policyDto, Function1<? super String, Boolean> filter) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        List<HashMap<String, CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto.DescriptionDto>> descriptions = policyDto.getDescriptions();
        ArrayList<Map.Entry> arrayList2 = new ArrayList();
        Iterator<T> it = descriptions.iterator();
        while (it.hasNext()) {
            Set setEntrySet = ((HashMap) it.next()).entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            CollectionsKt.addAll(arrayList2, setEntrySet);
        }
        for (Map.Entry entry : arrayList2) {
            if (!hashSet.contains(((CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto.DescriptionDto) entry.getValue()).getId())) {
                hashSet.add(((CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto.DescriptionDto) entry.getValue()).getId());
                if (((Boolean) filter.invoke(((CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto.DescriptionDto) entry.getValue()).getUsageType())).booleanValue()) {
                    arrayList.add(new CreateOrderModel.Policy.Description(((CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto.DescriptionDto) entry.getValue()).getId(), ((CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto.DescriptionDto) entry.getValue()).getKey(), ((CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto.DescriptionDto) entry.getValue()).getText(), ((CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto.DescriptionDto) entry.getValue()).getType(), ((CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto.DescriptionDto) entry.getValue()).getUsageType()));
                }
            }
        }
        return new CreateOrderModel.Policy(policyDto.getId(), policyDto.getName(), arrayList, policyDto.getCategory());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ CreateOrderModel.Policy getPolicy$default(CreateOrderModelFactory createOrderModelFactory, CreateOrderResponseDto.TermsAndConditionsDto.PolicyDto policyDto, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.disney.wdpro.bookingservices.model.factory.a
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(CreateOrderModelFactory.getPolicy$lambda$0((String) obj2));
                }
            };
        }
        return createOrderModelFactory.getPolicy(policyDto, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getPolicy$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "string");
        return true;
    }

    private final Pricing getPricing(CreateOrderResponseDto dto) {
        PricingDto pricing = dto.getPricing();
        Currency currency = pricing.getCurrency();
        Price price = new Price(currency, new BigDecimal(pricing.getSubtotal()));
        Price price2 = new Price(currency, new BigDecimal(pricing.getTax()));
        Price price3 = new Price(currency, new BigDecimal(pricing.getTotal()));
        Price price4 = new Price(currency, new BigDecimal(pricing.getGratuity()));
        Price price5 = new Price(currency, new BigDecimal(pricing.getBaseTotalValue()));
        String totalTicketValue = pricing.getTotalTicketValue();
        BigDecimal bigDecimal = totalTicketValue != null ? new BigDecimal(totalTicketValue) : BigDecimal.ZERO;
        Intrinsics.checkNotNull(bigDecimal);
        return new Pricing(price, price2, price3, price4, price5, new Price(currency, bigDecimal), pricing.getTaxIncluded());
    }

    private final PricingModal getPricingModal(PricingModalDto pricingModalDto) {
        if (pricingModalDto == null) {
            return null;
        }
        List<PricingModalDto.ItemsDto> items = pricingModalDto.getItems();
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (PricingModalDto.ItemsDto itemsDto : items) {
            List<PricingModalDto.ItemsDto.PartyMixDto> partyMix = itemsDto.getPartyMix();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(partyMix, i));
            for (PricingModalDto.ItemsDto.PartyMixDto partyMixDto : partyMix) {
                List<PricingModalDto.ItemsDto.PartyMixDto.AlternateIdentifiersDto.Analytics> analytics = partyMixDto.getAlternateIdentifiers().getAnalytics();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(analytics, i));
                Iterator<T> it = analytics.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new PricingModal.Item.PartyMix.AlternateIdentifiers.Analytics(((PricingModalDto.ItemsDto.PartyMixDto.AlternateIdentifiersDto.Analytics) it.next()).getValue()));
                }
                List<PricingModalDto.ItemsDto.PartyMixDto.PricingDto> currentPricing = partyMixDto.getCurrentPricing();
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(currentPricing, i));
                for (PricingModalDto.ItemsDto.PartyMixDto.PricingDto pricingDto : currentPricing) {
                    arrayList4.add(new PricingModal.Item.PartyMix.Pricing(pricingDto.getUnit(), pricingDto.getTax(), pricingDto.getTotal(), pricingDto.getCurrency(), pricingDto.getLocalCurrency(), pricingDto.getDownPayment(), pricingDto.getMonthlyPayment()));
                }
                List<PricingModalDto.ItemsDto.PartyMixDto.PricingDto> updatedPricing = partyMixDto.getUpdatedPricing();
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(updatedPricing, i));
                for (PricingModalDto.ItemsDto.PartyMixDto.PricingDto pricingDto2 : updatedPricing) {
                    arrayList5.add(new PricingModal.Item.PartyMix.Pricing(pricingDto2.getUnit(), pricingDto2.getTax(), pricingDto2.getTotal(), pricingDto2.getCurrency(), pricingDto2.getLocalCurrency(), pricingDto2.getDownPayment(), pricingDto2.getMonthlyPayment()));
                }
                arrayList2.add(new PricingModal.Item.PartyMix(partyMixDto.getAgeGroup(), partyMixDto.getItemId(), new PricingModal.Item.PartyMix.AlternateIdentifiers(arrayList3), partyMixDto.getProductName(), new PricingModal.Item.PartyMix.ProductId(partyMixDto.getProductId().getType(), partyMixDto.getProductId().getValue()), partyMixDto.getQuantity(), arrayList4, arrayList5, partyMixDto.getPaymentPlan()));
                i = 10;
            }
            List<PricingModalDto.ItemsDto.PricingDto> currentPricing2 = itemsDto.getCurrentPricing();
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(currentPricing2, 10));
            for (PricingModalDto.ItemsDto.PricingDto pricingDto3 : currentPricing2) {
                arrayList6.add(new PricingModal.Item.Pricing(pricingDto3.getTotal(), pricingDto3.getCurrency(), pricingDto3.getLocalCurrency(), null, null, pricingDto3.getDownPayment(), pricingDto3.getMonthlyPayment()));
            }
            List<PricingModalDto.ItemsDto.PricingDto> updatedPricing2 = itemsDto.getUpdatedPricing();
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(updatedPricing2, 10));
            for (PricingModalDto.ItemsDto.PricingDto pricingDto4 : updatedPricing2) {
                arrayList7.add(new PricingModal.Item.Pricing(pricingDto4.getTotal(), pricingDto4.getCurrency(), pricingDto4.getLocalCurrency(), null, null, pricingDto4.getDownPayment(), pricingDto4.getMonthlyPayment()));
            }
            arrayList.add(new PricingModal.Item(itemsDto.getContentType(), itemsDto.getDisplayName(), itemsDto.getItemType(), itemsDto.getNumberOfDays(), arrayList2, itemsDto.getProductTypeId(), itemsDto.getSortingOrder(), itemsDto.getType(), arrayList6, arrayList7, itemsDto.getPaymentPlan()));
            i = 10;
        }
        return new PricingModal(pricingModalDto.getContentType(), arrayList);
    }

    private final Price getTotalDepositDue(CreateOrderResponseDto dto) {
        CreateOrderResponseDto.TotalDepositDueDto totalDepositDue = dto.getTotalDepositDue();
        if (totalDepositDue != null) {
            return new Price(totalDepositDue.getCurrency(), new BigDecimal(totalDepositDue.getTotal()));
        }
        return null;
    }

    @NotNull
    public final CreateOrderModel getOrderResponseModel(@NotNull CreateOrderResponseDto dto) throws ModelFactoryException {
        Intrinsics.checkNotNullParameter(dto, "dto");
        return new CreateOrderModel(getOrderId(dto), getOrderItems(dto), getBookingTermsAndConditions(dto), dto.getStatus(), getPricing(dto), filterPolicies$default(this, dto.getTermsAndConditions().getPolicies(), AnonymousClass1.INSTANCE, null, 4, null), filterPolicies$default(this, dto.getTermsAndConditions().getPolicies(), AnonymousClass2.INSTANCE, null, 4, null), filterPolicies(dto.getTermsAndConditions().getPolicies(), AnonymousClass3.INSTANCE, new AnonymousClass4(this)), filterPolicies(dto.getTermsAndConditions().getPolicies(), AnonymousClass5.INSTANCE, new AnonymousClass6(this)), filterPolicies$default(this, dto.getTermsAndConditions().getPolicies(), AnonymousClass7.INSTANCE, null, 4, null), getPaymentSession(dto), getGuests(dto), getMonthlyPayment(dto), getDownPaymentAmount(dto), getTotalDepositDue(dto), getNameTitles(dto), filterPolicies$default(this, dto.getTermsAndConditions().getConfirmationPolicies(), AnonymousClass8.INSTANCE, null, 4, null), getPricingModal(dto.getPricingModal()));
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    private final Map<String, CreateOrderModel.GuestInOrder> getGuests(CreateOrderResponseDto dto) throws ModelFactoryException {
        List<CreateOrderResponseDto.GuestDto> guests = dto.getGuests();
        if (guests != null) {
            List<CreateOrderResponseDto.GuestDto> list = guests;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (CreateOrderResponseDto.GuestDto guestDto : list) {
                String participantId = guestDto.getParticipantId();
                String avatarImage = guestDto.getAvatarImage();
                CreateOrderModel.GuestInOrder.Address address = getAddress(guestDto.getAddress());
                String assignedEntitlementId = guestDto.getAssignedEntitlementId();
                Calendar birthDate = getBirthDate(guestDto.getBirthDate());
                String emailAddress = guestDto.getEmailAddress();
                String participantId2 = guestDto.getParticipantId();
                Phone phone = getPhone(guestDto.getPhoneNumber());
                arrayList.add(TuplesKt.to(participantId, new CreateOrderModel.GuestInOrder(avatarImage, getName(guestDto.getName()), assignedEntitlementId, address, emailAddress, getIdWithType(guestDto), phone, birthDate, participantId2)));
            }
            Map<String, CreateOrderModel.GuestInOrder> map = MapsKt.toMap(arrayList);
            if (map != null) {
                return map;
            }
        }
        return MapsKt.emptyMap();
    }
}
