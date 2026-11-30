package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Deprecated(message = "Do not use")
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017H\u0016R\u001e\u0010\u0002\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\n\"\u0004\b\r\u0010\fR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/TravelPlanSegmentBands;", "Landroid/os/Parcelable;", "isOptOut", "", "isOptOutAvailable", "customizationSelections", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/CustomizationSelection;", "<init>", "(ZZLjava/util/List;)V", "()Z", "setOptOut", "(Z)V", "setOptOutAvailable", "getCustomizationSelections", "()Ljava/util/List;", "setCustomizationSelections", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class TravelPlanSegmentBands implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<TravelPlanSegmentBands> CREATOR = new Creator();

    @Nullable
    private List<CustomizationSelection> customizationSelections;

    @SerializedName("optOut")
    private boolean isOptOut;

    @SerializedName("optOutAvailable")
    private boolean isOptOutAvailable;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TravelPlanSegmentBands> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TravelPlanSegmentBands createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z = parcel.readInt() != 0;
            boolean z2 = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(CustomizationSelection.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new TravelPlanSegmentBands(z, z2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TravelPlanSegmentBands[] newArray(int i) {
            return new TravelPlanSegmentBands[i];
        }
    }

    public TravelPlanSegmentBands(boolean z, boolean z2, @Nullable List<CustomizationSelection> list) {
        this.isOptOut = z;
        this.isOptOutAvailable = z2;
        this.customizationSelections = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TravelPlanSegmentBands copy$default(TravelPlanSegmentBands travelPlanSegmentBands, boolean z, boolean z2, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            z = travelPlanSegmentBands.getIsOptOut();
        }
        if ((i & 2) != 0) {
            z2 = travelPlanSegmentBands.getIsOptOutAvailable();
        }
        if ((i & 4) != 0) {
            list = travelPlanSegmentBands.getCustomizationSelections();
        }
        return travelPlanSegmentBands.copy(z, z2, list);
    }

    public final boolean component1() {
        return getIsOptOut();
    }

    public final boolean component2() {
        return getIsOptOutAvailable();
    }

    @Nullable
    public final List<CustomizationSelection> component3() {
        return getCustomizationSelections();
    }

    @NotNull
    public final TravelPlanSegmentBands copy(boolean isOptOut, boolean isOptOutAvailable, @Nullable List<CustomizationSelection> customizationSelections) {
        return new TravelPlanSegmentBands(isOptOut, isOptOutAvailable, customizationSelections);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelPlanSegmentBands)) {
            return false;
        }
        TravelPlanSegmentBands travelPlanSegmentBands = (TravelPlanSegmentBands) other;
        return getIsOptOut() == travelPlanSegmentBands.getIsOptOut() && getIsOptOutAvailable() == travelPlanSegmentBands.getIsOptOutAvailable() && Intrinsics.areEqual(getCustomizationSelections(), travelPlanSegmentBands.getCustomizationSelections());
    }

    @Nullable
    public List<CustomizationSelection> getCustomizationSelections() {
        return this.customizationSelections;
    }

    public int hashCode() {
        return (((Boolean.hashCode(getIsOptOut()) * 31) + Boolean.hashCode(getIsOptOutAvailable())) * 31) + (getCustomizationSelections() == null ? 0 : getCustomizationSelections().hashCode());
    }

    /* JADX INFO: renamed from: isOptOut, reason: from getter */
    public boolean getIsOptOut() {
        return this.isOptOut;
    }

    /* JADX INFO: renamed from: isOptOutAvailable, reason: from getter */
    public boolean getIsOptOutAvailable() {
        return this.isOptOutAvailable;
    }

    public void setCustomizationSelections(@Nullable List<CustomizationSelection> list) {
        this.customizationSelections = list;
    }

    public void setOptOut(boolean z) {
        this.isOptOut = z;
    }

    public void setOptOutAvailable(boolean z) {
        this.isOptOutAvailable = z;
    }

    @NotNull
    public String toString() {
        return "TravelPlanSegmentBands(isOptOut=" + getIsOptOut() + ", isOptOutAvailable=" + getIsOptOutAvailable() + ", customizationSelections=" + getCustomizationSelections() + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isOptOut ? 1 : 0);
        dest.writeInt(this.isOptOutAvailable ? 1 : 0);
        List<CustomizationSelection> list = this.customizationSelections;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<CustomizationSelection> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ TravelPlanSegmentBands(boolean z, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, (i & 4) != 0 ? null : list);
    }
}
