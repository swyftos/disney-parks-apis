package com.disney.wdpro.ma.das.cms.dynamicdata.dashboard;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "badgeIcon", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "experienceTypeLabel", "returnTimeLabel", "returnBetweenLabel", "registeredGuestQualifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBadgeIcon", "()Ljava/lang/String;", "getExperienceTypeLabel", "getReturnTimeLabel", "getReturnBetweenLabel", "getRegisteredGuestQualifier", "component1", "component2", "component3", "component4", "component5", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasDashboardCardContent {

    @NotNull
    private final String badgeIcon;

    @NotNull
    private final String experienceTypeLabel;

    @NotNull
    private final String registeredGuestQualifier;

    @NotNull
    private final String returnBetweenLabel;

    @NotNull
    private final String returnTimeLabel;

    public DasDashboardCardContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "badgeIcon");
        Intrinsics.checkNotNullParameter(str2, "experienceTypeLabel");
        Intrinsics.checkNotNullParameter(str3, "returnTimeLabel");
        Intrinsics.checkNotNullParameter(str4, "returnBetweenLabel");
        Intrinsics.checkNotNullParameter(str5, "registeredGuestQualifier");
        this.badgeIcon = str;
        this.experienceTypeLabel = str2;
        this.returnTimeLabel = str3;
        this.returnBetweenLabel = str4;
        this.registeredGuestQualifier = str5;
    }

    public static /* synthetic */ DasDashboardCardContent copy$default(DasDashboardCardContent dasDashboardCardContent, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasDashboardCardContent.badgeIcon;
        }
        if ((i & 2) != 0) {
            str2 = dasDashboardCardContent.experienceTypeLabel;
        }
        if ((i & 4) != 0) {
            str3 = dasDashboardCardContent.returnTimeLabel;
        }
        if ((i & 8) != 0) {
            str4 = dasDashboardCardContent.returnBetweenLabel;
        }
        if ((i & 16) != 0) {
            str5 = dasDashboardCardContent.registeredGuestQualifier;
        }
        String str6 = str5;
        String str7 = str3;
        return dasDashboardCardContent.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBadgeIcon() {
        return this.badgeIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExperienceTypeLabel() {
        return this.experienceTypeLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReturnTimeLabel() {
        return this.returnTimeLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReturnBetweenLabel() {
        return this.returnBetweenLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRegisteredGuestQualifier() {
        return this.registeredGuestQualifier;
    }

    @NotNull
    public final DasDashboardCardContent copy(@NotNull String badgeIcon, @NotNull String experienceTypeLabel, @NotNull String returnTimeLabel, @NotNull String returnBetweenLabel, @NotNull String registeredGuestQualifier) {
        Intrinsics.checkNotNullParameter(badgeIcon, "badgeIcon");
        Intrinsics.checkNotNullParameter(experienceTypeLabel, "experienceTypeLabel");
        Intrinsics.checkNotNullParameter(returnTimeLabel, "returnTimeLabel");
        Intrinsics.checkNotNullParameter(returnBetweenLabel, "returnBetweenLabel");
        Intrinsics.checkNotNullParameter(registeredGuestQualifier, "registeredGuestQualifier");
        return new DasDashboardCardContent(badgeIcon, experienceTypeLabel, returnTimeLabel, returnBetweenLabel, registeredGuestQualifier);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasDashboardCardContent)) {
            return false;
        }
        DasDashboardCardContent dasDashboardCardContent = (DasDashboardCardContent) other;
        return Intrinsics.areEqual(this.badgeIcon, dasDashboardCardContent.badgeIcon) && Intrinsics.areEqual(this.experienceTypeLabel, dasDashboardCardContent.experienceTypeLabel) && Intrinsics.areEqual(this.returnTimeLabel, dasDashboardCardContent.returnTimeLabel) && Intrinsics.areEqual(this.returnBetweenLabel, dasDashboardCardContent.returnBetweenLabel) && Intrinsics.areEqual(this.registeredGuestQualifier, dasDashboardCardContent.registeredGuestQualifier);
    }

    @NotNull
    public final String getBadgeIcon() {
        return this.badgeIcon;
    }

    @NotNull
    public final String getExperienceTypeLabel() {
        return this.experienceTypeLabel;
    }

    @NotNull
    public final String getRegisteredGuestQualifier() {
        return this.registeredGuestQualifier;
    }

    @NotNull
    public final String getReturnBetweenLabel() {
        return this.returnBetweenLabel;
    }

    @NotNull
    public final String getReturnTimeLabel() {
        return this.returnTimeLabel;
    }

    public int hashCode() {
        return (((((((this.badgeIcon.hashCode() * 31) + this.experienceTypeLabel.hashCode()) * 31) + this.returnTimeLabel.hashCode()) * 31) + this.returnBetweenLabel.hashCode()) * 31) + this.registeredGuestQualifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasDashboardCardContent(badgeIcon=" + this.badgeIcon + ", experienceTypeLabel=" + this.experienceTypeLabel + ", returnTimeLabel=" + this.returnTimeLabel + ", returnBetweenLabel=" + this.returnBetweenLabel + ", registeredGuestQualifier=" + this.registeredGuestQualifier + ")";
    }
}
