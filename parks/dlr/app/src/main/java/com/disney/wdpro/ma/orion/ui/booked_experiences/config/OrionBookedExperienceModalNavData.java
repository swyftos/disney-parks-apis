package com.disney.wdpro.ma.orion.ui.booked_experiences.config;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceModalNavData;", "Landroid/os/Parcelable;", "experienceType", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType;)V", "getExperienceType", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionBookedExperienceModalNavData implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<OrionBookedExperienceModalNavData> CREATOR = new Creator();

    @NotNull
    private final OrionBookedExperienceType experienceType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionBookedExperienceModalNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionBookedExperienceModalNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionBookedExperienceModalNavData((OrionBookedExperienceType) parcel.readParcelable(OrionBookedExperienceModalNavData.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionBookedExperienceModalNavData[] newArray(int i) {
            return new OrionBookedExperienceModalNavData[i];
        }
    }

    public OrionBookedExperienceModalNavData(@NotNull OrionBookedExperienceType orionBookedExperienceType) {
        Intrinsics.checkNotNullParameter(orionBookedExperienceType, "experienceType");
        this.experienceType = orionBookedExperienceType;
    }

    public static /* synthetic */ OrionBookedExperienceModalNavData copy$default(OrionBookedExperienceModalNavData orionBookedExperienceModalNavData, OrionBookedExperienceType orionBookedExperienceType, int i, Object obj) {
        if ((i & 1) != 0) {
            orionBookedExperienceType = orionBookedExperienceModalNavData.experienceType;
        }
        return orionBookedExperienceModalNavData.copy(orionBookedExperienceType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionBookedExperienceType getExperienceType() {
        return this.experienceType;
    }

    @NotNull
    public final OrionBookedExperienceModalNavData copy(@NotNull OrionBookedExperienceType experienceType) {
        Intrinsics.checkNotNullParameter(experienceType, "experienceType");
        return new OrionBookedExperienceModalNavData(experienceType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrionBookedExperienceModalNavData) && Intrinsics.areEqual(this.experienceType, ((OrionBookedExperienceModalNavData) other).experienceType);
    }

    @NotNull
    public final OrionBookedExperienceType getExperienceType() {
        return this.experienceType;
    }

    public int hashCode() {
        return this.experienceType.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionBookedExperienceModalNavData(experienceType=" + this.experienceType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.experienceType, flags);
    }
}
