package com.go.disney.disneycruise.chat.data.repository;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.data.database.entities.WorkgroupQueue;
import com.go.disney.disneycruise.chat.data.repository.Sources.WorkgroupQueueLocalDataSource;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WorkgroupQueueRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0002\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepositoryImpl;", "Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;", "localDataSource", "Lcom/go/disney/disneycruise/chat/data/repository/Sources/WorkgroupQueueLocalDataSource;", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/Sources/WorkgroupQueueLocalDataSource;)V", "getWorkgroupQueueList", "", "Lcom/go/disney/disneycruise/chat/data/database/entities/WorkgroupQueue;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWorkgroupQueueLiveData", "Landroidx/lifecycle/LiveData;", "saveWorkgroupQueue", "", "workgroupQueue", "getCurrentPosition", "", "workgroupId", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "deleteWorkgroupQueue", "isWorkGroupInQueue", "", "isWorkGroupRejoined", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nWorkgroupQueueRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkgroupQueueRepository.kt\ncom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepositoryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
public final class WorkgroupQueueRepositoryImpl implements WorkgroupQueueRepository {
    private final WorkgroupQueueLocalDataSource localDataSource;

    @Inject
    public WorkgroupQueueRepositoryImpl(WorkgroupQueueLocalDataSource workgroupQueueLocalDataSource) {
        Intrinsics.checkNotNullParameter(workgroupQueueLocalDataSource, "localDataSource");
        this.localDataSource = workgroupQueueLocalDataSource;
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository
    public Object getWorkgroupQueueList(Continuation<? super List<WorkgroupQueue>> continuation) {
        return this.localDataSource.getWorkgroupQueueList();
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository
    public LiveData<List<WorkgroupQueue>> getWorkgroupQueueLiveData() {
        return this.localDataSource.getWorkgroupQueueLiveData();
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository
    public void saveWorkgroupQueue(WorkgroupQueue workgroupQueue) {
        Intrinsics.checkNotNullParameter(workgroupQueue, "workgroupQueue");
        this.localDataSource.saveWorkgroupQueue(workgroupQueue);
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository
    public Integer getCurrentPosition(String workgroupId) {
        Object next;
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        Iterator<T> it = this.localDataSource.getWorkgroupQueueList().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((WorkgroupQueue) next).getWorkgroupId(), workgroupId));
        WorkgroupQueue workgroupQueue = (WorkgroupQueue) next;
        if (workgroupQueue != null) {
            return Integer.valueOf(workgroupQueue.getPosition());
        }
        return null;
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository
    public void deleteWorkgroupQueue(String workgroupId) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        this.localDataSource.deleteWorkgroupQueue(workgroupId);
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository
    public boolean isWorkGroupInQueue(String workgroupId) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        return this.localDataSource.isWorkGroupInQueue(workgroupId);
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository
    public boolean isWorkGroupRejoined(String workgroupId) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        return this.localDataSource.isWorkGroupRejoined(workgroupId);
    }
}
