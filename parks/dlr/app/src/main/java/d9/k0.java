package d9;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u00011B#\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJX\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\u00070\u0016¢\u0006\u0002\b\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH¦@¢\u0006\u0004\b \u0010!J#\u0010#\u001a\u00070\u0016¢\u0006\u0002\b\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@¢\u0006\u0004\b#\u0010$J\u001c\u0010&\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010%\u001a\u00020\fH\u0087\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u00020\u00162\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160+¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00028\u0000078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R0\u0010C\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160+0?j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160+`@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000f0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001f\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0R8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00160Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Ld9/k0;", "", "T", "Lkotlin/coroutines/CoroutineContext;", "mainContext", "Ld9/i0;", "cachedPagingData", "<init>", "(Lkotlin/coroutines/CoroutineContext;Ld9/i0;)V", "", "Ld9/e1;", "pages", "", "placeholdersBefore", "placeholdersAfter", "", "dispatchLoadStates", "Ld9/v;", "sourceLoadStates", "mediatorLoadStates", "Ld9/r;", "newHintReceiver", "", "q", "(Ljava/util/List;IIZLd9/v;Ld9/v;Ld9/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/f1;", "receiver", "s", "(Ld9/f1;)V", "Ld9/j0;", "event", "Lkotlin/jvm/JvmSuppressWildcards;", "r", "(Ld9/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pagingData", "n", "(Ld9/i0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "index", "o", "(I)Ljava/lang/Object;", "Ld9/t;", "t", "()Ld9/t;", "Lkotlin/Function0;", "listener", "m", "(Lkotlin/jvm/functions/Function0;)V", "a", "Lkotlin/coroutines/CoroutineContext;", "b", "Ld9/r;", "hintReceiver", "c", "Ld9/f1;", "uiReceiver", "Ld9/f0;", "d", "Ld9/f0;", "pageStore", "Ld9/y;", "e", "Ld9/y;", "combinedLoadStatesCollection", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/paging/internal/CopyOnWriteArrayList;", "f", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onPagesUpdatedListeners", "Ld9/b1;", "g", "Ld9/b1;", "collectFromRunner", "h", "Z", "lastAccessedIndexUnfulfilled", "i", "I", "lastAccessedIndex", "Lzm0/d0;", "j", "Lzm0/d0;", "inGetItem", "Lkotlinx/coroutines/flow/StateFlow;", "Ld9/i;", "k", "Lkotlinx/coroutines/flow/StateFlow;", "p", "()Lkotlinx/coroutines/flow/StateFlow;", "loadStateFlow", "Lzm0/c0;", "l", "Lzm0/c0;", "_onPagesUpdatedFlow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n+ 5 LogUtil.kt\nandroidx/paging/internal/LogUtilKt\n*L\n1#1,553:1\n1#2:554\n230#3,5:555\n230#3,5:570\n32#4,10:560\n32#4,10:575\n32#4,10:585\n32#4,8:595\n41#4:608\n27#5,5:603\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter\n*L\n272#1:555,5\n278#1:570,5\n276#1:560,10\n311#1:575,10\n332#1:585,10\n484#1:595,8\n484#1:608\n485#1:603,5\n*E\n"})
public abstract class k0<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final CoroutineContext mainContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private r hintReceiver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private f1 uiReceiver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private f0<T> pageStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final y combinedLoadStatesCollection;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final CopyOnWriteArrayList<Function0<Unit>> onPagesUpdatedListeners;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final b1 collectFromRunner;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private volatile boolean lastAccessedIndexUnfulfilled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private volatile int lastAccessedIndex;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final zm0.d0<Boolean> inGetItem;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<CombinedLoadStates> loadStateFlow;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final zm0.c0<Unit> _onPagesUpdatedFlow;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "T", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ k0<T> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k0<T> k0Var) {
            super(0);
            this.l = k0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m15invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m15invoke() {
            ((k0) this.l)._onPagesUpdatedFlow.h(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000b\"\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Ld9/k0$b;", "Ld9/f1;", "<init>", "()V", "", "retry", "refresh", "", "a", "Z", "b", "()Z", "setRetry", "(Z)V", "setRefresh", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        @Override // d9.f1
        public void refresh() {
            this.refresh = true;
        }

        @Override // d9.f1
        public void retry() {
            this.retry = true;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PagingDataPresenter$collectFrom$2", f = "PagingDataPresenter.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ k0<T> p;
        final /* synthetic */ i0<T> q;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Ld9/a0;", "event", "", "a", "(Ld9/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,553:1\n32#2,10:554\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1\n*L\n122#1:554,10\n*E\n"})
        static final class a<T> implements zm0.j {
            final /* synthetic */ k0<T> a;
            final /* synthetic */ i0<T> b;

            /* JADX INFO: renamed from: d9.k0$c$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "androidx.paging.PagingDataPresenter$collectFrom$2$1$2", f = "PagingDataPresenter.kt", i = {}, l = {141, 158, 170, 173, 225, 228}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,553:1\n1726#2,3:554\n1855#2,2:557\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1$2\n*L\n201#1:554,3\n254#1:557,2\n*E\n"})
            static final class C0162a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int o;
                final /* synthetic */ a0<T> p;
                final /* synthetic */ k0<T> q;
                final /* synthetic */ i0<T> r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0162a(a0<T> a0Var, k0<T> k0Var, i0<T> i0Var, Continuation<? super C0162a> continuation) {
                    super(2, continuation);
                    this.p = a0Var;
                    this.q = k0Var;
                    this.r = i0Var;
                }

                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C0162a(this.p, this.q, this.r, continuation);
                }

                /* JADX WARN: Code duplicated, block: B:102:0x0293  */
                /* JADX WARN: Code duplicated, block: B:105:0x02a3 A[LOOP:0: B:103:0x029d->B:105:0x02a3, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:37:0x00f7 A[PHI: r9
  0x00f7: PHI (r9v4 d9.k0$c$a$a) = (r9v0 d9.k0$c$a$a), (r9v0 d9.k0$c$a$a), (r9v5 d9.k0$c$a$a) binds: [B:33:0x00ea, B:35:0x00f3, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:89:0x0235 A[PHI: r9
  0x0235: PHI (r9v8 d9.k0$c$a$a) = (r9v0 d9.k0$c$a$a), (r9v0 d9.k0$c$a$a), (r9v9 d9.k0$c$a$a) binds: [B:85:0x0229, B:87:0x0232, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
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
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(@NotNull Object obj) {
                    C0162a c0162a;
                    a0<T> a0Var;
                    Iterator<T> it;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    boolean z = true;
                    switch (this.o) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            a0<T> a0Var2 = this.p;
                            if (!(a0Var2 instanceof a0.d)) {
                                c0162a = this;
                                if (!(a0Var2 instanceof a0.b) || ((a0.b) a0Var2).getLoadType() != w.REFRESH) {
                                    a0<T> a0Var3 = c0162a.p;
                                    if (!(a0Var3 instanceof a0.b)) {
                                        if (a0Var3 instanceof a0.a) {
                                            if (!((Boolean) ((k0) c0162a.q).inGetItem.getValue()).booleanValue()) {
                                                k0<T> k0Var = c0162a.q;
                                                j0<T> j0VarP = ((k0) k0Var).pageStore.p(c0162a.p);
                                                c0162a.o = 6;
                                            } else {
                                                c0162a.o = 5;
                                                if (s3.a(c0162a) != coroutine_suspended) {
                                                    k0<T> k0Var2 = c0162a.q;
                                                    j0<T> j0VarP2 = ((k0) k0Var2).pageStore.p(c0162a.p);
                                                    c0162a.o = 6;
                                                }
                                            }
                                            break;
                                        } else if (a0Var3 instanceof a0.c) {
                                            ((k0) c0162a.q).combinedLoadStatesCollection.f(((a0.c) c0162a.p).getSource(), ((a0.c) c0162a.p).getMediator());
                                        }
                                        a0Var = c0162a.p;
                                        if ((a0Var instanceof a0.b) || (a0Var instanceof a0.a) || (a0Var instanceof a0.d)) {
                                            it = ((k0) c0162a.q).onPagesUpdatedListeners.iterator();
                                            while (it.hasNext()) {
                                                ((Function0) it.next()).invoke();
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    if (!((Boolean) ((k0) c0162a.q).inGetItem.getValue()).booleanValue()) {
                                        k0<T> k0Var3 = c0162a.q;
                                        j0<T> j0VarP3 = ((k0) k0Var3).pageStore.p(c0162a.p);
                                        c0162a.o = 4;
                                    } else {
                                        c0162a.o = 3;
                                        if (s3.a(c0162a) != coroutine_suspended) {
                                            k0<T> k0Var4 = c0162a.q;
                                            j0<T> j0VarP4 = ((k0) k0Var4).pageStore.p(c0162a.p);
                                            c0162a.o = 4;
                                        }
                                    }
                                    break;
                                    return coroutine_suspended;
                                }
                                k0<T> k0Var5 = c0162a.q;
                                List<TransformablePage<T>> listH = ((a0.b) c0162a.p).h();
                                int placeholdersBefore = ((a0.b) c0162a.p).getPlaceholdersBefore();
                                int placeholdersAfter = ((a0.b) c0162a.p).getPlaceholdersAfter();
                                LoadStates sourceLoadStates = ((a0.b) c0162a.p).getSourceLoadStates();
                                LoadStates mediatorLoadStates = ((a0.b) c0162a.p).getMediatorLoadStates();
                                r hintReceiver = c0162a.r.getHintReceiver();
                                c0162a.o = 2;
                            } else {
                                k0<T> k0Var6 = this.q;
                                List listListOf = CollectionsKt.listOf(new TransformablePage(0, ((a0.d) this.p).c()));
                                boolean z2 = (((a0.d) this.p).getSourceLoadStates() == null && ((a0.d) this.p).getMediatorLoadStates() == null) ? false : true;
                                LoadStates sourceLoadStates2 = ((a0.d) this.p).getSourceLoadStates();
                                LoadStates mediatorLoadStates2 = ((a0.d) this.p).getMediatorLoadStates();
                                r hintReceiver2 = this.r.getHintReceiver();
                                this.o = 1;
                                Object objQ = k0Var6.q(listListOf, 0, 0, z2, sourceLoadStates2, mediatorLoadStates2, hintReceiver2, this);
                                c0162a = this;
                            }
                            break;
                        case 1:
                        case 2:
                            ResultKt.throwOnFailure(obj);
                            c0162a = this;
                            a0Var = c0162a.p;
                            if (a0Var instanceof a0.b) {
                                it = ((k0) c0162a.q).onPagesUpdatedListeners.iterator();
                                while (it.hasNext()) {
                                    ((Function0) it.next()).invoke();
                                }
                            } else {
                                it = ((k0) c0162a.q).onPagesUpdatedListeners.iterator();
                                while (it.hasNext()) {
                                    ((Function0) it.next()).invoke();
                                }
                            }
                            return Unit.INSTANCE;
                        case 3:
                            ResultKt.throwOnFailure(obj);
                            c0162a = this;
                            k0<T> k0Var7 = c0162a.q;
                            j0<T> j0VarP5 = ((k0) k0Var7).pageStore.p(c0162a.p);
                            c0162a.o = 4;
                            break;
                        case 4:
                            ResultKt.throwOnFailure(obj);
                            c0162a = this;
                            ((k0) c0162a.q).combinedLoadStatesCollection.f(((a0.b) c0162a.p).getSourceLoadStates(), ((a0.b) c0162a.p).getMediatorLoadStates());
                            CombinedLoadStates combinedLoadStates = (CombinedLoadStates) ((k0) c0162a.q).combinedLoadStatesCollection.e().getValue();
                            LoadStates source = combinedLoadStates != null ? combinedLoadStates.getSource() : null;
                            if (source == null) {
                                throw new IllegalStateException("PagingDataPresenter.combinedLoadStatesCollection.stateFlow should not hold null CombinedLoadStates after Insert event.");
                            }
                            boolean z3 = ((((a0.b) c0162a.p).getLoadType() == w.PREPEND && source.getPrepend().getEndOfPaginationReached()) || (((a0.b) c0162a.p).getLoadType() == w.APPEND && source.getAppend().getEndOfPaginationReached())) ? false : true;
                            List<TransformablePage<T>> listH2 = ((a0.b) c0162a.p).h();
                            if (!(listH2 instanceof Collection) || !listH2.isEmpty()) {
                                Iterator<T> it2 = listH2.iterator();
                                while (it2.hasNext()) {
                                    if (!((TransformablePage) it2.next()).b().isEmpty()) {
                                        z = false;
                                    }
                                }
                            }
                            if (!z3) {
                                ((k0) c0162a.q).lastAccessedIndexUnfulfilled = false;
                            } else if (((k0) c0162a.q).lastAccessedIndexUnfulfilled || z) {
                                if (z || ((k0) c0162a.q).lastAccessedIndex < ((k0) c0162a.q).pageStore.getPlaceholdersBefore() || ((k0) c0162a.q).lastAccessedIndex > ((k0) c0162a.q).pageStore.getPlaceholdersBefore() + ((k0) c0162a.q).pageStore.getDataCount()) {
                                    r rVar = ((k0) c0162a.q).hintReceiver;
                                    if (rVar != null) {
                                        rVar.a(((k0) c0162a.q).pageStore.e(((k0) c0162a.q).lastAccessedIndex));
                                    }
                                } else {
                                    ((k0) c0162a.q).lastAccessedIndexUnfulfilled = false;
                                }
                            }
                            a0Var = c0162a.p;
                            if (a0Var instanceof a0.b) {
                                it = ((k0) c0162a.q).onPagesUpdatedListeners.iterator();
                                while (it.hasNext()) {
                                    ((Function0) it.next()).invoke();
                                }
                            } else {
                                it = ((k0) c0162a.q).onPagesUpdatedListeners.iterator();
                                while (it.hasNext()) {
                                    ((Function0) it.next()).invoke();
                                }
                            }
                            return Unit.INSTANCE;
                        case 5:
                            ResultKt.throwOnFailure(obj);
                            c0162a = this;
                            k0<T> k0Var8 = c0162a.q;
                            j0<T> j0VarP6 = ((k0) k0Var8).pageStore.p(c0162a.p);
                            c0162a.o = 6;
                            break;
                        case 6:
                            ResultKt.throwOnFailure(obj);
                            c0162a = this;
                            ((k0) c0162a.q).combinedLoadStatesCollection.g(((a0.a) c0162a.p).getLoadType(), false, u.NotLoading.INSTANCE.b());
                            ((k0) c0162a.q).lastAccessedIndexUnfulfilled = false;
                            a0Var = c0162a.p;
                            if (a0Var instanceof a0.b) {
                                it = ((k0) c0162a.q).onPagesUpdatedListeners.iterator();
                                while (it.hasNext()) {
                                    ((Function0) it.next()).invoke();
                                }
                            } else {
                                it = ((k0) c0162a.q).onPagesUpdatedListeners.iterator();
                                while (it.hasNext()) {
                                    ((Function0) it.next()).invoke();
                                }
                            }
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                @Nullable
                public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            a(k0<T> k0Var, i0<T> i0Var) {
                this.a = k0Var;
                this.b = i0Var;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull a0<T> a0Var, @NotNull Continuation<? super Unit> continuation) {
                n0 n0Var = n0.a;
                if (n0Var.a(2)) {
                    n0Var.b(2, "Collected " + a0Var, null);
                }
                Object objG = kotlinx.coroutines.i.g(((k0) this.a).mainContext, new C0162a(a0Var, this.a, this.b, null), continuation);
                return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k0<T> k0Var, i0<T> i0Var, Continuation<? super c> continuation) {
            super(1, continuation);
            this.p = k0Var;
            this.q = i0Var;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new c(this.p, this.q, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.p.s(this.q.getUiReceiver());
                zm0.i<a0<T>> iVarD = this.q.d();
                a aVar = new a(this.p, this.q);
                this.o = 1;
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

        @Nullable
        public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PagingDataPresenter", f = "PagingDataPresenter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {478}, m = "presentNewList", n = {"this", "pages", "sourceLoadStates", "mediatorLoadStates", "newHintReceiver", "newPageStore", "placeholdersBefore", "placeholdersAfter", "dispatchLoadStates"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "Z$0"})
    static final class d extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        int u;
        int v;
        boolean w;
        /* synthetic */ Object x;
        final /* synthetic */ k0<T> y;
        int z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k0<T> k0Var, Continuation<? super d> continuation) {
            super(continuation);
            this.y = k0Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.x = obj;
            this.z |= Integer.MIN_VALUE;
            return this.y.q(null, 0, 0, false, null, null, null, this);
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
            int i3 = dVar.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dVar.z = i3 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        } else {
            dVar = new d(this, continuation);
        }
        Object obj = dVar.x;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = dVar.z;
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
            dVar.o = this;
            dVar.p = list;
            dVar.q = loadStates;
            dVar.r = loadStates2;
            dVar.s = rVar;
            dVar.t = f0Var;
            dVar.u = i;
            dVar.v = i2;
            dVar.w = z;
            dVar.z = 1;
            if (r(eVar, dVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = dVar.w;
            i2 = dVar.v;
            i = dVar.u;
            f0<T> f0Var3 = (f0) dVar.t;
            rVar = (r) dVar.s;
            loadStates2 = (LoadStates) dVar.r;
            loadStates = (LoadStates) dVar.q;
            list = (List) dVar.p;
            k0<T> k0Var = (k0) dVar.o;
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

    public final void m(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPagesUpdatedListeners.add(listener);
    }

    @Nullable
    public final Object n(@NotNull i0<T> i0Var, @NotNull Continuation<Unit> continuation) {
        Object objC = b1.c(this.collectFromRunner, 0, new c(this, i0Var, null), continuation, 1, null);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    @Nullable
    public final T o(int index) {
        Object value;
        Object value2;
        zm0.d0<Boolean> d0Var = this.inGetItem;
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
        zm0.d0<Boolean> d0Var2 = this.inGetItem;
        do {
            value2 = d0Var2.getValue();
            ((Boolean) value2).getClass();
        } while (!d0Var2.b(value2, Boolean.FALSE));
        return tJ;
    }

    @NotNull
    public final StateFlow<CombinedLoadStates> p() {
        return this.loadStateFlow;
    }

    @Nullable
    public abstract Object r(@NotNull j0<T> j0Var, @NotNull Continuation<Unit> continuation);

    @NotNull
    public final t<T> t() {
        return this.pageStore.q();
    }

    public k0(@NotNull CoroutineContext coroutineContext, @Nullable i0<T> i0Var) {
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
        this.inGetItem = zm0.s0.a(Boolean.FALSE);
        this.loadStateFlow = yVar.e();
        this._onPagesUpdatedFlow = zm0.j0.a(0, 64, ym0.a.DROP_OLDEST);
        m(new a(this));
    }

    public /* synthetic */ k0(CoroutineContext coroutineContext, i0 i0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? kotlinx.coroutines.g1.c() : coroutineContext, (i & 2) != 0 ? null : i0Var);
    }
}
