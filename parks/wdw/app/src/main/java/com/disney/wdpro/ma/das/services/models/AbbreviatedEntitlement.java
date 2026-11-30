package com.disney.wdpro.ma.das.services.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/AbbreviatedEntitlement;", _UrlKt.FRAGMENT_ENCODE_SET, "id", _UrlKt.FRAGMENT_ENCODE_SET, "guestId", "usageDetails", "Lcom/disney/wdpro/ma/das/services/models/UsageDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/services/models/UsageDetails;)V", "getId", "()Ljava/lang/String;", "getGuestId", "getUsageDetails", "()Lcom/disney/wdpro/ma/das/services/models/UsageDetails;", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AbbreviatedEntitlement {

    @NotNull
    private final String guestId;

    @NotNull
    private final String id;

    @NotNull
    private final UsageDetails usageDetails;

    public AbbreviatedEntitlement(@NotNull String str, @NotNull String str2, @NotNull UsageDetails usageDetails) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "guestId");
        Intrinsics.checkNotNullParameter(usageDetails, "usageDetails");
        this.id = str;
        this.guestId = str2;
        this.usageDetails = usageDetails;
    }

    public static /* synthetic */ AbbreviatedEntitlement copy$default(AbbreviatedEntitlement abbreviatedEntitlement, String str, String str2, UsageDetails usageDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            str = abbreviatedEntitlement.id;
        }
        if ((i & 2) != 0) {
            str2 = abbreviatedEntitlement.guestId;
        }
        if ((i & 4) != 0) {
            usageDetails = abbreviatedEntitlement.usageDetails;
        }
        return abbreviatedEntitlement.copy(str, str2, usageDetails);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UsageDetails getUsageDetails() {
        return this.usageDetails;
    }

    @NotNull
    public final AbbreviatedEntitlement copy(@NotNull String id, @NotNull String guestId, @NotNull UsageDetails usageDetails) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(usageDetails, "usageDetails");
        return new AbbreviatedEntitlement(id, guestId, usageDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbbreviatedEntitlement)) {
            return false;
        }
        AbbreviatedEntitlement abbreviatedEntitlement = (AbbreviatedEntitlement) other;
        return Intrinsics.areEqual(this.id, abbreviatedEntitlement.id) && Intrinsics.areEqual(this.guestId, abbreviatedEntitlement.guestId) && Intrinsics.areEqual(this.usageDetails, abbreviatedEntitlement.usageDetails);
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final UsageDetails getUsageDetails() {
        return this.usageDetails;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.guestId.hashCode()) * 31) + this.usageDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "AbbreviatedEntitlement(id=" + this.id + ", guestId=" + this.guestId + ", usageDetails=" + this.usageDetails + ")";
    }
}
