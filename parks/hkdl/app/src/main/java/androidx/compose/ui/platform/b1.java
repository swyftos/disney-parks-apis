package androidx.compose.ui.platform;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001JA\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0002\b\bH\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR+\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/platform/b1;", "", "Lw2/r1;", "owner", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/o2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "session", "c", "(Lw2/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/ui/platform/b1;", "parent", "Landroidx/compose/ui/platform/j2;", "<set-?>", "b", "Lk1/o1;", "()Landroidx/compose/ui/platform/j2;", "setInterceptor", "(Landroidx/compose/ui/platform/j2;)V", "interceptor", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformTextInputModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/ChainedPlatformTextInputInterceptor\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,252:1\n85#2:253\n117#2,2:254\n*S KotlinDebug\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/ChainedPlatformTextInputInterceptor\n*L\n200#1:253\n200#1:254,2\n*E\n"})
final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b1 parent;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 interceptor;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor", f = "PlatformTextInputModifierNode.kt", i = {}, l = {219}, m = "textInputSession", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f5620j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f5622l;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f5620j = obj;
            this.f5622l |= Integer.MIN_VALUE;
            return b1.this.c(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/o2;", "", "<anonymous>", "(Landroidx/compose/ui/platform/o2;)Ljava/lang/Void;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2", f = "PlatformTextInputModifierNode.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<o2, Continuation<?>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f5623j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f5624k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<o2, Continuation<?>, Object> f5625l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ b1 f5626m;

        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"androidx/compose/ui/platform/b1$b$a", "Landroidx/compose/ui/platform/o2;", "Landroidx/compose/ui/platform/k2;", "request", "", "a", "(Landroidx/compose/ui/platform/k2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a implements o2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ o2 f5627a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o2 f5628b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AtomicReference f5629c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ b1 f5630d;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.b1$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1", f = "PlatformTextInputModifierNode.kt", i = {}, l = {230}, m = "startInputMethod", n = {}, s = {})
            static final class C0065a extends ContinuationImpl {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                /* synthetic */ Object f5631j;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                int f5633l;

                C0065a(Continuation<? super C0065a> continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.f5631j = obj;
                    this.f5633l |= Integer.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.b1$b$a$b, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "it", "", "a", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0066b extends Lambda implements Function1<kotlinx.coroutines.p0, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C0066b f5634a = new C0066b();

                C0066b() {
                    super(1);
                }

                public final void a(kotlinx.coroutines.p0 p0Var) {
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((kotlinx.coroutines.p0) obj);
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3", f = "PlatformTextInputModifierNode.kt", i = {}, l = {237}, m = "invokeSuspend", n = {}, s = {})
            static final class c extends SuspendLambda implements Function2<Unit, Continuation<?>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f5635j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ b1 f5636k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ k2 f5637l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                final /* synthetic */ o2 f5638m;

                /* JADX INFO: renamed from: androidx.compose.ui.platform.b1$b$a$c$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/j2;", "a", "()Landroidx/compose/ui/platform/j2;"}, k = 3, mv = {2, 0, 0})
                static final class C0067a extends Lambda implements Function0<j2> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ b1 f5639a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0067a(b1 b1Var) {
                        super(0);
                        this.f5639a = b1Var;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final j2 invoke() {
                        return this.f5639a.b();
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.ui.platform.b1$b$a$c$b, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/j2;", "interceptor", "", "<anonymous>", "(Landroidx/compose/ui/platform/j2;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3$2", f = "PlatformTextInputModifierNode.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {})
                static final class C0068b extends SuspendLambda implements Function2<j2, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    int f5640j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    /* synthetic */ Object f5641k;

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    final /* synthetic */ k2 f5642l;

                    /* JADX INFO: renamed from: m, reason: collision with root package name */
                    final /* synthetic */ o2 f5643m;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0068b(k2 k2Var, o2 o2Var, Continuation<? super C0068b> continuation) {
                        super(2, continuation);
                        this.f5642l = k2Var;
                        this.f5643m = o2Var;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(j2 j2Var, Continuation<? super Unit> continuation) {
                        return create(j2Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0068b c0068b = new C0068b(this.f5642l, this.f5643m, continuation);
                        c0068b.f5641k = obj;
                        return c0068b;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                    public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f5640j;
                        if (i6 == 0) {
                            ResultKt.throwOnFailure(obj);
                            j2 j2Var = (j2) this.f5641k;
                            k2 k2Var = this.f5642l;
                            o2 o2Var = this.f5643m;
                            this.f5640j = 1;
                            if (j2Var.a(k2Var, o2Var, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i6 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        throw new KotlinNothingValueException();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(b1 b1Var, k2 k2Var, o2 o2Var, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f5636k = b1Var;
                    this.f5637l = k2Var;
                    this.f5638m = o2Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f5636k, this.f5637l, this.f5638m, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f5635j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i iVarP = androidx.compose.runtime.d0.p(new C0067a(this.f5636k));
                        C0068b c0068b = new C0068b(this.f5637l, this.f5638m, null);
                        this.f5635j = 1;
                        if (ln0.k.l(iVarP, c0068b, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new IllegalStateException("Interceptors flow should never terminate.");
                }

                public final Object invoke(Unit unit, Continuation<?> continuation) {
                    return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            a(o2 o2Var, AtomicReference atomicReference, b1 b1Var) {
                this.f5628b = o2Var;
                this.f5629c = atomicReference;
                this.f5630d = b1Var;
                this.f5627a = o2Var;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // androidx.compose.ui.platform.n2
            public Object a(k2 k2Var, Continuation<?> continuation) throws KotlinNothingValueException {
                C0065a c0065a;
                if (continuation instanceof C0065a) {
                    c0065a = (C0065a) continuation;
                    int i6 = c0065a.f5633l;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c0065a.f5633l = i6 - Integer.MIN_VALUE;
                    } else {
                        c0065a = new C0065a(continuation);
                    }
                } else {
                    c0065a = new C0065a(continuation);
                }
                Object obj = c0065a.f5631j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i7 = c0065a.f5633l;
                if (i7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AtomicReference atomicReference = this.f5629c;
                    C0066b c0066b = C0066b.f5634a;
                    c cVar = new c(this.f5630d, k2Var, this.f5628b, null);
                    c0065a.f5633l = 1;
                    if (y1.o.d(atomicReference, c0066b, cVar, c0065a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            public CoroutineContext getCoroutineContext() {
                return this.f5627a.getCoroutineContext();
            }

            @Override // androidx.compose.ui.platform.n2
            public View getView() {
                return this.f5627a.getView();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super o2, ? super Continuation<?>, ? extends Object> function2, b1 b1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f5625l = function2;
            this.f5626m = b1Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(o2 o2Var, Continuation<?> continuation) {
            return create(o2Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f5625l, this.f5626m, continuation);
            bVar.f5624k = obj;
            return bVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f5623j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = new a((o2) this.f5624k, y1.o.a(), this.f5626m);
                Function2<o2, Continuation<?>, Object> function2 = this.f5625l;
                this.f5623j = 1;
                if (function2.invoke(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j2 b() {
        return (j2) this.interceptor.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(w2.r1 r1Var, Function2<? super o2, ? super Continuation<?>, ? extends Object> function2, Continuation<?> continuation) throws KotlinNothingValueException {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f5622l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f5622l = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f5620j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f5622l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            b1 b1Var = this.parent;
            b bVar = new b(function2, this, null);
            aVar.f5622l = 1;
            if (m2.c(r1Var, b1Var, bVar, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
