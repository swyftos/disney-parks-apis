package com.disney.wdpro.facialpass.ui.activities;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.RealNameFacialAnalyticsUtils;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.FacialConfigsData;
import com.disney.wdpro.facialpass.service.models.UploadBasePhotoRequest;
import com.disney.wdpro.facialpass.service.models.tms.AnnualPassOptInInfo;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.google.common.base.Preconditions;
import com.squareup.otto.Subscribe;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class OptInFacialRecognitionActivity extends OptFacialRecognitionBaseActivity {
    public static Intent createIntent(Context context, AnnualPassOptInInfo annualPassOptInInfo, String str, FacialConfigsData facialConfigsData) {
        Preconditions.checkArgument(annualPassOptInInfo != null, "annual pass cannot be empty.");
        Intent intent = new Intent(context, (Class<?>) OptInFacialRecognitionActivity.class);
        intent.putExtra(FacialPassConstants.EXTRA_OPT_PASS, annualPassOptInInfo);
        intent.putExtra(FacialPassConstants.EXTRA_DEEPLINK_CONFIRMID, str);
        intent.putExtra(FacialPassConstants.EXTRA_FACIAL_CONFIGS, facialConfigsData);
        return intent;
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    protected boolean isOptIn() {
        return true;
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    @Subscribe
    public void onAnnualPassBackGroundResponseEvent(FacialPassManager.AnnualPassBackGroundResponseEvent annualPassBackGroundResponseEvent) {
        super.onAnnualPassBackGroundResponseEvent(annualPassBackGroundResponseEvent);
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    @Subscribe
    public void onOneOneCheckEvent(FacialPassManager.OneOneCheckResponseEvent oneOneCheckResponseEvent) {
        super.onOneOneCheckEvent(oneOneCheckResponseEvent);
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    protected void onOneOneCheckPassed() {
        this.facialPassManager.uploadBasePhoto(new UploadBasePhotoRequest(getPassUserData()));
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    @Subscribe
    public void onUploadBasePhotoEvent(FacialPassManager.BasePhotoUploadResponseEvent basePhotoUploadResponseEvent) {
        super.onUploadBasePhotoEvent(basePhotoUploadResponseEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    protected void onUploadBasePhotoSuccess() {
        super.onUploadBasePhotoSuccess();
        SharedPreferenceUtility.putBoolean(this, "isForceUpgradeWhenCallMyPlan", true);
        setResult(-1, new Intent());
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    protected void setViewContent() {
        this.titleTextView.setText(getString(R.string.opt_in_facial_recognition));
        this.takePhotoGuideTextView.setText(getString(R.string.opt_in_selfie_notice));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    protected void showOneOneCheckErrorBanner() {
        super.showOneOneCheckErrorBanner();
        new MulanStyleDialog.Builder(this).setMulanTitle(getString(R.string.banner_service_error_ticket_qr_code_title)).setMulanMessage(getString(R.string.photo_person_mismatch)).setPositiveButton(getString(R.string.facial_pass_marke_sure)).show();
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    public void trackBackAction() {
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createOptInPhotoInFormMap(), FacialPassConstants.ANALYTICS_VALUE_PREVIOUS_STEP));
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    protected void trackGuideLinePopView() {
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils.trackWithPopView(this.analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(realNameFacialAnalyticsUtils.createOptInPhotoInFormMap(), FacialPassConstants.ANALYTICS_VALUE_POPUP_PHOTO_REQUIREMENT));
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    protected void trackSubmitAction() {
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createOptInPhotoSuccessInFormMap(), FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN_CONFIRM));
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    protected void trackUploadPhotoAction() {
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createOptInPhotoInFormMap(), FacialPassConstants.ANALYTICS_VALUE_TAKE_PHOTO));
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    protected void trackWithFacePhotoView() {
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils.trackWithPageView(this.analyticsHelper, realNameFacialAnalyticsUtils.createFacialOptInCameraMap());
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    protected void trackWithPageInit() {
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils.trackWithPageView(this.analyticsHelper, realNameFacialAnalyticsUtils.createOptInPhotoInFormMap());
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity
    protected void trackWithTakePhotoSuccess() {
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils.trackWithPageView(this.analyticsHelper, realNameFacialAnalyticsUtils.createOptInPhotoSuccessInFormMap());
    }
}
