package com.disney.wdpro.photopassdownloads.workers;

import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadState;
import com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo;
import com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1", f = "DpiPhotoDownloadWorker.kt", i = {0, 0, 1, 1, 2, 3}, l = {198, 170, 171, 186}, m = "invokeSuspend", n = {"$this$async", "$this$withPermit$iv", "$this$async", "$this$withPermit$iv", "$this$withPermit$iv", "$this$withPermit$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
@SourceDebugExtension({"SMAP\nDpiPhotoDownloadWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpiPhotoDownloadWorker.kt\ncom/disney/wdpro/photopassdownloads/workers/DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1\n+ 2 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n*L\n1#1,194:1\n78#2,9:195\n*S KotlinDebug\n*F\n+ 1 DpiPhotoDownloadWorker.kt\ncom/disney/wdpro/photopassdownloads/workers/DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1\n*L\n167#1:195,9\n*E\n"})
final class DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MediaDownloadInfo $mediaDownloadInfo;
    final /* synthetic */ Semaphore $semaphore;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ DpiPhotoDownloadWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1(Semaphore semaphore, DpiPhotoDownloadWorker dpiPhotoDownloadWorker, MediaDownloadInfo mediaDownloadInfo, Continuation<? super DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1> continuation) {
        super(2, continuation);
        this.$semaphore = semaphore;
        this.this$0 = dpiPhotoDownloadWorker;
        this.$mediaDownloadInfo = mediaDownloadInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1 dpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1 = new DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1(this.$semaphore, this.this$0, this.$mediaDownloadInfo, continuation);
        dpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1.L$0 = obj;
        return dpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Semaphore semaphore;
        MediaDownloadInfo mediaDownloadInfo;
        DpiPhotoDownloadWorker dpiPhotoDownloadWorker;
        CoroutineScope coroutineScope;
        Semaphore semaphore2;
        DpiPhotoDownloadWorker dpiPhotoDownloadWorker2;
        DpiPhotoDownloadWorker dpiPhotoDownloadWorker3;
        DownloadRepository downloadRepository;
        DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1 dpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1;
        Semaphore semaphore3;
        DownloadRepository downloadRepository2;
        DownloadState downloadState;
        String mediaId;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    semaphore = this.$semaphore;
                    DpiPhotoDownloadWorker dpiPhotoDownloadWorker4 = this.this$0;
                    mediaDownloadInfo = this.$mediaDownloadInfo;
                    this.L$0 = coroutineScope2;
                    this.L$1 = semaphore;
                    this.L$2 = dpiPhotoDownloadWorker4;
                    this.L$3 = mediaDownloadInfo;
                    this.label = 1;
                    if (semaphore.acquire(this) != coroutine_suspended) {
                        dpiPhotoDownloadWorker = dpiPhotoDownloadWorker4;
                        coroutineScope = coroutineScope2;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            semaphore2 = (Semaphore) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                Unit unit = Unit.INSTANCE;
                                semaphore2.release();
                                return Unit.INSTANCE;
                            } catch (Throwable th) {
                                th = th;
                                semaphore2.release();
                                throw th;
                            }
                        }
                        MediaDownloadInfo mediaDownloadInfo2 = (MediaDownloadInfo) this.L$2;
                        dpiPhotoDownloadWorker2 = (DpiPhotoDownloadWorker) this.L$1;
                        semaphore3 = (Semaphore) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            semaphore2 = semaphore3;
                        } catch (Exception unused) {
                            mediaDownloadInfo = mediaDownloadInfo2;
                            semaphore = semaphore3;
                            downloadRepository2 = dpiPhotoDownloadWorker2.repository;
                            downloadState = DownloadState.FAILED;
                            mediaId = mediaDownloadInfo.getMediaId();
                            this.L$0 = semaphore;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 4;
                            if (downloadRepository2.updateState(downloadState, mediaId, this) != coroutine_suspended) {
                                semaphore2 = semaphore;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th2) {
                            th = th2;
                            semaphore2 = semaphore3;
                            semaphore2.release();
                            throw th;
                        }
                        Unit unit2 = Unit.INSTANCE;
                        semaphore2.release();
                        return Unit.INSTANCE;
                    }
                    MediaDownloadInfo mediaDownloadInfo3 = (MediaDownloadInfo) this.L$3;
                    dpiPhotoDownloadWorker3 = (DpiPhotoDownloadWorker) this.L$2;
                    Semaphore semaphore4 = (Semaphore) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        mediaDownloadInfo = mediaDownloadInfo3;
                        semaphore = semaphore4;
                        try {
                            downloadRepository = dpiPhotoDownloadWorker3.repository;
                            dpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1 = new DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1(dpiPhotoDownloadWorker3, mediaDownloadInfo, coroutineScope, null);
                            this.L$0 = semaphore;
                            this.L$1 = dpiPhotoDownloadWorker3;
                            this.L$2 = mediaDownloadInfo;
                            this.L$3 = null;
                            this.label = 3;
                            if (downloadRepository.downloadMedia(mediaDownloadInfo, dpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1, this) != coroutine_suspended) {
                                semaphore3 = semaphore;
                                semaphore2 = semaphore3;
                                Unit unit3 = Unit.INSTANCE;
                                semaphore2.release();
                                return Unit.INSTANCE;
                            }
                        } catch (Exception unused2) {
                            dpiPhotoDownloadWorker2 = dpiPhotoDownloadWorker3;
                            downloadRepository2 = dpiPhotoDownloadWorker2.repository;
                            downloadState = DownloadState.FAILED;
                            mediaId = mediaDownloadInfo.getMediaId();
                            this.L$0 = semaphore;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 4;
                            if (downloadRepository2.updateState(downloadState, mediaId, this) != coroutine_suspended) {
                                semaphore2 = semaphore;
                            }
                            return coroutine_suspended;
                        }
                    } catch (Exception unused3) {
                        mediaDownloadInfo = mediaDownloadInfo3;
                        dpiPhotoDownloadWorker2 = dpiPhotoDownloadWorker3;
                        semaphore = semaphore4;
                        downloadRepository2 = dpiPhotoDownloadWorker2.repository;
                        downloadState = DownloadState.FAILED;
                        mediaId = mediaDownloadInfo.getMediaId();
                        this.L$0 = semaphore;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 4;
                        if (downloadRepository2.updateState(downloadState, mediaId, this) != coroutine_suspended) {
                            semaphore2 = semaphore;
                            Unit unit4 = Unit.INSTANCE;
                            semaphore2.release();
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        semaphore2 = semaphore4;
                        semaphore2.release();
                        throw th;
                    }
                    return coroutine_suspended;
                }
                MediaDownloadInfo mediaDownloadInfo4 = (MediaDownloadInfo) this.L$3;
                dpiPhotoDownloadWorker = (DpiPhotoDownloadWorker) this.L$2;
                Semaphore semaphore5 = (Semaphore) this.L$1;
                CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                mediaDownloadInfo = mediaDownloadInfo4;
                semaphore = semaphore5;
                coroutineScope = coroutineScope3;
                CoroutineScopeKt.ensureActive(coroutineScope);
                DownloadRepository downloadRepository3 = dpiPhotoDownloadWorker.repository;
                DownloadState downloadState2 = DownloadState.IN_PROGRESS;
                String mediaId2 = mediaDownloadInfo.getMediaId();
                this.L$0 = coroutineScope;
                this.L$1 = semaphore;
                this.L$2 = dpiPhotoDownloadWorker;
                this.L$3 = mediaDownloadInfo;
                this.label = 2;
                if (downloadRepository3.updateState(downloadState2, mediaId2, this) != coroutine_suspended) {
                    dpiPhotoDownloadWorker3 = dpiPhotoDownloadWorker;
                    downloadRepository = dpiPhotoDownloadWorker3.repository;
                    dpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1 = new DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1(dpiPhotoDownloadWorker3, mediaDownloadInfo, coroutineScope, null);
                    this.L$0 = semaphore;
                    this.L$1 = dpiPhotoDownloadWorker3;
                    this.L$2 = mediaDownloadInfo;
                    this.L$3 = null;
                    this.label = 3;
                    if (downloadRepository.downloadMedia(mediaDownloadInfo, dpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1, this) != coroutine_suspended) {
                        semaphore3 = semaphore;
                        semaphore2 = semaphore3;
                        Unit unit5 = Unit.INSTANCE;
                        semaphore2.release();
                        return Unit.INSTANCE;
                    }
                }
            } catch (Exception unused4) {
                dpiPhotoDownloadWorker2 = dpiPhotoDownloadWorker;
                downloadRepository2 = dpiPhotoDownloadWorker2.repository;
                downloadState = DownloadState.FAILED;
                mediaId = mediaDownloadInfo.getMediaId();
                this.L$0 = semaphore;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 4;
                if (downloadRepository2.updateState(downloadState, mediaId, this) != coroutine_suspended) {
                    semaphore2 = semaphore;
                    Unit unit6 = Unit.INSTANCE;
                    semaphore2.release();
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            th = th4;
            semaphore2 = semaphore;
            semaphore2.release();
            throw th;
        }
    }
}
