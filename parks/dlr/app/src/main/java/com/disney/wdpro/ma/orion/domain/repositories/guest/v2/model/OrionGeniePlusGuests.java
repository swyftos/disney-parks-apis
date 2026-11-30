package com.disney.wdpro.ma.orion.domain.repositories.guest.v2.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0006\u0010\u001b\u001a\u00020\tJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/model/OrionGeniePlusGuests;", "Landroid/os/Parcelable;", "primaryGuestId", "", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "ineligibleGuests", "selectionLimit", "", "maxCartLimit", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;II)V", "getPrimaryGuestId", "()Ljava/lang/String;", "getEligibleGuests", "()Ljava/util/List;", "getIneligibleGuests", "getSelectionLimit", "()I", "getMaxCartLimit", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusGuests implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionGeniePlusGuests> CREATOR = new Creator();

    @NotNull
    private final List<OrionGuestModel> eligibleGuests;

    @NotNull
    private final List<OrionGuestModel> ineligibleGuests;
    private final int maxCartLimit;

    @NotNull
    private final String primaryGuestId;
    private final int selectionLimit;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionGeniePlusGuests> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusGuests createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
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
            return new OrionGeniePlusGuests(string, arrayList, arrayList2, parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusGuests[] newArray(int i) {
            return new OrionGeniePlusGuests[i];
        }
    }

    public OrionGeniePlusGuests(@NotNull String str, @NotNull List<OrionGuestModel> list, @NotNull List<OrionGuestModel> list2, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "primaryGuestId");
        Intrinsics.checkNotNullParameter(list, "eligibleGuests");
        Intrinsics.checkNotNullParameter(list2, "ineligibleGuests");
        this.primaryGuestId = str;
        this.eligibleGuests = list;
        this.ineligibleGuests = list2;
        this.selectionLimit = i;
        this.maxCartLimit = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusGuests copy$default(OrionGeniePlusGuests orionGeniePlusGuests, String str, List list, List list2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = orionGeniePlusGuests.primaryGuestId;
        }
        if ((i3 & 2) != 0) {
            list = orionGeniePlusGuests.eligibleGuests;
        }
        if ((i3 & 4) != 0) {
            list2 = orionGeniePlusGuests.ineligibleGuests;
        }
        if ((i3 & 8) != 0) {
            i = orionGeniePlusGuests.selectionLimit;
        }
        if ((i3 & 16) != 0) {
            i2 = orionGeniePlusGuests.maxCartLimit;
        }
        int i4 = i2;
        List list3 = list2;
        return orionGeniePlusGuests.copy(str, list, list3, i, i4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @NotNull
    public final List<OrionGuestModel> component2() {
        return this.eligibleGuests;
    }

    @NotNull
    public final List<OrionGuestModel> component3() {
        return this.ineligibleGuests;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSelectionLimit() {
        return this.selectionLimit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMaxCartLimit() {
        return this.maxCartLimit;
    }

    @NotNull
    public final OrionGeniePlusGuests copy(@NotNull String primaryGuestId, @NotNull List<OrionGuestModel> eligibleGuests, @NotNull List<OrionGuestModel> ineligibleGuests, int selectionLimit, int maxCartLimit) {
        Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        return new OrionGeniePlusGuests(primaryGuestId, eligibleGuests, ineligibleGuests, selectionLimit, maxCartLimit);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusGuests)) {
            return false;
        }
        OrionGeniePlusGuests orionGeniePlusGuests = (OrionGeniePlusGuests) other;
        return Intrinsics.areEqual(this.primaryGuestId, orionGeniePlusGuests.primaryGuestId) && Intrinsics.areEqual(this.eligibleGuests, orionGeniePlusGuests.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, orionGeniePlusGuests.ineligibleGuests) && this.selectionLimit == orionGeniePlusGuests.selectionLimit && this.maxCartLimit == orionGeniePlusGuests.maxCartLimit;
    }

    @NotNull
    public final List<OrionGuestModel> getEligibleGuests() {
        return this.eligibleGuests;
    }

    @NotNull
    public final List<OrionGuestModel> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    public final int getMaxCartLimit() {
        return this.maxCartLimit;
    }

    @NotNull
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    public final int getSelectionLimit() {
        return this.selectionLimit;
    }

    public int hashCode() {
        return (((((((this.primaryGuestId.hashCode() * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31) + Integer.hashCode(this.selectionLimit)) * 31) + Integer.hashCode(this.maxCartLimit);
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusGuests(primaryGuestId=" + this.primaryGuestId + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", selectionLimit=" + this.selectionLimit + ", maxCartLimit=" + this.maxCartLimit + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.primaryGuestId);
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
        dest.writeInt(this.selectionLimit);
        dest.writeInt(this.maxCartLimit);
    }

    public /* synthetic */ OrionGeniePlusGuests(String str, List list, List list2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, list2, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2);
    }
}
