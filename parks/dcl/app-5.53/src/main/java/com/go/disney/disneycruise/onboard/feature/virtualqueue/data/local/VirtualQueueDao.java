package com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.model.VirtualQueue;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: VirtualQueueDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0006H'J\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\nH'J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\nH'J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005H'J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0012\u001a\u00020\u0010H'J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0010H'J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0006H'J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H'J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H'J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH'J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0010H'J\u0016\u0010\u001d\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005H'J\b\u0010\u001e\u001a\u00020\u0003H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/local/VirtualQueueDao;", "", "insertAll", "", "virtualQueues", "", "Lcom/go/disney/disneycruise/onboard/model/VirtualQueue;", "insert", "virtualQueue", "getAll", "Landroidx/lifecycle/LiveData;", "getAllQueueHaveEnoughData", "getAllQueue", "getAllExpiredQueue", "getAllNotInQueue", "queueNames", "", "get", "queueName", "getQueue", "update", "updateState", "state", "resetLoadingState", "previousState", "updateRequireRefresh", "isRequireRefresh", "", "deleteQueue", "deleteQueuesNotIn", "deleteAll", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface VirtualQueueDao {
    void deleteAll();

    void deleteQueue(String queueName);

    void deleteQueuesNotIn(List<String> queueNames);

    LiveData<VirtualQueue> get(String queueName);

    LiveData<List<VirtualQueue>> getAll();

    List<VirtualQueue> getAllExpiredQueue();

    List<VirtualQueue> getAllNotInQueue(List<String> queueNames);

    List<VirtualQueue> getAllQueue();

    LiveData<List<VirtualQueue>> getAllQueueHaveEnoughData();

    VirtualQueue getQueue(String queueName);

    void insert(VirtualQueue virtualQueue);

    void insertAll(List<VirtualQueue> virtualQueues);

    void resetLoadingState(String previousState, String state);

    void update(VirtualQueue virtualQueue);

    void updateRequireRefresh(String queueName, boolean isRequireRefresh);

    void updateState(String queueName, String state);
}
