package androidx.compose.material3.internal;

import a0.c2;
import a0.k;
import j1.e1;
import j1.f1;
import j1.r;
import j1.s;
import j1.x;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import p008n1.j4;
import zm0.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\u000e\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u000b\u001a\u00028\u00002\b\b\u0002\u0010\r\u001a\u00020\fH\u0080@¢\u0006\u0004\b\u000e\u0010\u000f\u001aH\u0010\u0016\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0013H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018\"\u0004\b\u0000\u0010\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001ay\u0010'\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u0001*\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u001e\u001a\u00020\u001d2H\u0010&\u001aD\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110#¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b($\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00028\u00000%0\u0013H\u0000¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"", "T", "Lkotlin/Function1;", "Lj1/f1;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Lj1/e1;", "a", "(Lkotlin/jvm/functions/Function1;)Lj1/e1;", "Lj1/x;", "targetValue", "", "velocity", "d", "(Lj1/x;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "Lkotlin/Function0;", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "g", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material3/internal/f;", "f", "()Landroidx/compose/material3/internal/f;", "Landroidx/compose/ui/e;", "state", "Ld0/j1;", "orientation", "Lx3/r;", "Lkotlin/ParameterName;", "name", "size", "Lx3/b;", "constraints", "Lkotlin/Pair;", "anchors", "e", "(Landroidx/compose/ui/e;Lj1/x;Ld0/j1;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/e;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Lj1/s;", "Lj1/e1;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", i = {}, l = {682}, m = "invokeSuspend", n = {}, s = {})
    static final class a<T> extends SuspendLambda implements Function4<s, e1<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4725o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f4726p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f4727q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f4728r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ x<T> f4729s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ float f4730t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x<T> xVar, float f6, Continuation<? super a> continuation) {
            super(4, continuation);
            this.f4729s = xVar;
            this.f4730t = f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(s sVar, Ref.FloatRef floatRef, float f6, float f7) {
            sVar.a(f6, f7);
            floatRef.element = f6;
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, e1<T> e1Var, T t5, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f4729s, this.f4730t, continuation);
            aVar.f4726p = sVar;
            aVar.f4727q = e1Var;
            aVar.f4728r = t5;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4725o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final s sVar = (s) this.f4726p;
                float fC = ((e1) this.f4727q).c(this.f4728r);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fX = Float.isNaN(this.f4729s.x()) ? 0.0f : this.f4729s.x();
                    floatRef.element = fX;
                    float f6 = this.f4730t;
                    k kVar = (k) this.f4729s.q().invoke();
                    Function2 function2 = new Function2() { // from class: androidx.compose.material3.internal.a
                        public final Object invoke(Object obj2, Object obj3) {
                            return b.a.d(sVar, floatRef, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f4726p = null;
                    this.f4727q = null;
                    this.f4725o = 1;
                    if (c2.j(fX, fC, f6, kVar, function2, this) == coroutine_suspended) {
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
    static final class C0051b<I> extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f4731o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f4732p;

        C0051b(Continuation<? super C0051b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f4731o = obj;
            this.f4732p |= androidx.customview.widget.a.INVALID_ID;
            return b.g(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", i = {}, l = {708}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4733o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f4734p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function0<I> f4735q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f4736r;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<f2> f4737a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f4738b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f4739c;

            /* JADX INFO: renamed from: androidx.compose.material3.internal.b$c$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", i = {}, l = {715}, m = "invokeSuspend", n = {}, s = {})
            static final class C0052a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f4740o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f4741p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ I f4742q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ p0 f4743r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0052a(Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, I i6, p0 p0Var, Continuation<? super C0052a> continuation) {
                    super(2, continuation);
                    this.f4741p = function2;
                    this.f4742q = i6;
                    this.f4743r = p0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0052a(this.f4741p, this.f4742q, this.f4743r, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f4740o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function2<I, Continuation<? super Unit>, Object> function2 = this.f4741p;
                        I i7 = this.f4742q;
                        this.f4740o = 1;
                        if (function2.invoke(i7, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    q0.d(this.f4743r, new r());
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.material3.internal.b$c$a$b, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", i = {0}, l = {711}, m = "emit", n = {"latestInputs"}, s = {"L$0"})
            static final class C0053b extends ContinuationImpl {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                Object f4744o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                Object f4745p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                /* synthetic */ Object f4746q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ a<T> f4747r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                int f4748s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0053b(a<? super T> aVar, Continuation<? super C0053b> continuation) {
                    super(continuation);
                    this.f4747r = aVar;
                }

                public final Object invokeSuspend(Object obj) {
                    this.f4746q = obj;
                    this.f4748s |= androidx.customview.widget.a.INVALID_ID;
                    return this.f4747r.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Ref.ObjectRef<f2> objectRef, p0 p0Var, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2) {
                this.f4737a = objectRef;
                this.f4738b = p0Var;
                this.f4739c = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(I i6, Continuation<? super Unit> continuation) {
                C0053b c0053b;
                Object obj;
                if (continuation instanceof C0053b) {
                    c0053b = (C0053b) continuation;
                    int i7 = c0053b.f4748s;
                    if ((i7 & androidx.customview.widget.a.INVALID_ID) != 0) {
                        c0053b.f4748s = i7 - androidx.customview.widget.a.INVALID_ID;
                    } else {
                        c0053b = new C0053b(this, continuation);
                    }
                } else {
                    c0053b = new C0053b(this, continuation);
                }
                Object obj2 = c0053b.f4746q;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i8 = c0053b.f4748s;
                if (i8 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    f2 f2Var = (f2) this.f4737a.element;
                    if (f2Var != null) {
                        f2Var.cancel(new r());
                        c0053b.f4744o = i6;
                        c0053b.f4745p = f2Var;
                        c0053b.f4748s = 1;
                        if (f2Var.join(c0053b) == coroutine_suspended) {
                            obj = i6;
                            obj = i6;
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = c0053b.f4744o;
                    ResultKt.throwOnFailure(obj2);
                    obj = obj3;
                }
                obj = i6;
                obj = i6;
                obj = i6;
                Ref.ObjectRef<f2> objectRef = this.f4737a;
                p0 p0Var = this.f4738b;
                objectRef.element = i.d(p0Var, (CoroutineContext) null, r0.UNDISPATCHED, new C0052a(this.f4739c, obj, p0Var, null), 1, (Object) null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f4735q = function0;
            this.f4736r = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f4735q, this.f4736r, continuation);
            cVar.f4734p = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4733o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f4734p;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                zm0.i iVarP = j4.p(this.f4735q);
                a aVar = new a(objectRef, p0Var, this.f4736r);
                this.f4733o = 1;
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

    @NotNull
    public static final <T> e1<T> a(@NotNull Function1<? super f1<T>, Unit> function1) {
        f1 f1Var = new f1();
        function1.invoke(f1Var);
        return new MapDraggableAnchors(f1Var.b());
    }

    @Nullable
    public static final <T> Object d(@NotNull x<T> xVar, T t5, float f6, @NotNull Continuation<? super Unit> continuation) {
        Object objK = x.k(xVar, t5, null, new a(xVar, f6, null), continuation, 2, null);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    @NotNull
    public static final <T> androidx.compose.ui.e e(@NotNull androidx.compose.ui.e eVar, @NotNull x<T> xVar, @NotNull j1 j1Var, @NotNull Function2<? super x3.r, ? super x3.b, ? extends Pair<? extends e1<T>, ? extends T>> function2) {
        return eVar.then(new DraggableAnchorsElement(xVar, function2, j1Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> MapDraggableAnchors<T> f() {
        return new MapDraggableAnchors<>(MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <I> Object g(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        C0051b c0051b;
        if (continuation instanceof C0051b) {
            c0051b = (C0051b) continuation;
            int i6 = c0051b.f4732p;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0051b.f4732p = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0051b = new C0051b(continuation);
            }
        } else {
            c0051b = new C0051b(continuation);
        }
        Object obj = c0051b.f4731o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c0051b.f4732p;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                c cVar = new c(function0, function2, null);
                c0051b.f4732p = 1;
                if (q0.g(cVar, c0051b) == coroutine_suspended) {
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
