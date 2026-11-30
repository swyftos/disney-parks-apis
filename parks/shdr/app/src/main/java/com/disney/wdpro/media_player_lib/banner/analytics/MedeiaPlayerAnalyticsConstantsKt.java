package com.disney.wdpro.media_player_lib.banner.analytics;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.google.common.collect.Maps;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class MedeiaPlayerAnalyticsConstantsKt {
    public static final void analyticsImageViewEvent(AnalyticsHelper analyticsHelper, BannerDataBean bannerDataBean, String position) {
        Intrinsics.checkNotNullParameter(position, "position");
        if (bannerDataBean == null || bannerDataBean.getViewType() != BannerMediaType.IMAGE || analyticsHelper == null) {
            return;
        }
        String entityType = bannerDataBean.getEntityType();
        String facilityId = bannerDataBean.getFacilityId();
        Map.Entry entryImmutableEntry = Maps.immutableEntry("page_name", buildFinderDetailPageName(entityType, facilityId != null ? splitFacilityId(facilityId) : null));
        String facilityId2 = bannerDataBean.getFacilityId();
        analyticsHelper.trackEvent("image_view", entryImmutableEntry, Maps.immutableEntry("facility_id", facilityId2 != null ? splitFacilityId(facilityId2) : null), Maps.immutableEntry("screen_type", bannerDataBean.getScreenType()), Maps.immutableEntry("image_id", ""), Maps.immutableEntry("image_url", bannerDataBean.getUrl()), Maps.immutableEntry("image_order", position));
    }

    public static final void analyticsVideoStartPlay(AnalyticsHelper analyticsHelper, BannerDataBean bannerDataBean) {
        String facilityId;
        String facilityId2;
        if (analyticsHelper != null) {
            analyticsHelper.trackEvent("video_view_start", Maps.immutableEntry("facility_id", (bannerDataBean == null || (facilityId2 = bannerDataBean.getFacilityId()) == null) ? null : splitFacilityId(facilityId2)), Maps.immutableEntry("page_name", buildFinderDetailPageName(bannerDataBean != null ? bannerDataBean.getEntityType() : null, (bannerDataBean == null || (facilityId = bannerDataBean.getFacilityId()) == null) ? null : splitFacilityId(facilityId))), Maps.immutableEntry("screen_type", bannerDataBean != null ? bannerDataBean.getScreenType() : null), Maps.immutableEntry("video_name", bannerDataBean != null ? bannerDataBean.getVideoName() : null), Maps.immutableEntry("video_url", bannerDataBean != null ? bannerDataBean.getUrl() : null));
        }
    }

    public static final void analyticsVideoStopPlayEvent(AnalyticsHelper analyticsHelper, BannerDataBean bannerDataBean) {
        String facilityId;
        String facilityId2;
        if (analyticsHelper != null) {
            analyticsHelper.trackEvent("video_view_end", Maps.immutableEntry("page_name", buildFinderDetailPageName(bannerDataBean != null ? bannerDataBean.getEntityType() : null, (bannerDataBean == null || (facilityId2 = bannerDataBean.getFacilityId()) == null) ? null : splitFacilityId(facilityId2))), Maps.immutableEntry("facility_id", (bannerDataBean == null || (facilityId = bannerDataBean.getFacilityId()) == null) ? null : splitFacilityId(facilityId)), Maps.immutableEntry("screen_type", bannerDataBean != null ? bannerDataBean.getScreenType() : null), Maps.immutableEntry("video_name", bannerDataBean != null ? bannerDataBean.getVideoName() : null), Maps.immutableEntry("video_url", bannerDataBean != null ? bannerDataBean.getUrl() : null), Maps.immutableEntry("video_complete_percentage", bannerDataBean != null ? formatVideoCompletePercentage(bannerDataBean.getVideoCompletePercentage()) : null));
        }
    }

    public static final String buildFinderDetailPageName(String str, String str2) {
        return "content/finder/" + str + "/" + str2;
    }

    public static final String formatVideoCompletePercentage(int i) {
        if (i < 25) {
            return "0%";
        }
        if (25 <= i && i < 50) {
            return "25%";
        }
        if (50 > i || i >= 75) {
            return (76 > i || i >= 99) ? "100%" : "75%";
        }
        return "50%";
    }

    public static final boolean isStartPlayVideo(BannerDataBean trackBannerDataBean) {
        Intrinsics.checkNotNullParameter(trackBannerDataBean, "trackBannerDataBean");
        return Intrinsics.areEqual(trackBannerDataBean.isVideoStartPlayTrack(), Boolean.TRUE);
    }

    public static final boolean isVideoPlayCompleted(BannerDataBean bannerDataBean) {
        return Intrinsics.areEqual(bannerDataBean != null ? formatVideoCompletePercentage(bannerDataBean.getVideoCompletePercentage()) : null, "100%");
    }

    public static final String splitFacilityId(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        if (!StringsKt.contains$default((CharSequence) facilityId, (CharSequence) Constants.SEMICOLON_STRING, false, 2, (Object) null)) {
            return facilityId;
        }
        String strSubstring = facilityId.substring(0, StringsKt.indexOf$default((CharSequence) facilityId, Constants.SEMICOLON_STRING, 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
