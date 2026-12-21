package com.braze.storage;

import Xa.L;
import com.braze.storage.s;
import com.braze.support.BrazeLogger;
import java.util.Map;
import java.util.Set;
import p275v0.InterfaceC5348h;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class s extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f24765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f24766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f24767d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(DataStoreProvider dataStoreProvider, Map map, Set set, Ca.e eVar) {
        super(2, eVar);
        this.f24765b = dataStoreProvider;
        this.f24766c = map;
        this.f24767d = set;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new s(this.f24765b, this.f24766c, this.f24767d, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((s) create((L) obj, (Ca.e) obj2)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i10 = this.f24764a;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
                return obj;
            }
            p337za.s.b(obj);
            InterfaceC5348h dataStore = this.f24765b.getDataStore();
            r rVar = new r(this.f24767d, this.f24766c, null);
            this.f24764a = 1;
            Object objA = p327z0.j.a(dataStore, rVar, this);
            return objA == objF ? objF : objA;
        } catch (Exception e10) {
            final String str = "Failed to perform batch update with updates:" + this.f24766c + " and removals:" + this.f24767d;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.R2
                @Override // Ka.a
                public final Object invoke() {
                    return s.a(str);
                }
            }, 8, (Object) null);
            this.f24765b.publishException(str, e10);
            return G.f62060a;
        }
    }

    public static final String a(String str) {
        return str;
    }
}
