package com.braze.storage;

import ab.InterfaceC1437h;
import com.braze.storage.w;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class w extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f15327b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(DataStoreProvider dataStoreProvider, Ca.e eVar) {
        super(2, eVar);
        this.f15327b = dataStoreProvider;
    }

    public static final String a(String str) {
        return str;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new w(this.f15327b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new w(this.f15327b, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object objF = Da.b.f();
        int i5 = this.f15326a;
        try {
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
                return obj;
            }
            za.s.b(obj);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.n3
                public final Object invoke() {
                    return w.a();
                }
            }, 12, (Object) null);
            InterfaceC1437h dataStore = this.f15327b.getDataStore();
            v vVar = new v(null);
            this.f15326a = 1;
            Object objA = A0.j.a(dataStore, vVar, this);
            return objA == objF ? objF : objA;
        } catch (Exception e5) {
            final String str = "Failed to clear all data in file.";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.o3
                public final Object invoke() {
                    return w.a(str);
                }
            }, 8, (Object) null);
            this.f15327b.publishException("Failed to clear all data in file.", e5);
            return G.a;
        }
    }

    public static final String a() {
        return "Clearing all data in file.";
    }
}
