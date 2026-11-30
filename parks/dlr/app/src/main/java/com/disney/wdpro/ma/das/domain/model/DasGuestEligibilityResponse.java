package com.disney.wdpro.ma.das.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasGuestEligibilityResponse;", "Landroid/os/Parcelable;", "eligibility", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule;", "<init>", "(Ljava/util/List;)V", "getEligibility", "()Ljava/util/List;", "component1", "copy", "describeContents", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "writeToParcel", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "dest", "Landroid/os/Parcel;", "flags", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasGuestEligibilityResponse implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DasGuestEligibilityResponse> CREATOR = new Creator();

    @NotNull
    private final List<DasEligibilityRule> eligibility;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DasGuestEligibilityResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasGuestEligibilityResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(DasEligibilityRule.CREATOR.createFromParcel(parcel));
            }
            return new DasGuestEligibilityResponse(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasGuestEligibilityResponse[] newArray(int i) {
            return new DasGuestEligibilityResponse[i];
        }
    }

    public DasGuestEligibilityResponse(@NotNull List<DasEligibilityRule> list) {
        Intrinsics.checkNotNullParameter(list, "eligibility");
        this.eligibility = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasGuestEligibilityResponse copy$default(DasGuestEligibilityResponse dasGuestEligibilityResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dasGuestEligibilityResponse.eligibility;
        }
        return dasGuestEligibilityResponse.copy(list);
    }

    @NotNull
    public final List<DasEligibilityRule> component1() {
        return this.eligibility;
    }

    @NotNull
    public final DasGuestEligibilityResponse copy(@NotNull List<DasEligibilityRule> eligibility) {
        Intrinsics.checkNotNullParameter(eligibility, "eligibility");
        return new DasGuestEligibilityResponse(eligibility);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DasGuestEligibilityResponse) && Intrinsics.areEqual(this.eligibility, ((DasGuestEligibilityResponse) other).eligibility);
    }

    @NotNull
    public final List<DasEligibilityRule> getEligibility() {
        return this.eligibility;
    }

    public int hashCode() {
        return this.eligibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasGuestEligibilityResponse(eligibility=" + this.eligibility + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<DasEligibilityRule> list = this.eligibility;
        dest.writeInt(list.size());
        Iterator<DasEligibilityRule> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
