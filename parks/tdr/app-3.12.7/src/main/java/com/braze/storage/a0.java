package com.braze.storage;

import com.braze.storage.a0;
import com.braze.support.BrazeLogger;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a0 extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f24592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0.f.a f24593c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(DataStoreProvider dataStoreProvider, z0.f.a aVar, Ca.e eVar) {
        super(2, eVar);
        this.f24592b = dataStoreProvider;
        this.f24593c = aVar;
    }

    public static final String a(String str) {
        return str;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new a0(this.f24592b, this.f24593c, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new a0(this.f24592b, this.f24593c, (Ca.e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i10 = this.f24591a;
        boolean z10 = false;
        try {
            if (i10 == 0) {
                p337za.s.b(obj);
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                String tag = DataStoreProvider.INSTANCE.getTAG();
                BrazeLogger.Priority priority = BrazeLogger.Priority.V;
                final z0.f.a aVar = this.f24593c;
                BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Ka.a() { // from class: a3.B0
                    @Override // Ka.a
                    public final Object invoke() {
                        return a0.a(aVar);
                    }
                }, 12, (Object) null);
                z zVar = new z(this.f24592b.getDataStore().getData(), this.f24593c);
                this.f24591a = 1;
                obj = p012ab.f.l(zVar, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
            }
            if (obj != null) {
                z10 = true;
            }
        } catch (Exception e10) {
            final String str = "Failed to check if data store contains key: " + this.f24593c.getName() + ". Using default value: false.";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.C0
                @Override // Ka.a
                public final Object invoke() {
                    return a0.a(str);
                }
            }, 8, (Object) null);
            this.f24592b.publishException(str, e10);
        }
        return p144kotlin.coroutines.jvm.internal.b.a(z10);
    }

    public static final String a(z0.f.a aVar) {
        return "Checking if data store contains data for key: " + aVar.getName() + ".";
    }
}
