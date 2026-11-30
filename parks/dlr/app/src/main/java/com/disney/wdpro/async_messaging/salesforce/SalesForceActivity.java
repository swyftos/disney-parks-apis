package com.disney.wdpro.async_messaging.salesforce;

import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.f3;
import androidx.core.view.l1;
import androidx.core.view.r0;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.support.badging.u;
import com.disney.wdpro.support.views.loading.LoadingView;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 ]2\u00020\u0001:\u0001^B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001a\u0010\u0003R\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R(\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b8\u00109\u0012\u0004\b>\u0010\u0003\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010?\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b?\u00109\u0012\u0004\bB\u0010\u0003\u001a\u0004\b@\u0010;\"\u0004\bA\u0010=R\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010[¨\u0006_"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/SalesForceActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "", "B0", "n0", "y0", "A0", "G0", "F0", "v0", "C0", "k0", "x0", "z0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "onStart", "onResume", "onPause", "onDestroy", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "Lcom/disney/wdpro/support/badging/u;", "p0", "()Lcom/disney/wdpro/support/badging/u;", "setBadgeCounterViewModel", "(Lcom/disney/wdpro/support/badging/u;)V", "Lcom/disney/wdpro/async_messaging/analytics/d;", "liveChatAnalytics", "Lcom/disney/wdpro/async_messaging/analytics/d;", "s0", "()Lcom/disney/wdpro/async_messaging/analytics/d;", "setLiveChatAnalytics", "(Lcom/disney/wdpro/async_messaging/analytics/d;)V", "Lml/c;", "firebaseDelegate", "Lml/c;", "q0", "()Lml/c;", "setFirebaseDelegate", "(Lml/c;)V", "Lkotlinx/coroutines/l0;", "mainDispatcher", "Lkotlinx/coroutines/l0;", "u0", "()Lkotlinx/coroutines/l0;", "setMainDispatcher", "(Lkotlinx/coroutines/l0;)V", "getMainDispatcher$annotations", "ioDispatcher", "r0", "setIoDispatcher", "getIoDispatcher$annotations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "t0", "()Lcom/disney/wdpro/commons/config/LiveConfigurations;", "setLiveConfigurations", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Lcom/disney/wdpro/async_messaging/salesforce/s;", "viewModel", "Lcom/disney/wdpro/async_messaging/salesforce/s;", "Lcom/disney/wdpro/async_messaging/salesforce/a;", "lifecycleObserver", "Lcom/disney/wdpro/async_messaging/salesforce/a;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "Lcom/disney/wdpro/support/views/loading/LoadingView;", "loadingView", "Lcom/disney/wdpro/support/views/loading/LoadingView;", "Lkotlinx/coroutines/f2;", "pollingJob", "Lkotlinx/coroutines/f2;", "", "isInitialized", "Z", "onStartCalled", "Companion", "a", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSalesForceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SalesForceActivity.kt\ncom/disney/wdpro/async_messaging/salesforce/SalesForceActivity\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,299:1\n1282#2,6:300\n161#3,8:306\n*S KotlinDebug\n*F\n+ 1 SalesForceActivity.kt\ncom/disney/wdpro/async_messaging/salesforce/SalesForceActivity\n*L\n236#1:300,6\n263#1:306,8\n*E\n"})
public final class SalesForceActivity extends com.disney.wdpro.support.activities.f {
    private static final long COUNT_DELAY = 200;

    @NotNull
    private static final String TRACKING_TAG = "SalesForceActivityLoader";
    private static final float VIEW_GONE_ANIMATION_VALUE = 0.0f;
    private static final float VIEW_VISIBLE_ANIMATION_VALUE = 1.0f;

    @Inject
    public u badgeCounterViewModel;
    private ComposeView composeView;

    @Inject
    public ml.c firebaseDelegate;

    @Inject
    public l0 ioDispatcher;
    private boolean isInitialized;
    private a lifecycleObserver;

    @Inject
    public com.disney.wdpro.async_messaging.analytics.d liveChatAnalytics;

    @Inject
    public LiveConfigurations liveConfigurations;
    private LoadingView loadingView;

    @Inject
    public l0 mainDispatcher;
    private boolean onStartCalled;

    @Nullable
    private f2 pollingJob;
    private s viewModel;

    @Inject
    public u1.c viewModelFactory;
    public static final int $stable = 8;

    @JvmField
    @NotNull
    public static final String TRACKING_PAGE_LOAD_TIME = "LiveChatLoadTime";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.disney.wdpro.aligator.d.values().length];
            try {
                iArr[com.disney.wdpro.aligator.d.FOUNDATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.disney.wdpro.aligator.d.STACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.SalesForceActivity$pollForInitialization$1", f = "SalesForceActivity.kt", i = {}, l = {154, 158}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.SalesForceActivity$pollForInitialization$1$1", f = "SalesForceActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SalesForceActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(SalesForceActivity salesForceActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = salesForceActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                LoadingView loadingView;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.isInitialized = true;
                LoadingView loadingView2 = this.this$0.loadingView;
                View view = null;
                if (loadingView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                    loadingView = null;
                } else {
                    loadingView = loadingView2;
                }
                View view2 = this.this$0.composeView;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("composeView");
                } else {
                    view = view2;
                }
                LoadingView.r(loadingView, new View[]{view}, 0L, (Function0) null, 6, (Object) null);
                this.this$0.A0();
                if (this.this$0.onStartCalled) {
                    this.this$0.C0();
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SalesForceActivity.this.new c(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            if (kotlinx.coroutines.i.g(r7, r3, r6) == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0 || i == 1) {
                ResultKt.throwOnFailure(obj);
                do {
                    s sVar = SalesForceActivity.this.viewModel;
                    if (sVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        sVar = null;
                    }
                    if (sVar.A()) {
                        l0 l0VarU0 = SalesForceActivity.this.u0();
                        a aVar = new a(SalesForceActivity.this, null);
                        this.label = 2;
                    } else {
                        this.label = 1;
                    }
                } while (z0.b(SalesForceActivity.COUNT_DELAY, this) != coroutine_suspended);
                return coroutine_suspended;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    static final class d implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A0() {
        G0();
        F0();
        v0();
    }

    private final void B0() {
        s sVar = (s) new u1(this, getViewModelFactory()).a(s.class);
        this.viewModel = sVar;
        if (sVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sVar = null;
        }
        if (!sVar.A()) {
            n0();
        } else {
            this.isInitialized = true;
            A0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C0() {
        AbstractComposeView abstractComposeView = this.composeView;
        if (abstractComposeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composeView");
            abstractComposeView = null;
        }
        abstractComposeView.setViewCompositionStrategy(f3.d.b);
        abstractComposeView.setContent(v.c(1807818671, true, new Function2() { // from class: com.disney.wdpro.async_messaging.salesforce.g
            public final Object invoke(Object obj, Object obj2) {
                return SalesForceActivity.D0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D0(final SalesForceActivity salesForceActivity, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1807818671, i, -1, "com.disney.wdpro.async_messaging.salesforce.SalesForceActivity.setupComposeContent.<anonymous>.<anonymous> (SalesForceActivity.kt:235)");
            }
            s sVar = salesForceActivity.viewModel;
            if (sVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sVar = null;
            }
            boolean zP = mVar.P(salesForceActivity);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.async_messaging.salesforce.i
                    public final Object invoke() {
                        return SalesForceActivity.E0(this.a);
                    }
                };
                mVar.G(objN);
            }
            sVar.s((Function0) objN, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E0(SalesForceActivity salesForceActivity) {
        salesForceActivity.x0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void F0() {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).cancel(q0().d());
        p0().S(new String[]{"BADGE_IN_LIVE_CHAT", "BADGE_IN_BOTTOM_BAR"});
        s sVar = this.viewModel;
        d0 d0Var = null;
        if (sVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sVar = null;
        }
        sVar.G(false);
        s sVar2 = this.viewModel;
        if (sVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sVar2 = null;
        }
        this.lifecycleObserver = new a(sVar2);
        androidx.lifecycle.u lifecycle = getLifecycle();
        d0 d0Var2 = this.lifecycleObserver;
        if (d0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleObserver");
        } else {
            d0Var = d0Var2;
        }
        lifecycle.a(d0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void G0() {
        s sVar = this.viewModel;
        s sVar2 = null;
        if (sVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sVar = null;
        }
        sVar.B(getIntent().getExtras());
        s sVar3 = this.viewModel;
        if (sVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            sVar2 = sVar3;
        }
        sVar2.E();
    }

    private final void k0() {
        if (getType() == com.disney.wdpro.aligator.d.FOUNDATION) {
            View view = this.composeView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("composeView");
                view = null;
            }
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            final View view2 = (View) parent;
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.async_messaging.salesforce.d
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        SalesForceActivity.l0(view2, this);
                    }
                });
            }
            r0.A0(getBottomBar(), new androidx.core.view.d0() { // from class: com.disney.wdpro.async_messaging.salesforce.e
                public final l1 a(View view3, l1 l1Var) {
                    return SalesForceActivity.m0(view3, l1Var);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(View view, SalesForceActivity salesForceActivity) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        int height = view.getRootView().getHeight();
        int i = height - rect.bottom;
        FrameLayout bottomBar = salesForceActivity.getBottomBar();
        if (i > ((double) height) * 0.15d) {
            bottomBar.animate().alpha(VIEW_GONE_ANIMATION_VALUE);
            bottomBar.setVisibility(8);
        } else {
            bottomBar.animate().alpha(VIEW_VISIBLE_ANIMATION_VALUE);
            bottomBar.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 m0(View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW);
        Intrinsics.checkNotNullParameter(l1Var, "insets");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), l1Var.g(l1.r.g()).d);
        return l1Var;
    }

    private final void n0() {
        LoadingView loadingView;
        View view = this.loadingView;
        LoadingView loadingView2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view = null;
        }
        view.setVisibility(0);
        LoadingView loadingView3 = this.loadingView;
        if (loadingView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            loadingView = null;
        } else {
            loadingView = loadingView3;
        }
        LoadingView.j(loadingView, this, t0(), false, TRACKING_TAG, (String) null, (com.disney.wdpro.analytics.t.c) null, (com.disney.wdpro.analytics.t.b) null, (Map) null, new Function0() { // from class: com.disney.wdpro.async_messaging.salesforce.f
            public final Object invoke() {
                return SalesForceActivity.o0(this.a);
            }
        }, 244, (Object) null);
        LoadingView loadingView4 = this.loadingView;
        if (loadingView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            loadingView2 = loadingView4;
        }
        loadingView2.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(SalesForceActivity salesForceActivity) {
        salesForceActivity.y0();
        return Unit.INSTANCE;
    }

    private final void v0() {
        s sVar = this.viewModel;
        if (sVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sVar = null;
        }
        sVar.y().observe(this, new d(new Function1() { // from class: com.disney.wdpro.async_messaging.salesforce.h
            public final Object invoke(Object obj) {
                return SalesForceActivity.w0(this.a, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit w0(SalesForceActivity salesForceActivity, String str) throws UnsupportedEncodingException {
        if (str != null) {
            String string = salesForceActivity.getString(il.e.deeplink_schema);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            try {
                salesForceActivity.navigate(string + "://web_link?url=" + URLEncoder.encode(string + "://" + com.disney.wdpro.commons.deeplink.u.HYBRID_PAGE.getLink() + "?foundation=true&title=" + URLEncoder.encode(salesForceActivity.getString(il.e.smi_chat_feed_title), "UTF-8") + "&url=" + URLEncoder.encode(str, "UTF-8"), "UTF-8"));
            } catch (ActivityNotFoundException unused) {
            }
            s sVar = salesForceActivity.viewModel;
            if (sVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sVar = null;
            }
            sVar.H();
        }
        return Unit.INSTANCE;
    }

    private final void x0() {
        s sVar = this.viewModel;
        if (sVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sVar = null;
        }
        sVar.D();
        finish();
    }

    private final void y0() {
        f2 f2Var = this.pollingJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.pollingJob = kotlinx.coroutines.i.d(c0.a(getLifecycle()), r0(), (kotlinx.coroutines.r0) null, new c(null), 2, (Object) null);
    }

    private final void z0() {
        ((com.disney.wdpro.commons.d) this).crashHelper.trackTimedActionStart(TRACKING_PAGE_LOAD_TIME, (Map) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public int getLayoutResourceId() throws NoWhenBranchMatchedException {
        int i = b.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            return il.d.activity_sales_force_foundation;
        }
        if (i == 2) {
            return il.d.activity_sales_force_stack;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        z0();
        getDelegate().Q(1);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.async_messaging.di.LiveChatComponentProvider");
        ((jl.k) application).d().b(this);
        ComposeView composeViewFindViewById = findViewById(il.c.salesforce_container);
        Intrinsics.checkNotNullExpressionValue(composeViewFindViewById, "findViewById(...)");
        this.composeView = composeViewFindViewById;
        LoadingView loadingViewFindViewById = findViewById(il.c.salesforce_loading_view);
        Intrinsics.checkNotNullExpressionValue(loadingViewFindViewById, "findViewById(...)");
        this.loadingView = loadingViewFindViewById;
        B0();
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        try {
            androidx.lifecycle.u lifecycle = getLifecycle();
            d0 d0Var = this.lifecycleObserver;
            if (d0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycleObserver");
                d0Var = null;
            }
            lifecycle.d(d0Var);
        } catch (Exception unused) {
        }
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        s0().e();
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        s0().f();
    }

    protected void onStart() {
        super/*com.disney.wdpro.commons.d*/.onStart();
        this.onStartCalled = true;
        k0();
        if (this.isInitialized) {
            C0();
        }
    }

    @NotNull
    public final u p0() {
        u uVar = this.badgeCounterViewModel;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("badgeCounterViewModel");
        return null;
    }

    @NotNull
    public final ml.c q0() {
        ml.c cVar = this.firebaseDelegate;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("firebaseDelegate");
        return null;
    }

    @NotNull
    public final l0 r0() {
        l0 l0Var = this.ioDispatcher;
        if (l0Var != null) {
            return l0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.async_messaging.analytics.d s0() {
        com.disney.wdpro.async_messaging.analytics.d dVar = this.liveChatAnalytics;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("liveChatAnalytics");
        return null;
    }

    @NotNull
    public final LiveConfigurations t0() {
        LiveConfigurations liveConfigurations = this.liveConfigurations;
        if (liveConfigurations != null) {
            return liveConfigurations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("liveConfigurations");
        return null;
    }

    @NotNull
    public final l0 u0() {
        l0 l0Var = this.mainDispatcher;
        if (l0Var != null) {
            return l0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainDispatcher");
        return null;
    }
}
