package com.braze;

import Ca.e;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.storage.n3;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l0 extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f24003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NotificationSubscriptionType f24004b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(BrazeUser brazeUser, NotificationSubscriptionType notificationSubscriptionType, e eVar) {
        super(2, eVar);
        this.f24003a = brazeUser;
        this.f24004b = notificationSubscriptionType;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final e create(Object obj, e eVar) {
        return new l0(this.f24003a, this.f24004b, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new l0(this.f24003a, this.f24004b, (e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        String key;
        Da.b.f();
        p337za.s.b(obj);
        n3 n3Var = this.f24003a.userCache;
        NotificationSubscriptionType notificationSubscriptionType = this.f24004b;
        synchronized (n3Var) {
            if (notificationSubscriptionType != null) {
                try {
                    key = notificationSubscriptionType.getKey();
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                key = null;
            }
            n3Var.c("push_subscribe", key);
        }
        return G.f62060a;
    }
}
