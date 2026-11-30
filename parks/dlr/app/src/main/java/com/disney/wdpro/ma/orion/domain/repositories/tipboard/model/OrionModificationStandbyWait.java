package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001cHÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationStandbyWait;", "Landroid/os/Parcelable;", "isAvailable", "", "waitTime", "", "nextShowTime", "Ljava/time/LocalTime;", "displayNextShowTime", "unavailableReason", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyUnavailableReason;", "<init>", "(ZLjava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyUnavailableReason;)V", "()Z", "getWaitTime", "()Ljava/lang/String;", "getNextShowTime", "()Ljava/time/LocalTime;", "getDisplayNextShowTime", "getUnavailableReason", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyUnavailableReason;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionModificationStandbyWait implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionModificationStandbyWait> CREATOR = new Creator();

    @Nullable
    private final String displayNextShowTime;
    private final boolean isAvailable;

    @Nullable
    private final LocalTime nextShowTime;

    @Nullable
    private final OrionStandbyUnavailableReason unavailableReason;

    @Nullable
    private final String waitTime;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionModificationStandbyWait> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionModificationStandbyWait createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionModificationStandbyWait(parcel.readInt() != 0, parcel.readString(), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readInt() == 0 ? null : OrionStandbyUnavailableReason.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionModificationStandbyWait[] newArray(int i) {
            return new OrionModificationStandbyWait[i];
        }
    }

    public OrionModificationStandbyWait(boolean z, @Nullable String str, @Nullable LocalTime localTime, @Nullable String str2, @Nullable OrionStandbyUnavailableReason orionStandbyUnavailableReason) {
        this.isAvailable = z;
        this.waitTime = str;
        this.nextShowTime = localTime;
        this.displayNextShowTime = str2;
        this.unavailableReason = orionStandbyUnavailableReason;
    }

    public static /* synthetic */ OrionModificationStandbyWait copy$default(OrionModificationStandbyWait orionModificationStandbyWait, boolean z, String str, LocalTime localTime, String str2, OrionStandbyUnavailableReason orionStandbyUnavailableReason, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orionModificationStandbyWait.isAvailable;
        }
        if ((i & 2) != 0) {
            str = orionModificationStandbyWait.waitTime;
        }
        if ((i & 4) != 0) {
            localTime = orionModificationStandbyWait.nextShowTime;
        }
        if ((i & 8) != 0) {
            str2 = orionModificationStandbyWait.displayNextShowTime;
        }
        if ((i & 16) != 0) {
            orionStandbyUnavailableReason = orionModificationStandbyWait.unavailableReason;
        }
        OrionStandbyUnavailableReason orionStandbyUnavailableReason2 = orionStandbyUnavailableReason;
        LocalTime localTime2 = localTime;
        return orionModificationStandbyWait.copy(z, str, localTime2, str2, orionStandbyUnavailableReason2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalTime getNextShowTime() {
        return this.nextShowTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayNextShowTime() {
        return this.displayNextShowTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionStandbyUnavailableReason getUnavailableReason() {
        return this.unavailableReason;
    }

    @NotNull
    public final OrionModificationStandbyWait copy(boolean isAvailable, @Nullable String waitTime, @Nullable LocalTime nextShowTime, @Nullable String displayNextShowTime, @Nullable OrionStandbyUnavailableReason unavailableReason) {
        return new OrionModificationStandbyWait(isAvailable, waitTime, nextShowTime, displayNextShowTime, unavailableReason);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionModificationStandbyWait)) {
            return false;
        }
        OrionModificationStandbyWait orionModificationStandbyWait = (OrionModificationStandbyWait) other;
        return this.isAvailable == orionModificationStandbyWait.isAvailable && Intrinsics.areEqual(this.waitTime, orionModificationStandbyWait.waitTime) && Intrinsics.areEqual(this.nextShowTime, orionModificationStandbyWait.nextShowTime) && Intrinsics.areEqual(this.displayNextShowTime, orionModificationStandbyWait.displayNextShowTime) && this.unavailableReason == orionModificationStandbyWait.unavailableReason;
    }

    @Nullable
    public final String getDisplayNextShowTime() {
        return this.displayNextShowTime;
    }

    @Nullable
    public final LocalTime getNextShowTime() {
        return this.nextShowTime;
    }

    @Nullable
    public final OrionStandbyUnavailableReason getUnavailableReason() {
        return this.unavailableReason;
    }

    @Nullable
    public final String getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isAvailable) * 31;
        String str = this.waitTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LocalTime localTime = this.nextShowTime;
        int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str2 = this.displayNextShowTime;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        OrionStandbyUnavailableReason orionStandbyUnavailableReason = this.unavailableReason;
        return iHashCode4 + (orionStandbyUnavailableReason != null ? orionStandbyUnavailableReason.hashCode() : 0);
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public String toString() {
        return "OrionModificationStandbyWait(isAvailable=" + this.isAvailable + ", waitTime=" + this.waitTime + ", nextShowTime=" + this.nextShowTime + ", displayNextShowTime=" + this.displayNextShowTime + ", unavailableReason=" + this.unavailableReason + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isAvailable ? 1 : 0);
        dest.writeString(this.waitTime);
        dest.writeSerializable(this.nextShowTime);
        dest.writeString(this.displayNextShowTime);
        OrionStandbyUnavailableReason orionStandbyUnavailableReason = this.unavailableReason;
        if (orionStandbyUnavailableReason == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(orionStandbyUnavailableReason.name());
        }
    }
}
