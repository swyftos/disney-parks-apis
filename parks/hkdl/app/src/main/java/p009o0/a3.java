package p009o0;

import e2.e;
import java.util.List;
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
import p002c0.d2;
import p002c0.l0;
import p002c0.y0;
import q2.PointerInputChange;
import q2.c;
import q2.j0;
import q2.o;
import q2.z;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001c\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"Lq2/j0;", "Lo0/m3;", "observer", "", "g", "(Lq2/j0;Lo0/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "h", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a3 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/f2;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super f2>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f19916j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f19917k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ j0 f19918l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ m3 f19919m;

        /* JADX INFO: renamed from: o0.a3$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$1", f = "LongPressTextDragObserver.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
        static final class C0250a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f19920j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ j0 f19921k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ m3 f19922l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0250a(j0 j0Var, m3 m3Var, Continuation<? super C0250a> continuation) {
                super(2, continuation);
                this.f19921k = j0Var;
                this.f19922l = m3Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0250a(this.f19921k, this.f19922l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f19920j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    j0 j0Var = this.f19921k;
                    m3 m3Var = this.f19922l;
                    this.f19920j = 1;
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

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f19923j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ j0 f19924k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ m3 f19925l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(j0 j0Var, m3 m3Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f19924k = j0Var;
                this.f19925l = m3Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f19924k, this.f19925l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f19923j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    j0 j0Var = this.f19924k;
                    m3 m3Var = this.f19925l;
                    this.f19923j = 1;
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
            this.f19918l = j0Var;
            this.f19919m = m3Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f19918l, this.f19919m, continuation);
            aVar.f19917k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f19916j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p0 p0Var = (p0) this.f19917k;
            r0 r0Var = r0.UNDISPATCHED;
            i.d(p0Var, (CoroutineContext) null, r0Var, new C0250a(this.f19918l, this.f19919m, null), 1, (Object) null);
            return i.d(p0Var, (CoroutineContext) null, r0Var, new b(this.f19918l, this.f19919m, null), 1, (Object) null);
        }

        public final Object invoke(p0 p0Var, Continuation<? super f2> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lq2/c;", "", "<anonymous>", "(Lq2/c;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", i = {0, 1, 1}, l = {87, 91}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down"}, s = {"L$0", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nLongPressTextDragObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongPressTextDragObserver.kt\nandroidx/compose/foundation/text/LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,106:1\n103#2:107\n35#2,5:108\n104#2:113\n*S KotlinDebug\n*F\n+ 1 LongPressTextDragObserver.kt\nandroidx/compose/foundation/text/LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2\n*L\n92#1:107\n92#1:108,5\n92#1:113\n*E\n"})
    static final class b extends RestrictedSuspendLambda implements Function2<c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f19926j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f19927k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f19928l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ m3 f19929m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(m3 m3Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f19929m = m3Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f19929m, continuation);
            bVar.f19928l = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
        
            if (r13 == r0) goto L17;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005d -> B:18:0x0060). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            b bVar;
            c cVar;
            c cVar2;
            PointerInputChange pointerInputChange;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f19927k;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                c cVar3 = (c) this.f19928l;
                this.f19928l = cVar3;
                this.f19927k = 1;
                bVar = this;
                obj = d2.f(cVar3, false, null, bVar, 2, null);
                if (obj != coroutine_suspended) {
                    cVar = cVar3;
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                cVar = (c) this.f19928l;
                ResultKt.throwOnFailure(obj);
                bVar = this;
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pointerInputChange = (PointerInputChange) this.f19926j;
                cVar2 = (c) this.f19928l;
                ResultKt.throwOnFailure(obj);
                bVar = this;
            }
            List<PointerInputChange> listC = ((o) obj).c();
            int size = listC.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    bVar.f19929m.d();
                    return Unit.INSTANCE;
                }
                PointerInputChange pointerInputChange2 = listC.get(i7);
                if (z.b(pointerInputChange2.getId(), pointerInputChange.getId()) && pointerInputChange2.getPressed()) {
                    break;
                }
                i7++;
            }
            bVar.f19928l = cVar2;
            bVar.f19926j = pointerInputChange;
            bVar.f19927k = 2;
            obj = c.p1(cVar2, null, bVar, 1, null);
            PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
            bVar.f19929m.a(pointerInputChange3.getPosition());
            cVar2 = cVar;
            pointerInputChange = pointerInputChange3;
            bVar.f19928l = cVar2;
            bVar.f19926j = pointerInputChange;
            bVar.f19927k = 2;
            obj = c.p1(cVar2, null, bVar, 1, null);
        }
    }

    public static final Object g(j0 j0Var, m3 m3Var, Continuation<? super Unit> continuation) {
        Object objG = q0.g(new a(j0Var, m3Var, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h(j0 j0Var, final m3 m3Var, Continuation<? super Unit> continuation) {
        Object objO = l0.o(j0Var, new Function1() { // from class: o0.w2
            public final Object invoke(Object obj) {
                return a3.i(m3Var, (e) obj);
            }
        }, new Function0() { // from class: o0.x2
            public final Object invoke() {
                return a3.j(m3Var);
            }
        }, new Function0() { // from class: o0.y2
            public final Object invoke() {
                return a3.k(m3Var);
            }
        }, new Function2() { // from class: o0.z2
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
