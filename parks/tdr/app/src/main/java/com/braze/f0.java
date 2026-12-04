package com.braze;

import Ca.e;
import com.braze.enums.Gender;
import com.braze.storage.n3;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f0 extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f14492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Gender f14493b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(BrazeUser brazeUser, Gender gender, e eVar) {
        super(2, eVar);
        this.f14492a = brazeUser;
        this.f14493b = gender;
    }

    public final e create(Object obj, e eVar) {
        return new f0(this.f14492a, this.f14493b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new f0(this.f14492a, this.f14493b, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        String key;
        Da.b.f();
        za.s.b(obj);
        n3 n3Var = this.f14492a.userCache;
        Gender gender = this.f14493b;
        synchronized (n3Var) {
            if (gender != null) {
                try {
                    key = gender.getKey();
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                key = null;
            }
            n3Var.c("gender", key);
        }
        return G.a;
    }
}
