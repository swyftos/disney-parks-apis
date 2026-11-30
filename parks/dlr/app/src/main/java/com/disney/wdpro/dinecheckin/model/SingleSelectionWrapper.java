package com.disney.wdpro.dinecheckin.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dinecheckin.dine.KParcelable;
import com.disney.wdpro.dinecheckin.services.checkin.model.Option;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/SingleSelectionWrapper;", "Lcom/disney/wdpro/dinecheckin/dine/KParcelable;", "options", "", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/Option;", "selectedId", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getOptions", "()Ljava/util/List;", "getSelectedId", "()Ljava/lang/String;", "setSelectedId", "(Ljava/lang/String;)V", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SingleSelectionWrapper implements KParcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<SingleSelectionWrapper> CREATOR = new Creator();

    @NotNull
    private final List<Option> options;

    @NotNull
    private String selectedId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SingleSelectionWrapper> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SingleSelectionWrapper createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readSerializable());
            }
            return new SingleSelectionWrapper(arrayList, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SingleSelectionWrapper[] newArray(int i) {
            return new SingleSelectionWrapper[i];
        }
    }

    public SingleSelectionWrapper(@NotNull List<Option> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(str, "selectedId");
        this.options = list;
        this.selectedId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SingleSelectionWrapper copy$default(SingleSelectionWrapper singleSelectionWrapper, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = singleSelectionWrapper.options;
        }
        if ((i & 2) != 0) {
            str = singleSelectionWrapper.selectedId;
        }
        return singleSelectionWrapper.copy(list, str);
    }

    @NotNull
    public final List<Option> component1() {
        return this.options;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSelectedId() {
        return this.selectedId;
    }

    @NotNull
    public final SingleSelectionWrapper copy(@NotNull List<Option> options, @NotNull String selectedId) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(selectedId, "selectedId");
        return new SingleSelectionWrapper(options, selectedId);
    }

    @Override // com.disney.wdpro.dinecheckin.dine.KParcelable, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleSelectionWrapper)) {
            return false;
        }
        SingleSelectionWrapper singleSelectionWrapper = (SingleSelectionWrapper) other;
        return Intrinsics.areEqual(this.options, singleSelectionWrapper.options) && Intrinsics.areEqual(this.selectedId, singleSelectionWrapper.selectedId);
    }

    @NotNull
    public final List<Option> getOptions() {
        return this.options;
    }

    @NotNull
    public final String getSelectedId() {
        return this.selectedId;
    }

    public int hashCode() {
        return (this.options.hashCode() * 31) + this.selectedId.hashCode();
    }

    public final void setSelectedId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectedId = str;
    }

    @NotNull
    public String toString() {
        return "SingleSelectionWrapper(options=" + this.options + ", selectedId=" + this.selectedId + ")";
    }

    @Override // com.disney.wdpro.dinecheckin.dine.KParcelable, android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<Option> list = this.options;
        dest.writeInt(list.size());
        Iterator<Option> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
        dest.writeString(this.selectedId);
    }
}
