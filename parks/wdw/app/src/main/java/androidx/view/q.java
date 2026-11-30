package androidx.view;

import androidx.coroutines.y;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.r2;
import kotlinx.coroutines.z0;
import o.c;
import oo0.v;
import org.jetbrains.annotations.NotNull;
import po0.j;
import po0.k;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lpo0/i;", "Lkotlin/coroutines/CoroutineContext;", "context", ResidentOffersDataFactory.EMPTY_STRING, "timeoutInMs", "Landroidx/lifecycle/m0;", "b", "(Lpo0/i;Lkotlin/coroutines/CoroutineContext;J)Landroidx/lifecycle/m0;", "a", "(Landroidx/lifecycle/m0;)Lpo0/i;", "lifecycle-livedata"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "FlowLiveDataConversions")
public final class q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Loo0/v;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Loo0/v;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", i = {0, 1}, l = {105, 106, 108}, m = "invokeSuspend", n = {"observer", "observer"}, s = {"L$0", "L$0"}, v = 1)
    static final class a<T> extends SuspendLambda implements Function2<v<? super T>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ m0<T> q;

        /* JADX INFO: renamed from: androidx.lifecycle.q$a$a, reason: from Kotlin metadata */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ m0<T> p;
            final /* synthetic */ s0<T> q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            p0(m0<T> m0Var, s0<T> s0Var, Continuation<? super p0> continuation) {
                super(2, continuation);
                this.p = m0Var;
                this.q = s0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new p0(this.p, this.q, continuation);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.p.observeForever((s0<? super T>) this.q);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.q$a$b, reason: from Kotlin metadata and case insensitive filesystem */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", f = "FlowLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0347b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ m0<T> p;
            final /* synthetic */ s0<T> q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0347b(m0<T> m0Var, s0<T> s0Var, Continuation<? super C0347b> continuation) {
                super(2, continuation);
                this.p = m0Var;
                this.q = s0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0347b(this.p, this.q, continuation);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.p.removeObserver((s0<? super T>) this.q);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m0<T> m0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.q = m0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(v vVar, Object obj) {
            vVar.e(obj);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.q, continuation);
            aVar.p = obj;
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.s0] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v9 */
        public final Object invokeSuspend(Object obj) throws Throwable {
            s0 s0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.o;
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    final v vVar = (v) this.p;
                    s0 s0Var2 = new s0() { // from class: androidx.lifecycle.p
                        @Override // androidx.view.s0
                        public final void onChanged(Object obj2) {
                            q.a.b(vVar, obj2);
                        }
                    };
                    p2 immediate = g1.c().getImmediate();
                    p0 p0Var = new p0(this.q, s0Var2, null);
                    this.p = s0Var2;
                    this.o = 1;
                    s0Var = s0Var2;
                    if (i.g(immediate, p0Var, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (r1 == 1) {
                    s0 s0Var3 = (s0) this.p;
                    ResultKt.throwOnFailure(obj);
                    s0Var = s0Var3;
                } else {
                    if (r1 != 2) {
                        if (r1 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th2 = (Throwable) this.p;
                        ResultKt.throwOnFailure(obj);
                        throw th2;
                    }
                    s0 s0Var4 = (s0) this.p;
                    ResultKt.throwOnFailure(obj);
                    r1 = s0Var4;
                }
                throw new KotlinNothingValueException();
                this.p = s0Var;
                this.o = 2;
                r1 = s0Var;
                if (z0.a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw new KotlinNothingValueException();
            } catch (Throwable th3) {
                CoroutineContext coroutineContextPlus = g1.c().getImmediate().plus(r2.f);
                C0347b c0347b = new C0347b(this.q, r1, null);
                this.p = th3;
                this.o = 3;
                if (i.g(coroutineContextPlus, c0347b, this) != coroutine_suspended) {
                    throw th3;
                }
            }
        }

        public final Object invoke(v<? super T> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Landroidx/lifecycle/n0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", f = "FlowLiveData.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b<T> extends SuspendLambda implements Function2<n0<T>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ po0.i<T> q;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements j {
            final /* synthetic */ n0<T> a;

            a(n0<T> n0Var) {
                this.a = n0Var;
            }

            public final Object emit(T t, Continuation<? super Unit> continuation) {
                Object objEmit = this.a.emit(t, continuation);
                return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(po0.i<? extends T> iVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.q = iVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<T> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.q, continuation);
            bVar.p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                n0 n0Var = (n0) this.p;
                po0.i<T> iVar = this.q;
                a aVar = new a(n0Var);
                this.o = 1;
                if (iVar.collect(aVar, this) == coroutine_suspended) {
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
    }

    @NotNull
    public static final <T> po0.i<T> a(@NotNull m0<T> m0Var) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        return k.q(k.f(new a(m0Var, null)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    @NotNull
    public static final <T> m0<T> b(@NotNull po0.i<? extends T> iVar, @NotNull CoroutineContext coroutineContext, long j) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "context");
        y yVar = (m0<T>) i.b(coroutineContext, j, new b(iVar, null));
        if (iVar instanceof StateFlow) {
            if (c.h().c()) {
                yVar.setValue(((StateFlow) iVar).getValue());
                return yVar;
            }
            yVar.postValue(((StateFlow) iVar).getValue());
        }
        return yVar;
    }

    public static /* synthetic */ m0 c(po0.i iVar, CoroutineContext coroutineContext, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            j = 5000;
        }
        return b(iVar, coroutineContext, j);
    }
}
