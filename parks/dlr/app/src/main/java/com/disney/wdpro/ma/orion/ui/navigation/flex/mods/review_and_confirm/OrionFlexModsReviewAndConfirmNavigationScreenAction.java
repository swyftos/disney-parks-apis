package com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.services.ea.models.CreateFlexModificationOfferRequestBody;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModificationType;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsNavData;
import com.disney.wdpro.ma.support.navigation.ScreenAction;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationScreenAction;", "Lcom/disney/wdpro/ma/support/navigation/ScreenAction;", "Landroid/os/Parcelable;", "<init>", "()V", "GuestReadyToReview", "SelectionIsConfirmed", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationScreenAction$GuestReadyToReview;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationScreenAction$SelectionIsConfirmed;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionFlexModsReviewAndConfirmNavigationScreenAction implements ScreenAction, Parcelable {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\t\u0010/\u001a\u00020\u0011HÆ\u0003J\t\u00100\u001a\u00020\u0013HÆ\u0003Jw\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0006\u00102\u001a\u000203J\u0013\u00104\u001a\u00020\u000f2\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000203HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u000203R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006>"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationScreenAction$GuestReadyToReview;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationScreenAction;", OrionDeepLinkConstants.EXPERIENCE_ID_KEY, "", OrionDeepLinkConstants.GUEST_IDS_KEY, "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", "modificationType", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "completionDeeplink", "geniePlusCompletionDeepLink", "isOnboarded", "", "originalPlan", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData$OrionFlexOriginalPlanData;", "orionFlex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData$OrionFlexOriginalPlanData;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;)V", "getExperienceId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getAvailTime", "()Ljava/time/LocalTime;", "getModificationType", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getCompletionDeeplink", "getGeniePlusCompletionDeepLink", "()Z", "getOriginalPlan", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData$OrionFlexOriginalPlanData;", "getOrionFlex", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuestReadyToReview extends OrionFlexModsReviewAndConfirmNavigationScreenAction {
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

    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J\t\u00108\u001a\u00020\nHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0012HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0015HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0019HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003Jµ\u0001\u0010D\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0003HÆ\u0001J\u0006\u0010E\u001a\u00020FJ\u0013\u0010G\u001a\u00020\u00152\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0003J\t\u0010J\u001a\u00020FHÖ\u0001J\t\u0010K\u001a\u00020\u0003HÖ\u0001J\u0016\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020FR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010.R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001eR\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001e¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationScreenAction$SelectionIsConfirmed;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationScreenAction;", "activeGuestId", "", "validOn", "Ljava/time/LocalDate;", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", ServicesConstants.URL_PARAM_MENU_END_TIME, ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "attractionName", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "parkName", "parkId", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "confirmationNumber", "isOnboarded", "", OrionDeepLinkConstants.AVAIL_TIME_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "changeIndicator", "Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;", "changeDetail", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;ZLjava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;Ljava/lang/String;)V", "getActiveGuestId", "()Ljava/lang/String;", "getValidOn", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getAttractionName", "getEligibleGuests", "()Ljava/util/Set;", "getParkName", "getParkId", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getConfirmationNumber", "()Z", "getAvailTime", "getCompletionDeepLink", "getChangeIndicator", "()Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;", "getChangeDetail", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SelectionIsConfirmed extends OrionFlexModsReviewAndConfirmNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<SelectionIsConfirmed> CREATOR = new Creator();

        @Nullable
        private final String activeGuestId;

        @NotNull
        private final String attractionName;

        @Nullable
        private final LocalTime availTime;

        @NotNull
        private final String changeDetail;

        @NotNull
        private final CreateFlexModificationOfferRequestBody.ModificationType changeIndicator;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final String confirmationNumber;

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;

        @NotNull
        private final LocalTime endTime;

        @NotNull
        private final OrionFacilityInfo facilityInfo;
        private final boolean isOnboarded;

        @NotNull
        private final String parkId;

        @NotNull
        private final String parkName;

        @NotNull
        private final OrionProductType productType;

        @NotNull
        private final LocalTime startTime;

        @NotNull
        private final LocalDate validOn;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SelectionIsConfirmed> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SelectionIsConfirmed createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                LocalDate localDate = (LocalDate) parcel.readSerializable();
                LocalTime localTime = (LocalTime) parcel.readSerializable();
                LocalTime localTime2 = (LocalTime) parcel.readSerializable();
                OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
                String string2 = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                return new SelectionIsConfirmed(string, localDate, localTime, localTime2, orionProductTypeValueOf, string2, linkedHashSet, parcel.readString(), parcel.readString(), OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0, (LocalTime) parcel.readSerializable(), parcel.readString(), CreateFlexModificationOfferRequestBody.ModificationType.valueOf(parcel.readString()), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SelectionIsConfirmed[] newArray(int i) {
                return new SelectionIsConfirmed[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectionIsConfirmed(@Nullable String str, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull LocalTime localTime2, @NotNull OrionProductType orionProductType, @NotNull String str2, @NotNull Set<OrionGuestModel> set, @NotNull String str3, @NotNull String str4, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str5, boolean z, @Nullable LocalTime localTime3, @Nullable String str6, @NotNull CreateFlexModificationOfferRequestBody.ModificationType modificationType, @NotNull String str7) {
            super(null);
            Intrinsics.checkNotNullParameter(localDate, "validOn");
            Intrinsics.checkNotNullParameter(localTime, ServicesConstants.URL_PARAM_MENU_START_TIME);
            Intrinsics.checkNotNullParameter(localTime2, ServicesConstants.URL_PARAM_MENU_END_TIME);
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(str2, "attractionName");
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            Intrinsics.checkNotNullParameter(str3, "parkName");
            Intrinsics.checkNotNullParameter(str4, "parkId");
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(str5, "confirmationNumber");
            Intrinsics.checkNotNullParameter(modificationType, "changeIndicator");
            Intrinsics.checkNotNullParameter(str7, "changeDetail");
            this.activeGuestId = str;
            this.validOn = localDate;
            this.startTime = localTime;
            this.endTime = localTime2;
            this.productType = orionProductType;
            this.attractionName = str2;
            this.eligibleGuests = set;
            this.parkName = str3;
            this.parkId = str4;
            this.facilityInfo = orionFacilityInfo;
            this.confirmationNumber = str5;
            this.isOnboarded = z;
            this.availTime = localTime3;
            this.completionDeepLink = str6;
            this.changeIndicator = modificationType;
            this.changeDetail = str7;
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final CreateFlexModificationOfferRequestBody.ModificationType getChangeIndicator() {
            return this.changeIndicator;
        }

        @NotNull
        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getChangeDetail() {
            return this.changeDetail;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getValidOn() {
            return this.validOn;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalTime getEndTime() {
            return this.endTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final Set<OrionGuestModel> component7() {
            return this.eligibleGuests;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final SelectionIsConfirmed copy(@Nullable String activeGuestId, @NotNull LocalDate validOn, @NotNull LocalTime startTime, @NotNull LocalTime endTime, @NotNull OrionProductType productType, @NotNull String attractionName, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull String parkName, @NotNull String parkId, @NotNull OrionFacilityInfo facilityInfo, @NotNull String confirmationNumber, boolean isOnboarded, @Nullable LocalTime availTime, @Nullable String completionDeepLink, @NotNull CreateFlexModificationOfferRequestBody.ModificationType changeIndicator, @NotNull String changeDetail) {
            Intrinsics.checkNotNullParameter(validOn, "validOn");
            Intrinsics.checkNotNullParameter(startTime, ServicesConstants.URL_PARAM_MENU_START_TIME);
            Intrinsics.checkNotNullParameter(endTime, ServicesConstants.URL_PARAM_MENU_END_TIME);
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
            Intrinsics.checkNotNullParameter(changeIndicator, "changeIndicator");
            Intrinsics.checkNotNullParameter(changeDetail, "changeDetail");
            return new SelectionIsConfirmed(activeGuestId, validOn, startTime, endTime, productType, attractionName, eligibleGuests, parkName, parkId, facilityInfo, confirmationNumber, isOnboarded, availTime, completionDeepLink, changeIndicator, changeDetail);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectionIsConfirmed)) {
                return false;
            }
            SelectionIsConfirmed selectionIsConfirmed = (SelectionIsConfirmed) other;
            return Intrinsics.areEqual(this.activeGuestId, selectionIsConfirmed.activeGuestId) && Intrinsics.areEqual(this.validOn, selectionIsConfirmed.validOn) && Intrinsics.areEqual(this.startTime, selectionIsConfirmed.startTime) && Intrinsics.areEqual(this.endTime, selectionIsConfirmed.endTime) && this.productType == selectionIsConfirmed.productType && Intrinsics.areEqual(this.attractionName, selectionIsConfirmed.attractionName) && Intrinsics.areEqual(this.eligibleGuests, selectionIsConfirmed.eligibleGuests) && Intrinsics.areEqual(this.parkName, selectionIsConfirmed.parkName) && Intrinsics.areEqual(this.parkId, selectionIsConfirmed.parkId) && Intrinsics.areEqual(this.facilityInfo, selectionIsConfirmed.facilityInfo) && Intrinsics.areEqual(this.confirmationNumber, selectionIsConfirmed.confirmationNumber) && this.isOnboarded == selectionIsConfirmed.isOnboarded && Intrinsics.areEqual(this.availTime, selectionIsConfirmed.availTime) && Intrinsics.areEqual(this.completionDeepLink, selectionIsConfirmed.completionDeepLink) && this.changeIndicator == selectionIsConfirmed.changeIndicator && Intrinsics.areEqual(this.changeDetail, selectionIsConfirmed.changeDetail);
        }

        @Nullable
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @NotNull
        public final String getAttractionName() {
            return this.attractionName;
        }

        @Nullable
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @NotNull
        public final String getChangeDetail() {
            return this.changeDetail;
        }

        @NotNull
        public final CreateFlexModificationOfferRequestBody.ModificationType getChangeIndicator() {
            return this.changeIndicator;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @NotNull
        public final LocalTime getEndTime() {
            return this.endTime;
        }

        @NotNull
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        @NotNull
        public final LocalDate getValidOn() {
            return this.validOn;
        }

        public int hashCode() {
            String str = this.activeGuestId;
            int iHashCode = (((((((((((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.validOn.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + this.eligibleGuests.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + this.confirmationNumber.hashCode()) * 31) + Boolean.hashCode(this.isOnboarded)) * 31;
            LocalTime localTime = this.availTime;
            int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
            String str2 = this.completionDeepLink;
            return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.changeIndicator.hashCode()) * 31) + this.changeDetail.hashCode();
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "SelectionIsConfirmed(activeGuestId=" + this.activeGuestId + ", validOn=" + this.validOn + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", productType=" + this.productType + ", attractionName=" + this.attractionName + ", eligibleGuests=" + this.eligibleGuests + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", facilityInfo=" + this.facilityInfo + ", confirmationNumber=" + this.confirmationNumber + ", isOnboarded=" + this.isOnboarded + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", changeIndicator=" + this.changeIndicator + ", changeDetail=" + this.changeDetail + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.activeGuestId);
            dest.writeSerializable(this.validOn);
            dest.writeSerializable(this.startTime);
            dest.writeSerializable(this.endTime);
            dest.writeString(this.productType.name());
            dest.writeString(this.attractionName);
            Set<OrionGuestModel> set = this.eligibleGuests;
            dest.writeInt(set.size());
            Iterator<OrionGuestModel> it = set.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            dest.writeString(this.parkName);
            dest.writeString(this.parkId);
            this.facilityInfo.writeToParcel(dest, flags);
            dest.writeString(this.confirmationNumber);
            dest.writeInt(this.isOnboarded ? 1 : 0);
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            dest.writeString(this.changeIndicator.name());
            dest.writeString(this.changeDetail);
        }
    }

    public /* synthetic */ OrionFlexModsReviewAndConfirmNavigationScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionFlexModsReviewAndConfirmNavigationScreenAction() {
    }
}
