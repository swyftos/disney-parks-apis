package com.disney.wdpro.photopass.services.model.titus;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/TitusEntitlement;", "", "guestId", "", "entitlementType", "entitlementId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "getEntitlementType", "getEntitlementId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusEntitlement {

    @NotNull
    private final String entitlementId;

    @NotNull
    private final String entitlementType;

    @NotNull
    private final String guestId;

    public TitusEntitlement(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(str2, "entitlementType");
        Intrinsics.checkNotNullParameter(str3, "entitlementId");
        this.guestId = str;
        this.entitlementType = str2;
        this.entitlementId = str3;
    }

    public static /* synthetic */ TitusEntitlement copy$default(TitusEntitlement titusEntitlement, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titusEntitlement.guestId;
        }
        if ((i & 2) != 0) {
            str2 = titusEntitlement.entitlementType;
        }
        if ((i & 4) != 0) {
            str3 = titusEntitlement.entitlementId;
        }
        return titusEntitlement.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntitlementType() {
        return this.entitlementType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    public final TitusEntitlement copy(@NotNull String guestId, @NotNull String entitlementType, @NotNull String entitlementId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        return new TitusEntitlement(guestId, entitlementType, entitlementId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusEntitlement)) {
            return false;
        }
        TitusEntitlement titusEntitlement = (TitusEntitlement) other;
        return Intrinsics.areEqual(this.guestId, titusEntitlement.guestId) && Intrinsics.areEqual(this.entitlementType, titusEntitlement.entitlementType) && Intrinsics.areEqual(this.entitlementId, titusEntitlement.entitlementId);
    }

    @NotNull
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    public final String getEntitlementType() {
        return this.entitlementType;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    public int hashCode() {
        return (((this.guestId.hashCode() * 31) + this.entitlementType.hashCode()) * 31) + this.entitlementId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TitusEntitlement(guestId=" + this.guestId + ", entitlementType=" + this.entitlementType + ", entitlementId=" + this.entitlementId + ")";
    }
}
