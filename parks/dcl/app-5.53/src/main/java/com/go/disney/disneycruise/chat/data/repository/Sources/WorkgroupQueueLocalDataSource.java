package com.go.disney.disneycruise.chat.data.repository.Sources;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.database.entities.WorkgroupQueue;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WorkgroupQueueLocalDataSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/repository/Sources/WorkgroupQueueLocalDataSource;", "", "chatDatabase", "Lcom/go/disney/disneycruise/chat/data/database/ChatDatabase;", "chatMetricsAnalytics", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/chat/data/database/ChatDatabase;Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;)V", "dbExceptionHandler", "Lcom/go/disney/disneycruise/chat/data/repository/Sources/DatabaseExceptionHandler;", "getWorkgroupQueueLiveData", "Landroidx/lifecycle/LiveData;", "", "Lcom/go/disney/disneycruise/chat/data/database/entities/WorkgroupQueue;", "saveWorkgroupQueue", "", "workgroupQueue", "deleteWorkgroupQueue", "workgroupId", "", "isWorkGroupInQueue", "", "isWorkGroupRejoined", "getWorkgroupQueueList", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nWorkgroupQueueLocalDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkgroupQueueLocalDataSource.kt\ncom/go/disney/disneycruise/chat/data/repository/Sources/WorkgroupQueueLocalDataSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
public final class WorkgroupQueueLocalDataSource {
    private final ChatDatabase chatDatabase;
    private final DatabaseExceptionHandler dbExceptionHandler;

    @Inject
    public WorkgroupQueueLocalDataSource(ChatDatabase chatDatabase, ChatMetricsAnalytics chatMetricsAnalytics) {
        Intrinsics.checkNotNullParameter(chatDatabase, "chatDatabase");
        Intrinsics.checkNotNullParameter(chatMetricsAnalytics, "chatMetricsAnalytics");
        this.chatDatabase = chatDatabase;
        this.dbExceptionHandler = new DatabaseExceptionHandler("WorkgroupQueueLocalDS", chatMetricsAnalytics);
    }

    public final LiveData<List<WorkgroupQueue>> getWorkgroupQueueLiveData() {
        return this.chatDatabase.workgroupQueue().getWorkgroupQueueListLiveData();
    }

    public final void saveWorkgroupQueue(final WorkgroupQueue workgroupQueue) {
        Intrinsics.checkNotNullParameter(workgroupQueue, "workgroupQueue");
        this.dbExceptionHandler.runSafely("saveWorkgroupQueue", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.WorkgroupQueueLocalDataSource$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                WorkgroupQueueLocalDataSource.saveWorkgroupQueue$lambda$0(this.f$0, workgroupQueue);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveWorkgroupQueue$lambda$0(WorkgroupQueueLocalDataSource workgroupQueueLocalDataSource, WorkgroupQueue workgroupQueue) {
        workgroupQueueLocalDataSource.chatDatabase.workgroupQueue().insert(workgroupQueue);
    }

    public final void deleteWorkgroupQueue(final String workgroupId) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        this.dbExceptionHandler.runSafely("deleteWorkgroupQueue", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.WorkgroupQueueLocalDataSource$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WorkgroupQueueLocalDataSource.deleteWorkgroupQueue$lambda$1(this.f$0, workgroupId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteWorkgroupQueue$lambda$1(WorkgroupQueueLocalDataSource workgroupQueueLocalDataSource, String str) {
        workgroupQueueLocalDataSource.chatDatabase.workgroupQueue().deleteWorkgroupQueue(str);
    }

    public final boolean isWorkGroupInQueue(final String workgroupId) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        Boolean bool = (Boolean) this.dbExceptionHandler.querySafely("isWorkGroupInQueue", Boolean.FALSE, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.WorkgroupQueueLocalDataSource$$ExternalSyntheticLambda4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return WorkgroupQueueLocalDataSource.isWorkGroupInQueue$lambda$3(this.f$0, workgroupId);
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean isWorkGroupInQueue$lambda$3(WorkgroupQueueLocalDataSource workgroupQueueLocalDataSource, String str) {
        return Boolean.valueOf(workgroupQueueLocalDataSource.chatDatabase.workgroupQueue().getWorkgroupQueue(str) != null);
    }

    public final boolean isWorkGroupRejoined(final String workgroupId) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        Boolean bool = (Boolean) this.dbExceptionHandler.querySafely("isWorkGroupRejoined", Boolean.FALSE, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.WorkgroupQueueLocalDataSource$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return WorkgroupQueueLocalDataSource.isWorkGroupRejoined$lambda$5(this.f$0, workgroupId);
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean isWorkGroupRejoined$lambda$5(WorkgroupQueueLocalDataSource workgroupQueueLocalDataSource, String str) {
        WorkgroupQueue workgroupQueue = workgroupQueueLocalDataSource.chatDatabase.workgroupQueue().getWorkgroupQueue(str);
        return Boolean.valueOf(workgroupQueue != null ? workgroupQueue.getRejoined() : false);
    }

    public final List<WorkgroupQueue> getWorkgroupQueueList() {
        List<WorkgroupQueue> list = (List) this.dbExceptionHandler.querySafely("getWorkgroupQueueList", CollectionsKt.emptyList(), new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.WorkgroupQueueLocalDataSource$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return WorkgroupQueueLocalDataSource.getWorkgroupQueueList$lambda$6(this.f$0);
            }
        });
        return list == null ? CollectionsKt.emptyList() : list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getWorkgroupQueueList$lambda$6(WorkgroupQueueLocalDataSource workgroupQueueLocalDataSource) {
        return workgroupQueueLocalDataSource.chatDatabase.workgroupQueue().getWorkgroupQueueList();
    }
}
