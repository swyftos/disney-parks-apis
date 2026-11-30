package p009p0;

import h2.e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.l0;
import p001d0.y0;
import t2.PointerInputChange;
import t2.c;
import t2.j0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001c\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"Lt2/j0;", "Lp0/m3;", "observer", "", "g", "(Lt2/j0;Lp0/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "h", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a3 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/f2;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super f2>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f19757o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f19758p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j0 f19759q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ m3 f19760r;

        /* JADX INFO: renamed from: p0.a3$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$1", f = "LongPressTextDragObserver.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
        static final class C0242a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f19761o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ j0 f19762p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ m3 f19763q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0242a(j0 j0Var, m3 m3Var, Continuation<? super C0242a> continuation) {
                super(2, continuation);
                this.f19762p = j0Var;
                this.f19763q = m3Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0242a(this.f19762p, this.f19763q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f19761o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    j0 j0Var = this.f19762p;
                    m3 m3Var = this.f19763q;
                    this.f19761o = 1;
                    if (a3.m(j0Var, m3Var, this) == coroutine_suspended) {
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
        @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$2", f = "LongPressTextDragObserver.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f19764o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ j0 f19765p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ m3 f19766q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(j0 j0Var, m3 m3Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f19765p = j0Var;
                this.f19766q = m3Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f19765p, this.f19766q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f19764o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    j0 j0Var = this.f19765p;
                    m3 m3Var = this.f19766q;
                    this.f19764o = 1;
                    if (a3.h(j0Var, m3Var, this) == coroutine_suspended) {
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
        a(j0 j0Var, m3 m3Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f19759q = j0Var;
            this.f19760r = m3Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f19759q, this.f19760r, continuation);
            aVar.f19758p = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f19757o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p0 p0Var = (p0) this.f19758p;
            r0 r0Var = r0.UNDISPATCHED;
            i.d(p0Var, (CoroutineContext) null, r0Var, new C0242a(this.f19759q, this.f19760r, null), 1, (Object) null);
            return i.d(p0Var, (CoroutineContext) null, r0Var, new b(this.f19759q, this.f19760r, null), 1, (Object) null);
        }

        public final Object invoke(p0 p0Var, Continuation<? super f2> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", i = {0, 1, 1}, l = {87, 91}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down"}, s = {"L$0", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nLongPressTextDragObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongPressTextDragObserver.kt\nandroidx/compose/foundation/text/LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,106:1\n103#2:107\n35#2,5:108\n104#2:113\n*S KotlinDebug\n*F\n+ 1 LongPressTextDragObserver.kt\nandroidx/compose/foundation/text/LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2\n*L\n92#1:107\n92#1:108,5\n92#1:113\n*E\n"})
    static final class b extends RestrictedSuspendLambda implements Function2<c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f19767o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f19768p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f19769q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ m3 f19770r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(m3 m3Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f19770r = m3Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f19770r, continuation);
            bVar.f19769q = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
        
            if (r13 == r0) goto L17;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005d -> B:18:0x0060). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.f19768p
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2c
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r12.f19767o
                t2.a0 r1 = (t2.PointerInputChange) r1
                java.lang.Object r4 = r12.f19769q
                t2.c r4 = (t2.c) r4
                kotlin.ResultKt.throwOnFailure(r13)
                r7 = r12
                goto L60
            L1b:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L23:
                java.lang.Object r1 = r12.f19769q
                t2.c r1 = (t2.c) r1
                kotlin.ResultKt.throwOnFailure(r13)
                r7 = r12
                goto L45
            L2c:
                kotlin.ResultKt.throwOnFailure(r13)
                java.lang.Object r13 = r12.f19769q
                r4 = r13
                t2.c r4 = (t2.c) r4
                r12.f19769q = r4
                r12.f19768p = r3
                r5 = 0
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r12
                java.lang.Object r13 = p001d0.e2.f(r4, r5, r6, r7, r8, r9)
                if (r13 != r0) goto L44
                goto L5f
            L44:
                r1 = r4
            L45:
                t2.a0 r13 = (t2.PointerInputChange) r13
                p0.m3 r12 = r7.f19770r
                long r4 = r13.getPosition()
                r12.a(r4)
                r4 = r1
                r1 = r13
            L52:
                r7.f19769q = r4
                r7.f19767o = r1
                r7.f19768p = r2
                r12 = 0
                java.lang.Object r13 = t2.c.D1(r4, r12, r7, r3, r12)
                if (r13 != r0) goto L60
            L5f:
                return r0
            L60:
                t2.o r13 = (t2.o) r13
                java.util.List r12 = r13.c()
                r13 = r12
                java.util.Collection r13 = (java.util.Collection) r13
                int r13 = r13.size()
                r5 = 0
            L6e:
                if (r5 >= r13) goto L8e
                java.lang.Object r6 = r12.get(r5)
                t2.a0 r6 = (t2.PointerInputChange) r6
                long r8 = r6.getId()
                long r10 = r1.getId()
                boolean r8 = t2.z.b(r8, r10)
                if (r8 == 0) goto L8b
                boolean r6 = r6.getPressed()
                if (r6 == 0) goto L8b
                goto L52
            L8b:
                int r5 = r5 + 1
                goto L6e
            L8e:
                p0.m3 r12 = r7.f19770r
                r12.d()
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.a3.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Nullable
    public static final Object g(@NotNull j0 j0Var, @NotNull m3 m3Var, @NotNull Continuation<? super Unit> continuation) {
        Object objG = q0.g(new a(j0Var, m3Var, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h(j0 j0Var, final m3 m3Var, Continuation<? super Unit> continuation) {
        Object objO = l0.o(j0Var, new Function1() { // from class: p0.w2
            public final Object invoke(Object obj) {
                return a3.i(m3Var, (e) obj);
            }
        }, new Function0() { // from class: p0.x2
            public final Object invoke() {
                return a3.j(m3Var);
            }
        }, new Function0() { // from class: p0.y2
            public final Object invoke() {
                return a3.k(m3Var);
            }
        }, new Function2() { // from class: p0.z2
            public final Object invoke(Object obj, Object obj2) {
                return a3.l(m3Var, (PointerInputChange) obj, (e) obj2);
            }
        }, continuation);
        return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(m3 m3Var, e eVar) {
        m3Var.c(eVar.getPackedValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(m3 m3Var) {
        m3Var.onStop();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(m3 m3Var) {
        m3Var.onCancel();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(m3 m3Var, PointerInputChange pointerInputChange, e eVar) {
        m3Var.b(eVar.getPackedValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m(j0 j0Var, m3 m3Var, Continuation<? super Unit> continuation) {
        Object objD = y0.d(j0Var, new b(m3Var, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }
}
