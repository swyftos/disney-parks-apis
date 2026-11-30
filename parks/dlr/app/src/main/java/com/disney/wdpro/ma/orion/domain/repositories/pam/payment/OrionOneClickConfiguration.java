package com.disney.wdpro.ma.orion.domain.repositories.pam.payment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/OrionOneClickConfiguration;", "", "enabled", "", "minAppVersion", "", "<init>", "(ZLjava/lang/String;)V", "getEnabled", "()Z", "getMinAppVersion", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionOneClickConfiguration {
    private final boolean enabled;

    @Nullable
    private final String minAppVersion;

    public OrionOneClickConfiguration(boolean z, @Nullable String str) {
        this.enabled = z;
        this.minAppVersion = str;
    }

    public static /* synthetic */ OrionOneClickConfiguration copy$default(OrionOneClickConfiguration orionOneClickConfiguration, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orionOneClickConfiguration.enabled;
        }
        if ((i & 2) != 0) {
            str = orionOneClickConfiguration.minAppVersion;
        }
        return orionOneClickConfiguration.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @NotNull
    public final OrionOneClickConfiguration copy(boolean enabled, @Nullable String minAppVersion) {
        return new OrionOneClickConfiguration(enabled, minAppVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionOneClickConfiguration)) {
            return false;
        }
        OrionOneClickConfiguration orionOneClickConfiguration = (OrionOneClickConfiguration) other;
        return this.enabled == orionOneClickConfiguration.enabled && Intrinsics.areEqual(this.minAppVersion, orionOneClickConfiguration.minAppVersion);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        String str = this.minAppVersion;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionOneClickConfiguration(enabled=" + this.enabled + ", minAppVersion=" + this.minAppVersion + ")";
    }
}
