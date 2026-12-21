package com.braze.storage;

import Xa.L;
import com.braze.storage.f0;
import com.braze.support.BrazeLogger;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f0 extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f24637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0.f.a f24638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24639d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(DataStoreProvider dataStoreProvider, z0.f.a aVar, Object obj, Ca.e eVar) {
        super(2, eVar);
        this.f24637b = dataStoreProvider;
        this.f24638c = aVar;
        this.f24639d = obj;
    }

    public static final String a(String str) {
        return str;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new f0(this.f24637b, this.f24638c, this.f24639d, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f0) create((L) obj, (Ca.e) obj2)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i10 = this.f24636a;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
                return obj;
            }
            p337za.s.b(obj);
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            String tag = DataStoreProvider.INSTANCE.getTAG();
            BrazeLogger.Priority priority = BrazeLogger.Priority.V;
            final z0.f.a aVar = this.f24638c;
            BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Ka.a() { // from class: a3.m1
                @Override // Ka.a
                public final Object invoke() {
                    return f0.a(aVar);
                }
            }, 12, (Object) null);
            e0 e0Var = new e0(this.f24637b.getDataStore().getData(), this.f24638c, this.f24639d);
            this.f24636a = 1;
            Object objK = p012ab.f.k(e0Var, this);
            return objK == objF ? objF : objK;
        } catch (Exception e10) {
            final String str = "Failed to read data for key: " + this.f24638c.getName() + ". Using default value: " + this.f24639d + ".";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.n1
                @Override // Ka.a
                public final Object invoke() {
                    return f0.a(str);
                }
            }, 8, (Object) null);
            this.f24637b.publishException(str, e10);
            return this.f24639d;
        }
    }

    public static final String a(z0.f.a aVar) {
        return "Reading data for key: " + aVar.getName() + ".";
    }
}
