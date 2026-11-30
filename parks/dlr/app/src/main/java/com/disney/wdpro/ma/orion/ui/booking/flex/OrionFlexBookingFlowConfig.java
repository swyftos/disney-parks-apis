package com.disney.wdpro.ma.orion.ui.booking.flex;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003JY\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0006\u0010$\u001a\u00020%J\u0013\u0010&\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020%HÖ\u0001J\t\u0010*\u001a\u00020\nHÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "Landroid/os/Parcelable;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY, "", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "geniePlusCompletionDeepLink", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;ZLjava/util/List;Ljava/lang/String;ZLjava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAvailTime", "()Ljava/time/LocalTime;", "getHasSeenIntro", "()Z", "getOnboardedGuestIds", "()Ljava/util/List;", "getCompletionDeepLink", "()Ljava/lang/String;", "getShowCloseIcon", "getGeniePlusCompletionDeepLink", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexBookingFlowConfig implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionFlexBookingFlowConfig> CREATOR = new Creator();

    @NotNull
    private final LocalTime availTime;

    @Nullable
    private final String completionDeepLink;

    @NotNull
    private final OrionFacilityInfo facilityInfo;

    @Nullable
    private final String geniePlusCompletionDeepLink;
    private final boolean hasSeenIntro;

    @NotNull
    private final List<String> onboardedGuestIds;
    private final boolean showCloseIcon;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionFlexBookingFlowConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexBookingFlowConfig createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            OrionFacilityInfo orionFacilityInfoCreateFromParcel = OrionFacilityInfo.CREATOR.createFromParcel(parcel);
            LocalTime localTime = (LocalTime) parcel.readSerializable();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z2 = true;
                z = true;
            } else {
                z = true;
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            boolean z3 = z;
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                z3 = false;
            }
            return new OrionFlexBookingFlowConfig(orionFacilityInfoCreateFromParcel, localTime, z2, arrayListCreateStringArrayList, string, z3, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexBookingFlowConfig[] newArray(int i) {
            return new OrionFlexBookingFlowConfig[i];
        }
    }

    public OrionFlexBookingFlowConfig(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull LocalTime localTime, boolean z, @NotNull List<String> list, @Nullable String str, boolean z2, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
        Intrinsics.checkNotNullParameter(list, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
        this.facilityInfo = orionFacilityInfo;
        this.availTime = localTime;
        this.hasSeenIntro = z;
        this.onboardedGuestIds = list;
        this.completionDeepLink = str;
        this.showCloseIcon = z2;
        this.geniePlusCompletionDeepLink = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexBookingFlowConfig copy$default(OrionFlexBookingFlowConfig orionFlexBookingFlowConfig, OrionFacilityInfo orionFacilityInfo, LocalTime localTime, boolean z, List list, String str, boolean z2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            orionFacilityInfo = orionFlexBookingFlowConfig.facilityInfo;
        }
        if ((i & 2) != 0) {
            localTime = orionFlexBookingFlowConfig.availTime;
        }
        if ((i & 4) != 0) {
            z = orionFlexBookingFlowConfig.hasSeenIntro;
        }
        if ((i & 8) != 0) {
            list = orionFlexBookingFlowConfig.onboardedGuestIds;
        }
        if ((i & 16) != 0) {
            str = orionFlexBookingFlowConfig.completionDeepLink;
        }
        if ((i & 32) != 0) {
            z2 = orionFlexBookingFlowConfig.showCloseIcon;
        }
        if ((i & 64) != 0) {
            str2 = orionFlexBookingFlowConfig.geniePlusCompletionDeepLink;
        }
        boolean z3 = z2;
        String str3 = str2;
        String str4 = str;
        boolean z4 = z;
        return orionFlexBookingFlowConfig.copy(orionFacilityInfo, localTime, z4, list, str4, z3, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasSeenIntro() {
        return this.hasSeenIntro;
    }

    @NotNull
    public final List<String> component4() {
        return this.onboardedGuestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGeniePlusCompletionDeepLink() {
        return this.geniePlusCompletionDeepLink;
    }

    @NotNull
    public final OrionFlexBookingFlowConfig copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull LocalTime availTime, boolean hasSeenIntro, @NotNull List<String> onboardedGuestIds, @Nullable String completionDeepLink, boolean showCloseIcon, @Nullable String geniePlusCompletionDeepLink) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
        Intrinsics.checkNotNullParameter(onboardedGuestIds, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
        return new OrionFlexBookingFlowConfig(facilityInfo, availTime, hasSeenIntro, onboardedGuestIds, completionDeepLink, showCloseIcon, geniePlusCompletionDeepLink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexBookingFlowConfig)) {
            return false;
        }
        OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = (OrionFlexBookingFlowConfig) other;
        return Intrinsics.areEqual(this.facilityInfo, orionFlexBookingFlowConfig.facilityInfo) && Intrinsics.areEqual(this.availTime, orionFlexBookingFlowConfig.availTime) && this.hasSeenIntro == orionFlexBookingFlowConfig.hasSeenIntro && Intrinsics.areEqual(this.onboardedGuestIds, orionFlexBookingFlowConfig.onboardedGuestIds) && Intrinsics.areEqual(this.completionDeepLink, orionFlexBookingFlowConfig.completionDeepLink) && this.showCloseIcon == orionFlexBookingFlowConfig.showCloseIcon && Intrinsics.areEqual(this.geniePlusCompletionDeepLink, orionFlexBookingFlowConfig.geniePlusCompletionDeepLink);
    }

    @NotNull
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @Nullable
    public final String getGeniePlusCompletionDeepLink() {
        return this.geniePlusCompletionDeepLink;
    }

    public final boolean getHasSeenIntro() {
        return this.hasSeenIntro;
    }

    @NotNull
    public final List<String> getOnboardedGuestIds() {
        return this.onboardedGuestIds;
    }

    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    public int hashCode() {
        int iHashCode = ((((((this.facilityInfo.hashCode() * 31) + this.availTime.hashCode()) * 31) + Boolean.hashCode(this.hasSeenIntro)) * 31) + this.onboardedGuestIds.hashCode()) * 31;
        String str = this.completionDeepLink;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31;
        String str2 = this.geniePlusCompletionDeepLink;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionFlexBookingFlowConfig(facilityInfo=" + this.facilityInfo + ", availTime=" + this.availTime + ", hasSeenIntro=" + this.hasSeenIntro + ", onboardedGuestIds=" + this.onboardedGuestIds + ", completionDeepLink=" + this.completionDeepLink + ", showCloseIcon=" + this.showCloseIcon + ", geniePlusCompletionDeepLink=" + this.geniePlusCompletionDeepLink + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.facilityInfo.writeToParcel(dest, flags);
        dest.writeSerializable(this.availTime);
        dest.writeInt(this.hasSeenIntro ? 1 : 0);
        dest.writeStringList(this.onboardedGuestIds);
        dest.writeString(this.completionDeepLink);
        dest.writeInt(this.showCloseIcon ? 1 : 0);
        dest.writeString(this.geniePlusCompletionDeepLink);
    }

    public /* synthetic */ OrionFlexBookingFlowConfig(OrionFacilityInfo orionFacilityInfo, LocalTime localTime, boolean z, List list, String str, boolean z2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(orionFacilityInfo, localTime, z, list, (i & 16) != 0 ? null : str, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? null : str2);
    }
}
