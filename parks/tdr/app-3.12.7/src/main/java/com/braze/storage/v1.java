package com.braze.storage;

import Xa.L;
import com.braze.storage.v1;
import com.braze.support.BrazeLogger;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class v1 extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ka.a f24800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w1 f24801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f24802d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(Ka.a aVar, w1 w1Var, String str, Ca.e eVar) {
        super(2, eVar);
        this.f24800b = aVar;
        this.f24801c = w1Var;
        this.f24802d = str;
    }

    public static final String a(String str) {
        return "Failed to " + str;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        v1 v1Var = new v1(this.f24800b, this.f24801c, this.f24802d, eVar);
        v1Var.f24799a = obj;
        return v1Var;
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((v1) create((L) obj, (Ca.e) obj2)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        L l10 = (L) this.f24799a;
        try {
            this.f24800b.invoke();
        } catch (Exception e10) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.E;
            final String str = this.f24802d;
            BrazeLogger.brazelog$default(brazeLogger, (Object) l10, priority, (Throwable) e10, false, new Ka.a() { // from class: a3.m3
                @Override // Ka.a
                public final Object invoke() {
                    return v1.a(str);
                }
            }, 4, (Object) null);
            this.f24801c.a(e10);
        }
        return G.f62060a;
    }
}
