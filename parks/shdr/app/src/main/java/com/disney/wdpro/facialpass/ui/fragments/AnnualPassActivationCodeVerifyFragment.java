package com.disney.wdpro.facialpass.ui.fragments;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.RealNameFacialAnalyticsUtils;
import com.disney.wdpro.facialpass.databinding.PassVerifyFragmentBinding;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity;
import com.disney.wdpro.facialpass.ui.views.CountdownTextView;
import com.disney.wdpro.facialpass.ui.views.FacialErrorLabelEditView;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FacialActivateInfo;
import com.disney.wdpro.support.acp.model.FacialPassSetting;
import com.disney.wdpro.support.acp.model.FacialVerifyPageContent;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0002J\b\u0010\u001e\u001a\u00020\u0011H\u0002J\u0010\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!H\u0007J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010 \u001a\u00020#H\u0007J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010 \u001a\u00020#H\u0002J\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020&H\u0002J\b\u0010(\u001a\u00020&H\u0002J\b\u0010)\u001a\u00020\u0011H\u0002J\b\u0010*\u001a\u00020\u0007H\u0016J\u0006\u0010+\u001a\u00020\u0011J\u0006\u0010,\u001a\u00020\u0007J\u0006\u0010-\u001a\u00020\u0007J\b\u0010.\u001a\u0004\u0018\u00010\u0007J\u0006\u0010/\u001a\u00020\u0011R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u00060"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/fragments/AnnualPassActivationCodeVerifyFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "facialPassManager", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager;", "confirmationId", "", "viewBinding", "Lcom/disney/wdpro/facialpass/databinding/PassVerifyFragmentBinding;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initData", "initAcpData", "initListener", "onGuestProfileCheckEvent", "event", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$VerifyAnnualPassResponseEvent;", "onAnnualPassInfoResponseEvent", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$AnnualPassInfoResponseEvent;", "getProductId", "localWordJudgement", "", "isAnnualPassCorrect", "isActivateCorrect", "changeSubmitButtonStatus", "getAnalyticsPageName", "cancelCountDown", "getActivateCode", "getAnnualPassCode", "getConfirmationId", "clearFocus", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnnualPassActivationCodeVerifyFragment extends BaseFragment {

    @Inject
    public ACPUtils acpUtils;
    private String confirmationId;
    private FacialPassManager facialPassManager;
    private PassVerifyFragmentBinding viewBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeSubmitButtonStatus() {
        Editable text;
        Editable text2;
        PassVerifyFragmentBinding passVerifyFragmentBinding = this.viewBinding;
        CharSequence charSequenceTrim = null;
        if (passVerifyFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyFragmentBinding = null;
        }
        EditText editText = passVerifyFragmentBinding.annualPassEditView.getEditText();
        CharSequence charSequenceTrim2 = (editText == null || (text2 = editText.getText()) == null) ? null : StringsKt.trim(text2);
        EditText editText2 = passVerifyFragmentBinding.activateEditView.getEditText();
        if (editText2 != null && (text = editText2.getText()) != null) {
            charSequenceTrim = StringsKt.trim(text);
        }
        passVerifyFragmentBinding.submitTextView.setEnabled((TextUtils.isEmpty(charSequenceTrim2) || TextUtils.isEmpty(charSequenceTrim)) ? false : true);
    }

    private final String getProductId(FacialPassManager.AnnualPassInfoResponseEvent event) {
        String alternativeProductTypeId = event.getPayload().getEntitlement().getAlternativeProductTypeId();
        String productTypeId = event.getPayload().getEntitlement().getProductTypeId();
        if (TextUtils.isEmpty(alternativeProductTypeId)) {
            return productTypeId;
        }
        Intrinsics.checkNotNull(alternativeProductTypeId);
        return alternativeProductTypeId;
    }

    private final void initAcpData() {
        FacialActivateInfo apRedeemInfo;
        FacialPassSetting facialPassSetting = getAcpUtils().getFacialPassSetting();
        if (facialPassSetting == null || (apRedeemInfo = facialPassSetting.getApRedeemInfo()) == null) {
            return;
        }
        RequestBuilder<Drawable> requestBuilderApply = Glide.with(this).load(apRedeemInfo.getRedeemBackground()).apply((BaseRequestOptions<?>) RequestOptions.placeholderOf(R.drawable.bg_opt_redeem)).apply((BaseRequestOptions<?>) RequestOptions.errorOf(R.drawable.bg_opt_redeem));
        PassVerifyFragmentBinding passVerifyFragmentBinding = this.viewBinding;
        if (passVerifyFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyFragmentBinding = null;
        }
        requestBuilderApply.into(passVerifyFragmentBinding.verifyBackgroundImageView);
    }

    private final void initData() {
        Boolean boolValueOf;
        String termsAndConditionsContent;
        initAcpData();
        PassVerifyFragmentBinding passVerifyFragmentBinding = this.viewBinding;
        String strReplace$default = null;
        if (passVerifyFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyFragmentBinding = null;
        }
        FacialErrorLabelEditView facialErrorLabelEditView = passVerifyFragmentBinding.annualPassEditView;
        String string = getResources().getString(R.string.facial_verify_annual_pass_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        facialErrorLabelEditView.initErrorMessage(string);
        FacialErrorLabelEditView facialErrorLabelEditView2 = passVerifyFragmentBinding.activateEditView;
        String string2 = getResources().getString(R.string.facial_verify_code_error);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        facialErrorLabelEditView2.initErrorMessage(string2);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        String visiualId = ((AnnualPassActivationCodeVerifyActivity) activity).getVisiualId();
        int i = 0;
        if (visiualId != null) {
            boolValueOf = Boolean.valueOf(visiualId.length() > 0);
        } else {
            boolValueOf = null;
        }
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            passVerifyFragmentBinding.annualPassEditView.setEditTextData(visiualId);
        }
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        FacialVerifyPageContent verifyPageContent = ((AnnualPassActivationCodeVerifyActivity) activity2).getVerifyPageContent();
        String termsAndConditionsTitle = verifyPageContent != null ? verifyPageContent.getTermsAndConditionsTitle() : null;
        passVerifyFragmentBinding.termsAndConditionsTitleTextView.setVisibility((termsAndConditionsTitle == null || termsAndConditionsTitle.length() == 0) ? 8 : 0);
        passVerifyFragmentBinding.facialVerifyLine.setVisibility(8);
        passVerifyFragmentBinding.termsAndConditionsTitleTextView.setText(termsAndConditionsTitle);
        FragmentActivity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        FacialVerifyPageContent verifyPageContent2 = ((AnnualPassActivationCodeVerifyActivity) activity3).getVerifyPageContent();
        if (verifyPageContent2 != null && (termsAndConditionsContent = verifyPageContent2.getTermsAndConditionsContent()) != null) {
            strReplace$default = StringsKt.replace$default(termsAndConditionsContent, "\\n", "\n", false, 4, (Object) null);
        }
        passVerifyFragmentBinding.termsAndConditionsContentTextView.setVisibility((strReplace$default == null || strReplace$default.length() == 0) ? 8 : 0);
        passVerifyFragmentBinding.termsAndConditionsContentTextView.setText(strReplace$default);
        View view = passVerifyFragmentBinding.facialVerifyLine;
        if ((termsAndConditionsTitle == null || termsAndConditionsTitle.length() == 0) && (strReplace$default == null || strReplace$default.length() == 0)) {
            i = 8;
        }
        view.setVisibility(i);
    }

    private final void initListener() {
        final PassVerifyFragmentBinding passVerifyFragmentBinding = this.viewBinding;
        if (passVerifyFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyFragmentBinding = null;
        }
        passVerifyFragmentBinding.titleBackImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeVerifyFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnualPassActivationCodeVerifyFragment.initListener$lambda$4$lambda$2(this.f$0, view);
            }
        });
        passVerifyFragmentBinding.countDownView.setOnCountDownViewClickListener(new CountdownTextView.OnCountDownViewClickListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeVerifyFragment$initListener$1$2
            @Override // com.disney.wdpro.facialpass.ui.views.CountdownTextView.OnCountDownViewClickListener
            public void onCountDownViewClick() {
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
                AnalyticsHelper analyticsHelper = ((BaseFragment) this.this$0).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(analyticsHelper, "access$getAnalyticsHelper$p$s-979399748(...)");
                realNameFacialAnalyticsUtils.trackWithCTAClick(analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createInputCodeMap(), FacialPassConstants.ANALYTICS_VALUE_RESEND_CODE));
                FragmentActivity activity = this.this$0.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
                ((AnnualPassActivationCodeVerifyActivity) activity).goToResendPage();
            }
        });
        EditText editText = passVerifyFragmentBinding.annualPassEditView.getEditText();
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeVerifyFragment$initListener$1$3
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    this.this$0.changeSubmitButtonStatus();
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }
            });
        }
        EditText editText2 = passVerifyFragmentBinding.activateEditView.getEditText();
        if (editText2 != null) {
            editText2.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeVerifyFragment$initListener$1$4
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    this.this$0.changeSubmitButtonStatus();
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }
            });
        }
        TextView submitTextView = passVerifyFragmentBinding.submitTextView;
        Intrinsics.checkNotNullExpressionValue(submitTextView, "submitTextView");
        ViewExtensionKt.setDebouncedOnClickListener$default(submitTextView, 0L, new Function0() { // from class: com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeVerifyFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return AnnualPassActivationCodeVerifyFragment.initListener$lambda$4$lambda$3(this.f$0, passVerifyFragmentBinding);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$4$lambda$2(AnnualPassActivationCodeVerifyFragment annualPassActivationCodeVerifyFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        annualPassActivationCodeVerifyFragment.cancelCountDown();
        FragmentActivity activity = annualPassActivationCodeVerifyFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        ((AnnualPassActivationCodeVerifyActivity) activity).onBackViewClick();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$4$lambda$3(AnnualPassActivationCodeVerifyFragment annualPassActivationCodeVerifyFragment, PassVerifyFragmentBinding passVerifyFragmentBinding) {
        Editable text;
        Editable text2;
        if (annualPassActivationCodeVerifyFragment.localWordJudgement()) {
            EditText editText = passVerifyFragmentBinding.annualPassEditView.getEditText();
            CharSequence charSequenceTrim = null;
            String strValueOf = String.valueOf((editText == null || (text2 = editText.getText()) == null) ? null : StringsKt.trim(text2));
            passVerifyFragmentBinding.annualPassEditView.setViewStatusInfo(false, false, "");
            passVerifyFragmentBinding.activateEditView.setViewStatusInfo(false, false, "");
            FragmentActivity activity = annualPassActivationCodeVerifyFragment.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
            ((AnnualPassActivationCodeVerifyActivity) activity).showDialog();
            FacialPassManager facialPassManager = annualPassActivationCodeVerifyFragment.facialPassManager;
            if (facialPassManager != null) {
                EditText editText2 = passVerifyFragmentBinding.activateEditView.getEditText();
                if (editText2 != null && (text = editText2.getText()) != null) {
                    charSequenceTrim = StringsKt.trim(text);
                }
                facialPassManager.verifyAnnualPassActivationCode(strValueOf, String.valueOf(charSequenceTrim));
            }
        } else if (annualPassActivationCodeVerifyFragment.isAnnualPassCorrect()) {
            passVerifyFragmentBinding.annualPassEditView.setViewStatusInfo(false, false, "");
        } else if (annualPassActivationCodeVerifyFragment.isActivateCorrect()) {
            passVerifyFragmentBinding.activateEditView.setViewStatusInfo(false, false, "");
        }
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper = annualPassActivationCodeVerifyFragment.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        realNameFacialAnalyticsUtils.trackWithCTAClick(analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createInputCodeMap(), FacialPassConstants.ANALYTICS_VALUE_NEXT_STEP));
        return Unit.INSTANCE;
    }

    private final boolean isActivateCorrect() {
        PassVerifyFragmentBinding passVerifyFragmentBinding = this.viewBinding;
        if (passVerifyFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyFragmentBinding = null;
        }
        return passVerifyFragmentBinding.activateEditView.isWordLengthValid();
    }

    private final boolean isAnnualPassCorrect() {
        PassVerifyFragmentBinding passVerifyFragmentBinding = this.viewBinding;
        if (passVerifyFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyFragmentBinding = null;
        }
        return passVerifyFragmentBinding.annualPassEditView.isWordLengthValid();
    }

    private final boolean localWordJudgement() {
        return isAnnualPassCorrect() && isActivateCorrect();
    }

    public final void cancelCountDown() {
        PassVerifyFragmentBinding passVerifyFragmentBinding = this.viewBinding;
        if (passVerifyFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyFragmentBinding = null;
        }
        passVerifyFragmentBinding.countDownView.cancel();
    }

    public final void clearFocus() {
        PassVerifyFragmentBinding passVerifyFragmentBinding = this.viewBinding;
        if (passVerifyFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyFragmentBinding = null;
        }
        passVerifyFragmentBinding.activateEditView.clearFocus();
        passVerifyFragmentBinding.annualPassEditView.clearFocus();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final String getActivateCode() {
        Editable text;
        PassVerifyFragmentBinding passVerifyFragmentBinding = this.viewBinding;
        CharSequence charSequenceTrim = null;
        if (passVerifyFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyFragmentBinding = null;
        }
        EditText editText = passVerifyFragmentBinding.activateEditView.getEditText();
        if (editText != null && (text = editText.getText()) != null) {
            charSequenceTrim = StringsKt.trim(text);
        }
        return String.valueOf(charSequenceTrim);
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "";
    }

    public final String getAnnualPassCode() {
        Editable text;
        PassVerifyFragmentBinding passVerifyFragmentBinding = this.viewBinding;
        CharSequence charSequenceTrim = null;
        if (passVerifyFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyFragmentBinding = null;
        }
        EditText editText = passVerifyFragmentBinding.annualPassEditView.getEditText();
        if (editText != null && (text = editText.getText()) != null) {
            charSequenceTrim = StringsKt.trim(text);
        }
        return String.valueOf(charSequenceTrim);
    }

    public final String getConfirmationId() {
        return this.confirmationId;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Subscribe
    public final void onAnnualPassInfoResponseEvent(FacialPassManager.AnnualPassInfoResponseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getPayload() != null) {
            this.confirmationId = event.getPayload().getEntitlement().getOrderConfirmationNumber();
            String productId = getProductId(event);
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
            ((AnnualPassActivationCodeVerifyActivity) activity).fillOrderNumberMap(productId, event.getPayload().getProductInstance().getName());
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
            ((AnnualPassActivationCodeVerifyActivity) activity2).fetchAnnualPassCardBgUrlFromRemote(productId);
            return;
        }
        FragmentActivity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        ((AnnualPassActivationCodeVerifyActivity) activity3).dismissDialog();
        FragmentActivity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        FragmentActivity activity5 = getActivity();
        Intrinsics.checkNotNull(activity5, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
        ((AnnualPassActivationCodeVerifyActivity) activity4).showToast(((AnnualPassActivationCodeVerifyActivity) activity5).getErrorMsgFromAcp(event.getPayload().getErrorCode(), false, ""));
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facialpass.di.FacialPassComponentProvider");
        this.facialPassManager = ((FacialPassComponentProvider) application).getFacialPassComponent().getFacialPassManager();
        ComponentActivity activity2 = getActivity();
        Object application2 = activity2 != null ? activity2.getApplication() : null;
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.wdpro.facialpass.di.FacialPassComponentProvider");
        ((FacialPassComponentProvider) application2).getFacialPassComponent().inject(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PassVerifyFragmentBinding passVerifyFragmentBindingInflate = PassVerifyFragmentBinding.inflate(inflater);
        this.viewBinding = passVerifyFragmentBindingInflate;
        if (passVerifyFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            passVerifyFragmentBindingInflate = null;
        }
        RelativeLayout root = passVerifyFragmentBindingInflate.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Subscribe
    public final void onGuestProfileCheckEvent(FacialPassManager.VerifyAnnualPassResponseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getPayload() != null) {
            if (event.getPayload().isSuccess()) {
                FacialPassManager facialPassManager = this.facialPassManager;
                if (facialPassManager != null) {
                    facialPassManager.getPassInfoByVisualId(getAnnualPassCode());
                    return;
                }
                return;
            }
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
            ((AnnualPassActivationCodeVerifyActivity) activity).dismissDialog();
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
            FragmentActivity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity");
            ((AnnualPassActivationCodeVerifyActivity) activity2).showToast(((AnnualPassActivationCodeVerifyActivity) activity3).getErrorMsgFromAcp(event.getPayload().getErrorCode(), false, ""));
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
        realNameFacialAnalyticsUtils.trackWithPageView(analyticsHelper, realNameFacialAnalyticsUtils.createInputCodeMap());
        initListener();
        initData();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }
}
