package com.disney.wdpro.facialpass.ui.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.service.models.PassActivateResult;
import com.disney.wdpro.facialpass.service.models.PassUpdateFailureResponse;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.common.base.Preconditions;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public abstract class PassActivationBaseFragment extends BaseFragment {
    public PassActivateResult activateResult;
    private ActivationActionCallback activationAction;
    public TextView activationContentTextView;
    public View activationDividerView;
    public TextView activationFooterStateTitleTextView;
    public TextView activationGuestNameTextView;
    public TextView activationGuestNumberTextView;
    public TextView activationHeaderStateTitleTextView;
    public TextView activationIdCardEndNumberTextView;
    public TextView activationNameTextView;
    public TextView activationPassTypeTextView;
    public TextView activationPassValidTextView;
    public ImageView activationProfilePhotoImageView;
    public TextView activationTicketIdTextView;
    public TextView activationValidDateTextView;
    protected String cardFootBgUrl;
    protected String cardHeadBgUrl;
    public DebouncedOnClickListener colorfulTextClickListener;
    protected String contentColor;
    public Button nextStepButton;
    public DebouncedOnClickListener nextStepButtonClickListener;
    protected String selectedPassType;
    public PassUpdateFailureResponse updateFailure;

    public interface ActivationActionCallback {
        void activationButtonClick(boolean z, boolean z2);
    }

    public static PassActivationBaseFragment newInstance(PassActivateResult passActivateResult, PassUpdateFailureResponse passUpdateFailureResponse, String str, String str2, String str3, String str4) {
        Preconditions.checkArgument(passActivateResult != null, "tickets cannot be empty.");
        PassActivationBaseFragment passActivationSuccessFragment = passActivateResult.getAnnualPass().isActive() ? new PassActivationSuccessFragment() : new PassActivationFailureFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(FacialPassConstants.EXTRA_ACTIVATE_RESULT, passActivateResult);
        bundle.putParcelable(FacialPassConstants.EXTRA_UPDATE_FAILURE, passUpdateFailureResponse);
        bundle.putString(FacialPassConstants.EXTRA_SELECTED_PASS_TYPE, str);
        bundle.putString(FacialPassConstants.EXTRA_CARD_HEAD_BACKGROUND_URL, str2);
        bundle.putString(FacialPassConstants.EXTRA_CARD_FOOT_BACKGROUND_URL, str3);
        bundle.putString(FacialPassConstants.EXTRA_CONTENT_COLOR, str4);
        passActivationSuccessFragment.setArguments(bundle);
        return passActivationSuccessFragment;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public int getInflaterLayoutId() {
        return 0;
    }

    public void initView(View view) {
        this.nextStepButton = (Button) view.findViewById(R.id.activation_footer_next_step_button);
        this.activationContentTextView = (TextView) view.findViewById(R.id.activation_footer_content_textview);
        this.activationHeaderStateTitleTextView = (TextView) view.findViewById(R.id.activation_header_state_title);
    }

    abstract boolean isActivateSuccess();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.activationAction = (ActivationActionCallback) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement " + ActivationActionCallback.class.getSimpleName());
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.activateResult = (PassActivateResult) arguments.getParcelable(FacialPassConstants.EXTRA_ACTIVATE_RESULT);
            this.updateFailure = (PassUpdateFailureResponse) arguments.getParcelable(FacialPassConstants.EXTRA_UPDATE_FAILURE);
            this.selectedPassType = arguments.getString(FacialPassConstants.EXTRA_SELECTED_PASS_TYPE);
            this.cardHeadBgUrl = arguments.getString(FacialPassConstants.EXTRA_CARD_HEAD_BACKGROUND_URL);
            this.cardFootBgUrl = arguments.getString(FacialPassConstants.EXTRA_CARD_FOOT_BACKGROUND_URL);
            this.contentColor = arguments.getString(FacialPassConstants.EXTRA_CONTENT_COLOR);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(getInflaterLayoutId(), viewGroup, false);
        initView(viewInflate);
        setOnclickListener();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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

    public void setOnclickListener() {
        DebouncedOnClickListener debouncedOnClickListener = new DebouncedOnClickListener(1000L) { // from class: com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                if (PassActivationBaseFragment.this.activationAction != null) {
                    PassActivationBaseFragment.this.activationAction.activationButtonClick(PassActivationBaseFragment.this.isActivateSuccess(), false);
                }
            }
        };
        this.nextStepButtonClickListener = debouncedOnClickListener;
        this.nextStepButton.setOnClickListener(debouncedOnClickListener);
    }
}
