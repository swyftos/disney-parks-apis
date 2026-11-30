package com.disney.wdpro.facialpass.ui.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.FacialAnalyticsUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class FacialPassConfirmPanelActivity extends BaseActivity {
    private FrameLayout contentContainer;

    private void initConfirmPanel() {
        this.contentContainer = (FrameLayout) findViewById(R.id.fragment_container);
    }

    public void addViewToContainer(View view) {
        this.contentContainer.addView(view);
    }

    protected void initViews() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        trackBackAction();
        finish();
        overridePendingTransition(com.disney.wdpro.support.R.anim.do_nothing, com.disney.wdpro.support.R.anim.slide_out_to_right);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(null);
        setContentView(R.layout.pass_base_activity);
        initConfirmPanel();
        initViews();
    }

    public void trackBackAction() {
        this.analyticsHelper.trackAction(FacialAnalyticsUtils.ACTION_BACK, FacialAnalyticsUtils.LINK_CATEGORY_APACTIVATION);
    }

    public void trackCancelAction() {
        this.analyticsHelper.trackAction("YesCancel", FacialAnalyticsUtils.LINK_CATEGORY_APACTIVATION);
    }

    protected void trackDismiss() {
        this.analyticsHelper.trackAction("Dismiss", FacialAnalyticsUtils.LINK_CATEGORY_APACTIVATION);
    }

    public void trackGoBackAction() {
        this.analyticsHelper.trackAction("NoGoBack", FacialAnalyticsUtils.LINK_CATEGORY_APACTIVATION);
    }

    public void trackScreenLoadState() {
    }
}
