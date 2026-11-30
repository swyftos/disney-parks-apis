package com.disney.wdpro.facialpass.Utils;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.facialpass.ui.activities.FacialWebViewWithHeaderActivity;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facialpass/Utils/FacialDeeplinkUtils;", "", "<init>", "()V", "LEARN_MORE", "", "PASS", "jumpToHybridView", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "facialPassEnvironment", "Lcom/disney/wdpro/facialpass/service/FacialPassEnvironment;", UIProperty.action_value, "context", "Landroid/content/Context;", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialDeeplinkUtils {
    public static final FacialDeeplinkUtils INSTANCE = new FacialDeeplinkUtils();
    public static final String LEARN_MORE = "toggle";
    public static final String PASS = "pass";

    private FacialDeeplinkUtils() {
    }

    public final void jumpToHybridView(AnalyticsHelper analyticsHelper, FacialPassEnvironment facialPassEnvironment, String value, Context context) {
        boolean z;
        String str;
        String str2;
        String string;
        String str3;
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(facialPassEnvironment, "facialPassEnvironment");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(value, LEARN_MORE)) {
            z = false;
            if (Intrinsics.areEqual(value, PASS)) {
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
                realNameFacialAnalyticsUtils.trackWithCTAClick(analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createReDeemInformMap(), FacialPassConstants.ANALYTICS_VALUE_HOW_TO_REDEEM));
                string = context.getResources().getString(R.string.activation_help);
                str3 = FacialPassConstants.REAL_NAME_HOW_TO_ACTIVATE_URL;
            } else {
                str = "";
                str2 = str;
            }
            context.startActivity(FacialWebViewWithHeaderActivity.createIntent(context, str, str2, z, false, true));
        }
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils2 = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils2.trackWithPopupClick(analyticsHelper, realNameFacialAnalyticsUtils2.withPopUpName(realNameFacialAnalyticsUtils2.withCTAName(realNameFacialAnalyticsUtils2.createVerificationFinishMap(), FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN_INFO), FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN));
        string = context.getResources().getString(R.string.learn_more_webview_title);
        str3 = FacialPassConstants.REAL_NAME_LEARN_MORE_URL;
        z = true;
        str2 = string;
        str = str3;
        context.startActivity(FacialWebViewWithHeaderActivity.createIntent(context, str, str2, z, false, true));
    }
}
