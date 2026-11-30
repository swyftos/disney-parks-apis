package com.disney.hkdlfulfillment.view.order.detail;

import al.f;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdlfulfillment.data.model.OrderStatus;
import hl.g;
import il.q;
import il.w;
import jl.GoToPageSectionDisplayModel;
import jl.OrderDetailModel;
import jl.OrderProduct;
import js.m;
import kn0.j;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.i;
import ln0.k;
import ln0.s0;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u0000 x2\u00020\u0001:\u0001'B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010!\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u0012H\u0001¢\u0006\u0004\b!\u0010\u001dJ\r\u0010\"\u001a\u00020\u0017¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0017¢\u0006\u0004\b&\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u000106058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00108R\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0:8\u0006¢\u0006\f\n\u0004\bB\u0010<\u001a\u0004\bC\u0010>R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020D058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u00108R\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020D0:8\u0006¢\u0006\f\n\u0004\bG\u0010<\u001a\u0004\bH\u0010>R\u001c\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u00108R\u001f\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0:8\u0006¢\u0006\f\n\u0004\bM\u0010<\u001a\u0004\bN\u0010>R\u001c\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u00108R\u001f\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0:8\u0006¢\u0006\f\n\u0004\bS\u0010<\u001a\u0004\bT\u0010>R\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00170V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00170V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010XR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\\0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010XR\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00120V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010XR\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00120a8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020g058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u00108R\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020g0:8\u0006¢\u0006\f\n\u0004\bj\u0010<\u001a\u0004\bk\u0010>R\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020g058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u00108R\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020g0:8\u0006¢\u0006\f\n\u0004\bo\u0010<\u001a\u0004\bp\u0010>R\u0017\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00170a8F¢\u0006\u0006\u001a\u0004\br\u0010eR\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00170a8F¢\u0006\u0006\u001a\u0004\bt\u0010eR\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020\\0a8F¢\u0006\u0006\u001a\u0004\bv\u0010e¨\u0006y"}, d2 = {"Lcom/disney/hkdlfulfillment/view/order/detail/e;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lhl/g;", "fulfillmentUseCaseManager", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "maintenanceUseCase", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", "Lqm/n;", "crashHelper", "Ljs/m;", "facilityRepository", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lhl/g;Lcom/disney/hkdlcore/domain/MaintenanceUseCase;Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lqm/n;Ljs/m;)V", C4Constants.LogDomain.DEFAULT, WebPaymentActivity.INTENT_KEY_ORDER_ID, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, "Lkotlinx/coroutines/l0;", "dispatcher", C4Constants.LogDomain.DEFAULT, "b0", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/l0;)V", "Ljl/f;", "orderDetailModel", "k0", "(Ljl/f;Ljava/lang/String;)V", "l0", "(Ljl/f;)V", "storeCode", "j0", "consumeError", "()V", "h0", "(Ljava/lang/String;)V", "i0", "a", "Landroid/content/Context;", "b", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "c", "Lhl/g;", "d", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "e", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "f", "Lqm/n;", "g", "Ljs/m;", "Lln0/d0;", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "h", "Lln0/d0;", "_emptyViewState", "Lkotlinx/coroutines/flow/StateFlow;", "i", "Lkotlinx/coroutines/flow/StateFlow;", "getEmptyViewState", "()Lkotlinx/coroutines/flow/StateFlow;", "emptyViewState", "j", "_orderDetailModel", "k", "d0", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "l", "_loadingState", "m", "getLoadingState", "loadingState", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", "n", "_error", "o", "W", "error", "Ljl/b;", "p", "_goToPageButtonDisplayModel", "q", "Y", "goToPageButtonDisplayModel", "Lkn0/g;", "r", "Lkn0/g;", "_normalBackEvent", "s", "_finishOrderHistoryEvent", "Lcom/disney/hkdlfulfillment/view/order/detail/d$a$a;", "t", "_routeToPaymentSuccessEvent", "u", "_goToPageEvent", "Lln0/i;", "v", "Lln0/i;", "Z", "()Lln0/i;", "goToPageEvent", C4Constants.LogDomain.DEFAULT, "w", "_showProjectRalphView", "x", "g0", "showProjectRalphView", "y", "_showAmountCalColumnView", "z", "f0", "showAmountCalColumnView", "a0", "normalBackEvent", "X", "finishOrderHistoryEvent", "e0", "routeToPaymentSuccessEvent", "A", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOrderHistoryDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderHistoryDetailViewModel.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailViewModel\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,319:1\n32#2:320\n69#2,2:321\n*S KotlinDebug\n*F\n+ 1 OrderHistoryDetailViewModel.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailViewModel\n*L\n60#1:320\n61#1:321,2\n*E\n"})
public final class e extends r1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int B = 8;
    private static final u1.c C;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HKDLCommonResourceManager commonResourceManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final g fulfillmentUseCaseManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MaintenanceUseCase maintenanceUseCase;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AnalyticsTracker analyticsTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final n crashHelper;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final m facilityRepository;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final d0<EmptyStatus> _emptyViewState;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final StateFlow<EmptyStatus> emptyViewState;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final d0<OrderDetailModel> _orderDetailModel;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final StateFlow<OrderDetailModel> orderDetailModel;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final d0<LoadingState> _loadingState;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final StateFlow<LoadingState> loadingState;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final d0<CustomError> _error;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final StateFlow<CustomError> error;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final d0<GoToPageSectionDisplayModel> _goToPageButtonDisplayModel;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final StateFlow<GoToPageSectionDisplayModel> goToPageButtonDisplayModel;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final kn0.g<Unit> _normalBackEvent;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final kn0.g<Unit> _finishOrderHistoryEvent;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final kn0.g<com.disney.hkdlfulfillment.view.order.detail.d.Companion.PaymentSuccessRoute> _routeToPaymentSuccessEvent;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final kn0.g<String> _goToPageEvent;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final i<String> goToPageEvent;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final d0<Boolean> _showProjectRalphView;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final StateFlow<Boolean> showProjectRalphView;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final d0<Boolean> _showAmountCalColumnView;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final StateFlow<Boolean> showAmountCalColumnView;

    /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/hkdlfulfillment/view/order/detail/e$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "a", "()Landroidx/lifecycle/u1$c;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c a() {
            return e.C;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailViewModel$consumeError$1", f = "OrderHistoryDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            e.this._error.setValue((Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailViewModel$getOrderDetail$1", f = "OrderHistoryDetailViewModel.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ l0 k;
        final /* synthetic */ e l;
        final /* synthetic */ String m;
        final /* synthetic */ String n;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailViewModel$getOrderDetail$1$1", f = "OrderHistoryDetailViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {134, 157, 176}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-OrderHistoryDetailViewModel$getOrderDetail$1$1$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "orderAmount", "orderDetailModel", "$i$a$-runCatching-OrderHistoryDetailViewModel$getOrderDetail$1$1$1", "isFromCheckout", "$this$withContext", "throwable", "customError", "$i$a$-onFailure-OrderHistoryDetailViewModel$getOrderDetail$1$1$2"}, s = {"L$0", "L$3", "I$0", "L$0", "L$2", "L$3", "L$4", "I$0", "Z$0", "L$0", "L$3", "L$4", "I$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            Object j;
            Object k;
            Object l;
            Object m;
            int n;
            boolean o;
            int p;
            private /* synthetic */ Object q;
            final /* synthetic */ e r;
            final /* synthetic */ String s;
            final /* synthetic */ String t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e eVar, String str, String str2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.r = eVar;
                this.s = str;
                this.t = str2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.r, this.s, this.t, continuation);
                aVar.q = obj;
                return aVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:39:0x0168  */
            /* JADX WARN: Code duplicated, block: B:41:0x016f  */
            /* JADX WARN: Code duplicated, block: B:42:0x0173  */
            /* JADX WARN: Code duplicated, block: B:45:0x0178  */
            /* JADX WARN: Code duplicated, block: B:68:0x0222  */
            /* JADX WARN: Code duplicated, block: B:71:0x0248  */
            /* JADX WARN: Code duplicated, block: B:73:0x024a A[PHI: r1 r4
  0x024a: PHI (r1v11 com.disney.hkdlfulfillment.view.order.detail.e) = (r1v2 com.disney.hkdlfulfillment.view.order.detail.e), (r1v12 com.disney.hkdlfulfillment.view.order.detail.e) binds: [B:67:0x0220, B:72:0x0249] A[DONT_GENERATE, DONT_INLINE]
  0x024a: PHI (r4v6 com.disney.hkdlcore.data.datasource.entity.CustomError) = 
  (r4v2 com.disney.hkdlcore.data.datasource.entity.CustomError)
  (r4v8 com.disney.hkdlcore.data.datasource.entity.CustomError)
 binds: [B:67:0x0220, B:72:0x0249] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:75:0x025e  */
            /* JADX WARN: Code duplicated, block: B:76:0x028e  */
            /* JADX WARN: Code duplicated, block: B:79:0x02a1  */
            /* JADX WARN: Code duplicated, block: B:82:0x02c9  */
            /* JADX WARN: Code duplicated, block: B:83:0x02d5  */
            /* JADX WARN: Code duplicated, block: B:85:0x02ef  */
            /* JADX WARN: Instruction removed from duplicated block: B:75:0x025e, please report this as an issue */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object obj2;
                e eVar;
                Throwable th;
                CustomError customError;
                w profileSessionUseCase;
                CustomError customError2;
                e eVar2;
                Object objJ;
                p0 p0Var;
                int i;
                String str;
                e eVar3;
                p0 p0Var2 = (p0) this.q;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.p;
                try {
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.r._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                        eVar2 = this.r;
                        String str2 = this.t;
                        String str3 = this.s;
                        Result.Companion companion = Result.Companion;
                        q orderDetailUseCase = eVar2.fulfillmentUseCaseManager.getOrderDetailUseCase();
                        Integer decimalPlace = eVar2.commonResourceManager.getFeatureConfig().getDecimalPlace();
                        HKDLCommonResourceManager hKDLCommonResourceManager = eVar2.commonResourceManager;
                        m mVar = eVar2.facilityRepository;
                        this.q = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.j = eVar2;
                        this.k = str3;
                        this.l = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.n = 0;
                        this.p = 1;
                        objJ = q.j(orderDetailUseCase, null, str2, decimalPlace, mVar, hKDLCommonResourceManager, this, 1, null);
                        if (objJ != coroutine_suspended) {
                            p0Var = p0Var2;
                            i = 0;
                            str = str3;
                        }
                        return coroutine_suspended;
                    }
                    if (i2 == 1) {
                        int i3 = this.n;
                        p0 p0Var3 = (p0) this.l;
                        String str4 = (String) this.k;
                        e eVar4 = (e) this.j;
                        ResultKt.throwOnFailure(obj);
                        eVar2 = eVar4;
                        str = str4;
                        p0Var = p0Var3;
                        i = i3;
                        objJ = obj;
                    } else {
                        if (i2 == 2) {
                            eVar3 = (e) this.j;
                            ResultKt.throwOnFailure(obj);
                            eVar2 = eVar3;
                            eVar2._emptyViewState.setValue((Object) null);
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            eVar = this.r;
                            String str5 = this.s;
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                th.toString();
                                if (th instanceof CustomError) {
                                    customError = (CustomError) th;
                                } else {
                                    customError = null;
                                }
                                if (!(customError instanceof SessionExpiredError) || (customError instanceof A2SAccessTokenNotFoundError)) {
                                    if (eVar.fulfillmentUseCaseManager.getProfileSessionUseCase().a() != null) {
                                        profileSessionUseCase = eVar.fulfillmentUseCaseManager.getProfileSessionUseCase();
                                        this.q = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        this.j = obj2;
                                        this.k = eVar;
                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                        this.m = customError;
                                        this.n = 0;
                                        this.p = 3;
                                        if (profileSessionUseCase.b(this) != coroutine_suspended) {
                                            customError2 = customError;
                                        }
                                        return coroutine_suspended;
                                    }
                                    if (((Boolean) eVar.maintenanceUseCase.isFulfillmentMaintenance().getValue()).booleanValue()) {
                                        eVar._emptyViewState.setValue(EmptyStatus.SystemError);
                                        eVar.crashHelper.recordHandledException(new Exception("error : " + customError.getLocalizedMessage() + " \n Session expired but also on maintenance"));
                                    } else {
                                        eVar._error.setValue(customError);
                                    }
                                } else if (customError instanceof GenericError) {
                                    GenericError genericError = (GenericError) customError;
                                    if (genericError.getErrorResponse() == null || genericError.getErrorResponse() == null) {
                                        eVar._emptyViewState.setValue(EmptyStatus.SystemError);
                                    } else {
                                        boolean zAreEqual = Intrinsics.areEqual(str5, sl.a.C0160a.b.getName());
                                        HKDLCoreApiErrorHelper hKDLCoreApiErrorHelper = HKDLCoreApiErrorHelper.INSTANCE;
                                        AkamaiUDSErrorResponse<?> errorResponse = genericError.getErrorResponse();
                                        Intrinsics.checkNotNull(errorResponse, "null cannot be cast to non-null type com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse<*>");
                                        Pair<String, String> errorTitleResAndDescriptionRes = hKDLCoreApiErrorHelper.getErrorTitleResAndDescriptionRes(errorResponse, zAreEqual ? "order_status" : "order_detail");
                                        String str6 = (String) errorTitleResAndDescriptionRes.component1();
                                        String str7 = (String) errorTitleResAndDescriptionRes.component2();
                                        d0 d0Var = eVar._emptyViewState;
                                        EmptyStatus emptyStatus = EmptyStatus.SystemError;
                                        emptyStatus.setTitle(str6);
                                        emptyStatus.setContent(str7);
                                        d0Var.setValue(emptyStatus);
                                    }
                                    eVar.crashHelper.recordHandledException(new Exception(customError));
                                } else {
                                    eVar._emptyViewState.setValue(EmptyStatus.SystemError);
                                    eVar.crashHelper.recordHandledException(new Exception("unexpected error : " + (customError != null ? customError.getLocalizedMessage() : null)));
                                }
                                if (eVar._emptyViewState.getValue() == EmptyStatus.SystemError) {
                                    f.j(f.a, eVar.analyticsTracker, null, null, null, 14, null);
                                }
                            }
                            this.r._loadingState.setValue(LoadingState.Completed.INSTANCE);
                            if (Intrinsics.areEqual(this.s, sl.a.b.b.getName())) {
                                this.r.analyticsTracker.trackPage("mobileorder/myfoodorder/transactionhistory");
                            } else {
                                e eVar5 = this.r;
                                OrderDetailModel orderDetailModel = (OrderDetailModel) eVar5._orderDetailModel.getValue();
                                OrderDetailModel orderDetailModel2 = (OrderDetailModel) this.r.d0().getValue();
                                eVar5.j0(orderDetailModel, orderDetailModel2 != null ? orderDetailModel2.getStoreCode() : null);
                            }
                            return Unit.INSTANCE;
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        customError2 = (CustomError) this.m;
                        eVar = (e) this.k;
                        ResultKt.throwOnFailure(obj);
                    }
                    customError = customError2;
                    if (((Boolean) eVar.maintenanceUseCase.isFulfillmentMaintenance().getValue()).booleanValue()) {
                        eVar._emptyViewState.setValue(EmptyStatus.SystemError);
                        eVar.crashHelper.recordHandledException(new Exception("error : " + customError.getLocalizedMessage() + " \n Session expired but also on maintenance"));
                    } else {
                        eVar._error.setValue(customError);
                    }
                    if (eVar._emptyViewState.getValue() == EmptyStatus.SystemError) {
                        f.j(f.a, eVar.analyticsTracker, null, null, null, 14, null);
                    }
                    this.r._loadingState.setValue(LoadingState.Completed.INSTANCE);
                    if (Intrinsics.areEqual(this.s, sl.a.b.b.getName())) {
                        this.r.analyticsTracker.trackPage("mobileorder/myfoodorder/transactionhistory");
                    } else {
                        e eVar6 = this.r;
                        OrderDetailModel orderDetailModel3 = (OrderDetailModel) eVar6._orderDetailModel.getValue();
                        OrderDetailModel orderDetailModel4 = (OrderDetailModel) this.r.d0().getValue();
                        eVar6.j0(orderDetailModel3, orderDetailModel4 != null ? orderDetailModel4.getStoreCode() : null);
                    }
                    return Unit.INSTANCE;
                    OrderDetailModel orderDetailModel5 = (OrderDetailModel) objJ;
                    boolean zAreEqual2 = Intrinsics.areEqual(str, sl.a.C0160a.b.getName());
                    HKDLCommonResourceManager.setPageDynamicProperties$default(eVar2.commonResourceManager, orderDetailModel5.getStoreCode(), null, 2, null);
                    eVar2._orderDetailModel.setValue(orderDetailModel5);
                    eVar2.l0(orderDetailModel5);
                    eVar2.k0(orderDetailModel5, str);
                    String price = orderDetailModel5.getPrice();
                    if (!zAreEqual2 || !orderDetailModel5.getIsMobileOrder() || orderDetailModel5.getStatus() != OrderStatus.SUCCESS) {
                        eVar2._emptyViewState.setValue((Object) null);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        eVar = this.r;
                        String str8 = this.s;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            th.toString();
                            if (th instanceof CustomError) {
                                customError = (CustomError) th;
                            } else {
                                customError = null;
                            }
                            if (customError instanceof SessionExpiredError) {
                            }
                            if (eVar.fulfillmentUseCaseManager.getProfileSessionUseCase().a() != null) {
                                profileSessionUseCase = eVar.fulfillmentUseCaseManager.getProfileSessionUseCase();
                                this.q = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.j = obj2;
                                this.k = eVar;
                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                this.m = customError;
                                this.n = 0;
                                this.p = 3;
                                if (profileSessionUseCase.b(this) != coroutine_suspended) {
                                    customError2 = customError;
                                    customError = customError2;
                                    if (((Boolean) eVar.maintenanceUseCase.isFulfillmentMaintenance().getValue()).booleanValue()) {
                                        eVar._emptyViewState.setValue(EmptyStatus.SystemError);
                                        eVar.crashHelper.recordHandledException(new Exception("error : " + customError.getLocalizedMessage() + " \n Session expired but also on maintenance"));
                                    } else {
                                        eVar._error.setValue(customError);
                                    }
                                }
                            } else if (((Boolean) eVar.maintenanceUseCase.isFulfillmentMaintenance().getValue()).booleanValue()) {
                                eVar._emptyViewState.setValue(EmptyStatus.SystemError);
                                eVar.crashHelper.recordHandledException(new Exception("error : " + customError.getLocalizedMessage() + " \n Session expired but also on maintenance"));
                            } else {
                                eVar._error.setValue(customError);
                            }
                            if (eVar._emptyViewState.getValue() == EmptyStatus.SystemError) {
                                f.j(f.a, eVar.analyticsTracker, null, null, null, 14, null);
                            }
                        }
                        this.r._loadingState.setValue(LoadingState.Completed.INSTANCE);
                        if (Intrinsics.areEqual(this.s, sl.a.b.b.getName())) {
                            this.r.analyticsTracker.trackPage("mobileorder/myfoodorder/transactionhistory");
                        } else {
                            e eVar7 = this.r;
                            OrderDetailModel orderDetailModel6 = (OrderDetailModel) eVar7._orderDetailModel.getValue();
                            OrderDetailModel orderDetailModel7 = (OrderDetailModel) this.r.d0().getValue();
                            eVar7.j0(orderDetailModel6, orderDetailModel7 != null ? orderDetailModel7.getStoreCode() : null);
                        }
                        return Unit.INSTANCE;
                    }
                    kn0.g gVar = eVar2._routeToPaymentSuccessEvent;
                    com.disney.hkdlfulfillment.view.order.detail.d.Companion.PaymentSuccessRoute paymentSuccessRoute = new com.disney.hkdlfulfillment.view.order.detail.d.Companion.PaymentSuccessRoute(ViewKt.localize(eVar2.applicationContext, "page_detail.label.hkd.text") + price, orderDetailModel5.getReferenceNo());
                    this.q = SpillingKt.nullOutSpilledVariable(p0Var2);
                    this.j = eVar2;
                    this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.l = SpillingKt.nullOutSpilledVariable(price);
                    this.m = SpillingKt.nullOutSpilledVariable(orderDetailModel5);
                    this.n = i;
                    this.o = zAreEqual2;
                    this.p = 2;
                    if (gVar.o(paymentSuccessRoute, this) != coroutine_suspended) {
                        eVar3 = eVar2;
                        eVar2 = eVar3;
                        eVar2._emptyViewState.setValue((Object) null);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        eVar = this.r;
                        String str9 = this.s;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            th.toString();
                            if (th instanceof CustomError) {
                                customError = (CustomError) th;
                            } else {
                                customError = null;
                            }
                            if (customError instanceof SessionExpiredError) {
                            }
                            if (eVar.fulfillmentUseCaseManager.getProfileSessionUseCase().a() != null) {
                                profileSessionUseCase = eVar.fulfillmentUseCaseManager.getProfileSessionUseCase();
                                this.q = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.j = obj2;
                                this.k = eVar;
                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                this.m = customError;
                                this.n = 0;
                                this.p = 3;
                                if (profileSessionUseCase.b(this) != coroutine_suspended) {
                                    customError2 = customError;
                                    customError = customError2;
                                    if (((Boolean) eVar.maintenanceUseCase.isFulfillmentMaintenance().getValue()).booleanValue()) {
                                        eVar._emptyViewState.setValue(EmptyStatus.SystemError);
                                        eVar.crashHelper.recordHandledException(new Exception("error : " + customError.getLocalizedMessage() + " \n Session expired but also on maintenance"));
                                    } else {
                                        eVar._error.setValue(customError);
                                    }
                                }
                            } else if (((Boolean) eVar.maintenanceUseCase.isFulfillmentMaintenance().getValue()).booleanValue()) {
                                eVar._emptyViewState.setValue(EmptyStatus.SystemError);
                                eVar.crashHelper.recordHandledException(new Exception("error : " + customError.getLocalizedMessage() + " \n Session expired but also on maintenance"));
                            } else {
                                eVar._error.setValue(customError);
                            }
                            if (eVar._emptyViewState.getValue() == EmptyStatus.SystemError) {
                                f.j(f.a, eVar.analyticsTracker, null, null, null, 14, null);
                            }
                        }
                        this.r._loadingState.setValue(LoadingState.Completed.INSTANCE);
                        if (Intrinsics.areEqual(this.s, sl.a.b.b.getName())) {
                            this.r.analyticsTracker.trackPage("mobileorder/myfoodorder/transactionhistory");
                        } else {
                            e eVar8 = this.r;
                            OrderDetailModel orderDetailModel8 = (OrderDetailModel) eVar8._orderDetailModel.getValue();
                            OrderDetailModel orderDetailModel9 = (OrderDetailModel) this.r.d0().getValue();
                            eVar8.j0(orderDetailModel8, orderDetailModel9 != null ? orderDetailModel9.getStoreCode() : null);
                        }
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                return coroutine_suspended;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(l0 l0Var, e eVar, String str, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.k = l0Var;
            this.l = eVar;
            this.m = str;
            this.n = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.k, this.l, this.m, this.n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0Var = this.k;
                a aVar = new a(this.l, this.m, this.n, null);
                this.j = 1;
                if (kotlinx.coroutines.i.g(l0Var, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailViewModel$onClickBack$1", f = "OrderHistoryDetailViewModel.kt", i = {}, l = {288, 292, 297}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ e l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, e eVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.k = str;
            this.l = eVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.k, this.l, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
        
            if (r6.o(r1, r5) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
        
            if (r6.o(r1, r5) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
        
            if (r6.o(r1, r5) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.k;
                if (Intrinsics.areEqual(str, sl.a.C0160a.b.getName())) {
                    kn0.g gVar = this.l._finishOrderHistoryEvent;
                    Unit unit = Unit.INSTANCE;
                    this.j = 1;
                } else if (Intrinsics.areEqual(str, sl.a.c.b.getName())) {
                    kn0.g gVar2 = this.l._normalBackEvent;
                    Unit unit2 = Unit.INSTANCE;
                    this.j = 2;
                } else {
                    kn0.g gVar3 = this.l._finishOrderHistoryEvent;
                    Unit unit3 = Unit.INSTANCE;
                    this.j = 3;
                }
            } else {
                if (i != 1 && i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailViewModel$onClickGoToPageAction$1", f = "OrderHistoryDetailViewModel.kt", i = {0, 0, 0, 0}, l = {313}, m = "invokeSuspend", n = {"order", "uri", "transactionId", "updatedUri"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C0110e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object j;
        Object k;
        Object l;
        Object m;
        int n;

        C0110e(Continuation<? super C0110e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new C0110e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.n;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrderDetailModel orderDetailModel = (OrderDetailModel) e.this._orderDetailModel.getValue();
                GoToPageSectionDisplayModel goToPageSectionDisplayModel = (GoToPageSectionDisplayModel) e.this._goToPageButtonDisplayModel.getValue();
                String buttonUrl = goToPageSectionDisplayModel != null ? goToPageSectionDisplayModel.getButtonUrl() : null;
                if (orderDetailModel != null && buttonUrl != null) {
                    String referenceNo = orderDetailModel.getReferenceNo();
                    if (StringsKt.isBlank(referenceNo)) {
                        return Unit.INSTANCE;
                    }
                    String strReplace$default = StringsKt.replace$default(buttonUrl, "{{transactionId}}", referenceNo, false, 4, (Object) null);
                    kn0.g gVar = e.this._goToPageEvent;
                    this.j = SpillingKt.nullOutSpilledVariable(orderDetailModel);
                    this.k = SpillingKt.nullOutSpilledVariable(buttonUrl);
                    this.l = SpillingKt.nullOutSpilledVariable(referenceNo);
                    this.m = SpillingKt.nullOutSpilledVariable(strReplace$default);
                    this.n = 1;
                    if (gVar.o(strReplace$default, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(e.class), new Function1() { // from class: tl.f
            public final Object invoke(Object obj) {
                return com.disney.hkdlfulfillment.view.order.detail.e.F((t5.a) obj);
            }
        });
        C = cVar.b();
    }

    public e(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, g gVar, MaintenanceUseCase maintenanceUseCase, AnalyticsTracker analyticsTracker, n nVar, m mVar) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(gVar, "fulfillmentUseCaseManager");
        Intrinsics.checkNotNullParameter(maintenanceUseCase, "maintenanceUseCase");
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        this.applicationContext = context;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.fulfillmentUseCaseManager = gVar;
        this.maintenanceUseCase = maintenanceUseCase;
        this.analyticsTracker = analyticsTracker;
        this.crashHelper = nVar;
        this.facilityRepository = mVar;
        d0<EmptyStatus> d0VarA = s0.a((Object) null);
        this._emptyViewState = d0VarA;
        this.emptyViewState = d0VarA;
        d0<OrderDetailModel> d0VarA2 = s0.a((Object) null);
        this._orderDetailModel = d0VarA2;
        this.orderDetailModel = d0VarA2;
        d0<LoadingState> d0VarA3 = s0.a(LoadingState.Completed.INSTANCE);
        this._loadingState = d0VarA3;
        this.loadingState = d0VarA3;
        d0<CustomError> d0VarA4 = s0.a((Object) null);
        this._error = d0VarA4;
        this.error = d0VarA4;
        d0<GoToPageSectionDisplayModel> d0VarA5 = s0.a((Object) null);
        this._goToPageButtonDisplayModel = d0VarA5;
        this.goToPageButtonDisplayModel = k.c(d0VarA5);
        this._normalBackEvent = j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._finishOrderHistoryEvent = j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToPaymentSuccessEvent = j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        kn0.g<String> gVarB = j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._goToPageEvent = gVarB;
        this.goToPageEvent = k.W(gVarB);
        Boolean bool = Boolean.FALSE;
        d0<Boolean> d0VarA6 = s0.a(bool);
        this._showProjectRalphView = d0VarA6;
        this.showProjectRalphView = d0VarA6;
        d0<Boolean> d0VarA7 = s0.a(bool);
        this._showAmountCalColumnView = d0VarA7;
        this.showAmountCalColumnView = d0VarA7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e F(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        Object objA = aVar.a(u1.a.e);
        if (objA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        po.b bVar = (Application) objA;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        po.a aVarS = bVar.s();
        Object applicationContext = bVar.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlfulfillment.constants.HKDLFulfillmentComponentProvider");
        bl.b bVarC = ((bl.c) applicationContext).c();
        Object applicationContext2 = bVar.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        Context applicationContext3 = bVar.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
        HKDLCommonResourceManager commonResourceManager = bVarC.getCommonResourceManager();
        g gVarA = bVarC.a();
        MaintenanceUseCase maintenanceUseCase = ((HKDLCoreComponentProvider) applicationContext2).getHKDLCoreComponent().manager().getMaintenanceUseCase();
        AnalyticsTracker analyticsTracker = new AnalyticsTracker(aVarS.c());
        n nVarA = aVarS.a();
        Intrinsics.checkNotNullExpressionValue(nVarA, "getCrashHelper(...)");
        return new e(applicationContext3, commonResourceManager, gVarA, maintenanceUseCase, analyticsTracker, nVarA, bVarC.getFacilityRepository());
    }

    public static /* synthetic */ void c0(e eVar, String str, String str2, l0 l0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            l0Var = g1.b();
        }
        eVar.b0(str, str2, l0Var);
    }

    public final StateFlow<CustomError> W() {
        return this.error;
    }

    public final i<Unit> X() {
        return k.W(this._finishOrderHistoryEvent);
    }

    public final StateFlow<GoToPageSectionDisplayModel> Y() {
        return this.goToPageButtonDisplayModel;
    }

    public final i<String> Z() {
        return this.goToPageEvent;
    }

    public final i<Unit> a0() {
        return k.W(this._normalBackEvent);
    }

    public final void b0(String orderId, String entryPoint, l0 dispatcher) {
        Intrinsics.checkNotNullParameter(orderId, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(entryPoint, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new c(dispatcher, this, entryPoint, orderId, null), 3, (Object) null);
    }

    public final void consumeError() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new b(null), 3, (Object) null);
    }

    public final StateFlow<OrderDetailModel> d0() {
        return this.orderDetailModel;
    }

    public final i<com.disney.hkdlfulfillment.view.order.detail.d.Companion.PaymentSuccessRoute> e0() {
        return k.W(this._routeToPaymentSuccessEvent);
    }

    public final StateFlow<Boolean> f0() {
        return this.showAmountCalColumnView;
    }

    public final StateFlow<Boolean> g0() {
        return this.showProjectRalphView;
    }

    public final StateFlow<EmptyStatus> getEmptyViewState() {
        return this.emptyViewState;
    }

    public final StateFlow<LoadingState> getLoadingState() {
        return this.loadingState;
    }

    public final void h0(String entryPoint) {
        Intrinsics.checkNotNullParameter(entryPoint, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new d(entryPoint, this, null), 3, (Object) null);
    }

    public final void i0() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C0110e(null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void j0(OrderDetailModel orderDetailModel, String storeCode) throws NoWhenBranchMatchedException {
        f.a.g(this.analyticsTracker, orderDetailModel, storeCode, this.fulfillmentUseCaseManager.getUiConfigUseCase().getUiConfig(), this.commonResourceManager.getFeatureConfig().getDecimalPlace());
    }

    public final void k0(OrderDetailModel orderDetailModel, String entryPoint) {
        Intrinsics.checkNotNullParameter(orderDetailModel, "orderDetailModel");
        Intrinsics.checkNotNullParameter(entryPoint, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        String strLocalize = ViewKt.localize(this.applicationContext, "submitted.link.go_to.text");
        boolean zAreEqual = Intrinsics.areEqual("submitted.link.go_to.text", strLocalize);
        String strLocalize2 = ViewKt.localize(this.applicationContext, "submitted.link.mobile_go_to.url");
        boolean zAreEqual2 = Intrinsics.areEqual("submitted.link.mobile_go_to.url", strLocalize2);
        if (zAreEqual || zAreEqual2 || !Intrinsics.areEqual(entryPoint, sl.a.c.b.getName()) || orderDetailModel.getStatus() != OrderStatus.SUCCESS) {
            this._goToPageButtonDisplayModel.setValue((Object) null);
        } else {
            this._goToPageButtonDisplayModel.setValue(new GoToPageSectionDisplayModel(strLocalize, strLocalize2, bl.a.GENERAL_CON_ORDER_STATUS_BTN_VIEW.getValue()));
        }
    }

    public final void l0(OrderDetailModel orderDetailModel) {
        Intrinsics.checkNotNullParameter(orderDetailModel, "orderDetailModel");
        OrderProduct orderProduct = (OrderProduct) CollectionsKt.firstOrNull(orderDetailModel.m());
        boolean z = orderProduct != null && orderProduct.getIsProjectRalph();
        this._showProjectRalphView.setValue(Boolean.valueOf(z));
        this._showAmountCalColumnView.setValue(Boolean.valueOf((z && Intrinsics.areEqual(StringsKt.toDoubleOrNull(orderDetailModel.getPrice()), 0.0d)) ? false : true));
    }
}
