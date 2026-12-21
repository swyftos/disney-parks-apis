package com.braze.storage;

import com.braze.storage.w;
import com.braze.support.BrazeLogger;
import p275v0.InterfaceC5348h;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class w extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f24805b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(DataStoreProvider dataStoreProvider, Ca.e eVar) {
        super(2, eVar);
        this.f24805b = dataStoreProvider;
    }

    public static final String a(String str) {
        return str;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new w(this.f24805b, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new w(this.f24805b, (Ca.e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i10 = this.f24804a;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
                return obj;
            }
            p337za.s.b(obj);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.n3
                @Override // Ka.a
                public final Object invoke() {
                    return w.a();
                }
            }, 12, (Object) null);
            InterfaceC5348h dataStore = this.f24805b.getDataStore();
            v vVar = new v(null);
            this.f24804a = 1;
            Object objA = p327z0.j.a(dataStore, vVar, this);
            return objA == objF ? objF : objA;
        } catch (Exception e10) {
            final String str = "Failed to clear all data in file.";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.o3
                @Override // Ka.a
                public final Object invoke() {
                    return w.a(str);
                }
            }, 8, (Object) null);
            this.f24805b.publishException("Failed to clear all data in file.", e10);
            return G.f62060a;
        }
    }

    public static final String a() {
        return "Clearing all data in file.";
    }
}
