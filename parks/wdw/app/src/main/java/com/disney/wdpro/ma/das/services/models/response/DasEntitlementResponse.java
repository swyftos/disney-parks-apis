package com.disney.wdpro.ma.das.services.models.response;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011JV\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0007\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/DasEntitlementResponse;", _UrlKt.FRAGMENT_ENCODE_SET, "entitlementId", _UrlKt.FRAGMENT_ENCODE_SET, "guestId", "guestType", "displayedName", "isGWD", _UrlKt.FRAGMENT_ENCODE_SET, "cancellable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getEntitlementId", "()Ljava/lang/String;", "getGuestId", "getGuestType", "getDisplayedName", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCancellable", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/das/services/models/response/DasEntitlementResponse;", "equals", "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasEntitlementResponse {

    @Nullable
    private final Boolean cancellable;

    @SerializedName("guestName")
    @Nullable
    private final String displayedName;

    @Nullable
    private final String entitlementId;

    @Nullable
    private final String guestId;

    @Nullable
    private final String guestType;

    @Nullable
    private final Boolean isGWD;

    public DasEntitlementResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this.entitlementId = str;
        this.guestId = str2;
        this.guestType = str3;
        this.displayedName = str4;
        this.isGWD = bool;
        this.cancellable = bool2;
    }

    public static /* synthetic */ DasEntitlementResponse copy$default(DasEntitlementResponse dasEntitlementResponse, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasEntitlementResponse.entitlementId;
        }
        if ((i & 2) != 0) {
            str2 = dasEntitlementResponse.guestId;
        }
        if ((i & 4) != 0) {
            str3 = dasEntitlementResponse.guestType;
        }
        if ((i & 8) != 0) {
            str4 = dasEntitlementResponse.displayedName;
        }
        if ((i & 16) != 0) {
            bool = dasEntitlementResponse.isGWD;
        }
        if ((i & 32) != 0) {
            bool2 = dasEntitlementResponse.cancellable;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        return dasEntitlementResponse.copy(str, str2, str3, str4, bool3, bool4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGuestType() {
        return this.guestType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayedName() {
        return this.displayedName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsGWD() {
        return this.isGWD;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getCancellable() {
        return this.cancellable;
    }

    @NotNull
    public final DasEntitlementResponse copy(@Nullable String entitlementId, @Nullable String guestId, @Nullable String guestType, @Nullable String displayedName, @Nullable Boolean isGWD, @Nullable Boolean cancellable) {
        return new DasEntitlementResponse(entitlementId, guestId, guestType, displayedName, isGWD, cancellable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasEntitlementResponse)) {
            return false;
        }
        DasEntitlementResponse dasEntitlementResponse = (DasEntitlementResponse) other;
        return Intrinsics.areEqual(this.entitlementId, dasEntitlementResponse.entitlementId) && Intrinsics.areEqual(this.guestId, dasEntitlementResponse.guestId) && Intrinsics.areEqual(this.guestType, dasEntitlementResponse.guestType) && Intrinsics.areEqual(this.displayedName, dasEntitlementResponse.displayedName) && Intrinsics.areEqual(this.isGWD, dasEntitlementResponse.isGWD) && Intrinsics.areEqual(this.cancellable, dasEntitlementResponse.cancellable);
    }

    @Nullable
    public final Boolean getCancellable() {
        return this.cancellable;
    }

    @Nullable
    public final String getDisplayedName() {
        return this.displayedName;
    }

    @Nullable
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @Nullable
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    public final String getGuestType() {
        return this.guestType;
    }

    public int hashCode() {
        String str = this.entitlementId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.guestId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.guestType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.displayedName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isGWD;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.cancellable;
        return iHashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @Nullable
    public final Boolean isGWD() {
        return this.isGWD;
    }

    @NotNull
    public String toString() {
        return "DasEntitlementResponse(entitlementId=" + this.entitlementId + ", guestId=" + this.guestId + ", guestType=" + this.guestType + ", displayedName=" + this.displayedName + ", isGWD=" + this.isGWD + ", cancellable=" + this.cancellable + ")";
    }
}
