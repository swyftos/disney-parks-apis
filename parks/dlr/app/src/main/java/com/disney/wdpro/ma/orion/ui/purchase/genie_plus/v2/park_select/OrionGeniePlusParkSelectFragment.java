package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.d;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.ParkSelectComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.UiState;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailability;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.di.OrionGeniePlusParkSelectFragmentModule;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import w1.c;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002('B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010&\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006+²\u0006\u000e\u0010*\u001a\u0004\u0018\u00010)8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroidx/appcompat/app/d;", "activity", "", "initDependencyInjection", "(Landroidx/appcompat/app/d;)V", "initializeViewModel", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "snowballHeaderHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getSnowballHeaderHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setSnowballHeaderHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectViewModel;", "viewModel", "Companion", "GenieParkSelectV2Config", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState;", "uiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionGeniePlusParkSelectFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusParkSelectFragment.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,96:1\n9#2,4:97\n10#3,3:101\n13#3:105\n10#4:104\n85#5:106\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusParkSelectFragment.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectFragment\n*L\n70#1:97,4\n35#1:101,3\n35#1:105\n35#1:104\n46#1:106\n*E\n"})
public final class OrionGeniePlusParkSelectFragment extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String ARG_GENIE_PARK_SELECT_CONFIG = "ARG_GENIE_PARK_SELECT_CONFIG";
    public Trace _nr_trace;

    @Inject
    public MAHeaderHelper snowballHeaderHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.b
        public final Object invoke() {
            return OrionGeniePlusParkSelectFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionGeniePlusParkSelectViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectFragment$Companion;", "", "<init>", "()V", OrionGeniePlusParkSelectFragment.ARG_GENIE_PARK_SELECT_CONFIG, "", "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectFragment$GenieParkSelectV2Config;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionGeniePlusParkSelectFragment createNewInstance(@NotNull GenieParkSelectV2Config config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionGeniePlusParkSelectFragment orionGeniePlusParkSelectFragment = new OrionGeniePlusParkSelectFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionGeniePlusParkSelectFragment.ARG_GENIE_PARK_SELECT_CONFIG, config);
            orionGeniePlusParkSelectFragment.setArguments(bundle);
            return orionGeniePlusParkSelectFragment;
        }

        private Companion() {
        }
    }

    private final OrionGeniePlusParkSelectViewModel getViewModel() {
        return (OrionGeniePlusParkSelectViewModel) this.viewModel.getValue();
    }

    private final void initDependencyInjection(d activity) {
        OrionGeniePlusV2PurchaseActivitySubcomponentProvider orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider");
        orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity.getGeniePlusPurchaseActivitySubComponent().getGenieParkSelectFragmentSubcomponentBuilder().parkSelectModule(new OrionGeniePlusParkSelectFragmentModule(this)).build().inject(this);
    }

    private final void initializeViewModel() {
        Parcelable parcelable;
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_GENIE_PARK_SELECT_CONFIG, GenieParkSelectV2Config.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_GENIE_PARK_SELECT_CONFIG);
                if (!(parcelable2 instanceof GenieParkSelectV2Config)) {
                    parcelable2 = null;
                }
                parcelable = (GenieParkSelectV2Config) parcelable2;
            }
            GenieParkSelectV2Config genieParkSelectV2Config = (GenieParkSelectV2Config) parcelable;
            if (genieParkSelectV2Config != null) {
                getViewModel().initialize(genieParkSelectV2Config);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$1(OrionGeniePlusParkSelectFragment orionGeniePlusParkSelectFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1395605201, i, -1, "com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.OrionGeniePlusParkSelectFragment.onCreateView.<anonymous> (OrionGeniePlusParkSelectFragment.kt:45)");
            }
            UiState.ParksWithCtaState parksWithCtaStateOnCreateView$lambda$1$0 = onCreateView$lambda$1$0(c.d(orionGeniePlusParkSelectFragment.getViewModel().getUiStateLiveData(), mVar, 0));
            if (parksWithCtaStateOnCreateView$lambda$1$0 == null) {
                mVar.s(-1191015410);
            } else {
                mVar.s(-1191015409);
                if (parksWithCtaStateOnCreateView$lambda$1$0 instanceof UiState.ParksWithCtaState) {
                    orionGeniePlusParkSelectFragment.getSnowballHeaderHelper$orion_ui_release().setTitle(parksWithCtaStateOnCreateView$lambda$1$0.getScreenTitle());
                }
                ParkSelectComposableKt.ParkSelectComposable(parksWithCtaStateOnCreateView$lambda$1$0, mVar, UiState.$stable);
            }
            mVar.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final UiState onCreateView$lambda$1$0(v4<? extends UiState> v4Var) {
        return (UiState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionGeniePlusParkSelectViewModel viewModel_delegate$lambda$0(OrionGeniePlusParkSelectFragment orionGeniePlusParkSelectFragment) {
        return (OrionGeniePlusParkSelectViewModel) v1.d(orionGeniePlusParkSelectFragment, orionGeniePlusParkSelectFragment.getViewModelFactory$orion_ui_release()).a(OrionGeniePlusParkSelectViewModel.class);
    }

    @NotNull
    public final MAHeaderHelper getSnowballHeaderHelper$orion_ui_release() {
        MAHeaderHelper mAHeaderHelper = this.snowballHeaderHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeaderHelper");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionGeniePlusParkSelectViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionGeniePlusParkSelectViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionGeniePlusParkSelectFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionGeniePlusParkSelectFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        r rVarRequireActivity = requireActivity();
        d dVar = rVarRequireActivity instanceof d ? (d) rVarRequireActivity : null;
        if (dVar != null) {
            initDependencyInjection(dVar);
            initializeViewModel();
            getSnowballHeaderHelper$orion_ui_release().setVisibility(0);
        }
        ComposeView content = MAFragmentComposeExtensionsKt.setContent(this, v.c(-1395605201, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.a
            public final Object invoke(Object obj, Object obj2) {
                return OrionGeniePlusParkSelectFragment.onCreateView$lambda$1(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        TraceMachine.exitMethod();
        return content;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void setSnowballHeaderHelper$orion_ui_release(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.snowballHeaderHelper = mAHeaderHelper;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionGeniePlusParkSelectViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\"JX\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b%\u0010\u001bJ\u0010\u0010&\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b&\u0010\u0011J\u001a\u0010)\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b1\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010 R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b5\u0010\"¨\u00066"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectFragment$GenieParkSelectV2Config;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "geniePlusAvailability", "", OrionDeepLinkConstants.ORDER_ID_KEY, "", "onboardedIds", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "customAnimations", "", "cameFromIntroScreen", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Lcom/disney/wdpro/aligator/NavigationEntry$b;Z)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/Set;", "component4", "component5", "()Lcom/disney/wdpro/aligator/NavigationEntry$b;", "component6", "()Z", "copy", "(Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Lcom/disney/wdpro/aligator/NavigationEntry$b;Z)Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectFragment$GenieParkSelectV2Config;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "getGeniePlusAvailability", "Ljava/lang/String;", "getOrderId", "Ljava/util/Set;", "getOnboardedIds", "getCompletionDeepLink", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "getCustomAnimations", "Z", "getCameFromIntroScreen", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GenieParkSelectV2Config implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<GenieParkSelectV2Config> CREATOR = new Creator();
        private final boolean cameFromIntroScreen;

        @Nullable
        private final String completionDeepLink;

        @Nullable
        private final NavigationEntry.b customAnimations;

        @NotNull
        private final OrionGeniePlusAvailability geniePlusAvailability;

        @NotNull
        private final Set<String> onboardedIds;

        @Nullable
        private final String orderId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GenieParkSelectV2Config> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GenieParkSelectV2Config createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionGeniePlusAvailability parcelable = parcel.readParcelable(GenieParkSelectV2Config.class.getClassLoader());
                String string = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(parcel.readString());
                }
                return new GenieParkSelectV2Config(parcelable, string, linkedHashSet, parcel.readString(), parcel.readSerializable(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GenieParkSelectV2Config[] newArray(int i) {
                return new GenieParkSelectV2Config[i];
            }
        }

        public GenieParkSelectV2Config(@NotNull OrionGeniePlusAvailability orionGeniePlusAvailability, @Nullable String str, @NotNull Set<String> set, @Nullable String str2, @Nullable NavigationEntry.b bVar, boolean z) {
            Intrinsics.checkNotNullParameter(orionGeniePlusAvailability, "geniePlusAvailability");
            Intrinsics.checkNotNullParameter(set, "onboardedIds");
            this.geniePlusAvailability = orionGeniePlusAvailability;
            this.orderId = str;
            this.onboardedIds = set;
            this.completionDeepLink = str2;
            this.customAnimations = bVar;
            this.cameFromIntroScreen = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GenieParkSelectV2Config copy$default(GenieParkSelectV2Config genieParkSelectV2Config, OrionGeniePlusAvailability orionGeniePlusAvailability, String str, Set set, String str2, NavigationEntry.b bVar, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                orionGeniePlusAvailability = genieParkSelectV2Config.geniePlusAvailability;
            }
            if ((i & 2) != 0) {
                str = genieParkSelectV2Config.orderId;
            }
            if ((i & 4) != 0) {
                set = genieParkSelectV2Config.onboardedIds;
            }
            if ((i & 8) != 0) {
                str2 = genieParkSelectV2Config.completionDeepLink;
            }
            if ((i & 16) != 0) {
                bVar = genieParkSelectV2Config.customAnimations;
            }
            if ((i & 32) != 0) {
                z = genieParkSelectV2Config.cameFromIntroScreen;
            }
            NavigationEntry.b bVar2 = bVar;
            boolean z2 = z;
            return genieParkSelectV2Config.copy(orionGeniePlusAvailability, str, set, str2, bVar2, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionGeniePlusAvailability getGeniePlusAvailability() {
            return this.geniePlusAvailability;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final Set<String> component3() {
            return this.onboardedIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final NavigationEntry.b getCustomAnimations() {
            return this.customAnimations;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        @NotNull
        public final GenieParkSelectV2Config copy(@NotNull OrionGeniePlusAvailability geniePlusAvailability, @Nullable String orderId, @NotNull Set<String> onboardedIds, @Nullable String completionDeepLink, @Nullable NavigationEntry.b customAnimations, boolean cameFromIntroScreen) {
            Intrinsics.checkNotNullParameter(geniePlusAvailability, "geniePlusAvailability");
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            return new GenieParkSelectV2Config(geniePlusAvailability, orderId, onboardedIds, completionDeepLink, customAnimations, cameFromIntroScreen);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GenieParkSelectV2Config)) {
                return false;
            }
            GenieParkSelectV2Config genieParkSelectV2Config = (GenieParkSelectV2Config) other;
            return Intrinsics.areEqual(this.geniePlusAvailability, genieParkSelectV2Config.geniePlusAvailability) && Intrinsics.areEqual(this.orderId, genieParkSelectV2Config.orderId) && Intrinsics.areEqual(this.onboardedIds, genieParkSelectV2Config.onboardedIds) && Intrinsics.areEqual(this.completionDeepLink, genieParkSelectV2Config.completionDeepLink) && Intrinsics.areEqual(this.customAnimations, genieParkSelectV2Config.customAnimations) && this.cameFromIntroScreen == genieParkSelectV2Config.cameFromIntroScreen;
        }

        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final NavigationEntry.b getCustomAnimations() {
            return this.customAnimations;
        }

        @NotNull
        public final OrionGeniePlusAvailability getGeniePlusAvailability() {
            return this.geniePlusAvailability;
        }

        @NotNull
        public final Set<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            int iHashCode = this.geniePlusAvailability.hashCode() * 31;
            String str = this.orderId;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.onboardedIds.hashCode()) * 31;
            String str2 = this.completionDeepLink;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            NavigationEntry.b bVar = this.customAnimations;
            return ((iHashCode3 + (bVar != null ? bVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.cameFromIntroScreen);
        }

        @NotNull
        public String toString() {
            return "GenieParkSelectV2Config(geniePlusAvailability=" + this.geniePlusAvailability + ", orderId=" + this.orderId + ", onboardedIds=" + this.onboardedIds + ", completionDeepLink=" + this.completionDeepLink + ", customAnimations=" + this.customAnimations + ", cameFromIntroScreen=" + this.cameFromIntroScreen + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.geniePlusAvailability, flags);
            dest.writeString(this.orderId);
            Set<String> set = this.onboardedIds;
            dest.writeInt(set.size());
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                dest.writeString(it.next());
            }
            dest.writeString(this.completionDeepLink);
            dest.writeSerializable(this.customAnimations);
            dest.writeInt(this.cameFromIntroScreen ? 1 : 0);
        }

        public /* synthetic */ GenieParkSelectV2Config(OrionGeniePlusAvailability orionGeniePlusAvailability, String str, Set set, String str2, NavigationEntry.b bVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionGeniePlusAvailability, str, set, str2, (i & 16) != 0 ? null : bVar, z);
        }
    }
}
