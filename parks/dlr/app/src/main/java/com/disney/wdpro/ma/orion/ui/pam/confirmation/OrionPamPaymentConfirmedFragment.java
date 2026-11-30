package com.disney.wdpro.ma.orion.ui.pam.confirmation;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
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
import com.disney.wdpro.ma.orion.compose.ui.pam.confirm.OrionPamPaymentConfirmedScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.pam.confirm.PaymentConfirmedUiState;
import com.disney.wdpro.ma.orion.ui.common.compose.helper.ExtensionsKt;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.config.OrionPamPaymentConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.di.OrionGeniePlusV2PaymentConfirmedSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.di.OrionPamPaymentConfirmedFragmentModule;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Objects;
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
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010;\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006?²\u0006\u000e\u0010>\u001a\u0004\u0018\u00010=8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "initDependencyInjection", "", "phoneNumber", "Landroid/content/Context;", "context", "dialAction", "(Ljava/lang/String;Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "getAccessibilityManager", "()Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "setAccessibilityManager", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData;", "config", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedViewModel;", "viewModel", "Companion", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState;", "uiStateFlow", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionPamPaymentConfirmedFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamPaymentConfirmedFragment.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,132:1\n9#2,4:133\n10#3,3:137\n13#3:141\n10#4:140\n85#5:142\n*S KotlinDebug\n*F\n+ 1 OrionPamPaymentConfirmedFragment.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedFragment\n*L\n64#1:133,4\n51#1:137,3\n51#1:141\n51#1:140\n91#1:142\n*E\n"})
public final class OrionPamPaymentConfirmedFragment extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String PAYMENT_CONFIRMED_CONFIG_KEY = "paymentConfirmedConfigKey";

    @NotNull
    private static final String PHONE_NUMBER_URI_PREFIX = "tel:";
    public Trace _nr_trace;

    @Inject
    public MAAccessibilityManager accessibilityManager;
    private OrionPamPaymentConfirmedNavData config;

    @Inject
    public o crashHelper;

    @Inject
    public MAHeaderHelper headerHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.pam.confirmation.d
        public final Object invoke() {
            return OrionPamPaymentConfirmedFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionPamPaymentConfirmedViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedFragment$Companion;", "", "<init>", "()V", "PAYMENT_CONFIRMED_CONFIG_KEY", "", "PHONE_NUMBER_URI_PREFIX", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedFragment;", "navigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "navData", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry navigationEntry(@NotNull OrionPamPaymentConfirmedNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            Objects.toString(navData);
            OrionPamPaymentConfirmedFragment orionPamPaymentConfirmedFragment = new OrionPamPaymentConfirmedFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionPamPaymentConfirmedFragment.PAYMENT_CONFIRMED_CONFIG_KEY, navData);
            orionPamPaymentConfirmedFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(orionPamPaymentConfirmedFragment).m().withAnimations(new NavigationEntry.b(0, 0)).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "let(...)");
            return fragmentNavigationEntryK;
        }

        @NotNull
        public final OrionPamPaymentConfirmedFragment newInstance() {
            return new OrionPamPaymentConfirmedFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam.confirmation.OrionPamPaymentConfirmedFragment$onCreateView$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedViewModel$PaymentConfirmedTitleDisplayState;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.pam.confirmation.OrionPamPaymentConfirmedFragment$onCreateView$1", f = "OrionPamPaymentConfirmedFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<OrionPamPaymentConfirmedViewModel.PaymentConfirmedTitleDisplayState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = OrionPamPaymentConfirmedFragment.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(OrionPamPaymentConfirmedViewModel.PaymentConfirmedTitleDisplayState paymentConfirmedTitleDisplayState, Continuation<? super Unit> continuation) {
            return create(paymentConfirmedTitleDisplayState, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            OrionPamPaymentConfirmedViewModel.PaymentConfirmedTitleDisplayState paymentConfirmedTitleDisplayState = (OrionPamPaymentConfirmedViewModel.PaymentConfirmedTitleDisplayState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionPamPaymentConfirmedFragment.this.getHeaderHelper().setTitle(paymentConfirmedTitleDisplayState.getTitle());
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

    private final OrionPamPaymentConfirmedViewModel getViewModel() {
        return (OrionPamPaymentConfirmedViewModel) this.viewModel.getValue();
    }

    private final void initDependencyInjection() {
        OrionGeniePlusV2PaymentConfirmedSubcomponentBuilderProvider orionGeniePlusV2PaymentConfirmedSubcomponentBuilderProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionGeniePlusV2PaymentConfirmedSubcomponentBuilderProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.pam.confirmation.di.OrionGeniePlusV2PaymentConfirmedSubcomponentBuilderProvider");
        orionGeniePlusV2PaymentConfirmedSubcomponentBuilderProviderRequireActivity.getPaymentConfirmedSubcomponentBuilder().paymentConfirmedModule(new OrionPamPaymentConfirmedFragmentModule(this)).build().inject(this);
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry navigationEntry(@NotNull OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData) {
        return INSTANCE.navigationEntry(orionPamPaymentConfirmedNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0(OrionPamPaymentConfirmedFragment orionPamPaymentConfirmedFragment, String str) {
        Intrinsics.checkNotNull(str);
        orionPamPaymentConfirmedFragment.dialAction(str, orionPamPaymentConfirmedFragment.getContext());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$1(OrionPamPaymentConfirmedFragment orionPamPaymentConfirmedFragment, String str) {
        if (orionPamPaymentConfirmedFragment.getAccessibilityManager().isScreenReaderOn()) {
            Intrinsics.checkNotNull(str);
            orionPamPaymentConfirmedFragment.dialAction(str, orionPamPaymentConfirmedFragment.getContext());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$2(OrionPamPaymentConfirmedFragment orionPamPaymentConfirmedFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-584843863, i, -1, "com.disney.wdpro.ma.orion.ui.pam.confirmation.OrionPamPaymentConfirmedFragment.onCreateView.<anonymous> (OrionPamPaymentConfirmedFragment.kt:90)");
            }
            PaymentConfirmedUiState paymentConfirmedUiStateOnCreateView$lambda$2$0 = onCreateView$lambda$2$0(ExtensionsKt.collectAsStateLifecycleAware(orionPamPaymentConfirmedFragment.getViewModel().getUiStateFlow(), null, mVar, 0, 1));
            if (paymentConfirmedUiStateOnCreateView$lambda$2$0 == null) {
                mVar.s(1598910576);
            } else {
                mVar.s(1598910577);
                OrionPamPaymentConfirmedScreenComposableKt.OrionPamPaymentConfirmedScreenComposable(paymentConfirmedUiStateOnCreateView$lambda$2$0, mVar, PaymentConfirmedUiState.$stable);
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
    public static final OrionPamPaymentConfirmedViewModel viewModel_delegate$lambda$0(OrionPamPaymentConfirmedFragment orionPamPaymentConfirmedFragment) {
        return (OrionPamPaymentConfirmedViewModel) v1.d(orionPamPaymentConfirmedFragment, orionPamPaymentConfirmedFragment.getViewModelFactory$orion_ui_release()).a(OrionPamPaymentConfirmedViewModel.class);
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
    public final MAViewModelFactory<OrionPamPaymentConfirmedViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionPamPaymentConfirmedViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        TraceMachine.startTracing("OrionPamPaymentConfirmedFragment");
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionPamPaymentConfirmedFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionPamPaymentConfirmedFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(PAYMENT_CONFIRMED_CONFIG_KEY, OrionPamPaymentConfirmedNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(PAYMENT_CONFIRMED_CONFIG_KEY);
                parcelable = (OrionPamPaymentConfirmedNavData) (parcelable2 instanceof OrionPamPaymentConfirmedNavData ? parcelable2 : null);
            }
            orionPamPaymentConfirmedNavData = (OrionPamPaymentConfirmedNavData) parcelable;
        }
        if (orionPamPaymentConfirmedNavData != null) {
            this.config = orionPamPaymentConfirmedNavData;
            TraceMachine.exitMethod();
        } else {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionPamPaymentConfirmedFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionPamPaymentConfirmedFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        initDependencyInjection();
        getHeaderHelper().removeNavigationCloseIcon();
        k.P(k.U(getViewModel().getScreenTitleFlow(), new AnonymousClass1(null)), f0.a(this));
        OrionPamPaymentConfirmedViewModel viewModel = getViewModel();
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData2 = this.config;
        if (orionPamPaymentConfirmedNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            orionPamPaymentConfirmedNavData = orionPamPaymentConfirmedNavData2;
        }
        viewModel.initFlow(orionPamPaymentConfirmedNavData);
        getViewModel().getPhoneNumber().observe(getViewLifecycleOwner(), new OrionPamPaymentConfirmedFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.pam.confirmation.a
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedFragment.onCreateView$lambda$0(this.a, (String) obj);
            }
        }));
        getViewModel().getAccessibilityPhoneNumber().observe(getViewLifecycleOwner(), new OrionPamPaymentConfirmedFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.pam.confirmation.b
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedFragment.onCreateView$lambda$1(this.a, (String) obj);
            }
        }));
        ComposeView content = MAFragmentComposeExtensionsKt.setContent(this, v.c(-584843863, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.pam.confirmation.c
            public final Object invoke(Object obj, Object obj2) {
                return OrionPamPaymentConfirmedFragment.onCreateView$lambda$2(this.a, (m) obj, ((Integer) obj2).intValue());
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

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionPamPaymentConfirmedViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
