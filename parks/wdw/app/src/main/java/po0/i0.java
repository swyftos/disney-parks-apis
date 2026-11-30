package po0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.i2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010 \n\u0002\b\u0013\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006:\u0001-B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001f0\u001e2\u0006\u0010\u001d\u001a\u00020\u001aH\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001e2\u0006\u0010$\u001a\u00020\u0007H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0017H\u0016¢\u0006\u0004\b'\u0010(J-\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b/\u0010\u0016J\u0017\u0010\u0001\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0016J\u000f\u00100\u001a\u00020\u0017H\u0002¢\u0006\u0004\b0\u0010(J\u0017\u00102\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u001aH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u00020\u00172\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b6\u00107J9\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u001e2\u0010\u00108\u001a\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\u001e2\u0006\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u0007H\u0002¢\u0006\u0004\b;\u0010<J\u0018\u0010=\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b=\u0010\u0019J\u0017\u0010@\u001a\u00020\u00172\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ/\u0010F\u001a\u00020\u00172\u0006\u0010B\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u001a2\u0006\u0010E\u001a\u00020\u001aH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0017H\u0002¢\u0006\u0004\bH\u0010(J\u0019\u0010J\u001a\u0004\u0018\u0001042\u0006\u0010I\u001a\u00020\u0003H\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u0003H\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u0004\u0018\u0001042\u0006\u0010N\u001a\u00020\u001aH\u0002¢\u0006\u0004\bO\u0010PJ\u0018\u0010Q\u001a\u00020\u00172\u0006\u0010I\u001a\u00020\u0003H\u0082@¢\u0006\u0004\bQ\u0010RJ3\u0010T\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001f0\u001e2\u0014\u0010S\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001f0\u001eH\u0002¢\u0006\u0004\bT\u0010UR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u00106R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u00106R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010XR \u0010Z\u001a\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010YR\u0016\u0010\\\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010TR\u0016\u0010^\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010TR\u0016\u0010`\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u00106R\u0016\u0010b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u00106R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00028\u00000c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u001a\u0010j\u001a\u00028\u00008DX\u0084\u0004¢\u0006\f\u0012\u0004\bi\u0010(\u001a\u0004\bg\u0010hR\u0014\u0010l\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010\u001cR\u0014\u0010o\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0014\u0010q\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010nR\u0014\u0010s\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\br\u0010\u001cR\u0014\u0010u\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bt\u0010\u001c¨\u0006v"}, d2 = {"Lpo0/i0;", "T", "Lqo0/b;", "Lpo0/k0;", "Lpo0/c0;", "Lpo0/c;", "Lqo0/r;", "", "replay", "bufferCapacity", "Loo0/a;", "onBufferOverflow", "<init>", "(IILoo0/a;)V", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "", "h", "(Ljava/lang/Object;)Z", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Y", "()J", "oldIndex", "", "Lkotlin/coroutines/Continuation;", "X", "(J)[Lkotlin/coroutines/Continuation;", "D", "()Lpo0/k0;", "size", "E", "(I)[Lpo0/k0;", "g", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "capacity", "Lpo0/i;", "a", "(Lkotlin/coroutines/CoroutineContext;ILoo0/a;)Lpo0/i;", "S", "F", "newHead", "C", "(J)V", "", "item", "I", "(Ljava/lang/Object;)V", "curBuffer", "curSize", "newSize", "R", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "H", "Lpo0/i0$a;", "emitter", "z", "(Lpo0/i0$a;)V", "newReplayIndex", "newMinCollectorIndex", "newBufferEndIndex", "newQueueEndIndex", "W", "(JJJJ)V", "A", "slot", "V", "(Lpo0/k0;)Ljava/lang/Object;", "U", "(Lpo0/k0;)J", "index", "N", "(J)Ljava/lang/Object;", "y", "(Lpo0/k0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumesIn", "J", "([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;", "e", "f", "Loo0/a;", "[Ljava/lang/Object;", "buffer", "i", "replayIndex", "j", "minCollectorIndex", "k", "bufferSize", "l", "queueSize", "", "b", "()Ljava/util/List;", "replayCache", "M", "()Ljava/lang/Object;", "getLastReplayedLocked$annotations", "lastReplayedLocked", "L", "head", "P", "()I", "replaySize", "Q", "totalSize", "K", "bufferEndIndex", "O", "queueEndIndex", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,746:1\n29#2:747\n29#2:750\n29#2:769\n29#2:773\n29#2:782\n29#2:793\n29#2:804\n16#3:748\n16#3:751\n16#3:770\n16#3:774\n16#3:783\n16#3:794\n16#3:805\n375#4:749\n1#5:752\n91#6,2:753\n93#6,2:756\n95#6:759\n91#6,2:775\n93#6,2:778\n95#6:781\n91#6,2:797\n93#6,2:800\n95#6:803\n13402#7:755\n13403#7:758\n13402#7:777\n13403#7:780\n13402#7:799\n13403#7:802\n426#8,9:760\n435#8,2:771\n426#8,9:784\n435#8,2:795\n*S KotlinDebug\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n*L\n366#1:747\n406#1:750\n500#1:769\n521#1:773\n641#1:782\n676#1:793\n704#1:804\n366#1:748\n406#1:751\n500#1:770\n521#1:774\n641#1:783\n676#1:794\n704#1:805\n388#1:749\n468#1:753,2\n468#1:756,2\n468#1:759\n544#1:775,2\n544#1:778,2\n544#1:781\n691#1:797,2\n691#1:800,2\n691#1:803\n468#1:755\n468#1:758\n544#1:777\n544#1:780\n691#1:799\n691#1:802\n498#1:760,9\n498#1:771,2\n675#1:784,9\n675#1:795,2\n*E\n"})
public class i0<T> extends p000qo0.b<k0> implements c0<T>, po0.c<T>, p000qo0.r<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int replay;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int bufferCapacity;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final oo0.a onBufferOverflow;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private Object[] buffer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private long replayIndex;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private long minCollectorIndex;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int bufferSize;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int queueSize;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lpo0/i0$a;", "Lkotlinx/coroutines/i1;", "Lpo0/i0;", "flow", "", "index", "", "value", "Lkotlin/coroutines/Continuation;", "", "cont", "<init>", "(Lpo0/i0;JLjava/lang/Object;Lkotlin/coroutines/Continuation;)V", "dispose", "()V", "a", "Lpo0/i0;", "b", "J", "c", "Ljava/lang/Object;", "d", "Lkotlin/coroutines/Continuation;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a implements i1 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @JvmField
        @NotNull
        public final i0<?> flow;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @JvmField
        public long index;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @JvmField
        @Nullable
        public final Object value;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @JvmField
        @NotNull
        public final Continuation<Unit> cont;

        public a(@NotNull i0<?> i0Var, long j, @Nullable Object obj, @NotNull Continuation<? super Unit> continuation) {
            this.flow = i0Var;
            this.index = j;
            this.value = obj;
            this.cont = continuation;
        }

        @Override // kotlinx.coroutines.i1
        public void dispose() {
            this.flow.z(this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[oo0.a.values().length];
            try {
                iArr[oo0.a.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[oo0.a.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[oo0.a.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {387, 394, 397}, m = "collect$suspendImpl", n = {"$this", "collector", "slot", "$this", "collector", "slot", "collectorJob", "$this", "collector", "slot", "collectorJob"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class c<T> extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        Object r;
        /* synthetic */ Object s;
        final /* synthetic */ i0<T> t;
        int u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i0<T> i0Var, Continuation<? super c> continuation) {
            super(continuation);
            this.t = i0Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            return i0.B(this.t, null, this);
        }
    }

    public i0(int i, int i2, @NotNull oo0.a aVar) {
        this.replay = i;
        this.bufferCapacity = i2;
        this.onBufferOverflow = aVar;
    }

    private final void A() {
        if (this.bufferCapacity != 0 || this.queueSize > 1) {
            Object[] objArr = this.buffer;
            Intrinsics.checkNotNull(objArr);
            while (this.queueSize > 0 && j0.f(objArr, (L() + ((long) Q())) - 1) == j0.a) {
                this.queueSize--;
                j0.g(objArr, L() + ((long) Q()), null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0092, code lost:
    
        if (((po0.u0) r9).a(r0) == r1) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ <T> Object B(i0<T> i0Var, j<? super T> jVar, Continuation<?> continuation) throws Throwable {
        c cVar;
        i0<T> i0Var2;
        Throwable th;
        k0 k0Var;
        j<? super T> jVar2;
        f2 f2Var;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.u;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.u = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(i0Var, continuation);
            }
        } else {
            cVar = new c(i0Var, continuation);
        }
        Object obj = cVar.s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.u;
        if (i2 != 0) {
            if (i2 == 1) {
                k0Var = (k0) cVar.q;
                j<? super T> jVar3 = (j) cVar.p;
                i0<T> i0Var3 = (i0) cVar.o;
                try {
                    ResultKt.throwOnFailure(obj);
                    jVar2 = jVar3;
                    i0Var = i0Var3;
                    try {
                        f2Var = (f2) cVar.getContext().get(f2.INSTANCE);
                    } catch (Throwable th2) {
                        i0Var2 = i0Var;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i0Var2 = i0Var3;
                }
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f2 f2Var2 = (f2) cVar.r;
                k0Var = (k0) cVar.q;
                j<? super T> jVar4 = (j) cVar.p;
                i0Var2 = (i0) cVar.o;
                try {
                    ResultKt.throwOnFailure(obj);
                    jVar2 = jVar4;
                    f2Var = f2Var2;
                    i0Var = i0Var2;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            i0Var2.l(k0Var);
            throw th;
        }
        ResultKt.throwOnFailure(obj);
        k0 k0VarF = i0Var.f();
        try {
            if (jVar instanceof u0) {
                cVar.o = i0Var;
                cVar.p = jVar;
                cVar.q = k0VarF;
                cVar.u = 1;
            }
            jVar2 = jVar;
            k0Var = k0VarF;
            f2Var = (f2) cVar.getContext().get(f2.INSTANCE);
        } catch (Throwable th5) {
            i0Var2 = i0Var;
            th = th5;
            k0Var = k0VarF;
        }
        while (true) {
            ro0.e0 e0Var = (Object) i0Var.V(k0Var);
            if (e0Var == j0.a) {
                cVar.o = i0Var;
                cVar.p = jVar2;
                cVar.q = k0Var;
                cVar.r = f2Var;
                cVar.u = 2;
                if (i0Var.y(k0Var, cVar) == coroutine_suspended) {
                    break;
                }
            } else {
                if (f2Var != null) {
                    i2.l(f2Var);
                }
                cVar.o = i0Var;
                cVar.p = jVar2;
                cVar.q = k0Var;
                cVar.r = f2Var;
                cVar.u = 3;
                if (jVar2.emit(e0Var, cVar) == coroutine_suspended) {
                    break;
                }
            }
        }
        return coroutine_suspended;
    }

    private final void C(long newHead) {
        p000qo0.d[] dVarArr;
        if (((p000qo0.b) this).nCollectors != 0 && (dVarArr = ((p000qo0.b) this).slots) != null) {
            for (p000qo0.d dVar : dVarArr) {
                if (dVar != null) {
                    k0 k0Var = (k0) dVar;
                    long j = k0Var.index;
                    if (j >= 0 && j < newHead) {
                        k0Var.index = newHead;
                    }
                }
            }
        }
        this.minCollectorIndex = newHead;
    }

    private final void F() {
        Object[] objArr = this.buffer;
        Intrinsics.checkNotNull(objArr);
        j0.g(objArr, L(), null);
        this.bufferSize--;
        long jL = L() + 1;
        if (this.replayIndex < jL) {
            this.replayIndex = jL;
        }
        if (this.minCollectorIndex < jL) {
            C(jL);
        }
    }

    static /* synthetic */ <T> Object G(i0<T> i0Var, T t, Continuation<? super Unit> continuation) {
        Object objH;
        return (!i0Var.h(t) && (objH = i0Var.H(t, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objH : Unit.INSTANCE;
    }

    private final Object H(T t, Continuation<? super Unit> continuation) throws Throwable {
        i0<T> i0Var;
        Throwable th;
        Continuation<Unit>[] continuationArrJ;
        a aVar;
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        Continuation<Unit>[] continuationArrJ2 = p000qo0.c.a;
        synchronized (this) {
            try {
                if (S(t)) {
                    try {
                        Result.Companion companion = Result.Companion;
                        pVar.resumeWith(Result.constructor-impl(Unit.INSTANCE));
                        continuationArrJ = J(continuationArrJ2);
                        aVar = null;
                        i0Var = this;
                    } catch (Throwable th2) {
                        th = th2;
                        i0Var = this;
                        throw th;
                    }
                } else {
                    i0Var = this;
                    try {
                        aVar = new a(i0Var, L() + ((long) Q()), t, pVar);
                        i0Var.I(aVar);
                        i0Var.queueSize++;
                        if (i0Var.bufferCapacity == 0) {
                            continuationArrJ2 = i0Var.J(continuationArrJ2);
                        }
                        continuationArrJ = continuationArrJ2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    kotlinx.coroutines.r.a(pVar, aVar);
                }
                for (Continuation<Unit> continuation2 : continuationArrJ) {
                    if (continuation2 != null) {
                        Result.Companion companion2 = Result.Companion;
                        continuation2.resumeWith(Result.constructor-impl(Unit.INSTANCE));
                    }
                }
                Object objU = pVar.u();
                if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
            } catch (Throwable th4) {
                th = th4;
                i0Var = this;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(Object item) {
        int iQ = Q();
        Object[] objArrR = this.buffer;
        if (objArrR == null) {
            objArrR = R(null, 0, 2);
        } else if (iQ >= objArrR.length) {
            objArrR = R(objArrR, iQ, objArrR.length * 2);
        }
        j0.g(objArrR, L() + ((long) iQ), item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation<kotlin.Unit>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final Continuation<Unit>[] J(Continuation<Unit>[] resumesIn) {
        p000qo0.d[] dVarArr;
        k0 k0Var;
        Continuation<? super Unit> continuation;
        int length = resumesIn.length;
        if (((p000qo0.b) this).nCollectors != 0 && (dVarArr = ((p000qo0.b) this).slots) != null) {
            int length2 = dVarArr.length;
            int i = 0;
            while (i < length2) {
                p000qo0.d dVar = dVarArr[i];
                if (dVar == null || (continuation = (k0Var = (k0) dVar).cont) == null || U(k0Var) < 0) {
                    resumesIn = resumesIn;
                } else {
                    if (length >= resumesIn.length) {
                        resumesIn = resumesIn;
                        resumesIn = resumesIn;
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) resumesIn, Math.max(2, resumesIn.length * 2));
                        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                        resumesIn = objArrCopyOf;
                    }
                    resumesIn = resumesIn;
                    resumesIn = resumesIn;
                    ((Continuation[]) resumesIn)[length] = continuation;
                    k0Var.cont = null;
                    length++;
                }
                i++;
                resumesIn = resumesIn;
            }
            resumesIn = resumesIn;
        }
        return (Continuation[]) resumesIn;
    }

    private final long K() {
        return L() + ((long) this.bufferSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long L() {
        return Math.min(this.minCollectorIndex, this.replayIndex);
    }

    private final Object N(long index) {
        Object[] objArr = this.buffer;
        Intrinsics.checkNotNull(objArr);
        Object objF = j0.f(objArr, index);
        return objF instanceof a ? ((a) objF).value : objF;
    }

    private final long O() {
        return L() + ((long) this.bufferSize) + ((long) this.queueSize);
    }

    private final int P() {
        return (int) ((L() + ((long) this.bufferSize)) - this.replayIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Q() {
        return this.bufferSize + this.queueSize;
    }

    private final Object[] R(Object[] curBuffer, int curSize, int newSize) {
        if (newSize <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr = new Object[newSize];
        this.buffer = objArr;
        if (curBuffer != null) {
            long jL = L();
            for (int i = 0; i < curSize; i++) {
                long j = ((long) i) + jL;
                j0.g(objArr, j, j0.f(curBuffer, j));
            }
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean S(T value) throws NoWhenBranchMatchedException {
        if (getNCollectors() == 0) {
            return T(value);
        }
        if (this.bufferSize >= this.bufferCapacity && this.minCollectorIndex <= this.replayIndex) {
            int i = b.a[this.onBufferOverflow.ordinal()];
            if (i == 1) {
                return false;
            }
            if (i == 2) {
                return true;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        I(value);
        int i2 = this.bufferSize + 1;
        this.bufferSize = i2;
        if (i2 > this.bufferCapacity) {
            F();
        }
        if (P() > this.replay) {
            W(this.replayIndex + 1, this.minCollectorIndex, K(), O());
        }
        return true;
    }

    private final boolean T(T value) {
        if (this.replay == 0) {
            return true;
        }
        I(value);
        int i = this.bufferSize + 1;
        this.bufferSize = i;
        if (i > this.replay) {
            F();
        }
        this.minCollectorIndex = L() + ((long) this.bufferSize);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long U(k0 slot) {
        long j = slot.index;
        if (j >= K() && (this.bufferCapacity > 0 || j > L() || this.queueSize == 0)) {
            return -1L;
        }
        return j;
    }

    private final Object V(k0 slot) {
        Object obj;
        Continuation<Unit>[] continuationArrX = p000qo0.c.a;
        synchronized (this) {
            try {
                long jU = U(slot);
                if (jU < 0) {
                    obj = j0.a;
                } else {
                    long j = slot.index;
                    Object objN = N(jU);
                    slot.index = jU + 1;
                    continuationArrX = X(j);
                    obj = objN;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation<Unit> continuation : continuationArrX) {
            if (continuation != null) {
                Result.Companion companion = Result.Companion;
                continuation.resumeWith(Result.constructor-impl(Unit.INSTANCE));
            }
        }
        return obj;
    }

    private final void W(long newReplayIndex, long newMinCollectorIndex, long newBufferEndIndex, long newQueueEndIndex) {
        long jMin = Math.min(newMinCollectorIndex, newReplayIndex);
        for (long jL = L(); jL < jMin; jL++) {
            Object[] objArr = this.buffer;
            Intrinsics.checkNotNull(objArr);
            j0.g(objArr, jL, null);
        }
        this.replayIndex = newReplayIndex;
        this.minCollectorIndex = newMinCollectorIndex;
        this.bufferSize = (int) (newBufferEndIndex - jMin);
        this.queueSize = (int) (newQueueEndIndex - newBufferEndIndex);
    }

    private final Object y(k0 k0Var, Continuation<? super Unit> continuation) throws Throwable {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        synchronized (this) {
            try {
                if (U(k0Var) < 0) {
                    k0Var.cont = pVar;
                } else {
                    Result.Companion companion = Result.Companion;
                    pVar.resumeWith(Result.constructor-impl(Unit.INSTANCE));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(a emitter) {
        synchronized (this) {
            if (emitter.index < L()) {
                return;
            }
            Object[] objArr = this.buffer;
            Intrinsics.checkNotNull(objArr);
            if (j0.f(objArr, emitter.index) != emitter) {
                return;
            }
            j0.g(objArr, emitter.index, j0.a);
            A();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p000qo0.b
    @NotNull
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public k0 j() {
        return new k0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p000qo0.b
    @NotNull
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public k0[] k(int size) {
        return new k0[size];
    }

    protected final T M() {
        Object[] objArr = this.buffer;
        Intrinsics.checkNotNull(objArr);
        return (T) j0.f(objArr, (this.replayIndex + ((long) P())) - 1);
    }

    @NotNull
    public final Continuation<Unit>[] X(long oldIndex) {
        long j;
        long j2;
        long j3;
        p000qo0.d[] dVarArr;
        if (oldIndex > this.minCollectorIndex) {
            return p000qo0.c.a;
        }
        long jL = L();
        long j4 = ((long) this.bufferSize) + jL;
        if (this.bufferCapacity == 0 && this.queueSize > 0) {
            j4++;
        }
        if (((p000qo0.b) this).nCollectors != 0 && (dVarArr = ((p000qo0.b) this).slots) != null) {
            for (p000qo0.d dVar : dVarArr) {
                if (dVar != null) {
                    long j5 = ((k0) dVar).index;
                    if (j5 >= 0 && j5 < j4) {
                        j4 = j5;
                    }
                }
            }
        }
        if (j4 <= this.minCollectorIndex) {
            return p000qo0.c.a;
        }
        long jK = K();
        int iMin = getNCollectors() > 0 ? Math.min(this.queueSize, this.bufferCapacity - ((int) (jK - j4))) : this.queueSize;
        Continuation<Unit>[] continuationArr = p000qo0.c.a;
        long j6 = ((long) this.queueSize) + jK;
        if (iMin > 0) {
            continuationArr = new Continuation[iMin];
            Object[] objArr = this.buffer;
            Intrinsics.checkNotNull(objArr);
            j3 = 1;
            long j7 = jK;
            int i = 0;
            while (true) {
                if (jK >= j6) {
                    j = jL;
                    j2 = j4;
                    jK = j7;
                    break;
                }
                Object objF = j0.f(objArr, jK);
                j = jL;
                ro0.e0 e0Var = j0.a;
                if (objF != e0Var) {
                    Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objF;
                    int i2 = i + 1;
                    j2 = j4;
                    continuationArr[i] = aVar.cont;
                    j0.g(objArr, jK, e0Var);
                    j0.g(objArr, j7, aVar.value);
                    long j8 = j7 + 1;
                    if (i2 >= iMin) {
                        jK = j8;
                        break;
                    }
                    i = i2;
                    j7 = j8;
                } else {
                    j2 = j4;
                }
                jK++;
                jL = j;
                j4 = j2;
            }
        } else {
            j = jL;
            j2 = j4;
            j3 = 1;
        }
        Continuation<Unit>[] continuationArr2 = continuationArr;
        int i3 = (int) (jK - j);
        long j9 = getNCollectors() == 0 ? jK : j2;
        long jMax = Math.max(this.replayIndex, jK - ((long) Math.min(this.replay, i3)));
        if (this.bufferCapacity == 0 && jMax < j6) {
            Object[] objArr2 = this.buffer;
            Intrinsics.checkNotNull(objArr2);
            if (Intrinsics.areEqual(j0.f(objArr2, jMax), j0.a)) {
                jK += j3;
                jMax += j3;
            }
        }
        W(jMax, j9, jK, j6);
        A();
        return !(continuationArr2.length == 0) ? J(continuationArr2) : continuationArr2;
    }

    public final long Y() {
        long j = this.replayIndex;
        if (j < this.minCollectorIndex) {
            this.minCollectorIndex = j;
        }
        return j;
    }

    @Override // p000qo0.r
    @NotNull
    public i<T> a(@NotNull CoroutineContext context, int capacity, @NotNull oo0.a onBufferOverflow) {
        return j0.e(this, context, capacity, onBufferOverflow);
    }

    @Override // po0.h0
    @NotNull
    public List<T> b() {
        synchronized (this) {
            int iP = P();
            if (iP == 0) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(iP);
            Object[] objArr = this.buffer;
            Intrinsics.checkNotNull(objArr);
            for (int i = 0; i < iP; i++) {
                arrayList.add(j0.f(objArr, this.replayIndex + ((long) i)));
            }
            return arrayList;
        }
    }

    @Override // po0.h0, po0.i
    @Nullable
    public Object collect(@NotNull j<? super T> jVar, @NotNull Continuation<?> continuation) {
        return B(this, jVar, continuation);
    }

    @Override // po0.c0, po0.j
    @Nullable
    public Object emit(T t, @NotNull Continuation<? super Unit> continuation) {
        return G(this, t, continuation);
    }

    @Override // po0.c0
    public void g() throws Throwable {
        i0<T> i0Var;
        synchronized (this) {
            try {
                i0Var = this;
                try {
                    i0Var.W(K(), this.minCollectorIndex, K(), O());
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                i0Var = this;
            }
        }
    }

    @Override // po0.c0
    public boolean h(T value) {
        int i;
        boolean z;
        Continuation<Unit>[] continuationArrJ = p000qo0.c.a;
        synchronized (this) {
            if (S(value)) {
                continuationArrJ = J(continuationArrJ);
                z = true;
            } else {
                z = false;
            }
        }
        for (Continuation<Unit> continuation : continuationArrJ) {
            if (continuation != null) {
                Result.Companion companion = Result.Companion;
                continuation.resumeWith(Result.constructor-impl(Unit.INSTANCE));
            }
        }
        return z;
    }
}
