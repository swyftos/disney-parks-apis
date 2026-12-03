package com.braze.storage;

import com.braze.storage.a0;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a0 extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f15114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A0.f.a f15115c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(DataStoreProvider dataStoreProvider, A0.f.a aVar, Ca.e eVar) {
        super(2, eVar);
        this.f15114b = dataStoreProvider;
        this.f15115c = aVar;
    }

    public static final String a(String str) {
        return str;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new a0(this.f15114b, this.f15115c, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new a0(this.f15114b, this.f15115c, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object objF = Da.b.f();
        int i5 = this.f15113a;
        boolean z4 = false;
        try {
            if (i5 == 0) {
                za.s.b(obj);
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                String tag = DataStoreProvider.INSTANCE.getTAG();
                BrazeLogger.Priority priority = BrazeLogger.Priority.V;
                final A0.f.a aVar = this.f15115c;
                BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Ka.a() { // from class: b3.B0
                    public final Object invoke() {
                        return a0.a(aVar);
                    }
                }, 12, (Object) null);
                z zVar = new z(this.f15114b.getDataStore().getData(), this.f15115c);
                this.f15113a = 1;
                obj = ab.f.l(zVar, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
            }
            if (obj != null) {
                z4 = true;
            }
        } catch (Exception e5) {
            final String str = "Failed to check if data store contains key: " + this.f15115c.getName() + ". Using default value: false.";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.C0
                public final Object invoke() {
                    return a0.a(str);
                }
            }, 8, (Object) null);
            this.f15114b.publishException(str, e5);
        }
        return kotlin.coroutines.jvm.internal.b.a(z4);
    }

    public static final String a(A0.f.a aVar) {
        return "Checking if data store contains data for key: " + aVar.getName() + ".";
    }
}
