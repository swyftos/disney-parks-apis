package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/navigation/OrionEligibleExperiencesNavData;", "Landroid/os/Parcelable;", "parkIds", "", "", "<init>", "(Ljava/util/List;)V", "getParkIds", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionEligibleExperiencesNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionEligibleExperiencesNavData> CREATOR = new Creator();

    @NotNull
    private final List<String> parkIds;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionEligibleExperiencesNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionEligibleExperiencesNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionEligibleExperiencesNavData(parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionEligibleExperiencesNavData[] newArray(int i) {
            return new OrionEligibleExperiencesNavData[i];
        }
    }

    public OrionEligibleExperiencesNavData(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "parkIds");
        this.parkIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionEligibleExperiencesNavData copy$default(OrionEligibleExperiencesNavData orionEligibleExperiencesNavData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = orionEligibleExperiencesNavData.parkIds;
        }
        return orionEligibleExperiencesNavData.copy(list);
    }

    @NotNull
    public final List<String> component1() {
        return this.parkIds;
    }

    @NotNull
    public final OrionEligibleExperiencesNavData copy(@NotNull List<String> parkIds) {
        Intrinsics.checkNotNullParameter(parkIds, "parkIds");
        return new OrionEligibleExperiencesNavData(parkIds);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrionEligibleExperiencesNavData) && Intrinsics.areEqual(this.parkIds, ((OrionEligibleExperiencesNavData) other).parkIds);
    }

    @NotNull
    public final List<String> getParkIds() {
        return this.parkIds;
    }

    public int hashCode() {
        return this.parkIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionEligibleExperiencesNavData(parkIds=" + this.parkIds + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.parkIds);
    }
}
