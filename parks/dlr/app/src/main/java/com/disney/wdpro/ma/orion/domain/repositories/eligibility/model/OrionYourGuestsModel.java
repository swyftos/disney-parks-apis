package com.disney.wdpro.ma.orion.domain.repositories.eligibility.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/model/OrionYourGuestsModel;", "Landroid/os/Parcelable;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "ineligibleGuests", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getEligibleGuests", "()Ljava/util/List;", "getIneligibleGuests", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionYourGuestsModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionYourGuestsModel> CREATOR = new Creator();

    @NotNull
    private final List<OrionGuestModel> eligibleGuests;

    @NotNull
    private final List<OrionGuestModel> ineligibleGuests;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionYourGuestsModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionYourGuestsModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            return new OrionYourGuestsModel(arrayList, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionYourGuestsModel[] newArray(int i) {
            return new OrionYourGuestsModel[i];
        }
    }

    public OrionYourGuestsModel(@NotNull List<OrionGuestModel> list, @NotNull List<OrionGuestModel> list2) {
        Intrinsics.checkNotNullParameter(list, "eligibleGuests");
        Intrinsics.checkNotNullParameter(list2, "ineligibleGuests");
        this.eligibleGuests = list;
        this.ineligibleGuests = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionYourGuestsModel copy$default(OrionYourGuestsModel orionYourGuestsModel, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = orionYourGuestsModel.eligibleGuests;
        }
        if ((i & 2) != 0) {
            list2 = orionYourGuestsModel.ineligibleGuests;
        }
        return orionYourGuestsModel.copy(list, list2);
    }

    @NotNull
    public final List<OrionGuestModel> component1() {
        return this.eligibleGuests;
    }

    @NotNull
    public final List<OrionGuestModel> component2() {
        return this.ineligibleGuests;
    }

    @NotNull
    public final OrionYourGuestsModel copy(@NotNull List<OrionGuestModel> eligibleGuests, @NotNull List<OrionGuestModel> ineligibleGuests) {
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        return new OrionYourGuestsModel(eligibleGuests, ineligibleGuests);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionYourGuestsModel)) {
            return false;
        }
        OrionYourGuestsModel orionYourGuestsModel = (OrionYourGuestsModel) other;
        return Intrinsics.areEqual(this.eligibleGuests, orionYourGuestsModel.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, orionYourGuestsModel.ineligibleGuests);
    }

    @NotNull
    public final List<OrionGuestModel> getEligibleGuests() {
        return this.eligibleGuests;
    }

    @NotNull
    public final List<OrionGuestModel> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    public int hashCode() {
        return (this.eligibleGuests.hashCode() * 31) + this.ineligibleGuests.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionYourGuestsModel(eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<OrionGuestModel> list = this.eligibleGuests;
        dest.writeInt(list.size());
        Iterator<OrionGuestModel> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        List<OrionGuestModel> list2 = this.ineligibleGuests;
        dest.writeInt(list2.size());
        Iterator<OrionGuestModel> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
    }
}
