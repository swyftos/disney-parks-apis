package com.disney.wdpro.smed_ui.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.R;
import com.disney.wdpro.hybrid_framework.ui.fragment.HybridCommonFragment;
import com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment;
import com.disney.wdpro.hybrid_framework.ui.listener.HybridSmedAction;
import com.disney.wdpro.smed_ui.create_party.common.HarmonyNavigationEntriesProvider;
import com.disney.wdpro.smed_ui.databinding.ActivitySmedLandingBinding;
import com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider;
import com.disney.wdpro.smed_ui.model.LandingToSmedModel;
import com.disney.wdpro.smed_ui.model.SMED_PAGE_ENUM;
import com.disney.wdpro.smed_ui.model.SmedEnvironment;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.smed_ui.ui.fragment.TCDialogFragment;
import com.disney.wdpro.smed_ui.ui.fragment.TCFragmentState;
import com.disney.wdpro.smed_ui.ui.fragment.TCViewModel;
import com.disney.wdpro.smed_ui.utils.ExtensUtilsKt;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.anim.SlideInOutFromRightAnimation;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0001AB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102H\u0014J\b\u00103\u001a\u000200H\u0014J\b\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u000200H\u0002J\b\u00107\u001a\u000200H\u0002J\b\u00108\u001a\u000200H\u0002J\b\u00109\u001a\u000200H\u0002J\b\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u00020;H\u0002J\b\u0010=\u001a\u000200H\u0002J\u0012\u0010>\u001a\u0002002\b\u0010?\u001a\u0004\u0018\u00010@H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020*X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006B"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/SmedLandingActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/hybrid_framework/ui/listener/HybridSmedAction;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "environment", "Lcom/disney/wdpro/smed_ui/model/SmedEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/smed_ui/model/SmedEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/smed_ui/model/SmedEnvironment;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "harmonyAnalyticsHelper", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "getHarmonyAnalyticsHelper", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "setHarmonyAnalyticsHelper", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;)V", "navigationEntriesProvider", "Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;)V", "binding", "Lcom/disney/wdpro/smed_ui/databinding/ActivitySmedLandingBinding;", "tcDialogFragment", "Lcom/disney/wdpro/smed_ui/ui/fragment/TCDialogFragment;", "tcViewModel", "Lcom/disney/wdpro/smed_ui/ui/fragment/TCViewModel;", "hybridCommonFragment", "Lcom/disney/wdpro/hybrid_framework/ui/fragment/HybridCommonFragment;", "getHybridCommonFragment", "()Lcom/disney/wdpro/hybrid_framework/ui/fragment/HybridCommonFragment;", "setHybridCommonFragment", "(Lcom/disney/wdpro/hybrid_framework/ui/fragment/HybridCommonFragment;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "getFragmentInstance", "Lcom/disney/wdpro/hybrid_framework/ui/fragment/HybridWebViewFragment;", "observeLiveData", "gotoCreateParty", "gotoPrizeRecord", "gotoSmedTC", "isShowNetworkErrorBanner", "", "isNetworkConnected", "showNetworkErrorBanner", "navigateLandingToSmed", "modelJson", "", "Companion", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SmedLandingActivity extends BaseActivity implements HybridSmedAction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    private ActivitySmedLandingBinding binding;

    @Inject
    public SmedEnvironment environment;

    @Inject
    public HarmonyAnalyticsHelper harmonyAnalyticsHelper;
    public HybridCommonFragment hybridCommonFragment;

    @Inject
    public HarmonyNavigationEntriesProvider navigationEntriesProvider;
    private TCDialogFragment tcDialogFragment;
    private TCViewModel tcViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/SmedLandingActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) SmedLandingActivity.class);
        }
    }

    private final HybridWebViewFragment getFragmentInstance() {
        setHybridCommonFragment(HybridCommonFragment.INSTANCE.newInstance(getEnvironment().getLandingPageUrl(), true));
        return getHybridCommonFragment();
    }

    private final void gotoCreateParty() {
        if (isShowNetworkErrorBanner()) {
            return;
        }
        getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_LANDING, HarmonyAnalyticsValue.CTA_CLICK_TO_DRAW);
        this.navigator.navigateTo((NavigationEntry) getNavigationEntriesProvider().getSmedToHybridPartyNavigationEntry());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void gotoPrizeRecord() {
        if (isShowNetworkErrorBanner()) {
            return;
        }
        getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_LANDING, HarmonyAnalyticsValue.CTA_VIEW_DRAW_RESULT);
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(LuckyDrawHistoryActivity.INSTANCE.createIntent(this)).withAnimations(new SlideInOutFromRightAnimation())).withLoginCheck()).build());
    }

    private final void gotoSmedTC() {
        getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_LANDING, "tnc");
        TCDialogFragment tCDialogFragmentNewInstance = TCDialogFragment.INSTANCE.newInstance();
        this.tcDialogFragment = tCDialogFragmentNewInstance;
        if (tCDialogFragmentNewInstance != null) {
            tCDialogFragmentNewInstance.show(getSupportFragmentManager(), "landing_tc_dialog");
        }
        TCViewModel tCViewModel = this.tcViewModel;
        if (tCViewModel != null) {
            tCViewModel.changeState(TCFragmentState.Show);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isNetworkConnected() {
        Object systemService = getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    private final boolean isShowNetworkErrorBanner() {
        if (isNetworkConnected()) {
            return false;
        }
        showNetworkErrorBanner();
        return true;
    }

    private final void observeLiveData() {
        LiveData tcDialogState;
        TCViewModel tCViewModel = this.tcViewModel;
        if (tCViewModel == null || (tcDialogState = tCViewModel.getTcDialogState()) == null) {
            return;
        }
        tcDialogState.observe(this, new Observer() { // from class: com.disney.wdpro.smed_ui.ui.activities.SmedLandingActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmedLandingActivity.observeLiveData$lambda$1(this.f$0, (TCFragmentState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$1(SmedLandingActivity smedLandingActivity, TCFragmentState tCFragmentState) {
        TCDialogFragment tCDialogFragment;
        if (tCFragmentState == null || tCFragmentState != TCFragmentState.Dismiss || (tCDialogFragment = smedLandingActivity.tcDialogFragment) == null) {
            return;
        }
        tCDialogFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void onCreate$lambda$0(SmedLandingActivity smedLandingActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        smedLandingActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showNetworkErrorBanner() {
        MulanBanner.from(getString(R.string.common_no_internet_connection), this).setBannerType(MulanBanner.BannerType.ERROR).cancelable().show();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final SmedEnvironment getEnvironment() {
        SmedEnvironment smedEnvironment = this.environment;
        if (smedEnvironment != null) {
            return smedEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("environment");
        return null;
    }

    public final HarmonyAnalyticsHelper getHarmonyAnalyticsHelper() {
        HarmonyAnalyticsHelper harmonyAnalyticsHelper = this.harmonyAnalyticsHelper;
        if (harmonyAnalyticsHelper != null) {
            return harmonyAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("harmonyAnalyticsHelper");
        return null;
    }

    public final HybridCommonFragment getHybridCommonFragment() {
        HybridCommonFragment hybridCommonFragment = this.hybridCommonFragment;
        if (hybridCommonFragment != null) {
            return hybridCommonFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hybridCommonFragment");
        return null;
    }

    public final HarmonyNavigationEntriesProvider getNavigationEntriesProvider() {
        HarmonyNavigationEntriesProvider harmonyNavigationEntriesProvider = this.navigationEntriesProvider;
        if (harmonyNavigationEntriesProvider != null) {
            return harmonyNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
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

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridSmedAction
    public void navigateLandingToSmed(String modelJson) {
        LandingToSmedModel landingToSmedModel = modelJson != null ? (LandingToSmedModel) ExtensUtilsKt.toObj(modelJson, LandingToSmedModel.class) : null;
        String pageName = landingToSmedModel != null ? landingToSmedModel.getPageName() : null;
        if (Intrinsics.areEqual(pageName, SMED_PAGE_ENUM.RUN_LUCKY_DRAW.getPage())) {
            gotoCreateParty();
        } else if (Intrinsics.areEqual(pageName, SMED_PAGE_ENUM.PRIZE_REVORD.getPage())) {
            gotoPrizeRecord();
        } else if (Intrinsics.areEqual(pageName, SMED_PAGE_ENUM.SMED_TC.getPage())) {
            gotoSmedTC();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider");
        ((HarmonyUIComponentProvider) application).getHarmonyUIComponent().inject(this);
        super.onCreate(savedInstanceState);
        ActivitySmedLandingBinding activitySmedLandingBindingInflate = ActivitySmedLandingBinding.inflate(getLayoutInflater());
        this.binding = activitySmedLandingBindingInflate;
        ActivitySmedLandingBinding activitySmedLandingBinding = null;
        if (activitySmedLandingBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySmedLandingBindingInflate = null;
        }
        setContentView(activitySmedLandingBindingInflate.getRoot());
        this.tcViewModel = (TCViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(TCViewModel.class);
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().add(com.disney.wdpro.smed_ui.R.id.fragment_container, getFragmentInstance()).commit();
        }
        ActivitySmedLandingBinding activitySmedLandingBinding2 = this.binding;
        if (activitySmedLandingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySmedLandingBinding = activitySmedLandingBinding2;
        }
        activitySmedLandingBinding.titleBackLinearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.SmedLandingActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmedLandingActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
        observeLiveData();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        getHarmonyAnalyticsHelper().trackPageView(HarmonyAnalyticsValue.PAGE_LANDING);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setEnvironment(SmedEnvironment smedEnvironment) {
        Intrinsics.checkNotNullParameter(smedEnvironment, "<set-?>");
        this.environment = smedEnvironment;
    }

    public final void setHarmonyAnalyticsHelper(HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(harmonyAnalyticsHelper, "<set-?>");
        this.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public final void setHybridCommonFragment(HybridCommonFragment hybridCommonFragment) {
        Intrinsics.checkNotNullParameter(hybridCommonFragment, "<set-?>");
        this.hybridCommonFragment = hybridCommonFragment;
    }

    public final void setNavigationEntriesProvider(HarmonyNavigationEntriesProvider harmonyNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(harmonyNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = harmonyNavigationEntriesProvider;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
