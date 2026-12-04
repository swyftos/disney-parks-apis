package com.braze.storage;

import Xa.J;
import ab.InterfaceC1437h;
import com.braze.storage.n0;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n0 extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f15229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A0.f.a f15231d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(DataStoreProvider dataStoreProvider, Object obj, A0.f.a aVar, Ca.e eVar) {
        super(2, eVar);
        this.f15229b = dataStoreProvider;
        this.f15230c = obj;
        this.f15231d = aVar;
    }

    public static final String a(String str) {
        return str;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new n0(this.f15229b, this.f15230c, this.f15231d, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object objF = Da.b.f();
        int i5 = this.f15228a;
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
            final Object obj2 = this.f15230c;
            final A0.f.a aVar = this.f15231d;
            BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Ka.a() { // from class: b3.S1
                public final Object invoke() {
                    return n0.a(obj2, aVar);
                }
            }, 12, (Object) null);
            InterfaceC1437h dataStore = this.f15229b.getDataStore();
            m0 m0Var = new m0(this.f15231d, this.f15230c, null);
            this.f15228a = 1;
            Object objA = A0.j.a(dataStore, m0Var, this);
            return objA == objF ? objF : objA;
        } catch (Exception e5) {
            final String str = "Failed to write data:" + this.f15230c + " for key: " + this.f15231d.getName() + ".";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.T1
                public final Object invoke() {
                    return n0.a(str);
                }
            }, 8, (Object) null);
            this.f15229b.publishException(str, e5);
            return G.a;
        }
    }

    public static final String a(Object obj, A0.f.a aVar) {
        return "Writing data:" + obj + " for key: " + aVar.getName() + ".";
    }
}
