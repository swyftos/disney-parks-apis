package com.disney.wdpro.ma.orion.ui.jam;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamNavData;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamScreenConfig;
import com.disney.wdpro.ma.orion.ui.jam.di.OrionJamSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.jam.di.OrionJamUIModule;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.jam.MAJamSectionDelegateAdapterListener;
import com.disney.wdpro.ma.support.jam.MAJamSectionResolutionsViewBuilder;
import com.disney.wdpro.ma.support.jam.models.MAJamConflictResolution;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0002feB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u0006J!\u0010\"\u001a\u00020\u00072\u0010\u0010!\u001a\f\u0012\u0004\u0012\u00020\u00030\u001fj\u0002` H\u0016¢\u0006\u0004\b\"\u0010#J)\u0010&\u001a\u00020\u00072\u0010\u0010!\u001a\f\u0012\u0004\u0012\u00020\u00030\u001fj\u0002` 2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'R(\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R2\u0010;\u001a\u0012\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020907j\u0002`:8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001b\u0010_\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010X\u001a\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010X\u001a\u0004\bb\u0010c¨\u0006g"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "<init>", "()V", "", "injectDependencies", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$AllSetState;", "state", "allSetStateContinueAction", "(Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$AllSetState;)V", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$Failure;", "failureStateAction", "(Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$Failure;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "initFlow", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamSection;", "section", "onRemoveSectionClicked", "(Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;)V", "Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "resolution", "onResolveButtonClicked", "(Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "getScreenConfig$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "setScreenConfig$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;)V", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilder;", "resolutionsViewBuilder", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilder;", "getResolutionsViewBuilder$orion_ui_release", "()Lcom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilder;", "setResolutionsViewBuilder$orion_ui_release", "(Lcom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilder;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper$orion_ui_release", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$orion_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment$OrionJamConfig;", "jamConfig$delegate", "Lkotlin/Lazy;", "getJamConfig", "()Lcom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment$OrionJamConfig;", "jamConfig", "viewModel$delegate", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamAdapter;", "adapter$delegate", "getAdapter", "()Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamAdapter;", "adapter", "Companion", "OrionJamConfig", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionJAMFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionJAMFragment.kt\ncom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,182:1\n10#2,3:183\n13#2:187\n10#3:186\n*S KotlinDebug\n*F\n+ 1 OrionJAMFragment.kt\ncom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment\n*L\n70#1:183,3\n70#1:187\n70#1:186\n*E\n"})
public final class OrionJAMFragment extends Fragment implements MAJamSectionDelegateAdapterListener, MACoreCollectionExtensions, TraceFieldInterface {

    @NotNull
    private static final String ARG_JAM_CONFIG = "ARG_JAM_CONFIG";
    public Trace _nr_trace;

    @Inject
    public BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory;

    @Inject
    public o crashHelper;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public MAJamSectionResolutionsViewBuilder resolutionsViewBuilder;

    @Inject
    public OrionJamScreenConfig screenConfig;

    @Inject
    public MAViewModelFactory<OrionJamViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: jamConfig$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy jamConfig = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.jam.b
        public final Object invoke() {
            return OrionJAMFragment.jamConfig_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.jam.c
        public final Object invoke() {
            return OrionJAMFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.jam.d
        public final Object invoke() {
            return OrionJAMFragment.adapter_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment$Companion;", "", "<init>", "()V", OrionJAMFragment.ARG_JAM_CONFIG, "", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment;", "jamConfig", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment$OrionJamConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionJAMFragment newInstance(@NotNull OrionJamConfig jamConfig) {
            Intrinsics.checkNotNullParameter(jamConfig, "jamConfig");
            OrionJAMFragment orionJAMFragment = new OrionJAMFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionJAMFragment.ARG_JAM_CONFIG, jamConfig);
            orionJAMFragment.setArguments(bundle);
            return orionJAMFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionJamAdapter adapter_delegate$lambda$0(OrionJAMFragment orionJAMFragment) {
        return new OrionJamAdapter(orionJAMFragment, orionJAMFragment.getRendererFactory(), orionJAMFragment.getScreenConfig$orion_ui_release(), orionJAMFragment.getResolutionsViewBuilder$orion_ui_release());
    }

    private final void allSetStateContinueAction(OrionJamViewModel.UIState.AllSetState state) {
        getViewModel().onContinueButtonPressed();
    }

    private final void failureStateAction(OrionJamViewModel.UIState.Failure state) {
        BannerFactory.showBannerForMessageType$default(getBannerFactory$orion_ui_release(), new OrionErrors.General(false, 1, null), state.getThrowable(), (Function1) null, 4, (Object) null);
    }

    private final OrionJamAdapter getAdapter() {
        return (OrionJamAdapter) this.adapter.getValue();
    }

    private final OrionJamConfig getJamConfig() {
        return (OrionJamConfig) this.jamConfig.getValue();
    }

    private final OrionJamViewModel getViewModel() {
        return (OrionJamViewModel) this.viewModel.getValue();
    }

    private final void injectDependencies() {
        OrionJamSubcomponentBuilderProvider orionJamSubcomponentBuilderProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionJamSubcomponentBuilderProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.jam.di.OrionJamSubcomponentBuilderProvider");
        orionJamSubcomponentBuilderProviderRequireActivity.getJamSubcomponentBuilder().orionJAMFragmentModule(new OrionJamUIModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionJamConfig jamConfig_delegate$lambda$0(OrionJAMFragment orionJAMFragment) {
        Bundle arguments = orionJAMFragment.getArguments();
        OrionJamConfig orionJamConfig = arguments != null ? (OrionJamConfig) arguments.getParcelable(ARG_JAM_CONFIG) : null;
        if (orionJamConfig != null) {
            return orionJamConfig;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onViewCreated$lambda$0(SnowballHeader snowballHeader, final OrionJAMFragment orionJAMFragment, HyperionButton hyperionButton, final OrionJamViewModel.UIState uIState) throws NoWhenBranchMatchedException {
        if (uIState instanceof OrionJamViewModel.UIState.InitialConflictSections) {
            if (snowballHeader != null) {
                snowballHeader.setHeaderTitle(((OrionJamViewModel.UIState.InitialConflictSections) uIState).getTitle());
            }
            OrionJamViewModel.UIState.InitialConflictSections initialConflictSections = (OrionJamViewModel.UIState.InitialConflictSections) uIState;
            orionJAMFragment.getAdapter().addSections(initialConflictSections.getSections());
            hyperionButton.setText(initialConflictSections.getContinueCTA().getText());
        } else if (uIState instanceof OrionJamViewModel.UIState.UpdateSections) {
            orionJAMFragment.getAdapter().updateSections(((OrionJamViewModel.UIState.UpdateSections) uIState).getSections());
        } else if (uIState instanceof OrionJamViewModel.UIState.NoRemainingGuestToContinue) {
            r activity = orionJAMFragment.getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        } else if (uIState instanceof OrionJamViewModel.UIState.AllSetState) {
            if (snowballHeader != null) {
                snowballHeader.setHeaderTitle(((OrionJamViewModel.UIState.AllSetState) uIState).getScreenTitle());
            }
            orionJAMFragment.getAdapter().updateSections(CollectionsKt.listOf(((OrionJamViewModel.UIState.AllSetState) uIState).getAllSetSection()));
            hyperionButton.setEnabled(true);
            Intrinsics.checkNotNull(hyperionButton);
            ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.jam.a
                public final Object invoke() {
                    return OrionJAMFragment.onViewCreated$lambda$0$0(this.a, uIState);
                }
            }, 1, (Object) null);
        } else if (!(uIState instanceof OrionJamViewModel.UIState.ResolveButtonClicked)) {
            if (uIState instanceof OrionJamViewModel.UIState.Failure) {
                orionJAMFragment.failureStateAction((OrionJamViewModel.UIState.Failure) uIState);
            } else {
                if (!(uIState instanceof OrionJamViewModel.UIState.InitialConflictSectionsWithDeadEnd)) {
                    throw new NoWhenBranchMatchedException();
                }
                orionJAMFragment.getCrashHelper$orion_ui_release().recordHandledException(new IllegalStateException("InitialConflictSectionsWithDeadEnd state should not exist"));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$0(OrionJAMFragment orionJAMFragment, OrionJamViewModel.UIState uIState) {
        orionJAMFragment.allSetStateContinueAction((OrionJamViewModel.UIState.AllSetState) uIState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionJamViewModel viewModel_delegate$lambda$0(OrionJAMFragment orionJAMFragment) {
        return (OrionJamViewModel) v1.d(orionJAMFragment, orionJAMFragment.getViewModelFactory$orion_ui_release()).a(OrionJamViewModel.class);
    }

    @NotNull
    public final BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> getBannerFactory$orion_ui_release() {
        BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final o getCrashHelper$orion_ui_release() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getRendererFactory() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final MAJamSectionResolutionsViewBuilder getResolutionsViewBuilder$orion_ui_release() {
        MAJamSectionResolutionsViewBuilder mAJamSectionResolutionsViewBuilder = this.resolutionsViewBuilder;
        if (mAJamSectionResolutionsViewBuilder != null) {
            return mAJamSectionResolutionsViewBuilder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resolutionsViewBuilder");
        return null;
    }

    @NotNull
    public final OrionJamScreenConfig getScreenConfig$orion_ui_release() {
        OrionJamScreenConfig orionJamScreenConfig = this.screenConfig;
        if (orionJamScreenConfig != null) {
            return orionJamScreenConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenConfig");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionJamViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionJamViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void initFlow() {
        getViewModel().initFlow(getJamConfig(), getScreenConfig$orion_ui_release());
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("OrionJAMFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionJAMFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionJAMFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        injectDependencies();
        TraceMachine.exitMethod();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionJAMFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionJAMFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.ma_jam_fragment, container, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onRemoveSectionClicked(@NotNull MAJamSection<OrionGuestModel> section) {
        Intrinsics.checkNotNullParameter(section, "section");
        getViewModel().onSectionRemoved(section);
    }

    public void onResolveButtonClicked(@NotNull MAJamSection<OrionGuestModel> section, @NotNull MAJamConflictResolution resolution) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        getViewModel().onResolveButtonClicked(section, resolution);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final SnowballHeader snowballHeaderFindViewById = requireActivity().findViewById(R.id.toolbar);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.recycler_container);
        final HyperionButton hyperionButtonFindViewById = view.findViewById(R.id.jam_continue);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        recyclerViewFindViewById.setAdapter(getAdapter());
        getViewModel().getStateChanges().observe(getViewLifecycleOwner(), new OrionJAMFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.jam.e
            public final Object invoke(Object obj) {
                return OrionJAMFragment.onViewCreated$lambda$0(snowballHeaderFindViewById, this, hyperionButtonFindViewById, (OrionJamViewModel.UIState) obj);
            }
        }));
        initFlow();
    }

    public final void setBannerFactory$orion_ui_release(@NotNull BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setCrashHelper$orion_ui_release(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setResolutionsViewBuilder$orion_ui_release(@NotNull MAJamSectionResolutionsViewBuilder mAJamSectionResolutionsViewBuilder) {
        Intrinsics.checkNotNullParameter(mAJamSectionResolutionsViewBuilder, "<set-?>");
        this.resolutionsViewBuilder = mAJamSectionResolutionsViewBuilder;
    }

    public final void setScreenConfig$orion_ui_release(@NotNull OrionJamScreenConfig orionJamScreenConfig) {
        Intrinsics.checkNotNullParameter(orionJamScreenConfig, "<set-?>");
        this.screenConfig = orionJamScreenConfig;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionJamViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    @NotNull
    public /* bridge */ <T> ArrayList<T> toArrayList(@NotNull Collection<? extends T> collection) {
        return super.toArrayList(collection);
    }

    @NotNull
    public /* bridge */ <K, T, R> Map<K, R> transformMapValue(@NotNull Map<K, ? extends T> map, @NotNull Function1<? super T, ? extends R> function1) {
        return super.transformMapValue(map, function1);
    }

    @NotNull
    public /* bridge */ <T> List<T> update(@NotNull List<? extends T> list, @NotNull Function1<? super T, Boolean> function1, @NotNull Function1<? super T, ? extends T> function2) {
        return super.update(list, function1, function2);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0001HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment$OrionJamConfig;", "Landroid/os/Parcelable;", "nextAction", "initData", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "<init>", "(Landroid/os/Parcelable;Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;Ljava/lang/String;)V", "getNextAction", "()Landroid/os/Parcelable;", "getInitData", "()Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;", "getCompletionDeepLink", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionJamConfig implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OrionJamConfig> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final OrionJamNavData initData;

        @NotNull
        private final Parcelable nextAction;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionJamConfig> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionJamConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrionJamConfig(parcel.readParcelable(OrionJamConfig.class.getClassLoader()), OrionJamNavData.CREATOR.createFromParcel(parcel), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionJamConfig[] newArray(int i) {
                return new OrionJamConfig[i];
            }
        }

        public OrionJamConfig(@NotNull Parcelable parcelable, @NotNull OrionJamNavData orionJamNavData, @Nullable String str) {
            Intrinsics.checkNotNullParameter(parcelable, "nextAction");
            Intrinsics.checkNotNullParameter(orionJamNavData, "initData");
            this.nextAction = parcelable;
            this.initData = orionJamNavData;
            this.completionDeepLink = str;
        }

        public static /* synthetic */ OrionJamConfig copy$default(OrionJamConfig orionJamConfig, Parcelable parcelable, OrionJamNavData orionJamNavData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                parcelable = orionJamConfig.nextAction;
            }
            if ((i & 2) != 0) {
                orionJamNavData = orionJamConfig.initData;
            }
            if ((i & 4) != 0) {
                str = orionJamConfig.completionDeepLink;
            }
            return orionJamConfig.copy(parcelable, orionJamNavData, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Parcelable getNextAction() {
            return this.nextAction;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionJamNavData getInitData() {
            return this.initData;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final OrionJamConfig copy(@NotNull Parcelable nextAction, @NotNull OrionJamNavData initData, @Nullable String completionDeepLink) {
            Intrinsics.checkNotNullParameter(nextAction, "nextAction");
            Intrinsics.checkNotNullParameter(initData, "initData");
            return new OrionJamConfig(nextAction, initData, completionDeepLink);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionJamConfig)) {
                return false;
            }
            OrionJamConfig orionJamConfig = (OrionJamConfig) other;
            return Intrinsics.areEqual(this.nextAction, orionJamConfig.nextAction) && Intrinsics.areEqual(this.initData, orionJamConfig.initData) && Intrinsics.areEqual(this.completionDeepLink, orionJamConfig.completionDeepLink);
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final OrionJamNavData getInitData() {
            return this.initData;
        }

        @NotNull
        public final Parcelable getNextAction() {
            return this.nextAction;
        }

        public int hashCode() {
            int iHashCode = ((this.nextAction.hashCode() * 31) + this.initData.hashCode()) * 31;
            String str = this.completionDeepLink;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OrionJamConfig(nextAction=" + this.nextAction + ", initData=" + this.initData + ", completionDeepLink=" + this.completionDeepLink + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.nextAction, flags);
            this.initData.writeToParcel(dest, flags);
            dest.writeString(this.completionDeepLink);
        }

        public /* synthetic */ OrionJamConfig(Parcelable parcelable, OrionJamNavData orionJamNavData, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcelable, orionJamNavData, (i & 4) != 0 ? null : str);
        }
    }
}
