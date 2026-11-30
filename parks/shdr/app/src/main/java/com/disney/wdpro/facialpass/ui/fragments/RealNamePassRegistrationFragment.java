package com.disney.wdpro.facialpass.ui.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.Utils.FacialUrlManager;
import com.disney.wdpro.facialpass.Utils.PassUtils;
import com.disney.wdpro.facialpass.Utils.RealNameFacialAnalyticsUtils;
import com.disney.wdpro.facialpass.Utils.ViewUtils;
import com.disney.wdpro.facialpass.di.FacialNavigationEntriesProvider;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.AcsVerificationRequest;
import com.disney.wdpro.facialpass.service.models.AnnualPass;
import com.disney.wdpro.facialpass.service.models.BaseProfileData;
import com.disney.wdpro.facialpass.service.models.BaseResponse;
import com.disney.wdpro.facialpass.service.models.ChangeUserNameResponse;
import com.disney.wdpro.facialpass.service.models.FacialConfigsData;
import com.disney.wdpro.facialpass.service.models.OneOneCheckResponse;
import com.disney.wdpro.facialpass.service.models.PassActivateRequest;
import com.disney.wdpro.facialpass.service.models.PassActivateResult;
import com.disney.wdpro.facialpass.service.models.PassUserInfo;
import com.disney.wdpro.facialpass.service.models.RegisterTypeResponse;
import com.disney.wdpro.facialpass.service.models.UploadBasePhotoRequest;
import com.disney.wdpro.facialpass.service.models.UserInfoData;
import com.disney.wdpro.facialpass.ui.activities.PassActivationActivity;
import com.disney.wdpro.facialpass.ui.activities.PrivacyPolicyActivity;
import com.disney.wdpro.facialpass.ui.activities.RealNameFacePhotoCaptureActivity;
import com.disney.wdpro.facialpass.ui.activities.RealNameIdCardScanActivity;
import com.disney.wdpro.facialpass.ui.activities.RealNamePassRegistrationActivity;
import com.disney.wdpro.facialpass.ui.views.AnnualPassCardView;
import com.disney.wdpro.facialpass.ui.views.PassTypeSelectionMulanDialog;
import com.disney.wdpro.facialpass.ui.views.dialog.FacialGuideLineDialog;
import com.disney.wdpro.facialpass.ui.views.dialog.FacialRedeemFailedDialog;
import com.disney.wdpro.facialpass.ui.views.dialog.PassRegisRegistrationGuideLineDialog;
import com.disney.wdpro.facialpass.ui.views.dialog.UserNameChangeDialog;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FacialActivatedFailedContent;
import com.disney.wdpro.support.acp.model.FacialNormalFailedContent;
import com.disney.wdpro.support.acp.model.FacialPassSetting;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.permission.checker.PermissionChecker;
import com.disney.wdpro.support.permission.model.PermissionModel;
import com.disney.wdpro.support.permission.setting.SystemSetting;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.common.base.Preconditions;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.Subscribe;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class RealNamePassRegistrationFragment extends BaseFragment {
    private static final int CAPTURE_FACE_PHOTO_REQUEST = 2;
    private static final int CAPTURE_ID_PHOTO_REQUEST = 1;
    private static final int OPT_IN_CONFIRMATION_REQUEST = 5;
    private static final int PASS_ACTIVATE_REQUEST = 3;
    private static final String RESTORE_MODEL = "RESTORE_MODEL";
    private static final String RESTORE_SELECT_ID_TYPE = "RESTORE_SELECT_ID_TYPE";

    @Inject
    protected ACPUtils acpUtils;
    private String activationCode;
    protected AnnualPass annualPass;
    private AnnualPassCardView annualPassCardView;
    private ImageView annualPassImage;
    private List<AnnualPass> annualPassList;
    private ImageView backImageView;
    private String cardFootBgUrl;
    private String cardHeadBgUrl;
    private String confirmationId;
    private String contentColor;
    private int curPassIndex;
    private boolean enableOptIn;
    private ImageView facePhotoImage;
    private LinearLayout facePhotoLayout;
    private TextView facePhotoText;
    private FacialConfigsData facialConfigs;
    private FacialGuideLineDialog facialFaceGuideLineDialog;
    private FacialGuideLineDialog facialIdCardGuideLineDialog;

    @Inject
    public FacialPassEnvironment facialPassEnvironment;
    protected FacialPassManager facialPassManager;
    private boolean isFacialPassEnabled;
    private RelativeLayout loaderLayout;
    private MulanLoadingDialog loadingDialog;
    private TextView modifyNameTextView;

    @Inject
    public FacialNavigationEntriesProvider navigationEntriesProvider;
    private int originalOrderSize;
    private PassRegisRegistrationGuideLineDialog passRegisRegistrationGuideLineDialog;
    private PassTypeSelectionMulanDialog passTypeSelectionDialog;
    private int previewType;
    private List<RegisterTypeResponse> registerTypeList;
    private String selectedIdType;
    private String selectedPassType;
    private LinearLayout submitLayout;
    private TextView submitTextView;
    private SystemSetting systemSetting;
    private TextView uploadSecondContent;
    private UserInfoData userInfoData;
    private UserNameChangeDialog userNameChangeDialog;
    private final PermissionChecker permissionChecker = new DoubleChecker();
    private FacialPassConstants.RedeemTarget redeemTarget = FacialPassConstants.RedeemTarget.INIT;
    private boolean isChildType = false;
    private boolean modifyName = false;
    private String apFirstName = "";
    private String apLastName = "";

    /* JADX INFO: renamed from: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment$13, reason: invalid class name */
    static /* synthetic */ class AnonymousClass13 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facialpass$FacialPassConstants$AgeGroupMatchResult;

        static {
            int[] iArr = new int[FacialPassConstants.AgeGroupMatchResult.values().length];
            $SwitchMap$com$disney$wdpro$facialpass$FacialPassConstants$AgeGroupMatchResult = iArr;
            try {
                iArr[FacialPassConstants.AgeGroupMatchResult.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facialpass$FacialPassConstants$AgeGroupMatchResult[FacialPassConstants.AgeGroupMatchResult.REMIND_BLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facialpass$FacialPassConstants$AgeGroupMatchResult[FacialPassConstants.AgeGroupMatchResult.REMIND_NOT_BLOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static /* synthetic */ void $r8$lambda$m8pMrBfKibBFIWksgWMmGnrNcCY(RealNamePassRegistrationFragment realNamePassRegistrationFragment, int i, String str) {
        if (i == 2003) {
            realNamePassRegistrationFragment.clearPhotoAndMessage();
        } else {
            realNamePassRegistrationFragment.backPassSelectActivity();
        }
    }

    private void attachListeners() {
        long j = 1000;
        this.backImageView.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment.4
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                if (RealNamePassRegistrationFragment.this.getActivity() == null || RealNamePassRegistrationFragment.this.getActivity().isFinishing()) {
                    return;
                }
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
                realNameFacialAnalyticsUtils.trackWithCTAClick(((BaseFragment) RealNamePassRegistrationFragment.this).analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createVerifyIdMap(), FacialPassConstants.ANALYTICS_VALUE_PREVIOUS_STEP));
                RealNamePassRegistrationFragment.this.getActivity().finish();
                RealNamePassRegistrationFragment.this.getActivity().overridePendingTransition(R.anim.do_nothing, R.anim.slide_out_to_right);
            }
        });
        this.facePhotoLayout.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment.5
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                RealNamePassRegistrationFragment.this.previewType = 2;
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
                realNameFacialAnalyticsUtils.trackWithPopView(((BaseFragment) RealNamePassRegistrationFragment.this).analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(RealNamePassRegistrationFragment.this.isChildType ? realNameFacialAnalyticsUtils.createVerifyFaceChildMap() : realNameFacialAnalyticsUtils.createVerifyFaceMap(), FacialPassConstants.ANALYTICS_VALUE_POPUP_PHOTO_REQUIREMENT));
                RealNamePassRegistrationFragment.this.facialFaceGuideLineDialog.show(RealNamePassRegistrationFragment.this.getActivity().getSupportFragmentManager(), "");
            }
        });
        this.submitTextView.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment.6
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
                realNameFacialAnalyticsUtils.trackWithCTAClick(((BaseFragment) RealNamePassRegistrationFragment.this).analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createVerificationFinishMap(), FacialPassConstants.ANALYTICS_VALUE_NEXT_STEP));
                if (RealNamePassRegistrationFragment.this.facialConfigs.isFacialConsentDisabled() || !RealNamePassRegistrationFragment.this.enableOptIn) {
                    RealNamePassRegistrationFragment.this.handleFacialPassRegstration(true);
                } else {
                    realNameFacialAnalyticsUtils.trackWithPopView(((BaseFragment) RealNamePassRegistrationFragment.this).analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(realNameFacialAnalyticsUtils.createVerificationFinishMap(), FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN));
                    RealNamePassRegistrationFragment.this.passRegisRegistrationGuideLineDialog.show(RealNamePassRegistrationFragment.this.getActivity().getSupportFragmentManager(), "");
                }
            }
        });
        this.modifyNameTextView.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment.7
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                RealNamePassRegistrationFragment.this.userNameChangeDialog.show(RealNamePassRegistrationFragment.this.getActivity().getSupportFragmentManager(), "");
            }
        });
    }

    private void backPassSelectActivity() {
        getActivity().finish();
    }

    private void changeFacePhotoLayoutStatus(boolean z) {
        this.facePhotoLayout.setEnabled(!z);
        if (z) {
            this.facePhotoLayout.setBackgroundResource(com.disney.wdpro.facialpass.R.drawable.bg_opt_upload_button_end);
            this.facePhotoImage.setVisibility(0);
            this.facePhotoText.setTextColor(getResources().getColor(R.color.shdr_mulan_light_green));
            this.facePhotoText.setText(getResources().getString(com.disney.wdpro.facialpass.R.string.facial_opt_upload_success_text));
            return;
        }
        this.facePhotoLayout.setBackgroundResource(com.disney.wdpro.facialpass.R.drawable.bg_opt_upload_button_normal);
        this.facePhotoImage.setVisibility(8);
        this.facePhotoText.setTextColor(getResources().getColor(R.color.shdr_mulan_activate_blue));
        this.facePhotoText.setText(getResources().getString(com.disney.wdpro.facialpass.R.string.facial_opt_upload_text));
    }

    private void changeModifyNameTextViewMargin(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, 0, i);
        layoutParams.gravity = 1;
        this.modifyNameTextView.setLayoutParams(layoutParams);
    }

    private void changeSubmitLayoutStatus(boolean z) {
        if (!z) {
            changeModifyNameTextViewMargin(getResources().getDimensionPixelSize(R.dimen.margin_20));
            this.submitLayout.setVisibility(8);
        } else {
            changeModifyNameTextViewMargin(getResources().getDimensionPixelSize(R.dimen.margin_12));
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils.trackWithPageView(this.analyticsHelper, realNameFacialAnalyticsUtils.createVerificationFinishMap());
            this.submitLayout.setVisibility(0);
        }
    }

    private void changeViewsStatus(boolean z) {
        changeFacePhotoLayoutStatus(z);
        changeSubmitLayoutStatus(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkCameraPermission() {
        if (PermissionUtils.cameraGranted(requireContext(), this.permissionChecker)) {
            goToCameraPreviewPage();
        } else {
            AndPermission.with(this).permission(Permission.Group.CAMERA).onGranted(new Action() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment.11
                @Override // com.disney.wdpro.support.permission.action.Action
                public void onAction(List<String> list) {
                    RealNamePassRegistrationFragment.this.goToCameraPreviewPage();
                }
            }).onDenied(new Action() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment.10
                @Override // com.disney.wdpro.support.permission.action.Action
                public void onAction(List<String> list) {
                    if (AndPermission.hasAlwaysDeniedPermission(RealNamePassRegistrationFragment.this.requireContext(), list)) {
                        if (RealNamePassRegistrationFragment.this.systemSetting != null) {
                            RealNamePassRegistrationFragment.this.systemSetting.showSetting(R.string.camera_permissions, R.string.camera_permissions_setting);
                        }
                        if (SharedPreferenceUtility.getBoolean(RealNamePassRegistrationFragment.this.requireContext(), PermissionUtils.HAS_DISPLAY_CAMERA_TIP_DIALOG, false)) {
                            return;
                        }
                        SharedPreferenceUtility.putBoolean(RealNamePassRegistrationFragment.this.requireContext(), PermissionUtils.HAS_DISPLAY_CAMERA_TIP_DIALOG, true);
                    }
                }
            }).displayTipDialog(new PermissionModel(getString(R.string.camera_permissions), getString(R.string.camera_permissions_msg))).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIdInfoWithAcs() {
        this.facialPassManager.verifyUserInfoWithAcs(new AcsVerificationRequest(this.annualPass.getVisualId(), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPhotoAndMessage() {
        changeViewsStatus(false);
    }

    private void entryImageExpiredOrIDSelfieExpired(final int i, String str) {
        restoreLoadingState();
        MulanBanner.from(getString(com.disney.wdpro.facialpass.R.string.id_or_selfie_expired), str, getActivity()).withMessageMultiLine().cancelable().addListener(new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment$$ExternalSyntheticLambda2
            @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
            public final void onErrorBannerDismiss(String str2) {
                RealNamePassRegistrationFragment.$r8$lambda$m8pMrBfKibBFIWksgWMmGnrNcCY(this.f$0, i, str2);
            }
        }).setBannerType(MulanBanner.BannerType.ERROR).withTitle(getString(com.disney.wdpro.facialpass.R.string.error_occurred)).show();
    }

    private BaseProfileData getProfileData() {
        return this.modifyName ? new BaseProfileData(this.userInfoData.getProfile().getName(), this.apFirstName, this.apLastName, this.userInfoData.getProfile().getGuestNumber()) : new BaseProfileData(this.userInfoData.getProfile().getName(), this.userInfoData.getProfile().getGuestNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goToCameraPreviewPage() {
        int i = this.previewType;
        if (i == 0) {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils.trackWithPageView(this.analyticsHelper, realNameFacialAnalyticsUtils.createVerifyIdCameraMap());
            startActivityForResult(RealNameIdCardScanActivity.createIntent(requireContext(), String.valueOf(0), getPassUserData(), this.facialConfigs.getGovermentIdCompressionRate()), 1);
        } else {
            if (i != 2) {
                return;
            }
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils2 = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils2.trackWithPageView(this.analyticsHelper, this.isChildType ? realNameFacialAnalyticsUtils2.createVerifyFaceChildCameraMap() : realNameFacialAnalyticsUtils2.createVerifyFaceCameraMap());
            startActivityForResult(RealNameFacePhotoCaptureActivity.createIntent(requireContext(), this.annualPass.getVisualId(), getPassUserData(), this.confirmationId, this.facialConfigs.getSelfieCompressionRate()), 2);
        }
    }

    private void goToPassActivationPage(boolean z, boolean z2) {
        if (!z) {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils.trackWithPopView(this.analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(realNameFacialAnalyticsUtils.createVerificationFinishMap(), FacialPassConstants.ANALYTICS_VALUE_REDEEM_FAILED));
            showRedeemFailedDialog(z2);
            return;
        }
        this.annualPass.setActive(z);
        PassActivateResult passActivateResult = new PassActivateResult(this.annualPass);
        passActivateResult.setRegisteredIdType(this.selectedIdType);
        passActivateResult.setProfileData(getProfileData());
        passActivateResult.setLastPass(this.curPassIndex == this.annualPassList.size());
        passActivateResult.setConfirmationId(this.confirmationId);
        passActivateResult.setProductName(this.annualPass.getProductName());
        passActivateResult.setAnnualPassActivatedFailed(z2);
        passActivateResult.setRealNameType(true);
        startActivityForResult(PassActivationActivity.createIntent(requireContext(), passActivateResult, this.facialConfigs.getPassUpdateFailureContent(), this.annualPassList.size(), this.curPassIndex, this.originalOrderSize, this.selectedPassType, this.cardHeadBgUrl, this.cardFootBgUrl, this.contentColor), 3);
    }

    private void handleAgeGroupMatch(FacialPassConstants.AgeGroupMatchResult ageGroupMatchResult, String str) {
        int i = AnonymousClass13.$SwitchMap$com$disney$wdpro$facialpass$FacialPassConstants$AgeGroupMatchResult[ageGroupMatchResult.ordinal()];
        if (i == 1) {
            checkIdInfoWithAcs();
            return;
        }
        if (i == 2) {
            showLoader(false);
            showAgeGroupErrorMessage(str);
            return;
        }
        if (i != 3) {
            return;
        }
        showLoader(false);
        MulanStyleDialog.Builder builder = new MulanStyleDialog.Builder(getContext());
        builder.setMulanTitle(getString(com.disney.wdpro.facialpass.R.string.important_note));
        builder.setMulanMessage(getString(com.disney.wdpro.facialpass.R.string.pass_type_standard_agegroup_not_match));
        builder.setPositiveButton(getString(com.disney.wdpro.facialpass.R.string.facial_pass_marke_sure));
        builder.setNegativeButton(getString(com.disney.wdpro.facialpass.R.string.facial_back));
        builder.setMulanCancelable(true);
        builder.setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment.8
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                RealNamePassRegistrationFragment.this.showLoader(true);
                RealNamePassRegistrationFragment.this.checkIdInfoWithAcs();
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFacialPassRegstration(boolean z) {
        this.isFacialPassEnabled = z;
        showLoader(true);
        if (!isRegisterTypeEnabled()) {
            showLoader(false);
            MulanBanner.from(getString(com.disney.wdpro.facialpass.R.string.pass_type_child_agegroup_not_match), FacialPassConstants.ERROR_CHECK_ID_NUMBER, getActivity()).withMessageMultiLine().withTitle(getString(com.disney.wdpro.facialpass.R.string.important_note)).cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
        } else {
            String ageGroupType = this.selectedPassType;
            if (ageGroupType == null) {
                ageGroupType = this.annualPass.getAgeGroupType();
            }
            handleAgeGroupMatch(PassUtils.getAgeGroupMatchResult(ageGroupType, this.userInfoData.getAgeGroup()), ageGroupType);
        }
    }

    private void handleOneOneCheckData(OneOneCheckResponse.PhotoCompareResponse photoCompareResponse) {
        if (photoCompareResponse.isCheckPassed()) {
            handlePhotoRegistration();
            return;
        }
        showLoader(false);
        String string = getString(com.disney.wdpro.facialpass.R.string.please_ensure_id_photo_match);
        if ("1".equals(photoCompareResponse.getComparePhotoType())) {
            string = getString(com.disney.wdpro.facialpass.R.string.enrty_selfie_photo_match);
        }
        MulanBanner.from(string, FacialPassConstants.ERROR_ONE_ONE_CHECK, getActivity()).withMessageMultiLine().withTitle(getString(com.disney.wdpro.facialpass.R.string.error_upload_title)).cancelable().addListener(new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
            public final void onErrorBannerDismiss(String str) {
                this.f$0.restoreLoadingState();
            }
        }).setBannerType(MulanBanner.BannerType.ERROR).show();
    }

    private void handleOneOneCheckExceptionError(int i) {
        if (i == 2002) {
            showExceedOneOneCheckTimesBanner();
            return;
        }
        if (i == 2003) {
            entryImageExpiredOrIDSelfieExpired(2003, FacialPassConstants.ERROR_ONE_ONE_CHECK);
            return;
        }
        if (i == 2005) {
            entryImageExpiredOrIDSelfieExpired(2005, FacialPassConstants.ERROR_ONE_ONE_CHECK);
            return;
        }
        if (i == 3004) {
            showLoader(false);
            MulanBanner.from(getString(com.disney.wdpro.facialpass.R.string.please_ensure_id_photo_match), FacialPassConstants.ERROR_ONE_ONE_CHECK, getActivity()).withMessageMultiLine().addListener(new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment$$ExternalSyntheticLambda3
                @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
                public final void onErrorBannerDismiss(String str) {
                    this.f$0.restoreLoadingState();
                }
            }).withTitle(getString(com.disney.wdpro.facialpass.R.string.error_upload_title)).cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
        } else {
            if (i != 4001) {
                showNetConnectErrorBanner(FacialPassConstants.ERROR_ONE_ONE_CHECK, getString(com.disney.wdpro.facialpass.R.string.commit_information_error));
                return;
            }
            ACPUtils aCPUtils = this.acpUtils;
            if (aCPUtils == null || aCPUtils.getFacialPassSetting() == null || this.acpUtils.getFacialPassSetting().getVerifyStatusContent() == null) {
                return;
            }
            showNetConnectErrorBanner(FacialPassConstants.ERROR_ONE_ONE_CHECK, this.acpUtils.getFacialPassSetting().getVerifyStatusContent().getPassActivated());
        }
    }

    private void handlePhotoRegistration() {
        if (this.isFacialPassEnabled && this.enableOptIn) {
            this.facialPassManager.uploadBasePhoto(new UploadBasePhotoRequest(getPassUserData()));
            return;
        }
        PassActivateRequest passActivateRequest = new PassActivateRequest(getPassUserData(), getProfileData());
        passActivateRequest.setDisabledPerson(FacialPassConstants.AgeGroup.DISABLED.equals(this.selectedPassType));
        this.facialPassManager.updatePass(passActivateRequest);
    }

    private void initAcpData() {
        if (this.acpUtils.getFacialPassSetting() == null || this.acpUtils.getFacialPassSetting().getApRedeemInfo() == null) {
            return;
        }
        Glide.with(this).load(this.acpUtils.getFacialPassSetting().getApRedeemInfo().getRedeemNormalBackground()).apply((BaseRequestOptions<?>) RequestOptions.placeholderOf(com.disney.wdpro.facialpass.R.drawable.bg_annual_pass_redeem)).apply((BaseRequestOptions<?>) RequestOptions.errorOf(com.disney.wdpro.facialpass.R.drawable.bg_annual_pass_redeem)).into(this.annualPassImage);
    }

    private void initCardLayout() {
        this.annualPassImage.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment.12
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = -ViewUtils.getStatusBarHeight(RealNamePassRegistrationFragment.this.getContext());
                RealNamePassRegistrationFragment.this.annualPassImage.setAdjustViewBounds(true);
                RealNamePassRegistrationFragment.this.annualPassImage.setLayoutParams(layoutParams);
                RealNamePassRegistrationFragment.this.annualPassImage.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    private void initChildTicketView() {
        boolean zIsMatch = FacialPassConstants.RegisterType.isMatch(this.selectedIdType, FacialPassConstants.RegisterType.HUKOU);
        this.isChildType = zIsMatch;
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils.trackWithPageView(this.analyticsHelper, zIsMatch ? realNameFacialAnalyticsUtils.createVerifyFaceChildMap() : realNameFacialAnalyticsUtils.createVerifyIdMap());
    }

    private void initLoader() {
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(requireContext(), R.style.MulanLoadingDialog);
        this.loadingDialog = mulanLoadingDialog;
        mulanLoadingDialog.setCancelable(true);
    }

    private void initPopupWindow() {
        FacialUrlManager.Companion companion = FacialUrlManager.INSTANCE;
        FacialGuideLineDialog facialGuideLineDialog = new FacialGuideLineDialog(companion.getInstance().getHybridUrlByType(FacialUrlManager.Type.FACE_PHOTO, this.facialPassEnvironment));
        this.facialFaceGuideLineDialog = facialGuideLineDialog;
        facialGuideLineDialog.setOnStartCameraListener(new FacialGuideLineDialog.OnStartCameraListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment$$ExternalSyntheticLambda4
            @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialGuideLineDialog.OnStartCameraListener
            public final void onStartCamera() {
                this.f$0.checkCameraPermission();
            }
        });
        FacialGuideLineDialog facialGuideLineDialog2 = new FacialGuideLineDialog(companion.getInstance().getHybridUrlByType(FacialUrlManager.Type.ID_PHOTO, this.facialPassEnvironment));
        this.facialIdCardGuideLineDialog = facialGuideLineDialog2;
        facialGuideLineDialog2.changeRadio(0.55f);
        this.facialIdCardGuideLineDialog.setOnStartCameraListener(new FacialGuideLineDialog.OnStartCameraListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment$$ExternalSyntheticLambda5
            @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialGuideLineDialog.OnStartCameraListener
            public final void onStartCamera() {
                this.f$0.checkCameraPermission();
            }
        });
        PassRegisRegistrationGuideLineDialog passRegisRegistrationGuideLineDialog = new PassRegisRegistrationGuideLineDialog(companion.getInstance().getHybridUrlByType(FacialUrlManager.Type.ACTIVATED_TOGGLE, this.facialPassEnvironment));
        this.passRegisRegistrationGuideLineDialog = passRegisRegistrationGuideLineDialog;
        passRegisRegistrationGuideLineDialog.setOnFacialPassStatusListener(new PassRegisRegistrationGuideLineDialog.OnFacialPassStatusListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment.1
            @Override // com.disney.wdpro.facialpass.ui.views.dialog.PassRegisRegistrationGuideLineDialog.OnFacialPassStatusListener
            public void onFacialPassDisabled() {
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
                realNameFacialAnalyticsUtils.trackWithPopupClick(((BaseFragment) RealNamePassRegistrationFragment.this).analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createVerificationFinishMap(), FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN_NOT_NOW), FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN));
                RealNamePassRegistrationFragment.this.passRegisRegistrationGuideLineDialog.dismiss();
                RealNamePassRegistrationFragment.this.handleFacialPassRegstration(false);
            }

            @Override // com.disney.wdpro.facialpass.ui.views.dialog.PassRegisRegistrationGuideLineDialog.OnFacialPassStatusListener
            public void onFacialPassEnabled() {
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
                realNameFacialAnalyticsUtils.trackWithPopupClick(((BaseFragment) RealNamePassRegistrationFragment.this).analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createVerificationFinishMap(), FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN_RIGHT_NOW), FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN));
                RealNamePassRegistrationFragment.this.startActivityForResult(PrivacyPolicyActivity.createOptInConfirmationIntent(RealNamePassRegistrationFragment.this.requireContext(), RealNamePassRegistrationFragment.this.confirmationId, true, RealNamePassRegistrationFragment.this.redeemTarget), 5);
            }
        });
        UserNameChangeDialog userNameChangeDialog = new UserNameChangeDialog();
        this.userNameChangeDialog = userNameChangeDialog;
        userNameChangeDialog.setOnSubmitClickListener(new UserNameChangeDialog.OnSubmitClickListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment.2
            @Override // com.disney.wdpro.facialpass.ui.views.dialog.UserNameChangeDialog.OnSubmitClickListener
            public void onSubmitClick(String str, String str2) {
                RealNamePassRegistrationFragment.this.apFirstName = str;
                RealNamePassRegistrationFragment.this.apLastName = str2;
                RealNamePassRegistrationFragment realNamePassRegistrationFragment = RealNamePassRegistrationFragment.this;
                realNamePassRegistrationFragment.facialPassManager.changeUserName(realNamePassRegistrationFragment.annualPass.getVisualId(), str, str2);
            }
        });
    }

    private void initSelectedIdType() {
        List<RegisterTypeResponse> list = this.registerTypeList;
        if (list == null || list.size() <= 0) {
            return;
        }
        if (FacialPassConstants.RedeemTarget.CHILDREN == this.redeemTarget) {
            FacialPassConstants.RegisterType registerType = FacialPassConstants.RegisterType.HUKOU;
            if (isRegisterTypeAvailable(registerType)) {
                this.selectedIdType = registerType.getKey();
                return;
            }
        }
        if (FacialPassConstants.RedeemTarget.MYSELF == this.redeemTarget) {
            FacialPassConstants.RegisterType registerType2 = FacialPassConstants.RegisterType.ID_CARD;
            if (isRegisterTypeAvailable(registerType2)) {
                this.selectedIdType = registerType2.getKey();
                return;
            }
        }
        this.selectedIdType = this.registerTypeList.get(0).getKey();
    }

    private boolean isDialogContentReady() {
        FacialPassSetting facialPassSetting;
        ACPUtils aCPUtils = this.acpUtils;
        return (aCPUtils == null || (facialPassSetting = aCPUtils.getFacialPassSetting()) == null || !facialPassSetting.getShowSelectPassAlert() || TextUtils.isEmpty(facialPassSetting.getChildPassButton()) || TextUtils.isEmpty(facialPassSetting.getSeniorPassButton()) || TextUtils.isEmpty(facialPassSetting.getDisabledPassButton()) || TextUtils.isEmpty(facialPassSetting.getOtherPassButton())) ? false : true;
    }

    private boolean isRegisterTypeAvailable(FacialPassConstants.RegisterType registerType) {
        Iterator<RegisterTypeResponse> it = this.registerTypeList.iterator();
        while (it.hasNext()) {
            if (it.next().getKey().equalsIgnoreCase(registerType.getKey())) {
                return true;
            }
        }
        return false;
    }

    private boolean isRegisterTypeEnabled() {
        if (FacialPassConstants.AgeGroup.DISABLED.equals(this.selectedPassType) || !FacialPassConstants.RegisterType.isMatch(this.selectedIdType, FacialPassConstants.RegisterType.HUKOU)) {
            return true;
        }
        return this.userInfoData.getEnabledHukou();
    }

    private boolean isToChoosePassType() {
        AnnualPass annualPass = this.annualPass;
        return (annualPass == null || FacialPassConstants.AgeGroup.ADULT.equalsIgnoreCase(annualPass.getAgeGroupType()) || "standard".equalsIgnoreCase(this.annualPass.getAgeGroupType())) ? false : true;
    }

    public static RealNamePassRegistrationFragment newInstance(String str, String str2, List<AnnualPass> list, FacialConfigsData facialConfigsData, int i, FacialPassConstants.RedeemTarget redeemTarget, boolean z, String str3, String str4, String str5, UserInfoData userInfoData) {
        Preconditions.checkNotNull(str, "confirmationId cannot be null.");
        Preconditions.checkArgument(!list.isEmpty(), "tickets cannot be empty.");
        Preconditions.checkNotNull(facialConfigsData, "remoteConfigs cannot be null.");
        RealNamePassRegistrationFragment realNamePassRegistrationFragment = new RealNamePassRegistrationFragment();
        realNamePassRegistrationFragment.setArguments(RealNamePassRegistrationActivity.getBundelWithExtras(str, str2, list, facialConfigsData, i, redeemTarget, z, str3, str4, str5, userInfoData));
        return realNamePassRegistrationFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreLoadingState() {
        showLoader(false);
        changeViewsStatus(false);
    }

    private void showAcsCheckError(int i) {
        String string;
        switch (i) {
            case 10001:
                string = getString(com.disney.wdpro.facialpass.R.string.real_name_acs_error_msg_take_new_photo);
                break;
            case 10002:
                string = getString(com.disney.wdpro.facialpass.R.string.real_name_acs_error_msg_confirm_information);
                break;
            case 10003:
                string = getString(com.disney.wdpro.facialpass.R.string.real_name_acs_error_msg_unable_open);
                break;
            default:
                string = getString(com.disney.wdpro.facialpass.R.string.real_name_acs_error_msg_unknown);
                break;
        }
        showLoader(false);
        MulanBanner.from(string, FacialPassConstants.ERROR_ACS_CHECK, getActivity()).withMessageMultiLine().withTitle(getString(com.disney.wdpro.facialpass.R.string.important_note)).cancelable().addListener(new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment$$ExternalSyntheticLambda1
            @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
            public final void onErrorBannerDismiss(String str) {
                this.f$0.restoreLoadingState();
            }
        }).setBannerType(MulanBanner.BannerType.ERROR).show();
    }

    private void showAgeGroupErrorMessage(String str) {
        String string;
        if (this.selectedPassType == null) {
            string = getString(com.disney.wdpro.facialpass.R.string.pass_type_discount_agegroup_not_match);
        } else if ("child".equalsIgnoreCase(str)) {
            string = getString(com.disney.wdpro.facialpass.R.string.pass_type_child_agegroup_not_match);
        } else {
            string = FacialPassConstants.AgeGroup.SENIOR.equalsIgnoreCase(str) ? getString(com.disney.wdpro.facialpass.R.string.pass_type_senior_agegroup_not_match) : getString(com.disney.wdpro.facialpass.R.string.pass_type_discount_agegroup_not_match);
        }
        MulanBanner.from(string, getActivity()).withTitle(requireContext().getString(com.disney.wdpro.facialpass.R.string.important_note)).cancelable().withMessageMultiLine().setBannerType(MulanBanner.BannerType.ERROR).show();
    }

    private void showExceedOneOneCheckTimesBanner() {
        showLoader(false);
        MulanBanner.from(getString(com.disney.wdpro.facialpass.R.string.order_is_locked), FacialPassConstants.ERROR_ONE_ONE_CHECK, getActivity()).withMessageMultiLine().withTitle(getString(com.disney.wdpro.facialpass.R.string.error_occurred)).cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
    }

    private void showNetConnectErrorBanner(String str, String str2) {
        showLoader(false);
        MulanBanner.from(str2, str, getActivity()).withMessageMultiLine().withTitle(getString(com.disney.wdpro.facialpass.R.string.error_occurred)).cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
    }

    private void showPassTypeSelectionDialog() {
        if (isToChoosePassType() && isDialogContentReady()) {
            PassTypeSelectionMulanDialog passTypeSelectionMulanDialog = new PassTypeSelectionMulanDialog(requireContext(), this.selectedPassType, this.redeemTarget, this.acpUtils);
            this.passTypeSelectionDialog = passTypeSelectionMulanDialog;
            passTypeSelectionMulanDialog.setPassTypeSelectionCallBack(new PassTypeSelectionMulanDialog.PassTypeSelectionCallBack() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment.3
                @Override // com.disney.wdpro.facialpass.ui.views.PassTypeSelectionMulanDialog.PassTypeSelectionCallBack
                public void onNoneSelected() {
                    RealNamePassRegistrationFragment.this.requireActivity().finish();
                    RealNamePassRegistrationFragment.this.requireActivity().overridePendingTransition(R.anim.do_nothing, R.anim.slide_out_to_right);
                }

                @Override // com.disney.wdpro.facialpass.ui.views.PassTypeSelectionMulanDialog.PassTypeSelectionCallBack
                public void onSelectedPass(String str) {
                    RealNamePassRegistrationFragment.this.selectedPassType = str;
                }
            });
            this.passTypeSelectionDialog.show();
        }
    }

    private void showRedeemFailedDialog(boolean z) {
        String firstTitle;
        String firstDescription;
        getString(com.disney.wdpro.facialpass.R.string.real_name_pass_failed_dialog_title);
        getString(com.disney.wdpro.facialpass.R.string.real_name_pass_failed_dialog_content);
        if (z) {
            FacialActivatedFailedContent activatedFailedContent = this.acpUtils.getFacialPassSetting().getActivatedFailedContent();
            firstTitle = activatedFailedContent.getFirstTitle();
            firstDescription = activatedFailedContent.getFirstDescription();
        } else {
            FacialNormalFailedContent normalFailedContent = this.acpUtils.getFacialPassSetting().getNormalFailedContent();
            firstTitle = normalFailedContent.getFirstTitle();
            firstDescription = normalFailedContent.getFirstDescription();
        }
        final FacialRedeemFailedDialog facialRedeemFailedDialog = new FacialRedeemFailedDialog(firstTitle, firstDescription, this.confirmationId);
        facialRedeemFailedDialog.setOnButtonClickListener(new FacialRedeemFailedDialog.OnButtonClick() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment.9
            @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialRedeemFailedDialog.OnButtonClick
            public void onHrefClick(String str) {
                ((BaseActivity) RealNamePassRegistrationFragment.this.requireActivity()).navigate("", RealNamePassRegistrationFragment.this.navigationEntriesProvider.getHybridNavigationEntry(str, false));
            }

            @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialRedeemFailedDialog.OnButtonClick
            public void onNegativeButtonClick() {
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
                realNameFacialAnalyticsUtils.trackWithPopupClick(((BaseFragment) RealNamePassRegistrationFragment.this).analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createVerificationFinishMap(), FacialPassConstants.ANALYTICS_VALUE_BACK_TO_COMMERCE), FacialPassConstants.ANALYTICS_VALUE_REDEEM_FAILED));
                facialRedeemFailedDialog.dismiss();
                if (RealNamePassRegistrationFragment.this.requireActivity() instanceof BaseActivity) {
                    ((BaseActivity) RealNamePassRegistrationFragment.this.requireActivity()).navigate("", RealNamePassRegistrationFragment.this.navigationEntriesProvider.getHomePageNavigationEntry());
                }
            }

            @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialRedeemFailedDialog.OnButtonClick
            public void onPositiveButtonClick() {
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
                realNameFacialAnalyticsUtils.trackWithPopupClick(((BaseFragment) RealNamePassRegistrationFragment.this).analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createVerificationFinishMap(), FacialPassConstants.ANALYTICS_VALUE_REDEEM_TRY_AGAIN), FacialPassConstants.ANALYTICS_VALUE_REDEEM_FAILED));
                facialRedeemFailedDialog.dismiss();
                RealNamePassRegistrationFragment.this.clearPhotoAndMessage();
            }
        });
        facialRedeemFailedDialog.show(getActivity().getSupportFragmentManager(), "");
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return null;
    }

    public String getConfirmationId() {
        return this.confirmationId;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    protected PassUserInfo getPassUserData() {
        return new PassUserInfo(this.annualPass.getVisualId(), "mobile", this.authenticationManager.getUserSwid(), this.confirmationId, this.activationCode, this.userInfoData.getGuestReference(), this.isChildType);
    }

    @Subscribe
    public void onAcsVerificationEvent(FacialPassManager.AcsResponseEvent acsResponseEvent) {
        BaseResponse payload = acsResponseEvent.getPayload();
        if (acsResponseEvent.isSuccess() && payload != null && payload.isSuccess()) {
            handlePhotoRegistration();
        } else {
            showAcsCheckError((payload == null || payload.getError() == null) ? 0 : payload.getError().getCode());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.facialFaceGuideLineDialog.getDialog() != null) {
            this.facialFaceGuideLineDialog.dismiss();
        }
        if (this.facialIdCardGuideLineDialog.getDialog() != null) {
            this.facialIdCardGuideLineDialog.dismiss();
        }
        if (i2 == -1) {
            if (i == 1) {
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
                realNameFacialAnalyticsUtils.trackWithPageView(this.analyticsHelper, realNameFacialAnalyticsUtils.createVerifyFaceMap());
                changeSubmitLayoutStatus(this.facePhotoImage.getVisibility() == 0);
            } else if (i == 2) {
                changeFacePhotoLayoutStatus(true);
                changeSubmitLayoutStatus(true);
            } else if (i == 3) {
                changeViewsStatus(false);
                showPassInfo();
            } else {
                if (i != 5) {
                    return;
                }
                PassRegisRegistrationGuideLineDialog passRegisRegistrationGuideLineDialog = this.passRegisRegistrationGuideLineDialog;
                if (passRegisRegistrationGuideLineDialog != null) {
                    passRegisRegistrationGuideLineDialog.dismiss();
                }
                handleFacialPassRegstration(true);
            }
        }
    }

    @Subscribe
    public void onChangeNameEvent(FacialPassManager.ChangeUserNameEvent changeUserNameEvent) {
        ChangeUserNameResponse payload = changeUserNameEvent.getPayload();
        if (changeUserNameEvent.isSuccess() && payload != null && payload.isSuccess()) {
            this.modifyName = true;
            MulanBanner.from(getString(com.disney.wdpro.facialpass.R.string.facial_change_user_name_success), getActivity()).withMessageMultiLine().cancelable().setAutoCancelTime(3000).setBannerType(MulanBanner.BannerType.SUCCESS).show();
            this.userNameChangeDialog.dismiss();
            if (this.userInfoData.getProfile() != null) {
                this.userInfoData.getProfile().setName(payload.getData().getGuestName());
            }
            this.annualPassCardView.changeUserName(payload.getData().getGuestName());
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((FacialPassComponentProvider) getActivity().getApplication()).getFacialPassComponent().inject(this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.confirmationId = arguments.getString(FacialPassConstants.EXTRA_CONFIRMATION_ID);
            this.activationCode = arguments.getString(FacialPassConstants.EXTRA_ACTIVATE_CODE);
            this.contentColor = arguments.getString(FacialPassConstants.EXTRA_CONTENT_COLOR);
            this.cardHeadBgUrl = arguments.getString(FacialPassConstants.EXTRA_CARD_HEAD_BACKGROUND_URL);
            this.cardFootBgUrl = arguments.getString(FacialPassConstants.EXTRA_CARD_FOOT_BACKGROUND_URL);
            this.annualPassList = arguments.getParcelableArrayList(FacialPassConstants.EXTRA_PASS_LIST);
            this.facialConfigs = (FacialConfigsData) arguments.getParcelable(FacialPassConstants.EXTRA_FACIAL_CONFIGS);
            this.originalOrderSize = arguments.getInt(FacialPassConstants.EXTRA_ORIGINAL_ORDER_SIZE);
            this.enableOptIn = arguments.getBoolean(FacialPassConstants.EXTRA_ENABLE_OPTIN, false);
            this.userInfoData = (UserInfoData) arguments.getSerializable(FacialPassConstants.EXTRA_USER_INFO_TYPE);
        }
        this.redeemTarget = (FacialPassConstants.RedeemTarget) arguments.getSerializable(FacialPassConstants.EXTRA_REDEEM_TARGET);
        this.systemSetting = new SystemSetting(requireContext());
        this.facialPassManager = ((FacialPassComponentProvider) getActivity().getApplication()).getFacialPassComponent().getFacialPassManager();
        this.registerTypeList = this.facialConfigs.getSortedRegisterTypes();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.facialpass.R.layout.realname_pass_registration_fragment, viewGroup, false);
        this.backImageView = (ImageView) viewInflate.findViewById(com.disney.wdpro.facialpass.R.id.back_imageview);
        this.annualPassImage = (ImageView) viewInflate.findViewById(com.disney.wdpro.facialpass.R.id.annual_pass_imageview);
        this.loaderLayout = (RelativeLayout) viewInflate.findViewById(com.disney.wdpro.facialpass.R.id.loader_layout);
        this.annualPassCardView = (AnnualPassCardView) viewInflate.findViewById(com.disney.wdpro.facialpass.R.id.activation_card_view);
        this.facePhotoLayout = (LinearLayout) viewInflate.findViewById(com.disney.wdpro.facialpass.R.id.upload_self_photo_layout);
        this.facePhotoImage = (ImageView) viewInflate.findViewById(com.disney.wdpro.facialpass.R.id.upload_self_photo_image);
        this.facePhotoText = (TextView) viewInflate.findViewById(com.disney.wdpro.facialpass.R.id.upload_self_photo_text);
        this.submitTextView = (TextView) viewInflate.findViewById(com.disney.wdpro.facialpass.R.id.submit_text_view);
        this.uploadSecondContent = (TextView) viewInflate.findViewById(com.disney.wdpro.facialpass.R.id.upload_second_content);
        this.modifyNameTextView = (TextView) viewInflate.findViewById(com.disney.wdpro.facialpass.R.id.modify_user_name_text_view);
        this.submitLayout = (LinearLayout) viewInflate.findViewById(com.disney.wdpro.facialpass.R.id.submit_layout);
        initAcpData();
        initCardLayout();
        initSelectedIdType();
        initChildTicketView();
        showPassInfo();
        showPassTypeSelectionDialog();
        attachListeners();
        initPopupWindow();
        initLoader();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PassTypeSelectionMulanDialog passTypeSelectionMulanDialog = this.passTypeSelectionDialog;
        if (passTypeSelectionMulanDialog == null || !passTypeSelectionMulanDialog.isShowing()) {
            return;
        }
        this.passTypeSelectionDialog.dismiss();
    }

    @Subscribe
    public void onOneOneCheckEvent(FacialPassManager.OneOneCheckResponseEvent oneOneCheckResponseEvent) {
        OneOneCheckResponse payload = oneOneCheckResponseEvent.getPayload();
        if (payload == null) {
            showNetConnectErrorBanner(FacialPassConstants.ERROR_ONE_ONE_CHECK, getString(com.disney.wdpro.facialpass.R.string.commit_information_error));
        } else if (payload.isSuccess()) {
            handleOneOneCheckData(payload.getData());
        } else {
            handleOneOneCheckExceptionError(payload.getErrorCode());
        }
    }

    @Subscribe
    public void onPassActivateEvent(FacialPassManager.PassAcitvateResponseEvent passAcitvateResponseEvent) {
        showLoader(false);
        BaseResponse payload = passAcitvateResponseEvent.getPayload();
        if (payload == null) {
            showNetConnectErrorBanner(FacialPassConstants.ERROR_ACTIVATE_PASS, getString(com.disney.wdpro.facialpass.R.string.commit_information_error));
            return;
        }
        if (payload.isSuccess()) {
            goToPassActivationPage(payload.isSuccess(), false);
            getActivity().finish();
            return;
        }
        int errorCode = payload.getErrorCode();
        if (errorCode == 585) {
            showLoader(false);
            MulanBanner.from(getString(com.disney.wdpro.facialpass.R.string.demand_too_high), FacialPassConstants.ERROR_DEMAND_TOO_HIGH, getActivity()).withMessageMultiLine().withTitle(getString(com.disney.wdpro.facialpass.R.string.oops)).cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
        } else {
            if (errorCode == 2003) {
                entryImageExpiredOrIDSelfieExpired(2003, FacialPassConstants.ERROR_ACTIVATE_PASS);
                return;
            }
            if (errorCode == 2005) {
                entryImageExpiredOrIDSelfieExpired(2005, FacialPassConstants.ERROR_ACTIVATE_PASS);
            } else if (errorCode != 50017) {
                goToPassActivationPage(payload.isSuccess(), false);
            } else {
                goToPassActivationPage(false, true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 0 && iArr != null && iArr.length > 0) {
            if (iArr[0] == 0) {
                goToCameraPreviewPage();
            } else {
                MulanBanner.from(getString(com.disney.wdpro.facialpass.R.string.camera_permission_fail), FacialPassConstants.ERROR_CAMERA_PERMISSION, getActivity()).withMessageMultiLine().setBannerType(MulanBanner.BannerType.WARNING).show();
            }
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe
    public void onUploadBasePhotoEvent(FacialPassManager.BasePhotoUploadResponseEvent basePhotoUploadResponseEvent) {
        BaseResponse payload = basePhotoUploadResponseEvent.getPayload();
        if (payload == null) {
            showNetConnectErrorBanner(FacialPassConstants.ERROR_UPLOAD_BASE_PHOTO, getString(com.disney.wdpro.facialpass.R.string.commit_information_error));
            return;
        }
        if (payload.isSuccess()) {
            PassActivateRequest passActivateRequest = new PassActivateRequest(getPassUserData(), getProfileData());
            passActivateRequest.setDisabledPerson(FacialPassConstants.AgeGroup.DISABLED.equals(this.selectedPassType));
            this.facialPassManager.updatePass(passActivateRequest);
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
            showNetConnectErrorBanner(FacialPassConstants.ERROR_UPLOAD_BASE_PHOTO, getString(com.disney.wdpro.facialpass.R.string.commit_information_error));
        } else {
            showLoader(false);
            MulanBanner.from(getString(com.disney.wdpro.facialpass.R.string.bolck_need_book_pass), FacialPassConstants.ERROR_UPLOAD_BASE_PHOTO, getActivity()).withMessageMultiLine().withTitle(getString(com.disney.wdpro.facialpass.R.string.error_occurred)).cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
        }
    }

    public void saveInstanceState(Bundle bundle) {
        bundle.putString(RESTORE_SELECT_ID_TYPE, this.selectedIdType);
        bundle.putBoolean(RESTORE_MODEL, true);
    }

    protected void showLoader(boolean z) {
        if (z && !this.loadingDialog.isShowing()) {
            this.loadingDialog.show();
        } else {
            if (z || !this.loadingDialog.isShowing()) {
                return;
            }
            this.loadingDialog.dismiss();
        }
    }

    protected void showPassInfo() {
        this.uploadSecondContent.setText(Html.fromHtml(getString(com.disney.wdpro.facialpass.R.string.facial_redeem_step_two_tips)));
        if (this.curPassIndex < this.annualPassList.size()) {
            AnnualPass annualPass = this.annualPassList.get(this.curPassIndex);
            this.annualPass = annualPass;
            annualPass.setMaskedIdNumber(this.userInfoData.getProfile().getGuestNumber());
            this.annualPass.setMaskedUserName(this.userInfoData.getProfile().getName());
            this.curPassIndex++;
            this.annualPassCardView.setCardInfo(this.annualPass, this.cardHeadBgUrl, this.cardFootBgUrl, this.contentColor);
        }
    }
}
