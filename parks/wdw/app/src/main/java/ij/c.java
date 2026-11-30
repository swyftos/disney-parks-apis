package ij;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.v1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001#B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0010¢\u0006\u0004\b \u0010\u0017J\r\u0010!\u001a\u00020\u0010¢\u0006\u0004\b!\u0010\u0017J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010+R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u0016\u00100\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010/R\u0016\u00104\u001a\u0004\u0018\u0001018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lij/c;", ResidentOffersDataFactory.EMPTY_STRING, "Lij/f;", "nativeNetworkEventProcessorV1", "nativeNetworkEventProcessorV2", "webViewNetworkEventProcessor", "Lij/d;", "networkEventCounter", "Lvi/b;", "libraryInterface", "Lcj/c;", "logger", "<init>", "(Lij/f;Lij/f;Lij/f;Lij/d;Lvi/b;Lcj/c;)V", "Lwi/b;", "rawEvent", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Lwi/b;)V", "g", "i", "()Lij/f;", "f", "()V", ResidentOffersDataFactory.EMPTY_STRING, "l", "()Z", "k", "Lkotlin/coroutines/CoroutineContext;", "context", "n", "(Lwi/b;Lkotlin/coroutines/CoroutineContext;)V", "q", "r", "m", "a", "Lij/f;", "b", "c", "d", "Lij/d;", "e", "Lvi/b;", "Lcj/c;", "Lkotlinx/coroutines/t1;", "Lkotlinx/coroutines/t1;", "singleThreadedNetworkDispatcher", "Z", "isStarted", "Lqi/a;", "j", "()Lqi/a;", "screenViewTracker", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetworkEventController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkEventController.kt\ncom/contentsquare/android/error/analysis/apierror/NetworkEventController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n1360#2:162\n1446#2,2:163\n1549#2:165\n1620#2,3:166\n1448#2,3:169\n*S KotlinDebug\n*F\n+ 1 NetworkEventController.kt\ncom/contentsquare/android/error/analysis/apierror/NetworkEventController\n*L\n152#1:162\n152#1:163,2\n153#1:165\n153#1:166,3\n152#1:169,3\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final f nativeNetworkEventProcessorV1;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final f nativeNetworkEventProcessorV2;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final f webViewNetworkEventProcessor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final d networkEventCounter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final vi.b libraryInterface;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final t1 singleThreadedNetworkDispatcher;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isStarted;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.contentsquare.android.error.analysis.apierror.NetworkEventController$sendNetworkEvent$1", f = "NetworkEventController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ wi.b q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(wi.b bVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.q = bVar;
        }

        @NotNull
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new b(this.q, continuation);
        }

        @Nullable
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (c.this.l()) {
                c.this.logger.j("Limit of 20 API errors per screenview has been reached for the current screenview. API Error collection is paused until next screenview");
            } else {
                String source = this.q.getSource();
                if (Intrinsics.areEqual(source, "webview")) {
                    c.this.h(this.q);
                } else if (Intrinsics.areEqual(source, "native")) {
                    c.this.g(this.q);
                }
            }
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c(f fVar, f fVar2, f fVar3, d dVar, vi.b bVar, cj.c cVar) {
        Intrinsics.checkNotNullParameter(fVar, "nativeNetworkEventProcessorV1");
        Intrinsics.checkNotNullParameter(fVar2, "nativeNetworkEventProcessorV2");
        Intrinsics.checkNotNullParameter(fVar3, "webViewNetworkEventProcessor");
        Intrinsics.checkNotNullParameter(dVar, "networkEventCounter");
        Intrinsics.checkNotNullParameter(bVar, "libraryInterface");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.nativeNetworkEventProcessorV1 = fVar;
        this.nativeNetworkEventProcessorV2 = fVar2;
        this.webViewNetworkEventProcessor = fVar3;
        this.networkEventCounter = dVar;
        this.libraryInterface = bVar;
        this.logger = cVar;
        this.singleThreadedNetworkDispatcher = v1.c(new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(20), Executors.defaultThreadFactory(), new RejectedExecutionHandler() { // from class: ij.b
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                c.p(this.a, runnable, threadPoolExecutor);
            }
        }));
    }

    private final void f() {
        qi.a aVarJ = j();
        if (aVarJ == null || !aVarJ.d()) {
            return;
        }
        this.logger.j("No screenview detected. API error is linked to screenviews. Please implement screenview tracking to enable it.");
        vi.b.C0326b.a(this.libraryInterface, vi.b.c.WARN, "Event sent before 1st screen view: API Error", null, null, null, null, 60, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(wi.b rawEvent) {
        wi.b bVarA;
        if (e.a(rawEvent) && k() && (bVarA = i().a(rawEvent)) != null) {
            f();
            this.logger.f("API Error - " + bVarA.getStatusCode() + ' ' + bVarA.getHttpMethod() + ' ' + bVarA.getUrl());
            this.libraryInterface.e(bVarA);
            this.libraryInterface.j(bVarA);
            this.networkEventCounter.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(wi.b rawEvent) {
        wi.b bVarA = this.webViewNetworkEventProcessor.a(rawEvent);
        if (bVarA == null || !e.a(bVarA)) {
            return;
        }
        f();
        this.libraryInterface.e(bVarA);
        this.networkEventCounter.a();
    }

    private final f i() {
        JsonConfig.ProjectConfiguration projectConfigurationB;
        zi.b configuration = this.libraryInterface.getConfiguration();
        return ((configuration == null || (projectConfigurationB = configuration.b()) == null) ? null : projectConfigurationB.getApiErrorsV2()) != null ? this.nativeNetworkEventProcessorV2 : this.nativeNetworkEventProcessorV1;
    }

    private final qi.a j() {
        return this.libraryInterface.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l() {
        qi.a aVarJ = j();
        if (aVarJ != null && aVarJ.c()) {
            this.networkEventCounter.c();
            qi.a aVarJ2 = j();
            if (aVarJ2 != null) {
                aVarJ2.e();
            }
        }
        return this.networkEventCounter.b();
    }

    public static /* synthetic */ void o(c cVar, wi.b bVar, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 2) != 0) {
            coroutineContext = cVar.singleThreadedNetworkDispatcher;
        }
        cVar.n(bVar, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(c cVar, Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        vi.b.C0326b.a(cVar.libraryInterface, vi.b.c.WARN, "Network event rejected due to queue being full", null, null, null, null, 60, null);
    }

    public final boolean k() {
        return this.libraryInterface.a("api_errors");
    }

    public final void m() {
        ArrayList arrayList;
        List<JsonConfig.ApiErrorsV2.CollectionRule> listC;
        JsonConfig.ProjectConfiguration projectConfigurationB;
        zi.b configuration = this.libraryInterface.getConfiguration();
        JsonConfig.ApiErrorsV2 apiErrorsV2 = (configuration == null || (projectConfigurationB = configuration.b()) == null) ? null : projectConfigurationB.getApiErrorsV2();
        if (apiErrorsV2 == null || (listC = apiErrorsV2.c()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator<T> it = listC.iterator();
            while (it.hasNext()) {
                List<JsonConfig.ApiErrorsV2.BodyAttributePath> listB = ((JsonConfig.ApiErrorsV2.CollectionRule) it.next()).b();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
                Iterator<T> it2 = listB.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((JsonConfig.ApiErrorsV2.BodyAttributePath) it2.next()).getPath());
                }
                CollectionsKt.addAll(arrayList, arrayList2);
            }
        }
        rj.c.g(rj.c.a, arrayList, null, 2, null);
    }

    public final void n(wi.b rawEvent, CoroutineContext context) {
        Intrinsics.checkNotNullParameter(rawEvent, "rawEvent");
        Intrinsics.checkNotNullParameter(context, "context");
        i.d(q0.a(context), (CoroutineContext) null, (r0) null, new b(rawEvent, null), 3, (Object) null);
    }

    public final void q() {
        if (this.isStarted) {
            return;
        }
        this.isStarted = true;
        this.logger.j("Api Error collection is enabled");
    }

    public final void r() {
        if (this.isStarted) {
            this.isStarted = false;
            this.logger.j("Api Error collection is disabled");
        }
    }

    public /* synthetic */ c(f fVar, f fVar2, f fVar3, d dVar, vi.b bVar, cj.c cVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, fVar2, fVar3, dVar, bVar, (i & 32) != 0 ? new cj.c("NetworkEventController") : cVar);
    }
}
