package com.disney.wdpro.paymentsui.viewmodel;

import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\u001e\u0010\u0007\u001a\u00020\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nH\u0002\u001a$\u0010\u000b\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\f\u001a\u00020\u0001H\u0002\u001a,\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0010\u0018\u00010\nH\u0002\u001a\f\u0010\u0011\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\f\u0010\u0012\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\f\u0010\u0013\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\f\u0010\u0014\u001a\u00020\u0004*\u00020\u0005H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"CHARGE_ACCOUNT", "", "WALLET", "canAddMoreStoredValueCards", "", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "needToRestrictStoredValueCards", "applyWalletReloadErrors", "", "errors", "", "truthySessionErrorFlag", "key", "cardCountLimitsFromFinancialSettings", "", "financialSettings", "", "canMixTypesOfStoredValue", "shouldRestrictMixOfStoredValue", "canAddMoreGiftCards", "canAddMoreRewardsCards", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1446:1\n136#2,9:1447\n216#2:1456\n217#2:1458\n145#2:1459\n1#3:1457\n774#4:1460\n865#4,2:1461\n1761#4,3:1463\n774#4:1466\n865#4,2:1467\n1761#4,3:1469\n774#4:1472\n865#4,2:1473\n1761#4,3:1475\n774#4:1478\n865#4,2:1479\n1761#4,3:1481\n774#4:1484\n865#4,2:1485\n774#4:1487\n865#4,2:1488\n*S KotlinDebug\n*F\n+ 1 PaymentViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelKt\n*L\n1415#1:1447,9\n1415#1:1456\n1415#1:1458\n1415#1:1459\n1415#1:1457\n1429#1:1460\n1429#1:1461,2\n1429#1:1463,3\n1430#1:1466\n1430#1:1467,2\n1430#1:1469,3\n1435#1:1472\n1435#1:1473,2\n1435#1:1475,3\n1436#1:1478\n1436#1:1479,2\n1436#1:1481,3\n1439#1:1484\n1439#1:1485,2\n1443#1:1487\n1443#1:1488,2\n*E\n"})
public final class PaymentViewModelKt {

    @NotNull
    public static final String CHARGE_ACCOUNT = "charge-account";

    @NotNull
    public static final String WALLET = "wallet";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyWalletReloadErrors(Map<String, Boolean> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        if (truthySessionErrorFlag(map, PaymentsConstants.WALLET_RELOAD_PARTIAL_ERROR_KEY)) {
            CardValidator.INSTANCE.setWalletPartialError(true);
        }
        if (truthySessionErrorFlag(map, PaymentsConstants.WALLET_RELOAD_FULL_ERROR)) {
            CardValidator.INSTANCE.setWalletLookupError(true);
        }
    }

    public static final boolean canAddMoreGiftCards(@NotNull PaymentViewModel paymentViewModel) {
        int iHowManyOfWhatType;
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        List list = (List) paymentViewModel.getDisplayStoredValue().getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!DoubleExtensionsKt.isNotPositive(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                    arrayList.add(obj);
                }
            }
            iHowManyOfWhatType = DisplayCardExtensionsKt.howManyOfWhatType(arrayList, IssuerNameEnum.GC);
        } else {
            iHowManyOfWhatType = 0;
        }
        return iHowManyOfWhatType < paymentViewModel.getCardCountLimit().getGift();
    }

    public static final boolean canAddMoreRewardsCards(@NotNull PaymentViewModel paymentViewModel) {
        int iHowManyOfWhatType;
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        List list = (List) paymentViewModel.getDisplayStoredValue().getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!DoubleExtensionsKt.isNotPositive(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                    arrayList.add(obj);
                }
            }
            iHowManyOfWhatType = DisplayCardExtensionsKt.howManyOfWhatType(arrayList, IssuerNameEnum.SV);
        } else {
            iHowManyOfWhatType = 0;
        }
        return iHowManyOfWhatType < paymentViewModel.getCardCountLimit().getRewards();
    }

    public static final boolean canAddMoreStoredValueCards(@NotNull PaymentViewModel paymentViewModel) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        return (canAddMoreGiftCards(paymentViewModel) && canAddMoreRewardsCards(paymentViewModel)) || canMixTypesOfStoredValue(paymentViewModel);
    }

    public static final boolean canMixTypesOfStoredValue(@NotNull PaymentViewModel paymentViewModel) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        if (paymentViewModel.getCardCountLimit().getSvTotalTypes() <= 2) {
            return true;
        }
        List list = (List) paymentViewModel.getDisplayStoredValue().getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (DoubleExtensionsKt.isNotPositive(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.GC) {
                        return false;
                    }
                }
            }
        }
        List list2 = (List) paymentViewModel.getDisplayStoredValue().getValue();
        if (list2 == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (DoubleExtensionsKt.isNotPositive(Double.valueOf(((DisplayCard) obj2).getAppliedAmount()))) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            return true;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            if (((DisplayCard) it2.next()).getIssuer() == IssuerNameEnum.SV) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Double> cardCountLimitsFromFinancialSettings(Map<String, ? extends Object> map) {
        Pair pair;
        Object obj = map != null ? map.get(PaymentsConstants.CARDS_ALLOWED) : null;
        Map map2 = obj instanceof Map ? (Map) obj : null;
        if (map2 == null) {
            return MapsKt.emptyMap();
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String str = key instanceof String ? (String) key : null;
            if (str == null) {
                pair = null;
            } else {
                pair = TuplesKt.to(str, value instanceof Double ? (Double) value : value instanceof Number ? Double.valueOf(((Number) value).doubleValue()) : null);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    public static final boolean needToRestrictStoredValueCards(@NotNull PaymentViewModel paymentViewModel) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        return (canAddMoreGiftCards(paymentViewModel) && canAddMoreRewardsCards(paymentViewModel) && canMixTypesOfStoredValue(paymentViewModel)) ? false : true;
    }

    public static final boolean shouldRestrictMixOfStoredValue(@NotNull PaymentViewModel paymentViewModel) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        if (paymentViewModel.getCardCountLimit().getSvTotalTypes() > 2) {
            return false;
        }
        List list = (List) paymentViewModel.getDisplayStoredValue().getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (DoubleExtensionsKt.isMoreThanZero(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.GC) {
                        return false;
                    }
                }
            }
        }
        List list2 = (List) paymentViewModel.getDisplayStoredValue().getValue();
        if (list2 == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (DoubleExtensionsKt.isMoreThanZero(Double.valueOf(((DisplayCard) obj2).getAppliedAmount()))) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            return true;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            if (((DisplayCard) it2.next()).getIssuer() == IssuerNameEnum.SV) {
                return false;
            }
        }
        return true;
    }

    private static final boolean truthySessionErrorFlag(Map<String, Boolean> map, String str) {
        if (!(map instanceof Map)) {
            map = null;
        }
        if (map == null) {
            return false;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue() != 0;
        }
        if (obj instanceof String) {
            return StringsKt.equals((String) obj, "true", true) || Intrinsics.areEqual(obj, "1");
        }
        return false;
    }
}
