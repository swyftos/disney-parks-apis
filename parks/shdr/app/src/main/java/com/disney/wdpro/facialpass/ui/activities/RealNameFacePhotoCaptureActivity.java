package com.disney.wdpro.facialpass.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.FacialAnalyticsUtils;
import com.disney.wdpro.facialpass.Utils.ImageUtils;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.PassUserInfo;
import com.disney.wdpro.facialpass.service.models.PhotoCheckResponse;
import com.disney.wdpro.facialpass.service.models.QulityBlacklistResponse;
import com.disney.wdpro.facialpass.service.models.RealNameCameraLensArea;
import com.disney.wdpro.facialpass.ui.views.RealNameOverlayView;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.google.common.base.Preconditions;
import com.squareup.otto.Subscribe;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class RealNameFacePhotoCaptureActivity extends RealNameCameraPreviewActivity {
    private static final int PHOTO_GUIDE_REQUEST = 1;
    public static final int PROFILE_CAMERA_LENS_HEIGHT_WEIGHT = 4;
    public static final int PROFILE_CAMERA_LENS_WIDTH_WEIGHT = 3;
    public static final float PROFILE_CAMERA_MARGIN_TOP_PROPORTION = 0.314f;
    public static final float PROFILE_CAMERA_OVERLAY_SCREEN_HEIGHT_PROPORTION = 0.696f;
    public static final float PROFILE_CAMERA_OVERLAY_SCREEN_WIDTH_PROPORTION = 0.75f;
    private String confirmationId;
    private FacialPassManager facialPassManager;
    private PassUserInfo passUser;
    private String photoFileName;
    private String photoFilePath;
    private int photoQuality;
    private String visualId;

    public static Intent createIntent(Context context, String str, PassUserInfo passUserInfo, String str2, int i) {
        Preconditions.checkNotNull(str, "visualId cannot be empty.");
        Preconditions.checkNotNull(passUserInfo, "passUser cannot be empty.");
        Intent intent = new Intent(context, (Class<?>) RealNameFacePhotoCaptureActivity.class);
        intent.putExtra(FacialPassConstants.EXTRA_VISUAL_ID, str);
        intent.putExtra(FacialPassConstants.EXTRA_PASS_USER, passUserInfo);
        intent.putExtra(FacialPassConstants.EXTRA_DEEPLINK_CONFIRMID, str2);
        intent.putExtra(FacialPassConstants.EXTRA_PHOTO_QUALITY, i);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleQualityBlacklistData(QulityBlacklistResponse qulityBlacklistResponse) {
        if (FacialPassConstants.PHOTO_LOW_QULITY.equals(qulityBlacklistResponse.getQuality())) {
            trackUploadFailed();
            setUIEnabled(true);
            showErrorBannerWithAnimation(FacialPassConstants.ERROR_CHECK_SELFIE_PHOTO, getString(R.string.please_retake_photo), getString((this.isFromOptIn || this.isFromOptOut) ? R.string.photo_unclear : R.string.redeem_photo_unclear));
        } else if (qulityBlacklistResponse.isInBlacklist()) {
            trackUploadFailed();
            setUIEnabled(true);
            showErrorBannerWithAnimation(FacialPassConstants.ERROR_CHECK_SELFIE_PHOTO, getString(R.string.please_retake_photo), getString((this.isFromOptIn || this.isFromOptOut) ? R.string.photo_in_blacklist : R.string.redeem_photo_in_blacklist));
        } else {
            if (TextUtils.isEmpty(this.photoFilePath) || TextUtils.isEmpty(this.photoFileName)) {
                return;
            }
            this.sessionInstance.setRestoreMiddleSelfiePhotoName(this.photoFileName);
            this.sessionInstance.setRestoreMiddleSelfiePhotoPath(this.photoFilePath);
            setResult(this.photoFilePath, this.photoFileName, qulityBlacklistResponse.getImageQualityData(), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleQualityBlacklistExceptionError(int i) {
        if (i == 2001) {
            showErrorBanner(getString(R.string.error_occurred), getString(R.string.order_is_locked_black_list));
            return;
        }
        if (i == 2006) {
            showErrorBanner(getString(R.string.please_retake_photo), getString(R.string.selfie_photo_quality_block));
        } else if (i == 3005 || i == 3008 || i == 4001) {
            showErrorBannerWithAnimation(FacialPassConstants.ERROR_CHECK_SELFIE_PHOTO, getString(R.string.please_retake_photo), getString(R.string.photo_unclear));
        } else {
            showErrorBanner(getString(R.string.error_occurred), getString(R.string.banner_service_error_right_now));
        }
    }

    private void showErrorBanner(String str, String str2) {
        MulanBanner.from(str2, FacialPassConstants.ERROR_CHECK_SELFIE_PHOTO, this).withMessageMultiLine().withTitle(str).cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity
    /* JADX INFO: renamed from: getPassUserData */
    protected PassUserInfo getPassUser() {
        return this.passUser;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int i, int i2, Intent intent) {
        if (1 == i && -1 == i2) {
            finish();
        }
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity
    protected void onCompressImageSuccess(String str, String str2) {
        this.photoFilePath = str;
        this.photoFileName = str2;
        this.facialPassManager.checkSelfiePhoto(this.visualId, ImageUtils.getPhotoFileBytes(str, str2), this.passUser.getRequestBodyMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity, com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        this.facePhotoType = true;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            this.visualId = intent.getStringExtra(FacialPassConstants.EXTRA_VISUAL_ID);
            this.passUser = (PassUserInfo) intent.getParcelableExtra(FacialPassConstants.EXTRA_PASS_USER);
            this.isFromOptIn = intent.getBooleanExtra(FacialPassConstants.EXTRA_FROM_OPT_IN, false);
            this.isFromOptOut = intent.getBooleanExtra(FacialPassConstants.EXTRA_FROM_OPT_OUT, false);
            this.confirmationId = intent.getStringExtra(FacialPassConstants.EXTRA_DEEPLINK_CONFIRMID);
            this.photoQuality = intent.getIntExtra(FacialPassConstants.EXTRA_PHOTO_QUALITY, 70);
        }
        setVisibility(new int[]{R.id.scan_cancel_textview, R.id.switch_camera_image_view, R.id.capture_image_view}, 0);
        setTitle(getString(R.string.scan_take_profile_photo));
        setCameraFacing(1);
        setPhotoQuality(this.photoQuality);
        setGuideRectCallback(new RealNameOverlayView.GuideRectCallback() { // from class: com.disney.wdpro.facialpass.ui.activities.RealNameFacePhotoCaptureActivity.1
            @Override // com.disney.wdpro.facialpass.ui.views.RealNameOverlayView.GuideRectCallback
            public Rect getGuideRect() {
                return RealNameFacePhotoCaptureActivity.this.getCameraLensArea(new RealNameCameraLensArea.CameraLensAreaBuilder().buildProviewHolder(RealNameFacePhotoCaptureActivity.this.getOverlayHolder()).buildCameraDesignProportion(3, 4).buildScreenDesignProportion(0.75f, 0.696f).buildCameraDesignMarginTopProportion(0.314f).build(), 2);
            }
        });
        this.facialPassManager = ((FacialPassComponentProvider) getApplication()).getFacialPassComponent().getFacialPassManager();
        trackTackProfilePhotoState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onSelfiePhotoCheckResultEvent(FacialPassManager.SelfiePhotoCheckResultEvent selfiePhotoCheckResultEvent) {
        PhotoCheckResponse payload = selfiePhotoCheckResultEvent.getPayload();
        if (payload == null) {
            trackUploadFailed();
            setUIEnabled(true);
            showErrorBanner(getString(R.string.error_occurred), getString(R.string.banner_service_error_right_now));
        } else {
            if (payload.isSuccess()) {
                handleQualityBlacklistData(payload.getData());
                return;
            }
            trackUploadFailed();
            setUIEnabled(true);
            handleQualityBlacklistExceptionError(payload.getErrorCode());
        }
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    public void trackBackAction() {
        this.analyticsHelper.trackAction(FacialAnalyticsUtils.ACTION_BACK, FacialAnalyticsUtils.getLinkCategory(this.isFromOptOut, this.isFromOptIn));
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity
    public void trackTackProfilePhotoState() {
        String str;
        if (this.isFromOptOut) {
            str = FacialAnalyticsUtils.ANALYTICS_OPT_OUT_TAKE_PROFILE_PHOTO;
        } else {
            str = this.isFromOptIn ? FacialAnalyticsUtils.ANALYTICS_OPT_IN_TAKE_PROFILE_PHOTO : FacialAnalyticsUtils.ANALYTICS_STATE_TAKE_PROFILE_PHOTO;
        }
        this.analyticsHelper.trackStateWithSTEM(str, RealNameFacePhotoCaptureActivity.class.getSimpleName(), new HashMap());
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity
    public void trackUploadPhotoState() {
        String str;
        if (this.isFromOptOut) {
            str = FacialAnalyticsUtils.ANALYTICS_OPT_OUT_UPLOAD_PHOTO;
        } else {
            str = this.isFromOptIn ? FacialAnalyticsUtils.ANALYTICS_OPT_IN_UPLOAD_PHOTO : FacialAnalyticsUtils.ANALYTICS_STATE_UOLOAD_PHOTO;
        }
        this.analyticsHelper.trackStateWithSTEM(str, RealNameCameraPreviewActivity.class.getSimpleName(), new HashMap());
    }
}
