package py;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.model.FacilityAnalyticsNames;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lpy/d;", "", "<init>", "(Ljava/lang/String;I)V", "EnterPromoCode", "SelectedPromotion", "ApplyPromoCode", "PaymentTypeChanged", "RetryPaymentSheetInitialization", FacilityAnalyticsNames.UNKNOWN, "RestoreProcess", "InventoryCheck", "PostSubmitInventoryRecovery", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public enum d {
    EnterPromoCode,
    SelectedPromotion,
    ApplyPromoCode,
    PaymentTypeChanged,
    RetryPaymentSheetInitialization,
    Unknown,
    RestoreProcess,
    InventoryCheck,
    PostSubmitInventoryRecovery;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<d> getEntries() {
        return $ENTRIES;
    }
}
