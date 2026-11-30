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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.j4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001JA\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0002\b\bH\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR+\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/platform/b1;", "", "Lz2/r1;", "owner", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/q2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "session", "c", "(Lz2/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/ui/platform/b1;", "parent", "Landroidx/compose/ui/platform/l2;", "<set-?>", "b", "Ln1/b2;", "()Landroidx/compose/ui/platform/l2;", "setInterceptor", "(Landroidx/compose/ui/platform/l2;)V", "interceptor", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformTextInputModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/ChainedPlatformTextInputInterceptor\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,252:1\n85#2:253\n117#2,2:254\n*S KotlinDebug\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/ChainedPlatformTextInputInterceptor\n*L\n200#1:253\n200#1:254,2\n*E\n"})
final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final b1 parent;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 interceptor;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor", f = "PlatformTextInputModifierNode.kt", i = {}, l = {219}, m = "textInputSession", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f5675o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f5677q;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f5675o = obj;
            this.f5677q |= androidx.customview.widget.a.INVALID_ID;
            return b1.this.c(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/q2;", "", "<anonymous>", "(Landroidx/compose/ui/platform/q2;)Ljava/lang/Void;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2", f = "PlatformTextInputModifierNode.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<q2, Continuation<?>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f5678o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f5679p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<q2, Continuation<?>, Object> f5680q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b1 f5681r;

        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"androidx/compose/ui/platform/b1$b$a", "Landroidx/compose/ui/platform/q2;", "Landroidx/compose/ui/platform/m2;", "request", "", "a", "(Landroidx/compose/ui/platform/m2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a implements q2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ q2 f5682a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ q2 f5683b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AtomicReference f5684c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ b1 f5685d;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.b1$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1", f = "PlatformTextInputModifierNode.kt", i = {}, l = {230}, m = "startInputMethod", n = {}, s = {})
            static final class C0062a extends ContinuationImpl {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                /* synthetic */ Object f5686o;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                int f5688q;

                C0062a(Continuation<? super C0062a> continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.f5686o = obj;
                    this.f5688q |= androidx.customview.widget.a.INVALID_ID;
                    return a.this.a(null, this);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.b1$b$a$b, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "it", "", "a", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0063b extends Lambda implements Function1<kotlinx.coroutines.p0, Unit> {

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public static final C0063b f5689l = new C0063b();

                C0063b() {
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

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f5690o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ b1 f5691p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ m2 f5692q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ q2 f5693r;

                /* JADX INFO: renamed from: androidx.compose.ui.platform.b1$b$a$c$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/l2;", "f", "()Landroidx/compose/ui/platform/l2;"}, k = 3, mv = {2, 0, 0})
                static final class C0064a extends Lambda implements Function0<l2> {

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    final /* synthetic */ b1 f5694l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0064a(b1 b1Var) {
                        super(0);
                        this.f5694l = b1Var;
                    }

                    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
                    public final l2 invoke() {
                        return this.f5694l.b();
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.ui.platform.b1$b$a$c$b, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/l2;", "interceptor", "", "<anonymous>", "(Landroidx/compose/ui/platform/l2;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3$2", f = "PlatformTextInputModifierNode.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {})
                static final class C0065b extends SuspendLambda implements Function2<l2, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    int f5695o;

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    /* synthetic */ Object f5696p;

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    final /* synthetic */ m2 f5697q;

                    /* JADX INFO: renamed from: r, reason: collision with root package name */
                    final /* synthetic */ q2 f5698r;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0065b(m2 m2Var, q2 q2Var, Continuation<? super C0065b> continuation) {
                        super(2, continuation);
                        this.f5697q = m2Var;
                        this.f5698r = q2Var;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(l2 l2Var, Continuation<? super Unit> continuation) {
                        return create(l2Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0065b c0065b = new C0065b(this.f5697q, this.f5698r, continuation);
                        c0065b.f5696p = obj;
                        return c0065b;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                    public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f5695o;
                        if (i6 == 0) {
                            ResultKt.throwOnFailure(obj);
                            l2 l2Var = (l2) this.f5696p;
                            m2 m2Var = this.f5697q;
                            q2 q2Var = this.f5698r;
                            this.f5695o = 1;
                            if (l2Var.a(m2Var, q2Var, this) == coroutine_suspended) {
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
                c(b1 b1Var, m2 m2Var, q2 q2Var, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f5691p = b1Var;
                    this.f5692q = m2Var;
                    this.f5693r = q2Var;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Unit unit, Continuation<?> continuation) {
                    return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f5691p, this.f5692q, this.f5693r, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f5690o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        zm0.i iVarP = j4.p(new C0064a(this.f5691p));
                        C0065b c0065b = new C0065b(this.f5692q, this.f5693r, null);
                        this.f5690o = 1;
                        if (zm0.k.l(iVarP, c0065b, this) == coroutine_suspended) {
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
            }

            a(q2 q2Var, AtomicReference atomicReference, b1 b1Var) {
                this.f5683b = q2Var;
                this.f5684c = atomicReference;
                this.f5685d = b1Var;
                this.f5682a = q2Var;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // androidx.compose.ui.platform.p2
            public Object a(m2 m2Var, Continuation<?> continuation) throws KotlinNothingValueException {
                C0062a c0062a;
                if (continuation instanceof C0062a) {
                    c0062a = (C0062a) continuation;
                    int i6 = c0062a.f5688q;
                    if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                        c0062a.f5688q = i6 - androidx.customview.widget.a.INVALID_ID;
                    } else {
                        c0062a = new C0062a(continuation);
                    }
                } else {
                    c0062a = new C0062a(continuation);
                }
                Object obj = c0062a.f5686o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i7 = c0062a.f5688q;
                if (i7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AtomicReference atomicReference = this.f5684c;
                    C0063b c0063b = C0063b.f5689l;
                    c cVar = new c(this.f5685d, m2Var, this.f5683b, null);
                    c0062a.f5688q = 1;
                    if (b2.o.d(atomicReference, c0063b, cVar, c0062a) == coroutine_suspended) {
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
                return this.f5682a.getCoroutineContext();
            }

            @Override // androidx.compose.ui.platform.p2
            public View getView() {
                return this.f5682a.getView();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super q2, ? super Continuation<?>, ? extends Object> function2, b1 b1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f5680q = function2;
            this.f5681r = b1Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(q2 q2Var, Continuation<?> continuation) {
            return create(q2Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f5680q, this.f5681r, continuation);
            bVar.f5679p = obj;
            return bVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f5678o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = new a((q2) this.f5679p, b2.o.a(), this.f5681r);
                Function2<q2, Continuation<?>, Object> function2 = this.f5680q;
                this.f5678o = 1;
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
    public final l2 b() {
        return (l2) this.interceptor.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object c(@NotNull z2.r1 r1Var, @NotNull Function2<? super q2, ? super Continuation<?>, ? extends Object> function2, @NotNull Continuation<?> continuation) throws KotlinNothingValueException {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f5677q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f5677q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f5675o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f5677q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            b1 b1Var = this.parent;
            b bVar = new b(function2, this, null);
            aVar.f5677q = 1;
            if (o2.c(r1Var, b1Var, bVar, aVar) == coroutine_suspended) {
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
