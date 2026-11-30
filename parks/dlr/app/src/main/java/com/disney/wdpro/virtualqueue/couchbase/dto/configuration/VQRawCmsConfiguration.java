package com.disney.wdpro.virtualqueue.couchbase.dto.configuration;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQRawCmsConfiguration;", "", "minAppVersionForTripsFeature", "", "<init>", "(Ljava/lang/String;)V", "getMinAppVersionForTripsFeature", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VQRawCmsConfiguration {
    public static final int $stable = 0;

    @Nullable
    private final String minAppVersionForTripsFeature;

    public VQRawCmsConfiguration(@Nullable String str) {
        this.minAppVersionForTripsFeature = str;
    }

    public static /* synthetic */ VQRawCmsConfiguration copy$default(VQRawCmsConfiguration vQRawCmsConfiguration, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vQRawCmsConfiguration.minAppVersionForTripsFeature;
        }
        return vQRawCmsConfiguration.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMinAppVersionForTripsFeature() {
        return this.minAppVersionForTripsFeature;
    }

    @NotNull
    public final VQRawCmsConfiguration copy(@Nullable String minAppVersionForTripsFeature) {
        return new VQRawCmsConfiguration(minAppVersionForTripsFeature);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VQRawCmsConfiguration) && Intrinsics.areEqual(this.minAppVersionForTripsFeature, ((VQRawCmsConfiguration) other).minAppVersionForTripsFeature);
    }

    @Nullable
    public final String getMinAppVersionForTripsFeature() {
        return this.minAppVersionForTripsFeature;
    }

    public int hashCode() {
        String str = this.minAppVersionForTripsFeature;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "VQRawCmsConfiguration(minAppVersionForTripsFeature=" + this.minAppVersionForTripsFeature + ")";
    }
}
