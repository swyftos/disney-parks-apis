package com.disney.wdpro.ma.orion.ui.pam.confirmation.mapper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderItemDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.PaymentCardInformation;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.PaymentSheetOutput;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.config.OrionPamPaymentConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.mapper.PlanningPaymentConfirmedBindingHelper;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.OrionPamPaymentsBottomSheetActivity;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/mapper/PlanningPaymentConfirmedBindingHelper;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "orionDestination", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;Lcom/disney/wdpro/commons/x;)V", "", "input", "maskCardNumberWithDescription", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/PaymentSheetOutput;", "paymentData", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;", "passThroughData", "", "analyticsData", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData;", "getPaymentConfirmedNavData", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/PaymentSheetOutput;Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;Ljava/util/Map;)Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData;", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "Lcom/disney/wdpro/commons/x;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlanningPaymentConfirmedBindingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlanningPaymentConfirmedBindingHelper.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/mapper/PlanningPaymentConfirmedBindingHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1573#2:102\n1604#2,4:103\n1761#2,3:107\n*S KotlinDebug\n*F\n+ 1 PlanningPaymentConfirmedBindingHelper.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/mapper/PlanningPaymentConfirmedBindingHelper\n*L\n45#1:102\n45#1:103,4\n58#1:107,3\n*E\n"})
public final class PlanningPaymentConfirmedBindingHelper {
    public static final int $stable = 8;

    @NotNull
    private final OrionDestination orionDestination;

    @NotNull
    private final x time;

    @Inject
    public PlanningPaymentConfirmedBindingHelper(@NotNull OrionDestination orionDestination, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.orionDestination = orionDestination;
        this.time = xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPamPaymentConfirmedNavData getPaymentConfirmedNavData$default(PlanningPaymentConfirmedBindingHelper planningPaymentConfirmedBindingHelper, PaymentSheetOutput paymentSheetOutput, OrionPamPaymentsBottomSheetActivity.PamReviewSelectionPassThroughData pamReviewSelectionPassThroughData, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        return planningPaymentConfirmedBindingHelper.getPaymentConfirmedNavData(paymentSheetOutput, pamReviewSelectionPassThroughData, map);
    }

    private final String maskCardNumberWithDescription(String input) {
        String string = StringsKt.trim(input).toString();
        return new Regex("\\d{4}\\s\\d{4}\\s\\d{4}\\s\\*\\*\\*\\*").containsMatchIn(string) ? input : new Regex("(\\d{4})\\s(\\d{4})\\s(\\d{4})(?:\\s(\\d{4}))?").replace(string, new Function1() { // from class: r10.a
            public final Object invoke(Object obj) {
                return PlanningPaymentConfirmedBindingHelper.maskCardNumberWithDescription$lambda$0((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence maskCardNumberWithDescription$lambda$0(MatchResult matchResult) {
        String value;
        String value2;
        String value3;
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        MatchGroup matchGroup = matchResult.getGroups().get(1);
        String str = "";
        if (matchGroup == null || (value = matchGroup.getValue()) == null) {
            value = "";
        }
        MatchGroup matchGroup2 = matchResult.getGroups().get(2);
        if (matchGroup2 == null || (value2 = matchGroup2.getValue()) == null) {
            value2 = "";
        }
        MatchGroup matchGroup3 = matchResult.getGroups().get(3);
        if (matchGroup3 != null && (value3 = matchGroup3.getValue()) != null) {
            str = value3;
        }
        return value + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + value2 + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + str + " ****";
    }

    @NotNull
    public final OrionPamPaymentConfirmedNavData getPaymentConfirmedNavData(@NotNull PaymentSheetOutput paymentData, @NotNull OrionPamPaymentsBottomSheetActivity.PamReviewSelectionPassThroughData passThroughData, @Nullable Map<String, String> analyticsData) {
        OrionPamPaymentConfirmedNavData.PurchaseType purchaseType;
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        Intrinsics.checkNotNullParameter(passThroughData, "passThroughData");
        OrionPamPaymentConfirmedNavData.OrderDetails orderDetails = new OrionPamPaymentConfirmedNavData.OrderDetails(paymentData.getGuestInformation().getEmail(), paymentData.getOrderInformation().getId(), TimeExtensionsKt.toLocalDateTime(this.time));
        OrionPamPaymentConfirmedNavData.ContactDetails contactDetails = new OrionPamPaymentConfirmedNavData.ContactDetails(paymentData.getGuestInformation().getEmail(), paymentData.getGuestInformation().getPhoneNumber());
        OrionPamPaymentConfirmedNavData.PriceDetails wDWPriceDetails = this.orionDestination == OrionDestination.WDW ? new OrionPamPaymentConfirmedNavData.PriceDetails.WDWPriceDetails(String.valueOf(paymentData.getOrderInformation().getTotal()), String.valueOf(paymentData.getOrderInformation().getSubtotal()), String.valueOf(paymentData.getOrderInformation().getTax())) : new OrionPamPaymentConfirmedNavData.PriceDetails.DLRPriceDetails(String.valueOf(paymentData.getOrderInformation().getTotal()), String.valueOf(paymentData.getOrderInformation().getSubtotal()));
        List cardInformation = paymentData.getCardInformation();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(cardInformation, 10));
        int i = 0;
        for (Object obj : cardInformation) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PaymentCardInformation paymentCardInformation = (PaymentCardInformation) obj;
            String strMaskCardNumberWithDescription = maskCardNumberWithDescription(paymentCardInformation.getCardInformation());
            String appliedAmount = paymentCardInformation.getAppliedAmount();
            if (appliedAmount == null) {
                appliedAmount = String.valueOf(paymentData.getOrderInformation().getTotal());
            }
            arrayList.add(new OrionPamPaymentConfirmedNavData.PaymentDetails(appliedAmount, new OrionPamPaymentConfirmedNavData.CardDetails(paymentCardInformation.getCardAsset(), strMaskCardNumberWithDescription, paymentCardInformation.getCardIssuer()), (String) paymentData.getAuthorizationCode().get(i), (String) paymentData.getConfirmationCode().get(i)));
            i = i2;
        }
        List items = paymentData.getOrderInformation().getItems();
        if (items != null) {
            List list = items;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((PlanningOrderItemDomainModel) it.next()).getPlanningProduct().getProductType() == PlanningOrderProductDomainModel.ProductType.ULTIMATE) {
                            purchaseType = OrionPamPaymentConfirmedNavData.PurchaseType.PAM;
                        }
                    }
                }
            }
            purchaseType = OrionPamPaymentConfirmedNavData.PurchaseType.PAM_PREMIER_PASS;
        } else {
            purchaseType = OrionPamPaymentConfirmedNavData.PurchaseType.PAM;
        }
        return new OrionPamPaymentConfirmedNavData(orderDetails, paymentData.getOrderInformation(), contactDetails, wDWPriceDetails, arrayList, purchaseType, passThroughData.getCompletionDeeplink(), paymentData.getHasPaymentsUsed(), analyticsData, paymentData.getFlutterAnalyticsValues());
    }
}
