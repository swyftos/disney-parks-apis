package com.disney.wdpro.mmdp.data.model.eligibility;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/eligibility/MmdpGuestEligibilityInformation;", "", "hasDigitalPasses", "", "isEligibleToCreatePasses", "<init>", "(ZZ)V", "getHasDigitalPasses", "()Z", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "other", "hashCode", "", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpGuestEligibilityInformation {
    private final boolean hasDigitalPasses;
    private final boolean isEligibleToCreatePasses;

    public MmdpGuestEligibilityInformation(boolean z, boolean z2) {
        this.hasDigitalPasses = z;
        this.isEligibleToCreatePasses = z2;
    }

    public static /* synthetic */ MmdpGuestEligibilityInformation copy$default(MmdpGuestEligibilityInformation mmdpGuestEligibilityInformation, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = mmdpGuestEligibilityInformation.hasDigitalPasses;
        }
        if ((i & 2) != 0) {
            z2 = mmdpGuestEligibilityInformation.isEligibleToCreatePasses;
        }
        return mmdpGuestEligibilityInformation.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasDigitalPasses() {
        return this.hasDigitalPasses;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsEligibleToCreatePasses() {
        return this.isEligibleToCreatePasses;
    }

    @NotNull
    public final MmdpGuestEligibilityInformation copy(boolean hasDigitalPasses, boolean isEligibleToCreatePasses) {
        return new MmdpGuestEligibilityInformation(hasDigitalPasses, isEligibleToCreatePasses);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpGuestEligibilityInformation)) {
            return false;
        }
        MmdpGuestEligibilityInformation mmdpGuestEligibilityInformation = (MmdpGuestEligibilityInformation) other;
        return this.hasDigitalPasses == mmdpGuestEligibilityInformation.hasDigitalPasses && this.isEligibleToCreatePasses == mmdpGuestEligibilityInformation.isEligibleToCreatePasses;
    }

    public final boolean getHasDigitalPasses() {
        return this.hasDigitalPasses;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.hasDigitalPasses) * 31) + Boolean.hashCode(this.isEligibleToCreatePasses);
    }

    public final boolean isEligibleToCreatePasses() {
        return this.isEligibleToCreatePasses;
    }

    @NotNull
    public String toString() {
        return "MmdpGuestEligibilityInformation(hasDigitalPasses=" + this.hasDigitalPasses + ", isEligibleToCreatePasses=" + this.isEligibleToCreatePasses + ")";
    }
}
