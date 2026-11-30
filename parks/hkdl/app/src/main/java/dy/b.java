package dy;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Ldy/b;", "", "", "appSessionId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "appClientId", "a", "", "isDisneyVisaCardDiscountApplied", "Z", "d", "()Z", "isDisneyVisaCardAffiliation", "c", "isDisneyVisaEligible", "e", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class b implements Serializable {
    private final String appClientId;
    private final String appSessionId;
    private final boolean isDisneyVisaCardAffiliation;
    private final boolean isDisneyVisaCardDiscountApplied;
    private final boolean isDisneyVisaEligible;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppClientId() {
        return this.appClientId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsDisneyVisaCardAffiliation() {
        return this.isDisneyVisaCardAffiliation;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsDisneyVisaCardDiscountApplied() {
        return this.isDisneyVisaCardDiscountApplied;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsDisneyVisaEligible() {
        return this.isDisneyVisaEligible;
    }
}
