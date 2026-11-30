package com.disney.wdpro.mstemplate.utils;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tJ\"\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tJ.\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\r2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u000e\u001a\u00020\nJ$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nJ$\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mstemplate/utils/TemplateAnalyticsUtils;", "", "<init>", "()V", "trackWithPageView", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "map", "", "", "trackWithCTAClick", "withCTAName", "", UIProperty.action_value, "createTemplateStatusMap", "status", "name", "createTemplateExportingMap", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TemplateAnalyticsUtils {
    public static final TemplateAnalyticsUtils INSTANCE = new TemplateAnalyticsUtils();

    private TemplateAnalyticsUtils() {
    }

    public final Map createTemplateExportingMap(String status, String name) {
        Intrinsics.checkNotNullParameter(status, "status");
        HashMap map = new HashMap();
        map.put("screen_type", "glimmer");
        map.put("page_name", "glimmer/video_template/exporting");
        map.put("export_status", status);
        if (name == null) {
            name = "";
        }
        map.put(MyPlanTrackingConstants.MYPLAN_TEMPLATE_NAME_KEY, name);
        return map;
    }

    public final Map createTemplateStatusMap(String status, String name) {
        Intrinsics.checkNotNullParameter(status, "status");
        HashMap map = new HashMap();
        map.put("screen_type", "glimmer");
        map.put("page_name", "glimmer/video_template");
        map.put("template_status", status);
        if (name == null) {
            name = "";
        }
        map.put(MyPlanTrackingConstants.MYPLAN_TEMPLATE_NAME_KEY, name);
        return map;
    }

    public final void trackWithCTAClick(AnalyticsHelper analyticsHelper, Map map) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(map, "map");
        analyticsHelper.trackEvent("cta_click", map);
    }

    public final void trackWithPageView(AnalyticsHelper analyticsHelper, Map map) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(map, "map");
        analyticsHelper.trackEvent("page_view", map);
    }

    public final Map withCTAName(Map map, String value) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(value, "value");
        map.put("cta_name", value);
        return map;
    }
}
