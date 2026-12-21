package com.disney.wdpro.photopassdownloads.data.db;

import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadSession;
import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadState;
import com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo;
import com.disney.wdpro.photopassdownloads.data.db.models.OverallState;
import com.disney.wdpro.photopassdownloads.data.db.models.StateCount;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: DownloadDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0097@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H§@¢\u0006\u0002\u0010\u0007J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H§@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0010J \u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0003H'J\u0014\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00050\u0017H'J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005H'J\u000e\u0010\u001a\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\nJ\u000e\u0010\u001b\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\nJ\b\u0010\u001c\u001a\u00020\u0003H'J\u0016\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH§@¢\u0006\u0002\u0010 J\u0018\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010#H§@¢\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\nJ\u0010\u0010&\u001a\u0004\u0018\u00010'H§@¢\u0006\u0002\u0010\nJ\u0010\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u0017H'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/data/db/DownloadDao;", "", "insertAll", "", "mediaDownloadInfos", "", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/MediaDownloadInfo;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAllMediaInfo", "getAllDownloadInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProgress", "progress", "", "mediaId", "", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateState", "newState", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadState;", "(Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadState;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "failPendingDownloads", "getDownloadCountsByStateAsFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/wdpro/photopassdownloads/data/db/models/StateCount;", "getDownloadCountsByState", "deleteAll", "deleteIfStateCompleted", "resetFailedDownloads", "resetSession", "retried", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setTerminalState", "state", "Lcom/disney/wdpro/photopassdownloads/data/db/models/OverallState;", "(Lcom/disney/wdpro/photopassdownloads/data/db/models/OverallState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markNotificationDisplayed", "getDownloadSession", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadSession;", "getDownloadSessionAsFlow", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DownloadDao {

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.data.db.DownloadDao$insertAll$1, reason: invalid class name */
    /* JADX INFO: compiled from: DownloadDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.data.db.DownloadDao$DefaultImpls", f = "DownloadDao.kt", i = {0, 0}, l = {20, 21}, m = "insertAll", n = {"$this", "mediaDownloadInfos"}, s = {"L$0", "L$1"})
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
            return DefaultImpls.insertAll(null, null, this);
        }
    }

    Object deleteAll(Continuation<? super Unit> continuation);

    Object deleteIfStateCompleted(Continuation<? super Unit> continuation);

    void failPendingDownloads();

    Object getAllDownloadInfo(Continuation<? super List<MediaDownloadInfo>> continuation);

    List<StateCount> getDownloadCountsByState();

    Flow<List<StateCount>> getDownloadCountsByStateAsFlow();

    Object getDownloadSession(Continuation<? super DownloadSession> continuation);

    Flow<DownloadSession> getDownloadSessionAsFlow();

    Object insertAll(List<MediaDownloadInfo> list, Continuation<? super Unit> continuation);

    Object insertAllMediaInfo(List<MediaDownloadInfo> list, Continuation<? super Unit> continuation);

    Object markNotificationDisplayed(Continuation<? super Unit> continuation);

    void resetFailedDownloads();

    Object resetSession(boolean z, Continuation<? super Unit> continuation);

    Object setTerminalState(OverallState overallState, Continuation<? super Unit> continuation);

    Object updateProgress(int i, String str, Continuation<? super Unit> continuation);

    Object updateState(DownloadState downloadState, String str, Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: DownloadDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
        
            if (r5.insertAllMediaInfo(r6, r0) == r1) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static Object insertAll(DownloadDao downloadDao, List<MediaDownloadInfo> list, Continuation<? super Unit> continuation) {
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
                anonymousClass1.L$0 = downloadDao;
                anonymousClass1.L$1 = list;
                anonymousClass1.label = 1;
                if (downloadDao.deleteAll(anonymousClass1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                list = (List) anonymousClass1.L$1;
                downloadDao = (DownloadDao) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 2;
        }
    }
}
