package com.disney.wdpro.facialpass.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.RealNameFacialAnalyticsUtils;
import com.disney.wdpro.facialpass.databinding.PassVerifyResendFragmentBinding;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.ResendActivationCodeResponse;
import com.disney.wdpro.facialpass.service.models.ResendCodeData;
import com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity;
import com.disney.wdpro.support.acp.model.FacialVerifyPageContent;
import com.disney.wdpro.support.databinding.IncludeTitlebarLeftImageCenterTextBinding;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J&\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0016\u001a\u00020\u000bH\u0002J\b\u0010\u0017\u001a\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u001a\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u000bH\u0002J\u001a\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\b\u0010#\u001a\u00020\u001dH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/fragments/AnnualPassActivationCodeResendFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "facialPassManager", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager;", "viewBinding", "Lcom/disney/wdpro/facialpass/databinding/PassVerifyResendFragmentBinding;", "includeTitleBarBinding", "Lcom/disney/wdpro/support/databinding/IncludeTitlebarLeftImageCenterTextBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initData", "initListener", "onResendActivationCodeResponseEvent", "event", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$ResendActivationCodeResponseEvent;", "showMulanDialog", "message", "", "backToLastPage", "", "changeSubmitButtonStatus", "showWarningToast", "title", "getAnalyticsPageName", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnnualPassActivationCodeResendFragment extends BaseFragment {
    private FacialPassManager facialPassManager;
    private IncludeTitlebarLeftImageCenterTextBinding includeTitleBarBinding;
    private PassVerifyResendFragmentBinding viewBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeSubmitButtonStatus() {
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding = this.viewBinding;
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding2 = null;
        if (passVerifyResendFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyResendFragmentBinding = null;
        }
        Editable text = passVerifyResendFragmentBinding.resendEditView.getEditText().getText();
        CharSequence charSequenceTrim = text != null ? StringsKt.trim(text) : null;
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding3 = this.viewBinding;
        if (passVerifyResendFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            passVerifyResendFragmentBinding2 = passVerifyResendFragmentBinding3;
        }
        passVerifyResendFragmentBinding2.submitTextView.setEnabled(!TextUtils.isEmpty(charSequenceTrim));
    }

    private final void initData() {
        String resendCodeNotReceiveButtonText;
        String resendCodeTermsAndConditionsContent;
        IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding = this.includeTitleBarBinding;
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding = null;
        if (includeTitlebarLeftImageCenterTextBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("includeTitleBarBinding");
            includeTitlebarLeftImageCenterTextBinding = null;
        }
        includeTitlebarLeftImageCenterTextBinding.titleCenterTextView.setText(getResources().getString(R.string.pass_resend_title));
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding2 = this.viewBinding;
        if (passVerifyResendFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyResendFragmentBinding2 = null;
        }
        TextView textView = passVerifyResendFragmentBinding2.termsAndConditionsTitleTextView;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        FacialVerifyPageContent verifyPageContent = ((AnnualPassActivationCodeVerifyActivity) activity).getVerifyPageContent();
        textView.setText(verifyPageContent != null ? verifyPageContent.getResendCodeTermsAndConditionsTitle() : null);
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding3 = this.viewBinding;
        if (passVerifyResendFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyResendFragmentBinding3 = null;
        }
        TextView textView2 = passVerifyResendFragmentBinding3.termsAndConditionsContentTextView;
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        FacialVerifyPageContent verifyPageContent2 = ((AnnualPassActivationCodeVerifyActivity) activity2).getVerifyPageContent();
        textView2.setText((verifyPageContent2 == null || (resendCodeTermsAndConditionsContent = verifyPageContent2.getResendCodeTermsAndConditionsContent()) == null) ? null : StringsKt.replace$default(resendCodeTermsAndConditionsContent, "\\n", "\n", false, 4, (Object) null));
        FragmentActivity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        FacialVerifyPageContent verifyPageContent3 = ((AnnualPassActivationCodeVerifyActivity) activity3).getVerifyPageContent();
        if (verifyPageContent3 == null || (resendCodeNotReceiveButtonText = verifyPageContent3.getResendCodeNotReceiveButtonText()) == null) {
            return;
        }
        SpannableString spannableString = new SpannableString(resendCodeNotReceiveButtonText);
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding4 = this.viewBinding;
        if (passVerifyResendFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            passVerifyResendFragmentBinding = passVerifyResendFragmentBinding4;
        }
        passVerifyResendFragmentBinding.showPopupButtonText.setText(spannableString);
    }

    private final void initListener() {
        IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding = this.includeTitleBarBinding;
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding = null;
        if (includeTitlebarLeftImageCenterTextBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("includeTitleBarBinding");
            includeTitlebarLeftImageCenterTextBinding = null;
        }
        includeTitlebarLeftImageCenterTextBinding.titleBackImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeResendFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnualPassActivationCodeResendFragment.initListener$lambda$1(this.f$0, view);
            }
        });
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding2 = this.viewBinding;
        if (passVerifyResendFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyResendFragmentBinding2 = null;
        }
        passVerifyResendFragmentBinding2.resendEditView.getEditText().addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeResendFragment.initListener.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                AnnualPassActivationCodeResendFragment.this.changeSubmitButtonStatus();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding3 = this.viewBinding;
        if (passVerifyResendFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyResendFragmentBinding3 = null;
        }
        passVerifyResendFragmentBinding3.showPopupButtonText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeResendFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnualPassActivationCodeResendFragment.initListener$lambda$2(this.f$0, view);
            }
        });
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding4 = this.viewBinding;
        if (passVerifyResendFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            passVerifyResendFragmentBinding = passVerifyResendFragmentBinding4;
        }
        TextView submitTextView = passVerifyResendFragmentBinding.submitTextView;
        Intrinsics.checkNotNullExpressionValue(submitTextView, "submitTextView");
        ViewExtensionKt.setDebouncedOnClickListener$default(submitTextView, 0L, new Function0() { // from class: com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeResendFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return AnnualPassActivationCodeResendFragment.initListener$lambda$3(this.f$0);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$1(AnnualPassActivationCodeResendFragment annualPassActivationCodeResendFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        FragmentActivity activity = annualPassActivationCodeResendFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        ((AnnualPassActivationCodeVerifyActivity) activity).onBackViewClick();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$2(AnnualPassActivationCodeResendFragment annualPassActivationCodeResendFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper = annualPassActivationCodeResendFragment.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        realNameFacialAnalyticsUtils.trackWithCTAClick(analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createResendCodeMap(), FacialPassConstants.ANALYTICS_VALUE_RESEND_CODE));
        FragmentActivity activity = annualPassActivationCodeResendFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        FacialVerifyPageContent verifyPageContent = ((AnnualPassActivationCodeVerifyActivity) activity).getVerifyPageContent();
        annualPassActivationCodeResendFragment.showMulanDialog(verifyPageContent != null ? verifyPageContent.getResendCodeNotReceivePopupText() : null, false);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$3(AnnualPassActivationCodeResendFragment annualPassActivationCodeResendFragment) {
        Editable text;
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper = annualPassActivationCodeResendFragment.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        realNameFacialAnalyticsUtils.trackWithCTAClick(analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createResendCodeMap(), FacialPassConstants.ANALYTICS_VALUE_NEXT_STEP));
        FragmentActivity activity = annualPassActivationCodeResendFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        ((AnnualPassActivationCodeVerifyActivity) activity).showDialog();
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding = annualPassActivationCodeResendFragment.viewBinding;
        CharSequence charSequenceTrim = null;
        if (passVerifyResendFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyResendFragmentBinding = null;
        }
        EditText editText = passVerifyResendFragmentBinding.resendEditView.getEditText();
        if (editText != null && (text = editText.getText()) != null) {
            charSequenceTrim = StringsKt.trim(text);
        }
        String strValueOf = String.valueOf(charSequenceTrim);
        FacialPassManager facialPassManager = annualPassActivationCodeResendFragment.facialPassManager;
        if (facialPassManager != null) {
            facialPassManager.resendActivationCode(strValueOf);
        }
        return Unit.INSTANCE;
    }

    private final void showMulanDialog(String message, final boolean backToLastPage) {
        if (message != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            new MulanStyleDialog.Builder(contextRequireContext).setMulanTitle(getString(R.string.facial_verify_user_reminder_title)).setMulanMessage(message).setMulanCancelable(false).setPositiveButton(getString(R.string.facial_pass_marke_sure)).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeResendFragment.showMulanDialog.1
                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onCancelTextClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onNegativeButtonClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onPositiveButtonClick() {
                    if (backToLastPage) {
                        FragmentActivity activity = this.getActivity();
                        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
                        ((AnnualPassActivationCodeVerifyActivity) activity).onBackViewClick();
                    }
                }
            }).show();
        }
    }

    private final void showWarningToast(String title, String message) {
        if (message != null) {
            MulanBanner.from(message, getActivity()).withTitle(title).withMessageMultiLine().withBannerPositionY(getResources().getDimensionPixelSize(com.disney.wdpro.support.R.dimen.margin_60)).withBannerAnimation(com.disney.wdpro.support.R.style.banner_animation_fade).cancelable().setBannerType(MulanBanner.BannerType.WARNING).show();
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facialpass.di.FacialPassComponentProvider");
        this.facialPassManager = ((FacialPassComponentProvider) application).getFacialPassComponent().getFacialPassManager();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PassVerifyResendFragmentBinding passVerifyResendFragmentBindingInflate = PassVerifyResendFragmentBinding.inflate(inflater);
        this.viewBinding = passVerifyResendFragmentBindingInflate;
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding = null;
        if (passVerifyResendFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyResendFragmentBindingInflate = null;
        }
        this.includeTitleBarBinding = IncludeTitlebarLeftImageCenterTextBinding.bind(passVerifyResendFragmentBindingInflate.titleBar);
        PassVerifyResendFragmentBinding passVerifyResendFragmentBinding2 = this.viewBinding;
        if (passVerifyResendFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            passVerifyResendFragmentBinding = passVerifyResendFragmentBinding2;
        }
        LinearLayout root = passVerifyResendFragmentBinding.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Subscribe
    public final void onResendActivationCodeResponseEvent(FacialPassManager.ResendActivationCodeResponseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        ((AnnualPassActivationCodeVerifyActivity) activity).dismissDialog();
        ResendActivationCodeResponse payload = event.getPayload();
        if (payload != null) {
            if (!payload.isSuccess()) {
                FragmentActivity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
                showMulanDialog(((AnnualPassActivationCodeVerifyActivity) activity2).getErrorMsgFromAcp(event.getPayload().getErrorCode(), false, ""), false);
                return;
            }
            FragmentActivity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
            ((AnnualPassActivationCodeVerifyActivity) activity3).onBackViewClick();
            String string = getString(R.string.pass_resend_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            FragmentActivity activity4 = getActivity();
            Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
            AnnualPassActivationCodeVerifyActivity annualPassActivationCodeVerifyActivity = (AnnualPassActivationCodeVerifyActivity) activity4;
            ResendCodeData data = event.getPayload().getData();
            showWarningToast(string, annualPassActivationCodeVerifyActivity.getErrorMsgFromAcp(0, true, data != null ? data.getTailPhoneNumber() : null));
        }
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

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        realNameFacialAnalyticsUtils.trackWithPageView(analyticsHelper, realNameFacialAnalyticsUtils.createResendCodeMap());
        initListener();
        initData();
    }
}
