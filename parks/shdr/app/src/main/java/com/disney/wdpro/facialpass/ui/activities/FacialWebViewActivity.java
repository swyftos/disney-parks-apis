package com.disney.wdpro.facialpass.ui.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.facialpass.ui.views.FacialWebView;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FacialWebViewActivity extends FacialPassConfirmPanelActivity {
    public static final String IMPORTANT_DETAILS_URL = "/guideHtml/supported_id_type_guide";
    public static final String LEARN_MORE_URL = "/guideHtml/learn_more";
    public static final String ONLINE_REDEMPTION_GUIDE_URL = "/guideHtml/online_redemption_guide";
    public static final String OPT_IN_PRIVACY_POLICY_URL = "/guideHtml/privacy_facial_opt_in";
    public static final String OPT_OUT_PRIVACY_POLICY_URL = "/guideHtml/privacy_facial_opt_out";
    public static final String PASS_ACTIVATION_PRIVACY_POLICY_URL = "/guideHtml/privacy_pass_activation";
    public static final String PHOTO_GUIDE_URL = "/guideHtml/photo_guideline";

    @Inject
    public FacialPassEnvironment facialPassEnvironment;
    public FacialWebView facialWebView;
    protected boolean isOptInConfirm;
    protected View layout;
    private RelativeLayout loader;
    public Button redeemChildrenButton;
    public Button redeemSelfButton;
    protected ImageView titleBackImageView;
    private RelativeLayout titleBar;
    protected TextView titleCenterTextView;
    private boolean isPrivacyPolicy = true;
    protected FacialPassConstants.RedeemTarget redeemTarget = FacialPassConstants.RedeemTarget.INIT;

    public static /* synthetic */ void $r8$lambda$VycK0wwv3HhDIsdNRivZ5pPaXws(FacialWebViewActivity facialWebViewActivity, View view) {
        facialWebViewActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        facialWebViewActivity.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showNetworkErrorBanner() {
        MulanBanner.from(getString(R.string.banner_service_error_right_now), this).withMessageMultiLine().cancelable().addListener(new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
            public final void onErrorBannerDismiss(String str) {
                this.f$0.finish();
            }
        }).setBannerType(MulanBanner.BannerType.ERROR).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    public void initViews() {
        if (this.layout == null) {
            this.layout = getLayoutInflater().inflate(R.layout.facial_webview_activity, (ViewGroup) null);
        }
        this.facialWebView = (FacialWebView) this.layout.findViewById(R.id.facial_webview);
        this.loader = (RelativeLayout) this.layout.findViewById(R.id.loader);
        this.redeemSelfButton = (Button) this.layout.findViewById(R.id.redeem_for_self_button);
        this.redeemChildrenButton = (Button) this.layout.findViewById(R.id.redeem_for_children_button);
        this.titleBar = (RelativeLayout) this.layout.findViewById(R.id.title_bar);
        this.titleCenterTextView = (TextView) this.layout.findViewById(com.disney.wdpro.support.R.id.titleCenterTextView);
        this.titleBackImageView = (ImageView) this.layout.findViewById(R.id.titleBackImageView);
        addViewToContainer(this.layout);
    }

    public void isPrivacyPolicy(boolean z) {
        showRedeemButton(z);
        this.isPrivacyPolicy = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        ((FacialPassComponentProvider) getApplication()).getFacialPassComponent().inject(this);
        super.onCreate(bundle);
        setListener();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        super.onDestroy();
        this.facialWebView.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.facialWebView.onBackKeyDown()) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onPause() {
        super.onPause();
        this.facialWebView.onPause();
    }

    public void onRedeemButtonClick(FacialPassConstants.RedeemTarget redeemTarget) {
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        super.onResume();
        this.facialWebView.onResume();
    }

    public void resetChildButtonTextColor(boolean z) {
        if (z) {
            if (this.isOptInConfirm && FacialPassConstants.RedeemTarget.CHILDREN == this.redeemTarget) {
                this.redeemChildrenButton.setTextColor(getResources().getColor(com.disney.wdpro.support.R.color.white));
            } else {
                this.redeemChildrenButton.setTextColor(getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_blue_end_color));
            }
        }
    }

    public void setHeaderName(String str) {
        isPrivacyPolicy(false);
    }

    public void setListener() {
        long j = 1000;
        this.redeemSelfButton.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                FacialWebViewActivity.this.onRedeemButtonClick(FacialPassConstants.RedeemTarget.MYSELF);
            }
        });
        this.redeemChildrenButton.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity.2
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                FacialWebViewActivity.this.onRedeemButtonClick(FacialPassConstants.RedeemTarget.CHILDREN);
            }
        });
        this.facialWebView.setFacialWebViewStateInterface(new FacialWebView.FacialWebViewStateInterface() { // from class: com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity.3
            @Override // com.disney.wdpro.facialpass.ui.views.FacialWebView.FacialWebViewStateInterface
            public void onWebviewLoadError() {
                FacialWebViewActivity.this.showRedeemButton(false);
                FacialWebViewActivity.this.showNetworkErrorBanner();
            }

            @Override // com.disney.wdpro.facialpass.ui.views.FacialWebView.FacialWebViewStateInterface
            public void onWebviewLoadSuccess() {
                if (FacialWebViewActivity.this.isPrivacyPolicy) {
                    FacialWebViewActivity.this.showRedeemButton(true);
                }
            }

            @Override // com.disney.wdpro.facialpass.ui.views.FacialWebView.FacialWebViewStateInterface
            public void onWebviewLoading() {
                FacialWebViewActivity.this.showRedeemButton(false);
            }
        });
        this.facialWebView.setContentHightInterface(new FacialWebView.WebviewContentHightInterface() { // from class: com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity.4
            @Override // com.disney.wdpro.facialpass.ui.views.FacialWebView.WebviewContentHightInterface
            public void onContentHeight(int i) {
                if (i >= FacialWebViewActivity.this.facialWebView.getHeight() || i <= 0 || !FacialWebViewActivity.this.isPrivacyPolicy) {
                    return;
                }
                FacialWebViewActivity.this.setRedeemButtonEnable(true);
                FacialWebViewActivity.this.resetChildButtonTextColor(true);
            }
        });
        this.facialWebView.setOnCustomScroolChangeListener(new FacialWebView.ScrollPositionInterface() { // from class: com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity.5
            @Override // com.disney.wdpro.facialpass.ui.views.FacialWebView.ScrollPositionInterface
            public void onScrollChanged(boolean z) {
                if (!z) {
                    FacialWebViewActivity.this.setRedeemButtonEnable(false);
                    FacialWebViewActivity.this.resetChildButtonTextColor(false);
                } else if (FacialWebViewActivity.this.isPrivacyPolicy) {
                    FacialWebViewActivity.this.setRedeemButtonEnable(true);
                    FacialWebViewActivity.this.resetChildButtonTextColor(true);
                }
            }
        });
    }

    protected void setLoaderVisible(boolean z) {
        this.loader.setVisibility(z ? 0 : 8);
    }

    protected void setOptInAndOptOutType(boolean z, boolean z2) {
        this.facialWebView.setOptInAndOptOutType(z, z2);
    }

    public void setRedeemButtonEnable(boolean z) {
        this.redeemSelfButton.setEnabled(z);
        this.redeemChildrenButton.setEnabled(z);
    }

    protected void setTitleBarInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.titleBar.setVisibility(0);
        TextView textView = this.titleCenterTextView;
        if (textView != null) {
            textView.setText(str);
        }
        this.titleBackImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacialWebViewActivity.$r8$lambda$VycK0wwv3HhDIsdNRivZ5pPaXws(this.f$0, view);
            }
        });
    }

    public void showRedeemButton(boolean z) {
        this.redeemSelfButton.setVisibility(z ? 0 : 8);
        this.redeemChildrenButton.setVisibility(z ? 0 : 8);
    }
}
