package com.disney.wdpro.ma.orion.ui.dead_end.v2;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndNavDataV2;", "Landroid/os/Parcelable;", "navScreenType", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "userEligibilityType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;)V", "getNavScreenType", "()Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "getUserEligibilityType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;", "setUserEligibilityType", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;)V", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDeadEndNavDataV2 implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionDeadEndNavDataV2> CREATOR = new Creator();

    @NotNull
    private final OrionNavigationScreenType navScreenType;

    @NotNull
    private OrionUserEligibility.Type userEligibilityType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionDeadEndNavDataV2> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionDeadEndNavDataV2 createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionDeadEndNavDataV2(OrionNavigationScreenType.CREATOR.createFromParcel(parcel), parcel.readParcelable(OrionDeadEndNavDataV2.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionDeadEndNavDataV2[] newArray(int i) {
            return new OrionDeadEndNavDataV2[i];
        }
    }

    public OrionDeadEndNavDataV2(@NotNull OrionNavigationScreenType orionNavigationScreenType, @NotNull OrionUserEligibility.Type type) {
        Intrinsics.checkNotNullParameter(orionNavigationScreenType, "navScreenType");
        Intrinsics.checkNotNullParameter(type, "userEligibilityType");
        this.navScreenType = orionNavigationScreenType;
        this.userEligibilityType = type;
    }

    public static /* synthetic */ OrionDeadEndNavDataV2 copy$default(OrionDeadEndNavDataV2 orionDeadEndNavDataV2, OrionNavigationScreenType orionNavigationScreenType, OrionUserEligibility.Type type, int i, Object obj) {
        if ((i & 1) != 0) {
            orionNavigationScreenType = orionDeadEndNavDataV2.navScreenType;
        }
        if ((i & 2) != 0) {
            type = orionDeadEndNavDataV2.userEligibilityType;
        }
        return orionDeadEndNavDataV2.copy(orionNavigationScreenType, type);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionNavigationScreenType getNavScreenType() {
        return this.navScreenType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionUserEligibility.Type getUserEligibilityType() {
        return this.userEligibilityType;
    }

    @NotNull
    public final OrionDeadEndNavDataV2 copy(@NotNull OrionNavigationScreenType navScreenType, @NotNull OrionUserEligibility.Type userEligibilityType) {
        Intrinsics.checkNotNullParameter(navScreenType, "navScreenType");
        Intrinsics.checkNotNullParameter(userEligibilityType, "userEligibilityType");
        return new OrionDeadEndNavDataV2(navScreenType, userEligibilityType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDeadEndNavDataV2)) {
            return false;
        }
        OrionDeadEndNavDataV2 orionDeadEndNavDataV2 = (OrionDeadEndNavDataV2) other;
        return this.navScreenType == orionDeadEndNavDataV2.navScreenType && this.userEligibilityType == orionDeadEndNavDataV2.userEligibilityType;
    }

    @NotNull
    public final OrionNavigationScreenType getNavScreenType() {
        return this.navScreenType;
    }

    @NotNull
    public final OrionUserEligibility.Type getUserEligibilityType() {
        return this.userEligibilityType;
    }

    public int hashCode() {
        return (this.navScreenType.hashCode() * 31) + this.userEligibilityType.hashCode();
    }

    public final void setUserEligibilityType(@NotNull OrionUserEligibility.Type type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.userEligibilityType = type;
    }

    @NotNull
    public String toString() {
        return "OrionDeadEndNavDataV2(navScreenType=" + this.navScreenType + ", userEligibilityType=" + this.userEligibilityType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.navScreenType.writeToParcel(dest, flags);
        dest.writeParcelable(this.userEligibilityType, flags);
    }
}
