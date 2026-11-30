package m0;

import h2.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.r;
import z2.d0;
import z2.k;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"Lm0/e;", "Landroidx/compose/ui/e$c;", "Ld3/a;", "Lz2/d0;", "Lm0/c;", "responder", "<init>", "(Lm0/c;)V", "Lx2/r;", "coordinates", "", "g", "(Lx2/r;)V", "childCoordinates", "Lkotlin/Function0;", "Lh2/g;", "boundsProvider", "K", "(Lx2/r;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lm0/c;", "Q2", "()Lm0/c;", "setResponder", "", "b", "Z", "q2", "()Z", "shouldAutoInvalidate", "c", "hasBeenPlaced", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBringIntoViewResponder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewResponder.kt\nandroidx/compose/foundation/relocation/BringIntoViewResponderNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
public final class e extends androidx.compose.ui.e.c implements d3.a, d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private c responder;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean hasBeenPlaced;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/f2;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2", f = "BringIntoViewResponder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super f2>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f18144o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f18145p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ r f18147r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function0<g> f18148s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function0<g> f18149t;

        /* JADX INFO: renamed from: m0.e$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$1", f = "BringIntoViewResponder.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
        static final class C0225a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f18150o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ e f18151p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ r f18152q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Function0<g> f18153r;

            /* JADX INFO: renamed from: m0.e$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            /* synthetic */ class C0226a extends FunctionReferenceImpl implements Function0<g> {

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ e f18154l;

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                final /* synthetic */ r f18155o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ Function0<g> f18156p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0226a(e eVar, r rVar, Function0<g> function0) {
                    super(0, Intrinsics.Kotlin.class, "localRect", "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                    this.f18154l = eVar;
                    this.f18155o = rVar;
                    this.f18156p = function0;
                }

                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public final g invoke() {
                    return e.P2(this.f18154l, this.f18155o, this.f18156p);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0225a(e eVar, r rVar, Function0<g> function0, Continuation<? super C0225a> continuation) {
                super(2, continuation);
                this.f18151p = eVar;
                this.f18152q = rVar;
                this.f18153r = function0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0225a(this.f18151p, this.f18152q, this.f18153r, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f18150o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    c responder = this.f18151p.getResponder();
                    C0226a c0226a = new C0226a(this.f18151p, this.f18152q, this.f18153r);
                    this.f18150o = 1;
                    if (responder.U1(c0226a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$2", f = "BringIntoViewResponder.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f18157o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ e f18158p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Function0<g> f18159q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(e eVar, Function0<g> function0, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f18158p = eVar;
                this.f18159q = function0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f18158p, this.f18159q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f18157o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    e eVar = this.f18158p;
                    Function0<g> function0 = this.f18159q;
                    this.f18157o = 1;
                    if (d3.b.a(eVar, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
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
        a(r rVar, Function0<g> function0, Function0<g> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f18147r = rVar;
            this.f18148s = function0;
            this.f18149t = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = e.this.new a(this.f18147r, this.f18148s, this.f18149t, continuation);
            aVar.f18145p = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f18144o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p0 p0Var = (p0) this.f18145p;
            i.d(p0Var, (CoroutineContext) null, (r0) null, new C0225a(e.this, this.f18147r, this.f18148s, null), 3, (Object) null);
            return i.d(p0Var, (CoroutineContext) null, (r0) null, new b(e.this, this.f18149t, null), 3, (Object) null);
        }

        public final Object invoke(p0 p0Var, Continuation<? super f2> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public e(@NotNull c cVar) {
        this.responder = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g O2(e eVar, r rVar, Function0 function0) {
        g gVarP2 = P2(eVar, rVar, function0);
        if (gVarP2 != null) {
            return eVar.responder.k1(gVarP2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g P2(e eVar, r rVar, Function0<g> function0) {
        g gVar;
        if (!eVar.getIsAttached() || !eVar.hasBeenPlaced) {
            return null;
        }
        r rVarN = k.n(eVar);
        if (!rVar.t()) {
            rVar = null;
        }
        if (rVar == null || (gVar = (g) function0.invoke()) == null) {
            return null;
        }
        return b.b(rVarN, rVar, gVar);
    }

    @Override // d3.a
    @Nullable
    public Object K(@NotNull final r rVar, @NotNull final Function0<g> function0, @NotNull Continuation<? super Unit> continuation) {
        Object objG = q0.g(new a(rVar, function0, new Function0() { // from class: m0.d
            public final Object invoke() {
                return e.O2(this.f18138a, rVar, function0);
            }
        }, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: Q2, reason: from getter */
    public final c getResponder() {
        return this.responder;
    }

    @Override // z2.d0
    public void g(@NotNull r coordinates) {
        this.hasBeenPlaced = true;
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }
}
