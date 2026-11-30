package com.disney.wdpro.facialpass.ui.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bumptech.glide.Glide;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.FacialAnalyticsUtils;
import com.disney.wdpro.facialpass.Utils.PassUtils;
import com.disney.wdpro.facialpass.Utils.ViewUtils;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.models.AnnualPass;
import com.disney.wdpro.facialpass.service.models.BaseProfileData;
import com.disney.wdpro.facialpass.service.models.PassActivateResult;
import com.disney.wdpro.facialpass.ui.activities.PassActivationActivity;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FacialPassSetting;
import com.disney.wdpro.support.myplanservice.AnnualPassType;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PassActivationSuccessFragment extends PassActivationBaseFragment {
    private static final int GUEST_END_NUMBER_LENGTH = 8;
    private static final int GUEST_NAME_MAX_LENGTH = 12;
    private static final int GUEST_NAME_ONE_LINE_TEXT_SIZE = 20;
    private static final int GUEST_NAME_TWO_LINE_TEXT_SIZE = 14;

    @Inject
    protected ACPUtils acpUtils;
    private ImageView cardFootImageView;
    private ImageView cardHeadImageView;
    private LinearLayout cardLayout;
    private int changeLineIndex = 0;
    private float shadowRadius = 15.0f;

    private int getNameCount(String str) {
        this.changeLineIndex = 0;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            int iCodePointAt = Character.codePointAt(str, i2);
            i = (iCodePointAt < 0 || iCodePointAt > 255) ? i + 2 : i + 1;
            if (this.changeLineIndex == 0 && i >= 12) {
                this.changeLineIndex = i2 + 1;
            }
        }
        return i;
    }

    private String getSuccessContent(String str, String str2, String str3, boolean z, boolean z2) {
        if (z) {
            return z2 ? str2.substring(0, str2.indexOf(str)) : str2.substring(str2.indexOf(str) + str.length());
        }
        return str3;
    }

    private void initTextColor() {
        if (!TextUtils.isEmpty(this.contentColor)) {
            this.activationPassTypeTextView.setTextColor(Color.parseColor(this.contentColor));
            this.activationGuestNameTextView.setTextColor(Color.parseColor(this.contentColor));
            this.activationIdCardEndNumberTextView.setTextColor(Color.parseColor(this.contentColor));
            this.shadowRadius = 0.0f;
        }
        this.activationPassTypeTextView.setShadowLayer(this.shadowRadius, 0.0f, 0.0f, getResources().getColor(R.color.ticket_name_shadow_color));
        this.activationGuestNameTextView.setShadowLayer(this.shadowRadius, 0.0f, 0.0f, getResources().getColor(R.color.ticket_name_shadow_color));
        this.activationIdCardEndNumberTextView.setShadowLayer(this.shadowRadius, 0.0f, 0.0f, getResources().getColor(R.color.ticket_name_shadow_color));
    }

    public static PassActivationSuccessFragment newInstance(PassActivateResult passActivateResult, String str, String str2, String str3, String str4) {
        return (PassActivationSuccessFragment) PassActivationBaseFragment.newInstance(passActivateResult, null, str, str2, str3, str4);
    }

    private void setAnnualPassOwnerName(TextView textView, String str) {
        if (getNameCount(str) < 12) {
            textView.setTextSize(2, 20.0f);
            textView.setText(str);
        } else {
            textView.setTextSize(2, 14.0f);
            textView.setMaxLines(getResources().getInteger(R.integer.card_pass_box_name_max_lines));
            textView.setText(ViewUtils.splitName(str, this.changeLineIndex));
        }
    }

    private void showRedemptionSuccessInformation() {
        FacialPassSetting facialPassSetting = this.acpUtils.getFacialPassSetting();
        if (facialPassSetting == null || facialPassSetting.getSuccessContent() == null) {
            showSuccessDataFromAcp(getResources().getString(R.string.activation_success_first_content), getResources().getString(R.string.activation_success_second_content), getResources().getString(R.string.activation_clickable_content), null, false);
            return;
        }
        String standard = facialPassSetting.getSuccessContent().getStandard();
        String highLight = facialPassSetting.getSuccessContent().getHighLight();
        showSuccessDataFromAcp(standard.substring(0, standard.indexOf(highLight)), standard.substring(standard.indexOf(highLight) + highLight.length()), highLight, facialPassSetting, true);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void showSuccessDataFromAcp(String str, String str2, String str3, FacialPassSetting facialPassSetting, boolean z) {
        PassActivationSuccessFragment passActivationSuccessFragment;
        String str4;
        if (!TextUtils.isEmpty(this.selectedPassType)) {
            String str5 = this.selectedPassType;
            str5.getClass();
            byte b = -1;
            switch (str5.hashCode()) {
                case -905957840:
                    if (str5.equals(FacialPassConstants.AgeGroup.SENIOR)) {
                        b = 0;
                    }
                    break;
                case 94631196:
                    if (str5.equals("child")) {
                        b = 1;
                    }
                    break;
                case 270940796:
                    if (str5.equals(FacialPassConstants.AgeGroup.DISABLED)) {
                        b = 2;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    passActivationSuccessFragment = this;
                    str4 = str3;
                    str = passActivationSuccessFragment.getSuccessContent(str4, z ? facialPassSetting.getSuccessContent().getSenior() : null, passActivationSuccessFragment.getResources().getString(R.string.activation_success_first_content), z, true);
                    str2 = passActivationSuccessFragment.getSuccessContent(str4, z ? facialPassSetting.getSuccessContent().getSenior() : null, passActivationSuccessFragment.getResources().getString(R.string.activation_senior_pass_success_second_content), z, false);
                    break;
                case 1:
                    passActivationSuccessFragment = this;
                    str4 = str3;
                    str = passActivationSuccessFragment.getSuccessContent(str4, z ? facialPassSetting.getSuccessContent().getChild() : null, passActivationSuccessFragment.getResources().getString(R.string.activation_success_first_content), z, true);
                    str2 = passActivationSuccessFragment.getSuccessContent(str4, z ? facialPassSetting.getSuccessContent().getChild() : null, passActivationSuccessFragment.getResources().getString(R.string.activation_child_pass_success_second_content), z, false);
                    break;
                case 2:
                    passActivationSuccessFragment = this;
                    str4 = str3;
                    str = passActivationSuccessFragment.getSuccessContent(str4, z ? facialPassSetting.getSuccessContent().getDisabled() : null, getResources().getString(R.string.activation_success_first_content), z, true);
                    str2 = passActivationSuccessFragment.getSuccessContent(str4, z ? facialPassSetting.getSuccessContent().getDisabled() : null, passActivationSuccessFragment.getResources().getString(R.string.activation_disabled_pass_success_second_content), z, false);
                    break;
                default:
                    passActivationSuccessFragment = this;
                    str4 = str3;
                    break;
            }
        } else {
            passActivationSuccessFragment = this;
            str4 = str3;
        }
        PassActivationSuccessFragment passActivationSuccessFragment2 = passActivationSuccessFragment;
        ViewUtils.getInstance().changeTextViewContentColor(passActivationSuccessFragment2.activationContentTextView, str, str2, str4, passActivationSuccessFragment2.colorfulTextClickListener, passActivationSuccessFragment2.getResources().getColor(com.disney.wdpro.support.R.color.disney_blue));
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment
    public int getInflaterLayoutId() {
        return R.layout.pass_activation_success_fragment;
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment
    public void initView(View view) {
        super.initView(view);
        this.activationValidDateTextView = (TextView) view.findViewById(R.id.activation_valid_date_textview);
        this.activationGuestNameTextView = (TextView) view.findViewById(R.id.activation_guest_name_textview);
        this.activationIdCardEndNumberTextView = (TextView) view.findViewById(R.id.activation_idcard_end_textview);
        this.activationTicketIdTextView = (TextView) view.findViewById(R.id.activation_ticket_id_textview);
        this.activationPassTypeTextView = (TextView) view.findViewById(R.id.activation_pass_type_textview);
        this.activationFooterStateTitleTextView = (TextView) view.findViewById(R.id.activation_footer_state_title_textview);
        this.activationDividerView = view.findViewById(R.id.activation_divider_view);
        this.cardLayout = (LinearLayout) view.findViewById(R.id.card_layout);
        this.cardHeadImageView = (ImageView) view.findViewById(R.id.cardHeadImageView);
        this.cardFootImageView = (ImageView) view.findViewById(R.id.cardFootImageView);
        setData();
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment
    boolean isActivateSuccess() {
        return true;
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((FacialPassComponentProvider) getActivity().getApplication()).getFacialPassComponent().inject(this);
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.activateResult.isLastPass()) {
            trackState(this.activateResult, ((PassActivationActivity) getActivity()).getTotalPassesSize(), ((PassActivationActivity) getActivity()).getCurrentPassPosition(), FacialAnalyticsUtils.ANALYTICS_STATE_SUCCESS);
        } else {
            trackState(this.activateResult, ((PassActivationActivity) getActivity()).getTotalPassesSize(), ((PassActivationActivity) getActivity()).getCurrentPassPosition(), FacialAnalyticsUtils.ANALYTICS_STATE_SUCCESS_AND_NEXT);
        }
    }

    public void setData() {
        initTextColor();
        BaseProfileData profileData = this.activateResult.getProfileData();
        AnnualPass annualPass = this.activateResult.getAnnualPass();
        this.activationDividerView.setVisibility(4);
        this.activationHeaderStateTitleTextView.setText(getResources().getString(R.string.pass_redeemed));
        this.activationFooterStateTitleTextView.setText(getResources().getString(R.string.activation_success_content_title));
        if (this.activateResult.isLastPass()) {
            this.nextStepButton.setText(getResources().getString(R.string.get_ap_benefits));
        } else {
            this.nextStepButton.setText(getResources().getString(R.string.next_pass));
        }
        if (profileData != null && profileData.getName() != null) {
            setAnnualPassOwnerName(this.activationGuestNameTextView, profileData.getName());
        }
        if (annualPass.getAgeGroupName() != null && annualPass.getPassName() != null) {
            this.activationPassTypeTextView.setText(annualPass.getPassName().trim() + ", " + PassUtils.getSpecialAgeGroupName(annualPass.getAgeGroupType(), getActivity(), false));
        }
        if (profileData != null && profileData.getGuestNumber() != null && profileData.getGuestNumber().length() > 0) {
            String string = getResources().getString(R.string.id_ending_in);
            this.activationIdCardEndNumberTextView.setText(string + ": " + this.activateResult.getGuestEndNumber(8));
        }
        if (annualPass.getValidDate() != null) {
            this.activationValidDateTextView.setText(annualPass.getValidDate());
        }
        if (annualPass.getVisualId() != null) {
            this.activationTicketIdTextView.setText(annualPass.getVisualId());
        }
        AnnualPassType annualPassTypeValueForFacialPass = AnnualPassType.INSTANCE.valueForFacialPass(annualPass.getProductId());
        if (!TextUtils.isEmpty(this.cardHeadBgUrl)) {
            Glide.with(requireContext()).load(this.cardHeadBgUrl).into(this.cardHeadImageView);
        } else if (annualPassTypeValueForFacialPass != null) {
            this.cardHeadImageView.setImageResource(annualPassTypeValueForFacialPass.getDefaultBackgroundRes());
        }
        if (!TextUtils.isEmpty(this.cardFootBgUrl)) {
            Glide.with(requireContext()).load(this.cardFootBgUrl).into(this.cardFootImageView);
        } else if (annualPassTypeValueForFacialPass != null) {
            this.cardFootImageView.setImageResource(annualPassTypeValueForFacialPass.getFootBackgroundRes());
        }
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment
    public void setOnclickListener() {
        super.setOnclickListener();
        this.colorfulTextClickListener = new DebouncedOnClickListener(1000L) { // from class: com.disney.wdpro.facialpass.ui.fragments.PassActivationSuccessFragment.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                ((BaseFragment) PassActivationSuccessFragment.this).analyticsHelper.trackAction(FacialAnalyticsUtils.ACTION_MY_TICKETS, FacialAnalyticsUtils.LINK_CATEGORY_APACTIVATION_SUCCESS);
                ((PassActivationActivity) PassActivationSuccessFragment.this.getActivity()).backToMyPlan();
            }
        };
        showRedemptionSuccessInformation();
    }

    public void trackState(PassActivateResult passActivateResult, int i, int i2, String str) {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        defaultContext.put("&&products", FacialAnalyticsUtils.getAnalyticsProductString(passActivateResult));
        defaultContext.put("visualid", passActivateResult.getAnnualPass().getVisualId());
        defaultContext.put(FacialAnalyticsUtils.ID_TYPE, passActivateResult.isTravelPermit() ? FacialAnalyticsUtils.ANALYTICS_ID_TYPE_Travel_Permit : passActivateResult.getRegisteredIdType(true));
        defaultContext.put(FacialAnalyticsUtils.ANALYTICS_SEARCH_PARTY_SIZE, String.valueOf(i));
        defaultContext.put(FacialAnalyticsUtils.AP_STATUS, FacialAnalyticsUtils.getApStatusString(i, i2));
        this.analyticsHelper.trackStateWithSTEM(str, PassActivationSuccessFragment.class.getSimpleName(), defaultContext);
    }
}
