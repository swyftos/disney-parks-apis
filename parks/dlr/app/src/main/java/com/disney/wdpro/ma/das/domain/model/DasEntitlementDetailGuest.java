package com.disney.wdpro.ma.das.domain.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jp\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0017R\u0015\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\r\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetailGuest;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "displayedText", "avatar", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "canCancel", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestEntitlementId", "admissionType", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "isPrimary", "isGWD", "guestType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/images/MAImageAssetType;ZLjava/lang/String;Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;ZLjava/lang/Boolean;Ljava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "getDisplayedText", "getAvatar", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "getCanCancel", "()Z", "getGuestEntitlementId", "getAdmissionType", "()Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGuestType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/images/MAImageAssetType;ZLjava/lang/String;Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;ZLjava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetailGuest;", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasEntitlementDetailGuest {

    @Nullable
    private final DasGuestModel.AdmissionType admissionType;

    @NotNull
    private final MAImageAssetType avatar;
    private final boolean canCancel;

    @NotNull
    private final String displayedText;

    @Nullable
    private final String guestEntitlementId;

    @NotNull
    private final String guestId;

    @Nullable
    private final String guestType;

    @Nullable
    private final Boolean isGWD;
    private final boolean isPrimary;

    public DasEntitlementDetailGuest(@NotNull String str, @NotNull String str2, @NotNull MAImageAssetType mAImageAssetType, boolean z, @Nullable String str3, @Nullable DasGuestModel.AdmissionType admissionType, boolean z2, @Nullable Boolean bool, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(str2, "displayedText");
        Intrinsics.checkNotNullParameter(mAImageAssetType, "avatar");
        this.guestId = str;
        this.displayedText = str2;
        this.avatar = mAImageAssetType;
        this.canCancel = z;
        this.guestEntitlementId = str3;
        this.admissionType = admissionType;
        this.isPrimary = z2;
        this.isGWD = bool;
        this.guestType = str4;
    }

    public static /* synthetic */ DasEntitlementDetailGuest copy$default(DasEntitlementDetailGuest dasEntitlementDetailGuest, String str, String str2, MAImageAssetType mAImageAssetType, boolean z, String str3, DasGuestModel.AdmissionType admissionType, boolean z2, Boolean bool, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasEntitlementDetailGuest.guestId;
        }
        if ((i & 2) != 0) {
            str2 = dasEntitlementDetailGuest.displayedText;
        }
        if ((i & 4) != 0) {
            mAImageAssetType = dasEntitlementDetailGuest.avatar;
        }
        if ((i & 8) != 0) {
            z = dasEntitlementDetailGuest.canCancel;
        }
        if ((i & 16) != 0) {
            str3 = dasEntitlementDetailGuest.guestEntitlementId;
        }
        if ((i & 32) != 0) {
            admissionType = dasEntitlementDetailGuest.admissionType;
        }
        if ((i & 64) != 0) {
            z2 = dasEntitlementDetailGuest.isPrimary;
        }
        if ((i & Barcode.ITF) != 0) {
            bool = dasEntitlementDetailGuest.isGWD;
        }
        if ((i & Barcode.QR_CODE) != 0) {
            str4 = dasEntitlementDetailGuest.guestType;
        }
        Boolean bool2 = bool;
        String str5 = str4;
        DasGuestModel.AdmissionType admissionType2 = admissionType;
        boolean z3 = z2;
        String str6 = str3;
        MAImageAssetType mAImageAssetType2 = mAImageAssetType;
        return dasEntitlementDetailGuest.copy(str, str2, mAImageAssetType2, z, str6, admissionType2, z3, bool2, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayedText() {
        return this.displayedText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAImageAssetType getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCanCancel() {
        return this.canCancel;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGuestEntitlementId() {
        return this.guestEntitlementId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DasGuestModel.AdmissionType getAdmissionType() {
        return this.admissionType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsPrimary() {
        return this.isPrimary;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsGWD() {
        return this.isGWD;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getGuestType() {
        return this.guestType;
    }

    @NotNull
    public final DasEntitlementDetailGuest copy(@NotNull String guestId, @NotNull String displayedText, @NotNull MAImageAssetType avatar, boolean canCancel, @Nullable String guestEntitlementId, @Nullable DasGuestModel.AdmissionType admissionType, boolean isPrimary, @Nullable Boolean isGWD, @Nullable String guestType) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        return new DasEntitlementDetailGuest(guestId, displayedText, avatar, canCancel, guestEntitlementId, admissionType, isPrimary, isGWD, guestType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasEntitlementDetailGuest)) {
            return false;
        }
        DasEntitlementDetailGuest dasEntitlementDetailGuest = (DasEntitlementDetailGuest) other;
        return Intrinsics.areEqual(this.guestId, dasEntitlementDetailGuest.guestId) && Intrinsics.areEqual(this.displayedText, dasEntitlementDetailGuest.displayedText) && Intrinsics.areEqual(this.avatar, dasEntitlementDetailGuest.avatar) && this.canCancel == dasEntitlementDetailGuest.canCancel && Intrinsics.areEqual(this.guestEntitlementId, dasEntitlementDetailGuest.guestEntitlementId) && this.admissionType == dasEntitlementDetailGuest.admissionType && this.isPrimary == dasEntitlementDetailGuest.isPrimary && Intrinsics.areEqual(this.isGWD, dasEntitlementDetailGuest.isGWD) && Intrinsics.areEqual(this.guestType, dasEntitlementDetailGuest.guestType);
    }

    @Nullable
    public final DasGuestModel.AdmissionType getAdmissionType() {
        return this.admissionType;
    }

    @NotNull
    public final MAImageAssetType getAvatar() {
        return this.avatar;
    }

    public final boolean getCanCancel() {
        return this.canCancel;
    }

    @NotNull
    public final String getDisplayedText() {
        return this.displayedText;
    }

    @Nullable
    public final String getGuestEntitlementId() {
        return this.guestEntitlementId;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    public final String getGuestType() {
        return this.guestType;
    }

    public int hashCode() {
        int iHashCode = ((((((this.guestId.hashCode() * 31) + this.displayedText.hashCode()) * 31) + this.avatar.hashCode()) * 31) + Boolean.hashCode(this.canCancel)) * 31;
        String str = this.guestEntitlementId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        DasGuestModel.AdmissionType admissionType = this.admissionType;
        int iHashCode3 = (((iHashCode2 + (admissionType == null ? 0 : admissionType.hashCode())) * 31) + Boolean.hashCode(this.isPrimary)) * 31;
        Boolean bool = this.isGWD;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.guestType;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @Nullable
    public final Boolean isGWD() {
        return this.isGWD;
    }

    public final boolean isPrimary() {
        return this.isPrimary;
    }

    @NotNull
    public String toString() {
        return "DasEntitlementDetailGuest(guestId=" + this.guestId + ", displayedText=" + this.displayedText + ", avatar=" + this.avatar + ", canCancel=" + this.canCancel + ", guestEntitlementId=" + this.guestEntitlementId + ", admissionType=" + this.admissionType + ", isPrimary=" + this.isPrimary + ", isGWD=" + this.isGWD + ", guestType=" + this.guestType + ")";
    }

    public /* synthetic */ DasEntitlementDetailGuest(String str, String str2, MAImageAssetType mAImageAssetType, boolean z, String str3, DasGuestModel.AdmissionType admissionType, boolean z2, Boolean bool, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, mAImageAssetType, z, (i & 16) != 0 ? null : str3, admissionType, (i & 64) != 0 ? false : z2, (i & Barcode.ITF) != 0 ? null : bool, (i & Barcode.QR_CODE) != 0 ? null : str4);
    }
}
