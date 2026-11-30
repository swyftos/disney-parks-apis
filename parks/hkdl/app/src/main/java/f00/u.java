package f00;

import android.app.Activity;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.d3;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.v1;
import androidx.lifecycle.z0;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailCtaView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailStatusView;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import k1.l3;
import k1.o1;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.h0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u0013¢\u0006\u0004\b \u0010\u0015J\r\u0010!\u001a\u00020\u0013¢\u0006\u0004\b!\u0010\u0015J\r\u0010\"\u001a\u00020\u0013¢\u0006\u0004\b\"\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010'R\u001b\u0010,\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067²\u0006\f\u00106\u001a\u0002018\nX\u008a\u0084\u0002"}, d2 = {"Lf00/u;", "", "Landroidx/fragment/app/Fragment;", "fragment", "Landroidx/compose/ui/platform/ComposeView;", "composeHost", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView;", "statusView", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView;", "ctaView", "Lpu/i;", "Lf00/l;", "viewModelFactory", "Lh00/a;", "eventsDelegate", "Lf00/i;", "windowController", "<init>", "(Landroidx/fragment/app/Fragment;Landroidx/compose/ui/platform/ComposeView;Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView;Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView;Lpu/i;Lh00/a;Lf00/i;)V", "", "w", "()V", "t", "v", "Lh00/f;", "presenter", "y", "(Lh00/f;)V", "", "n", "()Z", "o", "r", "s", "q", "Landroidx/fragment/app/Fragment;", "Landroidx/compose/ui/platform/ComposeView;", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView;", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView;", "Lh00/a;", "viewModel$delegate", "Lkotlin/Lazy;", "m", "()Lf00/l;", "viewModel", "Lf00/b0;", "screenSecurity", "Lf00/b0;", "Lk1/o1;", "Lf00/k;", "pickupComposeUiState", "Lk1/o1;", "visible", "Z", "uiState", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWasabiFoodPodInlinePickupSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WasabiFoodPodInlinePickupSection.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodInlinePickupSection\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,440:1\n34#2,3:441\n37#2:445\n34#3:444\n1282#4,6:446\n1282#4,6:452\n85#5:458\n*S KotlinDebug\n*F\n+ 1 WasabiFoodPodInlinePickupSection.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodInlinePickupSection\n*L\n43#1:441,3\n43#1:445\n43#1:444\n63#1:446,6\n64#1:452,6\n60#1:458\n*E\n"})
public final class u {
    private final ComposeView composeHost;
    private final OrderDetailCtaView ctaView;
    private h00.a eventsDelegate;
    private final Fragment fragment;
    private final o1<VendedOrderDetailsUiState> pickupComposeUiState;
    private final b0 screenSecurity;
    private final OrderDetailStatusView statusView;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;
    private boolean visible;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        a(Object obj) {
            super(1, obj, l.class, "onQrViewportSizePx", "onQrViewportSizePx(I)V", 0);
        }

        public final void a(int i) {
            ((l) ((CallableReference) this).receiver).I(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function2<Float, Double, Unit> {
        b(Object obj) {
            super(2, obj, l.class, "onScreenMetrics", "onScreenMetrics(FD)V", 0);
        }

        public final void a(float f, double d) {
            ((l) ((CallableReference) this).receiver).J(f, d);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) obj).floatValue(), ((Number) obj2).doubleValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$2", f = "WasabiFoodPodInlinePickupSection.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$2$1", f = "WasabiFoodPodInlinePickupSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ u this$0;

            /* JADX INFO: renamed from: f00.u$c$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$2$1$1", f = "WasabiFoodPodInlinePickupSection.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class C0038a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ u this$0;

                /* JADX INFO: renamed from: f00.u$c$a$a$a, reason: collision with other inner class name */
                @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
                static final class C0039a<T> implements ln0.j {
                    final /* synthetic */ u this$0;

                    C0039a(u uVar) {
                        this.this$0 = uVar;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(VendedOrderDetailsUiState vendedOrderDetailsUiState, Continuation<? super Unit> continuation) {
                        this.this$0.pickupComposeUiState.setValue(vendedOrderDetailsUiState);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0038a(u uVar, Continuation<? super C0038a> continuation) {
                    super(2, continuation);
                    this.this$0 = uVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0038a(this.this$0, continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<VendedOrderDetailsUiState> uiState = this.this$0.m().getUiState();
                        C0039a c0039a = new C0039a(this.this$0);
                        this.label = 1;
                        if (uiState.collect(c0039a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$2$1$2", f = "WasabiFoodPodInlinePickupSection.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ u this$0;

                /* JADX INFO: renamed from: f00.u$c$a$b$a, reason: collision with other inner class name */
                @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
                static final class C0040a<T> implements ln0.j {
                    final /* synthetic */ u this$0;

                    C0040a(u uVar) {
                        this.this$0 = uVar;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(j jVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        if (jVar instanceof j.d) {
                            h00.a aVar = this.this$0.eventsDelegate;
                            if (aVar != null) {
                                aVar.z(((j.d) jVar).a());
                            }
                        } else if (jVar instanceof j.e) {
                            h00.a aVar2 = this.this$0.eventsDelegate;
                            if (aVar2 != null) {
                                j.e eVar = (j.e) jVar;
                                aVar2.w(eVar.c(), eVar.a(), eVar.b());
                            }
                        } else if (Intrinsics.areEqual(jVar, j.g.INSTANCE)) {
                            VendedOrderDetailsUiState vendedOrderDetailsUiState = (VendedOrderDetailsUiState) this.this$0.m().getUiState().getValue();
                            if (!this.this$0.visible && vendedOrderDetailsUiState.getQrPayload() != null) {
                                this.this$0.t();
                            } else if (!vendedOrderDetailsUiState.getIsRefreshCycle()) {
                                this.this$0.v();
                                h00.a aVar3 = this.this$0.eventsDelegate;
                                if (aVar3 != null) {
                                    aVar3.r();
                                }
                            }
                        } else if (Intrinsics.areEqual(jVar, j.c.INSTANCE)) {
                            h00.a aVar4 = this.this$0.eventsDelegate;
                            if (aVar4 != null) {
                                aVar4.N0();
                            }
                        } else if (Intrinsics.areEqual(jVar, j.b.INSTANCE)) {
                            this.this$0.w();
                            h00.a aVar5 = this.this$0.eventsDelegate;
                            if (aVar5 != null) {
                                aVar5.O0();
                            }
                        } else if (jVar instanceof j.a) {
                            h00.a aVar6 = this.this$0.eventsDelegate;
                            if (aVar6 != null) {
                                j.a aVar7 = (j.a) jVar;
                                aVar6.w(aVar7.c(), aVar7.a(), aVar7.b());
                            }
                        } else {
                            if (!(jVar instanceof j.f)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            h00.a aVar8 = this.this$0.eventsDelegate;
                            if (aVar8 != null) {
                                aVar8.J(((j.f) jVar).a());
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(u uVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.this$0 = uVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.this$0, continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        h0<j> events = this.this$0.m().getEvents();
                        C0040a c0040a = new C0040a(this.this$0);
                        this.label = 1;
                        if (events.collect(c0040a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(u uVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = uVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C0038a(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(this.this$0, null), 3, (Object) null);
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
            return u.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e0 viewLifecycleOwner = u.this.fragment.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.STARTED;
                a aVar = new a(u.this, null);
                this.label = 1;
                if (z0.b(viewLifecycleOwner, bVar, aVar, this) == coroutine_suspended) {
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

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWasabiFoodPodInlinePickupSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WasabiFoodPodInlinePickupSection.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodInlinePickupSection$wireGeofenceGate$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,440:1\n426#2,11:441\n*S KotlinDebug\n*F\n+ 1 WasabiFoodPodInlinePickupSection.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodInlinePickupSection$wireGeofenceGate$1\n*L\n136#1:441,11\n*E\n"})
    static final class d implements q {
        final /* synthetic */ h00.f $presenter;

        d(h00.f fVar) {
            this.$presenter = fVar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public u(Fragment fragment, ComposeView composeView, OrderDetailStatusView orderDetailStatusView, OrderDetailCtaView orderDetailCtaView, pu.i<l> iVar, h00.a aVar) {
        this(fragment, composeView, orderDetailStatusView, orderDetailCtaView, iVar, aVar, null, 64, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(composeView, "composeHost");
        Intrinsics.checkNotNullParameter(orderDetailStatusView, "statusView");
        Intrinsics.checkNotNullParameter(orderDetailCtaView, "ctaView");
        Intrinsics.checkNotNullParameter(iVar, "viewModelFactory");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(u uVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1159954717, i, -1, "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection.<anonymous> (WasabiFoodPodInlinePickupSection.kt:59)");
            }
            VendedOrderDetailsUiState vendedOrderDetailsUiStateP = p(uVar.pickupComposeUiState);
            l lVarM = uVar.m();
            boolean zR = composer.R(lVarM);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new a(lVarM);
                composer.I(objO);
            }
            Function1 function1 = (KFunction) objO;
            l lVarM2 = uVar.m();
            boolean zR2 = composer.R(lVarM2);
            Object objO2 = composer.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new b(lVarM2);
                composer.I(objO2);
            }
            g.d(vendedOrderDetailsUiStateP, function1, (KFunction) objO2, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l m() {
        return (l) this.viewModel.getValue();
    }

    private static final VendedOrderDetailsUiState p(o1<VendedOrderDetailsUiState> o1Var) {
        return (VendedOrderDetailsUiState) o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        v();
        h00.a aVar = this.eventsDelegate;
        if (aVar != null) {
            aVar.r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Activity u(u uVar) {
        androidx.fragment.app.r rVarRequireActivity = uVar.fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return rVarRequireActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v() {
        this.visible = true;
        this.composeHost.setVisibility(0);
        this.statusView.setVisibility(8);
        this.ctaView.setVisibility(8);
        this.screenSecurity.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        this.visible = true;
        this.statusView.setVisibility(8);
        this.ctaView.setVisibility(8);
        this.composeHost.setVisibility(0);
        this.screenSecurity.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l x(u uVar, pu.i iVar) {
        return (l) v1.c(uVar.fragment, iVar).a(l.class);
    }

    public final boolean n() {
        return m().F();
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    public final void q() {
        m().H();
        this.visible = false;
        this.screenSecurity.a();
    }

    public final void r() {
        this.screenSecurity.b();
    }

    public final void s() {
        this.screenSecurity.d();
    }

    public final void y(h00.f presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        m().L(new d(presenter));
    }

    @JvmOverloads
    public u(Fragment fragment, ComposeView composeView, OrderDetailStatusView orderDetailStatusView, OrderDetailCtaView orderDetailCtaView, final pu.i<l> iVar, h00.a aVar, i iVar2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(composeView, "composeHost");
        Intrinsics.checkNotNullParameter(orderDetailStatusView, "statusView");
        Intrinsics.checkNotNullParameter(orderDetailCtaView, "ctaView");
        Intrinsics.checkNotNullParameter(iVar, "viewModelFactory");
        Intrinsics.checkNotNullParameter(iVar2, "windowController");
        this.fragment = fragment;
        this.composeHost = composeView;
        this.statusView = orderDetailStatusView;
        this.ctaView = orderDetailCtaView;
        this.eventsDelegate = aVar;
        this.viewModel = LazyKt.lazy(new Function0(iVar) { // from class: f00.r
            public final Object invoke() {
                return u.x(this.a, null);
            }
        });
        this.screenSecurity = new b0(iVar2, new Function0() { // from class: f00.s
            public final Object invoke() {
                return u.u(this.a);
            }
        });
        this.pickupComposeUiState = d0.i(new VendedOrderDetailsUiState(null, null, null, null, null, null, null, false, false, 0, 0.0d, null, false, null, null, null, false, false, false, 0, false, false, 4194303, null), (l3) null, 2, (Object) null);
        composeView.setViewCompositionStrategy(d3.d.b);
        composeView.setContent(s1.v.c(-1159954717, true, new Function2() { // from class: f00.t
            public final Object invoke(Object obj, Object obj2) {
                return u.d(this.a, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        e0 viewLifecycleOwner = fragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(f0.a(viewLifecycleOwner), (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
    }

    public /* synthetic */ u(Fragment fragment, ComposeView composeView, OrderDetailStatusView orderDetailStatusView, OrderDetailCtaView orderDetailCtaView, pu.i iVar, h00.a aVar, i iVar2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragment, composeView, orderDetailStatusView, orderDetailCtaView, iVar, aVar, (i & 64) != 0 ? f00.a.INSTANCE.a() : iVar2);
    }
}
