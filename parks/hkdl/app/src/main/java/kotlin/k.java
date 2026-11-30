package kotlin;

import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import e0.m;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import ln0.j;
import p002c0.C0334u0;
import p002c0.j1;
import z.b2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a>\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001aY\u0010\u0015\u001a\u00020\n\"\u0004\b\u0000\u0010\u0001*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a2\u0010\u001a\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0017\u001a\u00028\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0081@¢\u0006\u0004\b\u001a\u0010\u001b\u001aH\u0010\"\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040 \u0012\u0006\u0012\u0004\u0018\u00010\u00000\u001fH\u0082@¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$\"\u0004\b\u0000\u0010\u0001H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"", "T", "Lkotlin/Function1;", "Lb1/y0;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Lb1/x0;", "a", "(Lkotlin/jvm/functions/Function1;)Lb1/x0;", "Landroidx/compose/ui/Modifier;", "Lb1/q;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/j1;", "orientation", "", "enabled", "reverseDirection", "Le0/m;", "interactionSource", "startDragImmediately", "d", "(Landroidx/compose/ui/Modifier;Lb1/q;Lc0/j1;ZZLe0/m;Z)Landroidx/compose/ui/Modifier;", "targetValue", "", "velocity", "f", "(Lb1/q;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "Lkotlin/Function0;", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "i", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lb1/q2;", "h", "()Lb1/q2;", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "velocity", "", "<anonymous>", "(Lkotlinx/coroutines/p0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$anchoredDraggable$1", f = "AnchoredDraggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function3<p0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9294j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f9295k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ float f9296l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ q<T> f9297m;

        /* JADX INFO: renamed from: b1.k$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$anchoredDraggable$1$1", f = "AnchoredDraggable.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
        static final class C0131a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f9298j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ q<T> f9299k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ float f9300l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0131a(q<T> qVar, float f6, Continuation<? super C0131a> continuation) {
                super(2, continuation);
                this.f9299k = qVar;
                this.f9300l = f6;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0131a(this.f9299k, this.f9300l, continuation);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f9298j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    q<T> qVar = this.f9299k;
                    float f6 = this.f9300l;
                    this.f9298j = 1;
                    if (qVar.H(f6, this) == coroutine_suspended) {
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
        a(q<T> qVar, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f9297m = qVar;
        }

        public final Object a(p0 p0Var, float f6, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f9297m, continuation);
            aVar.f9295k = p0Var;
            aVar.f9296l = f6;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((p0) obj, ((Number) obj2).floatValue(), (Continuation) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f9294j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            i.d((p0) this.f9295k, (CoroutineContext) null, (r0) null, new C0131a(this.f9297m, this.f9296l, null), 3, (Object) null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Lb1/j;", "Lb1/x0;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", i = {}, l = {691}, m = "invokeSuspend", n = {}, s = {})
    static final class b<T> extends SuspendLambda implements Function4<j, x0<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9301j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f9302k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f9303l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f9304m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ q<T> f9305n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ float f9306o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(q<T> qVar, float f6, Continuation<? super b> continuation) {
            super(4, continuation);
            this.f9305n = qVar;
            this.f9306o = f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(j jVar, Ref.FloatRef floatRef, float f6, float f7) {
            jVar.a(f6, f7);
            floatRef.element = f6;
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j jVar, x0<T> x0Var, T t6, Continuation<? super Unit> continuation) {
            b bVar = new b(this.f9305n, this.f9306o, continuation);
            bVar.f9302k = jVar;
            bVar.f9303l = x0Var;
            bVar.f9304m = t6;
            return bVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9301j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final j jVar = (j) this.f9302k;
                float fC = ((x0) this.f9303l).c(this.f9304m);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fW = Float.isNaN(this.f9305n.w()) ? 0.0f : this.f9305n.w();
                    floatRef.element = fW;
                    float f6 = this.f9306o;
                    z.k<Float> kVarP = this.f9305n.p();
                    Function2 function2 = new Function2() { // from class: b1.l
                        public final Object invoke(Object obj2, Object obj3) {
                            return k.b.d(jVar, floatRef, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f9302k = null;
                    this.f9303l = null;
                    this.f9301j = 1;
                    if (b2.j(fW, fC, f6, kVarP, function2, this) == coroutine_suspended) {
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {}, l = {716}, m = "restartable", n = {}, s = {})
    static final class c<I> extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f9307j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f9308k;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f9307j = obj;
            this.f9308k |= Integer.MIN_VALUE;
            return k.i(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", i = {}, l = {718}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9309j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f9310k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function0<I> f9311l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f9312m;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<f2> f9313a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f9314b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f9315c;

            /* JADX INFO: renamed from: b1.k$d$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", i = {}, l = {725}, m = "invokeSuspend", n = {}, s = {})
            static final class C0132a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f9316j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f9317k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ I f9318l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                final /* synthetic */ p0 f9319m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0132a(Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, I i6, p0 p0Var, Continuation<? super C0132a> continuation) {
                    super(2, continuation);
                    this.f9317k = function2;
                    this.f9318l = i6;
                    this.f9319m = p0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0132a(this.f9317k, this.f9318l, this.f9319m, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f9316j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function2<I, Continuation<? super Unit>, Object> function2 = this.f9317k;
                        I i7 = this.f9318l;
                        this.f9316j = 1;
                        if (function2.invoke(i7, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    q0.d(this.f9319m, new i());
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", i = {0}, l = {721}, m = "emit", n = {"latestInputs"}, s = {"L$0"})
            static final class b extends ContinuationImpl {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                Object f9320j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                Object f9321k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                /* synthetic */ Object f9322l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                final /* synthetic */ a<T> f9323m;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                int f9324n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(a<? super T> aVar, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f9323m = aVar;
                }

                public final Object invokeSuspend(Object obj) {
                    this.f9322l = obj;
                    this.f9324n |= Integer.MIN_VALUE;
                    return this.f9323m.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Ref.ObjectRef<f2> objectRef, p0 p0Var, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2) {
                this.f9313a = objectRef;
                this.f9314b = p0Var;
                this.f9315c = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(I i6, Continuation<? super Unit> continuation) {
                b bVar;
                Object obj;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i7 = bVar.f9324n;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        bVar.f9324n = i7 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, continuation);
                    }
                } else {
                    bVar = new b(this, continuation);
                }
                Object obj2 = bVar.f9322l;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i8 = bVar.f9324n;
                if (i8 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    f2 f2Var = (f2) this.f9313a.element;
                    if (f2Var != null) {
                        f2Var.cancel(new i());
                        bVar.f9320j = i6;
                        bVar.f9321k = f2Var;
                        bVar.f9324n = 1;
                        if (f2Var.join(bVar) == coroutine_suspended) {
                            obj = i6;
                            obj = i6;
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = bVar.f9320j;
                    ResultKt.throwOnFailure(obj2);
                    obj = obj3;
                }
                obj = i6;
                obj = i6;
                obj = i6;
                Ref.ObjectRef<f2> objectRef = this.f9313a;
                p0 p0Var = this.f9314b;
                objectRef.element = i.d(p0Var, (CoroutineContext) null, r0.UNDISPATCHED, new C0132a(this.f9315c, obj, p0Var, null), 1, (Object) null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f9311l = function0;
            this.f9312m = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f9311l, this.f9312m, continuation);
            dVar.f9310k = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9309j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f9310k;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ln0.i iVarP = d0.p(this.f9311l);
                a aVar = new a(objectRef, p0Var, this.f9312m);
                this.f9309j = 1;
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

    public static final <T> x0<T> a(Function1<? super y0<T>, Unit> function1) {
        y0 y0Var = new y0();
        function1.invoke(y0Var);
        return new MapDraggableAnchors(y0Var.b());
    }

    public static final <T> Modifier d(Modifier modifier, q<T> qVar, j1 j1Var, boolean z6, boolean z7, m mVar, boolean z8) {
        return C0334u0.i(modifier, qVar.getDraggableState(), j1Var, z6, mVar, z8, null, new a(qVar, null), z7, 32, null);
    }

    public static /* synthetic */ Modifier e(Modifier modifier, q qVar, j1 j1Var, boolean z6, boolean z7, m mVar, boolean z8, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        boolean z9 = z6;
        if ((i6 & 8) != 0) {
            z7 = false;
        }
        boolean z10 = z7;
        if ((i6 & 16) != 0) {
            mVar = null;
        }
        m mVar2 = mVar;
        if ((i6 & 32) != 0) {
            z8 = qVar.y();
        }
        return d(modifier, qVar, j1Var, z9, z10, mVar2, z8);
    }

    public static final <T> Object f(q<T> qVar, T t6, float f6, Continuation<? super Unit> continuation) {
        Object objK = q.k(qVar, t6, null, new b(qVar, f6, null), continuation, 2, null);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    public static /* synthetic */ Object g(q qVar, Object obj, float f6, Continuation continuation, int i6, Object obj2) {
        if ((i6 & 2) != 0) {
            f6 = qVar.v();
        }
        return f(qVar, obj, f6, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> MapDraggableAnchors<T> h() {
        return new MapDraggableAnchors<>(MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <I> Object i(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f9308k;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                cVar.f9308k = i6 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f9307j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar.f9308k;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                d dVar = new d(function0, function2, null);
                cVar.f9308k = 1;
                if (q0.g(dVar, cVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (i unused) {
        }
        return Unit.INSTANCE;
    }
}
