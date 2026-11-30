package com.disney.ix.asset.domain.service;

import android.annotation.SuppressLint;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import com.disney.ix.asset.domain.model.DownloadInfo;
import com.disney.ix.asset.domain.model.DownloadResult;
import com.disney.ix.asset.domain.model.FetchStatus;
import com.disney.ix.asset.ext.ContextKt;
import com.disney.ix.asset.ext.CursorKt;
import com.disney.ix.asset.ext.FileKt;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.net.URI;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ShareKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import org.jivesoftware.smackx.mam.element.MamElements;

/* JADX INFO: compiled from: AssetDownloadService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u00017\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001a\u0010\u001eJ\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010\u0015J\u0015\u0010(\u001a\u0004\u0018\u00010\u0011*\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u0004\u0018\u00010\u001c*\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u0013\u0010-\u001a\u00020,*\u00020'H\u0002¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b/\u00100J\u001b\u00101\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b1\u0010\rJ\u0018\u00102\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b2\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00170:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R,\u0010?\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0>0=0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010<R&\u0010A\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0@0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010<¨\u0006C"}, d2 = {"Lcom/disney/ix/asset/domain/service/AssetDownloadService;", "", "Landroid/content/Context;", "context", "Landroid/app/DownloadManager;", "downloadManager", "<init>", "(Landroid/content/Context;Landroid/app/DownloadManager;)V", "", "url", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/ix/asset/domain/model/FetchStatus;", "getOrCreatePoller", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "pollStatus", "queryStatus", "(Ljava/lang/String;)Lcom/disney/ix/asset/domain/model/FetchStatus;", "Lcom/disney/ix/asset/domain/model/DownloadInfo;", "info", "", "fileAlreadyExists", "(Lcom/disney/ix/asset/domain/model/DownloadInfo;)Z", "deleteFile", "", "downloadId", "", "onDownloadComplete", "(J)V", "", "status", "(Lcom/disney/ix/asset/domain/model/DownloadInfo;Ljava/lang/Integer;)V", "Lcom/disney/ix/asset/domain/model/DownloadResult;", "validateDownload", "(Lcom/disney/ix/asset/domain/model/DownloadInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifySHA256Digest", MamElements.MamResultExtension.ELEMENT, "reportDownloadResult", "(Lcom/disney/ix/asset/domain/model/DownloadResult;)V", "hasExistingDownload", "Landroid/database/Cursor;", "getDownloadInfo", "(Landroid/database/Cursor;)Lcom/disney/ix/asset/domain/model/DownloadInfo;", "getDownloadStatus", "(Landroid/database/Cursor;)Ljava/lang/Integer;", "", "getDownloadProgress", "(Landroid/database/Cursor;)F", "queueDownload", "(Lcom/disney/ix/asset/domain/model/DownloadInfo;)V", "observeStatus", "await", "Landroid/app/DownloadManager;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "com/disney/ix/asset/domain/service/AssetDownloadService$broadcastReceiver$1", "broadcastReceiver", "Lcom/disney/ix/asset/domain/service/AssetDownloadService$broadcastReceiver$1;", "", "downloadIds", "Ljava/util/Map;", "", "Lkotlin/coroutines/Continuation;", "resultListeners", "Lkotlinx/coroutines/flow/SharedFlow;", "downloadPollers", "Companion", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"WrongConstant"})
@Singleton
@Instrumented
@SourceDebugExtension({"SMAP\nAssetDownloadService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetDownloadService.kt\ncom/disney/ix/asset/domain/service/AssetDownloadService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,295:1\n1#2:296\n1863#3,2:297\n295#3,2:299\n*S KotlinDebug\n*F\n+ 1 AssetDownloadService.kt\ncom/disney/ix/asset/domain/service/AssetDownloadService\n*L\n252#1:297,2\n278#1:299,2\n*E\n"})
public final class AssetDownloadService {
    private final AssetDownloadService$broadcastReceiver$1 broadcastReceiver;
    private final Map<String, Long> downloadIds;
    private final DownloadManager downloadManager;
    private final Map<String, SharedFlow<FetchStatus>> downloadPollers;
    private final Map<DownloadInfo, List<Continuation<DownloadResult>>> resultListeners;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: com.disney.ix.asset.domain.service.AssetDownloadService$validateDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AssetDownloadService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.ix.asset.domain.service.AssetDownloadService", f = "AssetDownloadService.kt", i = {0}, l = {WebConstants.WEB_REQUEST}, m = "validateDownload", n = {"info"}, s = {"L$0"})
    static final class C11981 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11981(Continuation<? super C11981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AssetDownloadService.this.validateDownload(null, this);
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [android.content.BroadcastReceiver, com.disney.ix.asset.domain.service.AssetDownloadService$broadcastReceiver$1] */
    @Inject
    public AssetDownloadService(Context context, DownloadManager downloadManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadManager, "downloadManager");
        this.downloadManager = downloadManager;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        ?? r4 = new BroadcastReceiver() { // from class: com.disney.ix.asset.domain.service.AssetDownloadService$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.DOWNLOAD_COMPLETE")) {
                    this.this$0.onDownloadComplete(intent.getLongExtra("extra_download_id", 0L));
                }
            }
        };
        this.broadcastReceiver = r4;
        ContextKt.registerReceiverCompat(context, r4, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), 2);
        this.downloadIds = new LinkedHashMap();
        this.resultListeners = new LinkedHashMap();
        this.downloadPollers = new LinkedHashMap();
    }

    public final void queueDownload(DownloadInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (hasExistingDownload(info)) {
            return;
        }
        if (fileAlreadyExists(info)) {
            deleteFile(info);
        }
        DownloadManager downloadManager = this.downloadManager;
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(info.getUrl()));
        request.setNotificationVisibility(2);
        request.setAllowedNetworkTypes(3);
        request.setDestinationUri(Uri.fromFile(info.getDestination()));
        this.downloadIds.put(info.getUrl(), Long.valueOf(downloadManager.enqueue(request)));
    }

    /* JADX INFO: renamed from: com.disney.ix.asset.domain.service.AssetDownloadService$observeStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: AssetDownloadService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/ix/asset/domain/model/FetchStatus;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.ix.asset.domain.service.AssetDownloadService$observeStatus$1", f = "AssetDownloadService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @Instrumented
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FetchStatus, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$url, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FetchStatus fetchStatus, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(fetchStatus, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LogInstrumentation.i("AssetDownloadService", "Distinct status " + ((FetchStatus) this.L$0) + ": " + this.$url);
            return Unit.INSTANCE;
        }
    }

    public final Flow<FetchStatus> observeStatus(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return FlowKt.onEach(getOrCreatePoller(url), new AnonymousClass1(url, null));
    }

    private final Flow<FetchStatus> getOrCreatePoller(String url) {
        SharedFlow<FetchStatus> sharedFlow = this.downloadPollers.get(url);
        if (sharedFlow != null) {
            return sharedFlow;
        }
        SharedFlow<FetchStatus> sharedFlowShareIn$default = FlowKt__ShareKt.shareIn$default(pollStatus(url), this.scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null), 0, 4, null);
        this.downloadPollers.put(url, sharedFlowShareIn$default);
        return sharedFlowShareIn$default;
    }

    /* JADX INFO: renamed from: com.disney.ix.asset.domain.service.AssetDownloadService$pollStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AssetDownloadService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/ix/asset/domain/model/FetchStatus;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.ix.asset.domain.service.AssetDownloadService$pollStatus$1", f = "AssetDownloadService.kt", i = {0, 1}, l = {134, 135}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    static final class C11971 extends SuspendLambda implements Function2<FlowCollector<? super FetchStatus>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11971(String str, Continuation<? super C11971> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11971 c11971 = AssetDownloadService.this.new C11971(this.$url, continuation);
            c11971.L$0 = obj;
            return c11971;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super FetchStatus> flowCollector, Continuation<? super Unit> continuation) {
            return ((C11971) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0041  */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(1000, r6) == r0) goto L18;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004c -> B:7:0x0015). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            FlowCollector flowCollector2;
            FetchStatus fetchStatusQueryStatus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                fetchStatusQueryStatus = AssetDownloadService.this.queryStatus(this.$url);
                this.L$0 = flowCollector;
                this.label = 1;
                if (flowCollector.emit(fetchStatusQueryStatus, this) != coroutine_suspended) {
                    flowCollector2 = flowCollector;
                    this.L$0 = flowCollector2;
                    this.label = 2;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                flowCollector2 = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector2;
                this.label = 2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flowCollector2 = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            flowCollector = flowCollector2;
            fetchStatusQueryStatus = AssetDownloadService.this.queryStatus(this.$url);
            this.L$0 = flowCollector;
            this.label = 1;
            if (flowCollector.emit(fetchStatusQueryStatus, this) != coroutine_suspended) {
                flowCollector2 = flowCollector;
                this.L$0 = flowCollector2;
                this.label = 2;
            }
            return coroutine_suspended;
        }
    }

    private final Flow<FetchStatus> pollStatus(String url) {
        return FlowKt.flow(new C11971(url, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FetchStatus queryStatus(String url) {
        FetchStatus fetching;
        Long l = this.downloadIds.get(url);
        if (l == null) {
            return FetchStatus.NotFetched.INSTANCE;
        }
        long jLongValue = l.longValue();
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterById(jLongValue);
        Cursor cursorQuery = this.downloadManager.query(query);
        try {
            if (!cursorQuery.moveToFirst()) {
                LogInstrumentation.w("AssetDownloadService", "No download found for id:" + jLongValue + " (" + url + ")");
                this.downloadIds.remove(url);
                FetchStatus.Unknown unknown = FetchStatus.Unknown.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
                return unknown;
            }
            Intrinsics.checkNotNull(cursorQuery);
            Integer downloadStatus = getDownloadStatus(cursorQuery);
            if (downloadStatus != null && downloadStatus.intValue() == 4) {
                fetching = FetchStatus.Queued.INSTANCE;
            } else if (downloadStatus != null && downloadStatus.intValue() == 1) {
                fetching = FetchStatus.Queued.INSTANCE;
            } else if (downloadStatus != null && downloadStatus.intValue() == 2) {
                fetching = new FetchStatus.Fetching(getDownloadProgress(cursorQuery));
            } else if (downloadStatus != null && downloadStatus.intValue() == 8) {
                fetching = FetchStatus.Fetched.INSTANCE;
            } else if (downloadStatus != null && downloadStatus.intValue() == 16) {
                fetching = new FetchStatus.Failed(new Exception("Download failed"));
            } else {
                LogInstrumentation.w("AssetDownloadService", "Unknown download status " + downloadStatus + " for id:" + jLongValue + " (" + url + ")");
                fetching = FetchStatus.Unknown.INSTANCE;
            }
            LogInstrumentation.d("AssetDownloadService", "Queried status for " + url + " = " + fetching);
            CloseableKt.closeFinally(cursorQuery, null);
            return fetching;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorQuery, th);
                throw th2;
            }
        }
    }

    public final Object await(DownloadInfo downloadInfo, Continuation<? super DownloadResult> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        this.resultListeners.put(downloadInfo, CollectionsKt.plus((Collection<? extends SafeContinuation>) this.resultListeners.getOrDefault(downloadInfo, CollectionsKt.emptyList()), safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    private final boolean fileAlreadyExists(DownloadInfo info) {
        return info.getDestination().exists();
    }

    private final boolean deleteFile(DownloadInfo info) {
        return info.getDestination().delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDownloadComplete(long downloadId) {
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterById(downloadId);
        Cursor cursorQuery = this.downloadManager.query(query);
        try {
            if (!cursorQuery.moveToFirst()) {
                LogInstrumentation.w("AssetDownloadService", "Download completed (" + downloadId + "), but query was empty!");
                CloseableKt.closeFinally(cursorQuery, null);
                return;
            }
            Intrinsics.checkNotNull(cursorQuery);
            DownloadInfo downloadInfo = getDownloadInfo(cursorQuery);
            if (downloadInfo != null) {
                onDownloadComplete(downloadInfo, getDownloadStatus(cursorQuery));
                Unit unit = Unit.INSTANCE;
            } else {
                LogInstrumentation.i("AssetDownloadService", "Ignoring untracked download");
            }
            CloseableKt.closeFinally(cursorQuery, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorQuery, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.ix.asset.domain.service.AssetDownloadService$onDownloadComplete$2, reason: invalid class name */
    /* JADX INFO: compiled from: AssetDownloadService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.ix.asset.domain.service.AssetDownloadService$onDownloadComplete$2", f = "AssetDownloadService.kt", i = {}, l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DownloadInfo $info;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(DownloadInfo downloadInfo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$info = downloadInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AssetDownloadService.this.new AnonymousClass2(this.$info, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AssetDownloadService assetDownloadService;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AssetDownloadService assetDownloadService2 = AssetDownloadService.this;
                DownloadInfo downloadInfo = this.$info;
                this.L$0 = assetDownloadService2;
                this.label = 1;
                Object objValidateDownload = assetDownloadService2.validateDownload(downloadInfo, this);
                if (objValidateDownload == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objValidateDownload;
                assetDownloadService = assetDownloadService2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                assetDownloadService = (AssetDownloadService) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            assetDownloadService.reportDownloadResult((DownloadResult) obj);
            return Unit.INSTANCE;
        }
    }

    private final void onDownloadComplete(DownloadInfo info, Integer status) {
        if (status != null && status.intValue() == 8) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(info, null), 3, null);
        } else if (status != null && status.intValue() == 16) {
            reportDownloadResult(new DownloadResult.Failure(info, new Exception("Failed Download")));
        } else {
            reportDownloadResult(new DownloadResult.Failure(info, new Exception("Unexpected Status")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object validateDownload(DownloadInfo downloadInfo, Continuation<? super DownloadResult> continuation) {
        C11981 c11981;
        if (continuation instanceof C11981) {
            c11981 = (C11981) continuation;
            int i = c11981.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c11981.label = i - Integer.MIN_VALUE;
            } else {
                c11981 = new C11981(continuation);
            }
        } else {
            c11981 = new C11981(continuation);
        }
        Object objVerifySHA256Digest = c11981.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c11981.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objVerifySHA256Digest);
            if (!downloadInfo.getDestination().exists()) {
                return new DownloadResult.Failure(downloadInfo, new Exception("Unable to locate downloaded file"));
            }
            c11981.L$0 = downloadInfo;
            c11981.label = 1;
            objVerifySHA256Digest = verifySHA256Digest(downloadInfo, c11981);
            if (objVerifySHA256Digest == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            downloadInfo = (DownloadInfo) c11981.L$0;
            ResultKt.throwOnFailure(objVerifySHA256Digest);
        }
        if (!((Boolean) objVerifySHA256Digest).booleanValue()) {
            return new DownloadResult.Failure(downloadInfo, new Exception("Hash digest did not match"));
        }
        return new DownloadResult.Success(downloadInfo);
    }

    /* JADX INFO: renamed from: com.disney.ix.asset.domain.service.AssetDownloadService$verifySHA256Digest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AssetDownloadService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.ix.asset.domain.service.AssetDownloadService$verifySHA256Digest$2", f = "AssetDownloadService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11992 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ DownloadInfo $info;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11992(DownloadInfo downloadInfo, Continuation<? super C11992> continuation) {
            super(2, continuation);
            this.$info = downloadInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11992(this.$info, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C11992) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(FileKt.verifySHA256Digest(this.$info.getDestination(), this.$info.getDigest()));
        }
    }

    private final Object verifySHA256Digest(DownloadInfo downloadInfo, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11992(downloadInfo, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportDownloadResult(DownloadResult result) {
        LogInstrumentation.i("AssetDownloadService", "Reporting download result: " + result + " for " + result.getInfo().getUrl());
        List<Continuation<DownloadResult>> list = this.resultListeners.get(result.getInfo());
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Continuation) it.next()).resumeWith(Result.m7411constructorimpl(result));
            }
        }
        this.resultListeners.remove(result.getInfo());
    }

    private final boolean hasExistingDownload(DownloadInfo info) {
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterByStatus(7);
        Cursor cursorQuery = this.downloadManager.query(query);
        while (cursorQuery.moveToNext()) {
            try {
                Intrinsics.checkNotNull(cursorQuery);
                if (Intrinsics.areEqual(getDownloadInfo(cursorQuery), info)) {
                    CloseableKt.closeFinally(cursorQuery, null);
                    return true;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        }
        CloseableKt.closeFinally(cursorQuery, null);
        return false;
    }

    private final DownloadInfo getDownloadInfo(Cursor cursor) {
        String stringOrNull;
        Object next;
        String stringOrNull2 = CursorKt.getStringOrNull(cursor, "uri");
        if (stringOrNull2 == null || (stringOrNull = CursorKt.getStringOrNull(cursor, "local_uri")) == null) {
            return null;
        }
        URI uri = new URI(stringOrNull);
        Iterator<T> it = this.resultListeners.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            DownloadInfo downloadInfo = (DownloadInfo) next;
            if (Intrinsics.areEqual(downloadInfo.getUrl(), stringOrNull2) && Intrinsics.areEqual(downloadInfo.getDestination().getPath(), uri.getPath())) {
                break;
            }
        }
        DownloadInfo downloadInfo2 = (DownloadInfo) next;
        if (downloadInfo2 != null) {
            return downloadInfo2;
        }
        LogInstrumentation.i("AssetDownloadService", "Untracked download: " + stringOrNull2 + " => " + uri);
        return null;
    }

    private final Integer getDownloadStatus(Cursor cursor) {
        return CursorKt.getIntOrNull(cursor, "status");
    }

    private final float getDownloadProgress(Cursor cursor) {
        Long longOrNull = CursorKt.getLongOrNull(cursor, "total_size");
        if (longOrNull != null) {
            long jLongValue = longOrNull.longValue();
            Long longOrNull2 = CursorKt.getLongOrNull(cursor, "bytes_so_far");
            if (longOrNull2 != null) {
                long jLongValue2 = longOrNull2.longValue();
                if (jLongValue <= 0) {
                    return 0.0f;
                }
                return (jLongValue2 * 100) / jLongValue;
            }
        }
        return 0.0f;
    }
}
