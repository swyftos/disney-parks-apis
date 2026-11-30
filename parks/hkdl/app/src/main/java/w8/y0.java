package w8;

import com.baidu.mapapi.UIMsg;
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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aJ\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002-\u0010\u0007\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lkotlin/Function2;", "Lw8/z0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lln0/i;", "a", "(Lkotlin/jvm/functions/Function2;)Lln0/i;", "paging-common_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class y0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lln0/j;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1", f = "SimpleChannelFlow.kt", i = {}, l = {UIMsg.k_event.V_WM_STREET_JUMP}, m = "invokeSuspend", n = {}, s = {})
    static final class a<T> extends SuspendLambda implements Function2<ln0.j<? super T>, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ Function2<z0<T>, Continuation<? super Unit>, Object> l;

        /* JADX INFO: renamed from: w8.y0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1", f = "SimpleChannelFlow.kt", i = {0, 1}, l = {67, 68}, m = "invokeSuspend", n = {"producer", "producer"}, s = {"L$0", "L$0"})
        static final class C0293a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            Object j;
            int k;
            private /* synthetic */ Object l;
            final /* synthetic */ ln0.j<T> m;
            final /* synthetic */ Function2<z0<T>, Continuation<? super Unit>, Object> n;

            /* JADX INFO: renamed from: w8.y0$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1", f = "SimpleChannelFlow.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
            static final class C0294a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ kn0.g<T> k;
                final /* synthetic */ Function2<z0<T>, Continuation<? super Unit>, Object> l;

                /* JADX INFO: renamed from: w8.y0$a$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1$1", f = "SimpleChannelFlow.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
                static final class C0295a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                    int j;
                    private /* synthetic */ Object k;
                    final /* synthetic */ kn0.g<T> l;
                    final /* synthetic */ Function2<z0<T>, Continuation<? super Unit>, Object> m;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0295a(kn0.g<T> gVar, Function2<? super z0<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0295a> continuation) {
                        super(2, continuation);
                        this.l = gVar;
                        this.m = function2;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0295a c0295a = new C0295a(this.l, this.m, continuation);
                        c0295a.k = obj;
                        return c0295a;
                    }

                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.j;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            a1 a1Var = new a1((kotlinx.coroutines.p0) this.k, this.l);
                            Function2<z0<T>, Continuation<? super Unit>, Object> function2 = this.m;
                            this.j = 1;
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

                    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0294a(kn0.g<T> gVar, Function2<? super z0<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0294a> continuation) {
                    super(2, continuation);
                    this.k = gVar;
                    this.l = function2;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0294a(this.k, this.l, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            C0295a c0295a = new C0295a(this.k, this.l, null);
                            this.j = 1;
                            if (kotlinx.coroutines.q0.g(c0295a, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        kn0.y.a.a(this.k, (Throwable) null, 1, (Object) null);
                    } catch (Throwable th2) {
                        this.k.n(th2);
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0293a(ln0.j<? super T> jVar, Function2<? super z0<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0293a> continuation) {
                super(2, continuation);
                this.m = jVar;
                this.n = function2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0293a c0293a = new C0293a(this.m, this.n, continuation);
                c0293a.l = obj;
                return c0293a;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x005f  */
            /* JADX WARN: Code duplicated, block: B:18:0x006b  */
            /* JADX WARN: Code duplicated, block: B:21:0x007e  */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x007b, code lost:
            
                if (r6.emit(r13, r12) == r0) goto L20;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x007b -> B:7:0x001a). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                f2 f2VarD;
                kn0.i it;
                f2 f2Var;
                kn0.i iVar;
                Object objA;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.k;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.l;
                    kn0.g gVarB = kn0.j.b(0, (kn0.a) null, (Function1) null, 6, (Object) null);
                    f2VarD = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0294a(gVarB, this.n, null), 3, (Object) null);
                    it = gVarB.iterator();
                    this.l = f2VarD;
                    this.j = it;
                    this.k = 1;
                    objA = it.a(this);
                    if (objA != coroutine_suspended) {
                        f2 f2Var2 = f2VarD;
                        iVar = it;
                        obj = objA;
                        f2Var = f2Var2;
                        if (!((Boolean) obj).booleanValue()) {
                            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                            return Unit.INSTANCE;
                        }
                        Object next = iVar.next();
                        ln0.j<T> jVar = this.m;
                        this.l = f2Var;
                        this.j = iVar;
                        this.k = 2;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    iVar = (kn0.i) this.j;
                    f2Var = (f2) this.l;
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                        return Unit.INSTANCE;
                    }
                    Object next2 = iVar.next();
                    ln0.j<T> jVar2 = this.m;
                    this.l = f2Var;
                    this.j = iVar;
                    this.k = 2;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iVar = (kn0.i) this.j;
                    f2Var = (f2) this.l;
                    ResultKt.throwOnFailure(obj);
                }
                it = iVar;
                f2VarD = f2Var;
                this.l = f2VarD;
                this.j = it;
                this.k = 1;
                objA = it.a(this);
                if (objA != coroutine_suspended) {
                    f2 f2Var3 = f2VarD;
                    iVar = it;
                    obj = objA;
                    f2Var = f2Var3;
                    if (!((Boolean) obj).booleanValue()) {
                        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                        return Unit.INSTANCE;
                    }
                    Object next3 = iVar.next();
                    ln0.j<T> jVar3 = this.m;
                    this.l = f2Var;
                    this.j = iVar;
                    this.k = 2;
                }
                return coroutine_suspended;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super z0<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.l, continuation);
            aVar.k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0293a c0293a = new C0293a((ln0.j) this.k, this.l, null);
                this.j = 1;
                if (kotlinx.coroutines.q0.g(c0293a, this) == coroutine_suspended) {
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

        public final Object invoke(ln0.j<? super T> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final <T> ln0.i<T> a(Function2<? super z0<T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(function2, "block");
        return ln0.k.e(ln0.k.J(new a(function2, null)), -2, (kn0.a) null, 2, (Object) null);
    }
}
