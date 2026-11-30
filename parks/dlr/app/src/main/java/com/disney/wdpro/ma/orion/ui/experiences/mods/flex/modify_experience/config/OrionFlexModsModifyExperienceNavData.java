package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JS\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\"HÖ\u0001J\t\u0010'\u001a\u00020\u0006HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;", "Landroid/os/Parcelable;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "", OrionDeepLinkConstants.GUEST_IDS_KEY, "originalPlanId", OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "", "orionFlex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getOnboardedGuestIds", "()Ljava/util/List;", "getGuestIds", "getOriginalPlanId", "()Ljava/lang/String;", "getShowCloseIcon", "()Z", "getOrionFlex", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexModsModifyExperienceNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionFlexModsModifyExperienceNavData> CREATOR = new Creator();

    @NotNull
    private final OrionFacilityInfo facilityInfo;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final List<String> onboardedGuestIds;

    @NotNull
    private final String originalPlanId;

    @Nullable
    private final OrionFlex orionFlex;
    private final boolean showCloseIcon;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionFlexModsModifyExperienceNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexModsModifyExperienceNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionFlexModsModifyExperienceNavData(OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readString(), parcel.readInt() != 0, parcel.readParcelable(OrionFlexModsModifyExperienceNavData.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexModsModifyExperienceNavData[] newArray(int i) {
            return new OrionFlexModsModifyExperienceNavData[i];
        }
    }

    public OrionFlexModsModifyExperienceNavData(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull List<String> list, @NotNull List<String> list2, @NotNull String str, boolean z, @Nullable OrionFlex orionFlex) {
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(list, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
        Intrinsics.checkNotNullParameter(list2, OrionDeepLinkConstants.GUEST_IDS_KEY);
        Intrinsics.checkNotNullParameter(str, "originalPlanId");
        this.facilityInfo = orionFacilityInfo;
        this.onboardedGuestIds = list;
        this.guestIds = list2;
        this.originalPlanId = str;
        this.showCloseIcon = z;
        this.orionFlex = orionFlex;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexModsModifyExperienceNavData copy$default(OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData, OrionFacilityInfo orionFacilityInfo, List list, List list2, String str, boolean z, OrionFlex orionFlex, int i, Object obj) {
        if ((i & 1) != 0) {
            orionFacilityInfo = orionFlexModsModifyExperienceNavData.facilityInfo;
        }
        if ((i & 2) != 0) {
            list = orionFlexModsModifyExperienceNavData.onboardedGuestIds;
        }
        if ((i & 4) != 0) {
            list2 = orionFlexModsModifyExperienceNavData.guestIds;
        }
        if ((i & 8) != 0) {
            str = orionFlexModsModifyExperienceNavData.originalPlanId;
        }
        if ((i & 16) != 0) {
            z = orionFlexModsModifyExperienceNavData.showCloseIcon;
        }
        if ((i & 32) != 0) {
            orionFlex = orionFlexModsModifyExperienceNavData.orionFlex;
        }
        boolean z2 = z;
        OrionFlex orionFlex2 = orionFlex;
        return orionFlexModsModifyExperienceNavData.copy(orionFacilityInfo, list, list2, str, z2, orionFlex2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final List<String> component2() {
        return this.onboardedGuestIds;
    }

    @NotNull
    public final List<String> component3() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOriginalPlanId() {
        return this.originalPlanId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionFlex getOrionFlex() {
        return this.orionFlex;
    }

    @NotNull
    public final OrionFlexModsModifyExperienceNavData copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull List<String> onboardedGuestIds, @NotNull List<String> guestIds, @NotNull String originalPlanId, boolean showCloseIcon, @Nullable OrionFlex orionFlex) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(onboardedGuestIds, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
        Intrinsics.checkNotNullParameter(guestIds, OrionDeepLinkConstants.GUEST_IDS_KEY);
        Intrinsics.checkNotNullParameter(originalPlanId, "originalPlanId");
        return new OrionFlexModsModifyExperienceNavData(facilityInfo, onboardedGuestIds, guestIds, originalPlanId, showCloseIcon, orionFlex);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexModsModifyExperienceNavData)) {
            return false;
        }
        OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData = (OrionFlexModsModifyExperienceNavData) other;
        return Intrinsics.areEqual(this.facilityInfo, orionFlexModsModifyExperienceNavData.facilityInfo) && Intrinsics.areEqual(this.onboardedGuestIds, orionFlexModsModifyExperienceNavData.onboardedGuestIds) && Intrinsics.areEqual(this.guestIds, orionFlexModsModifyExperienceNavData.guestIds) && Intrinsics.areEqual(this.originalPlanId, orionFlexModsModifyExperienceNavData.originalPlanId) && this.showCloseIcon == orionFlexModsModifyExperienceNavData.showCloseIcon && Intrinsics.areEqual(this.orionFlex, orionFlexModsModifyExperienceNavData.orionFlex);
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final List<String> getOnboardedGuestIds() {
        return this.onboardedGuestIds;
    }

    @NotNull
    public final String getOriginalPlanId() {
        return this.originalPlanId;
    }

    @Nullable
    public final OrionFlex getOrionFlex() {
        return this.orionFlex;
    }

    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.facilityInfo.hashCode() * 31) + this.onboardedGuestIds.hashCode()) * 31) + this.guestIds.hashCode()) * 31) + this.originalPlanId.hashCode()) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31;
        OrionFlex orionFlex = this.orionFlex;
        return iHashCode + (orionFlex == null ? 0 : orionFlex.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionFlexModsModifyExperienceNavData(facilityInfo=" + this.facilityInfo + ", onboardedGuestIds=" + this.onboardedGuestIds + ", guestIds=" + this.guestIds + ", originalPlanId=" + this.originalPlanId + ", showCloseIcon=" + this.showCloseIcon + ", orionFlex=" + this.orionFlex + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.facilityInfo.writeToParcel(dest, flags);
        dest.writeStringList(this.onboardedGuestIds);
        dest.writeStringList(this.guestIds);
        dest.writeString(this.originalPlanId);
        dest.writeInt(this.showCloseIcon ? 1 : 0);
        dest.writeParcelable(this.orionFlex, flags);
    }
}
