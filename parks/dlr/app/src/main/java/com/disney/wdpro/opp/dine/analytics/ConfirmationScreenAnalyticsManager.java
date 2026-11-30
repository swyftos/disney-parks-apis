package com.disney.wdpro.opp.dine.analytics;

import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.analytics.ext.AnalyticsExtKt;
import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderPromotion;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import com.disney.wdpro.opp.dine.data.services.order.moo.MooPaymentType;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.PaymentCard;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.TotalWithPayments;
import com.disney.wdpro.opp.dine.data.services.payment.model.CardIssuerName;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.disney.wdpro.opp.dine.util.OppOrderUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.PromotionsExtKt;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import in0.g;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import jp.b;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kp.c;
import kp.d;
import mp.f;
import np.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\"\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J-\u0010&\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u0015¢\u0006\u0004\b+\u0010,J)\u00100\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u00152\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150.¢\u0006\u0004\b0\u00101J%\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u0002022\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b4\u00105J\u001d\u00108\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u0015¢\u0006\u0004\b8\u00109J\u001d\u0010:\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u0015¢\u0006\u0004\b:\u00109J%\u0010<\u001a\u00020\u00182\u0006\u0010;\u001a\u0002022\u0006\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u0015¢\u0006\u0004\b<\u0010=J1\u0010>\u001a\u00020\u00182\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150.2\u0006\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u0015¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010A¨\u0006C"}, d2 = {"Lcom/disney/wdpro/opp/dine/analytics/ConfirmationScreenAnalyticsManager;", "", "Lmp/f;", "confirmationScreenAnalytics", "Lnp/a;", "appAnalytics", "<init>", "(Lmp/f;Lnp/a;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TotalWithPayments;", "payment", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", ServicesConstants.TYPE, "Lkp/c$b;", "getPaymentTypeName", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TotalWithPayments;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;)Lkp/c$b;", "getPaymentTypeFromIssuer", "(Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)Lkp/c$b;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "", "alertMessage", "alertTitle", "", "trackStateReviewAndPurchase", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "basicCardDetails", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "trackStateConfirmation", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;Ljava/util/List;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;)V", "", "numberOfItemsUnavailable", "trackStateUnavailableItems", "(ILcom/disney/wdpro/opp/dine/common/OppSession;Ljava/lang/String;Ljava/lang/String;)V", "trackPurchaseAction", "(Lcom/disney/wdpro/opp/dine/common/OppSession;)V", "uuidOrPromoCode", "trackViewOfferDetailsAction", "(Ljava/lang/String;)V", ServicesConstants.PAYMENT_TYPES, "", "context", "trackActionPaymentUnsuccessful", "(Ljava/lang/String;Ljava/util/Map;)V", "", "isSwipeAction", "trackOnDismissUnavailableItemsDialog", "(ZILcom/disney/wdpro/opp/dine/common/OppSession;)V", "facilityName", "facilityId", "trackActionDvicSelected", "(Ljava/lang/String;Ljava/lang/String;)V", "trackActionCreditCardSelected", "saveToProfile", "trackActionSaveToProfile", "(ZLjava/lang/String;Ljava/lang/String;)V", "trackActionDvicLimitAlert", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "Lmp/f;", "Lnp/a;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConfirmationScreenAnalyticsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmationScreenAnalyticsManager.kt\ncom/disney/wdpro/opp/dine/analytics/ConfirmationScreenAnalyticsManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,327:1\n1563#2:328\n1634#2,3:329\n1563#2:332\n1634#2,2:333\n295#2,2:335\n1636#2:337\n*S KotlinDebug\n*F\n+ 1 ConfirmationScreenAnalyticsManager.kt\ncom/disney/wdpro/opp/dine/analytics/ConfirmationScreenAnalyticsManager\n*L\n87#1:328\n87#1:329,3\n93#1:332\n93#1:333,2\n94#1:335,2\n93#1:337\n*E\n"})
public final class ConfirmationScreenAnalyticsManager {

    @NotNull
    private static final String DISNEY_VISA_BRAND_NAME = "DISNEY_VISA";

    @NotNull
    private final a appAnalytics;

    @NotNull
    private final f confirmationScreenAnalytics;
    public static final int $stable = a.$stable | f.$stable;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IssuerNameEnum.values().length];
            try {
                iArr[IssuerNameEnum.AMX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IssuerNameEnum.MAS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IssuerNameEnum.VIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IssuerNameEnum.DNN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IssuerNameEnum.JCB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IssuerNameEnum.DIN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IssuerNameEnum.CUP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[IssuerNameEnum.KTTW.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[IssuerNameEnum.KTTMCARD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public ConfirmationScreenAnalyticsManager(@NotNull f fVar, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(fVar, "confirmationScreenAnalytics");
        Intrinsics.checkNotNullParameter(aVar, "appAnalytics");
        this.confirmationScreenAnalytics = fVar;
        this.appAnalytics = aVar;
    }

    private final c.b getPaymentTypeFromIssuer(IssuerNameEnum issuer) {
        switch (issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()]) {
            case 1:
                return c.b.AMX;
            case 2:
                return c.b.MAS;
            case 3:
                return c.b.VIS;
            case 4:
                return c.b.DNN;
            case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                return c.b.JCB;
            case OppOrderState.CANCELLED /* 6 */:
                return c.b.DIN;
            case OppOrderState.REFUNDED /* 7 */:
                return c.b.CUP;
            case 8:
                return c.b.KTTW;
            case OppOrderState.REFUND_FAILED /* 9 */:
                return c.b.KTTMCARD;
            default:
                return c.b.Unknown;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final c.b getPaymentTypeName(TotalWithPayments payment, IssuerNameEnum issuer, CardTypeEnum type) {
        String cardBrandName;
        String cardType;
        String paymentType = payment.getPaymentType();
        switch (paymentType.hashCode()) {
            case -1624643708:
                if (paymentType.equals(MooPaymentType.DISNEY_DINING_PLAN)) {
                    return c.b.DINE_PLAN;
                }
                break;
            case 491936916:
                if (paymentType.equals(MooPaymentType.DISNEY_GIFT_CARD)) {
                    return c.b.GC;
                }
                break;
            case 1426428342:
                if (paymentType.equals(MooPaymentType.DISNEY_APP)) {
                    PaymentCard paymentCard = payment.getPaymentCard();
                    String str = "";
                    if (paymentCard == null || (cardBrandName = paymentCard.getCardBrandName()) == null) {
                        cardBrandName = "";
                    }
                    if (paymentCard != null && (cardType = paymentCard.getCardType()) != null) {
                        str = cardType;
                    }
                    if (type == CardTypeEnum.DVIC) {
                        return c.b.DVIC;
                    }
                    if (StringsKt.equals(str, CardIssuerName.VIS, true) && StringsKt.equals(cardBrandName, DISNEY_VISA_BRAND_NAME, true)) {
                        return c.b.DISNEY_VISA;
                    }
                    return (paymentCard == null || !paymentCard.getIsApplePay()) ? getPaymentTypeFromIssuer(issuer) : c.b.APPLE_PAY;
                }
                break;
            case 1957172054:
                if (paymentType.equals(MooPaymentType.DISNEY_REWARDS_CARD)) {
                    return c.b.RC;
                }
                break;
        }
        return c.b.Unknown;
    }

    public static /* synthetic */ void trackStateReviewAndPurchase$default(ConfirmationScreenAnalyticsManager confirmationScreenAnalyticsManager, OppSession oppSession, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        confirmationScreenAnalyticsManager.trackStateReviewAndPurchase(oppSession, str, str2);
    }

    public final void trackActionCreditCardSelected(@NotNull String facilityName, @NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.appAnalytics.d(new a.c(facilityName, y.e(facilityId), a.b.OPPReview));
    }

    public final void trackActionDvicLimitAlert(@NotNull Map<String, String> context, @NotNull String facilityName, @NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.appAnalytics.e(new a.d(context, facilityName, y.e(facilityId), a.b.OPPReview));
    }

    public final void trackActionDvicSelected(@NotNull String facilityName, @NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.appAnalytics.f(new a.e(facilityName, y.e(facilityId), a.b.OPPReview));
    }

    public final void trackActionPaymentUnsuccessful(@NotNull String paymentTypes, @NotNull Map<String, String> context) {
        Intrinsics.checkNotNullParameter(paymentTypes, ServicesConstants.PAYMENT_TYPES);
        Intrinsics.checkNotNullParameter(context, "context");
        this.confirmationScreenAnalytics.f(new f.a(paymentTypes, context));
    }

    public final void trackActionSaveToProfile(boolean saveToProfile, @NotNull String facilityName, @NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.appAnalytics.g(new a.f(saveToProfile, facilityName, y.e(facilityId), a.b.OPPReview));
    }

    public final void trackOnDismissUnavailableItemsDialog(boolean isSwipeAction, int numberOfItemsUnavailable, @NotNull OppSession oppSession) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        f fVar = this.confirmationScreenAnalytics;
        lp.c cVar = lp.c.CONFIRMATION;
        boolean zIsEmpty = oppSession.getCart().getCartEntryList().isEmpty();
        String name = oppSession.getFacility().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        fVar.k(new lp.a.a(cVar, isSwipeAction, zIsEmpty, name, y.e(oppSession.getFacility().getId()), numberOfItemsUnavailable));
    }

    public final void trackPurchaseAction(@NotNull OppSession oppSession) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        f fVar = this.confirmationScreenAnalytics;
        String locationParkResort = oppSession.getFacility().getLocationParkResort();
        Intrinsics.checkNotNullExpressionValue(locationParkResort, "getLocationParkResort(...)");
        String name = oppSession.getFacility().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        int totalItemCount = oppSession.getCart().getTotalItemCount();
        Collection<CartEntry> cartEntries = oppSession.getCartEntries();
        Intrinsics.checkNotNullExpressionValue(cartEntries, "getCartEntries(...)");
        fVar.g(new f.b(locationParkResort, name, totalItemCount, AnalyticsExtKt.toAnalyticsProductList(CollectionsKt.toList(cartEntries)), y.e(oppSession.getFacility().getId())));
    }

    public final void trackStateConfirmation(@NotNull OppSession oppSession, @NotNull OppOrder oppOrder, @Nullable List<BasicCardDetails> basicCardDetails, @NotNull OppTimeFormatter oppTimeFormatter) {
        List listEmptyList;
        BasicCardDetails basicCardDetails2;
        Object next;
        PaymentCard paymentCard;
        String lastFourDigits;
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(oppOrder, "oppOrder");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Date arrivalWindowTimestampToDate = oppSession.getArrivalWindow().hasArrivalWindowOffer() ? OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(oppSession.getArrivalWindow().getFrozenArrivalWindow().getArrivalWindowOffer().getStartDateTime(), oppTimeFormatter) : Calendar.getInstance().getTime();
        f fVar = this.confirmationScreenAnalytics;
        String name = oppSession.getFacility().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String strE = y.e(oppSession.getFacility().getId());
        String orderNumber = OppOrderUtils.getOrderNumber(oppOrder);
        Intrinsics.checkNotNullExpressionValue(orderNumber, "getOrderNumber(...)");
        Intrinsics.checkNotNull(arrivalWindowTimestampToDate);
        g gVarA = b.a(arrivalWindowTimestampToDate);
        Collection<CartEntry> cartEntries = oppSession.getCartEntries();
        Intrinsics.checkNotNullExpressionValue(cartEntries, "getCartEntries(...)");
        List<d> analyticsProductList = AnalyticsExtKt.toAnalyticsProductList(CollectionsKt.toList(cartEntries));
        List<OppOrderPromotion> promotions = oppOrder.getPromotions();
        if (promotions != null) {
            List<OppOrderPromotion> list = promotions;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (OppOrderPromotion oppOrderPromotion : list) {
                Intrinsics.checkNotNull(oppOrderPromotion);
                listEmptyList.add(new kp.a(PromotionsExtKt.promoCodeOrName(oppOrderPromotion), new com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.d(oppOrderPromotion.getDiscountAmountInCents())));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list2 = listEmptyList;
        List<TotalWithPayments> paymentsList = oppOrder.getPaymentsList();
        Intrinsics.checkNotNullExpressionValue(paymentsList, "getPaymentsList(...)");
        List<TotalWithPayments> list3 = paymentsList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            TotalWithPayments totalWithPayments = (TotalWithPayments) it.next();
            if (basicCardDetails != null) {
                Iterator<T> it2 = basicCardDetails.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                        paymentCard = totalWithPayments.getPaymentCard();
                    }
                } while (!Intrinsics.areEqual(((BasicCardDetails) next).getMaskedCardNumber(), (paymentCard == null || (lastFourDigits = paymentCard.getLastFourDigits()) == null) ? null : StringsKt.replace$default(lastFourDigits, "-", "", false, 4, (Object) null)));
                basicCardDetails2 = (BasicCardDetails) next;
            } else {
                basicCardDetails2 = null;
            }
            boolean zIsStoredCard = basicCardDetails2 != null ? basicCardDetails2.isStoredCard() : false;
            IssuerNameEnum issuer = basicCardDetails2 != null ? basicCardDetails2.getIssuer() : null;
            CardTypeEnum cardType = basicCardDetails2 != null ? basicCardDetails2.getCardType() : null;
            Iterator it3 = it;
            Intrinsics.checkNotNull(totalWithPayments);
            arrayList.add(new c(getPaymentTypeName(totalWithPayments, issuer, cardType), zIsStoredCard ? c.a.Stored : c.a.New));
            it = it3;
        }
        List<OppOrderPromotion> promotions2 = oppOrder.getPromotions();
        kp.b bVar = new kp.b(promotions2 != null ? promotions2.size() : 0, new com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.d(oppOrder.getTotalPrice()), new com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.d(oppOrder.getTaxAmount()), new com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.d(oppOrder.getDiscountAmountIntCents()));
        String locationAffiliation = oppSession.getLocationAffiliation();
        Intrinsics.checkNotNullExpressionValue(locationAffiliation, "getLocationAffiliation(...)");
        fVar.i(new f.d(name, strE, orderNumber, gVarA, analyticsProductList, arrayList, list2, bVar, locationAffiliation));
    }

    @JvmOverloads
    public final void trackStateReviewAndPurchase(@NotNull OppSession oppSession) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        trackStateReviewAndPurchase$default(this, oppSession, null, null, 6, null);
    }

    public final void trackStateUnavailableItems(int numberOfItemsUnavailable, @NotNull OppSession oppSession, @NotNull String alertTitle, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        this.confirmationScreenAnalytics.l(new lp.a.b(lp.c.CONFIRMATION, oppSession.getCartEntries().isEmpty(), oppSession.getFacility().getLocationLandArea(), oppSession.getFacility().getLocationParkResort(), oppSession.getFacility().getName(), y.e(oppSession.getFacility().getId()), alertTitle, alertMessage, numberOfItemsUnavailable));
    }

    public final void trackViewOfferDetailsAction(@NotNull String uuidOrPromoCode) {
        Intrinsics.checkNotNullParameter(uuidOrPromoCode, "uuidOrPromoCode");
        this.confirmationScreenAnalytics.m(new f.e(uuidOrPromoCode));
    }

    @JvmOverloads
    public final void trackStateReviewAndPurchase(@NotNull OppSession oppSession, @Nullable String str) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        trackStateReviewAndPurchase$default(this, oppSession, str, null, 4, null);
    }

    @JvmOverloads
    public final void trackStateReviewAndPurchase(@NotNull OppSession oppSession, @Nullable String alertMessage, @Nullable String alertTitle) {
        List<d> listEmptyList;
        List list;
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        f fVar = this.confirmationScreenAnalytics;
        Facility facility = oppSession.getFacility();
        String name = facility != null ? facility.getName() : null;
        if (name == null) {
            name = "";
        }
        Facility facility2 = oppSession.getFacility();
        String strE = y.e(facility2 != null ? facility2.getId() : null);
        Cart cart = oppSession.getCart();
        int totalItemCount = cart != null ? cart.getTotalItemCount() : 0;
        Collection<CartEntry> cartEntries = oppSession.getCartEntries();
        if (cartEntries == null || (list = CollectionsKt.toList(cartEntries)) == null || (listEmptyList = AnalyticsExtKt.toAnalyticsProductList(list)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        fVar.h(new f.c(name, strE, totalItemCount, listEmptyList, alertMessage, alertTitle));
    }
}
