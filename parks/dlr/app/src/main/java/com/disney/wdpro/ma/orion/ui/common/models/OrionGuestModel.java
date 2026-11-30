package com.disney.wdpro.ma.orion.ui.common.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00015BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0000J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003J_\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0006\u0010)\u001a\u00020*J\u0013\u0010+\u001a\u00020\u00032\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020*HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00066"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Landroid/os/Parcelable;", "isAccountHolder", "", "guestId", "", "guestImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedText", "isCastIssuedPass", "conflictType", "Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;", "admissionType", "Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "ineligibleReason", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel$PartyIneligibleReasonInfo;", "<init>", "(ZLjava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel$PartyIneligibleReasonInfo;)V", "()Z", "getGuestId", "()Ljava/lang/String;", "getGuestImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDisplayedText", "getConflictType", "()Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;", "getAdmissionType", "()Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "getIneligibleReason", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel$PartyIneligibleReasonInfo;", "hasTheSameIdAs", "model", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "PartyIneligibleReasonInfo", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGuestModel implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionGuestModel> CREATOR = new Creator();

    @Nullable
    private final OrionAdmissionType admissionType;

    @Nullable
    private final OrionConflictType conflictType;

    @NotNull
    private final String displayedText;

    @NotNull
    private final String guestId;

    @NotNull
    private final MAAssetType guestImage;

    @Nullable
    private final PartyIneligibleReasonInfo ineligibleReason;
    private final boolean isAccountHolder;
    private final boolean isCastIssuedPass;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionGuestModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGuestModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z2 = true;
                z = true;
            } else {
                z = true;
            }
            String string = parcel.readString();
            MAAssetType parcelable = parcel.readParcelable(OrionGuestModel.class.getClassLoader());
            boolean z3 = z;
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                z3 = false;
            }
            return new OrionGuestModel(z2, string, parcelable, string2, z3, parcel.readInt() == 0 ? null : OrionConflictType.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OrionAdmissionType.valueOf(parcel.readString()), parcel.readInt() != 0 ? PartyIneligibleReasonInfo.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGuestModel[] newArray(int i) {
            return new OrionGuestModel[i];
        }
    }

    public OrionGuestModel(boolean z, @NotNull String str, @NotNull MAAssetType mAAssetType, @NotNull String str2, boolean z2, @Nullable OrionConflictType orionConflictType, @Nullable OrionAdmissionType orionAdmissionType, @Nullable PartyIneligibleReasonInfo partyIneligibleReasonInfo) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(mAAssetType, "guestImage");
        Intrinsics.checkNotNullParameter(str2, "displayedText");
        this.isAccountHolder = z;
        this.guestId = str;
        this.guestImage = mAAssetType;
        this.displayedText = str2;
        this.isCastIssuedPass = z2;
        this.conflictType = orionConflictType;
        this.admissionType = orionAdmissionType;
        this.ineligibleReason = partyIneligibleReasonInfo;
    }

    public static /* synthetic */ OrionGuestModel copy$default(OrionGuestModel orionGuestModel, boolean z, String str, MAAssetType mAAssetType, String str2, boolean z2, OrionConflictType orionConflictType, OrionAdmissionType orionAdmissionType, PartyIneligibleReasonInfo partyIneligibleReasonInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orionGuestModel.isAccountHolder;
        }
        if ((i & 2) != 0) {
            str = orionGuestModel.guestId;
        }
        if ((i & 4) != 0) {
            mAAssetType = orionGuestModel.guestImage;
        }
        if ((i & 8) != 0) {
            str2 = orionGuestModel.displayedText;
        }
        if ((i & 16) != 0) {
            z2 = orionGuestModel.isCastIssuedPass;
        }
        if ((i & 32) != 0) {
            orionConflictType = orionGuestModel.conflictType;
        }
        if ((i & 64) != 0) {
            orionAdmissionType = orionGuestModel.admissionType;
        }
        if ((i & 128) != 0) {
            partyIneligibleReasonInfo = orionGuestModel.ineligibleReason;
        }
        OrionAdmissionType orionAdmissionType2 = orionAdmissionType;
        PartyIneligibleReasonInfo partyIneligibleReasonInfo2 = partyIneligibleReasonInfo;
        boolean z3 = z2;
        OrionConflictType orionConflictType2 = orionConflictType;
        return orionGuestModel.copy(z, str, mAAssetType, str2, z3, orionConflictType2, orionAdmissionType2, partyIneligibleReasonInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsAccountHolder() {
        return this.isAccountHolder;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAAssetType getGuestImage() {
        return this.guestImage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayedText() {
        return this.displayedText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsCastIssuedPass() {
        return this.isCastIssuedPass;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionConflictType getConflictType() {
        return this.conflictType;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionAdmissionType getAdmissionType() {
        return this.admissionType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PartyIneligibleReasonInfo getIneligibleReason() {
        return this.ineligibleReason;
    }

    @NotNull
    public final OrionGuestModel copy(boolean isAccountHolder, @NotNull String guestId, @NotNull MAAssetType guestImage, @NotNull String displayedText, boolean isCastIssuedPass, @Nullable OrionConflictType conflictType, @Nullable OrionAdmissionType admissionType, @Nullable PartyIneligibleReasonInfo ineligibleReason) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestImage, "guestImage");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        return new OrionGuestModel(isAccountHolder, guestId, guestImage, displayedText, isCastIssuedPass, conflictType, admissionType, ineligibleReason);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGuestModel)) {
            return false;
        }
        OrionGuestModel orionGuestModel = (OrionGuestModel) other;
        return this.isAccountHolder == orionGuestModel.isAccountHolder && Intrinsics.areEqual(this.guestId, orionGuestModel.guestId) && Intrinsics.areEqual(this.guestImage, orionGuestModel.guestImage) && Intrinsics.areEqual(this.displayedText, orionGuestModel.displayedText) && this.isCastIssuedPass == orionGuestModel.isCastIssuedPass && Intrinsics.areEqual(this.conflictType, orionGuestModel.conflictType) && this.admissionType == orionGuestModel.admissionType && Intrinsics.areEqual(this.ineligibleReason, orionGuestModel.ineligibleReason);
    }

    @Nullable
    public final OrionAdmissionType getAdmissionType() {
        return this.admissionType;
    }

    @Nullable
    public final OrionConflictType getConflictType() {
        return this.conflictType;
    }

    @NotNull
    public final String getDisplayedText() {
        return this.displayedText;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public final MAAssetType getGuestImage() {
        return this.guestImage;
    }

    @Nullable
    public final PartyIneligibleReasonInfo getIneligibleReason() {
        return this.ineligibleReason;
    }

    public final boolean hasTheSameIdAs(@NotNull OrionGuestModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return Intrinsics.areEqual(this.guestId, model.guestId);
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.isAccountHolder) * 31) + this.guestId.hashCode()) * 31) + this.guestImage.hashCode()) * 31) + this.displayedText.hashCode()) * 31) + Boolean.hashCode(this.isCastIssuedPass)) * 31;
        OrionConflictType orionConflictType = this.conflictType;
        int iHashCode2 = (iHashCode + (orionConflictType == null ? 0 : orionConflictType.hashCode())) * 31;
        OrionAdmissionType orionAdmissionType = this.admissionType;
        int iHashCode3 = (iHashCode2 + (orionAdmissionType == null ? 0 : orionAdmissionType.hashCode())) * 31;
        PartyIneligibleReasonInfo partyIneligibleReasonInfo = this.ineligibleReason;
        return iHashCode3 + (partyIneligibleReasonInfo != null ? partyIneligibleReasonInfo.hashCode() : 0);
    }

    public final boolean isAccountHolder() {
        return this.isAccountHolder;
    }

    public final boolean isCastIssuedPass() {
        return this.isCastIssuedPass;
    }

    @NotNull
    public String toString() {
        return "OrionGuestModel(isAccountHolder=" + this.isAccountHolder + ", guestId=" + this.guestId + ", guestImage=" + this.guestImage + ", displayedText=" + this.displayedText + ", isCastIssuedPass=" + this.isCastIssuedPass + ", conflictType=" + this.conflictType + ", admissionType=" + this.admissionType + ", ineligibleReason=" + this.ineligibleReason + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isAccountHolder ? 1 : 0);
        dest.writeString(this.guestId);
        dest.writeParcelable(this.guestImage, flags);
        dest.writeString(this.displayedText);
        dest.writeInt(this.isCastIssuedPass ? 1 : 0);
        OrionConflictType orionConflictType = this.conflictType;
        if (orionConflictType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orionConflictType.writeToParcel(dest, flags);
        }
        OrionAdmissionType orionAdmissionType = this.admissionType;
        if (orionAdmissionType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(orionAdmissionType.name());
        }
        PartyIneligibleReasonInfo partyIneligibleReasonInfo = this.ineligibleReason;
        if (partyIneligibleReasonInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            partyIneligibleReasonInfo.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel$PartyIneligibleReasonInfo;", "Landroid/os/Parcelable;", "reason", "", "additionalReason", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getAdditionalReason", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PartyIneligibleReasonInfo implements Parcelable {
        public static final int $stable = 0;

        @NotNull
        public static final Parcelable.Creator<PartyIneligibleReasonInfo> CREATOR = new Creator();

        @Nullable
        private final String additionalReason;

        @NotNull
        private final String reason;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PartyIneligibleReasonInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartyIneligibleReasonInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PartyIneligibleReasonInfo(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartyIneligibleReasonInfo[] newArray(int i) {
                return new PartyIneligibleReasonInfo[i];
            }
        }

        public PartyIneligibleReasonInfo(@NotNull String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(str, "reason");
            this.reason = str;
            this.additionalReason = str2;
        }

        public static /* synthetic */ PartyIneligibleReasonInfo copy$default(PartyIneligibleReasonInfo partyIneligibleReasonInfo, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = partyIneligibleReasonInfo.reason;
            }
            if ((i & 2) != 0) {
                str2 = partyIneligibleReasonInfo.additionalReason;
            }
            return partyIneligibleReasonInfo.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAdditionalReason() {
            return this.additionalReason;
        }

        @NotNull
        public final PartyIneligibleReasonInfo copy(@NotNull String reason, @Nullable String additionalReason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new PartyIneligibleReasonInfo(reason, additionalReason);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartyIneligibleReasonInfo)) {
                return false;
            }
            PartyIneligibleReasonInfo partyIneligibleReasonInfo = (PartyIneligibleReasonInfo) other;
            return Intrinsics.areEqual(this.reason, partyIneligibleReasonInfo.reason) && Intrinsics.areEqual(this.additionalReason, partyIneligibleReasonInfo.additionalReason);
        }

        @Nullable
        public final String getAdditionalReason() {
            return this.additionalReason;
        }

        @NotNull
        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            int iHashCode = this.reason.hashCode() * 31;
            String str = this.additionalReason;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "PartyIneligibleReasonInfo(reason=" + this.reason + ", additionalReason=" + this.additionalReason + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.reason);
            dest.writeString(this.additionalReason);
        }

        public /* synthetic */ PartyIneligibleReasonInfo(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2);
        }
    }

    public /* synthetic */ OrionGuestModel(boolean z, String str, MAAssetType mAAssetType, String str2, boolean z2, OrionConflictType orionConflictType, OrionAdmissionType orionAdmissionType, PartyIneligibleReasonInfo partyIneligibleReasonInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, mAAssetType, str2, z2, orionConflictType, (i & 64) != 0 ? null : orionAdmissionType, (i & 128) != 0 ? null : partyIneligibleReasonInfo);
    }
}
