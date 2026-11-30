package w8;

import androidx.recyclerview.widget.LinearLayoutManager;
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
import kotlin.coroutines.jvm.internal.Boxing;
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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0003\u001f!#B[\u0012(\u0010\u0007\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JI\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00180\u0017*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ2\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00062\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u0011R6\u0010\u0007\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R#\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010,0\u00178\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lw8/b0;", "", "Key", "Value", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lw8/o0;", "pagingSourceFactory", "initialKey", "Lw8/h0;", "config", "Lw8/r0;", "remoteMediator", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lw8/h0;Lw8/r0;)V", "", "k", "()V", "Lw8/c0;", "Lkotlinx/coroutines/f2;", "job", "Lw8/t0;", "accessor", "Lln0/i;", "Lw8/a0;", "j", "(Lw8/c0;Lkotlinx/coroutines/f2;Lw8/t0;)Lln0/i;", "previousPagingSource", "h", "(Lw8/o0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "a", "Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/Object;", "c", "Lw8/h0;", "Lw8/k;", "", com.baidu.mapsdkplatform.comapi.d.a, "Lw8/k;", "refreshEvents", "e", "retryEvents", "Lw8/i0;", "f", "Lln0/i;", "i", "()Lln0/i;", "flow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,256:1\n32#2,10:257\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher\n*L\n227#1:257,10\n*E\n"})
public final class b0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function1<Continuation<? super o0<Key, Value>>, Object> pagingSourceFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Key initialKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final h0 config;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final k<Boolean> refreshEvents;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final k<Unit> retryEvents;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ln0.i<i0<Value>> flow;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B9\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\f\u0010\u0014¨\u0006\u0015"}, d2 = {"Lw8/b0$a;", "", "Key", "Value", "Lw8/c0;", "snapshot", "Lw8/p0;", "state", "Lkotlinx/coroutines/f2;", "job", "<init>", "(Lw8/c0;Lw8/p0;Lkotlinx/coroutines/f2;)V", "a", "Lw8/c0;", "b", "()Lw8/c0;", "Lw8/p0;", "c", "()Lw8/p0;", "Lkotlinx/coroutines/f2;", "()Lkotlinx/coroutines/f2;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final c0<Key, Value> snapshot;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final PagingState<Key, Value> state;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final f2 job;

        public a(c0<Key, Value> c0Var, PagingState<Key, Value> pagingState, f2 f2Var) {
            Intrinsics.checkNotNullParameter(c0Var, "snapshot");
            Intrinsics.checkNotNullParameter(f2Var, "job");
            this.snapshot = c0Var;
            this.state = pagingState;
            this.job = f2Var;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final f2 getJob() {
            return this.job;
        }

        public final c0<Key, Value> b() {
            return this.snapshot;
        }

        public final PagingState<Key, Value> c() {
            return this.state;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lw8/b0$b;", "", "Key", "Value", "Lw8/r;", "Lw8/c0;", "pageFetcherSnapshot", "<init>", "(Lw8/b0;Lw8/c0;)V", "Lw8/h1;", "viewportHint", "", "a", "(Lw8/h1;)V", "Lw8/c0;", "getPageFetcherSnapshot$paging_common_release", "()Lw8/c0;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class b<Key, Value> implements r {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final c0<Key, Value> pageFetcherSnapshot;
        final /* synthetic */ b0<Key, Value> b;

        public b(b0 b0Var, c0<Key, Value> c0Var) {
            Intrinsics.checkNotNullParameter(c0Var, "pageFetcherSnapshot");
            this.b = b0Var;
            this.pageFetcherSnapshot = c0Var;
        }

        @Override // w8.r
        public void a(h1 viewportHint) {
            Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
            this.pageFetcherSnapshot.o(viewportHint);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lw8/b0$c;", "Lw8/f1;", "Lw8/k;", "", "retryEventBus", "<init>", "(Lw8/b0;Lw8/k;)V", "retry", "()V", "refresh", "a", "Lw8/k;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class c implements f1 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final k<Unit> retryEventBus;
        final /* synthetic */ b0<Key, Value> b;

        public c(b0 b0Var, k<Unit> kVar) {
            Intrinsics.checkNotNullParameter(kVar, "retryEventBus");
            this.b = b0Var;
            this.retryEventBus = kVar;
        }

        @Override // w8.f1
        public void refresh() {
            this.b.l();
        }

        @Override // w8.f1
        public void retry() {
            this.retryEventBus.b(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/z0;", "Lw8/i0;", "", "<anonymous>", "(Lw8/z0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1", f = "PageFetcher.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n+ 2 FlowExt.kt\nandroidx/paging/FlowExtKt\n*L\n1#1,256:1\n105#2:257\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n*L\n125#1:257\n*E\n"})
    static final class d extends SuspendLambda implements Function2<z0<i0<Value>>, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ r0<Key, Value> l;
        final /* synthetic */ b0<Key, Value> m;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lln0/j;", "", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1$1", f = "PageFetcher.kt", i = {}, l = {63, 63}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<ln0.j<? super Boolean>, Continuation<? super Unit>, Object> {
            int j;
            private /* synthetic */ Object k;
            final /* synthetic */ t0<Key, Value> l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t0<Key, Value> t0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.l = t0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.l, continuation);
                aVar.k = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0043  */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
            
                if (r7 == r0) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
            
                if (r1.emit(r7, r6) == r0) goto L23;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                ln0.j jVar;
                r0.a aVar;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i != 0) {
                    if (i == 1) {
                        jVar = (ln0.j) this.k;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                jVar = (ln0.j) this.k;
                t0<Key, Value> t0Var = this.l;
                if (t0Var != null) {
                    this.k = jVar;
                    this.j = 1;
                    obj = t0Var.initialize(this);
                } else {
                    aVar = null;
                    Boolean boolBoxBoolean = Boxing.boxBoolean(aVar == r0.a.LAUNCH_INITIAL_REFRESH);
                    this.k = null;
                    this.j = 2;
                }
                return coroutine_suspended;
                aVar = (r0.a) obj;
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(aVar == r0.a.LAUNCH_INITIAL_REFRESH);
                this.k = null;
                this.j = 2;
            }

            public final Object invoke(ln0.j<? super Boolean> jVar, Continuation<? super Unit> continuation) {
                return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "Key", "Value", "Lw8/b0$a;", "previousGeneration", "", "triggerRemoteRefresh", "<anonymous>", "(Lw8/b0$a;Z)Lw8/b0$a;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1$2", f = "PageFetcher.kt", i = {0, 1, 1}, l = {73, 77}, m = "invokeSuspend", n = {"previousGeneration", "previousGeneration", "pagingSource"}, s = {"L$0", "L$0", "L$1"})
        @SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$2\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,256:1\n32#2,10:257\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$2\n*L\n101#1:257,10\n*E\n"})
        static final class b extends SuspendLambda implements Function3<a<Key, Value>, Boolean, Continuation<? super a<Key, Value>>, Object> {
            Object j;
            int k;
            /* synthetic */ Object l;
            /* synthetic */ boolean m;
            final /* synthetic */ t0<Key, Value> n;
            final /* synthetic */ b0<Key, Value> o;

            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
                a(Object obj) {
                    super(0, obj, b0.class, "refresh", "refresh()V", 0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m52invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m52invoke() {
                    ((b0) ((CallableReference) this).receiver).l();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(t0<Key, Value> t0Var, b0<Key, Value> b0Var, Continuation<? super b> continuation) {
                super(3, continuation);
                this.n = t0Var;
                this.o = b0Var;
            }

            public final Object a(a<Key, Value> aVar, boolean z, Continuation<? super a<Key, Value>> continuation) {
                b bVar = new b(this.n, this.o, continuation);
                bVar.l = aVar;
                bVar.m = z;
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
            public final Object invokeSuspend(Object obj) {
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
                int i = this.k;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    a aVar2 = (a) this.l;
                    if (this.m && (t0Var = this.n) != null) {
                        t0Var.a();
                    }
                    b0<Key, Value> b0Var = this.o;
                    o0<Key, Value> o0VarV = (aVar2 == null || (c0VarB = aVar2.b()) == null) ? null : c0VarB.v();
                    this.l = aVar2;
                    this.k = 1;
                    Object objH = b0Var.h(o0VarV, this);
                    if (objH != coroutine_suspended) {
                        aVar = aVar2;
                        obj = objH;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    aVar = (a) this.l;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o0Var2 = (o0) this.j;
                    aVar = (a) this.l;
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
                    objD = ((b0) this.o).initialKey;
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
                return new a(new c0(obj2, o0Var, ((b0) this.o).config, ((b0) this.o).retryEvents.a(), this.n, pagingState, new a(this.o)), pagingState, i2.b((f2) null, 1, (Object) null));
                o0 o0Var3 = (o0) obj;
                if (aVar != null && (c0VarB2 = aVar.b()) != null) {
                    this.l = aVar;
                    this.j = o0Var3;
                    this.k = 2;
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
                    objD = ((b0) this.o).initialKey;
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
                return new a(new c0(obj3, o0Var, ((b0) this.o).config, ((b0) this.o).retryEvents.a(), this.n, pagingState, new a(this.o)), pagingState, i2.b((f2) null, 1, (Object) null));
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a0;", "it", "", "<anonymous>", "(Lw8/a0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1$3$downstreamFlow$1", f = "PageFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$3$downstreamFlow$1\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,256:1\n32#2,10:257\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$3$downstreamFlow$1\n*L\n128#1:257,10\n*E\n"})
        static final class c extends SuspendLambda implements Function2<a0<Value>, Continuation<? super Unit>, Object> {
            int j;
            /* synthetic */ Object k;

            c(Continuation<? super c> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(a0<Value> a0Var, Continuation<? super Unit> continuation) {
                return create(a0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(continuation);
                cVar.k = obj;
                return cVar;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                a0 a0Var = (a0) this.k;
                n0 n0Var = n0.a;
                if (n0Var.a(2)) {
                    n0Var.b(2, "Sent " + a0Var, null);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: w8.b0$d$d, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* synthetic */ class C0262d implements ln0.j, FunctionAdapter {
            final /* synthetic */ z0<i0<Value>> a;

            C0262d(z0<i0<Value>> z0Var) {
                this.a = z0Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(i0<Value> i0Var, Continuation<? super Unit> continuation) {
                Object objO = this.a.o(i0Var, continuation);
                return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : Unit.INSTANCE;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof ln0.j) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            public final Function<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(2, this.a, z0.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@"}, d2 = {"T", "R", "Lln0/j;", "it", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1", f = "PageFetcher.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$simpleMapLatest$1\n+ 2 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n*L\n1#1,224:1\n127#2:225\n126#2,8:226\n*E\n"})
        public static final class e extends SuspendLambda implements Function3<ln0.j<? super i0<Value>>, a<Key, Value>, Continuation<? super Unit>, Object> {
            int j;
            private /* synthetic */ Object k;
            /* synthetic */ Object l;
            final /* synthetic */ b0 m;
            final /* synthetic */ t0 n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Continuation continuation, b0 b0Var, t0 t0Var) {
                super(3, continuation);
                this.m = b0Var;
                this.n = t0Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ln0.j<? super i0<Value>> jVar, a<Key, Value> aVar, Continuation<? super Unit> continuation) {
                e eVar = new e(continuation, this.m, this.n);
                eVar.k = jVar;
                eVar.l = aVar;
                return eVar.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.j jVar = (ln0.j) this.k;
                    a aVar = (a) this.l;
                    ln0.i iVarT = ln0.k.T(this.m.j(aVar.b(), aVar.getJob(), this.n), new c(null));
                    b0 b0Var = this.m;
                    i0 i0Var = new i0(iVarT, new c(b0Var, b0Var.retryEvents), new b(this.m, aVar.b()), null, 8, null);
                    this.j = 1;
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
            this.l = r0Var;
            this.m = b0Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(z0<i0<Value>> z0Var, Continuation<? super Unit> continuation) {
            return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.l, this.m, continuation);
            dVar.k = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z0 z0Var = (z0) this.k;
                r0<Key, Value> r0Var = this.l;
                t0 t0VarA = r0Var != null ? u0.a(z0Var, r0Var) : null;
                ln0.i iVarD = n.d(ln0.k.A(n.c(ln0.k.U(((b0) this.m).refreshEvents.a(), new a(t0VarA, null)), null, new b(t0VarA, this.m, null))), new e(null, this.m, t0VarA));
                C0262d c0262d = new C0262d(z0Var);
                this.j = 1;
                if (iVarD.collect(c0262d, this) == coroutine_suspended) {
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
        Object j;
        Object k;
        /* synthetic */ Object l;
        final /* synthetic */ b0<Key, Value> m;
        int n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(b0<Key, Value> b0Var, Continuation<? super e> continuation) {
            super(continuation);
            this.m = b0Var;
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= LinearLayoutManager.INVALID_OFFSET;
            return this.m.h(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        f(Object obj) {
            super(0, obj, b0.class, "invalidate", "invalidate()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m53invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m53invoke() {
            ((b0) ((CallableReference) this).receiver).k();
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        g(Object obj) {
            super(0, obj, b0.class, "invalidate", "invalidate()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m54invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m54invoke() {
            ((b0) ((CallableReference) this).receiver).k();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/z0;", "Lw8/a0;", "", "<anonymous>", "(Lw8/z0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1", f = "PageFetcher.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$injectRemoteEvents$1\n+ 2 FlowExt.kt\nandroidx/paging/FlowExtKt\n*L\n1#1,256:1\n138#2:257\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$injectRemoteEvents$1\n*L\n161#1:257\n*E\n"})
    static final class h extends SuspendLambda implements Function2<z0<a0<Value>>, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ t0<Key, Value> l;
        final /* synthetic */ c0<Key, Value> m;
        final /* synthetic */ z n;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a0;", "it", "", "a", "(Lw8/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class a<T> implements ln0.j {
            final /* synthetic */ z0<a0<Value>> a;

            a(z0<a0<Value>> z0Var) {
                this.a = z0Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(a0<Value> a0Var, Continuation<? super Unit> continuation) {
                Object objO = this.a.o(a0Var, continuation);
                return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lw8/z0;", "", "<anonymous>", "(Lw8/z0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1", f = "PageFetcher.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,224:1\n13644#2,3:225\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2\n*L\n144#1:225,3\n*E\n"})
        public static final class b extends SuspendLambda implements Function2<z0<a0<Value>>, Continuation<? super Unit>, Object> {
            int j;
            private /* synthetic */ Object k;
            final /* synthetic */ ln0.i l;
            final /* synthetic */ ln0.i m;
            final /* synthetic */ z n;

            @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@"}, d2 = {"T1", "T2", "R", "t1", "t2", "Lw8/h;", "updateFrom", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$1", f = "PageFetcher.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1\n+ 2 PageFetcher.kt\nandroidx/paging/PageFetcher$injectRemoteEvents$1\n*L\n1#1,224:1\n162#2,38:225\n*E\n"})
            public static final class a extends SuspendLambda implements Function4<LoadStates, a0<Value>, w8.h, Continuation<? super Unit>, Object> {
                int j;
                /* synthetic */ Object k;
                /* synthetic */ Object l;
                /* synthetic */ Object m;
                final /* synthetic */ z0<a0<Value>> n;
                final /* synthetic */ z o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(z0 z0Var, Continuation continuation, z zVar) {
                    super(4, continuation);
                    this.o = zVar;
                    this.n = z0Var;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(LoadStates loadStates, a0<Value> a0Var, w8.h hVar, Continuation<? super Unit> continuation) {
                    a aVar = new a(this.n, continuation, this.o);
                    aVar.k = loadStates;
                    aVar.l = a0Var;
                    aVar.m = hVar;
                    return aVar.invokeSuspend(Unit.INSTANCE);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Object obj2 = this.k;
                        Object obj3 = this.l;
                        w8.h hVar = (w8.h) this.m;
                        z0<a0<Value>> z0Var = this.n;
                        Object cVar = (a0) obj3;
                        LoadStates loadStates = (LoadStates) obj2;
                        if (hVar == w8.h.RECEIVER) {
                            cVar = new a0.c(this.o.d(), loadStates);
                        } else if (cVar instanceof a0.b) {
                            a0.b bVar = (a0.b) cVar;
                            this.o.b(bVar.getSourceLoadStates());
                            cVar = a0.b.e(bVar, null, null, 0, 0, bVar.getSourceLoadStates(), loadStates, 15, null);
                        } else if (cVar instanceof a0.a) {
                            this.o.c(((a0.a) cVar).getLoadType(), u.NotLoading.INSTANCE.b());
                        } else {
                            if (!(cVar instanceof a0.c)) {
                                if (cVar instanceof a0.d) {
                                    throw new IllegalStateException("Paging generated an event to display a static list that\n originated from a paginated source. If you see this\n exception, it is most likely a bug in the library.\n Please file a bug so we can fix it at:\n https://issuetracker.google.com/issues/new?component=413106");
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            a0.c cVar2 = (a0.c) cVar;
                            this.o.b(cVar2.getSource());
                            cVar = new a0.c(cVar2.getSource(), loadStates);
                        }
                        this.j = 1;
                        if (z0Var.o(cVar, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: w8.b0$h$b$b, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1", f = "FlowExt.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$1$1\n*L\n1#1,224:1\n*E\n"})
            public static final class C0263b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ z0<a0<Value>> k;
                final /* synthetic */ ln0.i l;
                final /* synthetic */ AtomicInteger m;
                final /* synthetic */ g1 n;
                final /* synthetic */ int o;

                /* JADX INFO: renamed from: w8.b0$h$b$b$a */
                @Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T1", "T2", "R", "", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$1$1$1\n*L\n1#1,224:1\n*E\n"})
                public static final class a<T> implements ln0.j {
                    final /* synthetic */ g1 a;
                    final /* synthetic */ int b;

                    /* JADX INFO: renamed from: w8.b0$h$b$b$a$a, reason: collision with other inner class name */
                    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$1$1$1$emit$1\n*L\n1#1,224:1\n*E\n"})
                    static final class C0264a extends ContinuationImpl {
                        /* synthetic */ Object j;
                        int k;

                        C0264a(Continuation continuation) {
                            super(continuation);
                        }

                        public final Object invokeSuspend(Object obj) {
                            this.j = obj;
                            this.k |= LinearLayoutManager.INVALID_OFFSET;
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
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation<? super Unit> continuation) {
                        C0264a c0264a;
                        if (continuation instanceof C0264a) {
                            c0264a = (C0264a) continuation;
                            int i = c0264a.k;
                            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                                c0264a.k = i - LinearLayoutManager.INVALID_OFFSET;
                            } else {
                                c0264a = new C0264a(continuation);
                            }
                        } else {
                            c0264a = new C0264a(continuation);
                        }
                        Object obj2 = c0264a.j;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = c0264a.k;
                        if (i2 != 0) {
                            if (i2 == 1) {
                                ResultKt.throwOnFailure(obj2);
                            } else {
                                if (i2 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj2);
                        g1 g1Var = this.a;
                        int i3 = this.b;
                        c0264a.k = 1;
                        if (g1Var.a(i3, obj, c0264a) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                        c0264a.k = 2;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0263b(ln0.i iVar, AtomicInteger atomicInteger, z0 z0Var, g1 g1Var, int i, Continuation continuation) {
                    super(2, continuation);
                    this.l = iVar;
                    this.m = atomicInteger;
                    this.n = g1Var;
                    this.o = i;
                    this.k = z0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0263b(this.l, this.m, this.k, this.n, this.o, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            ln0.i iVar = this.l;
                            a aVar = new a(this.n, this.o);
                            this.j = 1;
                            if (iVar.collect(aVar, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        if (this.m.decrementAndGet() == 0) {
                            kn0.y.a.a(this.k, (Throwable) null, 1, (Object) null);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        if (this.m.decrementAndGet() == 0) {
                            kn0.y.a.a(this.k, (Throwable) null, 1, (Object) null);
                        }
                        throw th2;
                    }
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T1", "T2", "R", "", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$2\n*L\n1#1,224:1\n*E\n"})
            public static final class c extends Lambda implements Function0<Unit> {
                final /* synthetic */ kotlinx.coroutines.a0 a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(kotlinx.coroutines.a0 a0Var) {
                    super(0);
                    this.a = a0Var;
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m55invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m55invoke() {
                    f2.a.b(this.a, (CancellationException) null, 1, (Object) null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ln0.i iVar, ln0.i iVar2, Continuation continuation, z zVar) {
                super(2, continuation);
                this.l = iVar;
                this.m = iVar2;
                this.n = zVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(z0<a0<Value>> z0Var, Continuation<? super Unit> continuation) {
                return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.l, this.m, continuation, this.n);
                bVar.k = obj;
                return bVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    z0 z0Var = (z0) this.k;
                    AtomicInteger atomicInteger = new AtomicInteger(2);
                    g1 g1Var = new g1(new a(z0Var, null, this.n));
                    kotlinx.coroutines.a0 a0VarB = i2.b((f2) null, 1, (Object) null);
                    int i2 = 0;
                    ln0.i[] iVarArr = {this.l, this.m};
                    int i3 = 0;
                    while (i3 < 2) {
                        z0 z0Var2 = z0Var;
                        z0Var = z0Var2;
                        kotlinx.coroutines.i.d(z0Var, a0VarB, (kotlinx.coroutines.r0) null, new C0263b(iVarArr[i3], atomicInteger, z0Var2, g1Var, i2, null), 2, (Object) null);
                        i3++;
                        atomicInteger = atomicInteger;
                        i2++;
                        g1Var = g1Var;
                    }
                    c cVar = new c(a0VarB);
                    this.j = 1;
                    if (z0Var.I1(cVar, this) == coroutine_suspended) {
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
            this.l = t0Var;
            this.m = c0Var;
            this.n = zVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(z0<a0<Value>> z0Var, Continuation<? super Unit> continuation) {
            return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.l, this.m, this.n, continuation);
            hVar.k = obj;
            return hVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z0 z0Var = (z0) this.k;
                ln0.i iVarA = y0.a(new b(this.l.getState(), this.m.u(), null, this.n));
                a aVar = new a(z0Var);
                this.j = 1;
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

    public b0(Function1<? super Continuation<? super o0<Key, Value>>, ? extends Object> function1, Key key, h0 h0Var, r0<Key, Value> r0Var) {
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
            int i = eVar.n;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                eVar.n = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                eVar = new e(this, continuation);
            }
        } else {
            eVar = new e(this, continuation);
        }
        Object objInvoke = eVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.n;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Function1<Continuation<? super o0<Key, Value>>, Object> function1 = this.pagingSourceFactory;
            eVar.j = this;
            eVar.k = o0Var;
            eVar.n = 1;
            objInvoke = function1.invoke(eVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o0Var = (o0) eVar.k;
            this = (b0) eVar.j;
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
    public final ln0.i<a0<Value>> j(c0<Key, Value> c0Var, f2 f2Var, t0<Key, Value> t0Var) {
        return t0Var == null ? c0Var.u() : w8.f.a(f2Var, new h(t0Var, c0Var, new z(), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        this.refreshEvents.b(Boolean.FALSE);
    }

    public final ln0.i<i0<Value>> i() {
        return this.flow;
    }

    public final void l() {
        this.refreshEvents.b(Boolean.TRUE);
    }
}
