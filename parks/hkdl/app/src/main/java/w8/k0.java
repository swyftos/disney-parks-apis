package w8;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.s3;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u00011B#\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJX\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\u00070\u0016¢\u0006\u0002\b\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH¦@¢\u0006\u0004\b \u0010!J#\u0010#\u001a\u00070\u0016¢\u0006\u0002\b\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@¢\u0006\u0004\b#\u0010$J\u001c\u0010&\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010%\u001a\u00020\fH\u0087\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u00020\u00162\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160+¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00028\u0000078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R0\u0010C\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160+0?j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160+`@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000f0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001f\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0R8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00160Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Lw8/k0;", "", "T", "Lkotlin/coroutines/CoroutineContext;", "mainContext", "Lw8/i0;", "cachedPagingData", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lw8/i0;)V", "", "Lw8/e1;", "pages", "", "placeholdersBefore", "placeholdersAfter", "", "dispatchLoadStates", "Lw8/v;", "sourceLoadStates", "mediatorLoadStates", "Lw8/r;", "newHintReceiver", "", "q", "(Ljava/util/List;IIZLw8/v;Lw8/v;Lw8/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw8/f1;", "receiver", "s", "(Lw8/f1;)V", "Lw8/j0;", "event", "Lkotlin/jvm/JvmSuppressWildcards;", "r", "(Lw8/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pagingData", "n", "(Lw8/i0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "o", "(I)Ljava/lang/Object;", "Lw8/t;", "t", "()Lw8/t;", "Lkotlin/Function0;", "listener", "m", "(Lkotlin/jvm/functions/Function0;)V", "a", "Lkotlin/coroutines/CoroutineContext;", "b", "Lw8/r;", "hintReceiver", "c", "Lw8/f1;", "uiReceiver", "Lw8/f0;", com.baidu.mapsdkplatform.comapi.d.a, "Lw8/f0;", "pageStore", "Lw8/y;", "e", "Lw8/y;", "combinedLoadStatesCollection", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/paging/internal/CopyOnWriteArrayList;", "f", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onPagesUpdatedListeners", "Lw8/b1;", "g", "Lw8/b1;", "collectFromRunner", "h", "Z", "lastAccessedIndexUnfulfilled", "i", "I", "lastAccessedIndex", "Lln0/d0;", "j", "Lln0/d0;", "inGetItem", "Lkotlinx/coroutines/flow/StateFlow;", "Lw8/i;", "k", "Lkotlinx/coroutines/flow/StateFlow;", "p", "()Lkotlinx/coroutines/flow/StateFlow;", "loadStateFlow", "Lln0/c0;", "l", "Lln0/c0;", "_onPagesUpdatedFlow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n+ 5 LogUtil.kt\nandroidx/paging/internal/LogUtilKt\n*L\n1#1,553:1\n1#2:554\n230#3,5:555\n230#3,5:570\n32#4,10:560\n32#4,10:575\n32#4,10:585\n32#4,8:595\n41#4:608\n27#5,5:603\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter\n*L\n272#1:555,5\n278#1:570,5\n276#1:560,10\n311#1:575,10\n332#1:585,10\n484#1:595,8\n484#1:608\n485#1:603,5\n*E\n"})
public abstract class k0<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineContext mainContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private r hintReceiver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private f1 uiReceiver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private f0<T> pageStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final y combinedLoadStatesCollection;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final CopyOnWriteArrayList<Function0<Unit>> onPagesUpdatedListeners;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final b1 collectFromRunner;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private volatile boolean lastAccessedIndexUnfulfilled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private volatile int lastAccessedIndex;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ln0.d0<Boolean> inGetItem;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final StateFlow<CombinedLoadStates> loadStateFlow;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ln0.c0<Unit> _onPagesUpdatedFlow;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "T", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ k0<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k0<T> k0Var) {
            super(0);
            this.a = k0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m56invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m56invoke() {
            ((k0) this.a)._onPagesUpdatedFlow.h(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000b\"\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lw8/k0$b;", "Lw8/f1;", "<init>", "()V", "", "retry", "refresh", "", "a", "Z", "b", "()Z", "setRetry", "(Z)V", "setRefresh", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class b implements f1 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private boolean retry;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean refresh;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getRefresh() {
            return this.refresh;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getRetry() {
            return this.retry;
        }

        @Override // w8.f1
        public void refresh() {
            this.refresh = true;
        }

        @Override // w8.f1
        public void retry() {
            this.retry = true;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PagingDataPresenter$collectFrom$2", f = "PagingDataPresenter.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ k0<T> k;
        final /* synthetic */ i0<T> l;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lw8/a0;", "event", "", "a", "(Lw8/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,553:1\n32#2,10:554\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1\n*L\n122#1:554,10\n*E\n"})
        static final class a<T> implements ln0.j {
            final /* synthetic */ k0<T> a;
            final /* synthetic */ i0<T> b;

            /* JADX INFO: renamed from: w8.k0$c$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "androidx.paging.PagingDataPresenter$collectFrom$2$1$2", f = "PagingDataPresenter.kt", i = {}, l = {141, 158, 170, 173, 225, 228}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,553:1\n1726#2,3:554\n1855#2,2:557\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1$2\n*L\n201#1:554,3\n254#1:557,2\n*E\n"})
            static final class C0279a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ a0<T> k;
                final /* synthetic */ k0<T> l;
                final /* synthetic */ i0<T> m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0279a(a0<T> a0Var, k0<T> k0Var, i0<T> i0Var, Continuation<? super C0279a> continuation) {
                    super(2, continuation);
                    this.k = a0Var;
                    this.l = k0Var;
                    this.m = i0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0279a(this.k, this.l, this.m, continuation);
                }

                /* JADX WARN: Code duplicated, block: B:102:0x0293  */
                /* JADX WARN: Code duplicated, block: B:105:0x02a3 A[LOOP:0: B:103:0x029d->B:105:0x02a3, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:37:0x00f7 A[PHI: r9
  0x00f7: PHI (r9v4 w8.k0$c$a$a) = (r9v0 w8.k0$c$a$a), (r9v0 w8.k0$c$a$a), (r9v5 w8.k0$c$a$a) binds: [B:33:0x00ea, B:35:0x00f3, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:89:0x0235 A[PHI: r9
  0x0235: PHI (r9v8 w8.k0$c$a$a) = (r9v0 w8.k0$c$a$a), (r9v0 w8.k0$c$a$a), (r9v9 w8.k0$c$a$a) binds: [B:85:0x0229, B:87:0x0232, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:98:0x028b  */
                /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
                
                    if (r13 == r0) goto L91;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:28:0x00d0, code lost:
                
                    if (r1.q(r2, r3, r4, true, r6, r7, r8, r9) == r0) goto L91;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:38:0x010a, code lost:
                
                    if (r13.r(r14, r9) == r0) goto L91;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x0248, code lost:
                
                    if (r13.r(r14, r9) == r0) goto L91;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    C0279a c0279a;
                    a0<T> a0Var;
                    Iterator<T> it;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    boolean z = true;
                    switch (this.j) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            a0<T> a0Var2 = this.k;
                            if (!(a0Var2 instanceof a0.d)) {
                                c0279a = this;
                                if (!(a0Var2 instanceof a0.b) || ((a0.b) a0Var2).getLoadType() != w.REFRESH) {
                                    a0<T> a0Var3 = c0279a.k;
                                    if (!(a0Var3 instanceof a0.b)) {
                                        if (a0Var3 instanceof a0.a) {
                                            if (!((Boolean) ((k0) c0279a.l).inGetItem.getValue()).booleanValue()) {
                                                k0<T> k0Var = c0279a.l;
                                                j0<T> j0VarP = ((k0) k0Var).pageStore.p(c0279a.k);
                                                c0279a.j = 6;
                                            } else {
                                                c0279a.j = 5;
                                                if (s3.a(c0279a) != coroutine_suspended) {
                                                    k0<T> k0Var2 = c0279a.l;
                                                    j0<T> j0VarP2 = ((k0) k0Var2).pageStore.p(c0279a.k);
                                                    c0279a.j = 6;
                                                }
                                            }
                                            break;
                                        } else if (a0Var3 instanceof a0.c) {
                                            ((k0) c0279a.l).combinedLoadStatesCollection.f(((a0.c) c0279a.k).getSource(), ((a0.c) c0279a.k).getMediator());
                                        }
                                        a0Var = c0279a.k;
                                        if ((a0Var instanceof a0.b) || (a0Var instanceof a0.a) || (a0Var instanceof a0.d)) {
                                            it = ((k0) c0279a.l).onPagesUpdatedListeners.iterator();
                                            while (it.hasNext()) {
                                                ((Function0) it.next()).invoke();
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    if (!((Boolean) ((k0) c0279a.l).inGetItem.getValue()).booleanValue()) {
                                        k0<T> k0Var3 = c0279a.l;
                                        j0<T> j0VarP3 = ((k0) k0Var3).pageStore.p(c0279a.k);
                                        c0279a.j = 4;
                                    } else {
                                        c0279a.j = 3;
                                        if (s3.a(c0279a) != coroutine_suspended) {
                                            k0<T> k0Var4 = c0279a.l;
                                            j0<T> j0VarP4 = ((k0) k0Var4).pageStore.p(c0279a.k);
                                            c0279a.j = 4;
                                        }
                                    }
                                    break;
                                    return coroutine_suspended;
                                }
                                k0<T> k0Var5 = c0279a.l;
                                List<TransformablePage<T>> listH = ((a0.b) c0279a.k).h();
                                int placeholdersBefore = ((a0.b) c0279a.k).getPlaceholdersBefore();
                                int placeholdersAfter = ((a0.b) c0279a.k).getPlaceholdersAfter();
                                LoadStates sourceLoadStates = ((a0.b) c0279a.k).getSourceLoadStates();
                                LoadStates mediatorLoadStates = ((a0.b) c0279a.k).getMediatorLoadStates();
                                r hintReceiver = c0279a.m.getHintReceiver();
                                c0279a.j = 2;
                            } else {
                                k0<T> k0Var6 = this.l;
                                List listListOf = CollectionsKt.listOf(new TransformablePage(0, ((a0.d) this.k).c()));
                                boolean z2 = (((a0.d) this.k).getSourceLoadStates() == null && ((a0.d) this.k).getMediatorLoadStates() == null) ? false : true;
                                LoadStates sourceLoadStates2 = ((a0.d) this.k).getSourceLoadStates();
                                LoadStates mediatorLoadStates2 = ((a0.d) this.k).getMediatorLoadStates();
                                r hintReceiver2 = this.m.getHintReceiver();
                                this.j = 1;
                                Object objQ = k0Var6.q(listListOf, 0, 0, z2, sourceLoadStates2, mediatorLoadStates2, hintReceiver2, this);
                                c0279a = this;
                            }
                            break;
                        case 1:
                        case 2:
                            ResultKt.throwOnFailure(obj);
                            c0279a = this;
                            a0Var = c0279a.k;
                            if (a0Var instanceof a0.b) {
                                it = ((k0) c0279a.l).onPagesUpdatedListeners.iterator();
                                while (it.hasNext()) {
                                    ((Function0) it.next()).invoke();
                                }
                            } else {
                                it = ((k0) c0279a.l).onPagesUpdatedListeners.iterator();
                                while (it.hasNext()) {
                                    ((Function0) it.next()).invoke();
                                }
                            }
                            return Unit.INSTANCE;
                        case 3:
                            ResultKt.throwOnFailure(obj);
                            c0279a = this;
                            k0<T> k0Var7 = c0279a.l;
                            j0<T> j0VarP5 = ((k0) k0Var7).pageStore.p(c0279a.k);
                            c0279a.j = 4;
                            break;
                        case 4:
                            ResultKt.throwOnFailure(obj);
                            c0279a = this;
                            ((k0) c0279a.l).combinedLoadStatesCollection.f(((a0.b) c0279a.k).getSourceLoadStates(), ((a0.b) c0279a.k).getMediatorLoadStates());
                            CombinedLoadStates combinedLoadStates = (CombinedLoadStates) ((k0) c0279a.l).combinedLoadStatesCollection.e().getValue();
                            LoadStates source = combinedLoadStates != null ? combinedLoadStates.getSource() : null;
                            if (source == null) {
                                throw new IllegalStateException("PagingDataPresenter.combinedLoadStatesCollection.stateFlow should not hold null CombinedLoadStates after Insert event.");
                            }
                            boolean z3 = ((((a0.b) c0279a.k).getLoadType() == w.PREPEND && source.getPrepend().getEndOfPaginationReached()) || (((a0.b) c0279a.k).getLoadType() == w.APPEND && source.getAppend().getEndOfPaginationReached())) ? false : true;
                            List<TransformablePage<T>> listH2 = ((a0.b) c0279a.k).h();
                            if (!(listH2 instanceof Collection) || !listH2.isEmpty()) {
                                Iterator<T> it2 = listH2.iterator();
                                while (it2.hasNext()) {
                                    if (!((TransformablePage) it2.next()).b().isEmpty()) {
                                        z = false;
                                    }
                                }
                            }
                            if (!z3) {
                                ((k0) c0279a.l).lastAccessedIndexUnfulfilled = false;
                            } else if (((k0) c0279a.l).lastAccessedIndexUnfulfilled || z) {
                                if (z || ((k0) c0279a.l).lastAccessedIndex < ((k0) c0279a.l).pageStore.getPlaceholdersBefore() || ((k0) c0279a.l).lastAccessedIndex > ((k0) c0279a.l).pageStore.getPlaceholdersBefore() + ((k0) c0279a.l).pageStore.getDataCount()) {
                                    r rVar = ((k0) c0279a.l).hintReceiver;
                                    if (rVar != null) {
                                        rVar.a(((k0) c0279a.l).pageStore.e(((k0) c0279a.l).lastAccessedIndex));
                                    }
                                } else {
                                    ((k0) c0279a.l).lastAccessedIndexUnfulfilled = false;
                                }
                            }
                            a0Var = c0279a.k;
                            if (a0Var instanceof a0.b) {
                                it = ((k0) c0279a.l).onPagesUpdatedListeners.iterator();
                                while (it.hasNext()) {
                                    ((Function0) it.next()).invoke();
                                }
                            } else {
                                it = ((k0) c0279a.l).onPagesUpdatedListeners.iterator();
                                while (it.hasNext()) {
                                    ((Function0) it.next()).invoke();
                                }
                            }
                            return Unit.INSTANCE;
                        case 5:
                            ResultKt.throwOnFailure(obj);
                            c0279a = this;
                            k0<T> k0Var8 = c0279a.l;
                            j0<T> j0VarP6 = ((k0) k0Var8).pageStore.p(c0279a.k);
                            c0279a.j = 6;
                            break;
                        case 6:
                            ResultKt.throwOnFailure(obj);
                            c0279a = this;
                            ((k0) c0279a.l).combinedLoadStatesCollection.g(((a0.a) c0279a.k).getLoadType(), false, u.NotLoading.INSTANCE.b());
                            ((k0) c0279a.l).lastAccessedIndexUnfulfilled = false;
                            a0Var = c0279a.k;
                            if (a0Var instanceof a0.b) {
                                it = ((k0) c0279a.l).onPagesUpdatedListeners.iterator();
                                while (it.hasNext()) {
                                    ((Function0) it.next()).invoke();
                                }
                            } else {
                                it = ((k0) c0279a.l).onPagesUpdatedListeners.iterator();
                                while (it.hasNext()) {
                                    ((Function0) it.next()).invoke();
                                }
                            }
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            a(k0<T> k0Var, i0<T> i0Var) {
                this.a = k0Var;
                this.b = i0Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(a0<T> a0Var, Continuation<? super Unit> continuation) {
                n0 n0Var = n0.a;
                if (n0Var.a(2)) {
                    n0Var.b(2, "Collected " + a0Var, null);
                }
                Object objG = kotlinx.coroutines.i.g(((k0) this.a).mainContext, new C0279a(a0Var, this.a, this.b, null), continuation);
                return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k0<T> k0Var, i0<T> i0Var, Continuation<? super c> continuation) {
            super(1, continuation);
            this.k = k0Var;
            this.l = i0Var;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.k.s(this.l.getUiReceiver());
                ln0.i<a0<T>> iVarD = this.l.d();
                a aVar = new a(this.k, this.l);
                this.j = 1;
                if (iVarD.collect(aVar, this) == coroutine_suspended) {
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

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PagingDataPresenter", f = "PagingDataPresenter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {478}, m = "presentNewList", n = {"this", "pages", "sourceLoadStates", "mediatorLoadStates", "newHintReceiver", "newPageStore", "placeholdersBefore", "placeholdersAfter", "dispatchLoadStates"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "Z$0"})
    static final class d extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        int p;
        int q;
        boolean r;
        /* synthetic */ Object s;
        final /* synthetic */ k0<T> t;
        int u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k0<T> k0Var, Continuation<? super d> continuation) {
            super(continuation);
            this.t = k0Var;
        }

        public final Object invokeSuspend(Object obj) {
            this.s = obj;
            this.u |= LinearLayoutManager.INVALID_OFFSET;
            return this.t.q(null, 0, 0, false, null, null, null, this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k0() {
        CoroutineContext coroutineContext = null;
        this(coroutineContext, coroutineContext, 3, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(List<TransformablePage<T>> list, int i, int i2, boolean z, LoadStates loadStates, LoadStates loadStates2, r rVar, Continuation<? super Unit> continuation) {
        d dVar;
        f0<T> f0Var;
        r rVar2;
        List<T> listB;
        List<T> listB2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i3 = dVar.u;
            if ((i3 & LinearLayoutManager.INVALID_OFFSET) != 0) {
                dVar.u = i3 - LinearLayoutManager.INVALID_OFFSET;
            } else {
                dVar = new d(this, continuation);
            }
        } else {
            dVar = new d(this, continuation);
        }
        Object obj = dVar.s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = dVar.u;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (z && loadStates == null) {
                throw new IllegalArgumentException("Cannot dispatch LoadStates in PagingDataPresenter without source LoadStates set.");
            }
            this.lastAccessedIndexUnfulfilled = false;
            f0Var = new f0<>(list, i, i2);
            f0<T> f0Var2 = this.pageStore;
            Intrinsics.checkNotNull(f0Var2, "null cannot be cast to non-null type androidx.paging.PlaceholderPaddedList<T of androidx.paging.PagingDataPresenter>");
            this.pageStore = f0Var;
            this.hintReceiver = rVar;
            j0.e eVar = new j0.e(f0Var, f0Var2);
            dVar.j = this;
            dVar.k = list;
            dVar.l = loadStates;
            dVar.m = loadStates2;
            dVar.n = rVar;
            dVar.o = f0Var;
            dVar.p = i;
            dVar.q = i2;
            dVar.r = z;
            dVar.u = 1;
            if (r(eVar, dVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = dVar.r;
            i2 = dVar.q;
            i = dVar.p;
            f0<T> f0Var3 = (f0) dVar.o;
            rVar = (r) dVar.n;
            loadStates2 = (LoadStates) dVar.m;
            loadStates = (LoadStates) dVar.l;
            list = (List) dVar.k;
            k0<T> k0Var = (k0) dVar.j;
            ResultKt.throwOnFailure(obj);
            f0Var = f0Var3;
            this = k0Var;
        }
        n0 n0Var = n0.a;
        if (n0Var.a(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Presenting data (\n                            |   first item: ");
            TransformablePage transformablePage = (TransformablePage) CollectionsKt.firstOrNull(list);
            sb.append((transformablePage == null || (listB2 = transformablePage.b()) == null) ? null : CollectionsKt.firstOrNull(listB2));
            sb.append("\n                            |   last item: ");
            TransformablePage transformablePage2 = (TransformablePage) CollectionsKt.lastOrNull(list);
            sb.append((transformablePage2 == null || (listB = transformablePage2.b()) == null) ? null : CollectionsKt.lastOrNull(listB));
            sb.append("\n                            |   placeholdersBefore: ");
            sb.append(i);
            sb.append("\n                            |   placeholdersAfter: ");
            sb.append(i2);
            sb.append("\n                            |   hintReceiver: ");
            sb.append(rVar);
            sb.append("\n                            |   sourceLoadStates: ");
            sb.append(loadStates);
            sb.append("\n                        ");
            String string = sb.toString();
            if (loadStates2 != null) {
                string = string + "|   mediatorLoadStates: " + loadStates2 + '\n';
            }
            n0Var.b(3, StringsKt.trimMargin$default(string + "|)", (String) null, 1, (Object) null), null);
        }
        if (z) {
            y yVar = this.combinedLoadStatesCollection;
            Intrinsics.checkNotNull(loadStates);
            yVar.f(loadStates, loadStates2);
        }
        if (f0Var.getSize() == 0 && (rVar2 = this.hintReceiver) != null) {
            rVar2.a(f0Var.n());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(f1 receiver) {
        f1 f1Var = this.uiReceiver;
        this.uiReceiver = receiver;
        if (f1Var instanceof b) {
            b bVar = (b) f1Var;
            if (bVar.getRetry()) {
                receiver.retry();
            }
            if (bVar.getRefresh()) {
                receiver.refresh();
            }
        }
    }

    public final void m(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPagesUpdatedListeners.add(listener);
    }

    public final Object n(i0<T> i0Var, Continuation<Unit> continuation) {
        Object objC = b1.c(this.collectFromRunner, 0, new c(this, i0Var, null), continuation, 1, null);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    public final T o(int index) {
        Object value;
        Object value2;
        ln0.d0<Boolean> d0Var = this.inGetItem;
        do {
            value = d0Var.getValue();
            ((Boolean) value).getClass();
        } while (!d0Var.b(value, Boolean.TRUE));
        this.lastAccessedIndexUnfulfilled = true;
        this.lastAccessedIndex = index;
        n0 n0Var = n0.a;
        if (n0Var.a(2)) {
            n0Var.b(2, "Accessing item index[" + index + ']', null);
        }
        r rVar = this.hintReceiver;
        if (rVar != null) {
            rVar.a(this.pageStore.e(index));
        }
        T tJ = this.pageStore.j(index);
        ln0.d0<Boolean> d0Var2 = this.inGetItem;
        do {
            value2 = d0Var2.getValue();
            ((Boolean) value2).getClass();
        } while (!d0Var2.b(value2, Boolean.FALSE));
        return tJ;
    }

    public final StateFlow<CombinedLoadStates> p() {
        return this.loadStateFlow;
    }

    public abstract Object r(j0<T> j0Var, Continuation<Unit> continuation);

    public final t<T> t() {
        return this.pageStore.q();
    }

    public k0(CoroutineContext coroutineContext, i0<T> i0Var) {
        a0.b<T> bVarC;
        Intrinsics.checkNotNullParameter(coroutineContext, "mainContext");
        this.mainContext = coroutineContext;
        this.uiReceiver = new b();
        this.pageStore = f0.INSTANCE.a(i0Var != null ? i0Var.c() : null);
        y yVar = new y();
        if (i0Var != null && (bVarC = i0Var.c()) != null) {
            yVar.f(bVarC.getSourceLoadStates(), bVarC.getMediatorLoadStates());
        }
        this.combinedLoadStatesCollection = yVar;
        this.onPagesUpdatedListeners = new CopyOnWriteArrayList<>();
        this.collectFromRunner = new b1(false, 1, null);
        this.inGetItem = ln0.s0.a(Boolean.FALSE);
        this.loadStateFlow = yVar.e();
        this._onPagesUpdatedFlow = ln0.j0.a(0, 64, kn0.a.DROP_OLDEST);
        m(new a(this));
    }

    public /* synthetic */ k0(CoroutineContext coroutineContext, i0 i0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? kotlinx.coroutines.g1.c() : coroutineContext, (i & 2) != 0 ? null : i0Var);
    }
}
