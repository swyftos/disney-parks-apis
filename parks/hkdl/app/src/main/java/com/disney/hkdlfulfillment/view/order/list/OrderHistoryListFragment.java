package com.disney.hkdlfulfillment.view.order.list;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.databinding.EmptyViewBinding;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.LoadingXKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.views.bases.route.ErrorRoute;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.hkdluilib.view.styletextview.StyleTextView;
import com.disney.hkdluilib.view.styletextview.StyleTextViewDisplayModel;
import com.disney.wdpro.support.views.HyperionButton;
import dl.OrderList;
import java.util.List;
import kl.g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.i;
import ln0.k;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0006R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/disney/hkdlfulfillment/view/order/list/OrderHistoryListFragment;", "Lml/b;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", C4Constants.LogDomain.DEFAULT, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/activity/result/ActivityResult;", "result", C4Constants.LogDomain.DEFAULT, "requestCode", "onIntentLauncherResult", "(Landroidx/activity/result/ActivityResult;I)V", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomainIfRequired", "()Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceTitle", "Lcom/disney/hkdlfulfillment/view/order/list/d;", "c", "Lkotlin/Lazy;", "H2", "()Lcom/disney/hkdlfulfillment/view/order/list/d;", "orderViewModel", "Lcom/disney/hkdlfulfillment/view/order/list/c;", "d", "I2", "()Lcom/disney/hkdlfulfillment/view/order/list/c;", "router", "Lul/d;", "e", "G2", "()Lul/d;", "adapter", "f", "a", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OrderHistoryListFragment extends ml.b {
    public static final int g = 8;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy orderViewModel = LazyKt.lazy(new Function0() { // from class: ul.e
        public final Object invoke() {
            return OrderHistoryListFragment.J2(this.a);
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy router = LazyKt.lazy(new Function0() { // from class: ul.f
        public final Object invoke() {
            return OrderHistoryListFragment.K2();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: ul.g
        public final Object invoke() {
            return OrderHistoryListFragment.E2(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$5", f = "OrderHistoryListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$5$1", f = "OrderHistoryListFragment.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int j;
            final /* synthetic */ OrderHistoryListFragment k;

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$b$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$5$1$1", f = "OrderHistoryListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0111a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryListFragment k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0111a(OrderHistoryListFragment orderHistoryListFragment, Continuation<? super C0111a> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0111a(this.k, continuation);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }

                public final Object invokeSuspend(Object obj) {
                    String name;
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.j != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    r activity = this.k.getActivity();
                    String stringExtra = (activity == null || (intent3 = activity.getIntent()) == null) ? null : intent3.getStringExtra(WebPaymentActivity.INTENT_KEY_ORDER_ID);
                    r activity2 = this.k.getActivity();
                    if (activity2 == null || (intent2 = activity2.getIntent()) == null || (name = intent2.getStringExtra(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) == null) {
                        name = sl.a.C0160a.b.getName();
                    }
                    if (stringExtra != null) {
                        this.k.I2().route(androidx.navigation.fragment.c.a(this.k), new com.disney.hkdlfulfillment.view.order.list.c.Companion.OrderDetail(stringExtra, name));
                        r activity3 = this.k.getActivity();
                        if (activity3 != null && (intent = activity3.getIntent()) != null) {
                            intent.removeExtra(WebPaymentActivity.INTENT_KEY_ORDER_ID);
                        }
                    } else {
                        this.k.H2().T();
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(OrderHistoryListFragment orderHistoryListFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.k = orderHistoryListFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    i iVarD0 = k.d0(this.k.H2().R(), 1);
                    C0111a c0111a = new C0111a(this.k, null);
                    this.j = 1;
                    if (k.l(iVarD0, c0111a, this) == coroutine_suspended) {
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

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = OrderHistoryListFragment.this.new b(continuation);
            bVar.k = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.k;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new a(OrderHistoryListFragment.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$6", f = "OrderHistoryListFragment.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$6$1", f = "OrderHistoryListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int j;
            private /* synthetic */ Object k;
            final /* synthetic */ OrderHistoryListFragment l;

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$c$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$6$1$1", f = "OrderHistoryListFragment.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0112a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryListFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$c$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$6$1$1$1", f = "OrderHistoryListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @SourceDebugExtension({"SMAP\nOrderHistoryListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderHistoryListFragment.kt\ncom/disney/hkdlfulfillment/view/order/list/OrderHistoryListFragment$onViewCreated$6$1$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,230:1\n257#2,2:231\n*S KotlinDebug\n*F\n+ 1 OrderHistoryListFragment.kt\ncom/disney/hkdlfulfillment/view/order/list/OrderHistoryListFragment$onViewCreated$6$1$1$1\n*L\n162#1:231,2\n*E\n"})
                static final class C0113a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ boolean k;
                    final /* synthetic */ OrderHistoryListFragment l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0113a(OrderHistoryListFragment orderHistoryListFragment, Continuation<? super C0113a> continuation) {
                        super(2, continuation);
                        this.l = orderHistoryListFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0113a c0113a = new C0113a(this.l, continuation);
                        c0113a.k = ((Boolean) obj).booleanValue();
                        return c0113a;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                        LoadingState loadingState;
                        boolean z = this.k;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        OrderHistoryListFragment orderHistoryListFragment = this.l;
                        if (z) {
                            loadingState = LoadingState.FullScreenLoadingEnableToolbar.INSTANCE;
                        } else {
                            StyleTextView styleTextView = orderHistoryListFragment.getBinding().f;
                            Intrinsics.checkNotNullExpressionValue(styleTextView, "title");
                            styleTextView.setVisibility(0);
                            loadingState = LoadingState.Completed.INSTANCE;
                        }
                        LoadingXKt.setLoading(orderHistoryListFragment, loadingState);
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                        return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0112a(OrderHistoryListFragment orderHistoryListFragment, Continuation<? super C0112a> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0112a(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Boolean> stateFlowIsLoading = this.k.H2().isLoading();
                        C0113a c0113a = new C0113a(this.k, null);
                        this.j = 1;
                        if (k.l(stateFlowIsLoading, c0113a, this) == coroutine_suspended) {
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
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$6$1$2", f = "OrderHistoryListFragment.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryListFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$c$a$b$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {C4Constants.LogDomain.DEFAULT, "Ldl/g;", "it", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {2, 2, 0})
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$6$1$2$1", f = "OrderHistoryListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0114a extends SuspendLambda implements Function2<List<? extends OrderList>, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ Object k;
                    final /* synthetic */ OrderHistoryListFragment l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0114a(OrderHistoryListFragment orderHistoryListFragment, Continuation<? super C0114a> continuation) {
                        super(2, continuation);
                        this.l = orderHistoryListFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0114a c0114a = new C0114a(this.l, continuation);
                        c0114a.k = obj;
                        return c0114a;
                    }

                    public final Object invokeSuspend(Object obj) {
                        List list = (List) this.k;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.l.getAdapter().submit(list);
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(List<OrderList> list, Continuation<? super Unit> continuation) {
                        return create(list, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(OrderHistoryListFragment orderHistoryListFragment, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<List<OrderList>> stateFlowS = this.k.H2().S();
                        C0114a c0114a = new C0114a(this.k, null);
                        this.j = 1;
                        if (k.l(stateFlowS, c0114a, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$c$a$c, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$6$1$3", f = "OrderHistoryListFragment.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0115c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryListFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$c$a$c$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$6$1$3$1", f = "OrderHistoryListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @SourceDebugExtension({"SMAP\nOrderHistoryListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderHistoryListFragment.kt\ncom/disney/hkdlfulfillment/view/order/list/OrderHistoryListFragment$onViewCreated$6$1$3$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,230:1\n257#2,2:231\n*S KotlinDebug\n*F\n+ 1 OrderHistoryListFragment.kt\ncom/disney/hkdlfulfillment/view/order/list/OrderHistoryListFragment$onViewCreated$6$1$3$1\n*L\n178#1:231,2\n*E\n"})
                static final class C0116a extends SuspendLambda implements Function2<EmptyStatus, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ Object k;
                    final /* synthetic */ OrderHistoryListFragment l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0116a(OrderHistoryListFragment orderHistoryListFragment, Continuation<? super C0116a> continuation) {
                        super(2, continuation);
                        this.l = orderHistoryListFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void c(OrderHistoryListFragment orderHistoryListFragment, View view) {
                        orderHistoryListFragment.H2().T();
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0116a c0116a = new C0116a(this.l, continuation);
                        c0116a.k = obj;
                        return c0116a;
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
                        EmptyViewBinding emptyViewBindingBind = EmptyViewBinding.bind(this.l.getBinding().b);
                        Intrinsics.checkNotNullExpressionValue(emptyViewBindingBind, "bind(...)");
                        LinearLayout linearLayout = emptyViewBindingBind.viewContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "viewContainer");
                        linearLayout.setVisibility(emptyStatus != null ? 0 : 8);
                        if (emptyStatus == null) {
                            return Unit.INSTANCE;
                        }
                        final OrderHistoryListFragment orderHistoryListFragment = this.l;
                        ViewKt.set(emptyViewBindingBind, emptyStatus);
                        emptyViewBindingBind.btnAction.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlfulfillment.view.order.list.a
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                OrderHistoryListFragment.c.a.C0115c.C0116a.c(orderHistoryListFragment, view);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0115c(OrderHistoryListFragment orderHistoryListFragment, Continuation<? super C0115c> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0115c(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<EmptyStatus> emptyViewState = this.k.H2().getEmptyViewState();
                        C0116a c0116a = new C0116a(this.k, null);
                        this.j = 1;
                        if (k.l(emptyViewState, c0116a, this) == coroutine_suspended) {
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
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$6$1$4", f = "OrderHistoryListFragment.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ OrderHistoryListFragment k;

                /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$c$a$d$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.hkdlfulfillment.view.order.list.OrderHistoryListFragment$onViewCreated$6$1$4$1", f = "OrderHistoryListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0117a extends SuspendLambda implements Function2<CustomError, Continuation<? super Unit>, Object> {
                    int j;
                    /* synthetic */ Object k;
                    final /* synthetic */ OrderHistoryListFragment l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0117a(OrderHistoryListFragment orderHistoryListFragment, Continuation<? super C0117a> continuation) {
                        super(2, continuation);
                        this.l = orderHistoryListFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0117a c0117a = new C0117a(this.l, continuation);
                        c0117a.k = obj;
                        return c0117a;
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
                        this.l.I2().route(androidx.navigation.fragment.c.a(this.l), new ErrorRoute(customError, this.l.requireActivity(), this.l, false, 8, null));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(OrderHistoryListFragment orderHistoryListFragment, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.k = orderHistoryListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        i iVarA = k.A(this.k.H2().getErrorEvent());
                        C0117a c0117a = new C0117a(this.k, null);
                        this.j = 1;
                        if (k.l(iVarA, c0117a, this) == coroutine_suspended) {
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
            a(OrderHistoryListFragment orderHistoryListFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.l = orderHistoryListFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.l, continuation);
                aVar.k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.k;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C0112a(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C0115c(this.l, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new d(this.l, null), 3, (Object) null);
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
            return OrderHistoryListFragment.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrderHistoryListFragment orderHistoryListFragment = OrderHistoryListFragment.this;
                u.b bVar = u.b.RESUMED;
                a aVar = new a(orderHistoryListFragment, null);
                this.j = 1;
                if (z0.b(orderHistoryListFragment, bVar, aVar, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final ul.d E2(final OrderHistoryListFragment orderHistoryListFragment) {
        return new ul.d(orderHistoryListFragment.H2(), new Function1() { // from class: ul.h
            public final Object invoke(Object obj) {
                return OrderHistoryListFragment.F2(this.a, (OrderList) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F2(OrderHistoryListFragment orderHistoryListFragment, OrderList orderList) {
        Intrinsics.checkNotNullParameter(orderList, "it");
        orderHistoryListFragment.I2().route(androidx.navigation.fragment.c.a(orderHistoryListFragment), new com.disney.hkdlfulfillment.view.order.list.c.Companion.OrderDetail(orderList.getOrderId(), sl.a.c.b.getName()));
        orderHistoryListFragment.H2().getAnalyticsTracker().trackAction(null, "ViewOrder", MapsKt.mapOf(TuplesKt.to("link.category", "OrderHistory")));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d H2() {
        return (d) this.orderViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.disney.hkdlfulfillment.view.order.list.c I2() {
        return (com.disney.hkdlfulfillment.view.order.list.c) this.router.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d J2(OrderHistoryListFragment orderHistoryListFragment) {
        t5.d dVar = new t5.d((t5.a) null, 1, (DefaultConstructorMarker) null);
        dVar.c(u1.a.e, orderHistoryListFragment.requireActivity().getApplication());
        return (d) d.INSTANCE.a().create(d.class, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.hkdlfulfillment.view.order.list.c K2() {
        return new com.disney.hkdlfulfillment.view.order.list.c();
    }

    @Override // ml.b
    /* JADX INFO: renamed from: G2, reason: merged with bridge method [inline-methods] */
    public ul.d getAdapter() {
        return (ul.d) this.adapter.getValue();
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
        return ViewKt.localize((Fragment) this, "page_intro.title.Order.text");
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onIntentLauncherResult(ActivityResult result, int requestCode) {
        r activity;
        Intrinsics.checkNotNullParameter(result, "result");
        super.onIntentLauncherResult(result, requestCode);
        if (requestCode != 100001 || (activity = getActivity()) == null) {
            return;
        }
        if (HKDLProfileUtils.isLoggedIn(requireContext()).booleanValue()) {
            H2().T();
        } else {
            activity.finish();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = getBinding().d;
        recyclerView.setContentDescription(bl.a.GENERAL_CON_ORDER_LIST.getValue());
        recyclerView.setImportantForAccessibility(1);
        StyleTextView styleTextView = getBinding().f;
        Context context = getBinding().getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        styleTextView.bind(new StyleTextViewDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_LIST_LBL_DESCR.getValue(), ViewKt.localize(context, "page_detail.text.page_info.text"), R.color.hyperion_cool_gray_700, 0, R.dimen.font_size_14, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, 977, (DefaultConstructorMarker) null));
        HKDLToolbar hKDLToolbar = getBinding().g;
        hKDLToolbar.setNavbarType(new NavbarType.Back(ViewKt.localize((Fragment) this, "page_intro.title.Order.text"), false, null, 6, null));
        FrameLayout root = hKDLToolbar.getBinding().getRoot();
        root.setImportantForAccessibility(1);
        root.setContentDescription(bl.a.GENERAL_CON_HEADER.getValue());
        hKDLToolbar.getBinding().toolbarIconLeft.setContentDescription(bl.a.GENERAL_CON_HEADER_BTN_BACK.getValue());
        TextView textView = hKDLToolbar.getBinding().toolbarTitle;
        hKDLToolbar.getBinding().toolbarTitle.setContentDescription(bl.a.GENERAL_CON_HEADER_LBL_TITLE.getValue());
        textView.setImportantForAccessibility(1);
        FrameLayout frameLayout = getBinding().c;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loEmpty");
        EmptyViewBinding emptyViewBindingInflate = EmptyViewBinding.inflate(getLayoutInflater());
        LinearLayout linearLayout = emptyViewBindingInflate.viewContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "viewContainer");
        g.s(linearLayout, bl.a.GENERAL_CON_NO_RECORDS, null, 2, null);
        ImageView imageView = emptyViewBindingInflate.imgEmpty;
        Intrinsics.checkNotNullExpressionValue(imageView, "imgEmpty");
        g.s(imageView, bl.a.GENERAL_CON_NO_RECORDS_IMG_STATUS, null, 2, null);
        TextView textView2 = emptyViewBindingInflate.tvEmptyTitle;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvEmptyTitle");
        g.s(textView2, bl.a.GENERAL_CON_NO_RECORDS_LBL_TITLE, null, 2, null);
        TextView textView3 = emptyViewBindingInflate.tvEmptyContent;
        Intrinsics.checkNotNullExpressionValue(textView3, "tvEmptyContent");
        g.s(textView3, bl.a.GENERAL_CON_NO_RECORDS_LBL_DESCR, null, 2, null);
        Intrinsics.checkNotNull(emptyViewBindingInflate);
        ViewKt.set(emptyViewBindingInflate, EmptyStatus.OrderHistoryListEmpty);
        HyperionButton hyperionButton = emptyViewBindingInflate.btnAction;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnAction");
        ViewKt.gone(hyperionButton);
        HyperionButton hyperionButton2 = emptyViewBindingInflate.btn2Action;
        Intrinsics.checkNotNullExpressionValue(hyperionButton2, "btn2Action");
        ViewKt.gone(hyperionButton2);
        Unit unit = Unit.INSTANCE;
        LinearLayout root2 = emptyViewBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        g.q(frameLayout, root2);
        H2().getAnalyticsTracker().trackPage("content/shop/orderhistorylisting");
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new b(null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
        d dVarH2 = H2();
        e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        dVarH2.fetchIfReady(viewLifecycleOwner);
    }
}
