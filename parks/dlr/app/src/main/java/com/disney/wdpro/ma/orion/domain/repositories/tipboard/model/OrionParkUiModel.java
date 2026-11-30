package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003Jy\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0001J\u0006\u0010&\u001a\u00020'J\u0013\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020'HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0017R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "Landroid/os/Parcelable;", "parkId", "", "parkName", "parkAsset", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "isSelected", "", "isOnboarded", "isOnboardedToday", "onboardedGuests", "", "eligibilityGuests", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest;", "additionalEligibilityGuestIds", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/images/MAImageAssetType;ZZZLjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getParkId", "()Ljava/lang/String;", "getParkName", "getParkAsset", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "()Z", "getOnboardedGuests", "()Ljava/util/List;", "getEligibilityGuests", "getAdditionalEligibilityGuestIds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionParkUiModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionParkUiModel> CREATOR = new Creator();

    @Nullable
    private final List<String> additionalEligibilityGuestIds;

    @Nullable
    private final List<OrionParkEligibilityGuest> eligibilityGuests;
    private final boolean isOnboarded;
    private final boolean isOnboardedToday;
    private final boolean isSelected;

    @NotNull
    private final List<String> onboardedGuests;

    @NotNull
    private final MAImageAssetType parkAsset;

    @NotNull
    private final String parkId;

    @NotNull
    private final String parkName;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionParkUiModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionParkUiModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            MAImageAssetType parcelable = parcel.readParcelable(OrionParkUiModel.class.getClassLoader());
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            boolean z2 = parcel.readInt() != 0;
            boolean z3 = parcel.readInt() != 0 ? z : false;
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(OrionParkEligibilityGuest.CREATOR.createFromParcel(parcel));
                }
            }
            return new OrionParkUiModel(string, string2, parcelable, z, z2, z3, arrayListCreateStringArrayList, arrayList, parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionParkUiModel[] newArray(int i) {
            return new OrionParkUiModel[i];
        }
    }

    public OrionParkUiModel(@NotNull String str, @NotNull String str2, @NotNull MAImageAssetType mAImageAssetType, boolean z, boolean z2, boolean z3, @NotNull List<String> list, @Nullable List<OrionParkEligibilityGuest> list2, @Nullable List<String> list3) {
        Intrinsics.checkNotNullParameter(str, "parkId");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(mAImageAssetType, "parkAsset");
        Intrinsics.checkNotNullParameter(list, "onboardedGuests");
        this.parkId = str;
        this.parkName = str2;
        this.parkAsset = mAImageAssetType;
        this.isSelected = z;
        this.isOnboarded = z2;
        this.isOnboardedToday = z3;
        this.onboardedGuests = list;
        this.eligibilityGuests = list2;
        this.additionalEligibilityGuestIds = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionParkUiModel copy$default(OrionParkUiModel orionParkUiModel, String str, String str2, MAImageAssetType mAImageAssetType, boolean z, boolean z2, boolean z3, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionParkUiModel.parkId;
        }
        if ((i & 2) != 0) {
            str2 = orionParkUiModel.parkName;
        }
        if ((i & 4) != 0) {
            mAImageAssetType = orionParkUiModel.parkAsset;
        }
        if ((i & 8) != 0) {
            z = orionParkUiModel.isSelected;
        }
        if ((i & 16) != 0) {
            z2 = orionParkUiModel.isOnboarded;
        }
        if ((i & 32) != 0) {
            z3 = orionParkUiModel.isOnboardedToday;
        }
        if ((i & 64) != 0) {
            list = orionParkUiModel.onboardedGuests;
        }
        if ((i & 128) != 0) {
            list2 = orionParkUiModel.eligibilityGuests;
        }
        if ((i & 256) != 0) {
            list3 = orionParkUiModel.additionalEligibilityGuestIds;
        }
        List list4 = list2;
        List list5 = list3;
        boolean z4 = z3;
        List list6 = list;
        boolean z5 = z2;
        MAImageAssetType mAImageAssetType2 = mAImageAssetType;
        return orionParkUiModel.copy(str, str2, mAImageAssetType2, z, z5, z4, list6, list4, list5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAImageAssetType getParkAsset() {
        return this.parkAsset;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsOnboarded() {
        return this.isOnboarded;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsOnboardedToday() {
        return this.isOnboardedToday;
    }

    @NotNull
    public final List<String> component7() {
        return this.onboardedGuests;
    }

    @Nullable
    public final List<OrionParkEligibilityGuest> component8() {
        return this.eligibilityGuests;
    }

    @Nullable
    public final List<String> component9() {
        return this.additionalEligibilityGuestIds;
    }

    @NotNull
    public final OrionParkUiModel copy(@NotNull String parkId, @NotNull String parkName, @NotNull MAImageAssetType parkAsset, boolean isSelected, boolean isOnboarded, boolean isOnboardedToday, @NotNull List<String> onboardedGuests, @Nullable List<OrionParkEligibilityGuest> eligibilityGuests, @Nullable List<String> additionalEligibilityGuestIds) {
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(parkAsset, "parkAsset");
        Intrinsics.checkNotNullParameter(onboardedGuests, "onboardedGuests");
        return new OrionParkUiModel(parkId, parkName, parkAsset, isSelected, isOnboarded, isOnboardedToday, onboardedGuests, eligibilityGuests, additionalEligibilityGuestIds);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionParkUiModel)) {
            return false;
        }
        OrionParkUiModel orionParkUiModel = (OrionParkUiModel) other;
        return Intrinsics.areEqual(this.parkId, orionParkUiModel.parkId) && Intrinsics.areEqual(this.parkName, orionParkUiModel.parkName) && Intrinsics.areEqual(this.parkAsset, orionParkUiModel.parkAsset) && this.isSelected == orionParkUiModel.isSelected && this.isOnboarded == orionParkUiModel.isOnboarded && this.isOnboardedToday == orionParkUiModel.isOnboardedToday && Intrinsics.areEqual(this.onboardedGuests, orionParkUiModel.onboardedGuests) && Intrinsics.areEqual(this.eligibilityGuests, orionParkUiModel.eligibilityGuests) && Intrinsics.areEqual(this.additionalEligibilityGuestIds, orionParkUiModel.additionalEligibilityGuestIds);
    }

    @Nullable
    public final List<String> getAdditionalEligibilityGuestIds() {
        return this.additionalEligibilityGuestIds;
    }

    @Nullable
    public final List<OrionParkEligibilityGuest> getEligibilityGuests() {
        return this.eligibilityGuests;
    }

    @NotNull
    public final List<String> getOnboardedGuests() {
        return this.onboardedGuests;
    }

    @NotNull
    public final MAImageAssetType getParkAsset() {
        return this.parkAsset;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.parkId.hashCode() * 31) + this.parkName.hashCode()) * 31) + this.parkAsset.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isOnboarded)) * 31) + Boolean.hashCode(this.isOnboardedToday)) * 31) + this.onboardedGuests.hashCode()) * 31;
        List<OrionParkEligibilityGuest> list = this.eligibilityGuests;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.additionalEligibilityGuestIds;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final boolean isOnboarded() {
        return this.isOnboarded;
    }

    public final boolean isOnboardedToday() {
        return this.isOnboardedToday;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    @NotNull
    public String toString() {
        return "OrionParkUiModel(parkId=" + this.parkId + ", parkName=" + this.parkName + ", parkAsset=" + this.parkAsset + ", isSelected=" + this.isSelected + ", isOnboarded=" + this.isOnboarded + ", isOnboardedToday=" + this.isOnboardedToday + ", onboardedGuests=" + this.onboardedGuests + ", eligibilityGuests=" + this.eligibilityGuests + ", additionalEligibilityGuestIds=" + this.additionalEligibilityGuestIds + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.parkId);
        dest.writeString(this.parkName);
        dest.writeParcelable(this.parkAsset, flags);
        dest.writeInt(this.isSelected ? 1 : 0);
        dest.writeInt(this.isOnboarded ? 1 : 0);
        dest.writeInt(this.isOnboardedToday ? 1 : 0);
        dest.writeStringList(this.onboardedGuests);
        List<OrionParkEligibilityGuest> list = this.eligibilityGuests;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<OrionParkEligibilityGuest> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeStringList(this.additionalEligibilityGuestIds);
    }
}
