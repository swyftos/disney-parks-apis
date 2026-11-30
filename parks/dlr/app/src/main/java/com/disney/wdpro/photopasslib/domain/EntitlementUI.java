package com.disney.wdpro.photopasslib.domain;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.photopass.services.dto.CBEntitlementDTO;
import com.disney.wdpro.photopasslib.gallery.ui.model.DateParceler;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jk\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0006\u0010,\u001a\u00020-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020-HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001J\u0016\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00069"}, d2 = {"Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "Landroid/os/Parcelable;", "entitlementId", "", "entitlementType", "Lcom/disney/wdpro/photopasslib/domain/EntitlementType;", "purchaseDateTime", "Ljava/util/Date;", "captureDate", "startDateTime", "endDateTime", "guestTypeOnEntitlement", "status", "Lcom/disney/wdpro/photopasslib/domain/EntitlementStatus;", "cbActivationDocument", "Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/photopasslib/domain/EntitlementType;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Lcom/disney/wdpro/photopasslib/domain/EntitlementStatus;Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;)V", "getEntitlementId", "()Ljava/lang/String;", "getEntitlementType", "()Lcom/disney/wdpro/photopasslib/domain/EntitlementType;", "getPurchaseDateTime", "()Ljava/util/Date;", "getCaptureDate", "getStartDateTime", "getEndDateTime", "getGuestTypeOnEntitlement", "getStatus", "()Lcom/disney/wdpro/photopasslib/domain/EntitlementStatus;", "getCbActivationDocument", "()Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;", "setCbActivationDocument", "(Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EntitlementUI implements Parcelable {

    @Nullable
    private final Date captureDate;

    @Nullable
    private CBEntitlementDTO cbActivationDocument;

    @Nullable
    private final Date endDateTime;

    @NotNull
    private final String entitlementId;

    @NotNull
    private final EntitlementType entitlementType;

    @NotNull
    private final String guestTypeOnEntitlement;

    @NotNull
    private final Date purchaseDateTime;

    @Nullable
    private final Date startDateTime;

    @NotNull
    private final EntitlementStatus status;

    @NotNull
    public static final Parcelable.Creator<EntitlementUI> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<EntitlementUI> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EntitlementUI createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EntitlementUI(parcel.readString(), EntitlementType.valueOf(parcel.readString()), DateParceler.INSTANCE.create(parcel), (Date) parcel.readSerializable(), (Date) parcel.readSerializable(), (Date) parcel.readSerializable(), parcel.readString(), EntitlementStatus.valueOf(parcel.readString()), parcel.readParcelable(EntitlementUI.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EntitlementUI[] newArray(int i) {
            return new EntitlementUI[i];
        }
    }

    public EntitlementUI(@NotNull String str, @NotNull EntitlementType entitlementType, @NotNull Date date, @Nullable Date date2, @Nullable Date date3, @Nullable Date date4, @NotNull String str2, @NotNull EntitlementStatus entitlementStatus, @Nullable CBEntitlementDTO cBEntitlementDTO) {
        Intrinsics.checkNotNullParameter(str, "entitlementId");
        Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
        Intrinsics.checkNotNullParameter(date, "purchaseDateTime");
        Intrinsics.checkNotNullParameter(str2, "guestTypeOnEntitlement");
        Intrinsics.checkNotNullParameter(entitlementStatus, "status");
        this.entitlementId = str;
        this.entitlementType = entitlementType;
        this.purchaseDateTime = date;
        this.captureDate = date2;
        this.startDateTime = date3;
        this.endDateTime = date4;
        this.guestTypeOnEntitlement = str2;
        this.status = entitlementStatus;
        this.cbActivationDocument = cBEntitlementDTO;
    }

    public static /* synthetic */ EntitlementUI copy$default(EntitlementUI entitlementUI, String str, EntitlementType entitlementType, Date date, Date date2, Date date3, Date date4, String str2, EntitlementStatus entitlementStatus, CBEntitlementDTO cBEntitlementDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            str = entitlementUI.entitlementId;
        }
        if ((i & 2) != 0) {
            entitlementType = entitlementUI.entitlementType;
        }
        if ((i & 4) != 0) {
            date = entitlementUI.purchaseDateTime;
        }
        if ((i & 8) != 0) {
            date2 = entitlementUI.captureDate;
        }
        if ((i & 16) != 0) {
            date3 = entitlementUI.startDateTime;
        }
        if ((i & 32) != 0) {
            date4 = entitlementUI.endDateTime;
        }
        if ((i & 64) != 0) {
            str2 = entitlementUI.guestTypeOnEntitlement;
        }
        if ((i & 128) != 0) {
            entitlementStatus = entitlementUI.status;
        }
        if ((i & 256) != 0) {
            cBEntitlementDTO = entitlementUI.cbActivationDocument;
        }
        EntitlementStatus entitlementStatus2 = entitlementStatus;
        CBEntitlementDTO cBEntitlementDTO2 = cBEntitlementDTO;
        Date date5 = date4;
        String str3 = str2;
        Date date6 = date3;
        Date date7 = date;
        return entitlementUI.copy(str, entitlementType, date7, date2, date6, date5, str3, entitlementStatus2, cBEntitlementDTO2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EntitlementType getEntitlementType() {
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
    public final EntitlementStatus getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CBEntitlementDTO getCbActivationDocument() {
        return this.cbActivationDocument;
    }

    @NotNull
    public final EntitlementUI copy(@NotNull String entitlementId, @NotNull EntitlementType entitlementType, @NotNull Date purchaseDateTime, @Nullable Date captureDate, @Nullable Date startDateTime, @Nullable Date endDateTime, @NotNull String guestTypeOnEntitlement, @NotNull EntitlementStatus status, @Nullable CBEntitlementDTO cbActivationDocument) {
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
        Intrinsics.checkNotNullParameter(purchaseDateTime, "purchaseDateTime");
        Intrinsics.checkNotNullParameter(guestTypeOnEntitlement, "guestTypeOnEntitlement");
        Intrinsics.checkNotNullParameter(status, "status");
        return new EntitlementUI(entitlementId, entitlementType, purchaseDateTime, captureDate, startDateTime, endDateTime, guestTypeOnEntitlement, status, cbActivationDocument);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntitlementUI)) {
            return false;
        }
        EntitlementUI entitlementUI = (EntitlementUI) other;
        return Intrinsics.areEqual(this.entitlementId, entitlementUI.entitlementId) && this.entitlementType == entitlementUI.entitlementType && Intrinsics.areEqual(this.purchaseDateTime, entitlementUI.purchaseDateTime) && Intrinsics.areEqual(this.captureDate, entitlementUI.captureDate) && Intrinsics.areEqual(this.startDateTime, entitlementUI.startDateTime) && Intrinsics.areEqual(this.endDateTime, entitlementUI.endDateTime) && Intrinsics.areEqual(this.guestTypeOnEntitlement, entitlementUI.guestTypeOnEntitlement) && this.status == entitlementUI.status && Intrinsics.areEqual(this.cbActivationDocument, entitlementUI.cbActivationDocument);
    }

    @Nullable
    public final Date getCaptureDate() {
        return this.captureDate;
    }

    @Nullable
    public final CBEntitlementDTO getCbActivationDocument() {
        return this.cbActivationDocument;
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
    public final EntitlementType getEntitlementType() {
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
    public final EntitlementStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((this.entitlementId.hashCode() * 31) + this.entitlementType.hashCode()) * 31) + this.purchaseDateTime.hashCode()) * 31;
        Date date = this.captureDate;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.startDateTime;
        int iHashCode3 = (iHashCode2 + (date2 == null ? 0 : date2.hashCode())) * 31;
        Date date3 = this.endDateTime;
        int iHashCode4 = (((((iHashCode3 + (date3 == null ? 0 : date3.hashCode())) * 31) + this.guestTypeOnEntitlement.hashCode()) * 31) + this.status.hashCode()) * 31;
        CBEntitlementDTO cBEntitlementDTO = this.cbActivationDocument;
        return iHashCode4 + (cBEntitlementDTO != null ? cBEntitlementDTO.hashCode() : 0);
    }

    public final void setCbActivationDocument(@Nullable CBEntitlementDTO cBEntitlementDTO) {
        this.cbActivationDocument = cBEntitlementDTO;
    }

    @NotNull
    public String toString() {
        return "EntitlementUI(entitlementId=" + this.entitlementId + ", entitlementType=" + this.entitlementType + ", purchaseDateTime=" + this.purchaseDateTime + ", captureDate=" + this.captureDate + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", guestTypeOnEntitlement=" + this.guestTypeOnEntitlement + ", status=" + this.status + ", cbActivationDocument=" + this.cbActivationDocument + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.entitlementId);
        dest.writeString(this.entitlementType.name());
        DateParceler.INSTANCE.write(this.purchaseDateTime, dest, flags);
        dest.writeSerializable(this.captureDate);
        dest.writeSerializable(this.startDateTime);
        dest.writeSerializable(this.endDateTime);
        dest.writeString(this.guestTypeOnEntitlement);
        dest.writeString(this.status.name());
        dest.writeParcelable(this.cbActivationDocument, flags);
    }
}
