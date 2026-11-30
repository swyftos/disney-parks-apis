package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.dlr.fastpass_lib.DLRFastPassUIComponentProvider;
import com.disney.wdpro.dlr.fastpass_lib.MyPlanNavigationType;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.common.DLRFastPassNavigationEntriesProvider;
import com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassEnvironment;
import com.disney.wdpro.dlr.fastpass_lib.databinding.ShdrDspLandingActivityBinding;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRReviewAndConfirmFragment;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.DSPToH5Enum;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.DSPToH5Model;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRExperienceDetailArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRH5PartyToDSPModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDRSBPTrackingHelper;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDSPExtensUtilsKt;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDspExpansionAcpUtils;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRDspSharedViewModel;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDescriptionDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.media_player_lib.banner.fragment.BannerDialogFragment;
import com.disney.wdpro.media_player_lib.banner.util.FullScreenUtils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.CallToAction;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 p2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001pB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010MH\u0014J\b\u0010N\u001a\u00020KH\u0002J\b\u0010O\u001a\u00020KH\u0002J\b\u0010P\u001a\u00020KH\u0002J\b\u0010Q\u001a\u00020KH\u0002J\b\u0010R\u001a\u00020KH\u0002J\b\u0010S\u001a\u00020KH\u0002J\b\u0010T\u001a\u00020KH\u0002J\b\u0010U\u001a\u00020KH\u0002J\b\u0010V\u001a\u00020KH\u0002J\u0010\u0010W\u001a\u00020K2\u0006\u0010X\u001a\u00020YH\u0002J\u0010\u0010Z\u001a\u00020K2\u0006\u0010[\u001a\u00020\\H\u0002J\u0014\u0010]\u001a\u00020K*\u00020^2\u0006\u0010_\u001a\u00020`H\u0002J\u0010\u0010a\u001a\u00020K2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010b\u001a\u00020K2\u0006\u0010*\u001a\u00020cH\u0002J\u0010\u0010d\u001a\u00020K2\u0006\u0010*\u001a\u00020eH\u0002J\b\u0010f\u001a\u00020KH\u0016J\b\u0010g\u001a\u00020HH\u0002J\u0010\u0010h\u001a\u00020K2\u0006\u0010i\u001a\u00020\\H\u0002J\u0016\u0010j\u001a\u00020K2\f\u0010k\u001a\b\u0012\u0002\b\u0003\u0018\u00010lH\u0016J\u0012\u0010m\u001a\u00020K2\b\u0010n\u001a\u0004\u0018\u00010oH\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u001b\u00102\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b4\u00105R\u001b\u00108\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b:\u0010;R\u001b\u0010=\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\b?\u0010@R\u001b\u0010B\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u00107\u001a\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010I¨\u0006q"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/SHDRStandByPassLandingActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDescriptionDelegateAdapter$DescriptionWebClickListener;", "Lcom/disney/wdpro/support/views/CTASection$CTAListener;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "navigationEntryProvider", "Lcom/disney/wdpro/dlr/fastpass_lib/common/DLRFastPassNavigationEntriesProvider;", "getNavigationEntryProvider", "()Lcom/disney/wdpro/dlr/fastpass_lib/common/DLRFastPassNavigationEntriesProvider;", "setNavigationEntryProvider", "(Lcom/disney/wdpro/dlr/fastpass_lib/common/DLRFastPassNavigationEntriesProvider;)V", "dlrFastPassEnvironment", "Lcom/disney/wdpro/dlr/fastpass_lib/common/service/DLRFastPassEnvironment;", "getDlrFastPassEnvironment", "()Lcom/disney/wdpro/dlr/fastpass_lib/common/service/DLRFastPassEnvironment;", "setDlrFastPassEnvironment", "(Lcom/disney/wdpro/dlr/fastpass_lib/common/service/DLRFastPassEnvironment;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "trackingHelper", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;", "getTrackingHelper", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;", "setTrackingHelper", "(Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;)V", "sharedViewModel", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRDspSharedViewModel;", "getSharedViewModel", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRDspSharedViewModel;", "setSharedViewModel", "(Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRDspSharedViewModel;)V", "arguments", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceArguments;", "getArguments", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceArguments;", "setArguments", "(Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceArguments;)V", "binding", "Lcom/disney/wdpro/dlr/fastpass_lib/databinding/ShdrDspLandingActivityBinding;", "createPartyApc", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$CreateParty;", "getCreatePartyApc", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$CreateParty;", "createPartyApc$delegate", "Lkotlin/Lazy;", "chooseAnExperienceApc", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$ChooseAnExperience;", "getChooseAnExperienceApc", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$ChooseAnExperience;", "chooseAnExperienceApc$delegate", "reviewAndConfirmAcp", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$ReviewAndConfirm;", "getReviewAndConfirmAcp", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$ReviewAndConfirm;", "reviewAndConfirmAcp$delegate", "experienceDetailApc", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$DSPExperienceDetailCopy;", "getExperienceDetailApc", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$DSPExperienceDetailCopy;", "experienceDetailApc$delegate", "isHorizontalScree", "", "()Z", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setUpUi", "initListener", "initObserver", "observeLinkTicket", "observeHomePage", "observeNavigateToMyPlan", "observeNavigateToDpa", "observeChangeCategory", "observeEditGroup", HybridActionConstants.ACTION_NAVIGATION_DSP_TO_H5, "type", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/DSPToH5Enum;", "observeCurrentFragment", "currentFragment", "Landroidx/fragment/app/Fragment;", "setTextWithAnimation", "Lcom/google/android/material/textview/MaterialTextView;", "text", "", "observeNavigateToChooseAnExperience", "observeNavigateToReviewAndConfirm", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmArguments;", "observeNavigateToExperienceDetail", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailArguments;", "onBackPressed", "tryExperienceDetailBannerDialogOnBackPress", "navigateTo", "fragment", "onDescriptionClicked", "navigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "onCallToActionClicked", "callToAction", "Lcom/disney/wdpro/support/views/CallToAction;", "Companion", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRStandByPassLandingActivity extends BaseActivity implements FacilityDescriptionDelegateAdapter.DescriptionWebClickListener, CTASection.CTAListener {
    public static final String APP_HOME_PAGE_DEEPLINK = "wdpr-shdr://tabbar?path=wdpr-shdr://dynamicPage?pageCategory=Home Page";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DSP_BACK_TO_H5_MODEL = "dsp_back_to_h5_model";
    public static final String H5_TO_DSP_MODEL = "h5_to_dsp_model";

    @Inject
    public ACPUtils acpUtils;
    public SHDRChooseAnExperienceArguments arguments;
    private ShdrDspLandingActivityBinding binding;

    @Inject
    public DLRFastPassEnvironment dlrFastPassEnvironment;

    @Inject
    public DLRFastPassNavigationEntriesProvider navigationEntryProvider;
    public SHDRDspSharedViewModel sharedViewModel;

    @Inject
    public SHDRSBPTrackingHelper trackingHelper;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: createPartyApc$delegate, reason: from kotlin metadata */
    private final Lazy createPartyApc = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return SHDRStandByPassLandingActivity.createPartyApc_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: chooseAnExperienceApc$delegate, reason: from kotlin metadata */
    private final Lazy chooseAnExperienceApc = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return SHDRStandByPassLandingActivity.chooseAnExperienceApc_delegate$lambda$1(this.f$0);
        }
    });

    /* JADX INFO: renamed from: reviewAndConfirmAcp$delegate, reason: from kotlin metadata */
    private final Lazy reviewAndConfirmAcp = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return SHDRStandByPassLandingActivity.reviewAndConfirmAcp_delegate$lambda$2(this.f$0);
        }
    });

    /* JADX INFO: renamed from: experienceDetailApc$delegate, reason: from kotlin metadata */
    private final Lazy experienceDetailApc = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda14
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return SHDRStandByPassLandingActivity.experienceDetailApc_delegate$lambda$3(this.f$0);
        }
    });

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/SHDRStandByPassLandingActivity$Companion;", "", "<init>", "()V", "APP_HOME_PAGE_DEEPLINK", "", "H5_TO_DSP_MODEL", "DSP_BACK_TO_H5_MODEL", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) SHDRStandByPassLandingActivity.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SHDRDspExpansionAcpUtils.ChooseAnExperience chooseAnExperienceApc_delegate$lambda$1(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity) {
        return new SHDRDspExpansionAcpUtils.ChooseAnExperience(sHDRStandByPassLandingActivity.getAcpUtils());
    }

    public static final Intent createIntent(Context context) {
        return INSTANCE.createIntent(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SHDRDspExpansionAcpUtils.CreateParty createPartyApc_delegate$lambda$0(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity) {
        return new SHDRDspExpansionAcpUtils.CreateParty(sHDRStandByPassLandingActivity.getAcpUtils());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void dspBackToH5(DSPToH5Enum type) {
        DSPToH5Model dSPToH5Model = new DSPToH5Model(null, 1, null);
        dSPToH5Model.setNavigationFlag(type.getValue());
        Intent intentPutExtra = new Intent().putExtra(DSP_BACK_TO_H5_MODEL, SHDRDSPExtensUtilsKt.toJson(dSPToH5Model));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        setResult(-1, intentPutExtra);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SHDRDspExpansionAcpUtils.DSPExperienceDetailCopy experienceDetailApc_delegate$lambda$3(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity) {
        return new SHDRDspExpansionAcpUtils.DSPExperienceDetailCopy(sHDRStandByPassLandingActivity.getAcpUtils());
    }

    private final SHDRDspExpansionAcpUtils.ChooseAnExperience getChooseAnExperienceApc() {
        return (SHDRDspExpansionAcpUtils.ChooseAnExperience) this.chooseAnExperienceApc.getValue();
    }

    private final SHDRDspExpansionAcpUtils.CreateParty getCreatePartyApc() {
        return (SHDRDspExpansionAcpUtils.CreateParty) this.createPartyApc.getValue();
    }

    private final SHDRDspExpansionAcpUtils.DSPExperienceDetailCopy getExperienceDetailApc() {
        return (SHDRDspExpansionAcpUtils.DSPExperienceDetailCopy) this.experienceDetailApc.getValue();
    }

    private final SHDRDspExpansionAcpUtils.ReviewAndConfirm getReviewAndConfirmAcp() {
        return (SHDRDspExpansionAcpUtils.ReviewAndConfirm) this.reviewAndConfirmAcp.getValue();
    }

    private final void initListener() {
        ShdrDspLandingActivityBinding shdrDspLandingActivityBinding = this.binding;
        if (shdrDspLandingActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrDspLandingActivityBinding = null;
        }
        shdrDspLandingActivityBinding.backIcon.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SHDRStandByPassLandingActivity.initListener$lambda$4(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$4(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        sHDRStandByPassLandingActivity.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initObserver() {
        SHDRDspSharedViewModel sharedViewModel = getSharedViewModel();
        sharedViewModel.getNavigateToChooseAnExperience().observe(this, new Observer() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHDRStandByPassLandingActivity.initObserver$lambda$15$lambda$5(this.f$0, (SHDRChooseAnExperienceArguments) obj);
            }
        });
        sharedViewModel.getNavigateToReviewAndConfirm().observe(this, new Observer() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHDRStandByPassLandingActivity.initObserver$lambda$15$lambda$6(this.f$0, (SHDRReviewAndConfirmArguments) obj);
            }
        });
        sharedViewModel.getNavigateToExperienceDetail().observe(this, new Observer() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHDRStandByPassLandingActivity.initObserver$lambda$15$lambda$7(this.f$0, (SHDRExperienceDetailArguments) obj);
            }
        });
        sharedViewModel.getCurrentFragment().observe(this, new Observer() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHDRStandByPassLandingActivity.initObserver$lambda$15$lambda$8(this.f$0, (Fragment) obj);
            }
        });
        sharedViewModel.getEditGroup().observe(this, new Observer() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.observeEditGroup();
            }
        });
        sharedViewModel.getChangeCategory().observe(this, new Observer() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.observeChangeCategory();
            }
        });
        sharedViewModel.getNavigateToDpa().observe(this, new Observer() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.observeNavigateToDpa();
            }
        });
        sharedViewModel.getNavigateToMyPlan().observe(this, new Observer() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.observeNavigateToMyPlan();
            }
        });
        sharedViewModel.getNavigateToHomePage().observe(this, new Observer() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.observeHomePage();
            }
        });
        sharedViewModel.getLinkTicket().observe(this, new Observer() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.observeLinkTicket();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserver$lambda$15$lambda$5(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity, SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments) {
        Intrinsics.checkNotNull(sHDRChooseAnExperienceArguments);
        sHDRStandByPassLandingActivity.observeNavigateToChooseAnExperience(sHDRChooseAnExperienceArguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserver$lambda$15$lambda$6(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity, SHDRReviewAndConfirmArguments sHDRReviewAndConfirmArguments) {
        Intrinsics.checkNotNull(sHDRReviewAndConfirmArguments);
        sHDRStandByPassLandingActivity.observeNavigateToReviewAndConfirm(sHDRReviewAndConfirmArguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserver$lambda$15$lambda$7(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity, SHDRExperienceDetailArguments sHDRExperienceDetailArguments) {
        Intrinsics.checkNotNull(sHDRExperienceDetailArguments);
        sHDRStandByPassLandingActivity.observeNavigateToExperienceDetail(sHDRExperienceDetailArguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserver$lambda$15$lambda$8(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity, Fragment fragment) {
        Intrinsics.checkNotNull(fragment);
        sHDRStandByPassLandingActivity.observeCurrentFragment(fragment);
    }

    private final boolean isHorizontalScree() {
        return 2 == getResources().getConfiguration().orientation;
    }

    private final void navigateTo(Fragment fragment) {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.fragment_container);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setReorderingAllowed(true);
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.shdr_dsp_enter, R.anim.shdr_dsp_exit, R.anim.shdr_dsp_pop_enter, R.anim.shdr_dsp_pop_exit);
        fragmentTransactionBeginTransaction.add(R.id.fragment_container, fragment);
        if (fragmentFindFragmentById != null) {
            fragmentTransactionBeginTransaction.hide(fragmentFindFragmentById);
            fragmentTransactionBeginTransaction.addToBackStack(null);
        }
        fragmentTransactionBeginTransaction.commit();
        getSharedViewModel().onFragmentChange(fragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeChangeCategory() {
        dspBackToH5(DSPToH5Enum.DSP_TO_LANDING);
    }

    private final void observeCurrentFragment(Fragment currentFragment) {
        String pageName;
        if (currentFragment instanceof SHDRChooseAnExperienceFragment) {
            getTrackingHelper().trackChooseAnExperiencePageView();
            pageName = getChooseAnExperienceApc().getPageName();
        } else if (currentFragment instanceof SHDRReviewAndConfirmFragment) {
            getTrackingHelper().trackReviewAndConfirmPageView();
            pageName = getReviewAndConfirmAcp().getPageName();
        } else {
            pageName = currentFragment instanceof SHDRExperienceDetailFragment ? getExperienceDetailApc().getPageName() : "";
        }
        ShdrDspLandingActivityBinding shdrDspLandingActivityBinding = this.binding;
        if (shdrDspLandingActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrDspLandingActivityBinding = null;
        }
        MaterialTextView dspTitle = shdrDspLandingActivityBinding.dspTitle;
        Intrinsics.checkNotNullExpressionValue(dspTitle, "dspTitle");
        setTextWithAnimation(dspTitle, pageName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeEditGroup() {
        if (!(getSharedViewModel().getCurrentFragment().getValue() instanceof SHDRChooseAnExperienceFragment)) {
            throw new IllegalArgumentException("edit group should happened in choose an experience page");
        }
        dspBackToH5(DSPToH5Enum.DSP_TO_PARTY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeHomePage() {
        this.navigator.navigateTo((NavigationEntry) getNavigationEntryProvider().getMallNavigationEntry("wdpr-shdr://tabbar?path=wdpr-shdr://dynamicPage?pageCategory=Home Page"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeLinkTicket() {
    }

    private final void observeNavigateToChooseAnExperience(SHDRChooseAnExperienceArguments arguments) {
        SHDRChooseAnExperienceFragment.Companion companion = SHDRChooseAnExperienceFragment.INSTANCE;
        Bundle bundle = new Bundle();
        bundle.putSerializable("args", arguments);
        navigateTo(companion.newInstance(bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeNavigateToDpa() {
        this.navigator.navigateTo((NavigationEntry) getNavigationEntryProvider().getDpaNavigationEntry());
    }

    private final void observeNavigateToExperienceDetail(SHDRExperienceDetailArguments arguments) {
        navigateTo(SHDRExperienceDetailFragment.INSTANCE.newInstance(arguments));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeNavigateToMyPlan() {
        this.navigator.navigateTo((NavigationEntry) getNavigationEntryProvider().getMyPlanNavigationEntry(MyPlanNavigationType.MY_PLAN_DSP));
    }

    private final void observeNavigateToReviewAndConfirm(SHDRReviewAndConfirmArguments arguments) {
        SHDRReviewAndConfirmFragment.Companion companion = SHDRReviewAndConfirmFragment.INSTANCE;
        Bundle bundle = new Bundle();
        bundle.putSerializable("args", arguments);
        navigateTo(companion.newInstance(bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SHDRDspExpansionAcpUtils.ReviewAndConfirm reviewAndConfirmAcp_delegate$lambda$2(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity) {
        return new SHDRDspExpansionAcpUtils.ReviewAndConfirm(sHDRStandByPassLandingActivity.getAcpUtils());
    }

    private final void setTextWithAnimation(final MaterialTextView materialTextView, final String str) {
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = materialTextView.animate();
        viewPropertyAnimatorAnimate.withEndAction(new Runnable() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                SHDRStandByPassLandingActivity.setTextWithAnimation$lambda$19$lambda$18(materialTextView, str, viewPropertyAnimatorAnimate);
            }
        });
        viewPropertyAnimatorAnimate.alpha(0.6f);
        viewPropertyAnimatorAnimate.setDuration(200L);
        viewPropertyAnimatorAnimate.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTextWithAnimation$lambda$19$lambda$18(MaterialTextView materialTextView, String str, ViewPropertyAnimator viewPropertyAnimator) {
        materialTextView.setText(str);
        viewPropertyAnimator.setDuration(200L);
        viewPropertyAnimator.alpha(1.0f);
        viewPropertyAnimator.start();
    }

    private final void setUpUi() {
        initListener();
        initObserver();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean tryExperienceDetailBannerDialogOnBackPress() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(FinderDetailFragment.TAG);
        if (fragmentFindFragmentByTag == null || !(fragmentFindFragmentByTag instanceof BannerDialogFragment)) {
            return false;
        }
        if (isHorizontalScree()) {
            FullScreenUtils.INSTANCE.setScreenOrientation(this, 1);
        } else {
            ((BannerDialogFragment) fragmentFindFragmentByTag).dismiss();
        }
        return true;
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final SHDRChooseAnExperienceArguments getArguments() {
        SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments = this.arguments;
        if (sHDRChooseAnExperienceArguments != null) {
            return sHDRChooseAnExperienceArguments;
        }
        Intrinsics.throwUninitializedPropertyAccessException("arguments");
        return null;
    }

    public final DLRFastPassEnvironment getDlrFastPassEnvironment() {
        DLRFastPassEnvironment dLRFastPassEnvironment = this.dlrFastPassEnvironment;
        if (dLRFastPassEnvironment != null) {
            return dLRFastPassEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dlrFastPassEnvironment");
        return null;
    }

    public final DLRFastPassNavigationEntriesProvider getNavigationEntryProvider() {
        DLRFastPassNavigationEntriesProvider dLRFastPassNavigationEntriesProvider = this.navigationEntryProvider;
        if (dLRFastPassNavigationEntriesProvider != null) {
            return dLRFastPassNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntryProvider");
        return null;
    }

    public final SHDRDspSharedViewModel getSharedViewModel() {
        SHDRDspSharedViewModel sHDRDspSharedViewModel = this.sharedViewModel;
        if (sHDRDspSharedViewModel != null) {
            return sHDRDspSharedViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
        return null;
    }

    public final SHDRSBPTrackingHelper getTrackingHelper() {
        SHDRSBPTrackingHelper sHDRSBPTrackingHelper = this.trackingHelper;
        if (sHDRSBPTrackingHelper != null) {
            return sHDRSBPTrackingHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("trackingHelper");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onBackPressed() {
        if (tryExperienceDetailBannerDialogOnBackPress()) {
            return;
        }
        if (((Fragment) getSharedViewModel().getCurrentFragment().getValue()) instanceof SHDRChooseAnExperienceFragment) {
            dspBackToH5(DSPToH5Enum.DSP_TO_PARTY);
            return;
        }
        super.onBackPressed();
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.fragment_container);
        if (fragmentFindFragmentById == null) {
            return;
        }
        getSharedViewModel().onFragmentChange(fragmentFindFragmentById);
    }

    @Override // com.disney.wdpro.support.views.CTASection.CTAListener
    public void onCallToActionClicked(CallToAction callToAction) {
        NavigationEntry navigation;
        if (callToAction == null || (navigation = callToAction.getNavigation()) == null) {
            return;
        }
        this.navigator.navigateTo(navigation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        ShdrDspLandingActivityBinding shdrDspLandingActivityBindingInflate = ShdrDspLandingActivityBinding.inflate(getLayoutInflater());
        this.binding = shdrDspLandingActivityBindingInflate;
        SHDRH5PartyToDSPModel sHDRH5PartyToDSPModel = null;
        if (shdrDspLandingActivityBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrDspLandingActivityBindingInflate = null;
        }
        setContentView(shdrDspLandingActivityBindingInflate.getRoot());
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.dlr.fastpass_lib.DLRFastPassUIComponentProvider");
        ((DLRFastPassUIComponentProvider) application).getDLRFastPassUIComponent().inject(this);
        setSharedViewModel((SHDRDspSharedViewModel) ViewModelProviders.of(this).get(SHDRDspSharedViewModel.class));
        if (savedInstanceState == null) {
            Bundle extras = getIntent().getExtras();
            if (extras != null && (string = extras.getString(H5_TO_DSP_MODEL)) != null) {
                sHDRH5PartyToDSPModel = (SHDRH5PartyToDSPModel) SHDRDSPExtensUtilsKt.toObj(string, SHDRH5PartyToDSPModel.class);
            }
            if (sHDRH5PartyToDSPModel == null) {
                finish();
                return;
            }
            setArguments(getSharedViewModel().generateChooseAnExperienceArguments(sHDRH5PartyToDSPModel));
            Fragment fragmentNewInstance = SHDRChooseAnExperienceFragment.INSTANCE.newInstance(BundleKt.bundleOf(TuplesKt.to("args", getArguments())));
            getSharedViewModel().onFragmentChange(fragmentNewInstance);
            navigateTo(fragmentNewInstance);
        }
        setUpUi();
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FacilityDescriptionDelegateAdapter.DescriptionWebClickListener
    public void onDescriptionClicked(NavigationEntry navigationEntry) {
        if (navigationEntry != null) {
            this.navigator.navigateTo(navigationEntry);
        }
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setArguments(SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments) {
        Intrinsics.checkNotNullParameter(sHDRChooseAnExperienceArguments, "<set-?>");
        this.arguments = sHDRChooseAnExperienceArguments;
    }

    public final void setDlrFastPassEnvironment(DLRFastPassEnvironment dLRFastPassEnvironment) {
        Intrinsics.checkNotNullParameter(dLRFastPassEnvironment, "<set-?>");
        this.dlrFastPassEnvironment = dLRFastPassEnvironment;
    }

    public final void setNavigationEntryProvider(DLRFastPassNavigationEntriesProvider dLRFastPassNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(dLRFastPassNavigationEntriesProvider, "<set-?>");
        this.navigationEntryProvider = dLRFastPassNavigationEntriesProvider;
    }

    public final void setSharedViewModel(SHDRDspSharedViewModel sHDRDspSharedViewModel) {
        Intrinsics.checkNotNullParameter(sHDRDspSharedViewModel, "<set-?>");
        this.sharedViewModel = sHDRDspSharedViewModel;
    }

    public final void setTrackingHelper(SHDRSBPTrackingHelper sHDRSBPTrackingHelper) {
        Intrinsics.checkNotNullParameter(sHDRSBPTrackingHelper, "<set-?>");
        this.trackingHelper = sHDRSBPTrackingHelper;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
