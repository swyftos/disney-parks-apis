package com.braze;

import Ca.e;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.storage.n3;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d0 extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f14331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NotificationSubscriptionType f14332b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(BrazeUser brazeUser, NotificationSubscriptionType notificationSubscriptionType, e eVar) {
        super(2, eVar);
        this.f14331a = brazeUser;
        this.f14332b = notificationSubscriptionType;
    }

    public final e create(Object obj, e eVar) {
        return new d0(this.f14331a, this.f14332b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new d0(this.f14331a, this.f14332b, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        String key;
        Da.b.f();
        za.s.b(obj);
        n3 n3Var = this.f14331a.userCache;
        NotificationSubscriptionType notificationSubscriptionType = this.f14332b;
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
            n3Var.c("email_subscribe", key);
        }
        return G.a;
    }
}
