package d9;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aJ\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002-\u0010\u0007\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lkotlin/Function2;", "Ld9/z0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lzm0/i;", "a", "(Lkotlin/jvm/functions/Function2;)Lzm0/i;", "paging-common_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class y0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lzm0/j;", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1", f = "SimpleChannelFlow.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
    static final class a<T> extends SuspendLambda implements Function2<zm0.j<? super T>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ Function2<z0<T>, Continuation<? super Unit>, Object> q;

        /* JADX INFO: renamed from: d9.y0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1", f = "SimpleChannelFlow.kt", i = {0, 1}, l = {67, 68}, m = "invokeSuspend", n = {"producer", "producer"}, s = {"L$0", "L$0"})
        static final class C0176a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            Object o;
            int p;
            private /* synthetic */ Object q;
            final /* synthetic */ zm0.j<T> r;
            final /* synthetic */ Function2<z0<T>, Continuation<? super Unit>, Object> s;

            /* JADX INFO: renamed from: d9.y0$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1", f = "SimpleChannelFlow.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
            static final class C0177a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int o;
                final /* synthetic */ ym0.g<T> p;
                final /* synthetic */ Function2<z0<T>, Continuation<? super Unit>, Object> q;

                /* JADX INFO: renamed from: d9.y0$a$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1$1", f = "SimpleChannelFlow.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
                static final class C0178a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                    int o;
                    private /* synthetic */ Object p;
                    final /* synthetic */ ym0.g<T> q;
                    final /* synthetic */ Function2<z0<T>, Continuation<? super Unit>, Object> r;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0178a(ym0.g<T> gVar, Function2<? super z0<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0178a> continuation) {
                        super(2, continuation);
                        this.q = gVar;
                        this.r = function2;
                    }

                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        C0178a c0178a = new C0178a(this.q, this.r, continuation);
                        c0178a.p = obj;
                        return c0178a;
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.o;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            a1 a1Var = new a1((kotlinx.coroutines.p0) this.p, this.q);
                            Function2<z0<T>, Continuation<? super Unit>, Object> function2 = this.r;
                            this.o = 1;
                            if (function2.invoke(a1Var, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        return Unit.INSTANCE;
                    }

                    @Nullable
                    public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
                        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0177a(ym0.g<T> gVar, Function2<? super z0<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0177a> continuation) {
                    super(2, continuation);
                    this.p = gVar;
                    this.q = function2;
                }

                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C0177a(this.p, this.q, continuation);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.o;
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            C0178a c0178a = new C0178a(this.p, this.q, null);
                            this.o = 1;
                            if (kotlinx.coroutines.q0.g(c0178a, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        ym0.y.a.a(this.p, (Throwable) null, 1, (Object) null);
                    } catch (Throwable th2) {
                        this.p.o(th2);
                    }
                    return Unit.INSTANCE;
                }

                @Nullable
                public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0176a(zm0.j<? super T> jVar, Function2<? super z0<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0176a> continuation) {
                super(2, continuation);
                this.r = jVar;
                this.s = function2;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                C0176a c0176a = new C0176a(this.r, this.s, continuation);
                c0176a.q = obj;
                return c0176a;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x005f  */
            /* JADX WARN: Code duplicated, block: B:18:0x006b  */
            /* JADX WARN: Code duplicated, block: B:21:0x007e  */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x007b, code lost:
            
                if (r6.emit(r13, r12) == r0) goto L20;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x007b -> B:7:0x001a). Please report as a decompilation issue!!! */
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(@NotNull Object obj) {
                f2 f2VarD;
                ym0.i it;
                f2 f2Var;
                ym0.i iVar;
                Object objB;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.p;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.q;
                    ym0.g gVarB = ym0.j.b(0, (ym0.a) null, (Function1) null, 6, (Object) null);
                    f2VarD = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0177a(gVarB, this.s, null), 3, (Object) null);
                    it = gVarB.iterator();
                    this.q = f2VarD;
                    this.o = it;
                    this.p = 1;
                    objB = it.b(this);
                    if (objB != coroutine_suspended) {
                        f2 f2Var2 = f2VarD;
                        iVar = it;
                        obj = objB;
                        f2Var = f2Var2;
                        if (!((Boolean) obj).booleanValue()) {
                            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                            return Unit.INSTANCE;
                        }
                        Object next = iVar.next();
                        zm0.j<T> jVar = this.r;
                        this.q = f2Var;
                        this.o = iVar;
                        this.p = 2;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    iVar = (ym0.i) this.o;
                    f2Var = (f2) this.q;
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                        return Unit.INSTANCE;
                    }
                    Object next2 = iVar.next();
                    zm0.j<T> jVar2 = this.r;
                    this.q = f2Var;
                    this.o = iVar;
                    this.p = 2;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iVar = (ym0.i) this.o;
                    f2Var = (f2) this.q;
                    ResultKt.throwOnFailure(obj);
                }
                it = iVar;
                f2VarD = f2Var;
                this.q = f2VarD;
                this.o = it;
                this.p = 1;
                objB = it.b(this);
                if (objB != coroutine_suspended) {
                    f2 f2Var3 = f2VarD;
                    iVar = it;
                    obj = objB;
                    f2Var = f2Var3;
                    if (!((Boolean) obj).booleanValue()) {
                        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                        return Unit.INSTANCE;
                    }
                    Object next3 = iVar.next();
                    zm0.j<T> jVar3 = this.r;
                    this.q = f2Var;
                    this.o = iVar;
                    this.p = 2;
                }
                return coroutine_suspended;
            }

            @Nullable
            public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super z0<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.q = function2;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.q, continuation);
            aVar.p = obj;
            return aVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0176a c0176a = new C0176a((zm0.j) this.p, this.q, null);
                this.o = 1;
                if (kotlinx.coroutines.q0.g(c0176a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull zm0.j<? super T> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final <T> zm0.i<T> a(@NotNull Function2<? super z0<T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(function2, "block");
        return zm0.k.e(zm0.k.K(new a(function2, null)), -2, (ym0.a) null, 2, (Object) null);
    }
}
