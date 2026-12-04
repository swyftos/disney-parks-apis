package com.braze.storage;

import Xa.J;
import com.braze.storage.f0;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f0 extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f15159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A0.f.a f15160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15161d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(DataStoreProvider dataStoreProvider, A0.f.a aVar, Object obj, Ca.e eVar) {
        super(2, eVar);
        this.f15159b = dataStoreProvider;
        this.f15160c = aVar;
        this.f15161d = obj;
    }

    public static final String a(String str) {
        return str;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new f0(this.f15159b, this.f15160c, this.f15161d, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object objF = Da.b.f();
        int i5 = this.f15158a;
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
            final A0.f.a aVar = this.f15160c;
            BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Ka.a() { // from class: b3.m1
                public final Object invoke() {
                    return f0.a(aVar);
                }
            }, 12, (Object) null);
            e0 e0Var = new e0(this.f15159b.getDataStore().getData(), this.f15160c, this.f15161d);
            this.f15158a = 1;
            Object objK = ab.f.k(e0Var, this);
            return objK == objF ? objF : objK;
        } catch (Exception e5) {
            final String str = "Failed to read data for key: " + this.f15160c.getName() + ". Using default value: " + this.f15161d + ".";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.n1
                public final Object invoke() {
                    return f0.a(str);
                }
            }, 8, (Object) null);
            this.f15159b.publishException(str, e5);
            return this.f15161d;
        }
    }

    public static final String a(A0.f.a aVar) {
        return "Reading data for key: " + aVar.getName() + ".";
    }
}
