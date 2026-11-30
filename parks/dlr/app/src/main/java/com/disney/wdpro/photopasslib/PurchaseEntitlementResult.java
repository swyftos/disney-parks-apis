package com.disney.wdpro.photopasslib;

import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/photopasslib/PurchaseEntitlementResult;", "", "activationStatus", "Lcom/disney/wdpro/photopasslib/PurchaseActivationStatus;", PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID, "", "<init>", "(Lcom/disney/wdpro/photopasslib/PurchaseActivationStatus;Ljava/lang/String;)V", "getActivationStatus", "()Lcom/disney/wdpro/photopasslib/PurchaseActivationStatus;", "getGuestMediaId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PurchaseEntitlementResult {
    public static final int $stable = 0;

    @NotNull
    private final PurchaseActivationStatus activationStatus;

    @NotNull
    private final String guestMediaId;

    public PurchaseEntitlementResult(@NotNull PurchaseActivationStatus purchaseActivationStatus, @NotNull String str) {
        Intrinsics.checkNotNullParameter(purchaseActivationStatus, "activationStatus");
        Intrinsics.checkNotNullParameter(str, PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID);
        this.activationStatus = purchaseActivationStatus;
        this.guestMediaId = str;
    }

    public static /* synthetic */ PurchaseEntitlementResult copy$default(PurchaseEntitlementResult purchaseEntitlementResult, PurchaseActivationStatus purchaseActivationStatus, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            purchaseActivationStatus = purchaseEntitlementResult.activationStatus;
        }
        if ((i & 2) != 0) {
            str = purchaseEntitlementResult.guestMediaId;
        }
        return purchaseEntitlementResult.copy(purchaseActivationStatus, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PurchaseActivationStatus getActivationStatus() {
        return this.activationStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestMediaId() {
        return this.guestMediaId;
    }

    @NotNull
    public final PurchaseEntitlementResult copy(@NotNull PurchaseActivationStatus activationStatus, @NotNull String guestMediaId) {
        Intrinsics.checkNotNullParameter(activationStatus, "activationStatus");
        Intrinsics.checkNotNullParameter(guestMediaId, PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID);
        return new PurchaseEntitlementResult(activationStatus, guestMediaId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseEntitlementResult)) {
            return false;
        }
        PurchaseEntitlementResult purchaseEntitlementResult = (PurchaseEntitlementResult) other;
        return this.activationStatus == purchaseEntitlementResult.activationStatus && Intrinsics.areEqual(this.guestMediaId, purchaseEntitlementResult.guestMediaId);
    }

    @NotNull
    public final PurchaseActivationStatus getActivationStatus() {
        return this.activationStatus;
    }

    @NotNull
    public final String getGuestMediaId() {
        return this.guestMediaId;
    }

    public int hashCode() {
        return (this.activationStatus.hashCode() * 31) + this.guestMediaId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PurchaseEntitlementResult(activationStatus=" + this.activationStatus + ", guestMediaId=" + this.guestMediaId + ")";
    }
}
