package com.disney.wdpro.mmdp.data.dynamic_data.config;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0002\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpPreCachingEligibility;", "", "isEnabled", "", "ttlInSeconds", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTtlInSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "(Ljava/lang/Boolean;Ljava/lang/Long;)Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpPreCachingEligibility;", "equals", "other", "hashCode", "", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpPreCachingEligibility {

    @Nullable
    private final Boolean isEnabled;

    @Nullable
    private final Long ttlInSeconds;

    public MmdpPreCachingEligibility(@Nullable Boolean bool, @Nullable Long l) {
        this.isEnabled = bool;
        this.ttlInSeconds = l;
    }

    public static /* synthetic */ MmdpPreCachingEligibility copy$default(MmdpPreCachingEligibility mmdpPreCachingEligibility, Boolean bool, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = mmdpPreCachingEligibility.isEnabled;
        }
        if ((i & 2) != 0) {
            l = mmdpPreCachingEligibility.ttlInSeconds;
        }
        return mmdpPreCachingEligibility.copy(bool, l);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsEnabled() {
        return this.isEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getTtlInSeconds() {
        return this.ttlInSeconds;
    }

    @NotNull
    public final MmdpPreCachingEligibility copy(@Nullable Boolean isEnabled, @Nullable Long ttlInSeconds) {
        return new MmdpPreCachingEligibility(isEnabled, ttlInSeconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpPreCachingEligibility)) {
            return false;
        }
        MmdpPreCachingEligibility mmdpPreCachingEligibility = (MmdpPreCachingEligibility) other;
        return Intrinsics.areEqual(this.isEnabled, mmdpPreCachingEligibility.isEnabled) && Intrinsics.areEqual(this.ttlInSeconds, mmdpPreCachingEligibility.ttlInSeconds);
    }

    @Nullable
    public final Long getTtlInSeconds() {
        return this.ttlInSeconds;
    }

    public int hashCode() {
        Boolean bool = this.isEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.ttlInSeconds;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    @Nullable
    public final Boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        return "MmdpPreCachingEligibility(isEnabled=" + this.isEnabled + ", ttlInSeconds=" + this.ttlInSeconds + ")";
    }
}
