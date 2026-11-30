package com.disney.wdpro.mmdp.data.use_case.eligibility;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.passes.MmdpGuestPassesDetail;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/data/use_case/eligibility/MmdpCheckEligibilityAndPasses;", "", "allowedForDigitalPass", "", "guestPassesDetail", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;", "<init>", "(ZLcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;)V", "getAllowedForDigitalPass", "()Z", "getGuestPassesDetail", "()Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "other", "hashCode", "", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpCheckEligibilityAndPasses {
    private final boolean allowedForDigitalPass;

    @NotNull
    private final MmdpGuestPassesDetail guestPassesDetail;

    public MmdpCheckEligibilityAndPasses(boolean z, @NotNull MmdpGuestPassesDetail mmdpGuestPassesDetail) {
        Intrinsics.checkNotNullParameter(mmdpGuestPassesDetail, "guestPassesDetail");
        this.allowedForDigitalPass = z;
        this.guestPassesDetail = mmdpGuestPassesDetail;
    }

    public static /* synthetic */ MmdpCheckEligibilityAndPasses copy$default(MmdpCheckEligibilityAndPasses mmdpCheckEligibilityAndPasses, boolean z, MmdpGuestPassesDetail mmdpGuestPassesDetail, int i, Object obj) {
        if ((i & 1) != 0) {
            z = mmdpCheckEligibilityAndPasses.allowedForDigitalPass;
        }
        if ((i & 2) != 0) {
            mmdpGuestPassesDetail = mmdpCheckEligibilityAndPasses.guestPassesDetail;
        }
        return mmdpCheckEligibilityAndPasses.copy(z, mmdpGuestPassesDetail);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAllowedForDigitalPass() {
        return this.allowedForDigitalPass;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MmdpGuestPassesDetail getGuestPassesDetail() {
        return this.guestPassesDetail;
    }

    @NotNull
    public final MmdpCheckEligibilityAndPasses copy(boolean allowedForDigitalPass, @NotNull MmdpGuestPassesDetail guestPassesDetail) {
        Intrinsics.checkNotNullParameter(guestPassesDetail, "guestPassesDetail");
        return new MmdpCheckEligibilityAndPasses(allowedForDigitalPass, guestPassesDetail);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpCheckEligibilityAndPasses)) {
            return false;
        }
        MmdpCheckEligibilityAndPasses mmdpCheckEligibilityAndPasses = (MmdpCheckEligibilityAndPasses) other;
        return this.allowedForDigitalPass == mmdpCheckEligibilityAndPasses.allowedForDigitalPass && Intrinsics.areEqual(this.guestPassesDetail, mmdpCheckEligibilityAndPasses.guestPassesDetail);
    }

    public final boolean getAllowedForDigitalPass() {
        return this.allowedForDigitalPass;
    }

    @NotNull
    public final MmdpGuestPassesDetail getGuestPassesDetail() {
        return this.guestPassesDetail;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.allowedForDigitalPass) * 31) + this.guestPassesDetail.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpCheckEligibilityAndPasses(allowedForDigitalPass=" + this.allowedForDigitalPass + ", guestPassesDetail=" + this.guestPassesDetail + ")";
    }
}
