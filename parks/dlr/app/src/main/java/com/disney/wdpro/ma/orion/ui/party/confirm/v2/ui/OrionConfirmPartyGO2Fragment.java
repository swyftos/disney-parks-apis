package com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen;
import com.disney.wdpro.ma.orion.compose.ui.party.MAModifyYourPartyBannerComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.MAModifyYourPartyBannerState;
import com.disney.wdpro.ma.orion.compose.ui.party.MAModifyYourPartyDialogComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.MAModifyYourPartyDialogState;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAModifyYourPartyComponentKt;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.di.fragment.OrionConfirmPartyGO2FragmentModule;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.OrionChangePartyGO2NavData;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseSharedViewModel;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001>B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001b\u00108\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010<¨\u0006E²\u0006\f\u0010@\u001a\u00020?8\nX\u008a\u0084\u0002²\u0006\f\u0010B\u001a\u00020A8\nX\u008a\u0084\u0002²\u0006\f\u0010D\u001a\u00020C8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2Fragment;", "Landroidx/fragment/app/Fragment;", "Lim/a;", "<init>", "()V", "", "injectDependencies", "injectViewModel", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "onBackPressed", "()Z", "", OrionDeepLinkConstants.REQUEST_CODE_KEY, "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "navHeaderHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getNavHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setNavHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "getScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "setScreenConfig", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2ViewModel;", "factoryViewModel", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getFactoryViewModel$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setFactoryViewModel$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2ViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseSharedViewModel;", "sharedViewModel$delegate", "getSharedViewModel", "()Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseSharedViewModel;", "sharedViewModel", "Companion", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "partyUIState", "Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyBannerState;", "bannerStateFlow", "Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyDialogState;", "dialogStateFlow", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionConfirmPartyGO2Fragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionConfirmPartyGO2Fragment.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2Fragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,123:1\n9#2,4:124\n1#3:128\n10#4,3:129\n13#4:133\n10#5:132\n85#6:134\n85#6:135\n85#6:136\n*S KotlinDebug\n*F\n+ 1 OrionConfirmPartyGO2Fragment.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2Fragment\n*L\n86#1:124,4\n45#1:129,3\n45#1:133\n45#1:132\n67#1:134\n72#1:135\n75#1:136\n*E\n"})
public final class OrionConfirmPartyGO2Fragment extends Fragment implements im.a, TraceFieldInterface {

    @NotNull
    private static final String ARG_CHANGE_PARTY_CONFIG = "ARG_CHANGE_PARTY_CONFIG";
    public Trace _nr_trace;

    @Inject
    public MAViewModelFactory<OrionConfirmPartyGO2ViewModel> factoryViewModel;

    @Inject
    public MAHeaderHelper navHeaderHelper;

    @Inject
    public OrionPartyScreenConfig screenConfig;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.b
        public final Object invoke() {
            return OrionConfirmPartyGO2Fragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.c
        public final Object invoke() {
            return OrionConfirmPartyGO2Fragment.sharedViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2Fragment$Companion;", "", "<init>", "()V", OrionConfirmPartyGO2Fragment.ARG_CHANGE_PARTY_CONFIG, "", "create", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2Fragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionChangePartyGO2NavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final OrionConfirmPartyGO2Fragment create(@NotNull OrionChangePartyGO2NavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionConfirmPartyGO2Fragment orionConfirmPartyGO2Fragment = new OrionConfirmPartyGO2Fragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionConfirmPartyGO2Fragment.ARG_CHANGE_PARTY_CONFIG, config);
            orionConfirmPartyGO2Fragment.setArguments(bundle);
            return orionConfirmPartyGO2Fragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final OrionConfirmPartyGO2Fragment create(@NotNull OrionChangePartyGO2NavData orionChangePartyGO2NavData) {
        return INSTANCE.create(orionChangePartyGO2NavData);
    }

    private final OrionGeniePlusV2PurchaseSharedViewModel getSharedViewModel() {
        return (OrionGeniePlusV2PurchaseSharedViewModel) this.sharedViewModel.getValue();
    }

    private final OrionConfirmPartyGO2ViewModel getViewModel() {
        return (OrionConfirmPartyGO2ViewModel) this.viewModel.getValue();
    }

    private final void injectDependencies() {
        OrionGeniePlusV2PurchaseActivitySubcomponentProvider orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider");
        orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity.getGeniePlusPurchaseActivitySubComponent().getChangePartyGO2SubComponentBuilder().partyGO2Module(new OrionConfirmPartyGO2FragmentModule(this)).build().inject(this);
    }

    private final void injectViewModel() {
        Parcelable parcelable;
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_CHANGE_PARTY_CONFIG, OrionChangePartyGO2NavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_CHANGE_PARTY_CONFIG);
                if (!(parcelable2 instanceof OrionChangePartyGO2NavData)) {
                    parcelable2 = null;
                }
                parcelable = (OrionChangePartyGO2NavData) parcelable2;
            }
            OrionChangePartyGO2NavData orionChangePartyGO2NavData = (OrionChangePartyGO2NavData) parcelable;
            if (orionChangePartyGO2NavData != null) {
                getViewModel().initFlow(orionChangePartyGO2NavData);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0(OrionConfirmPartyGO2Fragment orionConfirmPartyGO2Fragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1136332746, i, -1, "com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2Fragment.onCreateView.<anonymous> (OrionConfirmPartyGO2Fragment.kt:66)");
            }
            v4 v4VarC = w1.c.c(orionConfirmPartyGO2Fragment.getViewModel().getPartyUIStateChanges(), new MAModifyYourPartyScreen.ContentNotYetRetrievedScreen((TextWithAccessibility) null, 1, (DefaultConstructorMarker) null), mVar, MAModifyYourPartyScreen.ContentNotYetRetrievedScreen.$stable << 3);
            orionConfirmPartyGO2Fragment.getNavHeaderHelper().setTitle(onCreateView$lambda$0$0(v4VarC).getScreenTitle());
            MAModifyYourPartyComponentKt.MAModifyYourPartyComponent((androidx.compose.ui.e) null, onCreateView$lambda$0$0(v4VarC), mVar, 0, 1);
            MAModifyYourPartyBannerComposableKt.MAModifyYourPartyBannerComposable(onCreateView$lambda$0$1(j4.a(orionConfirmPartyGO2Fragment.getViewModel().getBannerStateFlow(), (CoroutineContext) null, mVar, 0, 1)), mVar, 0);
            MAModifyYourPartyDialogComposableKt.MAModifyYourPartyDialogComposable(onCreateView$lambda$0$2(j4.a(orionConfirmPartyGO2Fragment.getViewModel().getDialogStateFlow(), (CoroutineContext) null, mVar, 0, 1)), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final MAModifyYourPartyScreen onCreateView$lambda$0$0(v4<? extends MAModifyYourPartyScreen> v4Var) {
        return (MAModifyYourPartyScreen) v4Var.getValue();
    }

    private static final MAModifyYourPartyBannerState onCreateView$lambda$0$1(v4<? extends MAModifyYourPartyBannerState> v4Var) {
        return (MAModifyYourPartyBannerState) v4Var.getValue();
    }

    private static final MAModifyYourPartyDialogState onCreateView$lambda$0$2(v4<? extends MAModifyYourPartyDialogState> v4Var) {
        return (MAModifyYourPartyDialogState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionGeniePlusV2PurchaseSharedViewModel sharedViewModel_delegate$lambda$0(OrionConfirmPartyGO2Fragment orionConfirmPartyGO2Fragment) {
        return (OrionGeniePlusV2PurchaseSharedViewModel) v1.e(orionConfirmPartyGO2Fragment.requireActivity()).a(OrionGeniePlusV2PurchaseSharedViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionConfirmPartyGO2ViewModel viewModel_delegate$lambda$0(OrionConfirmPartyGO2Fragment orionConfirmPartyGO2Fragment) {
        return (OrionConfirmPartyGO2ViewModel) v1.d(orionConfirmPartyGO2Fragment, orionConfirmPartyGO2Fragment.getFactoryViewModel$orion_ui_release()).a(OrionConfirmPartyGO2ViewModel.class);
    }

    @NotNull
    public final MAViewModelFactory<OrionConfirmPartyGO2ViewModel> getFactoryViewModel$orion_ui_release() {
        MAViewModelFactory<OrionConfirmPartyGO2ViewModel> mAViewModelFactory = this.factoryViewModel;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("factoryViewModel");
        return null;
    }

    @NotNull
    public final MAHeaderHelper getNavHeaderHelper() {
        MAHeaderHelper mAHeaderHelper = this.navHeaderHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navHeaderHelper");
        return null;
    }

    @NotNull
    public final OrionPartyScreenConfig getScreenConfig() {
        OrionPartyScreenConfig orionPartyScreenConfig = this.screenConfig;
        if (orionPartyScreenConfig != null) {
            return orionPartyScreenConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenConfig");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (resultCode == -1) {
            getViewModel().onLinkAGuestResult(data != null ? data.getBooleanExtra(getScreenConfig().getLinkingGuestSuccessKey(), false) : false);
        } else if (resultCode == 100300 && requestCode == 100301) {
            getViewModel().onLinkAGuestResult(true);
        }
    }

    public boolean onBackPressed() {
        if (getSharedViewModel().getIsAddAnotherFlow()) {
            getSharedViewModel().removeCloseNavigationIcon();
        }
        return getViewModel().onBackPressed();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionConfirmPartyGO2Fragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionConfirmPartyGO2Fragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        injectDependencies();
        ComposeView content = MAFragmentComposeExtensionsKt.setContent(this, v.c(1136332746, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.a
            public final Object invoke(Object obj, Object obj2) {
                return OrionConfirmPartyGO2Fragment.onCreateView$lambda$0(this.a, (m) obj, ((Integer) obj2).intValue());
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

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        injectViewModel();
    }

    public final void setFactoryViewModel$orion_ui_release(@NotNull MAViewModelFactory<OrionConfirmPartyGO2ViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.factoryViewModel = mAViewModelFactory;
    }

    public final void setNavHeaderHelper(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.navHeaderHelper = mAHeaderHelper;
    }

    public final void setScreenConfig(@NotNull OrionPartyScreenConfig orionPartyScreenConfig) {
        Intrinsics.checkNotNullParameter(orionPartyScreenConfig, "<set-?>");
        this.screenConfig = orionPartyScreenConfig;
    }
}
