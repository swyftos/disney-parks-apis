package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.default.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickyHeaderDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MASwitchWithLoaderDelegateAdapter;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.views.MASwitchWithLoader;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.dcl_magicband_plus.R$id;
import com.go.disney.disneycruise.dcl_magicband_plus.R$layout;
import com.go.disney.disneycruise.dcl_magicband_plus.R$string;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionComponentProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMediaType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.HawkeyeHubGuest;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.adapter.HawkeyeSettingsModalAdapter;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.adapter.HawkeyeSettingsModalItemDecoration;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HawkeyeSettingsModalFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 @2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001b\u0010<\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "initViewModel", "Landroid/app/Activity;", "activity", "initDependencyInjection", "(Landroid/app/Activity;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$SettingsModalScreenState;", "state", "handleStateChanges", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$SettingsModalScreenState;)V", "initializeRecyclerView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory$dcl_magicband_plus_release", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$dcl_magicband_plus_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "loaderConfig", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "getLoaderConfig$dcl_magicband_plus_release", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "setLoaderConfig$dcl_magicband_plus_release", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;)V", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;", "switchColors", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;", "getSwitchColors$dcl_magicband_plus_release", "()Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;", "setSwitchColors$dcl_magicband_plus_release", "(Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;)V", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel;", "hawkeyeSettingsViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getHawkeyeSettingsViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setHawkeyeSettingsViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel;", "viewModel", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/adapter/HawkeyeSettingsModalAdapter;", "settingsModalAdapter", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/adapter/HawkeyeSettingsModalAdapter;", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeSettingsModalFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSettingsModalFragment.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,136:1\n11#2,3:137\n14#2:141\n11#3:140\n*S KotlinDebug\n*F\n+ 1 HawkeyeSettingsModalFragment.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalFragment\n*L\n51#1:137,3\n51#1:141\n51#1:140\n*E\n"})
public final class HawkeyeSettingsModalFragment extends Fragment implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Trace _nr_trace;

    @Inject
    public DclViewModelFactory<HawkeyeSettingsModalViewModel> hawkeyeSettingsViewModelFactory;

    @Inject
    public MALoaderLayout.Config loaderConfig;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;
    private HawkeyeSettingsModalAdapter settingsModalAdapter;

    @Inject
    public MASwitchWithLoader.MASwitchColors switchColors;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return HawkeyeSettingsModalFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final MALoaderLayout.Config getLoaderConfig$dcl_magicband_plus_release() {
        MALoaderLayout.Config config = this.loaderConfig;
        if (config != null) {
            return config;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loaderConfig");
        return null;
    }

    public final MASwitchWithLoader.MASwitchColors getSwitchColors$dcl_magicband_plus_release() {
        MASwitchWithLoader.MASwitchColors mASwitchColors = this.switchColors;
        if (mASwitchColors != null) {
            return mASwitchColors;
        }
        Intrinsics.throwUninitializedPropertyAccessException("switchColors");
        return null;
    }

    public final DclViewModelFactory<HawkeyeSettingsModalViewModel> getHawkeyeSettingsViewModelFactory() {
        DclViewModelFactory<HawkeyeSettingsModalViewModel> dclViewModelFactory = this.hawkeyeSettingsViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hawkeyeSettingsViewModelFactory");
        return null;
    }

    private final HawkeyeSettingsModalViewModel getViewModel() {
        return (HawkeyeSettingsModalViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeSettingsModalViewModel viewModel_delegate$lambda$0(HawkeyeSettingsModalFragment hawkeyeSettingsModalFragment) {
        return (HawkeyeSettingsModalViewModel) ViewModelProviders.of(hawkeyeSettingsModalFragment, hawkeyeSettingsModalFragment.getHawkeyeSettingsViewModelFactory()).get(HawkeyeSettingsModalViewModel.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeSettingsModalFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeSettingsModalFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.hawkeye_fragement_settings_modal, container, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initViewModel();
    }

    private final void initViewModel() {
        HawkeyeMediaType.HawkeyeMagicBandPlus hawkeyeMagicBandPlus;
        Bundle arguments;
        HawkeyeHubGuest hawkeyeHubGuest;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        initDependencyInjection(fragmentActivityRequireActivity);
        getViewModel().getScreenState().observe(getViewLifecycleOwner(), new HawkeyeSettingsModalFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalFragment$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return HawkeyeSettingsModalFragment.initViewModel$lambda$1(this.f$0, (HawkeyeSettingsModalViewModel.SettingsModalScreenState) obj);
            }
        }));
        AppCompatActivity appCompatActivityRequireActivity = requireActivity();
        if ((appCompatActivityRequireActivity instanceof AppCompatActivity ? appCompatActivityRequireActivity : null) != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (hawkeyeMagicBandPlus = (HawkeyeMediaType.HawkeyeMagicBandPlus) arguments2.getParcelable("HAWKEYE_MAGIC_BAND_PLUS")) == null || (arguments = getArguments()) == null || (hawkeyeHubGuest = (HawkeyeHubGuest) arguments.getParcelable("HAWKEYE_GUEST")) == null) {
                return;
            } else {
                getViewModel().initialization(hawkeyeMagicBandPlus, hawkeyeHubGuest);
            }
        }
        this.settingsModalAdapter = new HawkeyeSettingsModalAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MAStickyHeaderDelegateAdapter.Companion.getVIEW_TYPE()), new MAStickyHeaderDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MASwitchWithLoaderDelegateAdapter.Companion.getVIEW_TYPE()), new MASwitchWithLoaderDelegateAdapter(getLoaderConfig$dcl_magicband_plus_release(), getSwitchColors$dcl_magicband_plus_release()))}));
        initializeRecyclerView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit initViewModel$lambda$1(HawkeyeSettingsModalFragment hawkeyeSettingsModalFragment, HawkeyeSettingsModalViewModel.SettingsModalScreenState settingsModalScreenState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(settingsModalScreenState);
        hawkeyeSettingsModalFragment.handleStateChanges(settingsModalScreenState);
        return Unit.INSTANCE;
    }

    private final void initDependencyInjection(Activity activity) {
        ComponentCallbacks2 application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionComponentProvider");
        ((ManagementOptionComponentProvider) application).getManagementOptionComponent().inject(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleStateChanges(HawkeyeSettingsModalViewModel.SettingsModalScreenState state) throws NoWhenBranchMatchedException {
        Button button;
        if (state instanceof HawkeyeSettingsModalViewModel.SettingsModalScreenState.ScreenContentToDisplay) {
            ListAdapter listAdapter = this.settingsModalAdapter;
            if (listAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsModalAdapter");
                listAdapter = null;
            }
            listAdapter.submitList(((HawkeyeSettingsModalViewModel.SettingsModalScreenState.ScreenContentToDisplay) state).getViewItems());
            RecyclerView.Adapter adapter = this.settingsModalAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsModalAdapter");
                adapter = null;
            }
            adapter.notifyDataSetChanged();
            View view = getView();
            if (view == null || (button = (Button) view.findViewById(R$id.settingsModalCloseBtn)) == null) {
                return;
            }
            ViewExtensionsKt.setOnDebouncedClickListener$default(button, 0, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalFragment$$ExternalSyntheticLambda3
                public final Object invoke() {
                    return HawkeyeSettingsModalFragment.handleStateChanges$lambda$3(this.f$0);
                }
            }, 1, (Object) null);
            return;
        }
        if (!(state instanceof HawkeyeSettingsModalViewModel.SettingsModalScreenState.SettingsModalError)) {
            throw new NoWhenBranchMatchedException();
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        MADefaultBannerFactory mADefaultBannerFactory = new MADefaultBannerFactory(fragmentActivityRequireActivity, lifecycle);
        String string = getString(R$string.magicband_settings_connection_lost_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        mADefaultBannerFactory.showBanner(new MABannerConfig(string, getString(R$string.magicband_settings_connection_lost_title), new MABannerConfig.CtaConfig(false, new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalFragment$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return HawkeyeSettingsModalFragment.handleStateChanges$lambda$4(this.f$0, (MABannerAction) obj);
            }
        }, 1, (DefaultConstructorMarker) null), (Throwable) null, 8, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStateChanges$lambda$3(HawkeyeSettingsModalFragment hawkeyeSettingsModalFragment) {
        hawkeyeSettingsModalFragment.getViewModel().saveButtonClick();
        FragmentActivity activity = hawkeyeSettingsModalFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStateChanges$lambda$4(HawkeyeSettingsModalFragment hawkeyeSettingsModalFragment, MABannerAction mABannerAction) {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        FragmentActivity activity = hawkeyeSettingsModalFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    private final void initializeRecyclerView() {
        View view = getView();
        RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R$id.settingsModalRecyclerView) : null;
        View view2 = getView();
        Button button = view2 != null ? (Button) view2.findViewById(R$id.settingsModalCloseBtn) : null;
        if (recyclerView != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            recyclerView.addItemDecoration(new HawkeyeSettingsModalItemDecoration(contextRequireContext));
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        }
        if (recyclerView != null) {
            RecyclerView.Adapter adapter = this.settingsModalAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsModalAdapter");
                adapter = null;
            }
            recyclerView.setAdapter(adapter);
        }
        if (button != null) {
            ViewExtensionsKt.setOnDebouncedClickListener$default(button, 0, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalFragment$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return HawkeyeSettingsModalFragment.initializeRecyclerView$lambda$5(this.f$0);
                }
            }, 1, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeRecyclerView$lambda$5(HawkeyeSettingsModalFragment hawkeyeSettingsModalFragment) {
        FragmentActivity activity = hawkeyeSettingsModalFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: HawkeyeSettingsModalFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalFragment$Companion;", "", "<init>", "()V", "HAWKEYE_MAGIC_BAND_PLUS", "", "HAWKEYE_GUEST", "newInstance", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalFragment;", "band", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;", "guest", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final HawkeyeSettingsModalFragment newInstance(HawkeyeMediaType.HawkeyeMagicBandPlus band, HawkeyeHubGuest guest) {
            Intrinsics.checkNotNullParameter(band, "band");
            Intrinsics.checkNotNullParameter(guest, "guest");
            HawkeyeSettingsModalFragment hawkeyeSettingsModalFragment = new HawkeyeSettingsModalFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("HAWKEYE_MAGIC_BAND_PLUS", band);
            bundle.putParcelable("HAWKEYE_GUEST", guest);
            hawkeyeSettingsModalFragment.setArguments(bundle);
            return hawkeyeSettingsModalFragment;
        }
    }
}
