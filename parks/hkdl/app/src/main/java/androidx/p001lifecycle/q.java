package androidx.p001lifecycle;

import kn0.v;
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
import ln0.j;
import ln0.k;
import o.c;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lln0/i;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "timeoutInMs", "Landroidx/lifecycle/m0;", "b", "(Lln0/i;Lkotlin/coroutines/CoroutineContext;J)Landroidx/lifecycle/m0;", "a", "(Landroidx/lifecycle/m0;)Lln0/i;", "lifecycle-livedata"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "FlowLiveDataConversions")
public final class q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkn0/v;", "", "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", i = {0, 1}, l = {105, 106, 108}, m = "invokeSuspend", n = {"observer", "observer"}, s = {"L$0", "L$0"}, v = 1)
    static final class a<T> extends SuspendLambda implements Function2<v<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f8522j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f8523k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ m0<T> f8524l;

        /* JADX INFO: renamed from: androidx.lifecycle.q$a$a, reason: from Kotlin metadata */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f8525j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ m0<T> f8526k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ s0<T> f8527l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            p0(m0<T> m0Var, s0<T> s0Var, Continuation<? super p0> continuation) {
                super(2, continuation);
                this.f8526k = m0Var;
                this.f8527l = s0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new p0(this.f8526k, this.f8527l, continuation);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f8525j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f8526k.observeForever((s0<? super T>) this.f8527l);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.q$a$b, reason: from Kotlin metadata and case insensitive filesystem */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", f = "FlowLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0326b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f8528j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ m0<T> f8529k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ s0<T> f8530l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0326b(m0<T> m0Var, s0<T> s0Var, Continuation<? super C0326b> continuation) {
                super(2, continuation);
                this.f8529k = m0Var;
                this.f8530l = s0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0326b(this.f8529k, this.f8530l, continuation);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f8528j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f8529k.removeObserver((s0<? super T>) this.f8530l);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m0<T> m0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f8524l = m0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(v vVar, Object obj) {
            vVar.d(obj);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f8524l, continuation);
            aVar.f8523k = obj;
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
            ?? r6 = this.f8522j;
            try {
                if (r6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    final v vVar = (v) this.f8523k;
                    s0 s0Var2 = new s0() { // from class: androidx.lifecycle.p
                        @Override // androidx.p001lifecycle.s0
                        public final void onChanged(Object obj2) {
                            q.a.c(vVar, obj2);
                        }
                    };
                    p2 immediate = g1.c().getImmediate();
                    p0 p0Var = new p0(this.f8524l, s0Var2, null);
                    this.f8523k = s0Var2;
                    this.f8522j = 1;
                    s0Var = s0Var2;
                    if (i.g(immediate, p0Var, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (r6 == 1) {
                    s0 s0Var3 = (s0) this.f8523k;
                    ResultKt.throwOnFailure(obj);
                    s0Var = s0Var3;
                } else {
                    if (r6 != 2) {
                        if (r6 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th = (Throwable) this.f8523k;
                        ResultKt.throwOnFailure(obj);
                        throw th;
                    }
                    s0 s0Var4 = (s0) this.f8523k;
                    ResultKt.throwOnFailure(obj);
                    r6 = s0Var4;
                }
                throw new KotlinNothingValueException();
                this.f8523k = s0Var;
                this.f8522j = 2;
                r6 = s0Var;
                if (z0.a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw new KotlinNothingValueException();
            } catch (Throwable th2) {
                CoroutineContext coroutineContextPlus = g1.c().getImmediate().plus(r2.a);
                C0326b c0326b = new C0326b(this.f8524l, r6, null);
                this.f8523k = th2;
                this.f8522j = 3;
                if (i.g(coroutineContextPlus, c0326b, this) != coroutine_suspended) {
                    throw th2;
                }
            }
        }

        public final Object invoke(v<? super T> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Landroidx/lifecycle/n0;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", f = "FlowLiveData.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b<T> extends SuspendLambda implements Function2<n0<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f8531j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f8532k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ ln0.i<T> f8533l;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n0<T> f8534a;

            a(n0<T> n0Var) {
                this.f8534a = n0Var;
            }

            public final Object emit(T t6, Continuation<? super Unit> continuation) {
                Object objEmit = this.f8534a.emit(t6, continuation);
                return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(ln0.i<? extends T> iVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f8533l = iVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<T> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f8533l, continuation);
            bVar.f8532k = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8531j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                n0 n0Var = (n0) this.f8532k;
                ln0.i<T> iVar = this.f8533l;
                a aVar = new a(n0Var);
                this.f8531j = 1;
                if (iVar.collect(aVar, this) == coroutine_suspended) {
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

    public static final <T> ln0.i<T> a(m0<T> m0Var) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        return k.q(k.f(new a(m0Var, null)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public static final <T> m0<T> b(ln0.i<? extends T> iVar, CoroutineContext coroutineContext, long j6) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "context");
        androidx.loader.app.b.a aVar = (m0<T>) i.b(coroutineContext, j6, new b(iVar, null));
        if (iVar instanceof StateFlow) {
            if (c.h().c()) {
                aVar.setValue(((StateFlow) iVar).getValue());
                return aVar;
            }
            aVar.postValue(((StateFlow) iVar).getValue());
        }
        return aVar;
    }

    public static /* synthetic */ m0 c(ln0.i iVar, CoroutineContext coroutineContext, long j6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i6 & 2) != 0) {
            j6 = 5000;
        }
        return b(iVar, coroutineContext, j6);
    }
}
