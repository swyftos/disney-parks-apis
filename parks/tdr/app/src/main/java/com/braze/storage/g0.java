package com.braze.storage;

import com.braze.storage.g0;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g0 extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f15167b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(DataStoreProvider dataStoreProvider, Ca.e eVar) {
        super(2, eVar);
        this.f15167b = dataStoreProvider;
    }

    public static final String a(String str) {
        return str;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new g0(this.f15167b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new g0(this.f15167b, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object objF = Da.b.f();
        int i5 = this.f15166a;
        try {
            if (i5 == 0) {
                za.s.b(obj);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.o1
                    public final Object invoke() {
                        return g0.a();
                    }
                }, 12, (Object) null);
                ab.d data = this.f15167b.getDataStore().getData();
                this.f15166a = 1;
                obj = ab.f.k(data, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
            }
            return ((A0.f) obj).a();
        } catch (Exception e5) {
            final String str = "Failed to read all data from DataStore";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.p1
                public final Object invoke() {
                    return g0.a(str);
                }
            }, 8, (Object) null);
            this.f15167b.publishException("Failed to read all data from DataStore", e5);
            return M.h();
        }
    }

    public static final String a() {
        return "Reading all data from DataStore.";
    }
}
