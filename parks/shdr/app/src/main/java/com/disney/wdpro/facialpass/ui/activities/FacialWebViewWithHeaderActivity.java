package com.disney.wdpro.facialpass.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.Utils.FacialAnalyticsUtils;
import com.disney.wdpro.facialpass.Utils.FacialUrlManager;
import com.disney.wdpro.facialpass.Utils.RealNameFacialAnalyticsUtils;
import com.fort.andjni.JniLib0;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacialWebViewWithHeaderActivity extends FacialWebViewActivity {
    private static final String WEBVIEW_HEADER_NAME = "WEBVIEW_HEADER_NAME";
    private static final String WEBVIEW_URL = "WEBVIEW_URL";
    private boolean isOptIn = false;
    private boolean isOptOut = false;
    private boolean isRealNameType = false;
    private String webUrl;

    public static Intent createIntent(Context context, String str, String str2, boolean z, boolean z2) {
        return createIntent(context, str, str2, z, z2, false);
    }

    public static Intent createIntent(Context context, String str, String str2, boolean z, boolean z2, boolean z3) {
        Intent intent = new Intent(context, (Class<?>) FacialWebViewWithHeaderActivity.class);
        intent.putExtra(WEBVIEW_URL, str);
        intent.putExtra(WEBVIEW_HEADER_NAME, str2);
        intent.putExtra(FacialPassConstants.EXTRA_IS_OPT_IN, z);
        intent.putExtra(FacialPassConstants.EXTRA_IS_OPT_OUT, z2);
        intent.putExtra(FacialPassConstants.KEY_IS_REAL_NAME_TYPE, z3);
        return intent;
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity, com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        JniLib0.cV(FacialWebViewWithHeaderActivity.class, this, bundle, 15);
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        super.onResume();
        trackState(this.webUrl);
    }

    public void setParameter(String str, String str2) {
        String str3 = this.facialPassEnvironment.getFacialHtmlBaseUrl() + str + "/" + Locale.getDefault().getLanguage() + FacialPassConstants.HTML;
        if (this.isRealNameType) {
            str3 = this.facialPassEnvironment.getStaticBaseUrl() + FacialUrlManager.DYNAMIC_URL + str + Locale.getDefault().getLanguage();
        }
        this.facialWebView.load(str3);
        isPrivacyPolicy(false);
        setTitleBarInfo(str2);
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    public void trackBackAction() {
        boolean z = this.isOptIn;
        if (!z) {
            this.analyticsHelper.trackAction(FacialAnalyticsUtils.ACTION_BACK, FacialAnalyticsUtils.getLinkCategory(this.isOptOut, z));
        } else {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createOptInInFormMap(), FacialPassConstants.ANALYTICS_VALUE_PREVIOUS_STEP));
        }
    }

    public void trackState(String str) {
        String str2;
        str.getClass();
        switch (str) {
            case "facial-recognition-learn-more/":
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
                realNameFacialAnalyticsUtils.trackWithPageView(this.analyticsHelper, realNameFacialAnalyticsUtils.withEntryPoint(realNameFacialAnalyticsUtils.createOptInInFormMap(), FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN_INFO));
                break;
            case "/guideHtml/learn_more":
                this.analyticsHelper.trackStateWithSTEM(FacialAnalyticsUtils.ANALYTICS_STATE_PERMISSIONS_LEARN_MORE, FacialWebViewWithHeaderActivity.class.getSimpleName(), new HashMap());
                break;
            case "/guideHtml/photo_guideline":
                if (this.isOptOut) {
                    str2 = FacialAnalyticsUtils.ANALYTICS_OPT_OUT_PHOTO_GUIDE_LINE;
                } else {
                    str2 = this.isOptIn ? FacialAnalyticsUtils.ANALYTICS_OPT_IN_PHOTO_GUIDE_LINE : FacialAnalyticsUtils.ANALYTICS_STATE_PHOTO_GUIDE_LINES;
                }
                this.analyticsHelper.trackStateWithSTEM(str2, FacialWebViewWithHeaderActivity.class.getSimpleName(), new HashMap());
                break;
            case "/guideHtml/supported_id_type_guide":
                this.analyticsHelper.trackStateWithSTEM(FacialAnalyticsUtils.ANALYTICS_STATE_ID_INFO, FacialWebViewWithHeaderActivity.class.getSimpleName(), new HashMap());
                break;
            case "/guideHtml/online_redemption_guide":
                this.analyticsHelper.trackStateWithSTEM(FacialAnalyticsUtils.ANALYTICS_STATE_HELP, FacialWebViewWithHeaderActivity.class.getSimpleName(), new HashMap());
                break;
        }
    }
}
