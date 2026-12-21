package com.urbanairship.android.framework.proxy;

import android.content.Context;
import com.urbanairship.android.framework.proxy.proxies.AirshipProxy;
import com.urbanairship.android.framework.proxy.proxies.SuspendingPredicate;
import com.urbanairship.push.PushMessage;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
final class BaseAutopilot$onAirshipReady$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ PushMessage $message;
    final /* synthetic */ ProxyStore $proxyStore;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseAutopilot$onAirshipReady$3$1(PushMessage pushMessage, Context context, ProxyStore proxyStore, Continuation continuation) {
        super(2, continuation);
        this.$message = pushMessage;
        this.$context = context;
        this.$proxyStore = proxyStore;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseAutopilot$onAirshipReady$3$1(this.$message, this.$context, this.$proxyStore, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object obj2;
        SuspendingPredicate<Map<String, Object>> foregroundNotificationDisplayPredicate;
        boolean zIsForegroundNotificationsEnabled;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            zIsForegroundNotificationsEnabled = ((Boolean) obj).booleanValue();
            return Boxing.boxBoolean(zIsForegroundNotificationsEnabled);
        }
        ResultKt.throwOnFailure(obj);
        Function2<PushMessage, Continuation<? super AirshipPluginOverride<Boolean>>, Object> onShouldDisplayForegroundNotification = AirshipPluginExtensions.INSTANCE.getOnShouldDisplayForegroundNotification();
        if (onShouldDisplayForegroundNotification != null) {
            PushMessage pushMessage = this.$message;
            this.label = 1;
            obj = onShouldDisplayForegroundNotification.invoke(pushMessage, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            obj2 = AirshipPluginOverride.UseDefault.INSTANCE;
        }
        if (obj2 instanceof AirshipPluginOverride.Override) {
            zIsForegroundNotificationsEnabled = ((Boolean) ((AirshipPluginOverride.Override) obj2).getResult()).booleanValue();
        } else {
            if (obj2 instanceof AirshipPluginOverride.UseDefault) {
                throw new NoWhenBranchMatchedException();
            }
            foregroundNotificationDisplayPredicate = AirshipProxy.INSTANCE.shared(this.$context).getPush().getForegroundNotificationDisplayPredicate();
            if (foregroundNotificationDisplayPredicate != null) {
                Map<String, Object> mapNotificationMap$default = Utils.notificationMap$default(Utils.INSTANCE, this.$message, null, null, 6, null);
                this.label = 2;
                obj = foregroundNotificationDisplayPredicate.apply(mapNotificationMap$default, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zIsForegroundNotificationsEnabled = ((Boolean) obj).booleanValue();
            } else {
                zIsForegroundNotificationsEnabled = this.$proxyStore.isForegroundNotificationsEnabled();
            }
        }
        return Boxing.boxBoolean(zIsForegroundNotificationsEnabled);
        obj2 = (AirshipPluginOverride) obj;
        if (obj2 == null) {
            obj2 = AirshipPluginOverride.UseDefault.INSTANCE;
        }
        if (obj2 instanceof AirshipPluginOverride.Override) {
            zIsForegroundNotificationsEnabled = ((Boolean) ((AirshipPluginOverride.Override) obj2).getResult()).booleanValue();
        } else {
            if (obj2 instanceof AirshipPluginOverride.UseDefault) {
                throw new NoWhenBranchMatchedException();
            }
            foregroundNotificationDisplayPredicate = AirshipProxy.INSTANCE.shared(this.$context).getPush().getForegroundNotificationDisplayPredicate();
            if (foregroundNotificationDisplayPredicate != null) {
                Map<String, Object> mapNotificationMap$default2 = Utils.notificationMap$default(Utils.INSTANCE, this.$message, null, null, 6, null);
                this.label = 2;
                obj = foregroundNotificationDisplayPredicate.apply(mapNotificationMap$default2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zIsForegroundNotificationsEnabled = ((Boolean) obj).booleanValue();
            } else {
                zIsForegroundNotificationsEnabled = this.$proxyStore.isForegroundNotificationsEnabled();
            }
        }
        return Boxing.boxBoolean(zIsForegroundNotificationsEnabled);
    }
}
