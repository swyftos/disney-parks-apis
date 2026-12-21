package com.disney.wdpro.photopassdownloads.workers;

import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadState;
import com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo;
import com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository;
import com.disney.wdpro.photopassdownloads.models.DownloadStatus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1", f = "DpiPhotoDownloadWorker.kt", i = {}, l = {174, 177, 180}, m = "invokeSuspend", n = {}, s = {})
final class DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1 extends SuspendLambda implements Function2<DownloadStatus, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoroutineScope $$this$async;
    final /* synthetic */ MediaDownloadInfo $mediaDownloadInfo;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DpiPhotoDownloadWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1(DpiPhotoDownloadWorker dpiPhotoDownloadWorker, MediaDownloadInfo mediaDownloadInfo, CoroutineScope coroutineScope, Continuation<? super DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = dpiPhotoDownloadWorker;
        this.$mediaDownloadInfo = mediaDownloadInfo;
        this.$$this$async = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1 dpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1 = new DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1(this.this$0, this.$mediaDownloadInfo, this.$$this$async, continuation);
        dpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1.L$0 = obj;
        return dpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(DownloadStatus downloadStatus, Continuation<? super Unit> continuation) {
        return ((DpiPhotoDownloadWorker$startDownloads$2$downloadTasks$1$1$1$1) create(downloadStatus, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r6.updateState(r1, r2, r5) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (r6.updateState(r1, r2, r5) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if (r1.reportProgress(r6, r3, r5) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DownloadStatus downloadStatus = (DownloadStatus) this.L$0;
            if (downloadStatus instanceof DownloadStatus.Completed) {
                DownloadRepository downloadRepository = this.this$0.repository;
                DownloadState downloadState = DownloadState.COMPLETED;
                String mediaId = this.$mediaDownloadInfo.getMediaId();
                this.label = 1;
            } else {
                if (downloadStatus instanceof DownloadStatus.Failed) {
                    DownloadRepository downloadRepository2 = this.this$0.repository;
                    DownloadState downloadState2 = DownloadState.FAILED;
                    String mediaId2 = this.$mediaDownloadInfo.getMediaId();
                    this.label = 2;
                } else if (downloadStatus instanceof DownloadStatus.Downloading) {
                    DownloadRepository downloadRepository3 = this.this$0.repository;
                    int progress = ((DownloadStatus.Downloading) downloadStatus).getProgress();
                    String mediaId3 = this.$mediaDownloadInfo.getMediaId();
                    this.label = 3;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                return coroutine_suspended;
            }
        } else if (i == 1 || i == 2) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScopeKt.ensureActive(this.$$this$async);
        }
        return Unit.INSTANCE;
    }
}
