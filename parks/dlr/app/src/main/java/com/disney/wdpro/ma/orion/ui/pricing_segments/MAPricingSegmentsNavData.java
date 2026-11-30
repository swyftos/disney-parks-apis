package com.disney.wdpro.ma.orion.ui.pricing_segments;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u000bHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0013\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u001bHÖ\u0001J\t\u0010 \u001a\u00020\u0006HÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0014¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsNavData;", "Landroid/os/Parcelable;", "segments", "", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "completionDeeplink", "", "ineligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "isOnboarded", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Z)V", "getSegments", "()Ljava/util/List;", "getCompletionDeeplink", "()Ljava/lang/String;", "getIneligibleGuests", "()Ljava/util/Set;", "()Z", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAPricingSegmentsNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<MAPricingSegmentsNavData> CREATOR = new Creator();

    @Nullable
    private final String completionDeeplink;

    @NotNull
    private final Set<OrionGuestModel> ineligibleGuests;
    private final boolean isOnboarded;

    @NotNull
    private final List<MAPricingSegmentsSectionData> segments;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MAPricingSegmentsNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAPricingSegmentsNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(MAPricingSegmentsSectionData.CREATOR.createFromParcel(parcel));
            }
            String string = parcel.readString();
            int i3 = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            return new MAPricingSegmentsNavData(arrayList, string, linkedHashSet, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAPricingSegmentsNavData[] newArray(int i) {
            return new MAPricingSegmentsNavData[i];
        }
    }

    public MAPricingSegmentsNavData(@NotNull List<MAPricingSegmentsSectionData> list, @Nullable String str, @NotNull Set<OrionGuestModel> set, boolean z) {
        Intrinsics.checkNotNullParameter(list, "segments");
        Intrinsics.checkNotNullParameter(set, "ineligibleGuests");
        this.segments = list;
        this.completionDeeplink = str;
        this.ineligibleGuests = set;
        this.isOnboarded = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAPricingSegmentsNavData copy$default(MAPricingSegmentsNavData mAPricingSegmentsNavData, List list, String str, Set set, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mAPricingSegmentsNavData.segments;
        }
        if ((i & 2) != 0) {
            str = mAPricingSegmentsNavData.completionDeeplink;
        }
        if ((i & 4) != 0) {
            set = mAPricingSegmentsNavData.ineligibleGuests;
        }
        if ((i & 8) != 0) {
            z = mAPricingSegmentsNavData.isOnboarded;
        }
        return mAPricingSegmentsNavData.copy(list, str, set, z);
    }

    @NotNull
    public final List<MAPricingSegmentsSectionData> component1() {
        return this.segments;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @NotNull
    public final Set<OrionGuestModel> component3() {
        return this.ineligibleGuests;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsOnboarded() {
        return this.isOnboarded;
    }

    @NotNull
    public final MAPricingSegmentsNavData copy(@NotNull List<MAPricingSegmentsSectionData> segments, @Nullable String completionDeeplink, @NotNull Set<OrionGuestModel> ineligibleGuests, boolean isOnboarded) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        return new MAPricingSegmentsNavData(segments, completionDeeplink, ineligibleGuests, isOnboarded);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPricingSegmentsNavData)) {
            return false;
        }
        MAPricingSegmentsNavData mAPricingSegmentsNavData = (MAPricingSegmentsNavData) other;
        return Intrinsics.areEqual(this.segments, mAPricingSegmentsNavData.segments) && Intrinsics.areEqual(this.completionDeeplink, mAPricingSegmentsNavData.completionDeeplink) && Intrinsics.areEqual(this.ineligibleGuests, mAPricingSegmentsNavData.ineligibleGuests) && this.isOnboarded == mAPricingSegmentsNavData.isOnboarded;
    }

    @Nullable
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @NotNull
    public final Set<OrionGuestModel> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @NotNull
    public final List<MAPricingSegmentsSectionData> getSegments() {
        return this.segments;
    }

    public int hashCode() {
        int iHashCode = this.segments.hashCode() * 31;
        String str = this.completionDeeplink;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ineligibleGuests.hashCode()) * 31) + Boolean.hashCode(this.isOnboarded);
    }

    public final boolean isOnboarded() {
        return this.isOnboarded;
    }

    @NotNull
    public String toString() {
        return "MAPricingSegmentsNavData(segments=" + this.segments + ", completionDeeplink=" + this.completionDeeplink + ", ineligibleGuests=" + this.ineligibleGuests + ", isOnboarded=" + this.isOnboarded + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<MAPricingSegmentsSectionData> list = this.segments;
        dest.writeInt(list.size());
        Iterator<MAPricingSegmentsSectionData> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeString(this.completionDeeplink);
        Set<OrionGuestModel> set = this.ineligibleGuests;
        dest.writeInt(set.size());
        Iterator<OrionGuestModel> it2 = set.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.isOnboarded ? 1 : 0);
    }
}
