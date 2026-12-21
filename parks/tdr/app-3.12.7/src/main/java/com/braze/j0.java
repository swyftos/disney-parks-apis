package com.braze;

import Ca.e;
import Xa.L;
import com.braze.storage.n3;
import com.braze.support.BrazeLogger;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class j0 extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f23998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f23999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24000c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(BrazeUser brazeUser, String str, e eVar) {
        super(2, eVar);
        this.f23999b = brazeUser;
        this.f24000c = str;
    }

    public static final String a(String str) {
        return "Successfully set LINE ID: " + str + ".";
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final e create(Object obj, e eVar) {
        j0 j0Var = new j0(this.f23999b, this.f24000c, eVar);
        j0Var.f23998a = obj;
        return j0Var;
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j0) create((L) obj, (e) obj2)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        L l10 = (L) this.f23998a;
        n3 n3Var = this.f23999b.userCache;
        String str = this.f24000c;
        synchronized (n3Var) {
            n3Var.c("native_line_id", str);
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.W;
        final String str2 = this.f24000c;
        BrazeLogger.brazelog$default(brazeLogger, (Object) l10, priority, (Throwable) null, false, new Ka.a() { // from class: B2.t3
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.j0.a(str2);
            }
        }, 6, (Object) null);
        return G.f62060a;
    }
}
