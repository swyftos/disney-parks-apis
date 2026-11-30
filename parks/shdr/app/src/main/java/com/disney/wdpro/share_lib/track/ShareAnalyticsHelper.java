package com.disney.wdpro.share_lib.track;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.share_lib.entity.ShareDataType;
import com.google.common.collect.Maps;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tJ$\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tJ.\u0010\u000e\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/share_lib/track/ShareAnalyticsHelper;", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "analyticsShareBtnClickTrack", "", "screenType", "", "pageName", "sharePopupShowsUpTrack", "shareType", "Lcom/disney/wdpro/share_lib/entity/ShareDataType;", "shareMenuButtonClickTrack", "ctaName", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShareAnalyticsHelper {
    private final AnalyticsHelper analyticsHelper;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShareDataType.values().length];
            try {
                iArr[ShareDataType.MY_PLAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ShareAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
    }

    public final void analyticsShareBtnClickTrack(String screenType, String pageName) {
        this.analyticsHelper.trackEvent("cta_click", Maps.immutableEntry("screen_type", screenType), Maps.immutableEntry("page_name", pageName), Maps.immutableEntry("cta_name", "external_share"));
    }

    public final void shareMenuButtonClickTrack(ShareDataType shareType, String screenType, String pageName, String ctaName) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if ((shareType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[shareType.ordinal()]) == 1) {
            if (screenType == null) {
                screenType = "";
            }
            linkedHashMap.put("screen_type", screenType);
            if (pageName == null) {
                pageName = "";
            }
            linkedHashMap.put("page_name", pageName);
            linkedHashMap.put("popup_name", "share");
            if (ctaName == null) {
                ctaName = "";
            }
            linkedHashMap.put("cta_name", ctaName);
            str = "popup_click";
        } else {
            if (screenType == null) {
                screenType = "";
            }
            linkedHashMap.put("screen_type", screenType);
            if (pageName == null) {
                pageName = "";
            }
            linkedHashMap.put("page_name", pageName);
            if (ctaName == null) {
                ctaName = "";
            }
            linkedHashMap.put("cta_name", ctaName);
            str = ShareAnalyticsConstants.EXTERNAL_SHARE_CLICK_EVENT;
        }
        this.analyticsHelper.trackEvent(str, linkedHashMap);
    }

    public final void sharePopupShowsUpTrack(ShareDataType shareType, String screenType, String pageName) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if ((shareType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[shareType.ordinal()]) == 1) {
            if (screenType == null) {
                screenType = "";
            }
            linkedHashMap.put("screen_type", screenType);
            if (pageName == null) {
                pageName = "";
            }
            linkedHashMap.put("page_name", pageName);
            linkedHashMap.put("popup_name", "share");
            str = "popup_view";
        } else {
            if (screenType == null) {
                screenType = "";
            }
            linkedHashMap.put("screen_type", screenType);
            if (pageName == null) {
                pageName = "";
            }
            linkedHashMap.put("page_name", pageName);
            str = ShareAnalyticsConstants.EXTERNAL_SHARE_VIEW_EVENT;
        }
        this.analyticsHelper.trackEvent(str, linkedHashMap);
    }
}
