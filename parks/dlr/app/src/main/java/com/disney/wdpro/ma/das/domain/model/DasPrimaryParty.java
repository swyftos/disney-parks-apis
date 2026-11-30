package com.disney.wdpro.ma.das.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0007J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasPrimaryParty;", "Landroid/os/Parcelable;", "primaryGuest", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "guests", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "selectionLimit", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;Ljava/util/List;I)V", "getPrimaryGuest", "()Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "getGuests", "()Ljava/util/List;", "getSelectionLimit", "()I", "component1", "component2", "component3", "copy", "describeContents", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "writeToParcel", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "dest", "Landroid/os/Parcel;", "flags", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasPrimaryParty implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DasPrimaryParty> CREATOR = new Creator();

    @NotNull
    private final List<DasGuestModel> guests;

    @NotNull
    private final DasGuestModel primaryGuest;
    private final int selectionLimit;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DasPrimaryParty> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasPrimaryParty createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            DasGuestModel dasGuestModelCreateFromParcel = DasGuestModel.CREATOR.createFromParcel(parcel);
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(DasGuestModel.CREATOR.createFromParcel(parcel));
            }
            return new DasPrimaryParty(dasGuestModelCreateFromParcel, arrayList, parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasPrimaryParty[] newArray(int i) {
            return new DasPrimaryParty[i];
        }
    }

    public DasPrimaryParty(@NotNull DasGuestModel dasGuestModel, @NotNull List<DasGuestModel> list, int i) {
        Intrinsics.checkNotNullParameter(dasGuestModel, "primaryGuest");
        Intrinsics.checkNotNullParameter(list, "guests");
        this.primaryGuest = dasGuestModel;
        this.guests = list;
        this.selectionLimit = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasPrimaryParty copy$default(DasPrimaryParty dasPrimaryParty, DasGuestModel dasGuestModel, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dasGuestModel = dasPrimaryParty.primaryGuest;
        }
        if ((i2 & 2) != 0) {
            list = dasPrimaryParty.guests;
        }
        if ((i2 & 4) != 0) {
            i = dasPrimaryParty.selectionLimit;
        }
        return dasPrimaryParty.copy(dasGuestModel, list, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DasGuestModel getPrimaryGuest() {
        return this.primaryGuest;
    }

    @NotNull
    public final List<DasGuestModel> component2() {
        return this.guests;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSelectionLimit() {
        return this.selectionLimit;
    }

    @NotNull
    public final DasPrimaryParty copy(@NotNull DasGuestModel primaryGuest, @NotNull List<DasGuestModel> guests, int selectionLimit) {
        Intrinsics.checkNotNullParameter(primaryGuest, "primaryGuest");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new DasPrimaryParty(primaryGuest, guests, selectionLimit);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasPrimaryParty)) {
            return false;
        }
        DasPrimaryParty dasPrimaryParty = (DasPrimaryParty) other;
        return Intrinsics.areEqual(this.primaryGuest, dasPrimaryParty.primaryGuest) && Intrinsics.areEqual(this.guests, dasPrimaryParty.guests) && this.selectionLimit == dasPrimaryParty.selectionLimit;
    }

    @NotNull
    public final List<DasGuestModel> getGuests() {
        return this.guests;
    }

    @NotNull
    public final DasGuestModel getPrimaryGuest() {
        return this.primaryGuest;
    }

    public final int getSelectionLimit() {
        return this.selectionLimit;
    }

    public int hashCode() {
        return (((this.primaryGuest.hashCode() * 31) + this.guests.hashCode()) * 31) + Integer.hashCode(this.selectionLimit);
    }

    @NotNull
    public String toString() {
        return "DasPrimaryParty(primaryGuest=" + this.primaryGuest + ", guests=" + this.guests + ", selectionLimit=" + this.selectionLimit + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.primaryGuest.writeToParcel(dest, flags);
        List<DasGuestModel> list = this.guests;
        dest.writeInt(list.size());
        Iterator<DasGuestModel> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.selectionLimit);
    }
}
