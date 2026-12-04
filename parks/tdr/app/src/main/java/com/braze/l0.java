package com.braze;

import Ca.e;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.storage.n3;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l0 extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f14525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NotificationSubscriptionType f14526b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(BrazeUser brazeUser, NotificationSubscriptionType notificationSubscriptionType, e eVar) {
        super(2, eVar);
        this.f14525a = brazeUser;
        this.f14526b = notificationSubscriptionType;
    }

    public final e create(Object obj, e eVar) {
        return new l0(this.f14525a, this.f14526b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new l0(this.f14525a, this.f14526b, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        String key;
        Da.b.f();
        za.s.b(obj);
        n3 n3Var = this.f14525a.userCache;
        NotificationSubscriptionType notificationSubscriptionType = this.f14526b;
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
        return G.a;
    }
}
