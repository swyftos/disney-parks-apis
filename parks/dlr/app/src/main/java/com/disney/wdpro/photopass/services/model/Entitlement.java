package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J_\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006("}, d2 = {"Lcom/disney/wdpro/photopass/services/model/Entitlement;", "Ljava/io/Serializable;", "entitlementId", "", "entitlementType", "purchaseDateTime", "Ljava/util/Date;", "captureDate", "startDateTime", "endDateTime", "guestTypeOnEntitlement", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;)V", "getEntitlementId", "()Ljava/lang/String;", "getEntitlementType", "getPurchaseDateTime", "()Ljava/util/Date;", "getCaptureDate", "getStartDateTime", "getEndDateTime", "getGuestTypeOnEntitlement", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class Entitlement implements Serializable {

    @Nullable
    private final Date captureDate;

    @Nullable
    private final Date endDateTime;

    @NotNull
    private final String entitlementId;

    @NotNull
    private final String entitlementType;

    @NotNull
    private final String guestTypeOnEntitlement;

    @NotNull
    private final Date purchaseDateTime;

    @Nullable
    private final Date startDateTime;

    @NotNull
    private final String status;

    public Entitlement(@NotNull String str, @NotNull String str2, @NotNull Date date, @Nullable Date date2, @Nullable Date date3, @Nullable Date date4, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "entitlementId");
        Intrinsics.checkNotNullParameter(str2, "entitlementType");
        Intrinsics.checkNotNullParameter(date, "purchaseDateTime");
        Intrinsics.checkNotNullParameter(str3, "guestTypeOnEntitlement");
        Intrinsics.checkNotNullParameter(str4, "status");
        this.entitlementId = str;
        this.entitlementType = str2;
        this.purchaseDateTime = date;
        this.captureDate = date2;
        this.startDateTime = date3;
        this.endDateTime = date4;
        this.guestTypeOnEntitlement = str3;
        this.status = str4;
    }

    public static /* synthetic */ Entitlement copy$default(Entitlement entitlement, String str, String str2, Date date, Date date2, Date date3, Date date4, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = entitlement.entitlementId;
        }
        if ((i & 2) != 0) {
            str2 = entitlement.entitlementType;
        }
        if ((i & 4) != 0) {
            date = entitlement.purchaseDateTime;
        }
        if ((i & 8) != 0) {
            date2 = entitlement.captureDate;
        }
        if ((i & 16) != 0) {
            date3 = entitlement.startDateTime;
        }
        if ((i & 32) != 0) {
            date4 = entitlement.endDateTime;
        }
        if ((i & 64) != 0) {
            str3 = entitlement.guestTypeOnEntitlement;
        }
        if ((i & 128) != 0) {
            str4 = entitlement.status;
        }
        String str5 = str3;
        String str6 = str4;
        Date date5 = date3;
        Date date6 = date4;
        return entitlement.copy(str, str2, date, date2, date5, date6, str5, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntitlementType() {
        return this.entitlementType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getPurchaseDateTime() {
        return this.purchaseDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getCaptureDate() {
        return this.captureDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Date getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGuestTypeOnEntitlement() {
        return this.guestTypeOnEntitlement;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final Entitlement copy(@NotNull String entitlementId, @NotNull String entitlementType, @NotNull Date purchaseDateTime, @Nullable Date captureDate, @Nullable Date startDateTime, @Nullable Date endDateTime, @NotNull String guestTypeOnEntitlement, @NotNull String status) {
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
        Intrinsics.checkNotNullParameter(purchaseDateTime, "purchaseDateTime");
        Intrinsics.checkNotNullParameter(guestTypeOnEntitlement, "guestTypeOnEntitlement");
        Intrinsics.checkNotNullParameter(status, "status");
        return new Entitlement(entitlementId, entitlementType, purchaseDateTime, captureDate, startDateTime, endDateTime, guestTypeOnEntitlement, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Entitlement)) {
            return false;
        }
        Entitlement entitlement = (Entitlement) other;
        return Intrinsics.areEqual(this.entitlementId, entitlement.entitlementId) && Intrinsics.areEqual(this.entitlementType, entitlement.entitlementType) && Intrinsics.areEqual(this.purchaseDateTime, entitlement.purchaseDateTime) && Intrinsics.areEqual(this.captureDate, entitlement.captureDate) && Intrinsics.areEqual(this.startDateTime, entitlement.startDateTime) && Intrinsics.areEqual(this.endDateTime, entitlement.endDateTime) && Intrinsics.areEqual(this.guestTypeOnEntitlement, entitlement.guestTypeOnEntitlement) && Intrinsics.areEqual(this.status, entitlement.status);
    }

    @Nullable
    public final Date getCaptureDate() {
        return this.captureDate;
    }

    @Nullable
    public final Date getEndDateTime() {
        return this.endDateTime;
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
    public final String getGuestTypeOnEntitlement() {
        return this.guestTypeOnEntitlement;
    }

    @NotNull
    public final Date getPurchaseDateTime() {
        return this.purchaseDateTime;
    }

    @Nullable
    public final Date getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((this.entitlementId.hashCode() * 31) + this.entitlementType.hashCode()) * 31) + this.purchaseDateTime.hashCode()) * 31;
        Date date = this.captureDate;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.startDateTime;
        int iHashCode3 = (iHashCode2 + (date2 == null ? 0 : date2.hashCode())) * 31;
        Date date3 = this.endDateTime;
        return ((((iHashCode3 + (date3 != null ? date3.hashCode() : 0)) * 31) + this.guestTypeOnEntitlement.hashCode()) * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "Entitlement(entitlementId=" + this.entitlementId + ", entitlementType=" + this.entitlementType + ", purchaseDateTime=" + this.purchaseDateTime + ", captureDate=" + this.captureDate + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", guestTypeOnEntitlement=" + this.guestTypeOnEntitlement + ", status=" + this.status + ")";
    }
}
