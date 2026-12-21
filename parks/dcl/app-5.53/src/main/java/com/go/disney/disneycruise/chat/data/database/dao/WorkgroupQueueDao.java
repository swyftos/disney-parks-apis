package com.go.disney.disneycruise.chat.data.database.dao;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.data.database.entities.WorkgroupQueue;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkgroupQueueDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H'J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\u0007H'J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH'J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH'J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\fH'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/database/dao/WorkgroupQueueDao;", "Lcom/go/disney/disneycruise/db/dao/BaseDao;", "Lcom/go/disney/disneycruise/chat/data/database/entities/WorkgroupQueue;", "insert", "", "workgroupQueue", "getWorkgroupQueueListLiveData", "Landroidx/lifecycle/LiveData;", "", "getWorkgroupQueueList", "deleteWorkgroupQueue", "workgroupId", "", "getWorkgroupQueue", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface WorkgroupQueueDao extends BaseDao<WorkgroupQueue> {
    void deleteWorkgroupQueue(String workgroupId);

    WorkgroupQueue getWorkgroupQueue(String workgroupId);

    List<WorkgroupQueue> getWorkgroupQueueList();

    LiveData<List<WorkgroupQueue>> getWorkgroupQueueListLiveData();

    void insert(WorkgroupQueue workgroupQueue);
}
