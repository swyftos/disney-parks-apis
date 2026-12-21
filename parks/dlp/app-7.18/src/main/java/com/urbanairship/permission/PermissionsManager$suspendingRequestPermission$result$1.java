package com.urbanairship.permission;

import androidx.core.util.Consumer;
import com.urbanairship.UALog;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class PermissionsManager$suspendingRequestPermission$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $enableAirshipUsageOnGrant;
    final /* synthetic */ Permission $permission;
    Object L$0;
    int label;
    final /* synthetic */ PermissionsManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PermissionsManager$suspendingRequestPermission$result$1(PermissionsManager permissionsManager, Permission permission, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = permissionsManager;
        this.$permission = permission;
        this.$enableAirshipUsageOnGrant = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PermissionsManager$suspendingRequestPermission$result$1(this.this$0, this.$permission, this.$enableAirshipUsageOnGrant, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PermissionsManager$suspendingRequestPermission$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8 A[LOOP:0: B:32:0x00d2->B:34:0x00d8, LOOP_END] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flow;
        final PermissionRequestResult permissionRequestResult;
        Permission permission;
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flow = (Flow) this.L$0;
            ResultKt.throwOnFailure(obj);
            permissionRequestResult = (PermissionRequestResult) obj;
            PermissionsManager permissionsManager = this.this$0;
            Permission permission2 = this.$permission;
            PermissionStatus permissionStatus = permissionRequestResult.getPermissionStatus();
            Intrinsics.checkNotNullExpressionValue(permissionStatus, "getPermissionStatus(...)");
            permissionsManager.updatePermissionStatus(permission2, permissionStatus);
            if (Intrinsics.areEqual(this.this$0.pendingRequestResults.get(this.$permission), flow)) {
                this.this$0.pendingRequestResults.remove(this.$permission);
            }
            final Permission permission3 = this.$permission;
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.permission.PermissionsManager$suspendingRequestPermission$result$1.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Permission " + permission3 + " request result: " + permissionRequestResult;
                }
            }, 1, (Object) null);
            if (permissionRequestResult.getPermissionStatus() == PermissionStatus.GRANTED && this.$enableAirshipUsageOnGrant) {
                List list = this.this$0.airshipEnablers;
                permission = this.$permission;
                it = list.iterator();
                while (it.hasNext()) {
                    ((Consumer) it.next()).accept(permission);
                }
            }
            return permissionRequestResult;
        }
        ResultKt.throwOnFailure(obj);
        PermissionDelegate delegate = this.this$0.getDelegate(this.$permission);
        if (delegate != null) {
            Flow flow2 = (Flow) this.this$0.pendingRequestResults.get(this.$permission);
            if (flow2 != null) {
                this.label = 1;
                obj = FlowKt.first(flow2, this);
                return obj == coroutine_suspended ? coroutine_suspended : obj;
            }
            final Permission permission4 = this.$permission;
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.permission.PermissionsManager$suspendingRequestPermission$result$1.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Requesting permission for " + permission4;
                }
            }, 1, (Object) null);
            Flow flowRequestPermissionFlow = PermissionsManagerKt.requestPermissionFlow(delegate, this.this$0.context, this.this$0.permissionsScope);
            this.this$0.pendingRequestResults.put(this.$permission, flowRequestPermissionFlow);
            this.L$0 = flowRequestPermissionFlow;
            this.label = 2;
            Object objFirst = FlowKt.first(flowRequestPermissionFlow, this);
            if (objFirst == coroutine_suspended) {
                return coroutine_suspended;
            }
            flow = flowRequestPermissionFlow;
            obj = objFirst;
            permissionRequestResult = (PermissionRequestResult) obj;
            PermissionsManager permissionsManager2 = this.this$0;
            Permission permission5 = this.$permission;
            PermissionStatus permissionStatus2 = permissionRequestResult.getPermissionStatus();
            Intrinsics.checkNotNullExpressionValue(permissionStatus2, "getPermissionStatus(...)");
            permissionsManager2.updatePermissionStatus(permission5, permissionStatus2);
            if (Intrinsics.areEqual(this.this$0.pendingRequestResults.get(this.$permission), flow)) {
                this.this$0.pendingRequestResults.remove(this.$permission);
            }
            final Permission permission6 = this.$permission;
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.permission.PermissionsManager$suspendingRequestPermission$result$1.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Permission " + permission6 + " request result: " + permissionRequestResult;
                }
            }, 1, (Object) null);
            if (permissionRequestResult.getPermissionStatus() == PermissionStatus.GRANTED) {
                List list2 = this.this$0.airshipEnablers;
                permission = this.$permission;
                it = list2.iterator();
                while (it.hasNext()) {
                    ((Consumer) it.next()).accept(permission);
                }
            }
            return permissionRequestResult;
        }
        return PermissionRequestResult.notDetermined();
    }
}
