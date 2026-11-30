package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ:\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0005\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0007\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensRestrictionInfo;", "", "idLen", "", "iconUri", "isGeoLocated", "", "isBiometric", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getIdLen", "()Ljava/lang/String;", "getIconUri", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensRestrictionInfo;", "equals", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ARPlusLensRestrictionInfo {
    public static final int $stable = 0;

    @NotNull
    private final String iconUri;

    @NotNull
    private final String idLen;

    @Nullable
    private final Boolean isBiometric;

    @Nullable
    private final Boolean isGeoLocated;

    public ARPlusLensRestrictionInfo(@NotNull String str, @NotNull String str2, @Nullable Boolean bool, @Nullable Boolean bool2) {
        Intrinsics.checkNotNullParameter(str, "idLen");
        Intrinsics.checkNotNullParameter(str2, "iconUri");
        this.idLen = str;
        this.iconUri = str2;
        this.isGeoLocated = bool;
        this.isBiometric = bool2;
    }

    public static /* synthetic */ ARPlusLensRestrictionInfo copy$default(ARPlusLensRestrictionInfo aRPlusLensRestrictionInfo, String str, String str2, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aRPlusLensRestrictionInfo.idLen;
        }
        if ((i & 2) != 0) {
            str2 = aRPlusLensRestrictionInfo.iconUri;
        }
        if ((i & 4) != 0) {
            bool = aRPlusLensRestrictionInfo.isGeoLocated;
        }
        if ((i & 8) != 0) {
            bool2 = aRPlusLensRestrictionInfo.isBiometric;
        }
        return aRPlusLensRestrictionInfo.copy(str, str2, bool, bool2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdLen() {
        return this.idLen;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIconUri() {
        return this.iconUri;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsGeoLocated() {
        return this.isGeoLocated;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsBiometric() {
        return this.isBiometric;
    }

    @NotNull
    public final ARPlusLensRestrictionInfo copy(@NotNull String idLen, @NotNull String iconUri, @Nullable Boolean isGeoLocated, @Nullable Boolean isBiometric) {
        Intrinsics.checkNotNullParameter(idLen, "idLen");
        Intrinsics.checkNotNullParameter(iconUri, "iconUri");
        return new ARPlusLensRestrictionInfo(idLen, iconUri, isGeoLocated, isBiometric);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ARPlusLensRestrictionInfo)) {
            return false;
        }
        ARPlusLensRestrictionInfo aRPlusLensRestrictionInfo = (ARPlusLensRestrictionInfo) other;
        return Intrinsics.areEqual(this.idLen, aRPlusLensRestrictionInfo.idLen) && Intrinsics.areEqual(this.iconUri, aRPlusLensRestrictionInfo.iconUri) && Intrinsics.areEqual(this.isGeoLocated, aRPlusLensRestrictionInfo.isGeoLocated) && Intrinsics.areEqual(this.isBiometric, aRPlusLensRestrictionInfo.isBiometric);
    }

    @NotNull
    public final String getIconUri() {
        return this.iconUri;
    }

    @NotNull
    public final String getIdLen() {
        return this.idLen;
    }

    public int hashCode() {
        int iHashCode = ((this.idLen.hashCode() * 31) + this.iconUri.hashCode()) * 31;
        Boolean bool = this.isGeoLocated;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isBiometric;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @Nullable
    public final Boolean isBiometric() {
        return this.isBiometric;
    }

    @Nullable
    public final Boolean isGeoLocated() {
        return this.isGeoLocated;
    }

    @NotNull
    public String toString() {
        return "ARPlusLensRestrictionInfo(idLen=" + this.idLen + ", iconUri=" + this.iconUri + ", isGeoLocated=" + this.isGeoLocated + ", isBiometric=" + this.isBiometric + ")";
    }
}
