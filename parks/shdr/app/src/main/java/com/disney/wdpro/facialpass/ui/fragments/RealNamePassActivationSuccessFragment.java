package com.disney.wdpro.facialpass.ui.fragments;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import com.disney.wdpro.facialpass.Utils.ViewUtils;
import com.disney.wdpro.facialpass.databinding.RealNamePassActivationSuccessFragmentBinding;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.models.PassActivateResult;
import com.disney.wdpro.facialpass.ui.activities.PassActivationActivity;
import com.disney.wdpro.facialpass.ui.views.AnnualPassCardView;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FacialActivateInfo;
import com.disney.wdpro.support.acp.model.FacialPassSetting;
import com.disney.wdpro.support.acp.model.FacialPassSuccessData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J&\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0002J\b\u0010\u0019\u001a\u00020\u000fH\u0002J\b\u0010\u001a\u001a\u00020\u000fH\u0002J\b\u0010\u001b\u001a\u00020\u000fH\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/fragments/RealNamePassActivationSuccessFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "activateResult", "Lcom/disney/wdpro/facialpass/service/models/PassActivateResult;", "<init>", "(Lcom/disney/wdpro/facialpass/service/models/PassActivateResult;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "binding", "Lcom/disney/wdpro/facialpass/databinding/RealNamePassActivationSuccessFragmentBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initViews", "initListener", "initData", "showRedemptionSuccessInformation", "getAnalyticsPageName", "", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RealNamePassActivationSuccessFragment extends BaseFragment {

    @Inject
    public ACPUtils acpUtils;
    private final PassActivateResult activateResult;
    private RealNamePassActivationSuccessFragmentBinding binding;

    public RealNamePassActivationSuccessFragment(PassActivateResult passActivateResult) {
        this.activateResult = passActivateResult;
    }

    private final void initData() {
        int i = getResources().getDisplayMetrics().heightPixels;
        RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding = this.binding;
        if (realNamePassActivationSuccessFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            realNamePassActivationSuccessFragmentBinding = null;
        }
        AnnualPassCardView annualPassCardView = realNamePassActivationSuccessFragmentBinding.activationCardView;
        ViewGroup.LayoutParams layoutParams = annualPassCardView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(0, (int) (i * 0.25f), 0, 0);
        annualPassCardView.setLayoutParams(marginLayoutParams);
        annualPassCardView.setCardInfo(this.activateResult);
        showRedemptionSuccessInformation();
    }

    private final void initListener() {
        RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding = this.binding;
        RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding2 = null;
        if (realNamePassActivationSuccessFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            realNamePassActivationSuccessFragmentBinding = null;
        }
        realNamePassActivationSuccessFragmentBinding.titleBackImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassActivationSuccessFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RealNamePassActivationSuccessFragment.initListener$lambda$0(this.f$0, view);
            }
        });
        RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding3 = this.binding;
        if (realNamePassActivationSuccessFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            realNamePassActivationSuccessFragmentBinding2 = realNamePassActivationSuccessFragmentBinding3;
        }
        realNamePassActivationSuccessFragmentBinding2.bindAnnualPassTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassActivationSuccessFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RealNamePassActivationSuccessFragment.initListener$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$0(RealNamePassActivationSuccessFragment realNamePassActivationSuccessFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        PassActivationActivity passActivationActivity = (PassActivationActivity) realNamePassActivationSuccessFragment.getActivity();
        if (passActivationActivity != null) {
            passActivationActivity.onBackPressed();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$1(RealNamePassActivationSuccessFragment realNamePassActivationSuccessFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper = realNamePassActivationSuccessFragment.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        realNameFacialAnalyticsUtils.trackWithCTAClick(analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createRedeemSuccessMap(), FacialPassConstants.ANALYTICS_VALUE_BIND_AP_RIGHTS));
        FragmentActivity activity = realNamePassActivationSuccessFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.facialpass.ui.activities.PassActivationActivity");
        ((PassActivationActivity) activity).activationButtonClick(true, true);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initViews() {
        RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding = this.binding;
        if (realNamePassActivationSuccessFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            realNamePassActivationSuccessFragmentBinding = null;
        }
        realNamePassActivationSuccessFragmentBinding.activationCardLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassActivationSuccessFragment.initViews.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
                RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding2 = RealNamePassActivationSuccessFragment.this.binding;
                RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding3 = null;
                if (realNamePassActivationSuccessFragmentBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    realNamePassActivationSuccessFragmentBinding2 = null;
                }
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = -ViewUtils.getStatusBarHeight(realNamePassActivationSuccessFragmentBinding2.activationCardLayout.getContext());
                layoutParams.topToTop = 0;
                RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding4 = RealNamePassActivationSuccessFragment.this.binding;
                if (realNamePassActivationSuccessFragmentBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    realNamePassActivationSuccessFragmentBinding4 = null;
                }
                realNamePassActivationSuccessFragmentBinding4.activationCardLayout.setLayoutParams(layoutParams);
                RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding5 = RealNamePassActivationSuccessFragment.this.binding;
                if (realNamePassActivationSuccessFragmentBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    realNamePassActivationSuccessFragmentBinding3 = realNamePassActivationSuccessFragmentBinding5;
                }
                realNamePassActivationSuccessFragmentBinding3.activationCardLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0084 A[PHI: r1
  0x0084: PHI (r1v5 java.lang.String) = (r1v3 java.lang.String), (r1v7 java.lang.String), (r1v9 java.lang.String), (r1v11 java.lang.String) binds: [B:52:0x00bf, B:47:0x00b2, B:39:0x009b, B:30:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bb  */
    private final void showRedemptionSuccessInformation() {
        String redeemSuccessBackground;
        FacialPassSuccessData successContent;
        String standard;
        String str;
        FacialPassSetting facialPassSetting = getAcpUtils().getFacialPassSetting();
        if (facialPassSetting != null) {
            FacialActivateInfo apRedeemInfo = facialPassSetting.getApRedeemInfo();
            if (apRedeemInfo == null || (redeemSuccessBackground = apRedeemInfo.getRedeemSuccessBackground()) == null) {
                redeemSuccessBackground = "";
            }
            RequestBuilder<Drawable> requestBuilderApply = Glide.with(requireContext()).load(redeemSuccessBackground).apply((BaseRequestOptions<?>) RequestOptions.placeholderOf(R.drawable.bg_annual_pass_redeem_success)).apply((BaseRequestOptions<?>) RequestOptions.errorOf(R.drawable.bg_annual_pass_redeem_success));
            RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding = this.binding;
            RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding2 = null;
            if (realNamePassActivationSuccessFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                realNamePassActivationSuccessFragmentBinding = null;
            }
            requestBuilderApply.into(realNamePassActivationSuccessFragmentBinding.successBackgroundImageView);
            PassActivateResult passActivateResult = this.activateResult;
            String selectedPassType = passActivateResult != null ? passActivateResult.getSelectedPassType() : null;
            if (selectedPassType == null) {
                successContent = facialPassSetting.getSuccessContent();
                if (successContent != null || (standard = successContent.getStandard()) == null) {
                    str = "";
                } else {
                    str = standard;
                }
            } else {
                int iHashCode = selectedPassType.hashCode();
                if (iHashCode != -905957840) {
                    if (iHashCode != 94631196) {
                        if (iHashCode == 270940796 && selectedPassType.equals(FacialPassConstants.AgeGroup.DISABLED)) {
                            FacialPassSuccessData successContent2 = facialPassSetting.getSuccessContent();
                            if (successContent2 == null || (standard = successContent2.getDisabled()) == null) {
                                str = "";
                            } else {
                                str = standard;
                            }
                        } else {
                            successContent = facialPassSetting.getSuccessContent();
                            if (successContent != null) {
                            }
                            str = "";
                        }
                    } else if (selectedPassType.equals("child")) {
                        FacialPassSuccessData successContent3 = facialPassSetting.getSuccessContent();
                        if (successContent3 == null || (standard = successContent3.getChild()) == null) {
                            str = "";
                        } else {
                            str = standard;
                        }
                    } else {
                        successContent = facialPassSetting.getSuccessContent();
                        if (successContent != null) {
                        }
                        str = "";
                    }
                } else if (selectedPassType.equals(FacialPassConstants.AgeGroup.SENIOR)) {
                    FacialPassSuccessData successContent4 = facialPassSetting.getSuccessContent();
                    if (successContent4 == null || (standard = successContent4.getSenior()) == null) {
                        str = "";
                    } else {
                        str = standard;
                    }
                } else {
                    successContent = facialPassSetting.getSuccessContent();
                    if (successContent != null) {
                    }
                    str = "";
                }
            }
            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(str, "\\n", "\n", false, 4, (Object) null), "\\\\n", "\n", false, 4, (Object) null);
            RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding3 = this.binding;
            if (realNamePassActivationSuccessFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                realNamePassActivationSuccessFragmentBinding2 = realNamePassActivationSuccessFragmentBinding3;
            }
            realNamePassActivationSuccessFragmentBinding2.footerContentTextView.setText(strReplace$default);
        }
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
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
        ((FacialPassComponentProvider) application).getFacialPassComponent().inject(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = RealNamePassActivationSuccessFragmentBinding.inflate(inflater, container, false);
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        realNameFacialAnalyticsUtils.trackWithPageView(analyticsHelper, realNameFacialAnalyticsUtils.createRedeemSuccessMap());
        initViews();
        initListener();
        initData();
        RealNamePassActivationSuccessFragmentBinding realNamePassActivationSuccessFragmentBinding = this.binding;
        if (realNamePassActivationSuccessFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            realNamePassActivationSuccessFragmentBinding = null;
        }
        ConstraintLayout root = realNamePassActivationSuccessFragmentBinding.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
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

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }
}
