package t00;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t¨\u0006\u0013"}, d2 = {"Lt00/l;", "Lru/b;", "", "getViewType", "()I", "", "facilityName", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "formattedLocationText", "d", "", "isHideClock", "Z", "f", "()Z", "mealPeriodName", "e", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public class l extends ru.b {
    public static final int $stable = ru.b.$stable;
    private final String facilityName;
    private final String formattedLocationText;
    private final boolean isHideClock;
    private final String mealPeriodName;

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getFormattedLocationText() {
        return this.formattedLocationText;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMealPeriodName() {
        return this.mealPeriodName;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsHideClock() {
        return this.isHideClock;
    }

    public int getViewType() {
        return 2008;
    }
}
