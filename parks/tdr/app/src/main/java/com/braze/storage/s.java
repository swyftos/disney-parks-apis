package com.braze.storage;

import Xa.J;
import ab.InterfaceC1437h;
import com.braze.storage.s;
import com.braze.support.BrazeLogger;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f15287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f15288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f15289d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(DataStoreProvider dataStoreProvider, Map map, Set set, Ca.e eVar) {
        super(2, eVar);
        this.f15287b = dataStoreProvider;
        this.f15288c = map;
        this.f15289d = set;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new s(this.f15287b, this.f15288c, this.f15289d, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object objF = Da.b.f();
        int i5 = this.f15286a;
        try {
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
                return obj;
            }
            za.s.b(obj);
            InterfaceC1437h dataStore = this.f15287b.getDataStore();
            r rVar = new r(this.f15289d, this.f15288c, null);
            this.f15286a = 1;
            Object objA = A0.j.a(dataStore, rVar, this);
            return objA == objF ? objF : objA;
        } catch (Exception e5) {
            final String str = "Failed to perform batch update with updates:" + this.f15288c + " and removals:" + this.f15289d;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.R2
                public final Object invoke() {
                    return s.a(str);
                }
            }, 8, (Object) null);
            this.f15287b.publishException(str, e5);
            return G.a;
        }
    }

    public static final String a(String str) {
        return str;
    }
}
