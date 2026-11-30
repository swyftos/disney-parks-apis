package com.disney.wdpro.ma.das.ui.booking.jam.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.choose_party.sorting.MASortableGuest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\rHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0006\u0010 \u001a\u00020!J\u0013\u0010\"\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020!HÖ\u0001J\t\u0010&\u001a\u00020\u0004HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020!R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0012R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MASortableGuest;", "uniqueId", _UrlKt.FRAGMENT_ENCODE_SET, "isDasPrimary", _UrlKt.FRAGMENT_ENCODE_SET, "isAccountHolder", "guestImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedText", "isCastIssuedPass", "conflictType", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamConflictType;", "<init>", "(Ljava/lang/String;ZZLcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;ZLcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamConflictType;)V", "getUniqueId", "()Ljava/lang/String;", "()Z", "getGuestImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDisplayedText", "getConflictType", "()Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamConflictType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasJamGuestModel implements Parcelable, MASortableGuest {

    @NotNull
    private final DasJamConflictType conflictType;

    @NotNull
    private final String displayedText;

    @NotNull
    private final MAAssetType guestImage;
    private final boolean isAccountHolder;
    private final boolean isCastIssuedPass;
    private final boolean isDasPrimary;

    @NotNull
    private final String uniqueId;

    @NotNull
    public static final Parcelable.Creator<DasJamGuestModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DasJamGuestModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasJamGuestModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            boolean z = false;
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            MAAssetType parcelable = parcel.readParcelable(DasJamGuestModel.class.getClassLoader());
            boolean z3 = true;
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                z3 = false;
            }
            return new DasJamGuestModel(string, z, z2, parcelable, string2, z3, DasJamConflictType.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasJamGuestModel[] newArray(int i) {
            return new DasJamGuestModel[i];
        }
    }

    public DasJamGuestModel(@NotNull String str, boolean z, boolean z2, @NotNull MAAssetType mAAssetType, @NotNull String str2, boolean z3, @NotNull DasJamConflictType dasJamConflictType) {
        Intrinsics.checkNotNullParameter(str, "uniqueId");
        Intrinsics.checkNotNullParameter(mAAssetType, "guestImage");
        Intrinsics.checkNotNullParameter(str2, "displayedText");
        Intrinsics.checkNotNullParameter(dasJamConflictType, "conflictType");
        this.uniqueId = str;
        this.isDasPrimary = z;
        this.isAccountHolder = z2;
        this.guestImage = mAAssetType;
        this.displayedText = str2;
        this.isCastIssuedPass = z3;
        this.conflictType = dasJamConflictType;
    }

    public static /* synthetic */ DasJamGuestModel copy$default(DasJamGuestModel dasJamGuestModel, String str, boolean z, boolean z2, MAAssetType mAAssetType, String str2, boolean z3, DasJamConflictType dasJamConflictType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasJamGuestModel.uniqueId;
        }
        if ((i & 2) != 0) {
            z = dasJamGuestModel.isDasPrimary;
        }
        if ((i & 4) != 0) {
            z2 = dasJamGuestModel.isAccountHolder;
        }
        if ((i & 8) != 0) {
            mAAssetType = dasJamGuestModel.guestImage;
        }
        if ((i & 16) != 0) {
            str2 = dasJamGuestModel.displayedText;
        }
        if ((i & 32) != 0) {
            z3 = dasJamGuestModel.isCastIssuedPass;
        }
        if ((i & 64) != 0) {
            dasJamConflictType = dasJamGuestModel.conflictType;
        }
        boolean z4 = z3;
        DasJamConflictType dasJamConflictType2 = dasJamConflictType;
        String str3 = str2;
        boolean z5 = z2;
        return dasJamGuestModel.copy(str, z, z5, mAAssetType, str3, z4, dasJamConflictType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsDasPrimary() {
        return this.isDasPrimary;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAccountHolder() {
        return this.isAccountHolder;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAAssetType getGuestImage() {
        return this.guestImage;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayedText() {
        return this.displayedText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsCastIssuedPass() {
        return this.isCastIssuedPass;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DasJamConflictType getConflictType() {
        return this.conflictType;
    }

    @NotNull
    public final DasJamGuestModel copy(@NotNull String uniqueId, boolean isDasPrimary, boolean isAccountHolder, @NotNull MAAssetType guestImage, @NotNull String displayedText, boolean isCastIssuedPass, @NotNull DasJamConflictType conflictType) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(guestImage, "guestImage");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        return new DasJamGuestModel(uniqueId, isDasPrimary, isAccountHolder, guestImage, displayedText, isCastIssuedPass, conflictType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasJamGuestModel)) {
            return false;
        }
        DasJamGuestModel dasJamGuestModel = (DasJamGuestModel) other;
        return Intrinsics.areEqual(this.uniqueId, dasJamGuestModel.uniqueId) && this.isDasPrimary == dasJamGuestModel.isDasPrimary && this.isAccountHolder == dasJamGuestModel.isAccountHolder && Intrinsics.areEqual(this.guestImage, dasJamGuestModel.guestImage) && Intrinsics.areEqual(this.displayedText, dasJamGuestModel.displayedText) && this.isCastIssuedPass == dasJamGuestModel.isCastIssuedPass && this.conflictType == dasJamGuestModel.conflictType;
    }

    @NotNull
    public final DasJamConflictType getConflictType() {
        return this.conflictType;
    }

    @NotNull
    public final String getDisplayedText() {
        return this.displayedText;
    }

    @NotNull
    public final MAAssetType getGuestImage() {
        return this.guestImage;
    }

    @NotNull
    public String getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        return (((((((((((this.uniqueId.hashCode() * 31) + Boolean.hashCode(this.isDasPrimary)) * 31) + Boolean.hashCode(this.isAccountHolder)) * 31) + this.guestImage.hashCode()) * 31) + this.displayedText.hashCode()) * 31) + Boolean.hashCode(this.isCastIssuedPass)) * 31) + this.conflictType.hashCode();
    }

    public final boolean isAccountHolder() {
        return this.isAccountHolder;
    }

    public final boolean isCastIssuedPass() {
        return this.isCastIssuedPass;
    }

    public final boolean isDasPrimary() {
        return this.isDasPrimary;
    }

    @NotNull
    public String toString() {
        return "DasJamGuestModel(uniqueId=" + this.uniqueId + ", isDasPrimary=" + this.isDasPrimary + ", isAccountHolder=" + this.isAccountHolder + ", guestImage=" + this.guestImage + ", displayedText=" + this.displayedText + ", isCastIssuedPass=" + this.isCastIssuedPass + ", conflictType=" + this.conflictType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.uniqueId);
        dest.writeInt(this.isDasPrimary ? 1 : 0);
        dest.writeInt(this.isAccountHolder ? 1 : 0);
        dest.writeParcelable(this.guestImage, flags);
        dest.writeString(this.displayedText);
        dest.writeInt(this.isCastIssuedPass ? 1 : 0);
        this.conflictType.writeToParcel(dest, flags);
    }
}
