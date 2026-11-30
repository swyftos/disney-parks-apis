package androidx.compose.material3.internal;

import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import h1.e1;
import h1.f1;
import h1.r;
import h1.s;
import h1.x;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import ln0.j;
import p002c0.j1;
import z.b2;
import z.k;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\u000e\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u000b\u001a\u00028\u00002\b\b\u0002\u0010\r\u001a\u00020\fH\u0080@¢\u0006\u0004\b\u000e\u0010\u000f\u001aH\u0010\u0016\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0013H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018\"\u0004\b\u0000\u0010\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001ay\u0010'\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u0001*\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u001e\u001a\u00020\u001d2H\u0010&\u001aD\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110#¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b($\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00028\u00000%0\u0013H\u0000¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"", "T", "Lkotlin/Function1;", "Lh1/f1;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Lh1/e1;", "a", "(Lkotlin/jvm/functions/Function1;)Lh1/e1;", "Lh1/x;", "targetValue", "", "velocity", "d", "(Lh1/x;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "Lkotlin/Function0;", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "g", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material3/internal/f;", "f", "()Landroidx/compose/material3/internal/f;", "Landroidx/compose/ui/Modifier;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/j1;", "orientation", "Lu3/r;", "Lkotlin/ParameterName;", "name", "size", "Lu3/b;", "constraints", "Lkotlin/Pair;", "anchors", "e", "(Landroidx/compose/ui/Modifier;Lh1/x;Lc0/j1;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/Modifier;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Lh1/s;", "Lh1/e1;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", i = {}, l = {682}, m = "invokeSuspend", n = {}, s = {})
    static final class a<T> extends SuspendLambda implements Function4<s, e1<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f4472j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f4473k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f4474l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f4475m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ x<T> f4476n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ float f4477o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x<T> xVar, float f6, Continuation<? super a> continuation) {
            super(4, continuation);
            this.f4476n = xVar;
            this.f4477o = f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(s sVar, Ref.FloatRef floatRef, float f6, float f7) {
            sVar.a(f6, f7);
            floatRef.element = f6;
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, e1<T> e1Var, T t6, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f4476n, this.f4477o, continuation);
            aVar.f4473k = sVar;
            aVar.f4474l = e1Var;
            aVar.f4475m = t6;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4472j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final s sVar = (s) this.f4473k;
                float fC = ((e1) this.f4474l).c(this.f4475m);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fX = Float.isNaN(this.f4476n.x()) ? 0.0f : this.f4476n.x();
                    floatRef.element = fX;
                    float f6 = this.f4477o;
                    k kVar = (k) this.f4476n.q().invoke();
                    Function2 function2 = new Function2() { // from class: androidx.compose.material3.internal.a
                        public final Object invoke(Object obj2, Object obj3) {
                            return b.a.d(sVar, floatRef, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f4473k = null;
                    this.f4474l = null;
                    this.f4472j = 1;
                    if (b2.j(fX, fC, f6, kVar, function2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* JADX INFO: renamed from: androidx.compose.material3.internal.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {}, l = {706}, m = "restartable", n = {}, s = {})
    static final class C0049b<I> extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f4478j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f4479k;

        C0049b(Continuation<? super C0049b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f4478j = obj;
            this.f4479k |= Integer.MIN_VALUE;
            return b.g(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", i = {}, l = {708}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f4480j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f4481k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function0<I> f4482l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f4483m;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<f2> f4484a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f4485b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f4486c;

            /* JADX INFO: renamed from: androidx.compose.material3.internal.b$c$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", i = {}, l = {715}, m = "invokeSuspend", n = {}, s = {})
            static final class C0050a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f4487j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f4488k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ I f4489l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                final /* synthetic */ p0 f4490m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0050a(Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, I i6, p0 p0Var, Continuation<? super C0050a> continuation) {
                    super(2, continuation);
                    this.f4488k = function2;
                    this.f4489l = i6;
                    this.f4490m = p0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0050a(this.f4488k, this.f4489l, this.f4490m, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f4487j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function2<I, Continuation<? super Unit>, Object> function2 = this.f4488k;
                        I i7 = this.f4489l;
                        this.f4487j = 1;
                        if (function2.invoke(i7, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    q0.d(this.f4490m, new r());
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.material3.internal.b$c$a$b, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", i = {0}, l = {711}, m = "emit", n = {"latestInputs"}, s = {"L$0"})
            static final class C0051b extends ContinuationImpl {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                Object f4491j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                Object f4492k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                /* synthetic */ Object f4493l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                final /* synthetic */ a<T> f4494m;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                int f4495n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0051b(a<? super T> aVar, Continuation<? super C0051b> continuation) {
                    super(continuation);
                    this.f4494m = aVar;
                }

                public final Object invokeSuspend(Object obj) {
                    this.f4493l = obj;
                    this.f4495n |= Integer.MIN_VALUE;
                    return this.f4494m.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Ref.ObjectRef<f2> objectRef, p0 p0Var, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2) {
                this.f4484a = objectRef;
                this.f4485b = p0Var;
                this.f4486c = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(I i6, Continuation<? super Unit> continuation) {
                C0051b c0051b;
                Object obj;
                if (continuation instanceof C0051b) {
                    c0051b = (C0051b) continuation;
                    int i7 = c0051b.f4495n;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        c0051b.f4495n = i7 - Integer.MIN_VALUE;
                    } else {
                        c0051b = new C0051b(this, continuation);
                    }
                } else {
                    c0051b = new C0051b(this, continuation);
                }
                Object obj2 = c0051b.f4493l;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i8 = c0051b.f4495n;
                if (i8 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    f2 f2Var = (f2) this.f4484a.element;
                    if (f2Var != null) {
                        f2Var.cancel(new r());
                        c0051b.f4491j = i6;
                        c0051b.f4492k = f2Var;
                        c0051b.f4495n = 1;
                        if (f2Var.join(c0051b) == coroutine_suspended) {
                            obj = i6;
                            obj = i6;
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = c0051b.f4491j;
                    ResultKt.throwOnFailure(obj2);
                    obj = obj3;
                }
                obj = i6;
                obj = i6;
                obj = i6;
                Ref.ObjectRef<f2> objectRef = this.f4484a;
                p0 p0Var = this.f4485b;
                objectRef.element = i.d(p0Var, (CoroutineContext) null, r0.UNDISPATCHED, new C0050a(this.f4486c, obj, p0Var, null), 1, (Object) null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f4482l = function0;
            this.f4483m = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f4482l, this.f4483m, continuation);
            cVar.f4481k = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4480j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f4481k;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ln0.i iVarP = d0.p(this.f4482l);
                a aVar = new a(objectRef, p0Var, this.f4483m);
                this.f4480j = 1;
                if (iVarP.collect(aVar, this) == coroutine_suspended) {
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

    public static final <T> e1<T> a(Function1<? super f1<T>, Unit> function1) {
        f1 f1Var = new f1();
        function1.invoke(f1Var);
        return new MapDraggableAnchors(f1Var.b());
    }

    public static final <T> Object d(x<T> xVar, T t6, float f6, Continuation<? super Unit> continuation) {
        Object objK = x.k(xVar, t6, null, new a(xVar, f6, null), continuation, 2, null);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    public static final <T> Modifier e(Modifier modifier, x<T> xVar, j1 j1Var, Function2<? super u3.r, ? super u3.b, ? extends Pair<? extends e1<T>, ? extends T>> function2) {
        return modifier.then(new DraggableAnchorsElement(xVar, function2, j1Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> MapDraggableAnchors<T> f() {
        return new MapDraggableAnchors<>(MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <I> Object g(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        C0049b c0049b;
        if (continuation instanceof C0049b) {
            c0049b = (C0049b) continuation;
            int i6 = c0049b.f4479k;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c0049b.f4479k = i6 - Integer.MIN_VALUE;
            } else {
                c0049b = new C0049b(continuation);
            }
        } else {
            c0049b = new C0049b(continuation);
        }
        Object obj = c0049b.f4478j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c0049b.f4479k;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                c cVar = new c(function0, function2, null);
                c0049b.f4479k = 1;
                if (q0.g(cVar, c0049b) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (r unused) {
        }
        return Unit.INSTANCE;
    }
}
