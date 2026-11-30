package com.disney.wdpro.ma.orion.ui.confirmation.v2;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.orion.compose.ui.confirm.OrionPaymentConfirmedScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.confirm.PaymentConfirmedUiState;
import com.disney.wdpro.ma.orion.ui.common.compose.helper.ExtensionsKt;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.di.OrionGeniePlusV2PaymentConfirmedFragmentModule;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.di.OrionGeniePlusV2PaymentConfirmedSubcomponentBuilderProvider;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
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
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010;\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006?²\u0006\u000e\u0010>\u001a\u0004\u0018\u00010=8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "initDependencyInjection", "", "phoneNumber", "Landroid/content/Context;", "context", "dialAction", "(Ljava/lang/String;Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "getAccessibilityManager", "()Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "setAccessibilityManager", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData;", "config", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedViewModel;", "viewModel", "Companion", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PaymentConfirmedUiState;", "uiStateFlow", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nGeniePlusV2PaymentConfirmedFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeniePlusV2PaymentConfirmedFragment.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,131:1\n10#2,3:132\n13#2:136\n10#3:135\n85#4:137\n*S KotlinDebug\n*F\n+ 1 GeniePlusV2PaymentConfirmedFragment.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedFragment\n*L\n51#1:132,3\n51#1:136\n51#1:135\n91#1:137\n*E\n"})
public final class GeniePlusV2PaymentConfirmedFragment extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String PAYMENT_CONFIRMED_CONFIG_KEY = "paymentConfirmedConfigKey";

    @NotNull
    private static final String PHONE_NUMBER_URI_PREFIX = "tel:";
    public Trace _nr_trace;

    @Inject
    public MAAccessibilityManager accessibilityManager;
    private OrionGeniePlusPaymentConfirmedV2NavData config;

    @Inject
    public o crashHelper;

    @Inject
    public MAHeaderHelper headerHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.confirmation.v2.a
        public final Object invoke() {
            return GeniePlusV2PaymentConfirmedFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<GeniePlusV2PaymentConfirmedViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedFragment$Companion;", "", "<init>", "()V", "PAYMENT_CONFIRMED_CONFIG_KEY", "", "PHONE_NUMBER_URI_PREFIX", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedFragment;", "navigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "navData", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry navigationEntry(@NotNull OrionGeniePlusPaymentConfirmedV2NavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            GeniePlusV2PaymentConfirmedFragment geniePlusV2PaymentConfirmedFragment = new GeniePlusV2PaymentConfirmedFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(GeniePlusV2PaymentConfirmedFragment.PAYMENT_CONFIRMED_CONFIG_KEY, navData);
            geniePlusV2PaymentConfirmedFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(geniePlusV2PaymentConfirmedFragment).m().withAnimations(new NavigationEntry.b(0, 0)).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "let(...)");
            return fragmentNavigationEntryK;
        }

        @NotNull
        public final GeniePlusV2PaymentConfirmedFragment newInstance() {
            return new GeniePlusV2PaymentConfirmedFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.confirmation.v2.GeniePlusV2PaymentConfirmedFragment$onCreateView$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedViewModel$PaymentConfirmedTitleDisplayState;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.confirmation.v2.GeniePlusV2PaymentConfirmedFragment$onCreateView$1", f = "GeniePlusV2PaymentConfirmedFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<GeniePlusV2PaymentConfirmedViewModel.PaymentConfirmedTitleDisplayState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = GeniePlusV2PaymentConfirmedFragment.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(GeniePlusV2PaymentConfirmedViewModel.PaymentConfirmedTitleDisplayState paymentConfirmedTitleDisplayState, Continuation<? super Unit> continuation) {
            return create(paymentConfirmedTitleDisplayState, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            GeniePlusV2PaymentConfirmedViewModel.PaymentConfirmedTitleDisplayState paymentConfirmedTitleDisplayState = (GeniePlusV2PaymentConfirmedViewModel.PaymentConfirmedTitleDisplayState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GeniePlusV2PaymentConfirmedFragment.this.getHeaderHelper().setTitle(paymentConfirmedTitleDisplayState.getTitle());
            return Unit.INSTANCE;
        }
    }

    private final void dialAction(String phoneNumber, Context context) {
        try {
            String str = PHONE_NUMBER_URI_PREFIX + phoneNumber;
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse(str));
            if (context != null) {
                context.startActivity(intent);
            }
        } catch (ActivityNotFoundException e) {
            getCrashHelper().recordHandledException(e);
        }
    }

    private final GeniePlusV2PaymentConfirmedViewModel getViewModel() {
        return (GeniePlusV2PaymentConfirmedViewModel) this.viewModel.getValue();
    }

    private final void initDependencyInjection() {
        OrionGeniePlusV2PaymentConfirmedSubcomponentBuilderProvider orionGeniePlusV2PaymentConfirmedSubcomponentBuilderProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionGeniePlusV2PaymentConfirmedSubcomponentBuilderProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.confirmation.v2.di.OrionGeniePlusV2PaymentConfirmedSubcomponentBuilderProvider");
        orionGeniePlusV2PaymentConfirmedSubcomponentBuilderProviderRequireActivity.getPaymentConfirmedSubcomponentBuilder().paymentConfirmedModule(new OrionGeniePlusV2PaymentConfirmedFragmentModule(this)).build().inject(this);
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry navigationEntry(@NotNull OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData) {
        return INSTANCE.navigationEntry(orionGeniePlusPaymentConfirmedV2NavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0(GeniePlusV2PaymentConfirmedFragment geniePlusV2PaymentConfirmedFragment, String str) {
        Intrinsics.checkNotNull(str);
        geniePlusV2PaymentConfirmedFragment.dialAction(str, geniePlusV2PaymentConfirmedFragment.getContext());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$1(GeniePlusV2PaymentConfirmedFragment geniePlusV2PaymentConfirmedFragment, String str) {
        if (geniePlusV2PaymentConfirmedFragment.getAccessibilityManager().isScreenReaderOn()) {
            Intrinsics.checkNotNull(str);
            geniePlusV2PaymentConfirmedFragment.dialAction(str, geniePlusV2PaymentConfirmedFragment.getContext());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$2(GeniePlusV2PaymentConfirmedFragment geniePlusV2PaymentConfirmedFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-963423303, i, -1, "com.disney.wdpro.ma.orion.ui.confirmation.v2.GeniePlusV2PaymentConfirmedFragment.onCreateView.<anonymous> (GeniePlusV2PaymentConfirmedFragment.kt:90)");
            }
            PaymentConfirmedUiState paymentConfirmedUiStateOnCreateView$lambda$2$0 = onCreateView$lambda$2$0(ExtensionsKt.collectAsStateLifecycleAware(geniePlusV2PaymentConfirmedFragment.getViewModel().getUiStateFlow(), null, mVar, 0, 1));
            if (paymentConfirmedUiStateOnCreateView$lambda$2$0 == null) {
                mVar.s(1922932739);
            } else {
                mVar.s(1922932740);
                OrionPaymentConfirmedScreenComposableKt.OrionPaymentConfirmedScreenComposable(paymentConfirmedUiStateOnCreateView$lambda$2$0, mVar, PaymentConfirmedUiState.$stable);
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

    private static final PaymentConfirmedUiState onCreateView$lambda$2$0(v4<? extends PaymentConfirmedUiState> v4Var) {
        return (PaymentConfirmedUiState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GeniePlusV2PaymentConfirmedViewModel viewModel_delegate$lambda$0(GeniePlusV2PaymentConfirmedFragment geniePlusV2PaymentConfirmedFragment) {
        return (GeniePlusV2PaymentConfirmedViewModel) v1.d(geniePlusV2PaymentConfirmedFragment, geniePlusV2PaymentConfirmedFragment.getViewModelFactory$orion_ui_release()).a(GeniePlusV2PaymentConfirmedViewModel.class);
    }

    @NotNull
    public final MAAccessibilityManager getAccessibilityManager() {
        MAAccessibilityManager mAAccessibilityManager = this.accessibilityManager;
        if (mAAccessibilityManager != null) {
            return mAAccessibilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    @NotNull
    public final o getCrashHelper() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MAHeaderHelper getHeaderHelper() {
        MAHeaderHelper mAHeaderHelper = this.headerHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerHelper");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<GeniePlusV2PaymentConfirmedViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<GeniePlusV2PaymentConfirmedViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("GeniePlusV2PaymentConfirmedFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "GeniePlusV2PaymentConfirmedFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "GeniePlusV2PaymentConfirmedFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData = arguments != null ? (OrionGeniePlusPaymentConfirmedV2NavData) arguments.getParcelable(PAYMENT_CONFIRMED_CONFIG_KEY) : null;
        if (orionGeniePlusPaymentConfirmedV2NavData != null) {
            this.config = orionGeniePlusPaymentConfirmedV2NavData;
            TraceMachine.exitMethod();
        } else {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "GeniePlusV2PaymentConfirmedFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "GeniePlusV2PaymentConfirmedFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        initDependencyInjection();
        getHeaderHelper().removeNavigationCloseIcon();
        k.P(k.U(getViewModel().getScreenTitleFlow(), new AnonymousClass1(null)), f0.a(this));
        GeniePlusV2PaymentConfirmedViewModel viewModel = getViewModel();
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData2 = this.config;
        if (orionGeniePlusPaymentConfirmedV2NavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            orionGeniePlusPaymentConfirmedV2NavData = orionGeniePlusPaymentConfirmedV2NavData2;
        }
        viewModel.initFlow(orionGeniePlusPaymentConfirmedV2NavData);
        getViewModel().getPhoneNumber().observe(getViewLifecycleOwner(), new GeniePlusV2PaymentConfirmedFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.confirmation.v2.b
            public final Object invoke(Object obj) {
                return GeniePlusV2PaymentConfirmedFragment.onCreateView$lambda$0(this.a, (String) obj);
            }
        }));
        getViewModel().getAccessibilityPhoneNumber().observe(getViewLifecycleOwner(), new GeniePlusV2PaymentConfirmedFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.confirmation.v2.c
            public final Object invoke(Object obj) {
                return GeniePlusV2PaymentConfirmedFragment.onCreateView$lambda$1(this.a, (String) obj);
            }
        }));
        ComposeView content = MAFragmentComposeExtensionsKt.setContent(this, v.c(-963423303, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.confirmation.v2.d
            public final Object invoke(Object obj, Object obj2) {
                return GeniePlusV2PaymentConfirmedFragment.onCreateView$lambda$2(this.a, (m) obj, ((Integer) obj2).intValue());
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

    public final void setAccessibilityManager(@NotNull MAAccessibilityManager mAAccessibilityManager) {
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "<set-?>");
        this.accessibilityManager = mAAccessibilityManager;
    }

    public final void setCrashHelper(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setHeaderHelper(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.headerHelper = mAHeaderHelper;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<GeniePlusV2PaymentConfirmedViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
