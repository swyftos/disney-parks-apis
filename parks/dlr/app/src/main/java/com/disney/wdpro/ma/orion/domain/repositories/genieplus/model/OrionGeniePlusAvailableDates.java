package com.disney.wdpro.ma.orion.domain.repositories.genieplus.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates;", "Landroid/os/Parcelable;", "dates", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates$OrionGeniePlusAvailableDate;", "mode", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates$OrionGeniePlusDayPriorMode;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates$OrionGeniePlusDayPriorMode;)V", "getDates", "()Ljava/util/List;", "getMode", "()Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates$OrionGeniePlusDayPriorMode;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "OrionGeniePlusAvailableDate", "OrionGeniePlusDayPriorMode", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusAvailableDates implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionGeniePlusAvailableDates> CREATOR = new Creator();

    @NotNull
    private final List<OrionGeniePlusAvailableDate> dates;

    @NotNull
    private final OrionGeniePlusDayPriorMode mode;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionGeniePlusAvailableDates> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusAvailableDates createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(OrionGeniePlusAvailableDate.CREATOR.createFromParcel(parcel));
            }
            return new OrionGeniePlusAvailableDates(arrayList, OrionGeniePlusDayPriorMode.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusAvailableDates[] newArray(int i) {
            return new OrionGeniePlusAvailableDates[i];
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates$OrionGeniePlusAvailableDate;", "Landroid/os/Parcelable;", "date", "Ljava/time/LocalDate;", "isAvailable", "", "isSelected", "<init>", "(Ljava/time/LocalDate;ZZ)V", "getDate", "()Ljava/time/LocalDate;", "()Z", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusAvailableDate implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<OrionGeniePlusAvailableDate> CREATOR = new Creator();

        @NotNull
        private final LocalDate date;
        private final boolean isAvailable;
        private final boolean isSelected;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionGeniePlusAvailableDate> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionGeniePlusAvailableDate createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrionGeniePlusAvailableDate((LocalDate) parcel.readSerializable(), parcel.readInt() != 0, parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionGeniePlusAvailableDate[] newArray(int i) {
                return new OrionGeniePlusAvailableDate[i];
            }
        }

        public OrionGeniePlusAvailableDate(@NotNull LocalDate localDate, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(localDate, "date");
            this.date = localDate;
            this.isAvailable = z;
            this.isSelected = z2;
        }

        public static /* synthetic */ OrionGeniePlusAvailableDate copy$default(OrionGeniePlusAvailableDate orionGeniePlusAvailableDate, LocalDate localDate, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = orionGeniePlusAvailableDate.date;
            }
            if ((i & 2) != 0) {
                z = orionGeniePlusAvailableDate.isAvailable;
            }
            if ((i & 4) != 0) {
                z2 = orionGeniePlusAvailableDate.isSelected;
            }
            return orionGeniePlusAvailableDate.copy(localDate, z, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsAvailable() {
            return this.isAvailable;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        @NotNull
        public final OrionGeniePlusAvailableDate copy(@NotNull LocalDate date, boolean isAvailable, boolean isSelected) {
            Intrinsics.checkNotNullParameter(date, "date");
            return new OrionGeniePlusAvailableDate(date, isAvailable, isSelected);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusAvailableDate)) {
                return false;
            }
            OrionGeniePlusAvailableDate orionGeniePlusAvailableDate = (OrionGeniePlusAvailableDate) other;
            return Intrinsics.areEqual(this.date, orionGeniePlusAvailableDate.date) && this.isAvailable == orionGeniePlusAvailableDate.isAvailable && this.isSelected == orionGeniePlusAvailableDate.isSelected;
        }

        @NotNull
        public final LocalDate getDate() {
            return this.date;
        }

        public int hashCode() {
            return (((this.date.hashCode() * 31) + Boolean.hashCode(this.isAvailable)) * 31) + Boolean.hashCode(this.isSelected);
        }

        public final boolean isAvailable() {
            return this.isAvailable;
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusAvailableDate(date=" + this.date + ", isAvailable=" + this.isAvailable + ", isSelected=" + this.isSelected + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(this.date);
            dest.writeInt(this.isAvailable ? 1 : 0);
            dest.writeInt(this.isSelected ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bj\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates$OrionGeniePlusDayPriorMode;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "DAY_PRIOR", "TODAY_ONLY", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OrionGeniePlusDayPriorMode implements Parcelable {
        DAY_PRIOR,
        TODAY_ONLY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static final Parcelable.Creator<OrionGeniePlusDayPriorMode> CREATOR = new Creator();

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionGeniePlusDayPriorMode> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionGeniePlusDayPriorMode createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return OrionGeniePlusDayPriorMode.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionGeniePlusDayPriorMode[] newArray(int i) {
                return new OrionGeniePlusDayPriorMode[i];
            }
        }

        @NotNull
        public static EnumEntries<OrionGeniePlusDayPriorMode> getEntries() {
            return $ENTRIES;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(name());
        }
    }

    public OrionGeniePlusAvailableDates(@NotNull List<OrionGeniePlusAvailableDate> list, @NotNull OrionGeniePlusDayPriorMode orionGeniePlusDayPriorMode) {
        Intrinsics.checkNotNullParameter(list, "dates");
        Intrinsics.checkNotNullParameter(orionGeniePlusDayPriorMode, "mode");
        this.dates = list;
        this.mode = orionGeniePlusDayPriorMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusAvailableDates copy$default(OrionGeniePlusAvailableDates orionGeniePlusAvailableDates, List list, OrionGeniePlusDayPriorMode orionGeniePlusDayPriorMode, int i, Object obj) {
        if ((i & 1) != 0) {
            list = orionGeniePlusAvailableDates.dates;
        }
        if ((i & 2) != 0) {
            orionGeniePlusDayPriorMode = orionGeniePlusAvailableDates.mode;
        }
        return orionGeniePlusAvailableDates.copy(list, orionGeniePlusDayPriorMode);
    }

    @NotNull
    public final List<OrionGeniePlusAvailableDate> component1() {
        return this.dates;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionGeniePlusDayPriorMode getMode() {
        return this.mode;
    }

    @NotNull
    public final OrionGeniePlusAvailableDates copy(@NotNull List<OrionGeniePlusAvailableDate> dates, @NotNull OrionGeniePlusDayPriorMode mode) {
        Intrinsics.checkNotNullParameter(dates, "dates");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new OrionGeniePlusAvailableDates(dates, mode);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusAvailableDates)) {
            return false;
        }
        OrionGeniePlusAvailableDates orionGeniePlusAvailableDates = (OrionGeniePlusAvailableDates) other;
        return Intrinsics.areEqual(this.dates, orionGeniePlusAvailableDates.dates) && this.mode == orionGeniePlusAvailableDates.mode;
    }

    @NotNull
    public final List<OrionGeniePlusAvailableDate> getDates() {
        return this.dates;
    }

    @NotNull
    public final OrionGeniePlusDayPriorMode getMode() {
        return this.mode;
    }

    public int hashCode() {
        return (this.dates.hashCode() * 31) + this.mode.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusAvailableDates(dates=" + this.dates + ", mode=" + this.mode + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<OrionGeniePlusAvailableDate> list = this.dates;
        dest.writeInt(list.size());
        Iterator<OrionGeniePlusAvailableDate> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        this.mode.writeToParcel(dest, flags);
    }
}
