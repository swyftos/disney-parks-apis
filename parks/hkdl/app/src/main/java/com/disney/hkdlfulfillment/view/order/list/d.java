package com.disney.hkdlfulfillment.view.order.list;

import android.app.Application;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r1;
import androidx.lifecycle.s0;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.CommonResourceStatus;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import com.disney.hkdlfulfillment.data.model.OrderListResponse;
import com.disney.hkdlfulfillment.data.model.OrderStatus;
import com.disney.hkdluilib.view.imagecard.ImageCardDisplayModel;
import com.disney.hkdluilib.view.imagecard.ImageCardListDisplayModel;
import dl.OrderList;
import hl.g;
import il.s;
import il.w;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import kn0.j;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.k;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 V2\u00020\u0001:\u0001\"B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u001f2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0010¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0010028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R#\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0010068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00104R\u001f\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<068\u0006¢\u0006\f\n\u0004\b?\u00108\u001a\u0004\b@\u0010:R \u0010E\u001a\b\u0012\u0004\u0012\u00020\u001f028BX\u0082\u0004¢\u0006\f\n\u0004\bB\u00104\u001a\u0004\bC\u0010DR\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001f068\u0006¢\u0006\f\n\u0004\bF\u00108\u001a\u0004\bG\u0010:R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001f028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u00104R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001f068\u0006¢\u0006\f\n\u0004\bK\u00108\u001a\u0004\bL\u0010:R\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0019\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0R8F¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006W"}, d2 = {"Lcom/disney/hkdlfulfillment/view/order/list/d;", "Landroidx/lifecycle/r1;", "Lcom/disney/hkdlcore/di/interfaces/HKDLCoreComponentProvider;", "coreComponent", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lhl/g;", "commerceResourceManager", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "maintenanceUseCase", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", "Lqm/n;", "crashHelper", "<init>", "(Lcom/disney/hkdlcore/di/interfaces/HKDLCoreComponentProvider;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lhl/g;Lcom/disney/hkdlcore/domain/MaintenanceUseCase;Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lqm/n;)V", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/OrderListResponse;", "orderListResponse", "Ldl/g;", "Q", "(Ljava/util/List;)Ljava/util/List;", C4Constants.LogDomain.DEFAULT, "T", "()V", "Landroidx/lifecycle/e0;", "viewLifecycleOwner", "fetchIfReady", "(Landroidx/lifecycle/e0;)V", C4Constants.LogDomain.DEFAULT, "storeCodes", C4Constants.LogDomain.DEFAULT, "V", "(Ljava/util/List;)Z", "a", "Lcom/disney/hkdlcore/di/interfaces/HKDLCoreComponentProvider;", "b", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "getCommonResourceManager", "()Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "c", "Lhl/g;", "d", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "e", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "getAnalyticsTracker", "()Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "f", "Lqm/n;", "Lln0/d0;", "g", "Lln0/d0;", "_orderList", "Lkotlinx/coroutines/flow/StateFlow;", "h", "Lkotlinx/coroutines/flow/StateFlow;", "S", "()Lkotlinx/coroutines/flow/StateFlow;", "orderList", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "i", "_emptyViewState", "j", "getEmptyViewState", "emptyViewState", "k", "U", "()Lln0/d0;", "_didResourceReady", "l", "R", "didResourceReady", "m", "_isLoading", "n", "isLoading", "Lkn0/g;", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", "o", "Lkn0/g;", "_errorEvent", "Lln0/i;", "getErrorEvent", "()Lln0/i;", "errorEvent", "p", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOrderHistoryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderHistoryViewModel.kt\ncom/disney/hkdlfulfillment/view/order/list/OrderHistoryViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,261:1\n1573#2:262\n1604#2,3:263\n1573#2:266\n1604#2,4:267\n1607#2:271\n32#3:272\n69#3,2:273\n*S KotlinDebug\n*F\n+ 1 OrderHistoryViewModel.kt\ncom/disney/hkdlfulfillment/view/order/list/OrderHistoryViewModel\n*L\n226#1:262\n226#1:263,3\n239#1:266\n239#1:267,4\n226#1:271\n55#1:272\n56#1:273,2\n*E\n"})
public final class d extends r1 {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int q = 8;
    private static final u1.c r;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final HKDLCoreComponentProvider coreComponent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HKDLCommonResourceManager commonResourceManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final g commerceResourceManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MaintenanceUseCase maintenanceUseCase;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AnalyticsTracker analyticsTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final n crashHelper;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final d0<List<OrderList>> _orderList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final StateFlow<List<OrderList>> orderList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final d0<EmptyStatus> _emptyViewState;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final StateFlow<EmptyStatus> emptyViewState;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final d0<Boolean> _didResourceReady;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final StateFlow<Boolean> didResourceReady;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final d0<Boolean> _isLoading;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final StateFlow<Boolean> isLoading;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final kn0.g<CustomError> _errorEvent;

    /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.list.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/hkdlfulfillment/view/order/list/d$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "a", "()Landroidx/lifecycle/u1$c;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c a() {
            return d.r;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryViewModel$fetchIfReady$1", f = "OrderHistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ e0 l;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryViewModel$fetchIfReady$1$1$1", f = "OrderHistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int j;
            final /* synthetic */ d k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.k = dVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.k.U().setValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e0 e0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.l = e0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(d dVar, CommonResourceStatus commonResourceStatus) {
            if (commonResourceStatus != CommonResourceStatus.loading) {
                i.d(s1.a(dVar), (CoroutineContext) null, (r0) null, new a(dVar, null), 3, (Object) null);
            } else {
                dVar._isLoading.setValue(Boolean.TRUE);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new b(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            m0 m0VarE = q1.e(d.this.coreComponent.getHKDLCoreComponent().manager().getCommonResource().isResourceUpdated());
            e0 e0Var = this.l;
            final d dVar = d.this;
            m0VarE.observe(e0Var, new C0119d(new Function1() { // from class: com.disney.hkdlfulfillment.view.order.list.e
                public final Object invoke(Object obj2) {
                    return d.b.c(dVar, (CommonResourceStatus) obj2);
                }
            }));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryViewModel$getOrderList$1", f = "OrderHistoryViewModel.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryViewModel$getOrderList$1$1", f = "OrderHistoryViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {129, 154, 164}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "config", "productType", "productSubType", "salesChannel", "$i$a$-runCatching-OrderHistoryViewModel$getOrderList$1$1$1", "$this$withContext", "exception", "$i$a$-onFailure-OrderHistoryViewModel$getOrderList$1$1$2", "$this$withContext", "exception", "$i$a$-onFailure-OrderHistoryViewModel$getOrderList$1$1$2"}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$3", "I$0", "L$0", "L$2", "I$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            Object j;
            Object k;
            Object l;
            Object m;
            Object n;
            Object o;
            int p;
            int q;
            private /* synthetic */ Object r;
            final /* synthetic */ d s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.s = dVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.s, continuation);
                aVar.r = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:72:0x02c6  */
            /* JADX WARN: Code duplicated, block: B:73:0x02e1  */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x02ae, code lost:
            
                if (r0.b(r22) == r7) goto L75;
             */
            /* JADX WARN: Code restructure failed: missing block: B:74:0x0303, code lost:
            
                if (r2.o(r1, r22) == r7) goto L75;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object obj2;
                Object obj3;
                d dVar;
                Throwable th;
                int i;
                d dVar2;
                Object objA;
                EmptyStatus emptyStatus;
                EmptyStatus emptyStatus2;
                p0 p0Var = (p0) this.r;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.q;
                try {
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.s._isLoading.setValue(Boxing.boxBoolean(true));
                        dVar2 = this.s;
                        Result.Companion companion = Result.Companion;
                        OnePlatformUiConfig uiConfig = dVar2.commerceResourceManager.getUiConfigUseCase().getUiConfig();
                        if (uiConfig == null) {
                            dVar2._orderList.setValue(CollectionsKt.emptyList());
                            dVar2._isLoading.setValue(Boxing.boxBoolean(false));
                            d0 d0Var = dVar2._emptyViewState;
                            if (((List) dVar2._orderList.getValue()).isEmpty()) {
                                emptyStatus = EmptyStatus.OrderHistoryListEmpty;
                                emptyStatus.setAction2(null);
                            } else {
                                emptyStatus = null;
                            }
                            d0Var.setValue(emptyStatus);
                            return Unit.INSTANCE;
                        }
                        String strJoinToString$default = !uiConfig.getOrders().getProductType().isEmpty() ? CollectionsKt.joinToString$default(uiConfig.getOrders().getProductType(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null;
                        String strJoinToString$default2 = !uiConfig.getOrders().getProductSubType().isEmpty() ? CollectionsKt.joinToString$default(uiConfig.getOrders().getProductSubType(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null;
                        String strJoinToString$default3 = !uiConfig.getOrders().getSalesChannel().isEmpty() ? CollectionsKt.joinToString$default(uiConfig.getOrders().getSalesChannel(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null;
                        s orderListUseCase = dVar2.commerceResourceManager.getOrderListUseCase();
                        int daysSinceCreation = uiConfig.getOrders().getDaysSinceCreation();
                        this.r = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.j = dVar2;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.l = SpillingKt.nullOutSpilledVariable(uiConfig);
                        this.m = SpillingKt.nullOutSpilledVariable(strJoinToString$default);
                        this.n = SpillingKt.nullOutSpilledVariable(strJoinToString$default2);
                        this.o = SpillingKt.nullOutSpilledVariable(strJoinToString$default3);
                        this.p = 0;
                        this.q = 1;
                        objA = orderListUseCase.a(strJoinToString$default, strJoinToString$default2, strJoinToString$default3, daysSinceCreation, this);
                        if (objA == coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    if (i2 == 1) {
                        d dVar3 = (d) this.j;
                        ResultKt.throwOnFailure(obj);
                        dVar2 = dVar3;
                        objA = obj;
                    } else if (i2 == 2) {
                        i = this.p;
                        th = (Throwable) this.l;
                        dVar = (d) this.k;
                        obj3 = this.j;
                        ResultKt.throwOnFailure(obj);
                        if (((Boolean) dVar.maintenanceUseCase.isFulfillmentMaintenance().getValue()).booleanValue()) {
                            d0 d0Var2 = dVar._emptyViewState;
                            EmptyStatus emptyStatus3 = EmptyStatus.SystemError;
                            emptyStatus3.setAction2(null);
                            d0Var2.setValue(emptyStatus3);
                            dVar.crashHelper.recordHandledException(new Exception("Session expired but also on maintenance"));
                        } else {
                            kn0.g gVar = dVar._errorEvent;
                            this.r = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.j = obj3;
                            this.k = SpillingKt.nullOutSpilledVariable(th);
                            this.l = null;
                            this.m = null;
                            this.n = null;
                            this.o = null;
                            this.p = i;
                            this.q = 3;
                        }
                    } else {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.s._isLoading.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                    dVar2._orderList.setValue(dVar2.Q((List) objA));
                    d0 d0Var3 = dVar2._emptyViewState;
                    if (((List) dVar2._orderList.getValue()).isEmpty()) {
                        emptyStatus2 = EmptyStatus.OrderHistoryListEmpty;
                        emptyStatus2.setAction2(null);
                    } else {
                        emptyStatus2 = null;
                    }
                    d0Var3.setValue(emptyStatus2);
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                obj3 = obj2;
                dVar = this.s;
                th = Result.exceptionOrNull-impl(obj3);
                if (th != null) {
                    th.printStackTrace();
                    Objects.toString(Unit.INSTANCE);
                    dVar._orderList.setValue(CollectionsKt.emptyList());
                    if ((th instanceof SessionExpiredError) || (th instanceof A2SAccessTokenNotFoundError)) {
                        if (dVar.commerceResourceManager.getProfileSessionUseCase().a() != null) {
                            w profileSessionUseCase = dVar.commerceResourceManager.getProfileSessionUseCase();
                            this.r = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.j = obj3;
                            this.k = dVar;
                            this.l = th;
                            this.m = null;
                            this.n = null;
                            this.o = null;
                            this.p = 0;
                            this.q = 2;
                        }
                        i = 0;
                        if (((Boolean) dVar.maintenanceUseCase.isFulfillmentMaintenance().getValue()).booleanValue()) {
                            d0 d0Var4 = dVar._emptyViewState;
                            EmptyStatus emptyStatus4 = EmptyStatus.SystemError;
                            emptyStatus4.setAction2(null);
                            d0Var4.setValue(emptyStatus4);
                            dVar.crashHelper.recordHandledException(new Exception("Session expired but also on maintenance"));
                        } else {
                            kn0.g gVar2 = dVar._errorEvent;
                            this.r = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.j = obj3;
                            this.k = SpillingKt.nullOutSpilledVariable(th);
                            this.l = null;
                            this.m = null;
                            this.n = null;
                            this.o = null;
                            this.p = i;
                            this.q = 3;
                        }
                    } else if (th instanceof GenericError) {
                        GenericError genericError = (GenericError) th;
                        if (genericError.getErrorResponse() == null || genericError.getErrorResponse() == null) {
                            d0 d0Var5 = dVar._emptyViewState;
                            EmptyStatus emptyStatus5 = EmptyStatus.SystemError;
                            emptyStatus5.setAction2(null);
                            d0Var5.setValue(emptyStatus5);
                        } else {
                            HKDLCoreApiErrorHelper hKDLCoreApiErrorHelper = HKDLCoreApiErrorHelper.INSTANCE;
                            AkamaiUDSErrorResponse<?> errorResponse = genericError.getErrorResponse();
                            Intrinsics.checkNotNull(errorResponse, "null cannot be cast to non-null type com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse<*>");
                            Pair<String, String> errorTitleResAndDescriptionRes = hKDLCoreApiErrorHelper.getErrorTitleResAndDescriptionRes(errorResponse, "order_listing");
                            String str = (String) errorTitleResAndDescriptionRes.component1();
                            String str2 = (String) errorTitleResAndDescriptionRes.component2();
                            d0 d0Var6 = dVar._emptyViewState;
                            EmptyStatus emptyStatus6 = EmptyStatus.SystemError;
                            emptyStatus6.setTitle(str);
                            emptyStatus6.setContent(str2);
                            emptyStatus6.setAction2(null);
                            d0Var6.setValue(emptyStatus6);
                        }
                        dVar.crashHelper.recordHandledException(new Exception(th));
                    } else {
                        d0 d0Var7 = dVar._emptyViewState;
                        EmptyStatus emptyStatus7 = EmptyStatus.SystemError;
                        emptyStatus7.setAction2(null);
                        d0Var7.setValue(emptyStatus7);
                        dVar.crashHelper.recordHandledException(new Exception("unexpected error : " + th.getLocalizedMessage()));
                    }
                }
                this.s._isLoading.setValue(Boxing.boxBoolean(false));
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
            return d.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                a aVar = new a(d.this, null);
                this.j = 1;
                if (i.g(l0VarB, aVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.list.d$d, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    static final class C0119d implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 a;

        C0119d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.a = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(d.class), new Function1() { // from class: ul.j
            public final Object invoke(Object obj) {
                return com.disney.hkdlfulfillment.view.order.list.d.F((t5.a) obj);
            }
        });
        r = cVar.b();
    }

    @Inject
    public d(HKDLCoreComponentProvider hKDLCoreComponentProvider, HKDLCommonResourceManager hKDLCommonResourceManager, g gVar, MaintenanceUseCase maintenanceUseCase, AnalyticsTracker analyticsTracker, n nVar) {
        Intrinsics.checkNotNullParameter(hKDLCoreComponentProvider, "coreComponent");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(gVar, "commerceResourceManager");
        Intrinsics.checkNotNullParameter(maintenanceUseCase, "maintenanceUseCase");
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.coreComponent = hKDLCoreComponentProvider;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.commerceResourceManager = gVar;
        this.maintenanceUseCase = maintenanceUseCase;
        this.analyticsTracker = analyticsTracker;
        this.crashHelper = nVar;
        d0<List<OrderList>> d0VarA = ln0.s0.a(CollectionsKt.emptyList());
        this._orderList = d0VarA;
        this.orderList = d0VarA;
        d0<EmptyStatus> d0VarA2 = ln0.s0.a((Object) null);
        this._emptyViewState = d0VarA2;
        this.emptyViewState = d0VarA2;
        Boolean bool = Boolean.FALSE;
        this._didResourceReady = ln0.s0.a(bool);
        this.didResourceReady = U();
        d0<Boolean> d0VarA3 = ln0.s0.a(bool);
        this._isLoading = d0VarA3;
        this.isLoading = d0VarA3;
        this._errorEvent = j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d F(t5.a aVar) {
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
        Object applicationContext3 = bVar.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext3, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        HKDLCommonResourceManager commonResourceManager = bVarC.getCommonResourceManager();
        g gVarA = bVarC.a();
        MaintenanceUseCase maintenanceUseCase = ((HKDLCoreComponentProvider) applicationContext3).getHKDLCoreComponent().manager().getMaintenanceUseCase();
        AnalyticsTracker analyticsTracker = new AnalyticsTracker(aVarS.c());
        n nVarA = aVarS.a();
        Intrinsics.checkNotNullExpressionValue(nVarA, "getCrashHelper(...)");
        return new d((HKDLCoreComponentProvider) applicationContext2, commonResourceManager, gVarA, maintenanceUseCase, analyticsTracker, nVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<OrderList> Q(List<OrderListResponse> orderListResponse) {
        List<OrderListResponse> list = orderListResponse;
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrderListResponse orderListResponse2 = (OrderListResponse) next;
            String orderId = orderListResponse2.getOrderId();
            Date createdDatetime = orderListResponse2.getCreatedDatetime();
            double price = orderListResponse2.getPrice();
            int itemCount = orderListResponse2.getItemCount();
            OrderStatus status = orderListResponse2.getStatus();
            String strD = kl.g.d(bl.a.GENERAL_CON_ORDER_LIST_CON_ORDER_ITEM_NUM_OF_ITEM_CON_IMAGES, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i2))));
            List<String> listH = orderListResponse2.h();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listH, i));
            Iterator it2 = listH.iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) next2;
                arrayList2.add(new ImageCardDisplayModel((String) null, kl.g.d(bl.a.GENERAL_CON_ORDER_LIST_CON_ORDER_ITEM_NUM_OF_ITEM_CON_IMAGES_IMG_NUM_OF_IMAGE, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of image}", String.valueOf(i4))})), (Drawable) null, str, 0, 0, 53, (DefaultConstructorMarker) null));
                it2 = it2;
                i4 = i5;
                it = it;
            }
            arrayList.add(new OrderList(orderId, createdDatetime, price, itemCount, status, new ImageCardListDisplayModel((String) null, strD, 0, 0, arrayList2, 13, (DefaultConstructorMarker) null), orderListResponse2.getSalesChannel(), orderListResponse2.d()));
            i2 = i3;
            i = 10;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d0<Boolean> U() {
        return this._didResourceReady;
    }

    public final StateFlow<Boolean> R() {
        return this.didResourceReady;
    }

    public final StateFlow<List<OrderList>> S() {
        return this.orderList;
    }

    public final void T() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
    }

    public final boolean V(List<String> storeCodes) {
        return this.commerceResourceManager.getOrderDetailUseCase().t(storeCodes);
    }

    public final void fetchIfReady(e0 viewLifecycleOwner) {
        Intrinsics.checkNotNullParameter(viewLifecycleOwner, "viewLifecycleOwner");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new b(viewLifecycleOwner, null), 3, (Object) null);
    }

    public final AnalyticsTracker getAnalyticsTracker() {
        return this.analyticsTracker;
    }

    public final HKDLCommonResourceManager getCommonResourceManager() {
        return this.commonResourceManager;
    }

    public final StateFlow<EmptyStatus> getEmptyViewState() {
        return this.emptyViewState;
    }

    public final ln0.i<CustomError> getErrorEvent() {
        return k.W(this._errorEvent);
    }

    public final StateFlow<Boolean> isLoading() {
        return this.isLoading;
    }
}
