package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0003\u001f!#B[\u0012(\u0010\u0007\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JI\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00180\u0017*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ2\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00062\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u0011R6\u0010\u0007\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R#\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010,0\u00178\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Ld9/b0;", ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Ld9/o0;", "pagingSourceFactory", "initialKey", "Ld9/h0;", "config", "Ld9/r0;", "remoteMediator", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Ld9/h0;Ld9/r0;)V", ResidentOffersDataFactory.EMPTY_STRING, "k", "()V", "Ld9/c0;", "Lkotlinx/coroutines/f2;", "job", "Ld9/t0;", "accessor", "Lpo0/i;", "Ld9/a0;", "j", "(Ld9/c0;Lkotlinx/coroutines/f2;Ld9/t0;)Lpo0/i;", "previousPagingSource", "h", "(Ld9/o0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "a", "Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/Object;", "c", "Ld9/h0;", "Ld9/k;", ResidentOffersDataFactory.EMPTY_STRING, "d", "Ld9/k;", "refreshEvents", "e", "retryEvents", "Ld9/i0;", "f", "Lpo0/i;", "i", "()Lpo0/i;", "flow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,256:1\n32#2,10:257\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher\n*L\n227#1:257,10\n*E\n"})
public final class b0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Function1<Continuation<? super o0<Key, Value>>, Object> pagingSourceFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final Key initialKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final h0 config;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final k<Boolean> refreshEvents;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final k<Unit> retryEvents;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final po0.i<i0<Value>> flow;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B9\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\f\u0010\u0014¨\u0006\u0015"}, d2 = {"Ld9/b0$a;", ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/c0;", "snapshot", "Ld9/p0;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "Lkotlinx/coroutines/f2;", "job", "<init>", "(Ld9/c0;Ld9/p0;Lkotlinx/coroutines/f2;)V", "a", "Ld9/c0;", "b", "()Ld9/c0;", "Ld9/p0;", "c", "()Ld9/p0;", "Lkotlinx/coroutines/f2;", "()Lkotlinx/coroutines/f2;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final c0<Key, Value> snapshot;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private final PagingState<Key, Value> state;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final f2 job;

        public a(@NotNull c0<Key, Value> c0Var, @Nullable PagingState<Key, Value> pagingState, @NotNull f2 f2Var) {
            Intrinsics.checkNotNullParameter(c0Var, "snapshot");
            Intrinsics.checkNotNullParameter(f2Var, "job");
            this.snapshot = c0Var;
            this.state = pagingState;
            this.job = f2Var;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final f2 getJob() {
            return this.job;
        }

        @NotNull
        public final c0<Key, Value> b() {
            return this.snapshot;
        }

        @Nullable
        public final PagingState<Key, Value> c() {
            return this.state;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ld9/b0$b;", ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/r;", "Ld9/c0;", "pageFetcherSnapshot", "<init>", "(Ld9/b0;Ld9/c0;)V", "Ld9/h1;", "viewportHint", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/h1;)V", "Ld9/c0;", "getPageFetcherSnapshot$paging_common_release", "()Ld9/c0;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class b<Key, Value> implements r {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final c0<Key, Value> pageFetcherSnapshot;
        final /* synthetic */ b0<Key, Value> b;

        public b(@NotNull b0 b0Var, c0<Key, Value> c0Var) {
            Intrinsics.checkNotNullParameter(c0Var, "pageFetcherSnapshot");
            this.b = b0Var;
            this.pageFetcherSnapshot = c0Var;
        }

        @Override // d9.r
        public void a(@NotNull h1 viewportHint) {
            Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
            this.pageFetcherSnapshot.o(viewportHint);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ld9/b0$c;", "Ld9/f1;", "Ld9/k;", ResidentOffersDataFactory.EMPTY_STRING, "retryEventBus", "<init>", "(Ld9/b0;Ld9/k;)V", "retry", "()V", "refresh", "a", "Ld9/k;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class c implements f1 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final k<Unit> retryEventBus;
        final /* synthetic */ b0<Key, Value> b;

        public c(@NotNull b0 b0Var, k<Unit> kVar) {
            Intrinsics.checkNotNullParameter(kVar, "retryEventBus");
            this.b = b0Var;
            this.retryEventBus = kVar;
        }

        @Override // d9.f1
        public void refresh() {
            this.b.l();
        }

        @Override // d9.f1
        public void retry() {
            this.retryEventBus.b(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/z0;", "Ld9/i0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Ld9/z0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1", f = "PageFetcher.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n+ 2 FlowExt.kt\nandroidx/paging/FlowExtKt\n*L\n1#1,256:1\n105#2:257\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n*L\n125#1:257\n*E\n"})
    static final class d extends SuspendLambda implements Function2<z0<i0<Value>>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ r0<Key, Value> q;
        final /* synthetic */ b0<Key, Value> r;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lpo0/j;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1$1", f = "PageFetcher.kt", i = {}, l = {63, 63}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<po0.j<? super Boolean>, Continuation<? super Unit>, Object> {
            int o;
            private /* synthetic */ Object p;
            final /* synthetic */ t0<Key, Value> q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t0<Key, Value> t0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.q = t0Var;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.q, continuation);
                aVar.p = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0043  */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
            
                if (r7 == r0) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
            
                if (r1.emit(r7, r6) == r0) goto L23;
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
                    int r1 = r6.o
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L23
                    if (r1 == r4) goto L1b
                    if (r1 != r3) goto L13
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L53
                L13:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1b:
                    java.lang.Object r1 = r6.p
                    po0.j r1 = (po0.j) r1
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L3a
                L23:
                    kotlin.ResultKt.throwOnFailure(r7)
                    java.lang.Object r7 = r6.p
                    r1 = r7
                    po0.j r1 = (po0.j) r1
                    d9.t0<Key, Value> r7 = r6.q
                    if (r7 == 0) goto L3d
                    r6.p = r1
                    r6.o = r4
                    java.lang.Object r7 = r7.initialize(r6)
                    if (r7 != r0) goto L3a
                    goto L52
                L3a:
                    d9.r0$a r7 = (d9.r0.a) r7
                    goto L3e
                L3d:
                    r7 = r2
                L3e:
                    d9.r0$a r5 = d9.r0.a.LAUNCH_INITIAL_REFRESH
                    if (r7 != r5) goto L43
                    goto L44
                L43:
                    r4 = 0
                L44:
                    java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
                    r6.p = r2
                    r6.o = r3
                    java.lang.Object r6 = r1.emit(r7, r6)
                    if (r6 != r0) goto L53
                L52:
                    return r0
                L53:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: d9.b0.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Nullable
            public final Object invoke(@NotNull po0.j<? super Boolean> jVar, @Nullable Continuation<? super Unit> continuation) {
                return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/b0$a;", "previousGeneration", ResidentOffersDataFactory.EMPTY_STRING, "triggerRemoteRefresh", "<anonymous>", "(Ld9/b0$a;Z)Ld9/b0$a;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1$2", f = "PageFetcher.kt", i = {0, 1, 1}, l = {73, 77}, m = "invokeSuspend", n = {"previousGeneration", "previousGeneration", "pagingSource"}, s = {"L$0", "L$0", "L$1"})
        @SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$2\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,256:1\n32#2,10:257\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$2\n*L\n101#1:257,10\n*E\n"})
        static final class b extends SuspendLambda implements Function3<a<Key, Value>, Boolean, Continuation<? super a<Key, Value>>, Object> {
            Object o;
            int p;
            /* synthetic */ Object q;
            /* synthetic */ boolean r;
            final /* synthetic */ t0<Key, Value> s;
            final /* synthetic */ b0<Key, Value> t;

            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
                a(Object obj) {
                    super(0, obj, b0.class, "refresh", "refresh()V", 0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m43invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m43invoke() {
                    ((b0) ((CallableReference) this).receiver).l();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(t0<Key, Value> t0Var, b0<Key, Value> b0Var, Continuation<? super b> continuation) {
                super(3, continuation);
                this.s = t0Var;
                this.t = b0Var;
            }

            @Nullable
            public final Object a(@Nullable a<Key, Value> aVar, boolean z, @Nullable Continuation<? super a<Key, Value>> continuation) {
                b bVar = new b(this.s, this.t, continuation);
                bVar.q = aVar;
                bVar.r = z;
                return bVar.invokeSuspend(Unit.INSTANCE);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((a) obj, ((Boolean) obj2).booleanValue(), (Continuation) obj3);
            }

            /* JADX WARN: Code duplicated, block: B:36:0x007c  */
            /* JADX WARN: Code duplicated, block: B:37:0x0081  */
            /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
            /* JADX WARN: Code duplicated, block: B:52:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:54:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:58:0x00be  */
            /* JADX WARN: Code duplicated, block: B:60:0x00c1  */
            /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
            /* JADX WARN: Code duplicated, block: B:65:0x00d0  */
            /* JADX WARN: Code duplicated, block: B:67:0x00dd  */
            /* JADX WARN: Instruction removed from duplicated block: B:67:0x00dd, please report this as an issue */
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                a aVar;
                c0<Key, Value> c0VarB;
                t0<Key, Value> t0Var;
                o0 o0Var;
                PagingState<Key, Value> pagingStateC;
                c0<Key, Value> c0VarB2;
                o0 o0Var2;
                List<o0.b.c<Key, Value>> listC;
                List<o0.b.c<Key, Value>> list;
                PagingState<Key, Value> pagingStateC2;
                List<o0.b.c<Key, Value>> listC2;
                Integer anchorPosition;
                PagingState<Key, Value> pagingState;
                Object objD;
                n0 n0Var;
                f2 job;
                c0<Key, Value> c0VarB3;
                Integer anchorPosition2;
                PagingState<Key, Value> pagingStateC3;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.p;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    a aVar2 = (a) this.q;
                    if (this.r && (t0Var = this.s) != null) {
                        t0Var.a();
                    }
                    b0<Key, Value> b0Var = this.t;
                    o0<Key, Value> o0VarV = (aVar2 == null || (c0VarB = aVar2.b()) == null) ? null : c0VarB.v();
                    this.q = aVar2;
                    this.p = 1;
                    Object objH = b0Var.h(o0VarV, this);
                    if (objH != coroutine_suspended) {
                        aVar = aVar2;
                        obj = objH;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    aVar = (a) this.q;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o0Var2 = (o0) this.o;
                    aVar = (a) this.q;
                    ResultKt.throwOnFailure(obj);
                }
                pagingStateC = (PagingState) obj;
                o0Var = o0Var2;
                if (pagingStateC != null) {
                    listC = pagingStateC.c();
                } else {
                    listC = null;
                }
                list = listC;
                if ((list != null || list.isEmpty()) && aVar != null && (pagingStateC2 = aVar.c()) != null && (listC2 = pagingStateC2.c()) != null && (!listC2.isEmpty())) {
                }
                if (pagingStateC != null) {
                    anchorPosition = pagingStateC.getAnchorPosition();
                } else {
                    anchorPosition = null;
                }
                if (anchorPosition == null) {
                    if (aVar != null || (pagingStateC3 = aVar.c()) == null) {
                        anchorPosition2 = null;
                    } else {
                        anchorPosition2 = pagingStateC3.getAnchorPosition();
                    }
                    if (anchorPosition2 != null) {
                        pagingStateC = aVar.c();
                    }
                }
                pagingState = pagingStateC;
                if (pagingState == null) {
                    objD = ((b0) this.t).initialKey;
                } else {
                    objD = o0Var.d(pagingState);
                    n0Var = n0.a;
                    if (n0Var.a(3)) {
                        n0Var.b(3, "Refresh key " + objD + " returned from PagingSource " + o0Var, null);
                    }
                }
                Object obj2 = objD;
                if (aVar != null && (c0VarB3 = aVar.b()) != null) {
                    c0VarB3.p();
                }
                if (aVar != null && (job = aVar.getJob()) != null) {
                    f2.a.b(job, (CancellationException) null, 1, (Object) null);
                }
                return new a(new c0(obj2, o0Var, ((b0) this.t).config, ((b0) this.t).retryEvents.a(), this.s, pagingState, new a(this.t)), pagingState, i2.b((f2) null, 1, (Object) null));
                o0 o0Var3 = (o0) obj;
                if (aVar != null && (c0VarB2 = aVar.b()) != null) {
                    this.q = aVar;
                    this.o = o0Var3;
                    this.p = 2;
                    Object objR = c0VarB2.r(this);
                    if (objR != coroutine_suspended) {
                        o0Var2 = o0Var3;
                        obj = objR;
                        pagingStateC = (PagingState) obj;
                        o0Var = o0Var2;
                    }
                    return coroutine_suspended;
                }
                o0Var = o0Var3;
                pagingStateC = null;
                if (pagingStateC != null) {
                    listC = pagingStateC.c();
                } else {
                    listC = null;
                }
                list = listC;
                pagingStateC = list != null ? aVar.c() : aVar.c();
                if (pagingStateC != null) {
                    anchorPosition = pagingStateC.getAnchorPosition();
                } else {
                    anchorPosition = null;
                }
                if (anchorPosition == null) {
                    if (aVar != null) {
                        anchorPosition2 = null;
                    } else {
                        anchorPosition2 = null;
                    }
                    if (anchorPosition2 != null) {
                        pagingStateC = aVar.c();
                    }
                }
                pagingState = pagingStateC;
                if (pagingState == null) {
                    objD = ((b0) this.t).initialKey;
                } else {
                    objD = o0Var.d(pagingState);
                    n0Var = n0.a;
                    if (n0Var.a(3)) {
                        n0Var.b(3, "Refresh key " + objD + " returned from PagingSource " + o0Var, null);
                    }
                }
                Object obj3 = objD;
                if (aVar != null) {
                    c0VarB3.p();
                }
                if (aVar != null) {
                    f2.a.b(job, (CancellationException) null, 1, (Object) null);
                }
                return new a(new c0(obj3, o0Var, ((b0) this.t).config, ((b0) this.t).retryEvents.a(), this.s, pagingState, new a(this.t)), pagingState, i2.b((f2) null, 1, (Object) null));
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a0;", "it", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Ld9/a0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1$3$downstreamFlow$1", f = "PageFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$3$downstreamFlow$1\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,256:1\n32#2,10:257\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$3$downstreamFlow$1\n*L\n128#1:257,10\n*E\n"})
        static final class c extends SuspendLambda implements Function2<a0<Value>, Continuation<? super Unit>, Object> {
            int o;
            /* synthetic */ Object p;

            c(Continuation<? super c> continuation) {
                super(2, continuation);
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull a0<Value> a0Var, @Nullable Continuation<? super Unit> continuation) {
                return create(a0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                c cVar = new c(continuation);
                cVar.p = obj;
                return cVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                a0 a0Var = (a0) this.p;
                n0 n0Var = n0.a;
                if (n0Var.a(2)) {
                    n0Var.b(2, "Sent " + a0Var, null);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: d9.b0$d$d, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* synthetic */ class C0145d implements po0.j, FunctionAdapter {
            final /* synthetic */ z0<i0<Value>> a;

            C0145d(z0<i0<Value>> z0Var) {
                this.a = z0Var;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull i0<Value> i0Var, @NotNull Continuation<? super Unit> continuation) {
                Object objR = this.a.r(i0Var, continuation);
                return objR == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objR : Unit.INSTANCE;
            }

            public final boolean equals(@Nullable Object obj) {
                if ((obj instanceof po0.j) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @NotNull
            public final Function<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(2, this.a, z0.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@"}, d2 = {"T", "R", "Lpo0/j;", "it", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1", f = "PageFetcher.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$simpleMapLatest$1\n+ 2 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n*L\n1#1,224:1\n127#2:225\n126#2,8:226\n*E\n"})
        public static final class e extends SuspendLambda implements Function3<po0.j<? super i0<Value>>, a<Key, Value>, Continuation<? super Unit>, Object> {
            int o;
            private /* synthetic */ Object p;
            /* synthetic */ Object q;
            final /* synthetic */ b0 r;
            final /* synthetic */ t0 s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Continuation continuation, b0 b0Var, t0 t0Var) {
                super(3, continuation);
                this.r = b0Var;
                this.s = t0Var;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull po0.j<? super i0<Value>> jVar, a<Key, Value> aVar, @Nullable Continuation<? super Unit> continuation) {
                e eVar = new e(continuation, this.r, this.s);
                eVar.p = jVar;
                eVar.q = aVar;
                return eVar.invokeSuspend(Unit.INSTANCE);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    po0.j jVar = (po0.j) this.p;
                    a aVar = (a) this.q;
                    po0.i iVarU = po0.k.U(this.r.j(aVar.b(), aVar.getJob(), this.s), new c(null));
                    b0 b0Var = this.r;
                    i0 i0Var = new i0(iVarU, new c(b0Var, b0Var.retryEvents), new b(this.r, aVar.b()), null, 8, null);
                    this.o = 1;
                    if (jVar.emit(i0Var, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(r0<Key, Value> r0Var, b0<Key, Value> b0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.q = r0Var;
            this.r = b0Var;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull z0<i0<Value>> z0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.q, this.r, continuation);
            dVar.p = obj;
            return dVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z0 z0Var = (z0) this.p;
                r0<Key, Value> r0Var = this.q;
                t0 t0VarA = r0Var != null ? u0.a(z0Var, r0Var) : null;
                po0.i iVarD = n.d(po0.k.A(n.c(po0.k.V(((b0) this.r).refreshEvents.a(), new a(t0VarA, null)), null, new b(t0VarA, this.r, null))), new e(null, this.r, t0VarA));
                C0145d c0145d = new C0145d(z0Var);
                this.o = 1;
                if (iVarD.collect(c0145d, this) == coroutine_suspended) {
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

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PageFetcher", f = "PageFetcher.kt", i = {0, 0}, l = {210}, m = "generateNewPagingSource", n = {"this", "previousPagingSource"}, s = {"L$0", "L$1"})
    static final class e extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        final /* synthetic */ b0<Key, Value> r;
        int s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(b0<Key, Value> b0Var, Continuation<? super e> continuation) {
            super(continuation);
            this.r = b0Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return this.r.h(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        f(Object obj) {
            super(0, obj, b0.class, "invalidate", "invalidate()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m44invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m44invoke() {
            ((b0) ((CallableReference) this).receiver).k();
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        g(Object obj) {
            super(0, obj, b0.class, "invalidate", "invalidate()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m45invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m45invoke() {
            ((b0) ((CallableReference) this).receiver).k();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/z0;", "Ld9/a0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Ld9/z0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1", f = "PageFetcher.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$injectRemoteEvents$1\n+ 2 FlowExt.kt\nandroidx/paging/FlowExtKt\n*L\n1#1,256:1\n138#2:257\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$injectRemoteEvents$1\n*L\n161#1:257\n*E\n"})
    static final class h extends SuspendLambda implements Function2<z0<a0<Value>>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ t0<Key, Value> q;
        final /* synthetic */ c0<Key, Value> r;
        final /* synthetic */ z s;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a0;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class a<T> implements po0.j {
            final /* synthetic */ z0<a0<Value>> a;

            a(z0<a0<Value>> z0Var) {
                this.a = z0Var;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull a0<Value> a0Var, @NotNull Continuation<? super Unit> continuation) {
                Object objR = this.a.r(a0Var, continuation);
                return objR == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objR : Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Ld9/z0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Ld9/z0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1", f = "PageFetcher.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,224:1\n13644#2,3:225\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2\n*L\n144#1:225,3\n*E\n"})
        public static final class b extends SuspendLambda implements Function2<z0<a0<Value>>, Continuation<? super Unit>, Object> {
            int o;
            private /* synthetic */ Object p;
            final /* synthetic */ po0.i q;
            final /* synthetic */ po0.i r;
            final /* synthetic */ z s;

            @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@"}, d2 = {"T1", "T2", "R", "t1", "t2", "Ld9/h;", "updateFrom", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$1", f = "PageFetcher.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1\n+ 2 PageFetcher.kt\nandroidx/paging/PageFetcher$injectRemoteEvents$1\n*L\n1#1,224:1\n162#2,38:225\n*E\n"})
            public static final class a extends SuspendLambda implements Function4<LoadStates, a0<Value>, d9.h, Continuation<? super Unit>, Object> {
                int o;
                /* synthetic */ Object p;
                /* synthetic */ Object q;
                /* synthetic */ Object r;
                final /* synthetic */ z0<a0<Value>> s;
                final /* synthetic */ z t;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(z0 z0Var, Continuation continuation, z zVar) {
                    super(4, continuation);
                    this.t = zVar;
                    this.s = z0Var;
                }

                @Nullable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(LoadStates loadStates, a0<Value> a0Var, @NotNull d9.h hVar, @Nullable Continuation<? super Unit> continuation) {
                    a aVar = new a(this.s, continuation, this.t);
                    aVar.p = loadStates;
                    aVar.q = a0Var;
                    aVar.r = hVar;
                    return aVar.invokeSuspend(Unit.INSTANCE);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) throws NoWhenBranchMatchedException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.o;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Object obj2 = this.p;
                        Object obj3 = this.q;
                        d9.h hVar = (d9.h) this.r;
                        z0<a0<Value>> z0Var = this.s;
                        Object cVar = (a0) obj3;
                        LoadStates loadStates = (LoadStates) obj2;
                        if (hVar == d9.h.RECEIVER) {
                            cVar = new a0.c(this.t.d(), loadStates);
                        } else if (cVar instanceof a0.b) {
                            a0.b bVar = (a0.b) cVar;
                            this.t.b(bVar.getSourceLoadStates());
                            cVar = a0.b.e(bVar, null, null, 0, 0, bVar.getSourceLoadStates(), loadStates, 15, null);
                        } else if (cVar instanceof a0.a) {
                            this.t.c(((a0.a) cVar).getLoadType(), u.NotLoading.INSTANCE.b());
                        } else {
                            if (!(cVar instanceof a0.c)) {
                                if (cVar instanceof a0.d) {
                                    throw new IllegalStateException("Paging generated an event to display a static list that\n originated from a paginated source. If you see this\n exception, it is most likely a bug in the library.\n Please file a bug so we can fix it at:\n https://issuetracker.google.com/issues/new?component=413106");
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            a0.c cVar2 = (a0.c) cVar;
                            this.t.b(cVar2.getSource());
                            cVar = new a0.c(cVar2.getSource(), loadStates);
                        }
                        this.o = 1;
                        if (z0Var.r(cVar, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: d9.b0$h$b$b, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1", f = "FlowExt.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$1$1\n*L\n1#1,224:1\n*E\n"})
            public static final class C0146b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int o;
                final /* synthetic */ z0<a0<Value>> p;
                final /* synthetic */ po0.i q;
                final /* synthetic */ AtomicInteger r;
                final /* synthetic */ g1 s;
                final /* synthetic */ int t;

                /* JADX INFO: renamed from: d9.b0$h$b$b$a */
                @Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T1", "T2", "R", ResidentOffersDataFactory.EMPTY_STRING, "value", ResidentOffersDataFactory.EMPTY_STRING, "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$1$1$1\n*L\n1#1,224:1\n*E\n"})
                public static final class a<T> implements po0.j {
                    final /* synthetic */ g1 a;
                    final /* synthetic */ int b;

                    /* JADX INFO: renamed from: d9.b0$h$b$b$a$a, reason: collision with other inner class name */
                    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$1$1$1$emit$1\n*L\n1#1,224:1\n*E\n"})
                    static final class C0147a extends ContinuationImpl {
                        /* synthetic */ Object o;
                        int p;

                        C0147a(Continuation continuation) {
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.o = obj;
                            this.p |= Integer.MIN_VALUE;
                            return a.this.emit(null, this);
                        }
                    }

                    public a(g1 g1Var, int i) {
                        this.a = g1Var;
                        this.b = i;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
                    
                        if (kotlinx.coroutines.s3.a(r0) == r1) goto L21;
                     */
                    @org.jetbrains.annotations.Nullable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(@org.jetbrains.annotations.Nullable java.lang.Object r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof d9.b0.h.b.C0146b.a.C0147a
                            if (r0 == 0) goto L13
                            r0 = r7
                            d9.b0$h$b$b$a$a r0 = (d9.b0.h.b.C0146b.a.C0147a) r0
                            int r1 = r0.p
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.p = r1
                            goto L18
                        L13:
                            d9.b0$h$b$b$a$a r0 = new d9.b0$h$b$b$a$a
                            r0.<init>(r7)
                        L18:
                            java.lang.Object r7 = r0.o
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r2 = r0.p
                            r3 = 2
                            r4 = 1
                            if (r2 == 0) goto L38
                            if (r2 == r4) goto L34
                            if (r2 != r3) goto L2c
                            kotlin.ResultKt.throwOnFailure(r7)
                            goto L51
                        L2c:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L34:
                            kotlin.ResultKt.throwOnFailure(r7)
                            goto L48
                        L38:
                            kotlin.ResultKt.throwOnFailure(r7)
                            d9.g1 r7 = r5.a
                            int r5 = r5.b
                            r0.p = r4
                            java.lang.Object r5 = r7.a(r5, r6, r0)
                            if (r5 != r1) goto L48
                            goto L50
                        L48:
                            r0.p = r3
                            java.lang.Object r5 = kotlinx.coroutines.s3.a(r0)
                            if (r5 != r1) goto L51
                        L50:
                            return r1
                        L51:
                            kotlin.Unit r5 = kotlin.Unit.INSTANCE
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: d9.b0.h.b.C0146b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0146b(po0.i iVar, AtomicInteger atomicInteger, z0 z0Var, g1 g1Var, int i, Continuation continuation) {
                    super(2, continuation);
                    this.q = iVar;
                    this.r = atomicInteger;
                    this.s = g1Var;
                    this.t = i;
                    this.p = z0Var;
                }

                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C0146b(this.q, this.r, this.p, this.s, this.t, continuation);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.o;
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            po0.i iVar = this.q;
                            a aVar = new a(this.s, this.t);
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
                        if (this.r.decrementAndGet() == 0) {
                            oo0.y.a.a(this.p, (Throwable) null, 1, (Object) null);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        if (this.r.decrementAndGet() == 0) {
                            oo0.y.a.a(this.p, (Throwable) null, 1, (Object) null);
                        }
                        throw th2;
                    }
                }

                @Nullable
                public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T1", "T2", "R", ResidentOffersDataFactory.EMPTY_STRING, "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$2\n*L\n1#1,224:1\n*E\n"})
            public static final class c extends Lambda implements Function0<Unit> {
                final /* synthetic */ kotlinx.coroutines.a0 l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(kotlinx.coroutines.a0 a0Var) {
                    super(0);
                    this.l = a0Var;
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m46invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m46invoke() {
                    f2.a.b(this.l, (CancellationException) null, 1, (Object) null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(po0.i iVar, po0.i iVar2, Continuation continuation, z zVar) {
                super(2, continuation);
                this.q = iVar;
                this.r = iVar2;
                this.s = zVar;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull z0<a0<Value>> z0Var, @Nullable Continuation<? super Unit> continuation) {
                return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                b bVar = new b(this.q, this.r, continuation, this.s);
                bVar.p = obj;
                return bVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    z0 z0Var = (z0) this.p;
                    AtomicInteger atomicInteger = new AtomicInteger(2);
                    g1 g1Var = new g1(new a(z0Var, null, this.s));
                    kotlinx.coroutines.a0 a0VarB = i2.b((f2) null, 1, (Object) null);
                    int i2 = 0;
                    po0.i[] iVarArr = {this.q, this.r};
                    int i3 = 0;
                    while (i3 < 2) {
                        z0 z0Var2 = z0Var;
                        z0Var = z0Var2;
                        kotlinx.coroutines.i.d(z0Var, a0VarB, (kotlinx.coroutines.r0) null, new C0146b(iVarArr[i3], atomicInteger, z0Var2, g1Var, i2, null), 2, (Object) null);
                        i3++;
                        atomicInteger = atomicInteger;
                        i2++;
                        g1Var = g1Var;
                    }
                    c cVar = new c(a0VarB);
                    this.o = 1;
                    if (z0Var.V(cVar, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(t0<Key, Value> t0Var, c0<Key, Value> c0Var, z zVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.q = t0Var;
            this.r = c0Var;
            this.s = zVar;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull z0<a0<Value>> z0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            h hVar = new h(this.q, this.r, this.s, continuation);
            hVar.p = obj;
            return hVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z0 z0Var = (z0) this.p;
                po0.i iVarA = y0.a(new b(this.q.getState(), this.r.u(), null, this.s));
                a aVar = new a(z0Var);
                this.o = 1;
                if (iVarA.collect(aVar, this) == coroutine_suspended) {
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

    public b0(@NotNull Function1<? super Continuation<? super o0<Key, Value>>, ? extends Object> function1, @Nullable Key key, @NotNull h0 h0Var, @Nullable r0<Key, Value> r0Var) {
        Intrinsics.checkNotNullParameter(function1, "pagingSourceFactory");
        Intrinsics.checkNotNullParameter(h0Var, "config");
        this.pagingSourceFactory = function1;
        this.initialKey = key;
        this.config = h0Var;
        this.refreshEvents = new k<>(null, 1, null);
        this.retryEvents = new k<>(null, 1, null);
        this.flow = y0.a(new d(r0Var, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object h(o0<Key, Value> o0Var, Continuation<? super o0<Key, Value>> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.s = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, continuation);
            }
        } else {
            eVar = new e(this, continuation);
        }
        Object objInvoke = eVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Function1<Continuation<? super o0<Key, Value>>, Object> function1 = this.pagingSourceFactory;
            eVar.o = this;
            eVar.p = o0Var;
            eVar.s = 1;
            objInvoke = function1.invoke(eVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o0Var = (o0) eVar.p;
            this = (b0) eVar.o;
            ResultKt.throwOnFailure(objInvoke);
        }
        o0 o0Var2 = (o0) objInvoke;
        if (o0Var2 instanceof j) {
            ((j) o0Var2).a(this.config.pageSize);
        }
        if (o0Var2 == o0Var) {
            throw new IllegalStateException("An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource.");
        }
        o0Var2.g(new f(this));
        if (o0Var != null) {
            o0Var.h(new g(this));
        }
        if (o0Var != null) {
            o0Var.e();
        }
        n0 n0Var = n0.a;
        if (n0Var.a(3)) {
            n0Var.b(3, "Generated new PagingSource " + o0Var2, null);
        }
        return o0Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final po0.i<a0<Value>> j(c0<Key, Value> c0Var, f2 f2Var, t0<Key, Value> t0Var) {
        return t0Var == null ? c0Var.u() : d9.f.a(f2Var, new h(t0Var, c0Var, new z(), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        this.refreshEvents.b(Boolean.FALSE);
    }

    @NotNull
    public final po0.i<i0<Value>> i() {
        return this.flow;
    }

    public final void l() {
        this.refreshEvents.b(Boolean.TRUE);
    }
}
