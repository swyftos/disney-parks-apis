package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B{\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\n*\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\u001e\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u001d0\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\nH\u0082@¢\u0006\u0004\b$\u0010%J \u0010(\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0004\b(\u0010)J7\u0010.\u001a\u00020-2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00018\u00002\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010+H\u0002¢\u0006\u0004\b.\u0010/J(\u00101\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001002\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b1\u00102J0\u00105\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00104\u001a\u000203H\u0082@¢\u0006\u0004\b5\u00106J9\u00109\u001a\u0004\u0018\u00018\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u001d2\u0006\u00108\u001a\u00020\u001dH\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\nH\u0002¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\n¢\u0006\u0004\b?\u0010<J\u001c\u0010@\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0086@¢\u0006\u0004\b@\u0010%R\u001c\u0010\u0004\u001a\u0004\u0018\u00018\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\"\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010]\u001a\u00060Yj\u0002`Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R \u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010_0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR \u0010f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR#\u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010_0\t8\u0006¢\u0006\f\n\u0004\bk\u0010L\u001a\u0004\bl\u0010m¨\u0006o"}, d2 = {"Ld9/c0;", ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "initialKey", "Ld9/o0;", "pagingSource", "Ld9/h0;", "config", "Lpo0/i;", ResidentOffersDataFactory.EMPTY_STRING, "retryFlow", "Ld9/v0;", "remoteMediatorConnection", "Ld9/p0;", "previousPagingState", "Lkotlin/Function0;", "jumpCallback", "<init>", "(Ljava/lang/Object;Ld9/o0;Ld9/h0;Lpo0/i;Ld9/v0;Ld9/p0;Lkotlin/jvm/functions/Function0;)V", "Ld9/w;", "loadType", "Ld9/h1;", "viewportHint", "B", "(Ld9/w;Ld9/h1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/p0;", "E", "(Lkotlinx/coroutines/p0;)V", ResidentOffersDataFactory.EMPTY_STRING, "q", "(Lpo0/i;Ld9/w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "Ld9/o0$a;", "x", "(Ld9/w;Ljava/lang/Object;)Ld9/o0$a;", "s", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/o;", "generationalHint", "t", "(Ld9/w;Ld9/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadKey", "Ld9/o0$b;", "result", ResidentOffersDataFactory.EMPTY_STRING, "y", "(Ld9/w;Ljava/lang/Object;Ld9/o0$b;)Ljava/lang/String;", "Ld9/e0;", "D", "(Ld9/e0;Ld9/w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/u$a;", "error", "C", "(Ld9/e0;Ld9/w;Ld9/u$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generationId", "presentedItemsBeyondAnchor", "z", "(Ld9/e0;Ld9/w;II)Ljava/lang/Object;", "A", "()V", "o", "(Ld9/h1;)V", "p", "r", "a", "Ljava/lang/Object;", "getInitialKey$paging_common_release", "()Ljava/lang/Object;", "b", "Ld9/o0;", "v", "()Ld9/o0;", "c", "Ld9/h0;", "d", "Lpo0/i;", "e", "Ld9/v0;", "w", "()Ld9/v0;", "f", "Ld9/p0;", "g", "Lkotlin/jvm/functions/Function0;", "Ld9/p;", "h", "Ld9/p;", "hintHandler", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/paging/internal/AtomicBoolean;", "i", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pageEventChCollected", "Loo0/g;", "Ld9/a0;", "j", "Loo0/g;", "pageEventCh", "Ld9/e0$a;", "k", "Ld9/e0$a;", "stateHolder", "Lkotlinx/coroutines/a0;", "l", "Lkotlinx/coroutines/a0;", "pageEventChannelFlowJob", "m", "u", "()Lpo0/i;", "pageEventFlow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 FlowExt.kt\nandroidx/paging/FlowExtKt\n+ 5 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,639:1\n390#2:640\n391#2:649\n390#2:652\n391#2:661\n390#2:673\n391#2:682\n390#2:694\n391#2:703\n390#2:715\n391#2:724\n390#2:736\n391#2:745\n390#2:758\n391#2:767\n390#2:769\n391#2:778\n390#2:790\n391#2:799\n390#2:831\n391#2:840\n390#2:852\n391#2:861\n390#2:863\n391#2:872\n120#3,8:641\n129#3:650\n120#3,8:653\n129#3:662\n120#3,8:674\n129#3:683\n120#3,8:695\n129#3:704\n120#3,8:716\n129#3:725\n120#3,8:737\n129#3:746\n120#3,8:759\n129#3:768\n120#3,8:770\n129#3:779\n120#3,8:791\n129#3:800\n120#3,8:832\n129#3:841\n120#3,8:853\n129#3:862\n120#3,8:864\n129#3:873\n98#4:651\n32#5,10:663\n32#5,10:684\n32#5,10:705\n32#5,10:726\n32#5,10:747\n32#5,10:780\n32#5,10:801\n32#5,10:811\n32#5,10:821\n32#5,10:842\n1#6:757\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n*L\n210#1:640\n210#1:649\n284#1:652\n284#1:661\n294#1:673\n294#1:682\n324#1:694\n324#1:703\n336#1:715\n336#1:724\n352#1:736\n352#1:745\n374#1:758\n374#1:767\n410#1:769\n410#1:778\n446#1:790\n446#1:799\n470#1:831\n470#1:840\n492#1:852\n492#1:861\n527#1:863\n527#1:872\n210#1:641,8\n210#1:650\n284#1:653,8\n284#1:662\n294#1:674,8\n294#1:683\n324#1:695,8\n324#1:704\n336#1:716,8\n336#1:725\n352#1:737,8\n352#1:746\n374#1:759,8\n374#1:768\n410#1:770,8\n410#1:779\n446#1:791,8\n446#1:800\n470#1:832,8\n470#1:841\n492#1:853,8\n492#1:862\n527#1:864,8\n527#1:873\n251#1:651\n288#1:663,10\n322#1:684,10\n330#1:705,10\n351#1:726,10\n358#1:747,10\n423#1:780,10\n452#1:801,10\n456#1:811,10\n469#1:821,10\n481#1:842,10\n*E\n"})
public final class c0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final Key initialKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final o0<Key, Value> pagingSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final h0 config;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final po0.i<Unit> retryFlow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final v0<Key, Value> remoteMediatorConnection;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private final PagingState<Key, Value> previousPagingState;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Function0<Unit> jumpCallback;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final p hintHandler;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final AtomicBoolean pageEventChCollected;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final oo0.g<a0<Value>> pageEventCh;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final e0.a<Key, Value> stateHolder;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final kotlinx.coroutines.a0 pageEventChannelFlowJob;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final po0.i<a0<Value>> pageEventFlow;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[w.values().length];
            try {
                iArr[w.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@"}, d2 = {"T", "R", "Lpo0/j;", "it", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1", f = "PageFetcherSnapshot.kt", i = {0, 0, 0}, l = {232, 98}, m = "invokeSuspend", n = {"this_$iv", "$this$withLock_u24default$iv$iv", "generationId"}, s = {"L$1", "L$2", "I$0"})
    @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$simpleFlatMapLatest$1\n+ 2 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n+ 3 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 6 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 7 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,224:1\n254#2:225\n258#2,2:236\n260#2,9:239\n390#3:226\n391#3:235\n120#4,8:227\n129#4:238\n53#5:248\n55#5:252\n50#6:249\n55#6:251\n107#7:250\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n*L\n254#1:226\n254#1:235\n254#1:227,8\n254#1:238\n268#1:248\n268#1:252\n268#1:249\n268#1:251\n268#1:250\n*E\n"})
    public static final class b extends SuspendLambda implements Function3<po0.j<? super GenerationalViewportHint>, Integer, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        /* synthetic */ Object q;
        final /* synthetic */ c0 r;
        final /* synthetic */ w s;
        Object t;
        int u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, c0 c0Var, w wVar) {
            super(3, continuation);
            this.r = c0Var;
            this.s = wVar;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull po0.j<? super GenerationalViewportHint> jVar, Integer num, @Nullable Continuation<? super Unit> continuation) {
            b bVar = new b(continuation, this.r, this.s);
            bVar.p = jVar;
            bVar.q = num;
            return bVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00c5, code lost:
        
            if (po0.k.x(r7, r12, r11) == r0) goto L29;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: d9.c0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/o;", "previous", "next", "<anonymous>", "(Ld9/o;Ld9/o;)Ld9/o;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$3", f = "PageFetcherSnapshot.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function3<GenerationalViewportHint, GenerationalViewportHint, Continuation<? super GenerationalViewportHint>, Object> {
        int o;
        /* synthetic */ Object p;
        /* synthetic */ Object q;
        final /* synthetic */ w r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(w wVar, Continuation<? super c> continuation) {
            super(3, continuation);
            this.r = wVar;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull GenerationalViewportHint generationalViewportHint, @NotNull GenerationalViewportHint generationalViewportHint2, @Nullable Continuation<? super GenerationalViewportHint> continuation) {
            c cVar = new c(this.r, continuation);
            cVar.p = generationalViewportHint;
            cVar.q = generationalViewportHint2;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GenerationalViewportHint generationalViewportHint = (GenerationalViewportHint) this.p;
            GenerationalViewportHint generationalViewportHint2 = (GenerationalViewportHint) this.q;
            return d0.a(generationalViewportHint2, generationalViewportHint, this.r) ? generationalViewportHint2 : generationalViewportHint;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/o;", "generationalHint", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    static final class d<T> implements po0.j {
        final /* synthetic */ c0<Key, Value> a;
        final /* synthetic */ w b;

        d(c0<Key, Value> c0Var, w wVar) {
            this.a = c0Var;
            this.b = wVar;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(@NotNull GenerationalViewportHint generationalViewportHint, @NotNull Continuation<? super Unit> continuation) throws Throwable {
            Object objT = this.a.t(this.b, generationalViewportHint, continuation);
            return objT == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objT : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", ResidentOffersDataFactory.EMPTY_STRING, "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
    public static final class e implements po0.i<GenerationalViewportHint> {
        final /* synthetic */ po0.i a;
        final /* synthetic */ int b;

        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", ResidentOffersDataFactory.EMPTY_STRING, "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n*L\n1#1,222:1\n54#2:223\n268#3:224\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;
            final /* synthetic */ int b;

            /* JADX INFO: renamed from: d9.c0$e$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda$5$$inlined$map$1$2", f = "PageFetcherSnapshot.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
            public static final class C0148a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0148a(Continuation continuation) {
                    super(continuation);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar, int i) {
                this.a = jVar;
                this.b = i;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Nullable
            public final Object emit(Object obj, @NotNull Continuation continuation) {
                C0148a c0148a;
                if (continuation instanceof C0148a) {
                    c0148a = (C0148a) continuation;
                    int i = c0148a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0148a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0148a = new C0148a(continuation);
                    }
                } else {
                    c0148a = new C0148a(continuation);
                }
                Object obj2 = c0148a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0148a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    GenerationalViewportHint generationalViewportHint = new GenerationalViewportHint(this.b, (h1) obj);
                    c0148a.p = 1;
                    if (jVar.emit(generationalViewportHint, c0148a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public e(po0.i iVar, int i) {
            this.a = iVar;
            this.b = i;
        }

        @Nullable
        public Object collect(@NotNull po0.j jVar, @NotNull Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", i = {0, 0, 0}, l = {646}, m = "currentPagingState", n = {"this", "this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class f extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        /* synthetic */ Object r;
        final /* synthetic */ c0<Key, Value> s;
        int t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(c0<Key, Value> c0Var, Continuation<? super f> continuation) {
            super(continuation);
            this.s = c0Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return this.s.r(this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", i = {0, 0, 0, 1, 1, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 8}, l = {646, 284, 290, 667, 688, 326, 709, 730, 354}, m = "doInitialLoad", n = {"this", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "$this$withLock_u24default$iv$iv", "this", "this", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "result", "$this$withLock_u24default$iv$iv", "this", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class g extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        Object r;
        /* synthetic */ Object s;
        final /* synthetic */ c0<Key, Value> t;
        int u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(c0<Key, Value> c0Var, Continuation<? super g> continuation) {
            super(continuation);
            this.t = c0Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            return this.t.s(this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10}, l = {647, 658, 415, 424, 679, 720, 472, 741, 495, 521, 752}, m = "doLoad", n = {"this", "loadType", "generationalHint", "itemsLoaded", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "$this$withLock_u24default$iv$iv", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "loadType", "generationalHint", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "generationalHint", "$this$withLock_u24default$iv$iv", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "result", "dropType", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "result", "$this$withLock_u24default$iv$iv", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "result", "$this$withLock_u24default$iv$iv", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "this_$iv", "$this$withLock_u24default$iv$iv", "endsPrepend", "endsAppend"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1"})
    static final class h extends ContinuationImpl {
        int A;
        /* synthetic */ Object B;
        final /* synthetic */ c0<Key, Value> C;
        int D;
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        Object v;
        Object w;
        Object x;
        Object y;
        int z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(c0<Key, Value> c0Var, Continuation<? super h> continuation) {
            super(continuation);
            this.C = c0Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.B = obj;
            this.D |= Integer.MIN_VALUE;
            return this.C.t(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/z0;", "Ld9/a0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Ld9/z0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1", f = "PageFetcherSnapshot.kt", i = {0, 0, 0, 0, 1, 2, 2, 2}, l = {646, 168, 657}, m = "invokeSuspend", n = {"$this$cancelableChannelFlow", "it", "this_$iv", "$this$withLock_u24default$iv$iv", "$this$cancelableChannelFlow", "$this$cancelableChannelFlow", "this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$1\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,639:1\n390#2:640\n391#2:649\n390#2:651\n391#2:660\n120#3,8:641\n129#3:650\n120#3,8:652\n129#3:661\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$1\n*L\n161#1:640\n161#1:649\n171#1:651\n171#1:660\n161#1:641,8\n161#1:650\n171#1:652,8\n171#1:661\n*E\n"})
    static final class i extends SuspendLambda implements Function2<z0<a0<Value>>, Continuation<? super Unit>, Object> {
        Object o;
        Object p;
        Object q;
        int r;
        private /* synthetic */ Object s;
        final /* synthetic */ c0<Key, Value> t;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2", f = "PageFetcherSnapshot.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ c0<Key, Value> p;
            final /* synthetic */ z0<a0<Value>> q;

            /* JADX INFO: renamed from: d9.c0$i$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a0;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
            static final class C0149a<T> implements po0.j {
                final /* synthetic */ z0<a0<Value>> a;

                /* JADX INFO: renamed from: d9.c0$i$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$1", f = "PageFetcherSnapshot.kt", i = {}, l = {95}, m = "emit", n = {}, s = {})
                static final class C0150a extends ContinuationImpl {
                    /* synthetic */ Object o;
                    final /* synthetic */ C0149a<T> p;
                    int q;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0150a(C0149a<? super T> c0149a, Continuation<? super C0150a> continuation) {
                        super(continuation);
                        this.p = c0149a;
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.o = obj;
                        this.q |= Integer.MIN_VALUE;
                        return this.p.emit(null, this);
                    }
                }

                C0149a(z0<a0<Value>> z0Var) {
                    this.a = z0Var;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Nullable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(@NotNull a0<Value> a0Var, @NotNull Continuation<? super Unit> continuation) {
                    C0150a c0150a;
                    if (continuation instanceof C0150a) {
                        c0150a = (C0150a) continuation;
                        int i = c0150a.q;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0150a.q = i - Integer.MIN_VALUE;
                        } else {
                            c0150a = new C0150a(this, continuation);
                        }
                    } else {
                        c0150a = new C0150a(this, continuation);
                    }
                    Object obj = c0150a.o;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = c0150a.q;
                    try {
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj);
                            z0<a0<Value>> z0Var = this.a;
                            c0150a.q = 1;
                            if (z0Var.r(a0Var, c0150a) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                    } catch (oo0.q unused) {
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c0<Key, Value> c0Var, z0<a0<Value>> z0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = c0Var;
                this.q = z0Var;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.p, this.q, continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    po0.i iVarR = po0.k.r(((c0) this.p).pageEventCh);
                    C0149a c0149a = new C0149a(this.q);
                    this.o = 1;
                    if (iVarR.collect(c0149a, this) == coroutine_suspended) {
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

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3", f = "PageFetcherSnapshot.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ c0<Key, Value> p;
            final /* synthetic */ oo0.g<Unit> q;

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", ResidentOffersDataFactory.EMPTY_STRING, "it", "a", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
            static final class a<T> implements po0.j {
                final /* synthetic */ oo0.g<Unit> a;

                a(oo0.g<Unit> gVar) {
                    this.a = gVar;
                }

                @Nullable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(@NotNull Unit unit, @NotNull Continuation<? super Unit> continuation) {
                    this.a.e(unit);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(c0<Key, Value> c0Var, oo0.g<Unit> gVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.p = c0Var;
                this.q = gVar;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.p, this.q, continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    po0.i iVar = ((c0) this.p).retryFlow;
                    a aVar = new a(this.q);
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

            @Nullable
            public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4", f = "PageFetcherSnapshot.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int o;
            private /* synthetic */ Object p;
            final /* synthetic */ oo0.g<Unit> q;
            final /* synthetic */ c0<Key, Value> r;

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", ResidentOffersDataFactory.EMPTY_STRING, "it", "a", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$1$4$1\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 LoadStates.kt\nandroidx/paging/LoadStates\n*L\n1#1,639:1\n390#2:640\n391#2:649\n390#2:652\n391#2:661\n390#2:663\n391#2:672\n390#2:674\n391#2:683\n390#2:686\n391#2:695\n390#2:697\n391#2:706\n390#2:708\n391#2:717\n390#2:720\n391#2:729\n390#2:731\n391#2:740\n390#2:742\n391#2:751\n120#3,8:641\n129#3:650\n120#3,8:653\n129#3:662\n120#3,8:664\n129#3:673\n120#3,8:675\n129#3:684\n120#3,8:687\n129#3:696\n120#3,8:698\n129#3:707\n120#3,8:709\n129#3:718\n120#3,8:721\n129#3:730\n120#3,8:732\n129#3:741\n120#3,8:743\n129#3:752\n36#4:651\n37#4:685\n38#4:719\n39#4:753\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$1$4$1\n*L\n111#1:640\n111#1:649\n125#1:652\n125#1:661\n133#1:663\n133#1:672\n142#1:674\n142#1:683\n125#1:686\n125#1:695\n133#1:697\n133#1:706\n142#1:708\n142#1:717\n125#1:720\n125#1:729\n133#1:731\n133#1:740\n142#1:742\n142#1:751\n111#1:641,8\n111#1:650\n125#1:653,8\n125#1:662\n133#1:664,8\n133#1:673\n142#1:675,8\n142#1:684\n125#1:687,8\n125#1:696\n133#1:698,8\n133#1:707\n142#1:709,8\n142#1:718\n125#1:721,8\n125#1:730\n133#1:732,8\n133#1:741\n142#1:743,8\n142#1:752\n120#1:651\n120#1:685\n120#1:719\n120#1:753\n*E\n"})
            static final class a<T> implements po0.j {
                final /* synthetic */ c0<Key, Value> a;
                final /* synthetic */ kotlinx.coroutines.p0 b;

                /* JADX INFO: renamed from: d9.c0$i$c$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                public /* synthetic */ class C0151a {
                    public static final /* synthetic */ int[] a;

                    static {
                        int[] iArr = new int[w.values().length];
                        try {
                            iArr[w.REFRESH.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        a = iArr;
                    }
                }

                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4$1", f = "PageFetcherSnapshot.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 8, 8, 8, 8, 9, 9, 10, 10, 10, 11, 11, 11, 12, 12, 13, 13, 13, 14, 15, 15}, l = {646, 658, 125, 669, 128, 680, 692, 125, 703, 128, 714, 726, 125, 737, 128, 748}, m = "emit", n = {"this", "this_$iv", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "this_$iv", "this_$iv", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "this_$iv", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "$this$withLock_u24default$iv$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$3", "L$0", "L$3", "L$4", "L$5", "L$0", "L$3", "L$4", "L$0", "L$3", "L$4", "L$5", "L$0", "L$3", "L$0", "L$3", "L$4", "L$0", "L$3", "L$4", "L$5", "L$0", "L$3", "L$4", "L$0", "L$3", "L$4", "L$5", "L$0", "L$3", "L$0", "L$3", "L$4", "L$2", "L$3", "L$4", "L$2", "L$3", "L$2", "L$3", "L$4", "L$2", "L$2", "L$3"})
                static final class b extends ContinuationImpl {
                    Object o;
                    Object p;
                    Object q;
                    Object r;
                    Object s;
                    Object t;
                    Object u;
                    Object v;
                    /* synthetic */ Object w;
                    final /* synthetic */ a<T> x;
                    int y;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    b(a<? super T> aVar, Continuation<? super b> continuation) {
                        super(continuation);
                        this.x = aVar;
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.w = obj;
                        this.y |= Integer.MIN_VALUE;
                        return this.x.emit(null, this);
                    }
                }

                a(c0<Key, Value> c0Var, kotlinx.coroutines.p0 p0Var) {
                    this.a = c0Var;
                    this.b = p0Var;
                }

                /* JADX WARN: Code duplicated, block: B:104:0x037e  */
                /* JADX WARN: Code duplicated, block: B:107:0x038c  */
                /* JADX WARN: Code duplicated, block: B:108:0x0390  */
                /* JADX WARN: Code duplicated, block: B:111:0x03b4  */
                /* JADX WARN: Code duplicated, block: B:117:0x03e8  */
                /* JADX WARN: Code duplicated, block: B:120:0x03f0  */
                /* JADX WARN: Code duplicated, block: B:127:0x0426 A[PHI: r4 r5 r6
  0x0426: PHI (r4v52 kotlinx.coroutines.p0) = (r4v47 kotlinx.coroutines.p0), (r4v53 kotlinx.coroutines.p0), (r4v53 kotlinx.coroutines.p0) binds: [B:119:0x03ee, B:125:0x0421, B:126:0x0423] A[DONT_GENERATE, DONT_INLINE]
  0x0426: PHI (r5v55 d9.c0<Key, Value>) = (r5v49 d9.c0<Key, Value>), (r5v56 d9.c0<Key, Value>), (r5v56 d9.c0<Key, Value>) binds: [B:119:0x03ee, B:125:0x0421, B:126:0x0423] A[DONT_GENERATE, DONT_INLINE]
  0x0426: PHI (r6v38 d9.v) = (r6v33 d9.v), (r6v39 d9.v), (r6v39 d9.v) binds: [B:119:0x03ee, B:125:0x0421, B:126:0x0423] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:134:0x0434 A[PHI: r1 r11 r13
  0x0434: PHI (r1v53 kotlinx.coroutines.p0) = (r1v27 kotlinx.coroutines.p0), (r1v56 kotlinx.coroutines.p0) binds: [B:89:0x0327, B:127:0x0426] A[DONT_GENERATE, DONT_INLINE]
  0x0434: PHI (r11v56 d9.v) = (r11v29 d9.v), (r11v63 d9.v) binds: [B:89:0x0327, B:127:0x0426] A[DONT_GENERATE, DONT_INLINE]
  0x0434: PHI (r13v52 d9.c0<Key, Value>) = (r13v29 d9.c0<Key, Value>), (r13v53 d9.c0<Key, Value>) binds: [B:89:0x0327, B:127:0x0426] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:136:0x043e  */
                /* JADX WARN: Code duplicated, block: B:138:0x0442  */
                /* JADX WARN: Code duplicated, block: B:141:0x0460  */
                /* JADX WARN: Code duplicated, block: B:144:0x047c  */
                /* JADX WARN: Code duplicated, block: B:145:0x047e  */
                /* JADX WARN: Code duplicated, block: B:150:0x048d  */
                /* JADX WARN: Code duplicated, block: B:153:0x049a  */
                /* JADX WARN: Code duplicated, block: B:154:0x049e  */
                /* JADX WARN: Code duplicated, block: B:157:0x04bf  */
                /* JADX WARN: Code duplicated, block: B:163:0x04f0  */
                /* JADX WARN: Code duplicated, block: B:166:0x04f7  */
                /* JADX WARN: Code duplicated, block: B:169:0x0512  */
                /* JADX WARN: Code duplicated, block: B:173:0x052a  */
                /* JADX WARN: Code duplicated, block: B:55:0x0259  */
                /* JADX WARN: Code duplicated, block: B:58:0x026c  */
                /* JADX WARN: Code duplicated, block: B:61:0x027a  */
                /* JADX WARN: Code duplicated, block: B:62:0x027e  */
                /* JADX WARN: Code duplicated, block: B:65:0x02a1  */
                /* JADX WARN: Code duplicated, block: B:71:0x02d4  */
                /* JADX WARN: Code duplicated, block: B:74:0x02dc  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Code duplicated, block: B:81:0x0311 A[PHI: r4 r5 r6
  0x0311: PHI (r4v27 kotlinx.coroutines.p0) = (r4v22 kotlinx.coroutines.p0), (r4v28 kotlinx.coroutines.p0), (r4v28 kotlinx.coroutines.p0) binds: [B:73:0x02da, B:79:0x030c, B:80:0x030e] A[DONT_GENERATE, DONT_INLINE]
  0x0311: PHI (r5v30 d9.c0<Key, Value>) = (r5v21 d9.c0<Key, Value>), (r5v31 d9.c0<Key, Value>), (r5v31 d9.c0<Key, Value>) binds: [B:73:0x02da, B:79:0x030c, B:80:0x030e] A[DONT_GENERATE, DONT_INLINE]
  0x0311: PHI (r6v16 d9.v) = (r6v12 d9.v), (r6v17 d9.v), (r6v17 d9.v) binds: [B:73:0x02da, B:79:0x030c, B:80:0x030e] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:88:0x031f A[PHI: r1 r11 r13
  0x031f: PHI (r1v27 kotlinx.coroutines.p0) = (r1v7 kotlinx.coroutines.p0), (r1v30 kotlinx.coroutines.p0) binds: [B:57:0x026a, B:81:0x0311] A[DONT_GENERATE, DONT_INLINE]
  0x031f: PHI (r11v29 d9.v) = (r11v7 d9.v), (r11v32 d9.v) binds: [B:57:0x026a, B:81:0x0311] A[DONT_GENERATE, DONT_INLINE]
  0x031f: PHI (r13v29 d9.c0<Key, Value>) = (r13v9 d9.c0<Key, Value>), (r13v30 d9.c0<Key, Value>) binds: [B:57:0x026a, B:81:0x0311] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:90:0x0329  */
                /* JADX WARN: Code duplicated, block: B:92:0x032d  */
                /* JADX WARN: Code duplicated, block: B:95:0x034c  */
                /* JADX WARN: Code duplicated, block: B:98:0x036c  */
                /* JADX WARN: Code duplicated, block: B:99:0x036e  */
                /* JADX WARN: Code restructure failed: missing block: B:121:0x040a, code lost:
                
                    if (r11.q((java.lang.Object) null, r12) == r0) goto L168;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:75:0x02f5, code lost:
                
                    if (r11.q((java.lang.Object) null, r12) == r0) goto L168;
                 */
                @org.jetbrains.annotations.Nullable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(@org.jetbrains.annotations.NotNull kotlin.Unit r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
                    /*
                        Method dump skipped, instruction units count: 1382
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: d9.c0.i.c.a.emit(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(oo0.g<Unit> gVar, c0<Key, Value> c0Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.q = gVar;
                this.r = c0Var;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                c cVar = new c(this.q, this.r, continuation);
                cVar.p = obj;
                return cVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.p;
                    po0.i iVarR = po0.k.r(this.q);
                    a aVar = new a(this.r, p0Var);
                    this.o = 1;
                    if (iVarR.collect(aVar, this) == coroutine_suspended) {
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
        i(c0<Key, Value> c0Var, Continuation<? super i> continuation) {
            super(2, continuation);
            this.t = c0Var;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull z0<a0<Value>> z0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            i iVar = new i(this.t, continuation);
            iVar.s = obj;
            return iVar;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00de  */
        /* JADX WARN: Code duplicated, block: B:35:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:39:0x010f  */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            z0 z0Var;
            v0<Key, Value> v0VarW;
            PagingState<Key, Value> pagingState;
            e0.a aVar;
            wo0.a aVar2;
            z0 z0Var2;
            v0<Key, Value> v0Var;
            c0<Key, Value> c0Var;
            z0 z0Var3;
            e0.a aVar3;
            wo0.a aVar4;
            z0 z0Var4;
            e0.a aVar5;
            u uVarA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.r;
            try {
                if (i != 0) {
                    if (i == 1) {
                        aVar2 = (wo0.a) this.q;
                        aVar = (e0.a) this.p;
                        v0Var = (v0) this.o;
                        z0Var2 = (z0) this.s;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i == 2) {
                            z0Var3 = (z0) this.s;
                            ResultKt.throwOnFailure(obj);
                            aVar3 = ((c0) this.t).stateHolder;
                            aVar4 = aVar3.lock;
                            this.s = z0Var3;
                            this.o = aVar3;
                            this.p = aVar4;
                            this.r = 3;
                            if (aVar4.q((Object) null, this) != coroutine_suspended) {
                                z0Var4 = z0Var3;
                                aVar5 = aVar3;
                            }
                            return coroutine_suspended;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        wo0.a aVar6 = (wo0.a) this.p;
                        aVar5 = (e0.a) this.o;
                        z0Var4 = (z0) this.s;
                        ResultKt.throwOnFailure(obj);
                        aVar4 = aVar6;
                    }
                    try {
                        uVarA = aVar5.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String.getSourceLoadStates().a(w.REFRESH);
                        aVar4.E((Object) null);
                        if (!(uVarA instanceof u.Error)) {
                            this.t.E(z0Var4);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        aVar4.E((Object) null);
                        throw th2;
                    }
                }
                ResultKt.throwOnFailure(obj);
                z0Var = (z0) this.s;
                if (!((c0) this.t).pageEventChCollected.compareAndSet(false, true)) {
                    throw new IllegalStateException("Attempt to collect twice from pageEventFlow, which is an illegal operation. Did you forget to call Flow<PagingData<*>>.cachedIn(coroutineScope)?");
                }
                kotlinx.coroutines.i.d(z0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(this.t, z0Var, null), 3, (Object) null);
                oo0.g gVarB = oo0.j.b(0, (oo0.a) null, (Function1) null, 6, (Object) null);
                kotlinx.coroutines.i.d(z0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(this.t, gVarB, null), 3, (Object) null);
                kotlinx.coroutines.i.d(z0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(gVarB, this.t, null), 3, (Object) null);
                v0VarW = this.t.w();
                if (v0VarW != null) {
                    c0<Key, Value> c0Var2 = this.t;
                    pagingState = ((c0) c0Var2).previousPagingState;
                    if (pagingState == null) {
                        e0.a aVar7 = ((c0) c0Var2).stateHolder;
                        wo0.a aVar8 = aVar7.lock;
                        this.s = z0Var;
                        this.o = v0VarW;
                        this.p = aVar7;
                        this.q = aVar8;
                        this.r = 1;
                        if (aVar8.q((Object) null, this) != coroutine_suspended) {
                            aVar = aVar7;
                            aVar2 = aVar8;
                            z0Var2 = z0Var;
                            v0Var = v0VarW;
                        }
                    } else {
                        v0VarW.c(pagingState);
                        c0Var = this.t;
                        this.s = z0Var;
                        this.o = null;
                        this.p = null;
                        this.q = null;
                        this.r = 2;
                        if (c0Var.s(this) != coroutine_suspended) {
                            z0Var3 = z0Var;
                            aVar3 = ((c0) this.t).stateHolder;
                            aVar4 = aVar3.lock;
                            this.s = z0Var3;
                            this.o = aVar3;
                            this.p = aVar4;
                            this.r = 3;
                            if (aVar4.q((Object) null, this) != coroutine_suspended) {
                                z0Var4 = z0Var3;
                                aVar5 = aVar3;
                                uVarA = aVar5.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String.getSourceLoadStates().a(w.REFRESH);
                                aVar4.E((Object) null);
                                if (!(uVarA instanceof u.Error)) {
                                    this.t.E(z0Var4);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }
                } else {
                    c0Var = this.t;
                    this.s = z0Var;
                    this.o = null;
                    this.p = null;
                    this.q = null;
                    this.r = 2;
                    if (c0Var.s(this) != coroutine_suspended) {
                        z0Var3 = z0Var;
                        aVar3 = ((c0) this.t).stateHolder;
                        aVar4 = aVar3.lock;
                        this.s = z0Var3;
                        this.o = aVar3;
                        this.p = aVar4;
                        this.r = 3;
                        if (aVar4.q((Object) null, this) != coroutine_suspended) {
                            z0Var4 = z0Var3;
                            aVar5 = aVar3;
                            uVarA = aVar5.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String.getSourceLoadStates().a(w.REFRESH);
                            aVar4.E((Object) null);
                            if (!(uVarA instanceof u.Error)) {
                                this.t.E(z0Var4);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
                PagingState<Key, Value> pagingStateG = aVar.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String.g(null);
                aVar2.E((Object) null);
                z0 z0Var5 = z0Var2;
                pagingState = pagingStateG;
                v0VarW = v0Var;
                z0Var = z0Var5;
                v0VarW.c(pagingState);
                c0Var = this.t;
                this.s = z0Var;
                this.o = null;
                this.p = null;
                this.q = null;
                this.r = 2;
                if (c0Var.s(this) != coroutine_suspended) {
                    z0Var3 = z0Var;
                    aVar3 = ((c0) this.t).stateHolder;
                    aVar4 = aVar3.lock;
                    this.s = z0Var3;
                    this.o = aVar3;
                    this.p = aVar4;
                    this.r = 3;
                    if (aVar4.q((Object) null, this) != coroutine_suspended) {
                        z0Var4 = z0Var3;
                        aVar5 = aVar3;
                        uVarA = aVar5.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String.getSourceLoadStates().a(w.REFRESH);
                        aVar4.E((Object) null);
                        if (!(uVarA instanceof u.Error)) {
                            this.t.E(z0Var4);
                        }
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                aVar2.E((Object) null);
                throw th3;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lpo0/j;", "Ld9/a0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$2", f = "PageFetcherSnapshot.kt", i = {0, 0}, l = {646, 179}, m = "invokeSuspend", n = {"this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$2\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,639:1\n390#2:640\n391#2:649\n120#3,8:641\n129#3:650\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$2\n*L\n179#1:640\n179#1:649\n179#1:641,8\n179#1:650\n*E\n"})
    static final class j extends SuspendLambda implements Function2<po0.j<? super a0<Value>>, Continuation<? super Unit>, Object> {
        Object o;
        Object p;
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ c0<Key, Value> s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(c0<Key, Value> c0Var, Continuation<? super j> continuation) {
            super(2, continuation);
            this.s = c0Var;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            j jVar = new j(this.s, continuation);
            jVar.r = obj;
            return jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x006d, code lost:
        
            if (r1.emit(r2, r6) == r0) goto L17;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.q
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r7)
                goto L70
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                java.lang.Object r1 = r6.p
                po0.j r1 = (po0.j) r1
                java.lang.Object r2 = r6.o
                wo0.a r2 = (wo0.a) r2
                java.lang.Object r5 = r6.r
                d9.e0$a r5 = (d9.e0.a) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4d
            L2b:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.r
                r1 = r7
                po0.j r1 = (po0.j) r1
                d9.c0<Key, Value> r7 = r6.s
                d9.e0$a r5 = d9.c0.k(r7)
                wo0.a r7 = d9.e0.a.a(r5)
                r6.r = r5
                r6.o = r7
                r6.p = r1
                r6.q = r2
                java.lang.Object r2 = r7.q(r4, r6)
                if (r2 != r0) goto L4c
                goto L6f
            L4c:
                r2 = r7
            L4d:
                d9.e0 r7 = d9.e0.a.b(r5)     // Catch: java.lang.Throwable -> L73
                d9.z r7 = r7.getSourceLoadStates()     // Catch: java.lang.Throwable -> L73
                d9.v r7 = r7.d()     // Catch: java.lang.Throwable -> L73
                r2.E(r4)
                d9.a0$c r2 = new d9.a0$c
                r2.<init>(r7, r4, r3, r4)
                r6.r = r4
                r6.o = r4
                r6.p = r4
                r6.q = r3
                java.lang.Object r6 = r1.emit(r2, r6)
                if (r6 != r0) goto L70
            L6f:
                return r0
            L70:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L73:
                r6 = move-exception
                r2.E(r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: d9.c0.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object invoke(@NotNull po0.j<? super a0<Value>> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$1", f = "PageFetcherSnapshot.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$1\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,639:1\n32#2,10:640\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$1\n*L\n225#1:640,10\n*E\n"})
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ c0<Key, Value> p;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/h1;", "hint", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Ld9/h1;)Z"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$1$jumpHint$1", f = "PageFetcherSnapshot.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<h1, Continuation<? super Boolean>, Object> {
            int o;
            /* synthetic */ Object p;
            final /* synthetic */ c0<Key, Value> q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c0<Key, Value> c0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.q = c0Var;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull h1 h1Var, @Nullable Continuation<? super Boolean> continuation) {
                return create(h1Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.q, continuation);
                aVar.p = obj;
                return aVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                h1 h1Var = (h1) this.p;
                return Boxing.boxBoolean(h1Var.getPresentedItemsBefore() * (-1) > ((c0) this.q).config.jumpThreshold || h1Var.getPresentedItemsAfter() * (-1) > ((c0) this.q).config.jumpThreshold);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(c0<Key, Value> c0Var, Continuation<? super k> continuation) {
            super(2, continuation);
            this.p = c0Var;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new k(this.p, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.i iVarS = po0.k.S(new po0.i[]{((c0) this.p).hintHandler.c(w.APPEND), ((c0) this.p).hintHandler.c(w.PREPEND)});
                a aVar = new a(this.p, null);
                this.o = 1;
                obj = po0.k.E(iVarS, aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            h1 h1Var = (h1) obj;
            if (h1Var != null) {
                c0<Key, Value> c0Var = this.p;
                n0 n0Var = n0.a;
                if (n0Var.a(3)) {
                    n0Var.b(3, "Jump triggered on PagingSource " + c0Var.v() + " by " + h1Var, null);
                }
                ((c0) this.p).jumpCallback.invoke();
            }
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$2", f = "PageFetcherSnapshot.kt", i = {0, 0}, l = {646, 233}, m = "invokeSuspend", n = {"this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$2\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,639:1\n390#2:640\n391#2:649\n120#3,8:641\n129#3:650\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$2\n*L\n232#1:640\n232#1:649\n232#1:641,8\n232#1:650\n*E\n"})
    static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object o;
        Object p;
        Object q;
        int r;
        final /* synthetic */ c0<Key, Value> s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(c0<Key, Value> c0Var, Continuation<? super l> continuation) {
            super(2, continuation);
            this.s = c0Var;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new l(this.s, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        
            if (r1.q(r7, r3, r6) == r0) goto L17;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.r
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r7)
                goto L64
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                java.lang.Object r1 = r6.q
                d9.c0 r1 = (d9.c0) r1
                java.lang.Object r3 = r6.p
                wo0.a r3 = (wo0.a) r3
                java.lang.Object r5 = r6.o
                d9.e0$a r5 = (d9.e0.a) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L48
            L2b:
                kotlin.ResultKt.throwOnFailure(r7)
                d9.c0<Key, Value> r1 = r6.s
                d9.e0$a r5 = d9.c0.k(r1)
                wo0.a r7 = d9.e0.a.a(r5)
                r6.o = r5
                r6.p = r7
                r6.q = r1
                r6.r = r3
                java.lang.Object r3 = r7.q(r4, r6)
                if (r3 != r0) goto L47
                goto L63
            L47:
                r3 = r7
            L48:
                d9.e0 r7 = d9.e0.a.b(r5)     // Catch: java.lang.Throwable -> L67
                po0.i r7 = r7.f()     // Catch: java.lang.Throwable -> L67
                r3.E(r4)
                d9.w r3 = d9.w.PREPEND
                r6.o = r4
                r6.p = r4
                r6.q = r4
                r6.r = r2
                java.lang.Object r6 = d9.c0.a(r1, r7, r3, r6)
                if (r6 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L67:
                r6 = move-exception
                r3.E(r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: d9.c0.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$3", f = "PageFetcherSnapshot.kt", i = {0, 0}, l = {646, 238}, m = "invokeSuspend", n = {"this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$3\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,639:1\n390#2:640\n391#2:649\n120#3,8:641\n129#3:650\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$3\n*L\n237#1:640\n237#1:649\n237#1:641,8\n237#1:650\n*E\n"})
    static final class m extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object o;
        Object p;
        Object q;
        int r;
        final /* synthetic */ c0<Key, Value> s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(c0<Key, Value> c0Var, Continuation<? super m> continuation) {
            super(2, continuation);
            this.s = c0Var;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new m(this.s, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        
            if (r1.q(r7, r3, r6) == r0) goto L17;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.r
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r7)
                goto L64
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                java.lang.Object r1 = r6.q
                d9.c0 r1 = (d9.c0) r1
                java.lang.Object r3 = r6.p
                wo0.a r3 = (wo0.a) r3
                java.lang.Object r5 = r6.o
                d9.e0$a r5 = (d9.e0.a) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L48
            L2b:
                kotlin.ResultKt.throwOnFailure(r7)
                d9.c0<Key, Value> r1 = r6.s
                d9.e0$a r5 = d9.c0.k(r1)
                wo0.a r7 = d9.e0.a.a(r5)
                r6.o = r5
                r6.p = r7
                r6.q = r1
                r6.r = r3
                java.lang.Object r3 = r7.q(r4, r6)
                if (r3 != r0) goto L47
                goto L63
            L47:
                r3 = r7
            L48:
                d9.e0 r7 = d9.e0.a.b(r5)     // Catch: java.lang.Throwable -> L67
                po0.i r7 = r7.e()     // Catch: java.lang.Throwable -> L67
                r3.E(r4)
                d9.w r3 = d9.w.APPEND
                r6.o = r4
                r6.p = r4
                r6.q = r4
                r6.r = r2
                java.lang.Object r6 = d9.c0.a(r1, r7, r3, r6)
                if (r6 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L67:
                r6 = move-exception
                r3.E(r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: d9.c0.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c0(@Nullable Key key, @NotNull o0<Key, Value> o0Var, @NotNull h0 h0Var, @NotNull po0.i<Unit> iVar, @Nullable v0<Key, Value> v0Var, @Nullable PagingState<Key, Value> pagingState, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(o0Var, "pagingSource");
        Intrinsics.checkNotNullParameter(h0Var, "config");
        Intrinsics.checkNotNullParameter(iVar, "retryFlow");
        Intrinsics.checkNotNullParameter(function0, "jumpCallback");
        this.initialKey = key;
        this.pagingSource = o0Var;
        this.config = h0Var;
        this.retryFlow = iVar;
        this.remoteMediatorConnection = v0Var;
        this.previousPagingState = pagingState;
        this.jumpCallback = function0;
        if (h0Var.jumpThreshold != Integer.MIN_VALUE && !o0Var.b()) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.");
        }
        this.hintHandler = new p();
        this.pageEventChCollected = new AtomicBoolean(false);
        this.pageEventCh = oo0.j.b(-2, (oo0.a) null, (Function1) null, 6, (Object) null);
        this.stateHolder = new e0.a<>(h0Var);
        kotlinx.coroutines.a0 a0VarB = i2.b((f2) null, 1, (Object) null);
        this.pageEventChannelFlowJob = a0VarB;
        this.pageEventFlow = po0.k.V(d9.f.a(a0VarB, new i(this, null)), new j(this, null));
    }

    private final void A() {
        p();
        this.pagingSource.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object B(w wVar, h1 h1Var, Continuation<? super Unit> continuation) throws Throwable {
        if (a.a[wVar.ordinal()] == 1) {
            Object objS = s(continuation);
            return objS == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objS : Unit.INSTANCE;
        }
        if (h1Var == null) {
            throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
        }
        this.hintHandler.a(wVar, h1Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Object C(e0<Key, Value> e0Var, w wVar, u.Error error, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(e0Var.getSourceLoadStates().a(wVar), error)) {
            return Unit.INSTANCE;
        }
        e0Var.getSourceLoadStates().c(wVar, error);
        Object objR = this.pageEventCh.r(new a0.c(e0Var.getSourceLoadStates().d(), null), continuation);
        return objR == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objR : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object D(e0<Key, Value> e0Var, w wVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        u uVarA = e0Var.getSourceLoadStates().a(wVar);
        u.Loading loading = u.Loading.b;
        if (Intrinsics.areEqual(uVarA, loading)) {
            return Unit.INSTANCE;
        }
        e0Var.getSourceLoadStates().c(wVar, loading);
        Object objR = this.pageEventCh.r(new a0.c(e0Var.getSourceLoadStates().d(), null), continuation);
        return objR == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objR : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(kotlinx.coroutines.p0 p0Var) {
        if (this.config.jumpThreshold != Integer.MIN_VALUE) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new k(this, null), 3, (Object) null);
        }
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new l(this, null), 3, (Object) null);
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new m(this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object q(po0.i<Integer> iVar, w wVar, Continuation<? super Unit> continuation) {
        Object objCollect = po0.k.q(n.b(n.d(iVar, new b(null, this, wVar)), new c(wVar, null))).collect(new d(this, wVar), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:105:0x028a  */
    /* JADX WARN: Code duplicated, block: B:107:0x028e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0296  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:43:0x0113  */
    /* JADX WARN: Code duplicated, block: B:47:0x0143  */
    /* JADX WARN: Code duplicated, block: B:50:0x014a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0163  */
    /* JADX WARN: Code duplicated, block: B:56:0x018a A[Catch: all -> 0x0198, TryCatch #4 {all -> 0x0198, blocks: (B:54:0x0166, B:56:0x018a, B:59:0x019b, B:61:0x01a4), top: B:141:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a4 A[Catch: all -> 0x0198, TRY_LEAVE, TryCatch #4 {all -> 0x0198, blocks: (B:54:0x0166, B:56:0x018a, B:59:0x019b, B:61:0x01a4), top: B:141:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x01be  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:73:0x0202  */
    /* JADX WARN: Code duplicated, block: B:74:0x0204  */
    /* JADX WARN: Code duplicated, block: B:79:0x0210  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x0218  */
    /* JADX WARN: Code duplicated, block: B:85:0x0227  */
    /* JADX WARN: Code duplicated, block: B:87:0x0230  */
    /* JADX WARN: Code duplicated, block: B:92:0x024f  */
    /* JADX WARN: Code duplicated, block: B:96:0x026b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0278  */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02de, code lost:
    
        if (r4.C(r15, r3, r2, r0) == r1) goto L116;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x0113, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.c0.s(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:143:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:163:0x0542  */
    /* JADX WARN: Code duplicated, block: B:165:0x0546  */
    /* JADX WARN: Code duplicated, block: B:167:0x054f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0568  */
    /* JADX WARN: Code duplicated, block: B:173:0x056b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0596  */
    /* JADX WARN: Code duplicated, block: B:180:0x05ac A[Catch: all -> 0x05df, TRY_LEAVE, TryCatch #8 {all -> 0x05df, blocks: (B:178:0x059e, B:180:0x05ac, B:189:0x05e5, B:191:0x05fc, B:193:0x0608, B:195:0x0610, B:197:0x061d, B:196:0x0617, B:198:0x0620), top: B:262:0x059e }] */
    /* JADX WARN: Code duplicated, block: B:183:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:191:0x05fc A[Catch: all -> 0x05df, TryCatch #8 {all -> 0x05df, blocks: (B:178:0x059e, B:180:0x05ac, B:189:0x05e5, B:191:0x05fc, B:193:0x0608, B:195:0x0610, B:197:0x061d, B:196:0x0617, B:198:0x0620), top: B:262:0x059e }] */
    /* JADX WARN: Code duplicated, block: B:195:0x0610 A[Catch: all -> 0x05df, TryCatch #8 {all -> 0x05df, blocks: (B:178:0x059e, B:180:0x05ac, B:189:0x05e5, B:191:0x05fc, B:193:0x0608, B:195:0x0610, B:197:0x061d, B:196:0x0617, B:198:0x0620), top: B:262:0x059e }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0617 A[Catch: all -> 0x05df, TryCatch #8 {all -> 0x05df, blocks: (B:178:0x059e, B:180:0x05ac, B:189:0x05e5, B:191:0x05fc, B:193:0x0608, B:195:0x0610, B:197:0x061d, B:196:0x0617, B:198:0x0620), top: B:262:0x059e }] */
    /* JADX WARN: Code duplicated, block: B:201:0x064b  */
    /* JADX WARN: Code duplicated, block: B:205:0x065e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0669  */
    /* JADX WARN: Code duplicated, block: B:211:0x066e  */
    /* JADX WARN: Code duplicated, block: B:214:0x0678  */
    /* JADX WARN: Code duplicated, block: B:217:0x067d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:234:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:87:0x035d  */
    /* JADX WARN: Code duplicated, block: B:89:0x036a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0395  */
    /* JADX WARN: Code duplicated, block: B:94:0x03b5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v41, types: [d9.c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r14v16, types: [d9.c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v24, types: [d9.c0] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34, types: [d9.c0] */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v5, types: [d9.c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [d9.c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v26, types: [d9.c0] */
    /* JADX WARN: Type inference failed for: r8v44, types: [d9.c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v48, types: [d9.c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Type inference failed for: r8v57 */
    /* JADX WARN: Type inference failed for: r8v58 */
    /* JADX WARN: Type inference failed for: r8v59 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:222:0x06a9 -> B:249:0x06ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object t(d9.w r18, d9.GenerationalViewportHint r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.c0.t(d9.w, d9.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final o0.a<Key> x(w loadType, Key key) {
        return o0.a.INSTANCE.a(loadType, key, loadType == w.REFRESH ? this.config.initialLoadSize : this.config.pageSize, this.config.enablePlaceholders);
    }

    private final String y(w loadType, Key loadKey, o0.b<Key, Value> result) {
        if (result == null) {
            return "End " + loadType + " with loadkey " + loadKey + ". Load CANCELLED.";
        }
        return "End " + loadType + " with loadKey " + loadKey + ". Returned " + result;
    }

    private final Key z(e0<Key, Value> e0Var, w wVar, int i2, int i3) {
        if (i2 == e0Var.j(wVar) && !(e0Var.getSourceLoadStates().a(wVar) instanceof u.Error) && i3 < this.config.prefetchDistance) {
            return wVar == w.PREPEND ? (Key) ((o0.b.c) CollectionsKt.first(e0Var.m())).i() : (Key) ((o0.b.c) CollectionsKt.last(e0Var.m())).h();
        }
        return null;
    }

    public final void o(@NotNull h1 viewportHint) {
        Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        this.hintHandler.d(viewportHint);
    }

    public final void p() {
        f2.a.b(this.pageEventChannelFlowJob, (CancellationException) null, 1, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object r(@NotNull Continuation<? super PagingState<Key, Value>> continuation) {
        f fVar;
        wo0.a aVar;
        e0.a<Key, Value> aVar2;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.t = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, continuation);
            }
        } else {
            fVar = new f(this, continuation);
        }
        Object obj = fVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.t;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            e0.a<Key, Value> aVar3 = this.stateHolder;
            aVar = ((e0.a) aVar3).lock;
            fVar.o = this;
            fVar.p = aVar3;
            fVar.q = aVar;
            fVar.t = 1;
            if (aVar.q((Object) null, fVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar2 = aVar3;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wo0.a aVar4 = (wo0.a) fVar.q;
            aVar2 = (e0.a) fVar.p;
            c0<Key, Value> c0Var = (c0) fVar.o;
            ResultKt.throwOnFailure(obj);
            aVar = aVar4;
            this = c0Var;
        }
        try {
            return ((e0.a) aVar2).com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String.g(this.hintHandler.b());
        } finally {
            aVar.E((Object) null);
        }
    }

    @NotNull
    public final po0.i<a0<Value>> u() {
        return this.pageEventFlow;
    }

    @NotNull
    public final o0<Key, Value> v() {
        return this.pagingSource;
    }

    @Nullable
    public final v0<Key, Value> w() {
        return this.remoteMediatorConnection;
    }
}
