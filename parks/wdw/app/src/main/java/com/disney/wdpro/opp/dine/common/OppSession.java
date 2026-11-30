package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.fnb.commons.util.w;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.crash_helper.OppCrashHelper;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.GuestInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.GuestMetadata;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderTotalRequestWrapper;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.OrderTotalPromoDetails;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.OrderTotalRequestPromo;
import com.disney.wdpro.opp.dine.data.services.payment.model.FraudDescriptor;
import com.disney.wdpro.opp.dine.data.services.payment.model.FraudIdentificationInfo;
import com.disney.wdpro.opp.dine.data.services.payment.model.FraudOrderInfo;
import com.disney.wdpro.opp.dine.data.services.payment.model.ProductDetailInfo;
import com.disney.wdpro.opp.dine.data.services.payment.model.ShippingInfo;
import com.disney.wdpro.opp.dine.data.services.payment.model.StoreInfo;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.g0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.opp.dine.util.OrderTotalRequestUtilsKt, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\u001a5\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a7\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b \u0010!\u001a\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010(\u001a\u00020#2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)\u001a!\u0010+\u001a\u00020*2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b+\u0010,\u001a1\u0010.\u001a\u00020-2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010/\u001a\u0019\u00100\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u00101\u001a\u0015\u00103\u001a\u0002022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b3\u00104\u001a!\u00107\u001a\b\u0012\u0004\u0012\u00020\u00120\"2\f\u00106\u001a\b\u0012\u0004\u0012\u0002050\"¢\u0006\u0004\b7\u00108\u001a'\u0010;\u001a\f\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u00010\"2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\"¢\u0006\u0004\b;\u00108\u001a\u0017\u0010?\u001a\u00020>2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b?\u0010@\u001aU\u0010F\u001a\u00020E2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010B\u001a\u00020A2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u00192\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\bF\u0010G\u001aw\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020\u00122\u0006\u0010J\u001a\u00020I2\u0006\u0010B\u001a\u00020A2\b\u0010K\u001a\u0004\u0018\u00010\u00122\u0006\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u00192\u000e\u00106\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\"2\u0006\u0010N\u001a\u00020\u00122\u0006\u0010O\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020\u00192\u0006\u0010R\u001a\u00020\u0012¢\u0006\u0004\bF\u0010S\"\u0014\u0010U\u001a\u00020T8\u0006X\u0086T¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006W"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;", "oppTrustDefenderManager", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "mobileOrderLiveConfigurations", "Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestMetadata;", "buildGuestMetaData", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;)Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestMetadata;", "Lcom/disney/wdpro/service/model/Profile;", "profile", "Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestInfo;", "createGuestInfo", "(Lcom/disney/wdpro/service/model/Profile;)Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestInfo;", OppStringUtils.EMPTY_STRING, "obtainFirstAvailablePhoneNumberString", "(Lcom/disney/wdpro/service/model/Profile;)Ljava/lang/String;", "Lcom/disney/wdpro/service/model/Phone;", "obtainFirstAvailablePhoneNumber", "(Lcom/disney/wdpro/service/model/Profile;)Lcom/disney/wdpro/service/model/Phone;", "phone", OppStringUtils.EMPTY_STRING, "isPhonePresent", "(Lcom/disney/wdpro/service/model/Phone;)Z", "Lcom/disney/wdpro/opp/dine/data/services/payment/model/FraudDescriptor;", "createFraudDescriptor", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;)Lcom/disney/wdpro/opp/dine/data/services/payment/model/FraudDescriptor;", "Lcom/disney/wdpro/opp/dine/data/services/payment/model/ShippingInfo;", "createShippingInfo", "(Lcom/disney/wdpro/service/model/Profile;)Lcom/disney/wdpro/opp/dine/data/services/payment/model/ShippingInfo;", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/payment/model/ProductDetailInfo;", "createProductDetailInfoList", "(Lcom/disney/wdpro/opp/dine/common/OppSession;)Ljava/util/List;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "entry", "createProductDetailInfo", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;)Lcom/disney/wdpro/opp/dine/data/services/payment/model/ProductDetailInfo;", "Lcom/disney/wdpro/opp/dine/data/services/payment/model/FraudOrderInfo;", "createFraudOrderInfo", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/commons/x;)Lcom/disney/wdpro/opp/dine/data/services/payment/model/FraudOrderInfo;", "Lcom/disney/wdpro/opp/dine/data/services/payment/model/FraudIdentificationInfo;", "createIdentificationInfo", "(Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;)Lcom/disney/wdpro/opp/dine/data/services/payment/model/FraudIdentificationInfo;", "createTmxSessionId", "(Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalRequestPromo$Builder;", "buildOrderTotalRequestPromoDetail", "(Lcom/disney/wdpro/opp/dine/common/OppSession;)Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalRequestPromo$Builder;", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "paymentTypes", "buildPaymentTypeList", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalPromoDetails;", "promotions", "getFilteredPromotionList", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "facility", "Lcom/disney/wdpro/opp/dine/data/services/payment/model/StoreInfo;", "createStoreInfo", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;)Lcom/disney/wdpro/opp/dine/data/services/payment/model/StoreInfo;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalRequestPromo;", "orderTotalRequestPromo", "isPaymentReady", "sessionId", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OrderTotalRequestWrapper;", "createRequestWrapper", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalRequestPromo;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;ZLjava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/OrderTotalRequestWrapper;", OppCrashHelper.SWID, "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "cart", OppCrashHelper.OPP_APP_SESSION, "guestMetadata", "dinePlanOnly", "productType", "paymentMethodsCoverFullBalance", "offerId", "emailVerified", "lastModified", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalRequestPromo;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestMetadata;ZLjava/util/List;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/OrderTotalRequestWrapper;", OppStringUtils.EMPTY_STRING, "DEFAULT_QUANTITY", "I", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderTotalRequestUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderTotalRequestUtils.kt\ncom/disney/wdpro/opp/dine/util/OrderTotalRequestUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,313:1\n1869#2,2:314\n1869#2,2:316\n1617#2,9:318\n1869#2:327\n1870#2:329\n1626#2:330\n774#2:331\n865#2,2:332\n1#3:328\n*S KotlinDebug\n*F\n+ 1 OrderTotalRequestUtils.kt\ncom/disney/wdpro/opp/dine/util/OrderTotalRequestUtilsKt\n*L\n219#1:314,2\n226#1:316,2\n232#1:318,9\n232#1:327\n232#1:329\n232#1:330\n238#1:331\n238#1:332,2\n232#1:328\n*E\n"})
public final class OppSession {
    public static final int DEFAULT_QUANTITY = 1;

    @NotNull
    public static final GuestMetadata buildGuestMetaData(@NotNull com.disney.wdpro.opp.dine.common.OppSession oppSession, @NotNull x xVar, @NotNull AuthenticationManager authenticationManager, @NotNull OppTrustDefenderManager oppTrustDefenderManager, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oppTrustDefenderManager, "oppTrustDefenderManager");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        return new GuestMetadata(createGuestInfo(oppSession.getProfile()), createFraudDescriptor(oppSession, xVar, authenticationManager, oppTrustDefenderManager, mobileOrderLiveConfigurations));
    }

    @NotNull
    public static final OrderTotalRequestPromo.Builder buildOrderTotalRequestPromoDetail(@NotNull com.disney.wdpro.opp.dine.common.OppSession oppSession) {
        Collection<UserPromoSelection> collectionValues;
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        OrderTotalRequestPromo.Builder builder = new OrderTotalRequestPromo.Builder();
        if (oppSession.getFeatureToggle().isDiscountAndPromoEnabled()) {
            Promotions promotions = oppSession.getPromotions();
            Intrinsics.checkNotNullExpressionValue(promotions, "getPromotions(...)");
            Map appliedPromotions = promotions.getAppliedPromotions();
            if (appliedPromotions != null && (collectionValues = appliedPromotions.values()) != null) {
                for (UserPromoSelection userPromoSelection : collectionValues) {
                    if (userPromoSelection.getPromoDetails() != null && userPromoSelection.isSelected()) {
                        builder.addPromoUuid(userPromoSelection.getPromoDetails().getId());
                    }
                }
            }
            List discountIdsList = promotions.getDiscountIdsList();
            if (discountIdsList != null) {
                Iterator it = discountIdsList.iterator();
                while (it.hasNext()) {
                    builder.addPromoUuid((String) it.next());
                }
            }
        }
        return builder;
    }

    @NotNull
    public static final List<String> buildPaymentTypeList(@NotNull List<BasicCardDetails> list) {
        Intrinsics.checkNotNullParameter(list, "paymentTypes");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String cardProductName = ((BasicCardDetails) it.next()).getCardProductName();
            if (cardProductName != null) {
                arrayList.add(cardProductName);
            }
        }
        return arrayList;
    }

    private static final FraudDescriptor createFraudDescriptor(com.disney.wdpro.opp.dine.common.OppSession oppSession, x xVar, AuthenticationManager authenticationManager, OppTrustDefenderManager oppTrustDefenderManager, MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        FraudDescriptor.Builder shippingInfo = new FraudDescriptor.Builder().setFraudIdentificationInfo(createIdentificationInfo(oppSession.getProfile(), authenticationManager, oppTrustDefenderManager, mobileOrderLiveConfigurations)).setFraudOrderInfo(createFraudOrderInfo(oppSession, xVar)).setProductDetailInfoList(createProductDetailInfoList(oppSession)).setShippingInfo(createShippingInfo(oppSession.getProfile()));
        Facility facility = oppSession.getFacility();
        Intrinsics.checkNotNullExpressionValue(facility, "getFacility(...)");
        FraudDescriptor fraudDescriptorBuild = shippingInfo.setStoreInfo(createStoreInfo(facility)).build();
        Intrinsics.checkNotNullExpressionValue(fraudDescriptorBuild, "build(...)");
        return fraudDescriptorBuild;
    }

    private static final FraudOrderInfo createFraudOrderInfo(com.disney.wdpro.opp.dine.common.OppSession oppSession, x xVar) {
        Pair pair;
        String dateTimeGMT;
        TimeZone timeZoneF;
        String displayName;
        Profile profile = oppSession.getProfile();
        Date registrationDate = profile != null ? profile.getRegistrationDate() : null;
        if (profile == null || registrationDate == null) {
            pair = new Pair(OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING);
        } else {
            SimpleDateFormat simpleDateFormatY = xVar != null ? xVar.y() : null;
            SimpleDateFormat simpleDateFormatZ = xVar != null ? xVar.z() : null;
            pair = new Pair(simpleDateFormatY != null ? simpleDateFormatY.format(registrationDate) : null, simpleDateFormatZ != null ? simpleDateFormatZ.format(registrationDate) : null);
        }
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        String orderUuid = oppSession.getOrderUuid();
        Intrinsics.checkNotNullExpressionValue(orderUuid, "getOrderUuid(...)");
        Facility facility = oppSession.getFacility();
        return new FraudOrderInfo(orderUuid, y.e(facility != null ? facility.getId() : null), (xVar == null || (timeZoneF = xVar.F()) == null || (displayName = timeZoneF.getDisplayName()) == null) ? OppStringUtils.EMPTY_STRING : displayName, str == null ? OppStringUtils.EMPTY_STRING : str, str2 == null ? OppStringUtils.EMPTY_STRING : str2, (xVar == null || (dateTimeGMT = KOppTimeUtilsKt.getDateTimeGMT(xVar)) == null) ? OppStringUtils.EMPTY_STRING : dateTimeGMT);
    }

    private static final GuestInfo createGuestInfo(Profile profile) {
        PersonName personName;
        String email;
        if (profile == null || (personName = profile.getName()) == null) {
            personName = new PersonName(OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING);
        }
        Object objG = personName.getFirstName().g(OppStringUtils.EMPTY_STRING);
        Intrinsics.checkNotNullExpressionValue(objG, "or(...)");
        String str = (String) objG;
        String str2 = (String) personName.getMiddleName().g(OppStringUtils.EMPTY_STRING);
        Object objG2 = personName.getLastName().g(OppStringUtils.EMPTY_STRING);
        Intrinsics.checkNotNullExpressionValue(objG2, "or(...)");
        String str3 = (String) objG2;
        String strObtainFirstAvailablePhoneNumberString = obtainFirstAvailablePhoneNumberString(profile);
        if (profile == null || (email = profile.getEmail()) == null) {
            email = OppStringUtils.EMPTY_STRING;
        }
        return new GuestInfo(str, str2, str3, strObtainFirstAvailablePhoneNumberString, email, ProfileServicesExtKt.toProfileAddress(profile));
    }

    private static final FraudIdentificationInfo createIdentificationInfo(Profile profile, AuthenticationManager authenticationManager, OppTrustDefenderManager oppTrustDefenderManager, MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        String email;
        FraudIdentificationInfo.Builder builder = new FraudIdentificationInfo.Builder();
        if (profile == null || (email = profile.getEmail()) == null) {
            email = OppStringUtils.EMPTY_STRING;
        }
        FraudIdentificationInfo.Builder swid = builder.setEmailAddress(email).setSwid(a.a(authenticationManager));
        if (mobileOrderLiveConfigurations.isThreatMetrixEnabled()) {
            swid.setTmxSessionId(createTmxSessionId(oppTrustDefenderManager));
        }
        FraudIdentificationInfo fraudIdentificationInfoBuild = swid.build();
        Intrinsics.checkNotNullExpressionValue(fraudIdentificationInfoBuild, "build(...)");
        return fraudIdentificationInfoBuild;
    }

    private static final ProductDetailInfo createProductDetailInfo(CartEntry cartEntry) {
        MenuProduct product = cartEntry.getProduct();
        ProductDetailInfo unitPrice = new ProductDetailInfo().setId(product.getId()).setName(product.getName()).setQuantity(1).setUnitPrice(product.getPrice());
        Intrinsics.checkNotNullExpressionValue(unitPrice, "setUnitPrice(...)");
        return unitPrice;
    }

    private static final List<ProductDetailInfo> createProductDetailInfoList(com.disney.wdpro.opp.dine.common.OppSession oppSession) {
        ArrayList arrayList = new ArrayList();
        Collection cartEntryList = oppSession.getCart().getCartEntryList();
        Intrinsics.checkNotNullExpressionValue(cartEntryList, "getCartEntryList(...)");
        Iterator it = cartEntryList.iterator();
        while (it.hasNext()) {
            arrayList.add(createProductDetailInfo((CartEntry) it.next()));
        }
        return arrayList;
    }

    @JvmOverloads
    @NotNull
    public static final OrderTotalRequestWrapper createRequestWrapper(@NotNull com.disney.wdpro.opp.dine.common.OppSession oppSession, @NotNull x xVar, @NotNull AuthenticationManager authenticationManager, @NotNull OppTrustDefenderManager oppTrustDefenderManager, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, boolean z) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oppTrustDefenderManager, "oppTrustDefenderManager");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        return createRequestWrapper$default(oppSession, null, xVar, authenticationManager, oppTrustDefenderManager, mobileOrderLiveConfigurations, z, null, 130, null);
    }

    public static /* synthetic */ OrderTotalRequestWrapper createRequestWrapper$default(com.disney.wdpro.opp.dine.common.OppSession oppSession, OrderTotalRequestPromo orderTotalRequestPromo, x xVar, AuthenticationManager authenticationManager, OppTrustDefenderManager oppTrustDefenderManager, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            orderTotalRequestPromo = buildOrderTotalRequestPromoDetail(oppSession).build();
            Intrinsics.checkNotNullExpressionValue(orderTotalRequestPromo, "build(...)");
        }
        return createRequestWrapper(oppSession, orderTotalRequestPromo, xVar, authenticationManager, oppTrustDefenderManager, mobileOrderLiveConfigurations, z, (i & 128) != 0 ? oppSession.getAppSessionId() : str);
    }

    private static final ShippingInfo createShippingInfo(Profile profile) {
        p lastName;
        p middleName;
        p firstName;
        ShippingInfo.Builder builder = new ShippingInfo.Builder();
        PersonName name = profile != null ? profile.getName() : null;
        builder.setFirstName((name == null || (firstName = name.getFirstName()) == null) ? null : (String) firstName.h()).setMiddleName((name == null || (middleName = name.getMiddleName()) == null) ? null : (String) middleName.h()).setLastName((name == null || (lastName = name.getLastName()) == null) ? null : (String) lastName.h()).setDayPhone(obtainFirstAvailablePhoneNumberString(profile));
        Address shippingAddress = profile != null ? profile.getShippingAddress() : null;
        if (shippingAddress != null) {
            builder.setAddressLine1(shippingAddress.getLine1()).setAddressLine2(shippingAddress.getLine2()).setCity(shippingAddress.getCity()).setCountry(shippingAddress.getCountry()).setState(shippingAddress.getStateOrProvince()).setZip(shippingAddress.getPostalCode());
        }
        ShippingInfo shippingInfoBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(shippingInfoBuild, "build(...)");
        return shippingInfoBuild;
    }

    private static final StoreInfo createStoreInfo(Facility facility) {
        StoreInfo storeInfo = new StoreInfo();
        String storeId = facility.getStoreId();
        Intrinsics.checkNotNullExpressionValue(storeId, "getStoreId(...)");
        StoreInfo storeId2 = storeInfo.setStoreId(storeId);
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return storeId2.setStoreLocation(name);
    }

    private static final String createTmxSessionId(OppTrustDefenderManager oppTrustDefenderManager) {
        return oppTrustDefenderManager.startProfiling();
    }

    @Nullable
    public static final List<OrderTotalPromoDetails> getFilteredPromotionList(@Nullable List<OrderTotalPromoDetails> list) {
        String shortName;
        String shortDescription;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            OrderTotalPromoDetails orderTotalPromoDetails = (OrderTotalPromoDetails) obj;
            String id = orderTotalPromoDetails.getId();
            if (id != null && !StringsKt.isBlank(id) && (shortName = orderTotalPromoDetails.getShortName()) != null && !StringsKt.isBlank(shortName) && (shortDescription = orderTotalPromoDetails.getShortDescription()) != null && !StringsKt.isBlank(shortDescription)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPhonePresent(Phone phone) {
        return (phone == null || com.google.common.base.y.b(phone.getNumber())) ? false : true;
    }

    @Nullable
    public static final Phone obtainFirstAvailablePhoneNumber(@Nullable Profile profile) {
        if (profile == null) {
            return null;
        }
        Phone homePhone = profile.getHomePhone();
        if (isPhonePresent(homePhone)) {
            return homePhone;
        }
        Phone mobilePhone = profile.getMobilePhone();
        if (isPhonePresent(mobilePhone)) {
            return mobilePhone;
        }
        g0 g0VarQ = g0.q(profile.getPhones());
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.opp.dine.util.x
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OppSession.isPhonePresent((Phone) obj));
            }
        };
        p pVarP = g0VarQ.p(new t() { // from class: com.disney.wdpro.opp.dine.util.y
            public final boolean apply(Object obj) {
                return OppSession.obtainFirstAvailablePhoneNumber$lambda$1(function1, obj);
            }
        });
        if (pVarP.d()) {
            return (Phone) pVarP.c();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean obtainFirstAvailablePhoneNumber$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @NotNull
    public static final String obtainFirstAvailablePhoneNumberString(@Nullable Profile profile) {
        Phone phoneObtainFirstAvailablePhoneNumber = obtainFirstAvailablePhoneNumber(profile);
        String internationalNumberWithPrefix = phoneObtainFirstAvailablePhoneNumber != null ? phoneObtainFirstAvailablePhoneNumber.getInternationalNumberWithPrefix() : null;
        return internationalNumberWithPrefix == null ? OppStringUtils.EMPTY_STRING : internationalNumberWithPrefix;
    }

    @JvmOverloads
    @NotNull
    public static final OrderTotalRequestWrapper createRequestWrapper(@NotNull com.disney.wdpro.opp.dine.common.OppSession oppSession, @NotNull OrderTotalRequestPromo orderTotalRequestPromo, @NotNull x xVar, @NotNull AuthenticationManager authenticationManager, @NotNull OppTrustDefenderManager oppTrustDefenderManager, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, boolean z) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(orderTotalRequestPromo, "orderTotalRequestPromo");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oppTrustDefenderManager, "oppTrustDefenderManager");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        return createRequestWrapper$default(oppSession, orderTotalRequestPromo, xVar, authenticationManager, oppTrustDefenderManager, mobileOrderLiveConfigurations, z, null, 128, null);
    }

    @JvmOverloads
    @NotNull
    public static final OrderTotalRequestWrapper createRequestWrapper(@NotNull com.disney.wdpro.opp.dine.common.OppSession oppSession, @NotNull OrderTotalRequestPromo orderTotalRequestPromo, @NotNull x xVar, @NotNull AuthenticationManager authenticationManager, @NotNull OppTrustDefenderManager oppTrustDefenderManager, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, boolean z, @Nullable String str) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(orderTotalRequestPromo, "orderTotalRequestPromo");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oppTrustDefenderManager, "oppTrustDefenderManager");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        String strA = a.a(authenticationManager);
        Cart cart = oppSession.getCart();
        Intrinsics.checkNotNullExpressionValue(cart, "getCart(...)");
        GuestMetadata guestMetadataBuildGuestMetaData = buildGuestMetaData(oppSession, xVar, authenticationManager, oppTrustDefenderManager, mobileOrderLiveConfigurations);
        boolean zIsDinePlanOnly = oppSession.isDinePlanOnly();
        List paymentTypes = oppSession.getPaymentTypes();
        String facilityTypeName = oppSession.getFacilityType().getFacilityTypeName();
        Intrinsics.checkNotNullExpressionValue(facilityTypeName, "getFacilityTypeName(...)");
        String offerIdIfNotNull = oppSession.getOfferIdIfNotNull();
        Intrinsics.checkNotNullExpressionValue(offerIdIfNotNull, "getOfferIdIfNotNull(...)");
        return createRequestWrapper(strA, cart, orderTotalRequestPromo, str, guestMetadataBuildGuestMetaData, zIsDinePlanOnly, paymentTypes, facilityTypeName, z, offerIdIfNotNull, w.d(oppSession.getProfile()), w.b(oppSession.getProfile(), xVar));
    }

    @NotNull
    public static final OrderTotalRequestWrapper createRequestWrapper(@NotNull String str, @NotNull Cart cart, @NotNull OrderTotalRequestPromo orderTotalRequestPromo, @Nullable String str2, @NotNull GuestMetadata guestMetadata, boolean z, @Nullable List<String> list, @NotNull String str3, boolean z2, @NotNull String str4, boolean z3, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, OppCrashHelper.SWID);
        Intrinsics.checkNotNullParameter(cart, "cart");
        Intrinsics.checkNotNullParameter(orderTotalRequestPromo, "orderTotalRequestPromo");
        Intrinsics.checkNotNullParameter(guestMetadata, "guestMetadata");
        Intrinsics.checkNotNullParameter(str3, "productType");
        Intrinsics.checkNotNullParameter(str4, "offerId");
        Intrinsics.checkNotNullParameter(str5, "lastModified");
        return new OrderTotalRequestWrapper(str, cart, orderTotalRequestPromo, str2, guestMetadata, z, list, str3, z2, str4, z3, str5);
    }
}
