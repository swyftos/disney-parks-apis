package com.braze;

import Ca.e;
import com.braze.enums.Gender;
import com.braze.storage.n3;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f0 extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f23970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Gender f23971b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(BrazeUser brazeUser, Gender gender, e eVar) {
        super(2, eVar);
        this.f23970a = brazeUser;
        this.f23971b = gender;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final e create(Object obj, e eVar) {
        return new f0(this.f23970a, this.f23971b, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new f0(this.f23970a, this.f23971b, (e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        String key;
        Da.b.f();
        p337za.s.b(obj);
        n3 n3Var = this.f23970a.userCache;
        Gender gender = this.f23971b;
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
        return G.f62060a;
    }
}
