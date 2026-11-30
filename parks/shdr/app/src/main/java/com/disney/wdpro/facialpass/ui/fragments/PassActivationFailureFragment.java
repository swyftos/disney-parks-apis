package com.disney.wdpro.facialpass.ui.fragments;

import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.FacialAnalyticsUtils;
import com.disney.wdpro.facialpass.Utils.ImageUtils;
import com.disney.wdpro.facialpass.Utils.PassUtils;
import com.disney.wdpro.facialpass.Utils.ViewUtils;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.models.PassActivateResult;
import com.disney.wdpro.facialpass.service.models.PassUpdateFailureResponse;
import com.disney.wdpro.facialpass.ui.activities.PassActivationActivity;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FacialActivatedFailedContent;
import com.disney.wdpro.support.acp.model.FacialNormalFailedContent;
import com.disney.wdpro.support.acp.model.FacialPassSetting;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PassActivationFailureFragment extends PassActivationBaseFragment {
    private static final int GUEST_END_NUMBER_LENGTH = 4;
    private static final String[] UNUSEFUL_STRING = {"\\(FPO\\)", "(FPO)"};

    @Inject
    public ACPUtils acpUtils;
    private TextView activationErrorDescriptionTextView;
    private TextView activationErrorTitleTextView;
    private TextView activationFailureContentTitleTextView;

    public static PassActivationFailureFragment newInstance(PassActivateResult passActivateResult, PassUpdateFailureResponse passUpdateFailureResponse, String str, String str2) {
        return (PassActivationFailureFragment) PassActivationBaseFragment.newInstance(passActivateResult, passUpdateFailureResponse, "", str, str2, "");
    }

    public String completeDeepLinkUrl(String str) {
        return str.replace("mytickets", "mytickets/" + this.activateResult.getConfirmationId());
    }

    public String deleteUnusefulContent(String str) {
        int i = 0;
        while (true) {
            String[] strArr = UNUSEFUL_STRING;
            if (i >= strArr.length) {
                return str;
            }
            str = str.replaceAll(strArr[i], "");
            i++;
        }
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment
    public int getInflaterLayoutId() {
        return R.layout.pass_activation_failure_fragment;
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment
    public void initView(View view) {
        super.initView(view);
        this.activationPassValidTextView = (TextView) view.findViewById(R.id.activation_failure_pass_valid_textview);
        this.activationNameTextView = (TextView) view.findViewById(R.id.activation_failure_name_textview);
        this.activationGuestNumberTextView = (TextView) view.findViewById(R.id.activation_failure_passport_number_textview);
        this.activationProfilePhotoImageView = (ImageView) view.findViewById(R.id.activation_profile_photo_imageview);
        this.activationPassTypeTextView = (TextView) view.findViewById(R.id.activation_failure_pass_type_textview);
        this.activationErrorTitleTextView = (TextView) view.findViewById(R.id.activation_failure_title_textview);
        this.activationErrorDescriptionTextView = (TextView) view.findViewById(R.id.activation_failure_reason_textview);
        this.activationFailureContentTitleTextView = (TextView) view.findViewById(R.id.activation_footer_state_title_textview);
        setData();
        if (this.activateResult.getProfileFilePath() == null || this.activateResult.getProfileFileName() == null) {
            return;
        }
        ImageUtils.showImage(this.activationProfilePhotoImageView, this.activateResult.getProfileFilePath(), this.activateResult.getProfileFileName());
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment
    boolean isActivateSuccess() {
        return false;
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((FacialPassComponentProvider) getActivity().getApplication()).getFacialPassComponent().inject(this);
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FacialAnalyticsUtils.trackState(this.analyticsHelper, this.activateResult, ((PassActivationActivity) getActivity()).getTotalPassesSize(), ((PassActivationActivity) getActivity()).getCurrentPassPosition() - 1, null, FacialAnalyticsUtils.ANALYTICS_FAILURE_AND_REACTIVATE, PassActivationFailureFragment.class.getSimpleName());
    }

    public void setData() {
        if (this.activateResult.getAnnualPass().getPassName() != null && this.activateResult.getAnnualPass().getAgeGroupType() != null && this.activateResult.getProfileData() != null) {
            this.activationPassTypeTextView.setText(this.activateResult.getAnnualPass().getPassName() + "," + PassUtils.getSpecialAgeGroupName(this.activateResult.getAnnualPass().getAgeGroupType(), getActivity(), false));
        }
        if (this.activateResult.getAnnualPass().getValidDate() != null) {
            this.activationPassValidTextView.setText(this.activateResult.getAnnualPass().getValidDate());
        }
        if (this.activateResult.getProfileData() != null && this.activateResult.getProfileData().getName() != null) {
            this.activationNameTextView.setText(this.activateResult.getProfileData().getName());
        }
        if (this.activateResult.getProfileData() != null && this.activateResult.getProfileData().getGuestNumber() != null) {
            this.activationGuestNumberTextView.setText(this.activateResult.getProfileData().getGuestNumber());
        }
        this.activationHeaderStateTitleTextView.setText(getResources().getString(R.string.pass_not_redeemed));
        this.nextStepButton.setText(getResources().getString(R.string.try_again));
        setPassUpdateFailureText();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    public void setPassUpdateFailureText() {
        FacialPassSetting facialPassSetting;
        String firstDescription;
        String secondTitle;
        String secondDescription;
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils == null || (facialPassSetting = aCPUtils.getFacialPassSetting()) == null) {
            return;
        }
        String firstTitle = "";
        if (this.activateResult.isAnnualPassActivatedFailed()) {
            FacialActivatedFailedContent activatedFailedContent = facialPassSetting.getActivatedFailedContent();
            if (activatedFailedContent != null) {
                firstTitle = activatedFailedContent.getFirstTitle();
                firstDescription = activatedFailedContent.getFirstDescription();
                secondTitle = activatedFailedContent.getSecondTitle();
                secondDescription = activatedFailedContent.getSecondDescription();
            } else {
                secondDescription = "";
                firstDescription = secondDescription;
                secondTitle = firstDescription;
            }
        } else {
            FacialNormalFailedContent normalFailedContent = facialPassSetting.getNormalFailedContent();
            if (normalFailedContent != null) {
                firstTitle = normalFailedContent.getFirstTitle();
                firstDescription = normalFailedContent.getFirstDescription();
                secondTitle = normalFailedContent.getSecondTitle();
                secondDescription = normalFailedContent.getSecondDescription();
            } else {
                secondDescription = "";
                firstDescription = secondDescription;
                secondTitle = firstDescription;
            }
        }
        this.activationHeaderStateTitleTextView.setText(firstTitle);
        this.activationErrorDescriptionTextView.setText(Html.fromHtml(completeDeepLinkUrl(firstDescription)));
        this.activationErrorDescriptionTextView.setMovementMethod(LinkMovementMethod.getInstance());
        ViewUtils.getInstance().removeUnderlines(this.activationErrorDescriptionTextView, getResources().getColor(com.disney.wdpro.support.R.color.disney_blue));
        this.activationFailureContentTitleTextView.setText(secondTitle);
        this.activationContentTextView.setText(Html.fromHtml(completeDeepLinkUrl(secondDescription)));
        this.activationContentTextView.setMovementMethod(LinkMovementMethod.getInstance());
        ViewUtils.getInstance().removeUnderlines(this.activationContentTextView, getResources().getColor(com.disney.wdpro.support.R.color.disney_blue));
    }
}
