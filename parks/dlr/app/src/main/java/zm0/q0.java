package zm0;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.z0;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Lzm0/q0;", "Lzm0/n0;", "", "stopTimeout", "replayExpiration", "<init>", "(JJ)V", "Lkotlinx/coroutines/flow/StateFlow;", "", "subscriptionCount", "Lzm0/i;", "Lzm0/l0;", "a", "(Lkotlinx/coroutines/flow/StateFlow;)Lzm0/i;", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "J", "c", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharingStarted.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharingStarted.kt\nkotlinx/coroutines/flow/StartedWhileSubscribed\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
final class q0 implements n0 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long stopTimeout;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long replayExpiration;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", "Lzm0/l0;", "", "count", "", "<anonymous>", "(Lzm0/j;I)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", i = {1, 2, 3}, l = {174, 176, 178, 179, 181}, m = "invokeSuspend", n = {"$this$transformLatest", "$this$transformLatest", "$this$transformLatest"}, s = {"L$0", "L$0", "L$0"})
    static final class a extends SuspendLambda implements Function3<j<? super l0>, Integer, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        /* synthetic */ int q;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        public final Object a(j<? super l0> jVar, int i, Continuation<? super Unit> continuation) {
            a aVar = q0.this.new a(continuation);
            aVar.p = jVar;
            aVar.q = i;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((j) obj, ((Number) obj2).intValue(), (Continuation) obj3);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070  */
        /* JADX WARN: Code duplicated, block: B:29:0x007d A[PHI: r1
  0x007d: PHI (r1v4 zm0.j) = (r1v3 zm0.j), (r1v9 zm0.j) binds: [B:27:0x007a, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:32:0x008e A[PHI: r1
  0x008e: PHI (r1v5 zm0.j) = (r1v3 zm0.j), (r1v4 zm0.j), (r1v11 zm0.j) binds: [B:25:0x006e, B:30:0x008b, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            j jVar;
            l0 l0Var;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                jVar = (j) this.p;
                if (this.q > 0) {
                    l0 l0Var2 = l0.START;
                    this.o = 1;
                } else {
                    long j2 = q0.this.stopTimeout;
                    this.p = jVar;
                    this.o = 2;
                    if (z0.b(j2, this) != coroutine_suspended) {
                        if (q0.this.replayExpiration > 0) {
                            l0Var = l0.STOP;
                            this.p = jVar;
                            this.o = 3;
                            if (jVar.emit(l0Var, this) != coroutine_suspended) {
                                j = q0.this.replayExpiration;
                                this.p = jVar;
                                this.o = 4;
                                if (z0.b(j, this) != coroutine_suspended) {
                                    l0 l0Var3 = l0.STOP_AND_RESET_REPLAY_CACHE;
                                    this.p = null;
                                    this.o = 5;
                                }
                            }
                        } else {
                            l0 l0Var4 = l0.STOP_AND_RESET_REPLAY_CACHE;
                            this.p = null;
                            this.o = 5;
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    jVar = (j) this.p;
                    ResultKt.throwOnFailure(obj);
                    if (q0.this.replayExpiration > 0) {
                        l0Var = l0.STOP;
                        this.p = jVar;
                        this.o = 3;
                        if (jVar.emit(l0Var, this) != coroutine_suspended) {
                            j = q0.this.replayExpiration;
                            this.p = jVar;
                            this.o = 4;
                            if (z0.b(j, this) != coroutine_suspended) {
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    jVar = (j) this.p;
                    ResultKt.throwOnFailure(obj);
                    j = q0.this.replayExpiration;
                    this.p = jVar;
                    this.o = 4;
                    if (z0.b(j, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 4) {
                    jVar = (j) this.p;
                    ResultKt.throwOnFailure(obj);
                } else if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l0 l0Var5 = l0.STOP_AND_RESET_REPLAY_CACHE;
                this.p = null;
                this.o = 5;
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lzm0/l0;", "it", "", "<anonymous>", "(Lzm0/l0;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", f = "SharingStarted.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<l0, Continuation<? super Boolean>, Object> {
        int o;
        /* synthetic */ Object p;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(l0 l0Var, Continuation<? super Boolean> continuation) {
            return create(l0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation);
            bVar.p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((l0) this.p) != l0.START);
        }
    }

    public q0(long j, long j2) {
        this.stopTimeout = j;
        this.replayExpiration = j2;
        if (j < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j + " ms) cannot be negative").toString());
        }
        if (j2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j2 + " ms) cannot be negative").toString());
    }

    @Override // zm0.n0
    @NotNull
    public i<l0> a(@NotNull StateFlow<Integer> subscriptionCount) {
        return k.t(k.v(k.h0(subscriptionCount, new a(null)), new b(null)));
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) other;
        return this.stopTimeout == q0Var.stopTimeout && this.replayExpiration == q0Var.replayExpiration;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return (Long.hashCode(this.stopTimeout) * 31) + Long.hashCode(this.replayExpiration);
    }

    @NotNull
    public String toString() {
        List listCreateListBuilder = CollectionsKt.createListBuilder(2);
        if (this.stopTimeout > 0) {
            listCreateListBuilder.add("stopTimeout=" + this.stopTimeout + "ms");
        }
        if (this.replayExpiration < Long.MAX_VALUE) {
            listCreateListBuilder.add("replayExpiration=" + this.replayExpiration + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null) + ')';
    }
}
