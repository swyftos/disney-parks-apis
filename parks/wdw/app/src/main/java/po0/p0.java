package po0;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lpo0/p0;", "Lpo0/n0;", "<init>", "()V", "Lkotlinx/coroutines/flow/StateFlow;", "", "subscriptionCount", "Lpo0/i;", "Lpo0/l0;", "a", "(Lkotlinx/coroutines/flow/StateFlow;)Lpo0/i;", "", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class p0 implements n0 {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpo0/j;", "Lpo0/l0;", "", "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<j<? super l0>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ StateFlow<Integer> q;

        /* JADX INFO: renamed from: po0.p0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0013a<T> implements j {
            final /* synthetic */ Ref.BooleanRef a;
            final /* synthetic */ j<l0> b;

            /* JADX INFO: renamed from: po0.p0$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", f = "SharingStarted.kt", i = {}, l = {154}, m = "emit", n = {}, s = {})
            static final class C0014a extends ContinuationImpl {
                /* synthetic */ Object o;
                final /* synthetic */ C0013a<T> p;
                int q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0014a(C0013a<? super T> c0013a, Continuation<? super C0014a> continuation) {
                    super(continuation);
                    this.p = c0013a;
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.q |= Integer.MIN_VALUE;
                    return this.p.a(0, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0013a(Ref.BooleanRef booleanRef, j<? super l0> jVar) {
                this.a = booleanRef;
                this.b = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object a(int i, Continuation<? super Unit> continuation) {
                C0014a c0014a;
                if (continuation instanceof C0014a) {
                    c0014a = (C0014a) continuation;
                    int i2 = c0014a.q;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c0014a.q = i2 - Integer.MIN_VALUE;
                    } else {
                        c0014a = new C0014a(this, continuation);
                    }
                } else {
                    c0014a = new C0014a(this, continuation);
                }
                Object obj = c0014a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i3 = c0014a.q;
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (i > 0) {
                        Ref.BooleanRef booleanRef = this.a;
                        if (!booleanRef.element) {
                            booleanRef.element = true;
                            j<l0> jVar = this.b;
                            l0 l0Var = l0.START;
                            c0014a.q = 1;
                            if (jVar.emit(l0Var, c0014a) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // po0.j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(StateFlow<Integer> stateFlow, Continuation<? super a> continuation) {
            super(2, continuation);
            this.q = stateFlow;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.q, continuation);
            aVar.p = obj;
            return aVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                j jVar = (j) this.p;
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                StateFlow<Integer> stateFlow = this.q;
                C0013a c0013a = new C0013a(booleanRef, jVar);
                this.o = 1;
                if (stateFlow.collect(c0013a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(j<? super l0> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // po0.n0
    @NotNull
    public i<l0> a(@NotNull StateFlow<Integer> subscriptionCount) {
        return k.K(new a(subscriptionCount, null));
    }

    @NotNull
    public String toString() {
        return "SharingStarted.Lazily";
    }
}
