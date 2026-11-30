package com.disney.wdpro.ma.orion.ui.routing.flex.booking.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/navigation/OrionFlexBookingRoutingFragmentNavData;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY, "", "onboardedIds", "", "<init>", "(Ljava/lang/String;ZLjava/util/List;)V", "getCompletionDeepLink", "()Ljava/lang/String;", "getHasSeenIntro", "()Z", "getOnboardedIds", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexBookingRoutingFragmentNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionFlexBookingRoutingFragmentNavData> CREATOR = new Creator();

    @Nullable
    private final String completionDeepLink;
    private final boolean hasSeenIntro;

    @NotNull
    private final List<String> onboardedIds;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionFlexBookingRoutingFragmentNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexBookingRoutingFragmentNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionFlexBookingRoutingFragmentNavData(parcel.readString(), parcel.readInt() != 0, parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexBookingRoutingFragmentNavData[] newArray(int i) {
            return new OrionFlexBookingRoutingFragmentNavData[i];
        }
    }

    public OrionFlexBookingRoutingFragmentNavData(@Nullable String str, boolean z, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "onboardedIds");
        this.completionDeepLink = str;
        this.hasSeenIntro = z;
        this.onboardedIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexBookingRoutingFragmentNavData copy$default(OrionFlexBookingRoutingFragmentNavData orionFlexBookingRoutingFragmentNavData, String str, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionFlexBookingRoutingFragmentNavData.completionDeepLink;
        }
        if ((i & 2) != 0) {
            z = orionFlexBookingRoutingFragmentNavData.hasSeenIntro;
        }
        if ((i & 4) != 0) {
            list = orionFlexBookingRoutingFragmentNavData.onboardedIds;
        }
        return orionFlexBookingRoutingFragmentNavData.copy(str, z, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasSeenIntro() {
        return this.hasSeenIntro;
    }

    @NotNull
    public final List<String> component3() {
        return this.onboardedIds;
    }

    @NotNull
    public final OrionFlexBookingRoutingFragmentNavData copy(@Nullable String completionDeepLink, boolean hasSeenIntro, @NotNull List<String> onboardedIds) {
        Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
        return new OrionFlexBookingRoutingFragmentNavData(completionDeepLink, hasSeenIntro, onboardedIds);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexBookingRoutingFragmentNavData)) {
            return false;
        }
        OrionFlexBookingRoutingFragmentNavData orionFlexBookingRoutingFragmentNavData = (OrionFlexBookingRoutingFragmentNavData) other;
        return Intrinsics.areEqual(this.completionDeepLink, orionFlexBookingRoutingFragmentNavData.completionDeepLink) && this.hasSeenIntro == orionFlexBookingRoutingFragmentNavData.hasSeenIntro && Intrinsics.areEqual(this.onboardedIds, orionFlexBookingRoutingFragmentNavData.onboardedIds);
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    public final boolean getHasSeenIntro() {
        return this.hasSeenIntro;
    }

    @NotNull
    public final List<String> getOnboardedIds() {
        return this.onboardedIds;
    }

    public int hashCode() {
        String str = this.completionDeepLink;
        return ((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.hasSeenIntro)) * 31) + this.onboardedIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlexBookingRoutingFragmentNavData(completionDeepLink=" + this.completionDeepLink + ", hasSeenIntro=" + this.hasSeenIntro + ", onboardedIds=" + this.onboardedIds + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.completionDeepLink);
        dest.writeInt(this.hasSeenIntro ? 1 : 0);
        dest.writeStringList(this.onboardedIds);
    }
}
