package com.urbanairship.push;

import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionPromptFallback;
import com.urbanairship.permission.PermissionRequestResult;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.permission.PermissionsManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.urbanairship.push.-PushManagerExtensions, reason: invalid class name */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0006\u001a\u00020\u0007*\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\n\"\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000b"}, d2 = {"pushNotificationStatusFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/urbanairship/push/PushNotificationStatus;", "Lcom/urbanairship/push/PushManager;", "getPushNotificationStatusFlow", "(Lcom/urbanairship/push/PushManager;)Lkotlinx/coroutines/flow/StateFlow;", "enableUserNotifications", "", "promptFallback", "Lcom/urbanairship/permission/PermissionPromptFallback;", "(Lcom/urbanairship/push/PushManager;Lcom/urbanairship/permission/PermissionPromptFallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "urbanairship-core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-PushManagerExtensions")
public final class PushManagerExtensions {

    /* JADX INFO: renamed from: com.urbanairship.push.-PushManagerExtensions$enableUserNotifications$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return PushManagerExtensions.enableUserNotifications(null, null, this);
        }
    }

    @NotNull
    public static final StateFlow<PushNotificationStatus> getPushNotificationStatusFlow(@NotNull PushManager pushManager) {
        Intrinsics.checkNotNullParameter(pushManager, "<this>");
        return pushManager.getStatusObserver().getPushNotificationStatusFlow();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public static final Object enableUserNotifications(@NotNull PushManager pushManager, @NotNull PermissionPromptFallback permissionPromptFallback, @NotNull Continuation<? super Boolean> continuation) {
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objSuspendingRequestPermission$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSuspendingRequestPermission$default);
            pushManager.getPreferenceDataStore().put(PushManager.USER_NOTIFICATIONS_ENABLED_KEY, true);
            PermissionsManager permissionsManager = pushManager.getPermissionsManager();
            Permission permission = Permission.DISPLAY_NOTIFICATIONS;
            anonymousClass2.L$0 = pushManager;
            anonymousClass2.label = 1;
            objSuspendingRequestPermission$default = PermissionsManager.suspendingRequestPermission$default(permissionsManager, permission, false, permissionPromptFallback, anonymousClass2, 2, null);
            if (objSuspendingRequestPermission$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pushManager = (PushManager) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objSuspendingRequestPermission$default);
        }
        pushManager.updateStatusObserver();
        return Boxing.boxBoolean(((PermissionRequestResult) objSuspendingRequestPermission$default).getPermissionStatus() == PermissionStatus.GRANTED);
    }

    public static /* synthetic */ Object enableUserNotifications$default(PushManager pushManager, PermissionPromptFallback permissionPromptFallback, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            permissionPromptFallback = PermissionPromptFallback.None.INSTANCE;
        }
        return enableUserNotifications(pushManager, permissionPromptFallback, continuation);
    }
}
