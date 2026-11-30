package androidx.compose.material;

import a0.c2;
import a0.k;
import f0.m;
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
import kotlin.i1;
import kotlin.j;
import kotlin.j1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlin.p;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.C0305u0;
import p008n1.j4;
import x3.r;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001aY\u0010\u0015\u001a\u00020\n\"\u0004\b\u0000\u0010\u0001*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a2\u0010\u001a\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0017\u001a\u00028\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0081@¢\u0006\u0004\b\u001a\u0010\u001b\u001aH\u0010\"\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040 \u0012\u0006\u0012\u0004\u0018\u00010\u00000\u001fH\u0082@¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$\"\u0004\b\u0000\u0010\u0001H\u0002¢\u0006\u0004\b%\u0010&\u001ay\u0010/\u001a\u00020\n\"\u0004\b\u0000\u0010\u0001*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2H\u0010.\u001aD\u0012\u0013\u0012\u00110'¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0013\u0012\u00110+¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(,\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00028\u00000-0\u001fH\u0001¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"", "T", "Lkotlin/Function1;", "Lc1/j1;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Lc1/i1;", "a", "(Lkotlin/jvm/functions/Function1;)Lc1/i1;", "Landroidx/compose/ui/e;", "Lc1/p;", "state", "Ld0/j1;", "orientation", "", "enabled", "reverseDirection", "Lf0/m;", "interactionSource", "startDragImmediately", "d", "(Landroidx/compose/ui/e;Lc1/p;Ld0/j1;ZZLf0/m;Z)Landroidx/compose/ui/e;", "targetValue", "", "velocity", "f", "(Lc1/p;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "Lkotlin/Function0;", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "j", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material/e;", "i", "()Landroidx/compose/material/e;", "Lx3/r;", "Lkotlin/ParameterName;", "name", "size", "Lx3/b;", "constraints", "Lkotlin/Pair;", "anchors", "h", "(Landroidx/compose/ui/e;Lc1/p;Ld0/j1;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/e;", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: androidx.compose.material.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "velocity", "", "<anonymous>", "(Lkotlinx/coroutines/p0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$anchoredDraggable$1", f = "AnchoredDraggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C0045a extends SuspendLambda implements Function3<p0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4569o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f4570p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ float f4571q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p<T> f4572r;

        /* JADX INFO: renamed from: androidx.compose.material.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$anchoredDraggable$1$1", f = "AnchoredDraggable.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
        static final class C0046a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f4573o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ p<T> f4574p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ float f4575q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0046a(p<T> pVar, float f6, Continuation<? super C0046a> continuation) {
                super(2, continuation);
                this.f4574p = pVar;
                this.f4575q = f6;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0046a(this.f4574p, this.f4575q, continuation);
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
                int i6 = this.f4573o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p<T> pVar = this.f4574p;
                    float f6 = this.f4575q;
                    this.f4573o = 1;
                    if (pVar.K(f6, this) == coroutine_suspended) {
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
        C0045a(p<T> pVar, Continuation<? super C0045a> continuation) {
            super(3, continuation);
            this.f4572r = pVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((p0) obj, ((Number) obj2).floatValue(), (Continuation<? super Unit>) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f4569o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            i.d((p0) this.f4570p, (CoroutineContext) null, (r0) null, new C0046a(this.f4572r, this.f4571q, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, float f6, Continuation<? super Unit> continuation) {
            C0045a c0045a = new C0045a(this.f4572r, continuation);
            c0045a.f4570p = p0Var;
            c0045a.f4571q = f6;
            return c0045a.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Lc1/j;", "Lc1/i1;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", i = {}, l = {691}, m = "invokeSuspend", n = {}, s = {})
    static final class b<T> extends SuspendLambda implements Function4<j, i1<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4576o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f4577p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f4578q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f4579r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p<T> f4580s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ float f4581t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p<T> pVar, float f6, Continuation<? super b> continuation) {
            super(4, continuation);
            this.f4580s = pVar;
            this.f4581t = f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(j jVar, Ref.FloatRef floatRef, float f6, float f7) {
            jVar.a(f6, f7);
            floatRef.element = f6;
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j jVar, i1<T> i1Var, T t5, Continuation<? super Unit> continuation) {
            b bVar = new b(this.f4580s, this.f4581t, continuation);
            bVar.f4577p = jVar;
            bVar.f4578q = i1Var;
            bVar.f4579r = t5;
            return bVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4576o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final j jVar = (j) this.f4577p;
                float fC = ((i1) this.f4578q).c(this.f4579r);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fZ = Float.isNaN(this.f4580s.z()) ? 0.0f : this.f4580s.z();
                    floatRef.element = fZ;
                    float f6 = this.f4581t;
                    k<Float> kVarS = this.f4580s.s();
                    Function2 function2 = new Function2() { // from class: androidx.compose.material.b
                        public final Object invoke(Object obj2, Object obj3) {
                            return a.b.d(jVar, floatRef, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f4577p = null;
                    this.f4578q = null;
                    this.f4576o = 1;
                    if (c2.j(fZ, fC, f6, kVarS, function2, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f4582o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f4583p;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f4582o = obj;
            this.f4583p |= androidx.customview.widget.a.INVALID_ID;
            return a.j(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", i = {}, l = {718}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4584o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f4585p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function0<I> f4586q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f4587r;

        /* JADX INFO: renamed from: androidx.compose.material.a$d$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0047a<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<f2> f4588a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f4589b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f4590c;

            /* JADX INFO: renamed from: androidx.compose.material.a$d$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", i = {}, l = {725}, m = "invokeSuspend", n = {}, s = {})
            static final class C0048a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f4591o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f4592p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ I f4593q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ p0 f4594r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0048a(Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, I i6, p0 p0Var, Continuation<? super C0048a> continuation) {
                    super(2, continuation);
                    this.f4592p = function2;
                    this.f4593q = i6;
                    this.f4594r = p0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0048a(this.f4592p, this.f4593q, this.f4594r, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f4591o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function2<I, Continuation<? super Unit>, Object> function2 = this.f4592p;
                        I i7 = this.f4593q;
                        this.f4591o = 1;
                        if (function2.invoke(i7, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    q0.d(this.f4594r, new kotlin.i());
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.material.a$d$a$b */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", i = {0}, l = {721}, m = "emit", n = {"latestInputs"}, s = {"L$0"})
            static final class b extends ContinuationImpl {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                Object f4595o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                Object f4596p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                /* synthetic */ Object f4597q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ C0047a<T> f4598r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                int f4599s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(C0047a<? super T> c0047a, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f4598r = c0047a;
                }

                public final Object invokeSuspend(Object obj) {
                    this.f4597q = obj;
                    this.f4599s |= androidx.customview.widget.a.INVALID_ID;
                    return this.f4598r.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0047a(Ref.ObjectRef<f2> objectRef, p0 p0Var, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2) {
                this.f4588a = objectRef;
                this.f4589b = p0Var;
                this.f4590c = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(I i6, Continuation<? super Unit> continuation) {
                b bVar;
                Object obj;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i7 = bVar.f4599s;
                    if ((i7 & androidx.customview.widget.a.INVALID_ID) != 0) {
                        bVar.f4599s = i7 - androidx.customview.widget.a.INVALID_ID;
                    } else {
                        bVar = new b(this, continuation);
                    }
                } else {
                    bVar = new b(this, continuation);
                }
                Object obj2 = bVar.f4597q;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i8 = bVar.f4599s;
                if (i8 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    f2 f2Var = (f2) this.f4588a.element;
                    if (f2Var != null) {
                        f2Var.cancel(new kotlin.i());
                        bVar.f4595o = i6;
                        bVar.f4596p = f2Var;
                        bVar.f4599s = 1;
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
                    Object obj3 = bVar.f4595o;
                    ResultKt.throwOnFailure(obj2);
                    obj = obj3;
                }
                obj = i6;
                obj = i6;
                obj = i6;
                Ref.ObjectRef<f2> objectRef = this.f4588a;
                p0 p0Var = this.f4589b;
                objectRef.element = i.d(p0Var, (CoroutineContext) null, r0.UNDISPATCHED, new C0048a(this.f4590c, obj, p0Var, null), 1, (Object) null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f4586q = function0;
            this.f4587r = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f4586q, this.f4587r, continuation);
            dVar.f4585p = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4584o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f4585p;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                zm0.i iVarP = j4.p(this.f4586q);
                C0047a c0047a = new C0047a(objectRef, p0Var, this.f4587r);
                this.f4584o = 1;
                if (iVarP.collect(c0047a, this) == coroutine_suspended) {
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
    public static final <T> i1<T> a(@NotNull Function1<? super j1<T>, Unit> function1) {
        j1 j1Var = new j1();
        function1.invoke(j1Var);
        return new MapDraggableAnchors(j1Var.b());
    }

    @NotNull
    public static final <T> androidx.compose.ui.e d(@NotNull androidx.compose.ui.e eVar, @NotNull p<T> pVar, @NotNull p001d0.j1 j1Var, boolean z5, boolean z6, @Nullable m mVar, boolean z7) {
        return C0305u0.i(eVar, pVar.getDraggableState(), j1Var, z5, mVar, z7, null, new C0045a(pVar, null), z6, 32, null);
    }

    public static /* synthetic */ androidx.compose.ui.e e(androidx.compose.ui.e eVar, p pVar, p001d0.j1 j1Var, boolean z5, boolean z6, m mVar, boolean z7, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z5 = true;
        }
        boolean z8 = z5;
        if ((i6 & 8) != 0) {
            z6 = false;
        }
        boolean z9 = z6;
        if ((i6 & 16) != 0) {
            mVar = null;
        }
        m mVar2 = mVar;
        if ((i6 & 32) != 0) {
            z7 = pVar.B();
        }
        return d(eVar, pVar, j1Var, z8, z9, mVar2, z7);
    }

    @Nullable
    public static final <T> Object f(@NotNull p<T> pVar, T t5, float f6, @NotNull Continuation<? super Unit> continuation) {
        Object objM = p.m(pVar, t5, null, new b(pVar, f6, null), continuation, 2, null);
        return objM == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM : Unit.INSTANCE;
    }

    public static /* synthetic */ Object g(p pVar, Object obj, float f6, Continuation continuation, int i6, Object obj2) {
        if ((i6 & 2) != 0) {
            f6 = pVar.y();
        }
        return f(pVar, obj, f6, continuation);
    }

    @NotNull
    public static final <T> androidx.compose.ui.e h(@NotNull androidx.compose.ui.e eVar, @NotNull p<T> pVar, @NotNull p001d0.j1 j1Var, @NotNull Function2<? super r, ? super x3.b, ? extends Pair<? extends i1<T>, ? extends T>> function2) {
        return eVar.then(new DraggableAnchorsElement(pVar, function2, j1Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> MapDraggableAnchors<T> i() {
        return new MapDraggableAnchors<>(MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <I> Object j(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f4583p;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f4583p = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f4582o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar.f4583p;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                d dVar = new d(function0, function2, null);
                cVar.f4583p = 1;
                if (q0.g(dVar, cVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (kotlin.i unused) {
        }
        return Unit.INSTANCE;
    }
}
