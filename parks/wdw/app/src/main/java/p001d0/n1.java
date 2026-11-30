package p001d0;

import a0.c2;
import a0.k;
import androidx.compose.foundation.r1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a,\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0007\u0010\b\u001a\u001e\u0010\f\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ld0/z1;", "", "value", "La0/k;", "animationSpec", "a", "(Ld0/z1;FLa0/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Ld0/z1;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/r1;", "scrollPriority", "", "c", "(Ld0/z1;Landroidx/compose/foundation/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class n1 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", f = "ScrollExtensions.kt", i = {0}, l = {40}, m = "animateScrollBy", n = {"previousValue"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10653o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f10654p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10655q;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10654p = obj;
            this.f10655q |= androidx.customview.widget.a.INVALID_ID;
            return n1.a(null, 0.0f, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/q1;", "", "<anonymous>", "(Ld0/q1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2", f = "ScrollExtensions.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<q1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10656o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10657p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f10658q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<Float> f10659r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f10660s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f6, k<Float> kVar, Ref.FloatRef floatRef, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f10658q = f6;
            this.f10659r = kVar;
            this.f10660s = floatRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(Ref.FloatRef floatRef, q1 q1Var, float f6, float f7) {
            float f8 = floatRef.element;
            floatRef.element = f8 + q1Var.e(f6 - f8);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f10658q, this.f10659r, this.f10660s, continuation);
            bVar.f10657p = obj;
            return bVar;
        }

        public final Object invoke(q1 q1Var, Continuation<? super Unit> continuation) {
            return create(q1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10656o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final q1 q1Var = (q1) this.f10657p;
                float f6 = this.f10658q;
                k<Float> kVar = this.f10659r;
                final Ref.FloatRef floatRef = this.f10660s;
                Function2 function2 = new Function2() { // from class: d0.o1
                    public final Object invoke(Object obj2, Object obj3) {
                        return n1.b.b(floatRef, q1Var, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.f10656o = 1;
                if (c2.m(0.0f, f6, 0.0f, kVar, function2, this, 4, null) == coroutine_suspended) {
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
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", f = "ScrollExtensions.kt", i = {0}, l = {83}, m = "scrollBy", n = {"consumed"}, s = {"L$0"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10661o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f10662p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10663q;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10662p = obj;
            this.f10663q |= androidx.customview.widget.a.INVALID_ID;
            return n1.b(null, 0.0f, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/q1;", "", "<anonymous>", "(Ld0/q1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$scrollBy$2", f = "ScrollExtensions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<q1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10664o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10665p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f10666q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ float f10667r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Ref.FloatRef floatRef, float f6, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f10666q = floatRef;
            this.f10667r = f6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f10666q, this.f10667r, continuation);
            dVar.f10665p = obj;
            return dVar;
        }

        public final Object invoke(q1 q1Var, Continuation<? super Unit> continuation) {
            return create(q1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f10664o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            q1 q1Var = (q1) this.f10665p;
            this.f10666q.element = q1Var.e(this.f10667r);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/q1;", "", "<anonymous>", "(Ld0/q1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$stopScroll$2", f = "ScrollExtensions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<q1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10668o;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(continuation);
        }

        public final Object invoke(q1 q1Var, Continuation<? super Unit> continuation) {
            return create(q1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f10668o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public static final Object a(@NotNull z1 z1Var, float f6, @NotNull k<Float> kVar, @NotNull Continuation<? super Float> continuation) {
        a aVar;
        Ref.FloatRef floatRef;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f10655q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f10655q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        a aVar2 = aVar;
        Object obj = aVar2.f10654p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar2.f10655q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            b bVar = new b(f6, kVar, floatRef2, null);
            aVar2.f10653o = floatRef2;
            aVar2.f10655q = 1;
            if (z1.a(z1Var, null, bVar, aVar2, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            floatRef = floatRef2;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) aVar2.f10653o;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxFloat(floatRef.element);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public static final Object b(@NotNull z1 z1Var, float f6, @NotNull Continuation<? super Float> continuation) {
        c cVar;
        Ref.FloatRef floatRef;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f10663q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f10663q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        c cVar2 = cVar;
        Object obj = cVar2.f10662p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar2.f10663q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            d dVar = new d(floatRef2, f6, null);
            cVar2.f10661o = floatRef2;
            cVar2.f10663q = 1;
            if (z1.a(z1Var, null, dVar, cVar2, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            floatRef = floatRef2;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) cVar2.f10661o;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxFloat(floatRef.element);
    }

    @Nullable
    public static final Object c(@NotNull z1 z1Var, @NotNull r1 r1Var, @NotNull Continuation<? super Unit> continuation) {
        Object objScroll = z1Var.scroll(r1Var, new e(null), continuation);
        return objScroll == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScroll : Unit.INSTANCE;
    }

    public static /* synthetic */ Object d(z1 z1Var, r1 r1Var, Continuation continuation, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            r1Var = r1.Default;
        }
        return c(z1Var, r1Var, continuation);
    }
}
