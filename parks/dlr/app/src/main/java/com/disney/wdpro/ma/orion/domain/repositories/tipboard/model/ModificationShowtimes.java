package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ModificationShowtimes;", "Landroid/os/Parcelable;", "nextShow", "Ljava/time/LocalTime;", "additionalShowtimes", "", "<init>", "(Ljava/time/LocalTime;Ljava/util/List;)V", "getNextShow", "()Ljava/time/LocalTime;", "getAdditionalShowtimes", "()Ljava/util/List;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModificationShowtimes implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ModificationShowtimes> CREATOR = new Creator();

    @NotNull
    private final List<LocalTime> additionalShowtimes;

    @NotNull
    private final LocalTime nextShow;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ModificationShowtimes> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModificationShowtimes createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            LocalTime localTime = (LocalTime) parcel.readSerializable();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readSerializable());
            }
            return new ModificationShowtimes(localTime, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModificationShowtimes[] newArray(int i) {
            return new ModificationShowtimes[i];
        }
    }

    public ModificationShowtimes(@NotNull LocalTime localTime, @NotNull List<LocalTime> list) {
        Intrinsics.checkNotNullParameter(localTime, "nextShow");
        Intrinsics.checkNotNullParameter(list, "additionalShowtimes");
        this.nextShow = localTime;
        this.additionalShowtimes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModificationShowtimes copy$default(ModificationShowtimes modificationShowtimes, LocalTime localTime, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            localTime = modificationShowtimes.nextShow;
        }
        if ((i & 2) != 0) {
            list = modificationShowtimes.additionalShowtimes;
        }
        return modificationShowtimes.copy(localTime, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalTime getNextShow() {
        return this.nextShow;
    }

    @NotNull
    public final List<LocalTime> component2() {
        return this.additionalShowtimes;
    }

    @NotNull
    public final ModificationShowtimes copy(@NotNull LocalTime nextShow, @NotNull List<LocalTime> additionalShowtimes) {
        Intrinsics.checkNotNullParameter(nextShow, "nextShow");
        Intrinsics.checkNotNullParameter(additionalShowtimes, "additionalShowtimes");
        return new ModificationShowtimes(nextShow, additionalShowtimes);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModificationShowtimes)) {
            return false;
        }
        ModificationShowtimes modificationShowtimes = (ModificationShowtimes) other;
        return Intrinsics.areEqual(this.nextShow, modificationShowtimes.nextShow) && Intrinsics.areEqual(this.additionalShowtimes, modificationShowtimes.additionalShowtimes);
    }

    @NotNull
    public final List<LocalTime> getAdditionalShowtimes() {
        return this.additionalShowtimes;
    }

    @NotNull
    public final LocalTime getNextShow() {
        return this.nextShow;
    }

    public int hashCode() {
        return (this.nextShow.hashCode() * 31) + this.additionalShowtimes.hashCode();
    }

    @NotNull
    public String toString() {
        return "ModificationShowtimes(nextShow=" + this.nextShow + ", additionalShowtimes=" + this.additionalShowtimes + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.nextShow);
        List<LocalTime> list = this.additionalShowtimes;
        dest.writeInt(list.size());
        Iterator<LocalTime> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
    }
}
