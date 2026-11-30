package com.disney.wdpro.commons.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.Mockable;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.localization.GlueTextModel;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GlueTextUtil.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Mockable
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0012J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0016J\u001a\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0018\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0012R\u000e\u0010\u0007\u001a\u00020\bX\u0092D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0092D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0092D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0092D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0092D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0092D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0092D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0092D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0092D¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/analytics/CrashHelper;)V", "ANALYTICS_EVENT_NAME", "", "ANALYTICS_EVENT_TYPE", "ANALYTICS_KEY", "ANALYTICS_REASON", "ANALYTICS_REASON_INVALID_KEY_FORMAT", "ANALYTICS_REASON_MISSING_KEY", "ANALYTICS_REASON_MISSING_SECTION", "BLANK", "DOT", "", "analyticsLog", "", "key", "reason", "getString", "default", "getValueForKey", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public class GlueTextUtil {
    private final String ANALYTICS_EVENT_NAME;
    private final String ANALYTICS_EVENT_TYPE;
    private final String ANALYTICS_KEY;
    private final String ANALYTICS_REASON;
    private final String ANALYTICS_REASON_INVALID_KEY_FORMAT;
    private final String ANALYTICS_REASON_MISSING_KEY;
    private final String ANALYTICS_REASON_MISSING_SECTION;
    private final String BLANK;
    private final char DOT;
    private final CrashHelper crashHelper;
    private final LiveConfigurations liveConfigurations;

    @Inject
    public GlueTextUtil(LiveConfigurations liveConfigurations, CrashHelper crashHelper) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        this.liveConfigurations = liveConfigurations;
        this.crashHelper = crashHelper;
        this.DOT = '.';
        this.BLANK = "";
        this.ANALYTICS_EVENT_TYPE = "GlueTextLocalization";
        this.ANALYTICS_EVENT_NAME = "MissingLocalizeString";
        this.ANALYTICS_KEY = "key";
        this.ANALYTICS_REASON = "reason";
        this.ANALYTICS_REASON_MISSING_KEY = "MissingKey";
        this.ANALYTICS_REASON_MISSING_SECTION = "MissingSection";
        this.ANALYTICS_REASON_INVALID_KEY_FORMAT = "InvalidKeyFormat";
    }

    public String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getValueForKey(key);
    }

    public String getString(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        String valueForKey = getValueForKey(key);
        String str2 = valueForKey;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return str == null ? this.BLANK : str;
        }
        return valueForKey;
    }

    private String getValueForKey(String key) {
        HashMap<String, Map<String, String>> glueTextMap;
        if (key == null) {
            return this.BLANK;
        }
        String str = key;
        String str2 = null;
        if (!StringsKt.contains$default(str, this.DOT, false, 2, (Object) null)) {
            analyticsLog(key, this.ANALYTICS_REASON_INVALID_KEY_FORMAT);
            return this.BLANK;
        }
        List listSplit$default = StringsKt.split$default(str, new char[]{this.DOT}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            analyticsLog(key, this.ANALYTICS_REASON_INVALID_KEY_FORMAT);
            return this.BLANK;
        }
        GlueTextModel glueTextModel = this.liveConfigurations.getGlueTextModel();
        if (glueTextModel != null && (glueTextMap = glueTextModel.getGlueTextMap()) != null) {
            Intrinsics.checkNotNullExpressionValue(glueTextMap, "glueTextMap");
            Map<String, String> map = glueTextMap.get(listSplit$default.get(0));
            if (map == null || map.isEmpty()) {
                analyticsLog(key, this.ANALYTICS_REASON_MISSING_SECTION);
            } else {
                String str3 = (String) listSplit$default.get(1);
                if (map.containsKey(str3)) {
                    str2 = map.get(str3);
                } else {
                    analyticsLog(key, this.ANALYTICS_REASON_MISSING_KEY);
                }
            }
        }
        String str4 = str2;
        return str4 == null ? this.BLANK : str4;
    }

    private boolean analyticsLog(String key, String reason) {
        return this.crashHelper.recordCustomEvent(this.ANALYTICS_EVENT_TYPE, this.ANALYTICS_EVENT_NAME, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(this.ANALYTICS_KEY, key), TuplesKt.to(this.ANALYTICS_REASON, reason)}));
    }
}
