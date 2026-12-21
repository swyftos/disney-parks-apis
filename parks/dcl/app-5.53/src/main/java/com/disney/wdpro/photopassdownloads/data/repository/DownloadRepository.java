package com.disney.wdpro.photopassdownloads.data.repository;

import com.disney.wdpro.photopassdownloads.data.MediaRepository;
import com.disney.wdpro.photopassdownloads.data.datasource.DownloadStatusDataSource;
import com.disney.wdpro.photopassdownloads.data.db.DownloadDao;
import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadSession;
import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadState;
import com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo;
import com.disney.wdpro.photopassdownloads.data.db.models.OverallState;
import com.disney.wdpro.photopassdownloads.data.db.models.StateCount;
import com.disney.wdpro.photopassdownloads.domain.model.TerminalError;
import com.disney.wdpro.photopassdownloads.models.DownloadStatus;
import com.disney.wdpro.photopassdownloads.network.models.MediaDetail;
import com.disney.wdpro.photopassdownloads.network.models.MediaDetailKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DownloadRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\fH\u0086@¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010!J\u000e\u0010#\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010!J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\fH\u0086@¢\u0006\u0002\u0010!J \u0010&\u001a\u00020\u001c2\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020*H\u0086@¢\u0006\u0002\u0010+J\u001e\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020.2\u0006\u0010)\u001a\u00020*H\u0086@¢\u0006\u0002\u0010/J\u0006\u00100\u001a\u00020\u001cJ\f\u00101\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0018\u00102\u001a\u00020\u001c2\b\u0010'\u001a\u0004\u0018\u000103H\u0086@¢\u0006\u0002\u00104J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010!J:\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u00020%2\"\u00107\u001a\u001e\b\u0001\u0012\u0004\u0012\u000209\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0:\u0012\u0006\u0012\u0004\u0018\u00010\u000108H\u0086@¢\u0006\u0002\u0010;J\u000e\u0010<\u001a\u00020\u00192\u0006\u00106\u001a\u00020%J\u000e\u0010=\u001a\u00020\u00192\u0006\u0010>\u001a\u00020?J\u0006\u0010@\u001a\u00020\u001cJ\u000e\u0010A\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020\u0015J\u0006\u0010C\u001a\u00020\u001cJ\u0006\u0010D\u001a\u00020\u001cJ\u0006\u0010E\u001a\u00020\u001cJ\u0016\u0010F\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020.2\u0006\u0010H\u001a\u00020.J\u0006\u0010I\u001a\u00020\u001cJ\u0006\u0010J\u001a\u00020?R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017¨\u0006K"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/data/repository/DownloadRepository;", "", "downloadDao", "Lcom/disney/wdpro/photopassdownloads/data/db/DownloadDao;", "mediaStore", "Lcom/disney/wdpro/photopassdownloads/data/MediaRepository;", "statusDataSource", "Lcom/disney/wdpro/photopassdownloads/data/datasource/DownloadStatusDataSource;", "<init>", "(Lcom/disney/wdpro/photopassdownloads/data/db/DownloadDao;Lcom/disney/wdpro/photopassdownloads/data/MediaRepository;Lcom/disney/wdpro/photopassdownloads/data/datasource/DownloadStatusDataSource;)V", "downloadCounts", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/disney/wdpro/photopassdownloads/data/db/models/StateCount;", "getDownloadCounts", "()Lkotlinx/coroutines/flow/Flow;", "downloadSession", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadSession;", "getDownloadSession", "terminalError", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError;", "getTerminalError", "()Lkotlinx/coroutines/flow/StateFlow;", "startupFailed", "", "getStartupFailed", "startNewDownloadSession", "", "items", "Lcom/disney/wdpro/photopassdownloads/network/models/MediaDetail;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startRetryDownloadSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearDownloads", "markNotificationDisplayed", "getAllDownloads", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/MediaDownloadInfo;", "updateState", "state", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadState;", "mediaId", "", "(Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadState;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportProgress", "progress", "", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "failPendingDownloads", "getCountsByState", "setTerminalState", "Lcom/disney/wdpro/photopassdownloads/data/db/models/OverallState;", "(Lcom/disney/wdpro/photopassdownloads/data/db/models/OverallState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadMedia", "info", "onStatusChanged", "Lkotlin/Function2;", "Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus;", "Lkotlin/coroutines/Continuation;", "(Lcom/disney/wdpro/photopassdownloads/data/db/entities/MediaDownloadInfo;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkIfFileExists", "hasSufficientStorage", "requiredBytes", "", "cleanupStalePendingMediaFiles", "reportTerminalError", "error", "clearTerminalError", "reportStartupFailure", "startTiming", "updateTiming", "completed", "total", "clearTiming", "estimatedRemainingMinutes", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadRepository.kt\ncom/disney/wdpro/photopassdownloads/data/repository/DownloadRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1563#2:111\n1634#2,3:112\n*S KotlinDebug\n*F\n+ 1 DownloadRepository.kt\ncom/disney/wdpro/photopassdownloads/data/repository/DownloadRepository\n*L\n53#1:111\n53#1:112,3\n*E\n"})
public final class DownloadRepository {
    private final Flow<List<StateCount>> downloadCounts;
    private final DownloadDao downloadDao;
    private final Flow<DownloadSession> downloadSession;
    private final MediaRepository mediaStore;
    private final StateFlow<Boolean> startupFailed;
    private final DownloadStatusDataSource statusDataSource;
    private final StateFlow<TerminalError> terminalError;

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository$startNewDownloadSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: DownloadRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository", f = "DownloadRepository.kt", i = {0, 0}, l = {52, 53}, m = "startNewDownloadSession", n = {"this", "items"}, s = {"L$0", "L$1"})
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
            return DownloadRepository.this.startNewDownloadSession(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository$startRetryDownloadSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository", f = "DownloadRepository.kt", i = {0, 1}, l = {62, 63}, m = "startRetryDownloadSession", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C00801 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00801(Continuation<? super C00801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return DownloadRepository.this.startRetryDownloadSession(this);
        }
    }

    @Inject
    public DownloadRepository(DownloadDao downloadDao, MediaRepository mediaStore, DownloadStatusDataSource statusDataSource) {
        Intrinsics.checkNotNullParameter(downloadDao, "downloadDao");
        Intrinsics.checkNotNullParameter(mediaStore, "mediaStore");
        Intrinsics.checkNotNullParameter(statusDataSource, "statusDataSource");
        this.downloadDao = downloadDao;
        this.mediaStore = mediaStore;
        this.statusDataSource = statusDataSource;
        this.downloadCounts = FlowKt.distinctUntilChanged(downloadDao.getDownloadCountsByStateAsFlow());
        this.downloadSession = FlowKt.distinctUntilChanged(downloadDao.getDownloadSessionAsFlow());
        this.terminalError = statusDataSource.getTerminalError();
        this.startupFailed = statusDataSource.getStartupFailed();
    }

    public final Flow<List<StateCount>> getDownloadCounts() {
        return this.downloadCounts;
    }

    public final Flow<DownloadSession> getDownloadSession() {
        return this.downloadSession;
    }

    public final StateFlow<TerminalError> getTerminalError() {
        return this.terminalError;
    }

    public final StateFlow<Boolean> getStartupFailed() {
        return this.startupFailed;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (r5.insertAll(r7, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startNewDownloadSession(List<? extends MediaDetail> list, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
            this.statusDataSource.clearTerminalError();
            this.statusDataSource.clearStartupFailure();
            DownloadDao downloadDao = this.downloadDao;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = list;
            anonymousClass1.label = 1;
            if (downloadDao.resetSession(false, anonymousClass1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            list = (List) anonymousClass1.L$1;
            this = (DownloadRepository) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        DownloadDao downloadDao2 = this.downloadDao;
        List<? extends MediaDetail> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(MediaDetailKt.toDownloadItem((MediaDetail) it.next()));
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        if (r6.deleteIfStateCompleted(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startRetryDownloadSession(Continuation<? super Unit> continuation) {
        C00801 c00801;
        if (continuation instanceof C00801) {
            c00801 = (C00801) continuation;
            int i = c00801.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00801.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00801 = new C00801(continuation);
            }
        } else {
            c00801 = new C00801(continuation);
        }
        Object obj = c00801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00801.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.statusDataSource.clearTerminalError();
            this.statusDataSource.clearStartupFailure();
            DownloadDao downloadDao = this.downloadDao;
            c00801.L$0 = this;
            c00801.label = 1;
            if (downloadDao.resetSession(true, c00801) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (DownloadRepository) c00801.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (DownloadRepository) c00801.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.downloadDao.resetFailedDownloads();
        return Unit.INSTANCE;
        DownloadDao downloadDao2 = this.downloadDao;
        c00801.L$0 = this;
        c00801.label = 2;
    }

    public final Object clearDownloads(Continuation<? super Unit> continuation) {
        Object objDeleteAll = this.downloadDao.deleteAll(continuation);
        return objDeleteAll == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteAll : Unit.INSTANCE;
    }

    public final Object markNotificationDisplayed(Continuation<? super Unit> continuation) {
        Object objMarkNotificationDisplayed = this.downloadDao.markNotificationDisplayed(continuation);
        return objMarkNotificationDisplayed == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMarkNotificationDisplayed : Unit.INSTANCE;
    }

    public final Object getAllDownloads(Continuation<? super List<MediaDownloadInfo>> continuation) {
        return this.downloadDao.getAllDownloadInfo(continuation);
    }

    public final Object updateState(DownloadState downloadState, String str, Continuation<? super Unit> continuation) {
        Object objUpdateState = this.downloadDao.updateState(downloadState, str, continuation);
        return objUpdateState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateState : Unit.INSTANCE;
    }

    public final Object reportProgress(int i, String str, Continuation<? super Unit> continuation) {
        Object objUpdateProgress = this.downloadDao.updateProgress(i, str, continuation);
        return objUpdateProgress == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateProgress : Unit.INSTANCE;
    }

    public final void failPendingDownloads() {
        this.downloadDao.failPendingDownloads();
    }

    public final List<StateCount> getCountsByState() {
        return this.downloadDao.getDownloadCountsByState();
    }

    public final Object setTerminalState(OverallState overallState, Continuation<? super Unit> continuation) {
        Object terminalState = this.downloadDao.setTerminalState(overallState, continuation);
        return terminalState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? terminalState : Unit.INSTANCE;
    }

    public final Object getDownloadSession(Continuation<? super DownloadSession> continuation) {
        return this.downloadDao.getDownloadSession(continuation);
    }

    public final Object downloadMedia(MediaDownloadInfo mediaDownloadInfo, Function2<? super DownloadStatus, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objDownloadMedia = this.mediaStore.downloadMedia(mediaDownloadInfo, function2, continuation);
        return objDownloadMedia == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDownloadMedia : Unit.INSTANCE;
    }

    public final boolean checkIfFileExists(MediaDownloadInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return this.mediaStore.checkIfFileExists(info);
    }

    public final boolean hasSufficientStorage(long requiredBytes) {
        return this.mediaStore.hasSufficientStorage(requiredBytes);
    }

    public final void cleanupStalePendingMediaFiles() {
        this.mediaStore.cleanupStalePendingMediaFiles();
    }

    public final void reportTerminalError(TerminalError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.statusDataSource.reportTerminalError(error);
    }

    public final void clearTerminalError() {
        this.statusDataSource.clearTerminalError();
    }

    public final void reportStartupFailure() {
        this.statusDataSource.reportStartupFailure();
    }

    public final void startTiming() {
        this.statusDataSource.startTiming();
    }

    public final void updateTiming(int completed, int total) {
        this.statusDataSource.updateTiming(completed, total);
    }

    public final void clearTiming() {
        this.statusDataSource.clearTiming();
    }

    public final long estimatedRemainingMinutes() {
        return this.statusDataSource.estimatedRemainingMinutes();
    }
}
