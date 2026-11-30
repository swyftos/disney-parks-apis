package com.disney.wdpro.ma.detail.ui.cancel.choose_party.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/model/MAEntitlementPartyGuest;", "Landroid/os/Parcelable;", "guestId", "", "entitlementId", "avatar", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "displayedText", "isAccountHolder", "", "castGuestPassNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/images/MAImageAssetType;Ljava/lang/String;ZLjava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "getEntitlementId", "getAvatar", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "getDisplayedText", "()Z", "getCastGuestPassNumber", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", MADetailCMSLabelInfo.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MAEntitlementPartyGuest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MAEntitlementPartyGuest> CREATOR = new Creator();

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

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MAEntitlementPartyGuest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAEntitlementPartyGuest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MAEntitlementPartyGuest(parcel.readString(), parcel.readString(), parcel.readParcelable(MAEntitlementPartyGuest.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAEntitlementPartyGuest[] newArray(int i) {
            return new MAEntitlementPartyGuest[i];
        }
    }

    public MAEntitlementPartyGuest(@NotNull String str, @NotNull String str2, @NotNull MAImageAssetType mAImageAssetType, @NotNull String str3, boolean z, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(str2, "entitlementId");
        Intrinsics.checkNotNullParameter(mAImageAssetType, "avatar");
        Intrinsics.checkNotNullParameter(str3, "displayedText");
        this.guestId = str;
        this.entitlementId = str2;
        this.avatar = mAImageAssetType;
        this.displayedText = str3;
        this.isAccountHolder = z;
        this.castGuestPassNumber = str4;
    }

    public static /* synthetic */ MAEntitlementPartyGuest copy$default(MAEntitlementPartyGuest mAEntitlementPartyGuest, String str, String str2, MAImageAssetType mAImageAssetType, String str3, boolean z, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAEntitlementPartyGuest.guestId;
        }
        if ((i & 2) != 0) {
            str2 = mAEntitlementPartyGuest.entitlementId;
        }
        if ((i & 4) != 0) {
            mAImageAssetType = mAEntitlementPartyGuest.avatar;
        }
        if ((i & 8) != 0) {
            str3 = mAEntitlementPartyGuest.displayedText;
        }
        if ((i & 16) != 0) {
            z = mAEntitlementPartyGuest.isAccountHolder;
        }
        if ((i & 32) != 0) {
            str4 = mAEntitlementPartyGuest.castGuestPassNumber;
        }
        boolean z2 = z;
        String str5 = str4;
        return mAEntitlementPartyGuest.copy(str, str2, mAImageAssetType, str3, z2, str5);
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
    public final boolean getIsAccountHolder() {
        return this.isAccountHolder;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCastGuestPassNumber() {
        return this.castGuestPassNumber;
    }

    @NotNull
    public final MAEntitlementPartyGuest copy(@NotNull String guestId, @NotNull String entitlementId, @NotNull MAImageAssetType avatar, @NotNull String displayedText, boolean isAccountHolder, @Nullable String castGuestPassNumber) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        return new MAEntitlementPartyGuest(guestId, entitlementId, avatar, displayedText, isAccountHolder, castGuestPassNumber);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAEntitlementPartyGuest)) {
            return false;
        }
        MAEntitlementPartyGuest mAEntitlementPartyGuest = (MAEntitlementPartyGuest) other;
        return Intrinsics.areEqual(this.guestId, mAEntitlementPartyGuest.guestId) && Intrinsics.areEqual(this.entitlementId, mAEntitlementPartyGuest.entitlementId) && Intrinsics.areEqual(this.avatar, mAEntitlementPartyGuest.avatar) && Intrinsics.areEqual(this.displayedText, mAEntitlementPartyGuest.displayedText) && this.isAccountHolder == mAEntitlementPartyGuest.isAccountHolder && Intrinsics.areEqual(this.castGuestPassNumber, mAEntitlementPartyGuest.castGuestPassNumber);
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

    public int hashCode() {
        int iHashCode = ((((((((this.guestId.hashCode() * 31) + this.entitlementId.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.displayedText.hashCode()) * 31) + Boolean.hashCode(this.isAccountHolder)) * 31;
        String str = this.castGuestPassNumber;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isAccountHolder() {
        return this.isAccountHolder;
    }

    @NotNull
    public String toString() {
        return "MAEntitlementPartyGuest(guestId=" + this.guestId + ", entitlementId=" + this.entitlementId + ", avatar=" + this.avatar + ", displayedText=" + this.displayedText + ", isAccountHolder=" + this.isAccountHolder + ", castGuestPassNumber=" + this.castGuestPassNumber + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.guestId);
        dest.writeString(this.entitlementId);
        dest.writeParcelable(this.avatar, flags);
        dest.writeString(this.displayedText);
        dest.writeInt(this.isAccountHolder ? 1 : 0);
        dest.writeString(this.castGuestPassNumber);
    }
}
