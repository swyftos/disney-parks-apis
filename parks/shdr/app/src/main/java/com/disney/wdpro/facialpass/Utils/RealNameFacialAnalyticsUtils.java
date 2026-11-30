package com.disney.wdpro.facialpass.Utils;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tJ\"\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tJ\"\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tJ\"\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tJ\"\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tJ\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010J.\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00102\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010$\u001a\u00020\nJ.\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00102\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010$\u001a\u00020\nJ.\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00102\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010$\u001a\u00020\nJ.\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00102\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010$\u001a\u00020\nJ\u001a\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010)\u001a\u00020*J(\u0010+\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020*¨\u0006/"}, d2 = {"Lcom/disney/wdpro/facialpass/Utils/RealNameFacialAnalyticsUtils;", "", "<init>", "()V", "trackWithPageView", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "map", "", "", "trackWithCTAClick", "trackWithPopupClick", "trackWithPopView", "trackWithErrorMsg", "createReDeemInformMap", "", "createInputCodeMap", "createResendCodeMap", "createVerifyIdMap", "createVerifyIdCameraMap", "createVerifyFaceMap", "createVerifyFaceChildMap", "createVerifyFaceCameraMap", "createVerifyFaceChildCameraMap", "createVerificationFinishMap", "createRedeemSuccessMap", "createOptInInFormMap", "createOptOutInFormMap", "createOptInPhotoInFormMap", "createOptOutPhotoInFormMap", "createOptInPhotoSuccessInFormMap", "createOptOutPhotoSuccessInFormMap", "createFacialOptInCameraMap", "createFacialOptOutCameraMap", "withCTAName", UIProperty.action_value, "withPopUpName", "withEntryPoint", "withErrorContent", "createOptFailedPopupMap", "isOptOut", "", "handleWebViewUrlTracking", "url", "optIn", "optOut", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RealNameFacialAnalyticsUtils {
    public static final RealNameFacialAnalyticsUtils INSTANCE = new RealNameFacialAnalyticsUtils();

    private RealNameFacialAnalyticsUtils() {
    }

    public final Map<String, String> createFacialOptInCameraMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_FACIAL_OPT_IN_PHOTO_CAMERA);
        return map;
    }

    public final Map<String, String> createFacialOptOutCameraMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_OUT);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_FACIAL_OPT_OUT_PHOTO_CAMERA);
        return map;
    }

    public final Map<String, String> createInputCodeMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_AP_REDEMPTION);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_INPUT_CODE);
        return map;
    }

    public final Map<String, String> createOptFailedPopupMap(boolean isOptOut) {
        HashMap map = new HashMap();
        map.put("screen_type", "my_binding");
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_BINDING);
        map.put("popup_name", isOptOut ? FacialPassConstants.ANALYTICS_VALUE_OPT_OUT_FAILED : FacialPassConstants.ANALYTICS_VALUE_OPT_IN_FAILED);
        return map;
    }

    public final Map<String, String> createOptInInFormMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_FACIAL_OPT_IN_INFORM);
        return map;
    }

    public final Map<String, String> createOptInPhotoInFormMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_FACIAL_OPT_IN_PHOTO);
        return map;
    }

    public final Map<String, String> createOptInPhotoSuccessInFormMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_FACIAL_OPT_IN_PHOTO_SUCCESS);
        return map;
    }

    public final Map<String, String> createOptOutInFormMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_OUT);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_FACIAL_OPT_OUT_INFORM);
        return map;
    }

    public final Map<String, String> createOptOutPhotoInFormMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_OUT);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_FACIAL_OPT_OUT_PHOTO);
        return map;
    }

    public final Map<String, String> createOptOutPhotoSuccessInFormMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_OUT);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_FACIAL_OPT_OUT_PHOTO_SUCCESS);
        return map;
    }

    public final Map<String, String> createReDeemInformMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_AP_REDEMPTION);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_REDEEM_INFORM);
        return map;
    }

    public final Map<String, String> createRedeemSuccessMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_AP_REDEMPTION);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_REDEEM_SUCCESS);
        return map;
    }

    public final Map<String, String> createResendCodeMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_AP_REDEMPTION);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_RESEND_CODE);
        return map;
    }

    public final Map<String, String> createVerificationFinishMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_AP_REDEMPTION);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_VERIFY_FINISHED);
        return map;
    }

    public final Map<String, String> createVerifyFaceCameraMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_AP_REDEMPTION);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_VERIFY_FACE_CAMERA);
        return map;
    }

    public final Map<String, String> createVerifyFaceChildCameraMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_AP_REDEMPTION);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_VERIFY_FACE_CHILD_CAMERA);
        return map;
    }

    public final Map<String, String> createVerifyFaceChildMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_AP_REDEMPTION);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_VERIFY_FACE_CHILD);
        return map;
    }

    public final Map<String, String> createVerifyFaceMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_AP_REDEMPTION);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_VERIFY_FACE);
        return map;
    }

    public final Map<String, String> createVerifyIdCameraMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_AP_REDEMPTION);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_VERIFY_ID_CAMERA);
        return map;
    }

    public final Map<String, String> createVerifyIdMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FacialPassConstants.ANALYTICS_VALUE_AP_REDEMPTION);
        map.put("page_name", FacialPassConstants.ANALYTICS_VALUE_PATH_VERIFY_ID);
        return map;
    }

    public final void handleWebViewUrlTracking(AnalyticsHelper analyticsHelper, String url, boolean optIn, boolean optOut) {
        Map<String, String> mapCreateOptInInFormMap;
        Map<String, String> mapCreateOptInInFormMap2;
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.endsWith$default(url, FacialPassConstants.URL_END_WITH_PRIVACY, false, 2, (Object) null) || StringsKt.endsWith$default(url, "/privacy-policy/", false, 2, (Object) null)) {
            Intrinsics.checkNotNull(analyticsHelper);
            if (optOut) {
                mapCreateOptInInFormMap = createOptOutInFormMap();
            } else {
                mapCreateOptInInFormMap = optIn ? createOptInInFormMap() : createReDeemInformMap();
            }
            trackWithCTAClick(analyticsHelper, withCTAName(mapCreateOptInInFormMap, FacialPassConstants.ANALYTICS_VALUE_PRIVACY_POLICY));
            return;
        }
        if (StringsKt.endsWith$default(url, FacialPassConstants.URL_END_WITH_ANNUAL_PASS_RULES, false, 2, (Object) null) || StringsKt.endsWith$default(url, "/annual-pass-rules/", false, 2, (Object) null)) {
            Intrinsics.checkNotNull(analyticsHelper);
            if (optOut) {
                mapCreateOptInInFormMap2 = createOptOutInFormMap();
            } else {
                mapCreateOptInInFormMap2 = optIn ? createOptInInFormMap() : createReDeemInformMap();
            }
            trackWithCTAClick(analyticsHelper, withCTAName(mapCreateOptInInFormMap2, FacialPassConstants.ANALYTICS_VALUE_TERM_AND_RULE));
        }
    }

    public final void trackWithCTAClick(AnalyticsHelper analyticsHelper, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(map, "map");
        analyticsHelper.trackEvent("cta_click", map);
    }

    public final void trackWithErrorMsg(AnalyticsHelper analyticsHelper, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(map, "map");
        analyticsHelper.trackEvent("error_msg", map);
    }

    public final void trackWithPageView(AnalyticsHelper analyticsHelper, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(map, "map");
        analyticsHelper.trackEvent("page_view", map);
    }

    public final void trackWithPopView(AnalyticsHelper analyticsHelper, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(map, "map");
        analyticsHelper.trackEvent("popup_view", map);
    }

    public final void trackWithPopupClick(AnalyticsHelper analyticsHelper, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(map, "map");
        analyticsHelper.trackEvent("popup_click", map);
    }

    public final Map<String, String> withCTAName(Map<String, String> map, String value) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(value, "value");
        map.put("cta_name", value);
        return map;
    }

    public final Map<String, String> withEntryPoint(Map<String, String> map, String value) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(value, "value");
        map.put("entry_point", value);
        return map;
    }

    public final Map<String, String> withErrorContent(Map<String, String> map, String value) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(value, "value");
        map.put("error_content", value);
        return map;
    }

    public final Map<String, String> withPopUpName(Map<String, String> map, String value) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(value, "value");
        map.put("popup_name", value);
        return map;
    }
}
