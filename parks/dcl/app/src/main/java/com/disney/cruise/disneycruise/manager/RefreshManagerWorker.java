package com.disney.cruise.disneycruise.manager;

import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RefreshManagerWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/RefreshManagerWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "", "status", "", "notifyContentRefreshStatus", "(I)V", "notifyChargingPrivilegesResult", "Landroidx/work/ListenableWorker$Result;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executionMode", "executeRefreshManager", "checkChargingPrivileges", "()V", "Landroidx/localbroadcastmanager/content/LocalBroadcastManager;", "broadcastManager", "Landroidx/localbroadcastmanager/content/LocalBroadcastManager;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefreshManagerWorker extends CoroutineWorker {
    private final LocalBroadcastManager broadcastManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshManagerWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(localBroadcastManager, "getInstance(...)");
        this.broadcastManager = localBroadcastManager;
    }

    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        executeRefreshManager(getInputData().getInt("executionMode", 1));
        checkChargingPrivileges();
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
        return resultSuccess;
    }

    public final void executeRefreshManager(int executionMode) {
        RefreshManager.getInstance().execute(executionMode, new RefreshManager.Callback() { // from class: com.disney.cruise.disneycruise.manager.RefreshManagerWorker.executeRefreshManager.1
            @Override // com.disney.cruise.disneycruise.manager.RefreshManager.Callback
            public void onExecutionStarted() {
                RefreshManagerWorker.this.notifyContentRefreshStatus(0);
            }

            @Override // com.disney.cruise.disneycruise.manager.RefreshManager.Callback
            public void onExecutionSuccessful() {
                RefreshManagerWorker.this.notifyContentRefreshStatus(1);
            }

            @Override // com.disney.cruise.disneycruise.manager.RefreshManager.Callback
            public void onExecutionFailure() {
                RefreshManagerWorker.this.notifyContentRefreshStatus(2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyContentRefreshStatus(int status) {
        Intent intent = new Intent("dcl.intent.action.DATA_REFRESH_EXECUTED");
        intent.putExtra("executionStatus", status);
        this.broadcastManager.sendBroadcast(intent);
    }

    public final void checkChargingPrivileges() {
        ChargingPrivilegesManager.getInstance().execute(new ChargingPrivilegesManager.Callback() { // from class: com.disney.cruise.disneycruise.manager.RefreshManagerWorker.checkChargingPrivileges.1
            @Override // com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager.Callback
            public void onExecutionSuccessful() {
                RefreshManagerWorker.this.notifyChargingPrivilegesResult(1);
            }

            @Override // com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager.Callback
            public void onExecutionFailure() {
                RefreshManagerWorker.this.notifyChargingPrivilegesResult(2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyChargingPrivilegesResult(int status) {
        Intent intent = new Intent("dcl.intent.action.CHECK_CHARGING_PRIVILEGES_EXECUTED");
        intent.putExtra("executionStatus", status);
        this.broadcastManager.sendBroadcast(intent);
    }
}
