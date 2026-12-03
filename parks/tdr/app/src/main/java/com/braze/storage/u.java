package com.braze.storage;

import ab.InterfaceC1437h;
import com.braze.storage.u;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f15307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A0.f.a f15308c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(DataStoreProvider dataStoreProvider, A0.f.a aVar, Ca.e eVar) {
        super(2, eVar);
        this.f15307b = dataStoreProvider;
        this.f15308c = aVar;
    }

    public static final String a(String str) {
        return str;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new u(this.f15307b, this.f15308c, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new u(this.f15307b, this.f15308c, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object objF = Da.b.f();
        int i5 = this.f15306a;
        try {
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
                return obj;
            }
            za.s.b(obj);
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            String tag = DataStoreProvider.INSTANCE.getTAG();
            BrazeLogger.Priority priority = BrazeLogger.Priority.V;
            final A0.f.a aVar = this.f15308c;
            BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Ka.a() { // from class: b3.Z2
                public final Object invoke() {
                    return u.a(aVar);
                }
            }, 12, (Object) null);
            InterfaceC1437h dataStore = this.f15307b.getDataStore();
            t tVar = new t(this.f15308c, null);
            this.f15306a = 1;
            Object objA = A0.j.a(dataStore, tVar, this);
            return objA == objF ? objF : objA;
        } catch (Exception e5) {
            final String str = "Failed to clear data for key: " + this.f15308c + ".";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.a3
                public final Object invoke() {
                    return u.a(str);
                }
            }, 8, (Object) null);
            this.f15307b.publishException(str, e5);
            return G.a;
        }
    }

    public static final String a(A0.f.a aVar) {
        return "Clearing all data for key: " + aVar + ".";
    }
}
