package com.braze.storage;

import com.braze.storage.u;
import com.braze.support.BrazeLogger;
import p275v0.InterfaceC5348h;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class u extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f24785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0.f.a f24786c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(DataStoreProvider dataStoreProvider, z0.f.a aVar, Ca.e eVar) {
        super(2, eVar);
        this.f24785b = dataStoreProvider;
        this.f24786c = aVar;
    }

    public static final String a(String str) {
        return str;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new u(this.f24785b, this.f24786c, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new u(this.f24785b, this.f24786c, (Ca.e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i10 = this.f24784a;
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
            final z0.f.a aVar = this.f24786c;
            BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Ka.a() { // from class: a3.Z2
                @Override // Ka.a
                public final Object invoke() {
                    return u.a(aVar);
                }
            }, 12, (Object) null);
            InterfaceC5348h dataStore = this.f24785b.getDataStore();
            t tVar = new t(this.f24786c, null);
            this.f24784a = 1;
            Object objA = p327z0.j.a(dataStore, tVar, this);
            return objA == objF ? objF : objA;
        } catch (Exception e10) {
            final String str = "Failed to clear data for key: " + this.f24786c + ".";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.a3
                @Override // Ka.a
                public final Object invoke() {
                    return u.a(str);
                }
            }, 8, (Object) null);
            this.f24785b.publishException(str, e10);
            return G.f62060a;
        }
    }

    public static final String a(z0.f.a aVar) {
        return "Clearing all data for key: " + aVar + ".";
    }
}
