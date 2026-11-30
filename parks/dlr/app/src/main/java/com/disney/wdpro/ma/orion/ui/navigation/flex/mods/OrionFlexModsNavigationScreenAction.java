package com.disney.wdpro.ma.orion.ui.navigation.flex.mods;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModificationType;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsNavData;
import com.disney.wdpro.ma.support.navigation.ScreenAction;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationScreenAction;", "Lcom/disney/wdpro/ma/support/navigation/ScreenAction;", "Landroid/os/Parcelable;", "<init>", "()V", "EntitlementSelectedForModification", "GuestReadyToReview", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationScreenAction$EntitlementSelectedForModification;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationScreenAction$GuestReadyToReview;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionFlexModsNavigationScreenAction implements ScreenAction, Parcelable {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JS\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\"HÖ\u0001J\t\u0010'\u001a\u00020\u0006HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationScreenAction$EntitlementSelectedForModification;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationScreenAction;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.GUEST_IDS_KEY, "", "", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, OrionDeepLinkConstants.PLAN_ID_KEY, OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "", "orionFlex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getGuestIds", "()Ljava/util/List;", "getOnboardedGuestIds", "getPlanId", "()Ljava/lang/String;", "getShowCloseIcon", "()Z", "getOrionFlex", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EntitlementSelectedForModification extends OrionFlexModsNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<EntitlementSelectedForModification> CREATOR = new Creator();

        @NotNull
        private final OrionFacilityInfo facilityInfo;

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
        public static final class Creator implements Parcelable.Creator<EntitlementSelectedForModification> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EntitlementSelectedForModification createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new EntitlementSelectedForModification(OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readString(), parcel.readInt() != 0, parcel.readParcelable(EntitlementSelectedForModification.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EntitlementSelectedForModification[] newArray(int i) {
                return new EntitlementSelectedForModification[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EntitlementSelectedForModification(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull List<String> list, @NotNull List<String> list2, @NotNull String str, boolean z, @Nullable OrionFlex orionFlex) {
            super(null);
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(list, OrionDeepLinkConstants.GUEST_IDS_KEY);
            Intrinsics.checkNotNullParameter(list2, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
            Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.PLAN_ID_KEY);
            this.facilityInfo = orionFacilityInfo;
            this.guestIds = list;
            this.onboardedGuestIds = list2;
            this.planId = str;
            this.showCloseIcon = z;
            this.orionFlex = orionFlex;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EntitlementSelectedForModification copy$default(EntitlementSelectedForModification entitlementSelectedForModification, OrionFacilityInfo orionFacilityInfo, List list, List list2, String str, boolean z, OrionFlex orionFlex, int i, Object obj) {
            if ((i & 1) != 0) {
                orionFacilityInfo = entitlementSelectedForModification.facilityInfo;
            }
            if ((i & 2) != 0) {
                list = entitlementSelectedForModification.guestIds;
            }
            if ((i & 4) != 0) {
                list2 = entitlementSelectedForModification.onboardedGuestIds;
            }
            if ((i & 8) != 0) {
                str = entitlementSelectedForModification.planId;
            }
            if ((i & 16) != 0) {
                z = entitlementSelectedForModification.showCloseIcon;
            }
            if ((i & 32) != 0) {
                orionFlex = entitlementSelectedForModification.orionFlex;
            }
            boolean z2 = z;
            OrionFlex orionFlex2 = orionFlex;
            return entitlementSelectedForModification.copy(orionFacilityInfo, list, list2, str, z2, orionFlex2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final List<String> component2() {
            return this.guestIds;
        }

        @NotNull
        public final List<String> component3() {
            return this.onboardedGuestIds;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPlanId() {
            return this.planId;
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
        public final EntitlementSelectedForModification copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull List<String> guestIds, @NotNull List<String> onboardedGuestIds, @NotNull String planId, boolean showCloseIcon, @Nullable OrionFlex orionFlex) {
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(guestIds, OrionDeepLinkConstants.GUEST_IDS_KEY);
            Intrinsics.checkNotNullParameter(onboardedGuestIds, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
            Intrinsics.checkNotNullParameter(planId, OrionDeepLinkConstants.PLAN_ID_KEY);
            return new EntitlementSelectedForModification(facilityInfo, guestIds, onboardedGuestIds, planId, showCloseIcon, orionFlex);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntitlementSelectedForModification)) {
                return false;
            }
            EntitlementSelectedForModification entitlementSelectedForModification = (EntitlementSelectedForModification) other;
            return Intrinsics.areEqual(this.facilityInfo, entitlementSelectedForModification.facilityInfo) && Intrinsics.areEqual(this.guestIds, entitlementSelectedForModification.guestIds) && Intrinsics.areEqual(this.onboardedGuestIds, entitlementSelectedForModification.onboardedGuestIds) && Intrinsics.areEqual(this.planId, entitlementSelectedForModification.planId) && this.showCloseIcon == entitlementSelectedForModification.showCloseIcon && Intrinsics.areEqual(this.orionFlex, entitlementSelectedForModification.orionFlex);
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
            int iHashCode = ((((((((this.facilityInfo.hashCode() * 31) + this.guestIds.hashCode()) * 31) + this.onboardedGuestIds.hashCode()) * 31) + this.planId.hashCode()) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31;
            OrionFlex orionFlex = this.orionFlex;
            return iHashCode + (orionFlex == null ? 0 : orionFlex.hashCode());
        }

        @NotNull
        public String toString() {
            return "EntitlementSelectedForModification(facilityInfo=" + this.facilityInfo + ", guestIds=" + this.guestIds + ", onboardedGuestIds=" + this.onboardedGuestIds + ", planId=" + this.planId + ", showCloseIcon=" + this.showCloseIcon + ", orionFlex=" + this.orionFlex + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.facilityInfo.writeToParcel(dest, flags);
            dest.writeStringList(this.guestIds);
            dest.writeStringList(this.onboardedGuestIds);
            dest.writeString(this.planId);
            dest.writeInt(this.showCloseIcon ? 1 : 0);
            dest.writeParcelable(this.orionFlex, flags);
        }
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\t\u0010/\u001a\u00020\u0011HÆ\u0003J\t\u00100\u001a\u00020\u0013HÆ\u0003Jw\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0006\u00102\u001a\u000203J\u0013\u00104\u001a\u00020\u000f2\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000203HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u000203R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006>"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationScreenAction$GuestReadyToReview;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationScreenAction;", OrionDeepLinkConstants.EXPERIENCE_ID_KEY, "", OrionDeepLinkConstants.GUEST_IDS_KEY, "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", "modificationType", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "completionDeeplink", "geniePlusCompletionDeepLink", "isOnboarded", "", "originalPlan", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData$OrionFlexOriginalPlanData;", "orionFlex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData$OrionFlexOriginalPlanData;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;)V", "getExperienceId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getAvailTime", "()Ljava/time/LocalTime;", "getModificationType", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getCompletionDeeplink", "getGeniePlusCompletionDeepLink", "()Z", "getOriginalPlan", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData$OrionFlexOriginalPlanData;", "getOrionFlex", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuestReadyToReview extends OrionFlexModsNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<GuestReadyToReview> CREATOR = new Creator();

        @NotNull
        private final LocalTime availTime;

        @Nullable
        private final String completionDeeplink;

        @NotNull
        private final String experienceId;

        @NotNull
        private final OrionFacilityInfo facilityInfo;

        @Nullable
        private final String geniePlusCompletionDeepLink;

        @NotNull
        private final List<String> guestIds;
        private final boolean isOnboarded;

        @NotNull
        private final OrionFlexModificationType modificationType;

        @NotNull
        private final OrionFlexModsReviewDetailsNavData.OrionFlexOriginalPlanData originalPlan;

        @NotNull
        private final OrionFlex orionFlex;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GuestReadyToReview> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GuestReadyToReview createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new GuestReadyToReview(parcel.readString(), parcel.createStringArrayList(), (LocalTime) parcel.readSerializable(), OrionFlexModificationType.valueOf(parcel.readString()), OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readInt() != 0, OrionFlexModsReviewDetailsNavData.OrionFlexOriginalPlanData.CREATOR.createFromParcel(parcel), parcel.readParcelable(GuestReadyToReview.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GuestReadyToReview[] newArray(int i) {
                return new GuestReadyToReview[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GuestReadyToReview(@NotNull String str, @NotNull List<String> list, @NotNull LocalTime localTime, @NotNull OrionFlexModificationType orionFlexModificationType, @NotNull OrionFacilityInfo orionFacilityInfo, @Nullable String str2, @Nullable String str3, boolean z, @NotNull OrionFlexModsReviewDetailsNavData.OrionFlexOriginalPlanData orionFlexOriginalPlanData, @NotNull OrionFlex orionFlex) {
            super(null);
            Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.EXPERIENCE_ID_KEY);
            Intrinsics.checkNotNullParameter(list, OrionDeepLinkConstants.GUEST_IDS_KEY);
            Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(orionFlexModificationType, "modificationType");
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(orionFlexOriginalPlanData, "originalPlan");
            Intrinsics.checkNotNullParameter(orionFlex, "orionFlex");
            this.experienceId = str;
            this.guestIds = list;
            this.availTime = localTime;
            this.modificationType = orionFlexModificationType;
            this.facilityInfo = orionFacilityInfo;
            this.completionDeeplink = str2;
            this.geniePlusCompletionDeepLink = str3;
            this.isOnboarded = z;
            this.originalPlan = orionFlexOriginalPlanData;
            this.orionFlex = orionFlex;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GuestReadyToReview copy$default(GuestReadyToReview guestReadyToReview, String str, List list, LocalTime localTime, OrionFlexModificationType orionFlexModificationType, OrionFacilityInfo orionFacilityInfo, String str2, String str3, boolean z, OrionFlexModsReviewDetailsNavData.OrionFlexOriginalPlanData orionFlexOriginalPlanData, OrionFlex orionFlex, int i, Object obj) {
            if ((i & 1) != 0) {
                str = guestReadyToReview.experienceId;
            }
            if ((i & 2) != 0) {
                list = guestReadyToReview.guestIds;
            }
            if ((i & 4) != 0) {
                localTime = guestReadyToReview.availTime;
            }
            if ((i & 8) != 0) {
                orionFlexModificationType = guestReadyToReview.modificationType;
            }
            if ((i & 16) != 0) {
                orionFacilityInfo = guestReadyToReview.facilityInfo;
            }
            if ((i & 32) != 0) {
                str2 = guestReadyToReview.completionDeeplink;
            }
            if ((i & 64) != 0) {
                str3 = guestReadyToReview.geniePlusCompletionDeepLink;
            }
            if ((i & 128) != 0) {
                z = guestReadyToReview.isOnboarded;
            }
            if ((i & 256) != 0) {
                orionFlexOriginalPlanData = guestReadyToReview.originalPlan;
            }
            if ((i & 512) != 0) {
                orionFlex = guestReadyToReview.orionFlex;
            }
            OrionFlexModsReviewDetailsNavData.OrionFlexOriginalPlanData orionFlexOriginalPlanData2 = orionFlexOriginalPlanData;
            OrionFlex orionFlex2 = orionFlex;
            String str4 = str3;
            boolean z2 = z;
            OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
            String str5 = str2;
            return guestReadyToReview.copy(str, list, localTime, orionFlexModificationType, orionFacilityInfo2, str5, str4, z2, orionFlexOriginalPlanData2, orionFlex2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExperienceId() {
            return this.experienceId;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final OrionFlex getOrionFlex() {
            return this.orionFlex;
        }

        @NotNull
        public final List<String> component2() {
            return this.guestIds;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionFlexModificationType getModificationType() {
            return this.modificationType;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCompletionDeeplink() {
            return this.completionDeeplink;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getGeniePlusCompletionDeepLink() {
            return this.geniePlusCompletionDeepLink;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final OrionFlexModsReviewDetailsNavData.OrionFlexOriginalPlanData getOriginalPlan() {
            return this.originalPlan;
        }

        @NotNull
        public final GuestReadyToReview copy(@NotNull String experienceId, @NotNull List<String> guestIds, @NotNull LocalTime availTime, @NotNull OrionFlexModificationType modificationType, @NotNull OrionFacilityInfo facilityInfo, @Nullable String completionDeeplink, @Nullable String geniePlusCompletionDeepLink, boolean isOnboarded, @NotNull OrionFlexModsReviewDetailsNavData.OrionFlexOriginalPlanData originalPlan, @NotNull OrionFlex orionFlex) {
            Intrinsics.checkNotNullParameter(experienceId, OrionDeepLinkConstants.EXPERIENCE_ID_KEY);
            Intrinsics.checkNotNullParameter(guestIds, OrionDeepLinkConstants.GUEST_IDS_KEY);
            Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(modificationType, "modificationType");
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(originalPlan, "originalPlan");
            Intrinsics.checkNotNullParameter(orionFlex, "orionFlex");
            return new GuestReadyToReview(experienceId, guestIds, availTime, modificationType, facilityInfo, completionDeeplink, geniePlusCompletionDeepLink, isOnboarded, originalPlan, orionFlex);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestReadyToReview)) {
                return false;
            }
            GuestReadyToReview guestReadyToReview = (GuestReadyToReview) other;
            return Intrinsics.areEqual(this.experienceId, guestReadyToReview.experienceId) && Intrinsics.areEqual(this.guestIds, guestReadyToReview.guestIds) && Intrinsics.areEqual(this.availTime, guestReadyToReview.availTime) && this.modificationType == guestReadyToReview.modificationType && Intrinsics.areEqual(this.facilityInfo, guestReadyToReview.facilityInfo) && Intrinsics.areEqual(this.completionDeeplink, guestReadyToReview.completionDeeplink) && Intrinsics.areEqual(this.geniePlusCompletionDeepLink, guestReadyToReview.geniePlusCompletionDeepLink) && this.isOnboarded == guestReadyToReview.isOnboarded && Intrinsics.areEqual(this.originalPlan, guestReadyToReview.originalPlan) && Intrinsics.areEqual(this.orionFlex, guestReadyToReview.orionFlex);
        }

        @NotNull
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        public final String getCompletionDeeplink() {
            return this.completionDeeplink;
        }

        @NotNull
        public final String getExperienceId() {
            return this.experienceId;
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
        public final OrionFlexModificationType getModificationType() {
            return this.modificationType;
        }

        @NotNull
        public final OrionFlexModsReviewDetailsNavData.OrionFlexOriginalPlanData getOriginalPlan() {
            return this.originalPlan;
        }

        @NotNull
        public final OrionFlex getOrionFlex() {
            return this.orionFlex;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.experienceId.hashCode() * 31) + this.guestIds.hashCode()) * 31) + this.availTime.hashCode()) * 31) + this.modificationType.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31;
            String str = this.completionDeeplink;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.geniePlusCompletionDeepLink;
            return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isOnboarded)) * 31) + this.originalPlan.hashCode()) * 31) + this.orionFlex.hashCode();
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "GuestReadyToReview(experienceId=" + this.experienceId + ", guestIds=" + this.guestIds + ", availTime=" + this.availTime + ", modificationType=" + this.modificationType + ", facilityInfo=" + this.facilityInfo + ", completionDeeplink=" + this.completionDeeplink + ", geniePlusCompletionDeepLink=" + this.geniePlusCompletionDeepLink + ", isOnboarded=" + this.isOnboarded + ", originalPlan=" + this.originalPlan + ", orionFlex=" + this.orionFlex + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.experienceId);
            dest.writeStringList(this.guestIds);
            dest.writeSerializable(this.availTime);
            dest.writeString(this.modificationType.name());
            this.facilityInfo.writeToParcel(dest, flags);
            dest.writeString(this.completionDeeplink);
            dest.writeString(this.geniePlusCompletionDeepLink);
            dest.writeInt(this.isOnboarded ? 1 : 0);
            this.originalPlan.writeToParcel(dest, flags);
            dest.writeParcelable(this.orionFlex, flags);
        }
    }

    public /* synthetic */ OrionFlexModsNavigationScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionFlexModsNavigationScreenAction() {
    }
}
