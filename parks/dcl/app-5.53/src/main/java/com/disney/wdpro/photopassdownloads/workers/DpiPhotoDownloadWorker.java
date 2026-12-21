package com.disney.wdpro.photopassdownloads.workers;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ForegroundInfo;
import androidx.work.ListenableWorker;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkerParameters;
import com.disney.wdpro.photopassdownloads.config.DpiMediaDownloadEnvironment;
import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadSession;
import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadState;
import com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo;
import com.disney.wdpro.photopassdownloads.data.db.models.OverallState;
import com.disney.wdpro.photopassdownloads.data.db.models.OverallStateKt;
import com.disney.wdpro.photopassdownloads.data.db.models.StateCount;
import com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository;
import com.disney.wdpro.photopassdownloads.domain.model.TerminalError;
import com.disney.wdpro.photopassdownloads.exceptions.LowStorageException;
import com.disney.wdpro.photopassdownloads.models.DownloadResult;
import com.disney.wdpro.photopassdownloads.models.ModelExtKt;
import com.disney.wdpro.photopassdownloads.models.ProgressState;
import com.disney.wdpro.photopassdownloads.notifications.NotificationManager;
import com.disney.wdpro.photopassdownloads.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\u00020\u0001:\u0001&B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u000e\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u0015J\"\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0082@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\"\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0082@¢\u0006\u0002\u0010\u001cJ*\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00192\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/workers/DpiPhotoDownloadWorker;", "Landroidx/work/CoroutineWorker;", "appContext", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "repository", "Lcom/disney/wdpro/photopassdownloads/data/repository/DownloadRepository;", "notificationManager", "Lcom/disney/wdpro/photopassdownloads/notifications/NotificationManager;", "environment", "Lcom/disney/wdpro/photopassdownloads/config/DpiMediaDownloadEnvironment;", "logger", "Lcom/disney/wdpro/photopassdownloads/utils/Logger;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/disney/wdpro/photopassdownloads/data/repository/DownloadRepository;Lcom/disney/wdpro/photopassdownloads/notifications/NotificationManager;Lcom/disney/wdpro/photopassdownloads/config/DpiMediaDownloadEnvironment;Lcom/disney/wdpro/photopassdownloads/utils/Logger;)V", "progressFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeDownloads", "Lcom/disney/wdpro/photopassdownloads/models/DownloadResult;", "filterOutExistingFiles", "", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/MediaDownloadInfo;", "allMediaInfos", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkStorageSpace", "", "mediaDownloadInfos", "cleanUpPendingState", "startDownloads", "filteredList", "semaphore", "Lkotlinx/coroutines/sync/Semaphore;", "(Ljava/util/List;Lkotlinx/coroutines/sync/Semaphore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDpiPhotoDownloadWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpiPhotoDownloadWorker.kt\ncom/disney/wdpro/photopassdownloads/workers/DpiPhotoDownloadWorker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n774#2:195\n865#2,2:196\n1869#2,2:199\n1#3:198\n*S KotlinDebug\n*F\n+ 1 DpiPhotoDownloadWorker.kt\ncom/disney/wdpro/photopassdownloads/workers/DpiPhotoDownloadWorker\n*L\n123#1:195\n123#1:196,2\n149#1:199,2\n*E\n"})
public final class DpiPhotoDownloadWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final DpiMediaDownloadEnvironment environment;
    private final Logger logger;
    private final NotificationManager notificationManager;
    private final DownloadRepository repository;

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$cleanUpPendingState$1, reason: invalid class name */
    /* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker", f = "DpiPhotoDownloadWorker.kt", i = {0}, l = {150, 153}, m = "cleanUpPendingState", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return DpiPhotoDownloadWorker.this.cleanUpPendingState(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$doWork$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker", f = "DpiPhotoDownloadWorker.kt", i = {}, l = {65}, m = "doWork", n = {}, s = {})
    static final class C00861 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00861(Continuation<? super C00861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return DpiPhotoDownloadWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$executeDownloads$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker", f = "DpiPhotoDownloadWorker.kt", i = {0, 0, 1, 1, 2, 2, 3}, l = {101, 101, 102, 105}, m = "executeDownloads", n = {"this", "semaphore", "this", "semaphore", "this", "semaphore", "this"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0"})
    static final class C00871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00871(Continuation<? super C00871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return DpiPhotoDownloadWorker.this.executeDownloads(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$filterOutExistingFiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker", f = "DpiPhotoDownloadWorker.kt", i = {0, 0, 0}, l = {126}, m = "filterOutExistingFiles", n = {"this", "destination$iv$iv", "element$iv$iv"}, s = {"L$0", "L$1", "L$3"})
    static final class C00881 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00881(Continuation<? super C00881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return DpiPhotoDownloadWorker.this.filterOutExistingFiles(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DpiPhotoDownloadWorker(Context appContext, WorkerParameters workerParams, DownloadRepository repository, NotificationManager notificationManager, DpiMediaDownloadEnvironment environment, Logger logger) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.repository = repository;
        this.notificationManager = notificationManager;
        this.environment = environment;
        this.logger = logger;
    }

    /* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/workers/DpiPhotoDownloadWorker$Companion;", "", "<init>", "()V", "createWorkRequest", "Landroidx/work/OneTimeWorkRequest;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDpiPhotoDownloadWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpiPhotoDownloadWorker.kt\ncom/disney/wdpro/photopassdownloads/workers/DpiPhotoDownloadWorker$Companion\n+ 2 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n*L\n1#1,194:1\n104#2:195\n*S KotlinDebug\n*F\n+ 1 DpiPhotoDownloadWorker.kt\ncom/disney/wdpro/photopassdownloads/workers/DpiPhotoDownloadWorker$Companion\n*L\n50#1:195\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OneTimeWorkRequest createWorkRequest() {
            return new OneTimeWorkRequest.Builder(DpiPhotoDownloadWorker.class).build();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<ProgressState> progressFlow() {
        return FlowKt.combine(this.repository.getDownloadCounts(), this.repository.getDownloadSession(), new C00891(null));
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$progressFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "counts", "", "Lcom/disney/wdpro/photopassdownloads/data/db/models/StateCount;", "session", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadSession;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$progressFlow$1", f = "DpiPhotoDownloadWorker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00891 extends SuspendLambda implements Function3<List<? extends StateCount>, DownloadSession, Continuation<? super ProgressState>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        C00891(Continuation<? super C00891> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(List<? extends StateCount> list, DownloadSession downloadSession, Continuation<? super ProgressState> continuation) {
            return invoke2((List<StateCount>) list, downloadSession, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<StateCount> list, DownloadSession downloadSession, Continuation<? super ProgressState> continuation) {
            C00891 c00891 = new C00891(continuation);
            c00891.L$0 = list;
            c00891.L$1 = downloadSession;
            return c00891.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            DownloadSession downloadSession = (DownloadSession) this.L$1;
            return ModelExtKt.toProgressState(list, downloadSession != null ? downloadSession.getRetried() : false);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$doWork$2, reason: invalid class name */
    /* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/work/ListenableWorker$Result;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$doWork$2", f = "DpiPhotoDownloadWorker.kt", i = {0, 1, 2}, l = {74, 79, 83}, m = "invokeSuspend", n = {"$this$supervisorScope", "notificationObserver", "downloadResult"}, s = {"L$0", "L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ListenableWorker.Result>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = DpiPhotoDownloadWorker.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ListenableWorker.Result> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00a4  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Job jobLaunch$default;
            DownloadResult downloadResult;
            NonCancellable nonCancellable;
            AnonymousClass1 anonymousClass1;
            DownloadResult downloadResult2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                if (DpiPhotoDownloadWorker.this.getRunAttemptCount() > 0) {
                    DpiPhotoDownloadWorker.this.repository.failPendingDownloads();
                    Logger.DefaultImpls.log$default(DpiPhotoDownloadWorker.this.logger, "Stop worker from retrying after failure or being killed by the system.", null, 2, null);
                    return ListenableWorker.Result.failure();
                }
                DpiPhotoDownloadWorker dpiPhotoDownloadWorker = DpiPhotoDownloadWorker.this;
                ForegroundInfo foregroundInfo = dpiPhotoDownloadWorker.notificationManager.getForegroundInfo();
                this.L$0 = coroutineScope;
                this.label = 1;
                if (dpiPhotoDownloadWorker.setForeground(foregroundInfo, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    jobLaunch$default = (Job) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    downloadResult = (DownloadResult) obj;
                    nonCancellable = NonCancellable.INSTANCE;
                    anonymousClass1 = new AnonymousClass1(jobLaunch$default, DpiPhotoDownloadWorker.this, downloadResult, null);
                    this.L$0 = downloadResult;
                    this.label = 3;
                    if (BuildersKt.withContext(nonCancellable, anonymousClass1, this) != coroutine_suspended) {
                        downloadResult2 = downloadResult;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                downloadResult2 = (DownloadResult) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return downloadResult2.getResult();
            jobLaunch$default = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new DpiPhotoDownloadWorker$doWork$2$notificationObserver$1(DpiPhotoDownloadWorker.this, null), 3, (Object) null);
            DpiPhotoDownloadWorker dpiPhotoDownloadWorker2 = DpiPhotoDownloadWorker.this;
            this.L$0 = jobLaunch$default;
            this.label = 2;
            obj = dpiPhotoDownloadWorker2.executeDownloads(this);
            if (obj != coroutine_suspended) {
                downloadResult = (DownloadResult) obj;
                nonCancellable = NonCancellable.INSTANCE;
                anonymousClass1 = new AnonymousClass1(jobLaunch$default, DpiPhotoDownloadWorker.this, downloadResult, null);
                this.L$0 = downloadResult;
                this.label = 3;
                if (BuildersKt.withContext(nonCancellable, anonymousClass1, this) != coroutine_suspended) {
                    downloadResult2 = downloadResult;
                    return downloadResult2.getResult();
                }
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$doWork$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$doWork$2$1", f = "DpiPhotoDownloadWorker.kt", i = {0, 1}, l = {88, 89}, m = "invokeSuspend", n = {"finalCounts", "finalCounts"}, s = {"L$0", "L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ DownloadResult $downloadResult;
            final /* synthetic */ Job $notificationObserver;
            Object L$0;
            int label;
            final /* synthetic */ DpiPhotoDownloadWorker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Job job, DpiPhotoDownloadWorker dpiPhotoDownloadWorker, DownloadResult downloadResult, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$notificationObserver = job;
                this.this$0 = dpiPhotoDownloadWorker;
                this.$downloadResult = downloadResult;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$notificationObserver, this.this$0, this.$downloadResult, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x0071  */
            /* JADX WARN: Code duplicated, block: B:24:0x0076  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                List<StateCount> countsByState;
                List<StateCount> list;
                DownloadSession downloadSession;
                boolean retried;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        List<StateCount> list2 = (List) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        countsByState = list2;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list = (List) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    downloadSession = (DownloadSession) obj;
                    if (downloadSession != null) {
                        retried = downloadSession.getRetried();
                    } else {
                        retried = false;
                    }
                    this.this$0.notificationManager.updateNotification(ModelExtKt.toProgressState(list, retried));
                    Logger.DefaultImpls.log$default(this.this$0.logger, "Finished all downloads.", null, 2, null);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                Job.DefaultImpls.cancel$default(this.$notificationObserver, (CancellationException) null, 1, (Object) null);
                countsByState = this.this$0.repository.getCountsByState();
                OverallState overallState = this.$downloadResult.getLowStorage() ? OverallState.LOW_STORAGE : OverallStateKt.toOverallState(countsByState);
                DownloadRepository downloadRepository = this.this$0.repository;
                this.L$0 = countsByState;
                this.label = 1;
                if (downloadRepository.setTerminalState(overallState, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
                DownloadRepository downloadRepository2 = this.this$0.repository;
                this.L$0 = countsByState;
                this.label = 2;
                Object downloadSession2 = downloadRepository2.getDownloadSession(this);
                if (downloadSession2 != coroutine_suspended) {
                    list = countsByState;
                    obj = downloadSession2;
                    downloadSession = (DownloadSession) obj;
                    if (downloadSession != null) {
                        retried = downloadSession.getRetried();
                    } else {
                        retried = false;
                    }
                    this.this$0.notificationManager.updateNotification(ModelExtKt.toProgressState(list, retried));
                    Logger.DefaultImpls.log$default(this.this$0.logger, "Finished all downloads.", null, 2, null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        C00861 c00861;
        if (continuation instanceof C00861) {
            c00861 = (C00861) continuation;
            int i = c00861.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00861.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00861 = new C00861(continuation);
            }
        } else {
            c00861 = new C00861(continuation);
        }
        Object objSupervisorScope = c00861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00861.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSupervisorScope);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            c00861.label = 1;
            objSupervisorScope = SupervisorKt.supervisorScope(anonymousClass2, c00861);
            if (objSupervisorScope == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSupervisorScope);
        }
        Intrinsics.checkNotNullExpressionValue(objSupervisorScope, "supervisorScope(...)");
        return objSupervisorScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd A[Catch: Exception -> 0x003b, PHI: r2 r11 r12
  0x00bd: PHI (r2v4 kotlinx.coroutines.sync.Semaphore) = (r2v5 kotlinx.coroutines.sync.Semaphore), (r2v12 kotlinx.coroutines.sync.Semaphore) binds: [B:44:0x00ba, B:23:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x00bd: PHI (r11v5 ??) = (r11v23 ??), (r11v15 ??) binds: [B:44:0x00ba, B:23:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x00bd: PHI (r12v12 java.lang.Object) = (r12v18 java.lang.Object), (r12v1 java.lang.Object) binds: [B:44:0x00ba, B:23:0x0051] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x003b, blocks: (B:15:0x0036, B:51:0x00d8, B:46:0x00bd, B:48:0x00c8, B:53:0x00e7, B:43:0x00ae, B:35:0x008a), top: B:60:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8 A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:15:0x0036, B:51:0x00d8, B:46:0x00bd, B:48:0x00c8, B:53:0x00e7, B:43:0x00ae, B:35:0x008a), top: B:60:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e7 A[Catch: Exception -> 0x003b, TRY_LEAVE, TryCatch #0 {Exception -> 0x003b, blocks: (B:15:0x0036, B:51:0x00d8, B:46:0x00bd, B:48:0x00c8, B:53:0x00e7, B:43:0x00ae, B:35:0x008a), top: B:60:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0112  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d5, code lost:
    
        if (r11.startDownloads(r12, r2, r0) == r1) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v7, types: [com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object executeDownloads(Continuation<? super DownloadResult> continuation) {
        C00871 c00871;
        boolean z;
        Semaphore semaphoreSemaphore$default;
        ?? r6;
        ?? r11;
        List list;
        ?? r12;
        ?? r13;
        if (continuation instanceof C00871) {
            c00871 = (C00871) continuation;
            int i = c00871.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00871.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00871 = new C00871(continuation);
            }
        } else {
            c00871 = new C00871(continuation);
        }
        Object allDownloads = c00871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = c00871.label;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(allDownloads);
                semaphoreSemaphore$default = SemaphoreKt.Semaphore$default(this.environment.getDpiBulkParallelDownloadsCount(), 0, 2, (Object) null);
                DownloadRepository downloadRepository = this.repository;
                c00871.L$0 = this;
                c00871.L$1 = semaphoreSemaphore$default;
                c00871.L$2 = this;
                c00871.label = 1;
                allDownloads = downloadRepository.getAllDownloads(c00871);
                if (allDownloads != coroutine_suspended) {
                    r6 = this;
                    this = this;
                }
                return coroutine_suspended;
            }
            if (r2 != 1) {
                try {
                    if (r2 == 2) {
                        Semaphore semaphore = (Semaphore) c00871.L$1;
                        DpiPhotoDownloadWorker dpiPhotoDownloadWorker = (DpiPhotoDownloadWorker) c00871.L$0;
                        ResultKt.throwOnFailure(allDownloads);
                        semaphoreSemaphore$default = semaphore;
                        r12 = dpiPhotoDownloadWorker;
                        c00871.L$0 = r12;
                        c00871.L$1 = semaphoreSemaphore$default;
                        c00871.label = 3;
                        allDownloads = r12.filterOutExistingFiles((List) allDownloads, c00871);
                        r11 = r12;
                        if (allDownloads == coroutine_suspended) {
                            list = (List) allDownloads;
                            if (!list.isEmpty()) {
                                r11.checkStorageSpace(list);
                                c00871.L$0 = r11;
                                c00871.L$1 = null;
                                c00871.label = 4;
                            } else {
                                ListenableWorker.Result resultFailure = ListenableWorker.Result.failure();
                                Intrinsics.checkNotNullExpressionValue(resultFailure, "failure(...)");
                                return new DownloadResult(resultFailure, false);
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (r2 == 3) {
                        Semaphore semaphore2 = (Semaphore) c00871.L$1;
                        DpiPhotoDownloadWorker dpiPhotoDownloadWorker2 = (DpiPhotoDownloadWorker) c00871.L$0;
                        ResultKt.throwOnFailure(allDownloads);
                        semaphoreSemaphore$default = semaphore2;
                        r11 = dpiPhotoDownloadWorker2;
                        list = (List) allDownloads;
                        if (!list.isEmpty()) {
                            r11.checkStorageSpace(list);
                            c00871.L$0 = r11;
                            c00871.L$1 = null;
                            c00871.label = 4;
                        } else {
                            ListenableWorker.Result resultFailure2 = ListenableWorker.Result.failure();
                            Intrinsics.checkNotNullExpressionValue(resultFailure2, "failure(...)");
                            return new DownloadResult(resultFailure2, false);
                        }
                    } else {
                        if (r2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(allDownloads);
                    }
                } catch (Exception e) {
                    e = e;
                    this = r2;
                    Logger.DefaultImpls.log$default(this.logger, "Error in download worker: " + e.getMessage(), null, 2, null);
                    z = e instanceof LowStorageException;
                    if (z) {
                        this.repository.reportTerminalError(new TerminalError.InsufficientStorage(((LowStorageException) e).getRequiredBytes()));
                    }
                    this.repository.failPendingDownloads();
                    ListenableWorker.Result resultFailure3 = ListenableWorker.Result.failure();
                    Intrinsics.checkNotNullExpressionValue(resultFailure3, "failure(...)");
                    return new DownloadResult(resultFailure3, z);
                }
            } else {
                DpiPhotoDownloadWorker dpiPhotoDownloadWorker3 = (DpiPhotoDownloadWorker) c00871.L$2;
                semaphoreSemaphore$default = (Semaphore) c00871.L$1;
                r6 = (DpiPhotoDownloadWorker) c00871.L$0;
                try {
                    ResultKt.throwOnFailure(allDownloads);
                    r6 = r6;
                    r13 = dpiPhotoDownloadWorker3;
                } catch (Exception e2) {
                    e = e2;
                    this = r6;
                    Logger.DefaultImpls.log$default(this.logger, "Error in download worker: " + e.getMessage(), null, 2, null);
                    z = e instanceof LowStorageException;
                    if (z) {
                        this.repository.reportTerminalError(new TerminalError.InsufficientStorage(((LowStorageException) e).getRequiredBytes()));
                    }
                    this.repository.failPendingDownloads();
                    ListenableWorker.Result resultFailure4 = ListenableWorker.Result.failure();
                    Intrinsics.checkNotNullExpressionValue(resultFailure4, "failure(...)");
                    return new DownloadResult(resultFailure4, z);
                }
            }
            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
            Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
            return new DownloadResult(resultSuccess, false);
            c00871.L$0 = r6;
            c00871.L$1 = semaphoreSemaphore$default;
            c00871.L$2 = null;
            c00871.label = 2;
            allDownloads = r13.cleanUpPendingState((List) allDownloads, c00871);
            if (allDownloads != coroutine_suspended) {
                r12 = r6;
                c00871.L$0 = r12;
                c00871.L$1 = semaphoreSemaphore$default;
                c00871.label = 3;
                allDownloads = r12.filterOutExistingFiles((List) allDownloads, c00871);
                r11 = r12;
                if (allDownloads == coroutine_suspended) {
                    list = (List) allDownloads;
                    if (!list.isEmpty()) {
                        r11.checkStorageSpace(list);
                        c00871.L$0 = r11;
                        c00871.L$1 = null;
                        c00871.label = 4;
                    } else {
                        ListenableWorker.Result resultFailure5 = ListenableWorker.Result.failure();
                        Intrinsics.checkNotNullExpressionValue(resultFailure5, "failure(...)");
                        return new DownloadResult(resultFailure5, false);
                    }
                }
            }
            return coroutine_suspended;
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007c -> B:23:0x007e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0085 -> B:25:0x0089). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object filterOutExistingFiles(java.util.List<com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo> r9, kotlin.coroutines.Continuation<? super java.util.List<com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker.C00881
            if (r0 == 0) goto L13
            r0 = r10
            com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$filterOutExistingFiles$1 r0 = (com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker.C00881) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$filterOutExistingFiles$1 r0 = new com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$filterOutExistingFiles$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r8 = r0.L$3
            java.lang.Object r9 = r0.L$2
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r2 = r0.L$1
            java.util.Collection r2 = (java.util.Collection) r2
            java.lang.Object r4 = r0.L$0
            com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker r4 = (com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker) r4
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7e
        L37:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3f:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r9 = r9.iterator()
            r2 = r10
        L4e:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L91
            java.lang.Object r10 = r9.next()
            r4 = r10
            com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo r4 = (com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo) r4
            com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository r5 = r8.repository
            boolean r5 = r5.checkIfFileExists(r4)
            if (r5 == 0) goto L85
            com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository r5 = r8.repository
            com.disney.wdpro.photopassdownloads.data.db.entities.DownloadState r6 = com.disney.wdpro.photopassdownloads.data.db.entities.DownloadState.COMPLETED
            java.lang.String r4 = r4.getMediaId()
            r0.L$0 = r8
            r0.L$1 = r2
            r0.L$2 = r9
            r0.L$3 = r10
            r0.label = r3
            java.lang.Object r4 = r5.updateState(r6, r4, r0)
            if (r4 != r1) goto L7c
            return r1
        L7c:
            r4 = r8
            r8 = r10
        L7e:
            r10 = 0
            r7 = r0
            r0 = r8
            r8 = r4
            r4 = r2
            r2 = r7
            goto L89
        L85:
            r4 = r2
            r2 = r0
            r0 = r10
            r10 = r3
        L89:
            if (r10 == 0) goto L8e
            r4.add(r0)
        L8e:
            r0 = r2
            r2 = r4
            goto L4e
        L91:
            java.util.List r2 = (java.util.List) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker.filterOutExistingFiles(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void checkStorageSpace(List<MediaDownloadInfo> mediaDownloadInfos) throws LowStorageException {
        Iterator<T> it = mediaDownloadInfos.iterator();
        long fileSize = 0;
        while (it.hasNext()) {
            fileSize += ((MediaDownloadInfo) it.next()).getFileSize();
        }
        if (!this.repository.hasSufficientStorage(fileSize) || fileSize <= 0) {
            throw new LowStorageException(fileSize);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object cleanUpPendingState(List<MediaDownloadInfo> list, Continuation<? super List<MediaDownloadInfo>> continuation) {
        AnonymousClass1 anonymousClass1;
        DpiPhotoDownloadWorker dpiPhotoDownloadWorker;
        Iterator it;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator it2 = list.iterator();
            dpiPhotoDownloadWorker = this;
            it = it2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            it = (Iterator) anonymousClass1.L$1;
            dpiPhotoDownloadWorker = (DpiPhotoDownloadWorker) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            MediaDownloadInfo mediaDownloadInfo = (MediaDownloadInfo) it.next();
            DownloadRepository downloadRepository = dpiPhotoDownloadWorker.repository;
            String mediaId = mediaDownloadInfo.getMediaId();
            anonymousClass1.L$0 = dpiPhotoDownloadWorker;
            anonymousClass1.L$1 = it;
            anonymousClass1.label = 1;
            if (downloadRepository.updateState(null, mediaId, anonymousClass1) == coroutine_suspended) {
            }
        }
        dpiPhotoDownloadWorker.repository.cleanupStalePendingMediaFiles();
        DownloadRepository downloadRepository2 = dpiPhotoDownloadWorker.repository;
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
        Object allDownloads = downloadRepository2.getAllDownloads(anonymousClass1);
        return allDownloads == coroutine_suspended ? coroutine_suspended : allDownloads;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$startDownloads$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$startDownloads$2", f = "DpiPhotoDownloadWorker.kt", i = {0}, l = {163, 191}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nDpiPhotoDownloadWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpiPhotoDownloadWorker.kt\ncom/disney/wdpro/photopassdownloads/workers/DpiPhotoDownloadWorker$startDownloads$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1869#2,2:195\n1563#2:197\n1634#2,3:198\n*S KotlinDebug\n*F\n+ 1 DpiPhotoDownloadWorker.kt\ncom/disney/wdpro/photopassdownloads/workers/DpiPhotoDownloadWorker$startDownloads$2\n*L\n163#1:195,2\n165#1:197\n165#1:198,3\n*E\n"})
    static final class C00902 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Unit>>, Object> {
        final /* synthetic */ List<MediaDownloadInfo> $filteredList;
        final /* synthetic */ Semaphore $semaphore;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ DpiPhotoDownloadWorker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00902(List<MediaDownloadInfo> list, DpiPhotoDownloadWorker dpiPhotoDownloadWorker, Semaphore semaphore, Continuation<? super C00902> continuation) {
            super(2, continuation);
            this.$filteredList = list;
            this.this$0 = dpiPhotoDownloadWorker;
            this.$semaphore = semaphore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00902 c00902 = new C00902(this.$filteredList, this.this$0, this.$semaphore, continuation);
            c00902.L$0 = obj;
            return c00902;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Unit>> continuation) {
            return ((C00902) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DpiPhotoDownloadWorker dpiPhotoDownloadWorker;
            Iterator it;
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                CoroutineScopeKt.ensureActive(coroutineScope2);
                List<MediaDownloadInfo> list = this.$filteredList;
                dpiPhotoDownloadWorker = this.this$0;
                it = list.iterator();
                coroutineScope = coroutineScope2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                it = (Iterator) this.L$2;
                dpiPhotoDownloadWorker = (DpiPhotoDownloadWorker) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                MediaDownloadInfo mediaDownloadInfo = (MediaDownloadInfo) it.next();
                DownloadRepository downloadRepository = dpiPhotoDownloadWorker.repository;
                DownloadState downloadState = DownloadState.PENDING;
                String mediaId = mediaDownloadInfo.getMediaId();
                this.L$0 = coroutineScope;
                this.L$1 = dpiPhotoDownloadWorker;
                this.L$2 = it;
                this.label = 1;
                if (downloadRepository.updateState(downloadState, mediaId, this) == coroutine_suspended) {
                }
            }
            List<MediaDownloadInfo> list2 = this.$filteredList;
            Semaphore semaphore = this.$semaphore;
            DpiPhotoDownloadWorker dpiPhotoDownloadWorker2 = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1(semaphore, dpiPhotoDownloadWorker2, (MediaDownloadInfo) it2.next(), null), 3, (Object) null));
            }
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
        }
    }

    private final Object startDownloads(List<MediaDownloadInfo> list, Semaphore semaphore, Continuation<? super List<Unit>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00902(list, this, semaphore, null), continuation);
    }
}
