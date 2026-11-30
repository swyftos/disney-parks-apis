package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModificationType;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001>Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\t\u0010/\u001a\u00020\u0011HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0013HÆ\u0003Jy\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0006\u00102\u001a\u000203J\u0013\u00104\u001a\u00020\u000f2\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000203HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u000203R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006?"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.EXPERIENCE_ID_KEY, "", OrionDeepLinkConstants.GUEST_IDS_KEY, "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", "modificationType", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "completionDeeplink", "geniePlusCompletionDeepLink", "isOnboarded", "", "originalPlan", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData$OrionFlexOriginalPlanData;", "orionFlex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData$OrionFlexOriginalPlanData;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;)V", "getExperienceId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getAvailTime", "()Ljava/time/LocalTime;", "getModificationType", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getCompletionDeeplink", "getGeniePlusCompletionDeepLink", "()Z", "getOriginalPlan", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData$OrionFlexOriginalPlanData;", "getOrionFlex", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "OrionFlexOriginalPlanData", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexModsReviewDetailsNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionFlexModsReviewDetailsNavData> CREATOR = new Creator();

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
    private final OrionFlexOriginalPlanData originalPlan;

    @Nullable
    private final OrionFlex orionFlex;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionFlexModsReviewDetailsNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexModsReviewDetailsNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionFlexModsReviewDetailsNavData(parcel.readString(), parcel.createStringArrayList(), (LocalTime) parcel.readSerializable(), OrionFlexModificationType.valueOf(parcel.readString()), OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readInt() != 0, OrionFlexOriginalPlanData.CREATOR.createFromParcel(parcel), parcel.readParcelable(OrionFlexModsReviewDetailsNavData.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexModsReviewDetailsNavData[] newArray(int i) {
            return new OrionFlexModsReviewDetailsNavData[i];
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData$OrionFlexOriginalPlanData;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.PLAN_ID_KEY, "", "facilityDbId", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlanId", "()Ljava/lang/String;", "getFacilityDbId", "getImageUrl", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexOriginalPlanData implements Parcelable {
        public static final int $stable = 0;

        @NotNull
        public static final Parcelable.Creator<OrionFlexOriginalPlanData> CREATOR = new Creator();

        @NotNull
        private final String facilityDbId;

        @Nullable
        private final String imageUrl;

        @NotNull
        private final String planId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionFlexOriginalPlanData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionFlexOriginalPlanData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrionFlexOriginalPlanData(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionFlexOriginalPlanData[] newArray(int i) {
                return new OrionFlexOriginalPlanData[i];
            }
        }

        public OrionFlexOriginalPlanData(@NotNull String str, @NotNull String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.PLAN_ID_KEY);
            Intrinsics.checkNotNullParameter(str2, "facilityDbId");
            this.planId = str;
            this.facilityDbId = str2;
            this.imageUrl = str3;
        }

        public static /* synthetic */ OrionFlexOriginalPlanData copy$default(OrionFlexOriginalPlanData orionFlexOriginalPlanData, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionFlexOriginalPlanData.planId;
            }
            if ((i & 2) != 0) {
                str2 = orionFlexOriginalPlanData.facilityDbId;
            }
            if ((i & 4) != 0) {
                str3 = orionFlexOriginalPlanData.imageUrl;
            }
            return orionFlexOriginalPlanData.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPlanId() {
            return this.planId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFacilityDbId() {
            return this.facilityDbId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        @NotNull
        public final OrionFlexOriginalPlanData copy(@NotNull String planId, @NotNull String facilityDbId, @Nullable String imageUrl) {
            Intrinsics.checkNotNullParameter(planId, OrionDeepLinkConstants.PLAN_ID_KEY);
            Intrinsics.checkNotNullParameter(facilityDbId, "facilityDbId");
            return new OrionFlexOriginalPlanData(planId, facilityDbId, imageUrl);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexOriginalPlanData)) {
                return false;
            }
            OrionFlexOriginalPlanData orionFlexOriginalPlanData = (OrionFlexOriginalPlanData) other;
            return Intrinsics.areEqual(this.planId, orionFlexOriginalPlanData.planId) && Intrinsics.areEqual(this.facilityDbId, orionFlexOriginalPlanData.facilityDbId) && Intrinsics.areEqual(this.imageUrl, orionFlexOriginalPlanData.imageUrl);
        }

        @NotNull
        public final String getFacilityDbId() {
            return this.facilityDbId;
        }

        @Nullable
        public final String getImageUrl() {
            return this.imageUrl;
        }

        @NotNull
        public final String getPlanId() {
            return this.planId;
        }

        public int hashCode() {
            int iHashCode = ((this.planId.hashCode() * 31) + this.facilityDbId.hashCode()) * 31;
            String str = this.imageUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OrionFlexOriginalPlanData(planId=" + this.planId + ", facilityDbId=" + this.facilityDbId + ", imageUrl=" + this.imageUrl + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.planId);
            dest.writeString(this.facilityDbId);
            dest.writeString(this.imageUrl);
        }
    }

    public OrionFlexModsReviewDetailsNavData(@NotNull String str, @NotNull List<String> list, @NotNull LocalTime localTime, @NotNull OrionFlexModificationType orionFlexModificationType, @NotNull OrionFacilityInfo orionFacilityInfo, @Nullable String str2, @Nullable String str3, boolean z, @NotNull OrionFlexOriginalPlanData orionFlexOriginalPlanData, @Nullable OrionFlex orionFlex) {
        Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.EXPERIENCE_ID_KEY);
        Intrinsics.checkNotNullParameter(list, OrionDeepLinkConstants.GUEST_IDS_KEY);
        Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
        Intrinsics.checkNotNullParameter(orionFlexModificationType, "modificationType");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(orionFlexOriginalPlanData, "originalPlan");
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
    public static /* synthetic */ OrionFlexModsReviewDetailsNavData copy$default(OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData, String str, List list, LocalTime localTime, OrionFlexModificationType orionFlexModificationType, OrionFacilityInfo orionFacilityInfo, String str2, String str3, boolean z, OrionFlexOriginalPlanData orionFlexOriginalPlanData, OrionFlex orionFlex, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionFlexModsReviewDetailsNavData.experienceId;
        }
        if ((i & 2) != 0) {
            list = orionFlexModsReviewDetailsNavData.guestIds;
        }
        if ((i & 4) != 0) {
            localTime = orionFlexModsReviewDetailsNavData.availTime;
        }
        if ((i & 8) != 0) {
            orionFlexModificationType = orionFlexModsReviewDetailsNavData.modificationType;
        }
        if ((i & 16) != 0) {
            orionFacilityInfo = orionFlexModsReviewDetailsNavData.facilityInfo;
        }
        if ((i & 32) != 0) {
            str2 = orionFlexModsReviewDetailsNavData.completionDeeplink;
        }
        if ((i & 64) != 0) {
            str3 = orionFlexModsReviewDetailsNavData.geniePlusCompletionDeepLink;
        }
        if ((i & 128) != 0) {
            z = orionFlexModsReviewDetailsNavData.isOnboarded;
        }
        if ((i & 256) != 0) {
            orionFlexOriginalPlanData = orionFlexModsReviewDetailsNavData.originalPlan;
        }
        if ((i & 512) != 0) {
            orionFlex = orionFlexModsReviewDetailsNavData.orionFlex;
        }
        OrionFlexOriginalPlanData orionFlexOriginalPlanData2 = orionFlexOriginalPlanData;
        OrionFlex orionFlex2 = orionFlex;
        String str4 = str3;
        boolean z2 = z;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        String str5 = str2;
        return orionFlexModsReviewDetailsNavData.copy(str, list, localTime, orionFlexModificationType, orionFacilityInfo2, str5, str4, z2, orionFlexOriginalPlanData2, orionFlex2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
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
    public final OrionFlexOriginalPlanData getOriginalPlan() {
        return this.originalPlan;
    }

    @NotNull
    public final OrionFlexModsReviewDetailsNavData copy(@NotNull String experienceId, @NotNull List<String> guestIds, @NotNull LocalTime availTime, @NotNull OrionFlexModificationType modificationType, @NotNull OrionFacilityInfo facilityInfo, @Nullable String completionDeeplink, @Nullable String geniePlusCompletionDeepLink, boolean isOnboarded, @NotNull OrionFlexOriginalPlanData originalPlan, @Nullable OrionFlex orionFlex) {
        Intrinsics.checkNotNullParameter(experienceId, OrionDeepLinkConstants.EXPERIENCE_ID_KEY);
        Intrinsics.checkNotNullParameter(guestIds, OrionDeepLinkConstants.GUEST_IDS_KEY);
        Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
        Intrinsics.checkNotNullParameter(modificationType, "modificationType");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(originalPlan, "originalPlan");
        return new OrionFlexModsReviewDetailsNavData(experienceId, guestIds, availTime, modificationType, facilityInfo, completionDeeplink, geniePlusCompletionDeepLink, isOnboarded, originalPlan, orionFlex);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexModsReviewDetailsNavData)) {
            return false;
        }
        OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData = (OrionFlexModsReviewDetailsNavData) other;
        return Intrinsics.areEqual(this.experienceId, orionFlexModsReviewDetailsNavData.experienceId) && Intrinsics.areEqual(this.guestIds, orionFlexModsReviewDetailsNavData.guestIds) && Intrinsics.areEqual(this.availTime, orionFlexModsReviewDetailsNavData.availTime) && this.modificationType == orionFlexModsReviewDetailsNavData.modificationType && Intrinsics.areEqual(this.facilityInfo, orionFlexModsReviewDetailsNavData.facilityInfo) && Intrinsics.areEqual(this.completionDeeplink, orionFlexModsReviewDetailsNavData.completionDeeplink) && Intrinsics.areEqual(this.geniePlusCompletionDeepLink, orionFlexModsReviewDetailsNavData.geniePlusCompletionDeepLink) && this.isOnboarded == orionFlexModsReviewDetailsNavData.isOnboarded && Intrinsics.areEqual(this.originalPlan, orionFlexModsReviewDetailsNavData.originalPlan) && Intrinsics.areEqual(this.orionFlex, orionFlexModsReviewDetailsNavData.orionFlex);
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
    public final OrionFlexOriginalPlanData getOriginalPlan() {
        return this.originalPlan;
    }

    @Nullable
    public final OrionFlex getOrionFlex() {
        return this.orionFlex;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.experienceId.hashCode() * 31) + this.guestIds.hashCode()) * 31) + this.availTime.hashCode()) * 31) + this.modificationType.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31;
        String str = this.completionDeeplink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.geniePlusCompletionDeepLink;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isOnboarded)) * 31) + this.originalPlan.hashCode()) * 31;
        OrionFlex orionFlex = this.orionFlex;
        return iHashCode3 + (orionFlex != null ? orionFlex.hashCode() : 0);
    }

    public final boolean isOnboarded() {
        return this.isOnboarded;
    }

    @NotNull
    public String toString() {
        return "OrionFlexModsReviewDetailsNavData(experienceId=" + this.experienceId + ", guestIds=" + this.guestIds + ", availTime=" + this.availTime + ", modificationType=" + this.modificationType + ", facilityInfo=" + this.facilityInfo + ", completionDeeplink=" + this.completionDeeplink + ", geniePlusCompletionDeepLink=" + this.geniePlusCompletionDeepLink + ", isOnboarded=" + this.isOnboarded + ", originalPlan=" + this.originalPlan + ", orionFlex=" + this.orionFlex + ")";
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
