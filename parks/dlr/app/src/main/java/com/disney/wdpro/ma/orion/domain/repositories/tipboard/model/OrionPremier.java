package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionPremier;", "Landroid/os/Parcelable;", EADetailsManagerImpl.PLAN_ID, "", "canModify", "", "canRedeem", "<init>", "(Ljava/lang/String;ZZ)V", "getPlanId", "()Ljava/lang/String;", "getCanModify", "()Z", "getCanRedeem", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPremier implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionPremier> CREATOR = new Creator();
    private final boolean canModify;
    private final boolean canRedeem;

    @NotNull
    private final String planId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionPremier> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionPremier createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionPremier(parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionPremier[] newArray(int i) {
            return new OrionPremier[i];
        }
    }

    public OrionPremier(@NotNull String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, EADetailsManagerImpl.PLAN_ID);
        this.planId = str;
        this.canModify = z;
        this.canRedeem = z2;
    }

    public static /* synthetic */ OrionPremier copy$default(OrionPremier orionPremier, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionPremier.planId;
        }
        if ((i & 2) != 0) {
            z = orionPremier.canModify;
        }
        if ((i & 4) != 0) {
            z2 = orionPremier.canRedeem;
        }
        return orionPremier.copy(str, z, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getCanModify() {
        return this.canModify;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getCanRedeem() {
        return this.canRedeem;
    }

    @NotNull
    public final OrionPremier copy(@NotNull String planId, boolean canModify, boolean canRedeem) {
        Intrinsics.checkNotNullParameter(planId, EADetailsManagerImpl.PLAN_ID);
        return new OrionPremier(planId, canModify, canRedeem);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPremier)) {
            return false;
        }
        OrionPremier orionPremier = (OrionPremier) other;
        return Intrinsics.areEqual(this.planId, orionPremier.planId) && this.canModify == orionPremier.canModify && this.canRedeem == orionPremier.canRedeem;
    }

    public final boolean getCanModify() {
        return this.canModify;
    }

    public final boolean getCanRedeem() {
        return this.canRedeem;
    }

    @NotNull
    public final String getPlanId() {
        return this.planId;
    }

    public int hashCode() {
        return (((this.planId.hashCode() * 31) + Boolean.hashCode(this.canModify)) * 31) + Boolean.hashCode(this.canRedeem);
    }

    @NotNull
    public String toString() {
        return "OrionPremier(planId=" + this.planId + ", canModify=" + this.canModify + ", canRedeem=" + this.canRedeem + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.planId);
        dest.writeInt(this.canModify ? 1 : 0);
        dest.writeInt(this.canRedeem ? 1 : 0);
    }
}
