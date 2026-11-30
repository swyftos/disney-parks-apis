package com.disney.wdpro.hybrid_framework.utils;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.hybrid_framework.ui.analytics.EasyLoginConstants;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ \u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\tJ\u001e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/utils/HybridTrackManager;", "", "<init>", "()V", "trackWithRegisterAndLogin", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "businessCode", "", "trackWithStartEasyLoginPage", "trackWithLoginTokenFailed", "trackWithEasyLoginFailed", "reason", "trackWithEasyLoginSuccess", "register", "", "getEntryPoint", "Companion", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HybridTrackManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile HybridTrackManager instance;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/utils/HybridTrackManager$Companion;", "", "<init>", "()V", "instance", "Lcom/disney/wdpro/hybrid_framework/utils/HybridTrackManager;", "getInstance", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HybridTrackManager getInstance() {
            HybridTrackManager hybridTrackManager;
            HybridTrackManager hybridTrackManager2 = HybridTrackManager.instance;
            if (hybridTrackManager2 != null) {
                return hybridTrackManager2;
            }
            synchronized (this) {
                hybridTrackManager = HybridTrackManager.instance;
                if (hybridTrackManager == null) {
                    hybridTrackManager = new HybridTrackManager();
                    HybridTrackManager.instance = hybridTrackManager;
                }
            }
            return hybridTrackManager;
        }
    }

    private final String getEntryPoint(String businessCode) {
        if (businessCode.length() <= 0) {
            return EasyLoginConstants.LOGIN_ENTRY_POINT;
        }
        return "SHDR_APP_Android_" + businessCode;
    }

    public final void trackWithEasyLoginFailed(AnalyticsHelper analyticsHelper, String businessCode, String reason) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(businessCode, "businessCode");
        analyticsHelper.trackEvent(EasyLoginConstants.KEY_LOGIN_RESULT, MapsKt.mapOf(TuplesKt.to(EasyLoginConstants.KEY_LOGIN_TYPE, EasyLoginConstants.EASY_LOGIN), TuplesKt.to(EasyLoginConstants.KEY_LOGIN_ACCOUNT, "mobile"), TuplesKt.to(EasyLoginConstants.KEY_FACED_ENABLE, "false"), TuplesKt.to(EasyLoginConstants.KEY_IS_SUCCESS, "no"), TuplesKt.to(EasyLoginConstants.KEY_FAIL_REASON, reason), TuplesKt.to("entry_point", getEntryPoint(businessCode))));
        analyticsHelper.trackEvent("error_msg", MapsKt.mapOf(TuplesKt.to("screen_type", EasyLoginConstants.REGISTER_AND_LOGIN), TuplesKt.to("page_name", EasyLoginConstants.TOOL_EASY_LOGIN), TuplesKt.to("error_content", reason)));
    }

    public final void trackWithEasyLoginSuccess(AnalyticsHelper analyticsHelper, String businessCode, boolean register) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(businessCode, "businessCode");
        if (register) {
            analyticsHelper.trackEvent(EasyLoginConstants.KEY_REGISTRATION, MapsKt.mapOf(TuplesKt.to("entry_point", getEntryPoint(businessCode))));
        } else {
            analyticsHelper.trackEvent(EasyLoginConstants.KEY_LOGIN_RESULT, MapsKt.mapOf(TuplesKt.to(EasyLoginConstants.KEY_LOGIN_TYPE, EasyLoginConstants.EASY_LOGIN), TuplesKt.to(EasyLoginConstants.KEY_LOGIN_ACCOUNT, "mobile"), TuplesKt.to(EasyLoginConstants.KEY_FACED_ENABLE, "false"), TuplesKt.to(EasyLoginConstants.KEY_IS_SUCCESS, "yes"), TuplesKt.to(EasyLoginConstants.KEY_FAIL_REASON, EasyLoginConstants.NA), TuplesKt.to("entry_point", getEntryPoint(businessCode))));
        }
    }

    public final void trackWithLoginTokenFailed(AnalyticsHelper analyticsHelper, String businessCode) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(businessCode, "businessCode");
        analyticsHelper.trackEvent(EasyLoginConstants.KEY_LOGIN_RESULT, MapsKt.mapOf(TuplesKt.to(EasyLoginConstants.KEY_LOGIN_TYPE, EasyLoginConstants.EASY_LOGIN), TuplesKt.to(EasyLoginConstants.KEY_LOGIN_ACCOUNT, "mobile"), TuplesKt.to(EasyLoginConstants.KEY_FACED_ENABLE, "false"), TuplesKt.to(EasyLoginConstants.KEY_IS_SUCCESS, "no"), TuplesKt.to(EasyLoginConstants.KEY_FAIL_REASON, EasyLoginConstants.SDK_VERIFY_FAILED), TuplesKt.to("entry_point", getEntryPoint(businessCode))));
        analyticsHelper.trackEvent("error_msg", MapsKt.mapOf(TuplesKt.to("screen_type", EasyLoginConstants.REGISTER_AND_LOGIN), TuplesKt.to("page_name", EasyLoginConstants.TOOL_EASY_LOGIN), TuplesKt.to("error_content", EasyLoginConstants.SDK_VERIFY_FAILED)));
    }

    public final void trackWithRegisterAndLogin(AnalyticsHelper analyticsHelper, String businessCode) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(businessCode, "businessCode");
        analyticsHelper.trackEvent(EasyLoginConstants.REGISTER_AND_LOGIN, MapsKt.mapOf(TuplesKt.to("screen_type", EasyLoginConstants.REGISTER_AND_LOGIN), TuplesKt.to("page_name", EasyLoginConstants.TOOL_EASY_LOGIN), TuplesKt.to("entry_point", getEntryPoint(businessCode))));
    }

    public final void trackWithStartEasyLoginPage(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        analyticsHelper.trackEvent("page_view", MapsKt.mapOf(TuplesKt.to("screen_type", EasyLoginConstants.REGISTER_AND_LOGIN), TuplesKt.to("page_name", EasyLoginConstants.TOOL_EASY_LOGIN)));
    }
}
