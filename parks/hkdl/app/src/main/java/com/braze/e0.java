package com.braze;

import com.braze.enums.NotificationSubscriptionType;
import com.braze.storage.u1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e0 extends SuspendLambda implements Function2 {
    public final /* synthetic */ BrazeUser a;
    public final /* synthetic */ NotificationSubscriptionType b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(BrazeUser brazeUser, NotificationSubscriptionType notificationSubscriptionType, Continuation continuation) {
        super(2, continuation);
        this.a = brazeUser;
        this.b = notificationSubscriptionType;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.a, this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new e0(this.a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        String key;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        u1 u1Var = this.a.userCache;
        NotificationSubscriptionType notificationSubscriptionType = this.b;
        synchronized (u1Var) {
            if (notificationSubscriptionType != null) {
                try {
                    key = notificationSubscriptionType.getKey();
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                key = null;
            }
            u1Var.c("email_subscribe", key);
        }
        return Unit.INSTANCE;
    }
}
