package com.disney.wdpro.ma.orion.ui.experiences.mods.flex;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jk\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0006\u0010'\u001a\u00020(J\u0013\u0010)\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020(HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowConfig;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.PLAN_ID_KEY, "", OrionDeepLinkConstants.GUEST_IDS_KEY, "", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "", "geniePlusCompletionDeepLink", "orionFlex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;)V", "getPlanId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getOnboardedGuestIds", "getCompletionDeepLink", "getShowCloseIcon", "()Z", "getGeniePlusCompletionDeepLink", "getOrionFlex", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexModsFlowConfig implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionFlexModsFlowConfig> CREATOR = new Creator();

    @Nullable
    private final String completionDeepLink;

    @NotNull
    private final OrionFacilityInfo facilityInfo;

    @Nullable
    private final String geniePlusCompletionDeepLink;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final List<String> onboardedGuestIds;

    @Nullable
    private final OrionFlex orionFlex;

    @NotNull
    private final String planId;
    private final boolean showCloseIcon;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionFlexModsFlowConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexModsFlowConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionFlexModsFlowConfig(parcel.readString(), parcel.createStringArrayList(), OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.createStringArrayList(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readParcelable(OrionFlexModsFlowConfig.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexModsFlowConfig[] newArray(int i) {
            return new OrionFlexModsFlowConfig[i];
        }
    }

    public OrionFlexModsFlowConfig(@NotNull String str, @NotNull List<String> list, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull List<String> list2, @Nullable String str2, boolean z, @Nullable String str3, @Nullable OrionFlex orionFlex) {
        Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.PLAN_ID_KEY);
        Intrinsics.checkNotNullParameter(list, OrionDeepLinkConstants.GUEST_IDS_KEY);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(list2, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
        this.planId = str;
        this.guestIds = list;
        this.facilityInfo = orionFacilityInfo;
        this.onboardedGuestIds = list2;
        this.completionDeepLink = str2;
        this.showCloseIcon = z;
        this.geniePlusCompletionDeepLink = str3;
        this.orionFlex = orionFlex;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexModsFlowConfig copy$default(OrionFlexModsFlowConfig orionFlexModsFlowConfig, String str, List list, OrionFacilityInfo orionFacilityInfo, List list2, String str2, boolean z, String str3, OrionFlex orionFlex, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionFlexModsFlowConfig.planId;
        }
        if ((i & 2) != 0) {
            list = orionFlexModsFlowConfig.guestIds;
        }
        if ((i & 4) != 0) {
            orionFacilityInfo = orionFlexModsFlowConfig.facilityInfo;
        }
        if ((i & 8) != 0) {
            list2 = orionFlexModsFlowConfig.onboardedGuestIds;
        }
        if ((i & 16) != 0) {
            str2 = orionFlexModsFlowConfig.completionDeepLink;
        }
        if ((i & 32) != 0) {
            z = orionFlexModsFlowConfig.showCloseIcon;
        }
        if ((i & 64) != 0) {
            str3 = orionFlexModsFlowConfig.geniePlusCompletionDeepLink;
        }
        if ((i & 128) != 0) {
            orionFlex = orionFlexModsFlowConfig.orionFlex;
        }
        String str4 = str3;
        OrionFlex orionFlex2 = orionFlex;
        String str5 = str2;
        boolean z2 = z;
        return orionFlexModsFlowConfig.copy(str, list, orionFacilityInfo, list2, str5, z2, str4, orionFlex2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    @NotNull
    public final List<String> component2() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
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

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionFlex getOrionFlex() {
        return this.orionFlex;
    }

    @NotNull
    public final OrionFlexModsFlowConfig copy(@NotNull String planId, @NotNull List<String> guestIds, @NotNull OrionFacilityInfo facilityInfo, @NotNull List<String> onboardedGuestIds, @Nullable String completionDeepLink, boolean showCloseIcon, @Nullable String geniePlusCompletionDeepLink, @Nullable OrionFlex orionFlex) {
        Intrinsics.checkNotNullParameter(planId, OrionDeepLinkConstants.PLAN_ID_KEY);
        Intrinsics.checkNotNullParameter(guestIds, OrionDeepLinkConstants.GUEST_IDS_KEY);
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(onboardedGuestIds, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
        return new OrionFlexModsFlowConfig(planId, guestIds, facilityInfo, onboardedGuestIds, completionDeepLink, showCloseIcon, geniePlusCompletionDeepLink, orionFlex);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexModsFlowConfig)) {
            return false;
        }
        OrionFlexModsFlowConfig orionFlexModsFlowConfig = (OrionFlexModsFlowConfig) other;
        return Intrinsics.areEqual(this.planId, orionFlexModsFlowConfig.planId) && Intrinsics.areEqual(this.guestIds, orionFlexModsFlowConfig.guestIds) && Intrinsics.areEqual(this.facilityInfo, orionFlexModsFlowConfig.facilityInfo) && Intrinsics.areEqual(this.onboardedGuestIds, orionFlexModsFlowConfig.onboardedGuestIds) && Intrinsics.areEqual(this.completionDeepLink, orionFlexModsFlowConfig.completionDeepLink) && this.showCloseIcon == orionFlexModsFlowConfig.showCloseIcon && Intrinsics.areEqual(this.geniePlusCompletionDeepLink, orionFlexModsFlowConfig.geniePlusCompletionDeepLink) && Intrinsics.areEqual(this.orionFlex, orionFlexModsFlowConfig.orionFlex);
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

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final List<String> getOnboardedGuestIds() {
        return this.onboardedGuestIds;
    }

    @Nullable
    public final OrionFlex getOrionFlex() {
        return this.orionFlex;
    }

    @NotNull
    public final String getPlanId() {
        return this.planId;
    }

    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    public int hashCode() {
        int iHashCode = ((((((this.planId.hashCode() * 31) + this.guestIds.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + this.onboardedGuestIds.hashCode()) * 31;
        String str = this.completionDeepLink;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31;
        String str2 = this.geniePlusCompletionDeepLink;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        OrionFlex orionFlex = this.orionFlex;
        return iHashCode3 + (orionFlex != null ? orionFlex.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionFlexModsFlowConfig(planId=" + this.planId + ", guestIds=" + this.guestIds + ", facilityInfo=" + this.facilityInfo + ", onboardedGuestIds=" + this.onboardedGuestIds + ", completionDeepLink=" + this.completionDeepLink + ", showCloseIcon=" + this.showCloseIcon + ", geniePlusCompletionDeepLink=" + this.geniePlusCompletionDeepLink + ", orionFlex=" + this.orionFlex + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.planId);
        dest.writeStringList(this.guestIds);
        this.facilityInfo.writeToParcel(dest, flags);
        dest.writeStringList(this.onboardedGuestIds);
        dest.writeString(this.completionDeepLink);
        dest.writeInt(this.showCloseIcon ? 1 : 0);
        dest.writeString(this.geniePlusCompletionDeepLink);
        dest.writeParcelable(this.orionFlex, flags);
    }

    public /* synthetic */ OrionFlexModsFlowConfig(String str, List list, OrionFacilityInfo orionFacilityInfo, List list2, String str2, boolean z, String str3, OrionFlex orionFlex, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, orionFacilityInfo, list2, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : orionFlex);
    }
}
