package com.braze.storage;

import com.braze.storage.g0;
import com.braze.support.BrazeLogger;
import p144kotlin.collections.M;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g0 extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f24645b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(DataStoreProvider dataStoreProvider, Ca.e eVar) {
        super(2, eVar);
        this.f24645b = dataStoreProvider;
    }

    public static final String a(String str) {
        return str;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new g0(this.f24645b, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new g0(this.f24645b, (Ca.e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i10 = this.f24644a;
        try {
            if (i10 == 0) {
                p337za.s.b(obj);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.o1
                    @Override // Ka.a
                    public final Object invoke() {
                        return g0.a();
                    }
                }, 12, (Object) null);
                p012ab.d data = this.f24645b.getDataStore().getData();
                this.f24644a = 1;
                obj = p012ab.f.k(data, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
            }
            return ((p327z0.f) obj).a();
        } catch (Exception e10) {
            final String str = "Failed to read all data from DataStore";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.p1
                @Override // Ka.a
                public final Object invoke() {
                    return g0.a(str);
                }
            }, 8, (Object) null);
            this.f24645b.publishException("Failed to read all data from DataStore", e10);
            return M.h();
        }
    }

    public static final String a() {
        return "Reading all data from DataStore.";
    }
}
