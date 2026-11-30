package com.disney.wdpro.ma.das.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/FdsUserEligibilityResponse;", "Landroid/os/Parcelable;", "eligible", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "parkId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(ZLjava/lang/String;)V", "getEligible", "()Z", "getParkId", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "equals", "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "toString", "writeToParcel", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "dest", "Landroid/os/Parcel;", "flags", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FdsUserEligibilityResponse implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<FdsUserEligibilityResponse> CREATOR = new Creator();
    private final boolean eligible;

    @Nullable
    private final String parkId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FdsUserEligibilityResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FdsUserEligibilityResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FdsUserEligibilityResponse(parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FdsUserEligibilityResponse[] newArray(int i) {
            return new FdsUserEligibilityResponse[i];
        }
    }

    public FdsUserEligibilityResponse(boolean z, @Nullable String str) {
        this.eligible = z;
        this.parkId = str;
    }

    public static /* synthetic */ FdsUserEligibilityResponse copy$default(FdsUserEligibilityResponse fdsUserEligibilityResponse, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = fdsUserEligibilityResponse.eligible;
        }
        if ((i & 2) != 0) {
            str = fdsUserEligibilityResponse.parkId;
        }
        return fdsUserEligibilityResponse.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEligible() {
        return this.eligible;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final FdsUserEligibilityResponse copy(boolean eligible, @Nullable String parkId) {
        return new FdsUserEligibilityResponse(eligible, parkId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FdsUserEligibilityResponse)) {
            return false;
        }
        FdsUserEligibilityResponse fdsUserEligibilityResponse = (FdsUserEligibilityResponse) other;
        return this.eligible == fdsUserEligibilityResponse.eligible && Intrinsics.areEqual(this.parkId, fdsUserEligibilityResponse.parkId);
    }

    public final boolean getEligible() {
        return this.eligible;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eligible) * 31;
        String str = this.parkId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "FdsUserEligibilityResponse(eligible=" + this.eligible + ", parkId=" + this.parkId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.eligible ? 1 : 0);
        dest.writeString(this.parkId);
    }
}
