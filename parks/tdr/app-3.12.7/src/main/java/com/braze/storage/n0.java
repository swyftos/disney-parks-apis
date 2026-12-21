package com.braze.storage;

import Xa.L;
import com.braze.storage.n0;
import com.braze.support.BrazeLogger;
import p275v0.InterfaceC5348h;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n0 extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f24707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0.f.a f24709d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(DataStoreProvider dataStoreProvider, Object obj, z0.f.a aVar, Ca.e eVar) {
        super(2, eVar);
        this.f24707b = dataStoreProvider;
        this.f24708c = obj;
        this.f24709d = aVar;
    }

    public static final String a(String str) {
        return str;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new n0(this.f24707b, this.f24708c, this.f24709d, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((n0) create((L) obj, (Ca.e) obj2)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i10 = this.f24706a;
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
            final Object obj2 = this.f24708c;
            final z0.f.a aVar = this.f24709d;
            BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Ka.a() { // from class: a3.S1
                @Override // Ka.a
                public final Object invoke() {
                    return n0.a(obj2, aVar);
                }
            }, 12, (Object) null);
            InterfaceC5348h dataStore = this.f24707b.getDataStore();
            m0 m0Var = new m0(this.f24709d, this.f24708c, null);
            this.f24706a = 1;
            Object objA = p327z0.j.a(dataStore, m0Var, this);
            return objA == objF ? objF : objA;
        } catch (Exception e10) {
            final String str = "Failed to write data:" + this.f24708c + " for key: " + this.f24709d.getName() + ".";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.T1
                @Override // Ka.a
                public final Object invoke() {
                    return n0.a(str);
                }
            }, 8, (Object) null);
            this.f24707b.publishException(str, e10);
            return G.f62060a;
        }
    }

    public static final String a(Object obj, z0.f.a aVar) {
        return "Writing data:" + obj + " for key: " + aVar.getName() + ".";
    }
}
