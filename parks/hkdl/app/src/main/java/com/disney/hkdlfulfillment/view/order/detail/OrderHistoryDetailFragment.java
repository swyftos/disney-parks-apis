package com.disney.hkdlfulfillment.view.order.detail;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.o0;
import androidx.activity.result.ActivityResult;
import androidx.activity.t0;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import androidx.lifecycle.z0;
import androidx.navigation.v1;
import androidx.navigation.z;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.databinding.EmptyViewBinding;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.LoadingXKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.bases.route.ErrorRoute;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.hkdluilib.view.labelcontent.LabelContentListView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import gl.f;
import java.util.Iterator;
import jl.GoToPageSectionDisplayModel;
import jl.OrderDetailModel;
import jl.OrderProduct;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.o;
import s1.v;
import tl.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u0005*\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\rR\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001c\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lgl/f;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "H2", "Landroid/view/LayoutInflater;", "layoutInflater", "C2", "(Landroid/view/LayoutInflater;)Lgl/f;", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/activity/result/ActivityResult;", "result", C4Constants.LogDomain.DEFAULT, "requestCode", "onIntentLauncherResult", "(Landroidx/activity/result/ActivityResult;I)V", "I2", "(Lgl/f;)V", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomainIfRequired", "()Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceTitle", "Lcom/disney/hkdlfulfillment/view/order/detail/e;", "a", "Lkotlin/Lazy;", "G2", "()Lcom/disney/hkdlfulfillment/view/order/detail/e;", "viewModel", "Lcom/disney/hkdlfulfillment/view/order/detail/d;", "b", "F2", "()Lcom/disney/hkdlfulfillment/view/order/detail/d;", "router", "Ltl/d;", "c", "Landroidx/navigation/z;", "E2", "()Ltl/d;", "args", "Ltl/j;", "d", "D2", "()Ltl/j;", "adapter", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nOrderHistoryDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n*L\n1#1,291:1\n42#2,3:292\n*S KotlinDebug\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment\n*L\n54#1:292,3\n*E\n"})
public final class OrderHistoryDetailFragment extends HKDLBaseFragment<f> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: tl.a
        public final Object invoke() {
            return OrderHistoryDetailFragment.K2(this.a);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy router = LazyKt.lazy(new Function0() { // from class: tl.b
        public final Object invoke() {
            return OrderHistoryDetailFragment.J2();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(tl.d.class), new c(this));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: tl.c
        public final Object invoke() {
            return OrderHistoryDetailFragment.B2();
        }
    });

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;

        /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0095a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int j;
            private /* synthetic */ Object k;
            final /* synthetic */ OrderHistoryDetailFragment l;

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0096a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryDetailFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$1$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @SourceDebugExtension({"SMAP\nOrderHistoryDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$observeFlow$1$1$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,291:1\n257#2,2:292\n*S KotlinDebug\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$observeFlow$1$1$1$1\n*L\n121#1:292,2\n*E\n"})
                static final class C0097a extends SuspendLambda implements Function2<EmptyStatus, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ Object k;
                    final /* synthetic */ OrderHistoryDetailFragment l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0097a(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super C0097a> continuation) {
                        super(2, continuation);
                        this.l = orderHistoryDetailFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void c(OrderHistoryDetailFragment orderHistoryDetailFragment, View view) {
                        com.disney.hkdlfulfillment.view.order.detail.e eVarG2 = orderHistoryDetailFragment.G2();
                        String strB = orderHistoryDetailFragment.E2().b();
                        Intrinsics.checkNotNullExpressionValue(strB, "getOrderId(...)");
                        String strA = orderHistoryDetailFragment.E2().a();
                        Intrinsics.checkNotNullExpressionValue(strA, "getEntryPoint(...)");
                        com.disney.hkdlfulfillment.view.order.detail.e.c0(eVarG2, strB, strA, null, 4, null);
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0097a c0097a = new C0097a(this.l, continuation);
                        c0097a.k = obj;
                        return c0097a;
                    }

                    public final Object invoke(EmptyStatus emptyStatus, Continuation<? super Unit> continuation) {
                        return create(emptyStatus, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                        EmptyStatus emptyStatus = (EmptyStatus) this.k;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        EmptyViewBinding emptyViewBindingBind = EmptyViewBinding.bind(this.l.getBinding().g);
                        Intrinsics.checkNotNullExpressionValue(emptyViewBindingBind, "bind(...)");
                        LinearLayout linearLayout = emptyViewBindingBind.viewContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "viewContainer");
                        linearLayout.setVisibility(emptyStatus != null ? 0 : 8);
                        if (emptyStatus == null) {
                            return Unit.INSTANCE;
                        }
                        final OrderHistoryDetailFragment orderHistoryDetailFragment = this.l;
                        ViewKt.set(emptyViewBindingBind, emptyStatus);
                        emptyViewBindingBind.btnAction.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlfulfillment.view.order.detail.a
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                OrderHistoryDetailFragment.a.C0095a.C0096a.C0097a.c(orderHistoryDetailFragment, view);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0096a(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super C0096a> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0096a(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<EmptyStatus> emptyViewState = this.k.G2().getEmptyViewState();
                        C0097a c0097a = new C0097a(this.k, null);
                        this.j = 1;
                        if (ln0.k.l(emptyViewState, c0097a, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$b */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$10", f = "OrderHistoryDetailFragment.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryDetailFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$b$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$10$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @SourceDebugExtension({"SMAP\nOrderHistoryDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$observeFlow$1$1$10$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,291:1\n257#2,2:292\n257#2,2:294\n*S KotlinDebug\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$observeFlow$1$1$10$1\n*L\n271#1:292,2\n272#1:294,2\n*E\n"})
                static final class C0098a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ boolean k;
                    final /* synthetic */ OrderHistoryDetailFragment l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0098a(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super C0098a> continuation) {
                        super(2, continuation);
                        this.l = orderHistoryDetailFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0098a c0098a = new C0098a(this.l, continuation);
                        c0098a.k = ((Boolean) obj).booleanValue();
                        return c0098a;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                    }

                    public final Object invokeSuspend(Object obj) {
                        boolean z = this.k;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        LinearLayout linearLayout = this.l.getBinding().p;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "itemPriceTitleContainer");
                        linearLayout.setVisibility(z ? 0 : 8);
                        View view = this.l.getBinding().o;
                        Intrinsics.checkNotNullExpressionValue(view, "itemPriceSeparator");
                        view.setVisibility(z ? 0 : 8);
                        if (z) {
                            this.l.getBinding().R.setText(ViewKt.localize((Fragment) this.l, "common.list_header.ticket.text"));
                            this.l.getBinding().S.setText(ViewKt.localize((Fragment) this.l, "common.list_header.price.text"));
                        }
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                        return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Boolean> stateFlowG0 = this.k.G2().g0();
                        C0098a c0098a = new C0098a(this.k, null);
                        this.j = 1;
                        if (ln0.k.l(stateFlowG0, c0098a, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$c */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$11", f = "OrderHistoryDetailFragment.kt", i = {}, l = {283}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryDetailFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$c$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$11$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @SourceDebugExtension({"SMAP\nOrderHistoryDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$observeFlow$1$1$11$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,291:1\n257#2,2:292\n257#2,2:294\n*S KotlinDebug\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$observeFlow$1$1$11$1\n*L\n284#1:292,2\n285#1:294,2\n*E\n"})
                static final class C0099a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ boolean k;
                    final /* synthetic */ OrderHistoryDetailFragment l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0099a(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super C0099a> continuation) {
                        super(2, continuation);
                        this.l = orderHistoryDetailFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0099a c0099a = new C0099a(this.l, continuation);
                        c0099a.k = ((Boolean) obj).booleanValue();
                        return c0099a;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                    }

                    public final Object invokeSuspend(Object obj) {
                        boolean z = this.k;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        View view = this.l.getBinding().d;
                        Intrinsics.checkNotNullExpressionValue(view, "amountCalColumnDivider");
                        view.setVisibility(z ? 0 : 8);
                        LabelContentListView labelContentListView = this.l.getBinding().c;
                        Intrinsics.checkNotNullExpressionValue(labelContentListView, "amountCalColumn");
                        labelContentListView.setVisibility(z ? 0 : 8);
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                        return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Boolean> stateFlowF0 = this.k.G2().f0();
                        C0099a c0099a = new C0099a(this.k, null);
                        this.j = 1;
                        if (ln0.k.l(stateFlowF0, c0099a, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$d */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$2", f = "OrderHistoryDetailFragment.kt", i = {0}, l = {133}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
            static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                private /* synthetic */ Object k;
                final /* synthetic */ OrderHistoryDetailFragment l;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$d$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljl/f;", "orderDetailModel", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Ljl/f;)V"}, k = 3, mv = {2, 2, 0})
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$2$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @Instrumented
                @SourceDebugExtension({"SMAP\nOrderHistoryDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$observeFlow$1$1$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,291:1\n1869#2,2:292\n*S KotlinDebug\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$observeFlow$1$1$2$1\n*L\n146#1:292,2\n*E\n"})
                static final class C0100a extends SuspendLambda implements Function2<OrderDetailModel, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ Object k;
                    final /* synthetic */ OrderHistoryDetailFragment l;
                    final /* synthetic */ p0 m;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0100a(OrderHistoryDetailFragment orderHistoryDetailFragment, p0 p0Var, Continuation<? super C0100a> continuation) {
                        super(2, continuation);
                        this.l = orderHistoryDetailFragment;
                        this.m = p0Var;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(OrderDetailModel orderDetailModel, Continuation<? super Unit> continuation) {
                        return create(orderDetailModel, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0100a c0100a = new C0100a(this.l, this.m, continuation);
                        c0100a.k = obj;
                        return c0100a;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    /* JADX WARN: Code duplicated, block: B:14:0x00a5 A[PHI: r0
  0x00a5: PHI (r0v21 sl.a) = (r0v10 sl.a), (r0v11 sl.a), (r0v12 sl.a) binds: [B:13:0x00a3, B:16:0x00b1, B:19:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
                    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                        sl.a aVar;
                        Object obj2;
                        OrderDetailModel orderDetailModel = (OrderDetailModel) this.k;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.l.D2().submit(orderDetailModel.m());
                        TextView textView = this.l.getBinding().O;
                        Iterator<T> it = orderDetailModel.m().iterator();
                        int quantity = 0;
                        while (it.hasNext()) {
                            quantity += ((OrderProduct) it.next()).getQuantity();
                        }
                        for (Pair pair : CollectionsKt.listOf(TuplesKt.to(textView, quantity + " " + ViewKt.localize((Fragment) this.l, "page_detail.label.item_label.text")))) {
                            Object objComponent1 = pair.component1();
                            Intrinsics.checkNotNullExpressionValue(objComponent1, "component1(...)");
                            ((TextView) objComponent1).setText((String) pair.component2());
                        }
                        String strA = this.l.E2().a();
                        sl.a aVar2 = sl.a.C0160a.b;
                        if (Intrinsics.areEqual(strA, aVar2.getName())) {
                            aVar = aVar2;
                        } else {
                            aVar2 = sl.a.c.b;
                            if (Intrinsics.areEqual(strA, aVar2.getName())) {
                                aVar = aVar2;
                            } else {
                                aVar2 = sl.a.b.b;
                                if (Intrinsics.areEqual(strA, aVar2.getName())) {
                                    aVar = aVar2;
                                } else {
                                    aVar = null;
                                }
                            }
                        }
                        if (aVar != null) {
                            OrderHistoryDetailFragment orderHistoryDetailFragment = this.l;
                            try {
                                Result.Companion companion = Result.Companion;
                                po.b application = orderHistoryDetailFragment.requireActivity().getApplication();
                                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
                                obj2 = Result.constructor-impl(new AnalyticsTracker(application.s().c()));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.Companion;
                                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                            }
                            kl.g.e(this.l.getBinding(), orderDetailModel, this.l.D2(), aVar, orderDetailModel.getIsMobileOrder(), MaintenanceDomain.FULFILLMENT, (AnalyticsTracker) (Result.isFailure-impl(obj2) ? null : obj2));
                        } else {
                            v1 v1VarA = androidx.navigation.fragment.c.a(this.l);
                            Boxing.boxBoolean(!(v1VarA instanceof v1) ? v1VarA.S() : NavigationController.popBackStack(v1VarA));
                        }
                        gl.b bVar = this.l.getBinding().e;
                        Intrinsics.checkNotNullExpressionValue(bVar, "bottomButtons");
                        dl.e.e(bVar, CollectionsKt.emptyList(), 0, false, 6, null);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.l = orderHistoryDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    d dVar = new d(this.l, continuation);
                    dVar.k = obj;
                    return dVar;
                }

                public final Object invokeSuspend(Object obj) {
                    p0 p0Var = (p0) this.k;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i iVarA = ln0.k.A(this.l.G2().d0());
                        C0100a c0100a = new C0100a(this.l, p0Var, null);
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.j = 1;
                        if (ln0.k.l(iVarA, c0100a, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$e */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$3", f = "OrderHistoryDetailFragment.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryDetailFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$e$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/views/loading/LoadingState;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$3$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0101a extends SuspendLambda implements Function2<LoadingState, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ Object k;
                    final /* synthetic */ OrderHistoryDetailFragment l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0101a(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super C0101a> continuation) {
                        super(2, continuation);
                        this.l = orderHistoryDetailFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0101a c0101a = new C0101a(this.l, continuation);
                        c0101a.k = obj;
                        return c0101a;
                    }

                    public final Object invoke(LoadingState loadingState, Continuation<? super Unit> continuation) {
                        return create(loadingState, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                        LoadingState loadingState = (LoadingState) this.k;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        LoadingXKt.setLoading(this.l, loadingState);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                e(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super e> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new e(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<LoadingState> loadingState = this.k.G2().getLoadingState();
                        C0101a c0101a = new C0101a(this.k, null);
                        this.j = 1;
                        if (ln0.k.l(loadingState, c0101a, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$f */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$4", f = "OrderHistoryDetailFragment.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryDetailFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$f$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$4$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0102a extends SuspendLambda implements Function2<CustomError, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ Object k;
                    final /* synthetic */ OrderHistoryDetailFragment l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0102a(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super C0102a> continuation) {
                        super(2, continuation);
                        this.l = orderHistoryDetailFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0102a c0102a = new C0102a(this.l, continuation);
                        c0102a.k = obj;
                        return c0102a;
                    }

                    public final Object invoke(CustomError customError, Continuation<? super Unit> continuation) {
                        return create(customError, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        CustomError customError = (CustomError) this.k;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.l.F2().route(androidx.navigation.fragment.c.a(this.l), new ErrorRoute(customError, this.l.requireActivity(), this.l, false, 8, null));
                        this.l.G2().consumeError();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                f(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super f> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new f(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i iVarA = ln0.k.A(this.k.G2().W());
                        C0102a c0102a = new C0102a(this.k, null);
                        this.j = 1;
                        if (ln0.k.l(iVarA, c0102a, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$g */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$5", f = "OrderHistoryDetailFragment.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryDetailFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$g$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$5$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @Instrumented
                static final class C0103a extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
                    int j;
                    final /* synthetic */ OrderHistoryDetailFragment k;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0103a(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super C0103a> continuation) {
                        super(2, continuation);
                        this.k = orderHistoryDetailFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0103a(this.k, continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        v1 v1VarA = androidx.navigation.fragment.c.a(this.k);
                        if (v1VarA instanceof v1) {
                            NavigationController.popBackStack(v1VarA);
                        } else {
                            v1VarA.S();
                        }
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                        return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                g(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super g> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new g(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i<Unit> iVarA0 = this.k.G2().a0();
                        C0103a c0103a = new C0103a(this.k, null);
                        this.j = 1;
                        if (ln0.k.l(iVarA0, c0103a, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$h */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$6", f = "OrderHistoryDetailFragment.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryDetailFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$h$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$6$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0104a extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
                    int j;
                    final /* synthetic */ OrderHistoryDetailFragment k;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0104a(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super C0104a> continuation) {
                        super(2, continuation);
                        this.k = orderHistoryDetailFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0104a(this.k, continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.k.requireActivity().finish();
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                        return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                h(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super h> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new h(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i<Unit> iVarX = this.k.G2().X();
                        C0104a c0104a = new C0104a(this.k, null);
                        this.j = 1;
                        if (ln0.k.l(iVarX, c0104a, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$i */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$7", f = "OrderHistoryDetailFragment.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryDetailFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$i$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljl/b;", "displayModel", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Ljl/b;)V"}, k = 3, mv = {2, 2, 0})
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$7$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @SourceDebugExtension({"SMAP\nOrderHistoryDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$observeFlow$1$1$7$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,291:1\n257#2,2:292\n1282#3,6:294\n*S KotlinDebug\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$observeFlow$1$1$7$1\n*L\n230#1:292,2\n235#1:294,6\n*E\n"})
                static final class C0105a extends SuspendLambda implements Function2<GoToPageSectionDisplayModel, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ Object k;
                    final /* synthetic */ OrderHistoryDetailFragment l;

                    /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$i$a$a, reason: collision with other inner class name */
                    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                    static final /* synthetic */ class C0106a extends FunctionReferenceImpl implements Function0<Unit> {
                        C0106a(Object obj) {
                            super(0, obj, com.disney.hkdlfulfillment.view.order.detail.e.class, "onClickGoToPageAction", "onClickGoToPageAction()V", 0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m343invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m343invoke() {
                            ((com.disney.hkdlfulfillment.view.order.detail.e) ((CallableReference) this).receiver).i0();
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0105a(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super C0105a> continuation) {
                        super(2, continuation);
                        this.l = orderHistoryDetailFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit d(GoToPageSectionDisplayModel goToPageSectionDisplayModel, OrderHistoryDetailFragment orderHistoryDetailFragment, Composer composer, int i) {
                        if (composer.g((i & 3) != 2, i & 1)) {
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1727674559, i, -1, "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment.observeFlow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrderHistoryDetailFragment.kt:232)");
                            }
                            com.disney.hkdlfulfillment.view.order.detail.e eVarG2 = orderHistoryDetailFragment.G2();
                            boolean zR = composer.R(eVarG2);
                            Object objO = composer.O();
                            if (zR || objO == Composer.a.a()) {
                                objO = new C0106a(eVarG2);
                                composer.I(objO);
                            }
                            o.e(null, goToPageSectionDisplayModel, (KFunction) objO, composer, 0, 1);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                        } else {
                            composer.r();
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(GoToPageSectionDisplayModel goToPageSectionDisplayModel, Continuation<? super Unit> continuation) {
                        return create(goToPageSectionDisplayModel, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0105a c0105a = new C0105a(this.l, continuation);
                        c0105a.k = obj;
                        return c0105a;
                    }

                    public final Object invokeSuspend(Object obj) {
                        final GoToPageSectionDisplayModel goToPageSectionDisplayModel = (GoToPageSectionDisplayModel) this.k;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        ComposeView composeView = this.l.getBinding().b;
                        final OrderHistoryDetailFragment orderHistoryDetailFragment = this.l;
                        Intrinsics.checkNotNull(composeView);
                        composeView.setVisibility(goToPageSectionDisplayModel != null ? 0 : 8);
                        if (goToPageSectionDisplayModel != null) {
                            composeView.setContent(v.c(-1727674559, true, new Function2() { // from class: com.disney.hkdlfulfillment.view.order.detail.b
                                public final Object invoke(Object obj2, Object obj3) {
                                    return OrderHistoryDetailFragment.a.C0095a.i.C0105a.d(goToPageSectionDisplayModel, orderHistoryDetailFragment, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }));
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                i(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super i> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new i(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<GoToPageSectionDisplayModel> stateFlowY = this.k.G2().Y();
                        C0105a c0105a = new C0105a(this.k, null);
                        this.j = 1;
                        if (ln0.k.l(stateFlowY, c0105a, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$j */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$8", f = "OrderHistoryDetailFragment.kt", i = {0}, l = {244}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
            static final class j extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                private /* synthetic */ Object k;
                final /* synthetic */ OrderHistoryDetailFragment l;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$j$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "uri", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$8$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @SourceDebugExtension({"SMAP\nOrderHistoryDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$observeFlow$1$1$8$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,291:1\n29#2:292\n*S KotlinDebug\n*F\n+ 1 OrderHistoryDetailFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$observeFlow$1$1$8$1\n*L\n247#1:292\n*E\n"})
                static final class C0107a extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ Object k;
                    final /* synthetic */ p0 l;
                    final /* synthetic */ OrderHistoryDetailFragment m;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0107a(p0 p0Var, OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super C0107a> continuation) {
                        super(2, continuation);
                        this.l = p0Var;
                        this.m = orderHistoryDetailFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0107a c0107a = new C0107a(this.l, this.m, continuation);
                        c0107a.k = obj;
                        return c0107a;
                    }

                    public final Object invokeSuspend(Object obj) {
                        Object obj2;
                        String str = (String) this.k;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        OrderHistoryDetailFragment orderHistoryDetailFragment = this.m;
                        try {
                            Result.Companion companion = Result.Companion;
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setData(Uri.parse(str));
                            orderHistoryDetailFragment.requireActivity().startActivity(intent);
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        Throwable th2 = Result.exceptionOrNull-impl(obj2);
                        if (th2 != null) {
                            th2.getLocalizedMessage();
                        }
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(String str, Continuation<? super Unit> continuation) {
                        return create(str, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                j(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super j> continuation) {
                    super(2, continuation);
                    this.l = orderHistoryDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    j jVar = new j(this.l, continuation);
                    jVar.k = obj;
                    return jVar;
                }

                public final Object invokeSuspend(Object obj) {
                    p0 p0Var = (p0) this.k;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i<String> iVarZ = this.l.G2().Z();
                        C0107a c0107a = new C0107a(p0Var, this.l, null);
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.j = 1;
                        if (ln0.k.l(iVarZ, c0107a, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$k */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$9", f = "OrderHistoryDetailFragment.kt", i = {}, l = {258}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class k extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryDetailFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$a$a$k$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/hkdlfulfillment/view/order/detail/d$a$a;", "it", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lcom/disney/hkdlfulfillment/view/order/detail/d$a$a;)V"}, k = 3, mv = {2, 2, 0})
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.detail.OrderHistoryDetailFragment$observeFlow$1$1$9$1", f = "OrderHistoryDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0108a extends SuspendLambda implements Function2<com.disney.hkdlfulfillment.view.order.detail.d.Companion.PaymentSuccessRoute, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ Object k;
                    final /* synthetic */ OrderHistoryDetailFragment l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0108a(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super C0108a> continuation) {
                        super(2, continuation);
                        this.l = orderHistoryDetailFragment;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(com.disney.hkdlfulfillment.view.order.detail.d.Companion.PaymentSuccessRoute paymentSuccessRoute, Continuation<? super Unit> continuation) {
                        return create(paymentSuccessRoute, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0108a c0108a = new C0108a(this.l, continuation);
                        c0108a.k = obj;
                        return c0108a;
                    }

                    public final Object invokeSuspend(Object obj) {
                        com.disney.hkdlfulfillment.view.order.detail.d.Companion.PaymentSuccessRoute paymentSuccessRoute = (com.disney.hkdlfulfillment.view.order.detail.d.Companion.PaymentSuccessRoute) this.k;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.l.F2().route(androidx.navigation.fragment.c.a(this.l), new com.disney.hkdlfulfillment.view.order.detail.d.Companion.PaymentSuccessRoute(paymentSuccessRoute.getDisplayAmount(), paymentSuccessRoute.getTransactionId()));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                k(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super k> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new k(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i<com.disney.hkdlfulfillment.view.order.detail.d.Companion.PaymentSuccessRoute> iVarE0 = this.k.G2().e0();
                        C0108a c0108a = new C0108a(this.k, null);
                        this.j = 1;
                        if (ln0.k.l(iVarE0, c0108a, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0095a(OrderHistoryDetailFragment orderHistoryDetailFragment, Continuation<? super C0095a> continuation) {
                super(2, continuation);
                this.l = orderHistoryDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0095a c0095a = new C0095a(this.l, continuation);
                c0095a.k = obj;
                return c0095a;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.k;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C0096a(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new d(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new e(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new f(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new g(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new h(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new i(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new j(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new k(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new c(this.l, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrderHistoryDetailFragment.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrderHistoryDetailFragment orderHistoryDetailFragment = OrderHistoryDetailFragment.this;
                u.b bVar = u.b.CREATED;
                C0095a c0095a = new C0095a(orderHistoryDetailFragment, null);
                this.j = 1;
                if (z0.b(orderHistoryDetailFragment, bVar, c0095a, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/hkdlfulfillment/view/order/detail/OrderHistoryDetailFragment$b", "Landroidx/activity/o0;", C4Constants.LogDomain.DEFAULT, "handleOnBackPressed", "()V", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b extends o0 {
        b() {
            super(true);
        }

        public void handleOnBackPressed() {
            e eVarG2 = OrderHistoryDetailFragment.this.G2();
            String strA = OrderHistoryDetailFragment.this.E2().a();
            Intrinsics.checkNotNullExpressionValue(strA, "getEntryPoint(...)");
            eVarG2.h0(strA);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nFragmentNavArgsLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt$navArgs$1\n*L\n1#1,43:1\n*E\n"})
    public static final class c implements Function0<Bundle> {
        final /* synthetic */ Fragment a;

        public c(Fragment fragment) {
            this.a = fragment;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.a + " has null arguments");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j B2() {
        return new j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j D2() {
        return (j) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final tl.d E2() {
        return (tl.d) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d F2() {
        return (d) this.router.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e G2() {
        return (e) this.viewModel.getValue();
    }

    private final void H2() {
        i.d(f0.a(this), (CoroutineContext) null, (r0) null, new a(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d J2() {
        return new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e K2(OrderHistoryDetailFragment orderHistoryDetailFragment) {
        t5.d dVar = new t5.d((t5.a) null, 1, (DefaultConstructorMarker) null);
        dVar.c(u1.a.e, orderHistoryDetailFragment.requireActivity().getApplication());
        return (e) e.INSTANCE.a().create(e.class, dVar);
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    /* JADX INFO: renamed from: C2, reason: merged with bridge method [inline-methods] */
    public f createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        f fVarC = f.c(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(fVarC, "inflate(...)");
        return fVarC;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    /* JADX INFO: renamed from: I2, reason: merged with bridge method [inline-methods] */
    public void onViewCreated(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        HKDLToolbar hKDLToolbar = fVar.L;
        Context context = fVar.L.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        hKDLToolbar.setNavbarType(new NavbarType.Back(ViewKt.localize(context, "page_header.title.order_detail.text"), false, null, 6, null));
        t0 onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.g(viewLifecycleOwner, new b());
        H2();
        e eVarG2 = G2();
        String strB = E2().b();
        Intrinsics.checkNotNullExpressionValue(strB, "getOrderId(...)");
        String strA = E2().a();
        Intrinsics.checkNotNullExpressionValue(strA, "getEntryPoint(...)");
        e.c0(eVarG2, strB, strA, null, 4, null);
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public MaintenanceDomain maintenanceDomainIfRequired() {
        return MaintenanceDomain.FULFILLMENT;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public String maintenanceTitle() {
        return ViewKt.localize((Fragment) this, "page_header.title.order_detail.text");
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onIntentLauncherResult(ActivityResult result, int requestCode) {
        Intrinsics.checkNotNullParameter(result, "result");
        super.onIntentLauncherResult(result, requestCode);
        if (requestCode != 100001 || getActivity() == null) {
            return;
        }
        if (!HKDLProfileUtils.isLoggedIn(requireContext()).booleanValue()) {
            v1 v1VarA = androidx.navigation.fragment.c.a(this);
            if (v1VarA instanceof v1) {
                NavigationController.popBackStack(v1VarA);
                return;
            } else {
                v1VarA.S();
                return;
            }
        }
        e eVarG2 = G2();
        String strB = E2().b();
        Intrinsics.checkNotNullExpressionValue(strB, "getOrderId(...)");
        String strA = E2().a();
        Intrinsics.checkNotNullExpressionValue(strA, "getEntryPoint(...)");
        e.c0(eVarG2, strB, strA, null, 4, null);
    }
}
