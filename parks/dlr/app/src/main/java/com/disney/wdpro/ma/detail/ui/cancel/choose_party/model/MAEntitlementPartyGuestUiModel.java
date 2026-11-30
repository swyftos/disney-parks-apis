package com.disney.wdpro.ma.detail.ui.cancel.choose_party.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.choose_party.sorting.MASortableGuest;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003JQ\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0006\u0010#\u001a\u00020$J\u0013\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020$HÖ\u0001J\t\u0010)\u001a\u00020\u0004HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020$R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\u0004X\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/model/MAEntitlementPartyGuestUiModel;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MASortableGuest;", "Landroid/os/Parcelable;", "guestId", "", "entitlementId", "avatar", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "displayedText", "isSelected", "", "isAccountHolder", "castGuestPassNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/images/MAImageAssetType;Ljava/lang/String;ZZLjava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "getEntitlementId", "getAvatar", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "getDisplayedText", "()Z", "getCastGuestPassNumber", "uniqueId", "getUniqueId$annotations", "()V", "getUniqueId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", MADetailCMSLabelInfo.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MAEntitlementPartyGuestUiModel implements MASortableGuest, Parcelable {

    @NotNull
    public static final Parcelable.Creator<MAEntitlementPartyGuestUiModel> CREATOR = new Creator();

    @NotNull
    private final MAImageAssetType avatar;

    @Nullable
    private final String castGuestPassNumber;

    @NotNull
    private final String displayedText;

    @NotNull
    private final String entitlementId;

    @NotNull
    private final String guestId;
    private final boolean isAccountHolder;
    private final boolean isSelected;

    @NotNull
    private final String uniqueId;

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MAEntitlementPartyGuestUiModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAEntitlementPartyGuestUiModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            MAImageAssetType parcelable = parcel.readParcelable(MAEntitlementPartyGuestUiModel.class.getClassLoader());
            String string3 = parcel.readString();
            boolean z = false;
            if (parcel.readInt() != 0) {
                z = true;
            }
            return new MAEntitlementPartyGuestUiModel(string, string2, parcelable, string3, z, parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAEntitlementPartyGuestUiModel[] newArray(int i) {
            return new MAEntitlementPartyGuestUiModel[i];
        }
    }

    public MAEntitlementPartyGuestUiModel(@NotNull String str, @NotNull String str2, @NotNull MAImageAssetType mAImageAssetType, @NotNull String str3, boolean z, boolean z2, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(str2, "entitlementId");
        Intrinsics.checkNotNullParameter(mAImageAssetType, "avatar");
        Intrinsics.checkNotNullParameter(str3, "displayedText");
        this.guestId = str;
        this.entitlementId = str2;
        this.avatar = mAImageAssetType;
        this.displayedText = str3;
        this.isSelected = z;
        this.isAccountHolder = z2;
        this.castGuestPassNumber = str4;
        this.uniqueId = str;
    }

    public static /* synthetic */ MAEntitlementPartyGuestUiModel copy$default(MAEntitlementPartyGuestUiModel mAEntitlementPartyGuestUiModel, String str, String str2, MAImageAssetType mAImageAssetType, String str3, boolean z, boolean z2, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAEntitlementPartyGuestUiModel.guestId;
        }
        if ((i & 2) != 0) {
            str2 = mAEntitlementPartyGuestUiModel.entitlementId;
        }
        if ((i & 4) != 0) {
            mAImageAssetType = mAEntitlementPartyGuestUiModel.avatar;
        }
        if ((i & 8) != 0) {
            str3 = mAEntitlementPartyGuestUiModel.displayedText;
        }
        if ((i & 16) != 0) {
            z = mAEntitlementPartyGuestUiModel.isSelected;
        }
        if ((i & 32) != 0) {
            z2 = mAEntitlementPartyGuestUiModel.isAccountHolder;
        }
        if ((i & 64) != 0) {
            str4 = mAEntitlementPartyGuestUiModel.castGuestPassNumber;
        }
        boolean z3 = z2;
        String str5 = str4;
        boolean z4 = z;
        MAImageAssetType mAImageAssetType2 = mAImageAssetType;
        return mAEntitlementPartyGuestUiModel.copy(str, str2, mAImageAssetType2, str3, z4, z3, str5);
    }

    public static /* synthetic */ void getUniqueId$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAImageAssetType getAvatar() {
        return this.avatar;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayedText() {
        return this.displayedText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsAccountHolder() {
        return this.isAccountHolder;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCastGuestPassNumber() {
        return this.castGuestPassNumber;
    }

    @NotNull
    public final MAEntitlementPartyGuestUiModel copy(@NotNull String guestId, @NotNull String entitlementId, @NotNull MAImageAssetType avatar, @NotNull String displayedText, boolean isSelected, boolean isAccountHolder, @Nullable String castGuestPassNumber) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        return new MAEntitlementPartyGuestUiModel(guestId, entitlementId, avatar, displayedText, isSelected, isAccountHolder, castGuestPassNumber);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAEntitlementPartyGuestUiModel)) {
            return false;
        }
        MAEntitlementPartyGuestUiModel mAEntitlementPartyGuestUiModel = (MAEntitlementPartyGuestUiModel) other;
        return Intrinsics.areEqual(this.guestId, mAEntitlementPartyGuestUiModel.guestId) && Intrinsics.areEqual(this.entitlementId, mAEntitlementPartyGuestUiModel.entitlementId) && Intrinsics.areEqual(this.avatar, mAEntitlementPartyGuestUiModel.avatar) && Intrinsics.areEqual(this.displayedText, mAEntitlementPartyGuestUiModel.displayedText) && this.isSelected == mAEntitlementPartyGuestUiModel.isSelected && this.isAccountHolder == mAEntitlementPartyGuestUiModel.isAccountHolder && Intrinsics.areEqual(this.castGuestPassNumber, mAEntitlementPartyGuestUiModel.castGuestPassNumber);
    }

    @NotNull
    public final MAImageAssetType getAvatar() {
        return this.avatar;
    }

    @Nullable
    public final String getCastGuestPassNumber() {
        return this.castGuestPassNumber;
    }

    @NotNull
    public final String getDisplayedText() {
        return this.displayedText;
    }

    @NotNull
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public String getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.guestId.hashCode() * 31) + this.entitlementId.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.displayedText.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isAccountHolder)) * 31;
        String str = this.castGuestPassNumber;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isAccountHolder() {
        return this.isAccountHolder;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    @NotNull
    public String toString() {
        return "MAEntitlementPartyGuestUiModel(guestId=" + this.guestId + ", entitlementId=" + this.entitlementId + ", avatar=" + this.avatar + ", displayedText=" + this.displayedText + ", isSelected=" + this.isSelected + ", isAccountHolder=" + this.isAccountHolder + ", castGuestPassNumber=" + this.castGuestPassNumber + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.guestId);
        dest.writeString(this.entitlementId);
        dest.writeParcelable(this.avatar, flags);
        dest.writeString(this.displayedText);
        dest.writeInt(this.isSelected ? 1 : 0);
        dest.writeInt(this.isAccountHolder ? 1 : 0);
        dest.writeString(this.castGuestPassNumber);
    }
}
