package com.disney.wdpro.facialpass.ui.activities;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.FacialUrlManager;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.di.FacialPassConfiguration;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.AnnualPassBackGroundData;
import com.disney.wdpro.facialpass.service.models.BaseResponse;
import com.disney.wdpro.facialpass.service.models.FacialConfigsData;
import com.disney.wdpro.facialpass.service.models.OneOneCheckRequest;
import com.disney.wdpro.facialpass.service.models.OneOneCheckResponse;
import com.disney.wdpro.facialpass.service.models.PassUserInfo;
import com.disney.wdpro.facialpass.service.models.PhotoCheckResponse;
import com.disney.wdpro.facialpass.service.models.tms.AnnualPassOptInInfo;
import com.disney.wdpro.facialpass.ui.views.dialog.FacialGuideLineDialog;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.myplanservice.AnnualPassType;
import com.disney.wdpro.support.permission.Analytics.PermissionAnalyticsConstants;
import com.disney.wdpro.support.permission.Analytics.PermissionAnalyticsHelper;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.permission.checker.PermissionChecker;
import com.disney.wdpro.support.permission.model.PermissionModel;
import com.disney.wdpro.support.permission.setting.SystemSetting;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.squareup.otto.Subscribe;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class OptFacialRecognitionBaseActivity extends FacialPassConfirmPanelActivity {
    private static final int REQUEST_TAKE_SELFIE_PHOTO = 1;
    private static final String RESTORE_TAKE_PHOTO_VIEW_NAME = "RESTORE_TAKE_PHOTO_VIEW_NAME";
    private static final String RESTORE_TAKE_PHOTO_VIEW_PATH = "RESTORE_TAKE_PHOTO_VIEW_PATH";
    private static final int SCROLL_TIME_DELAY = 200;
    protected AnnualPassOptInInfo annualPass;
    private ImageView backImageView;
    private String confirmationId;
    private ImageView entryPhotoImageView;
    private LinearLayout entryPhotoLayout;
    private FacialConfigsData facialConfigs;
    private FacialGuideLineDialog facialGuideLineDialog;

    @Inject
    protected FacialPassConfiguration facialPassConfiguration;

    @Inject
    public FacialPassEnvironment facialPassEnvironment;
    protected FacialPassManager facialPassManager;
    private TextView guestNameTextView;

    @Inject
    protected HybridNavigationEntriesProvider hybridNavigationEntriesProvider;
    private TextView idNumberTextView;
    private RelativeLayout loaderLayout;
    private TextView passTypeTextView;
    private PhotoCheckResponse photoCheckResponse;
    private RelativeLayout rootView;
    private String selfiePhotoFileName;
    private String selfiePhotoFilePath;
    private LinearLayout submitLayout;
    private TextView submitTextView;
    private SystemSetting systemSetting;
    protected TextView takePhotoGuideTextView;
    protected TextView titleTextView;
    private ImageView uploadPhotoImage;
    private LinearLayout uploadPhotoLayout;
    private TextView uploadPhotoText;
    private Context context = this;
    private final PermissionChecker permissionChecker = new DoubleChecker();

    /* JADX INFO: renamed from: $r8$lambda$-muqC3FV1KxchAQYQ70LNY--8lc, reason: not valid java name */
    public static /* synthetic */ void m1877$r8$lambda$muqC3FV1KxchAQYQ70LNY8lc(OptFacialRecognitionBaseActivity optFacialRecognitionBaseActivity, int i, String str) {
        if (i == 2003) {
            optFacialRecognitionBaseActivity.clearPhotoAndMessage();
        } else {
            optFacialRecognitionBaseActivity.backPassSelectActivity();
        }
    }

    public static /* synthetic */ void $r8$lambda$F5KkLW85_FWQuRN85scYb27Tuw8(OptFacialRecognitionBaseActivity optFacialRecognitionBaseActivity, View view) {
        optFacialRecognitionBaseActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        optFacialRecognitionBaseActivity.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void backPassSelectActivity() {
        finish();
    }

    private void changeUploadUIStatus(boolean z) {
        this.uploadPhotoLayout.setBackgroundResource(z ? R.drawable.bg_opt_upload_button_end : R.drawable.bg_opt_upload_button_normal);
        this.uploadPhotoText.setTextColor(z ? getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_light_green) : getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_activate_blue));
        this.uploadPhotoText.setText(z ? getResources().getString(R.string.facial_opt_upload_success_text) : getResources().getString(R.string.facial_opt_upload_text));
        this.uploadPhotoImage.setVisibility(z ? 0 : 8);
        this.submitLayout.setVisibility(z ? 0 : 8);
        this.uploadPhotoLayout.setEnabled(!z);
        setSubmitButtonEnable(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void checkCameraPermission(boolean z) {
        if (PermissionUtils.cameraGranted(this, this.permissionChecker)) {
            gotoTakeSelfiePhotoPage();
        } else {
            AndPermission.with((Activity) this).permission(Permission.Group.CAMERA).onGranted(new Action() { // from class: com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity.6
                @Override // com.disney.wdpro.support.permission.action.Action
                public void onAction(List<String> list) {
                    OptFacialRecognitionBaseActivity.this.gotoTakeSelfiePhotoPage();
                }
            }).onDenied(new Action() { // from class: com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity.5
                @Override // com.disney.wdpro.support.permission.action.Action
                public void onAction(List<String> list) {
                    if (AndPermission.hasAlwaysDeniedPermission(OptFacialRecognitionBaseActivity.this.context, list)) {
                        if (OptFacialRecognitionBaseActivity.this.systemSetting != null) {
                            OptFacialRecognitionBaseActivity.this.systemSetting.showSetting(com.disney.wdpro.support.R.string.camera_permissions, com.disney.wdpro.support.R.string.camera_permissions_setting);
                        }
                        if (!SharedPreferenceUtility.getBoolean(OptFacialRecognitionBaseActivity.this.context, PermissionUtils.HAS_DISPLAY_CAMERA_TIP_DIALOG, false)) {
                            SharedPreferenceUtility.putBoolean(OptFacialRecognitionBaseActivity.this.context, PermissionUtils.HAS_DISPLAY_CAMERA_TIP_DIALOG, true);
                        }
                    }
                    PermissionAnalyticsHelper.getInstance().trackAction(PermissionAnalyticsConstants.ACTION_PERMISSIONS_DENY, ((BaseActivity) OptFacialRecognitionBaseActivity.this).analyticsHelper, PermissionAnalyticsConstants.CAMERA);
                }
            }).displayTipDialog(new PermissionModel(getString(com.disney.wdpro.support.R.string.camera_permissions), getString(com.disney.wdpro.support.R.string.camera_permissions_msg))).start();
        }
    }

    private void clearPhotoAndMessage() {
        changeUploadUIStatus(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoTakeSelfiePhotoPage() {
        this.facialGuideLineDialog.dismiss();
        trackWithFacePhotoView();
        Intent intentCreateIntent = RealNameFacePhotoCaptureActivity.createIntent(this.context, this.annualPass.getVisualId(), getPassUserData(), this.confirmationId, this.facialConfigs.getSelfieCompressionRate());
        intentCreateIntent.putExtra(FacialPassConstants.EXTRA_FROM_OPT_IN, isOptIn());
        intentCreateIntent.putExtra(FacialPassConstants.EXTRA_FROM_OPT_OUT, isOptOut());
        startActivityForResult(intentCreateIntent, 1);
    }

    private void handleOneOneCheckData(OneOneCheckResponse.PhotoCompareResponse photoCompareResponse) {
        if (photoCompareResponse.isCheckPassed()) {
            onOneOneCheckPassed();
            return;
        }
        showLoader(false);
        changeUploadUIStatus(false);
        showOneOneCheckErrorBanner();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleOneOneCheckExceptionError(int i) {
        if (i == 2002) {
            onExceedOneOneCheckTimes();
            return;
        }
        if (i == 2003) {
            entryImageExpiredOrIDSelfieExpired(2003, FacialPassConstants.ERROR_ONE_ONE_CHECK);
            return;
        }
        if (i == 2005) {
            entryImageExpiredOrIDSelfieExpired(2005, FacialPassConstants.ERROR_ONE_ONE_CHECK);
        } else if (i != 3004) {
            showNetConnectErrorBanner(FacialPassConstants.ERROR_ONE_ONE_CHECK);
        } else {
            showLoader(false);
            MulanBanner.from(getString(R.string.please_ensure_id_photo_match), FacialPassConstants.ERROR_ONE_ONE_CHECK, this).withMessageMultiLine().withTitle(getString(R.string.please_try_again)).cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void onExceedOneOneCheckTimes() {
        showLoader(false);
        MulanBanner.from(getString(R.string.order_is_locked), FacialPassConstants.ERROR_ONE_ONE_CHECK, this).withMessageMultiLine().withTitle(getString(R.string.error_occurred)).cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
    }

    private void resetAnnualPassLayout() {
        this.passTypeTextView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                LinearLayout.LayoutParams layoutParams;
                if (OptFacialRecognitionBaseActivity.this.passTypeTextView.getLineCount() > 1) {
                    OptFacialRecognitionBaseActivity.this.entryPhotoLayout.setGravity(48);
                    layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = OptFacialRecognitionBaseActivity.this.getResources().getDimensionPixelOffset(com.disney.wdpro.support.R.dimen.margin_small);
                    layoutParams.bottomMargin = OptFacialRecognitionBaseActivity.this.getResources().getDimensionPixelOffset(com.disney.wdpro.support.R.dimen.margin_12);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-1, -1);
                    OptFacialRecognitionBaseActivity.this.entryPhotoLayout.setGravity(16);
                }
                layoutParams.leftMargin = OptFacialRecognitionBaseActivity.this.getResources().getDimensionPixelOffset(com.disney.wdpro.support.R.dimen.margin_small);
                OptFacialRecognitionBaseActivity.this.entryPhotoLayout.setLayoutParams(layoutParams);
                OptFacialRecognitionBaseActivity.this.passTypeTextView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    private void restoreLoadingState() {
        showLoader(false);
        setSubmitButtonEnable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLoaderBackgroundColor(int i) {
        this.loaderLayout.setBackgroundColor(getResources().getColor(i));
    }

    private void setOnClickListeners() {
        this.backImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OptFacialRecognitionBaseActivity.$r8$lambda$F5KkLW85_FWQuRN85scYb27Tuw8(this.f$0, view);
            }
        });
        long j = 1000;
        this.uploadPhotoLayout.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity.3
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                OptFacialRecognitionBaseActivity.this.trackUploadPhotoAction();
                OptFacialRecognitionBaseActivity.this.facialGuideLineDialog.show(OptFacialRecognitionBaseActivity.this.getSupportFragmentManager(), "");
                OptFacialRecognitionBaseActivity.this.trackGuideLinePopView();
            }
        });
        this.submitTextView.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity.4
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                OptFacialRecognitionBaseActivity.this.trackSubmitAction();
                if (!((BaseActivity) OptFacialRecognitionBaseActivity.this).authenticationManager.isUserAuthenticated()) {
                    ((BaseActivity) OptFacialRecognitionBaseActivity.this).navigator.navigateTo((NavigationEntry) OptFacialRecognitionBaseActivity.this.hybridNavigationEntriesProvider.getHybridLoginNavigationEntry(null));
                    return;
                }
                OptFacialRecognitionBaseActivity.this.setLoaderBackgroundColor(com.disney.wdpro.support.R.color.fade_view_color);
                OptFacialRecognitionBaseActivity.this.showLoader(true);
                OneOneCheckRequest oneOneCheckRequest = new OneOneCheckRequest(OptFacialRecognitionBaseActivity.this.getPassUserData());
                oneOneCheckRequest.setFirstComparePhotoType("1");
                OptFacialRecognitionBaseActivity.this.facialPassManager.oneOneCheck(oneOneCheckRequest);
            }
        });
    }

    private void setSubmitButtonEnable(boolean z) {
        this.submitTextView.setEnabled(z);
    }

    private void showLocalAnnualPassImage() {
        AnnualPassType annualPassTypeValueForFacialPass = AnnualPassType.INSTANCE.valueForFacialPass(this.annualPass.getPassType());
        this.entryPhotoImageView.setImageResource(annualPassTypeValueForFacialPass != null ? annualPassTypeValueForFacialPass.getOptDefaultBackgroundRes() : R.drawable.bg_opt_annual_pass);
    }

    private void showPassHolderInfo() {
        AnnualPassOptInInfo annualPassOptInInfo = this.annualPass;
        if (annualPassOptInInfo != null) {
            this.passTypeTextView.setText(annualPassOptInInfo.getPassName());
            this.guestNameTextView.setText(String.format(getResources().getString(R.string.pass_holder), this.annualPass.getFullName()));
            this.idNumberTextView.setText(String.format(getResources().getString(R.string.pass_id_card), this.annualPass.getGovernmentId()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void entryImageExpiredOrIDSelfieExpired(final int i, String str) {
        restoreLoadingState();
        MulanBanner.from(getString(R.string.id_or_selfie_expired), str, this).withMessageMultiLine().cancelable().addListener(new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity$$ExternalSyntheticLambda1
            @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
            public final void onErrorBannerDismiss(String str2) {
                OptFacialRecognitionBaseActivity.m1877$r8$lambda$muqC3FV1KxchAQYQ70LNY8lc(this.f$0, i, str2);
            }
        }).setBannerType(MulanBanner.BannerType.ERROR).withTitle(getString(R.string.error_occurred)).show();
    }

    protected PassUserInfo getPassUserData() {
        return new PassUserInfo(this.annualPass.getVisualId(), "mobile", this.authenticationManager.getUserSwid(), "");
    }

    protected String getVisualId() {
        AnnualPassOptInInfo annualPassOptInInfo = this.annualPass;
        return annualPassOptInInfo == null ? "" : annualPassOptInInfo.getVisualId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    protected void initViews() {
        RelativeLayout relativeLayout = (RelativeLayout) getLayoutInflater().inflate(R.layout.opt_in_facial_registration_activity, (ViewGroup) null);
        this.rootView = relativeLayout;
        this.takePhotoGuideTextView = (TextView) relativeLayout.findViewById(R.id.take_photo_guide_text_view);
        this.entryPhotoImageView = (ImageView) this.rootView.findViewById(R.id.entry_photo_image_view);
        this.passTypeTextView = (TextView) this.rootView.findViewById(R.id.pass_type_text_view);
        this.guestNameTextView = (TextView) this.rootView.findViewById(R.id.guest_name_text_view);
        this.idNumberTextView = (TextView) this.rootView.findViewById(R.id.id_number_text_view);
        this.submitTextView = (TextView) this.rootView.findViewById(R.id.submit_text_view);
        this.loaderLayout = (RelativeLayout) this.rootView.findViewById(R.id.loader_layout);
        this.backImageView = (ImageView) this.rootView.findViewById(R.id.titleBackImageView);
        this.titleTextView = (TextView) this.rootView.findViewById(com.disney.wdpro.support.R.id.titleCenterTextView);
        this.uploadPhotoText = (TextView) this.rootView.findViewById(R.id.upload_photo_text);
        this.uploadPhotoImage = (ImageView) this.rootView.findViewById(R.id.upload_photo_image);
        this.uploadPhotoLayout = (LinearLayout) this.rootView.findViewById(R.id.upload_photo_layout);
        this.submitLayout = (LinearLayout) this.rootView.findViewById(R.id.submit_layout);
        this.entryPhotoLayout = (LinearLayout) this.rootView.findViewById(R.id.entry_photo_layout);
        setViewContent();
        addViewToContainer(this.rootView);
    }

    protected boolean isOptIn() {
        return false;
    }

    protected boolean isOptOut() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (intent == null || 1 != i) {
            return;
        }
        if (i2 != -1) {
            if (i2 == 99) {
                this.navigator.navigateTo((NavigationEntry) this.facialPassConfiguration.getMyPlanListEntry());
                finish();
                return;
            }
            return;
        }
        trackWithTakePhotoSuccess();
        String stringExtra = intent.getStringExtra(FacialPassConstants.EXTRA_PICTURE_PATH);
        String stringExtra2 = intent.getStringExtra(FacialPassConstants.EXTRA_PICTURE_NAME);
        this.selfiePhotoFilePath = stringExtra;
        this.selfiePhotoFileName = stringExtra2;
        changeUploadUIStatus(true);
    }

    @Subscribe
    public void onAnnualPassBackGroundResponseEvent(FacialPassManager.AnnualPassBackGroundResponseEvent annualPassBackGroundResponseEvent) {
        if (!annualPassBackGroundResponseEvent.isSuccess() || !annualPassBackGroundResponseEvent.getPayload().isSuccess()) {
            showLocalAnnualPassImage();
            return;
        }
        AnnualPassBackGroundData data = annualPassBackGroundResponseEvent.getPayload().getData();
        if (data == null || data.getMedia() == null || data.getMedia().getWechatProductImage() == null) {
            showLocalAnnualPassImage();
        } else {
            Glide.with(this).load(data.getMedia().getWechatProductImage().getUrl()).apply((BaseRequestOptions<?>) RequestOptions.placeholderOf(R.drawable.bg_opt_annual_pass)).apply((BaseRequestOptions<?>) RequestOptions.errorOf(R.drawable.bg_opt_annual_pass)).into(this.entryPhotoImageView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    public void onBackPressed() {
        if (!this.authenticationManager.isUserAuthenticated()) {
            setResult(-1, new Intent());
        }
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((FacialPassComponentProvider) getApplication()).getFacialPassComponent().inject(this);
        Intent intent = getIntent();
        if (intent != null) {
            this.annualPass = (AnnualPassOptInInfo) intent.getSerializableExtra(FacialPassConstants.EXTRA_OPT_PASS);
            this.confirmationId = intent.getStringExtra(FacialPassConstants.EXTRA_DEEPLINK_CONFIRMID);
            this.facialConfigs = (FacialConfigsData) intent.getParcelableExtra(FacialPassConstants.EXTRA_FACIAL_CONFIGS);
        }
        showPassHolderInfo();
        resetAnnualPassLayout();
        setOnClickListeners();
        setSubmitButtonEnable(false);
        trackWithPageInit();
        this.systemSetting = new SystemSetting(this);
        this.facialPassManager = ((FacialPassComponentProvider) getApplication()).getFacialPassComponent().getFacialPassManager();
        setLoaderBackgroundColor(com.disney.wdpro.support.R.color.white);
        FacialGuideLineDialog facialGuideLineDialog = new FacialGuideLineDialog(FacialUrlManager.INSTANCE.getInstance().getHybridUrlByType(FacialUrlManager.Type.FACE_PHOTO, this.facialPassEnvironment));
        this.facialGuideLineDialog = facialGuideLineDialog;
        facialGuideLineDialog.setOnStartCameraListener(new FacialGuideLineDialog.OnStartCameraListener() { // from class: com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity.1
            @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialGuideLineDialog.OnStartCameraListener
            public void onStartCamera() {
                OptFacialRecognitionBaseActivity.this.checkCameraPermission(false);
            }
        });
        this.facialPassManager.getAnnualPassBackGroundInfo(this.annualPass.getPassType());
    }

    @Subscribe
    public void onOneOneCheckEvent(FacialPassManager.OneOneCheckResponseEvent oneOneCheckResponseEvent) {
        OneOneCheckResponse payload = oneOneCheckResponseEvent.getPayload();
        if (payload == null) {
            showLoader(false);
        } else if (payload.isSuccess()) {
            handleOneOneCheckData(payload.getData());
        } else {
            handleOneOneCheckExceptionError(payload.getErrorCode());
        }
    }

    protected void onOneOneCheckPassed() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 0 && iArr != null && iArr.length > 0) {
            if (iArr[0] == 0) {
                gotoTakeSelfiePhotoPage();
            } else {
                MulanBanner.from(getString(R.string.camera_permission_fail), FacialPassConstants.ERROR_CAMERA_PERMISSION, this).withMessageMultiLine().setBannerType(MulanBanner.BannerType.WARNING).show();
            }
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Bundle bundle) {
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        this.selfiePhotoFilePath = bundle.getString(RESTORE_TAKE_PHOTO_VIEW_PATH);
        this.selfiePhotoFileName = bundle.getString(RESTORE_TAKE_PHOTO_VIEW_NAME);
    }

    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(RESTORE_TAKE_PHOTO_VIEW_PATH, this.selfiePhotoFilePath);
        bundle.putString(RESTORE_TAKE_PHOTO_VIEW_NAME, this.selfiePhotoFileName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onUploadBasePhotoEvent(FacialPassManager.BasePhotoUploadResponseEvent basePhotoUploadResponseEvent) {
        BaseResponse payload = basePhotoUploadResponseEvent.getPayload();
        if (payload == null) {
            showNetConnectErrorBanner(FacialPassConstants.ERROR_UPLOAD_BASE_PHOTO);
            return;
        }
        if (payload.isSuccess()) {
            onUploadBasePhotoSuccess();
            return;
        }
        int errorCode = payload.getErrorCode();
        if (errorCode == 2003) {
            entryImageExpiredOrIDSelfieExpired(2003, FacialPassConstants.ERROR_UPLOAD_BASE_PHOTO);
            return;
        }
        if (errorCode == 2005) {
            entryImageExpiredOrIDSelfieExpired(2005, FacialPassConstants.ERROR_UPLOAD_BASE_PHOTO);
        } else if (errorCode != 6001) {
            showNetConnectErrorBanner(FacialPassConstants.ERROR_UPLOAD_BASE_PHOTO);
        } else {
            showLoader(false);
            MulanBanner.from(getString(R.string.bolck_need_book_pass), FacialPassConstants.ERROR_UPLOAD_BASE_PHOTO, this).withMessageMultiLine().withTitle(getString(R.string.error_occurred)).cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
        }
    }

    protected void onUploadBasePhotoSuccess() {
    }

    protected void setViewContent() {
    }

    protected void showLoader(boolean z) {
        this.loaderLayout.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void showNetConnectErrorBanner(String str) {
        showLoader(false);
        MulanBanner.from(getString(R.string.banner_service_error_right_now), str, this).withMessageMultiLine().cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
    }

    protected void showOneOneCheckErrorBanner() {
    }

    protected void trackGuideLinePopView() {
    }

    protected void trackSubmitAction() {
    }

    protected void trackUploadPhotoAction() {
    }

    protected void trackWithFacePhotoView() {
    }

    protected void trackWithPageInit() {
    }

    protected void trackWithTakePhotoSuccess() {
    }
}
