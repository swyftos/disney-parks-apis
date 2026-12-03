package com.braze.dispatch;

import Ka.p;
import Xa.J;
import Xa.K;
import Xa.U;
import com.braze.Braze;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.l;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f14336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f14337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f14338e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, long j5, Ca.e eVar) {
        super(2, eVar);
        this.f14337d = fVar;
        this.f14338e = j5;
    }

    public static final String a() {
        return "Requesting data flush from automatic sync policy";
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        e eVar2 = new e(this.f14337d, this.f14338e, eVar);
        eVar2.f14336c = obj;
        return eVar2;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (Xa.U.a(r3, r13) == r0) goto L19;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0063 -> B:20:0x0066). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        J j5;
        long j6;
        Object objF = Da.b.f();
        int i5 = this.f14335b;
        if (i5 == 0) {
            s.b(obj);
            j5 = (J) this.f14336c;
            long j7 = this.f14337d.f14345g;
            long j8 = this.f14338e;
            this.f14336c = j5;
            this.f14334a = j7;
            this.f14335b = 1;
            if (U.a(j8, this) != objF) {
                j6 = j7;
            }
            return objF;
        }
        if (i5 == 1) {
            j6 = this.f14334a;
            j5 = (J) this.f14336c;
            s.b(obj);
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j6 = this.f14334a;
            j5 = (J) this.f14336c;
            s.b(obj);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f.f14339m, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: G2.a
            public final Object invoke() {
                return com.braze.dispatch.e.a();
            }
        }, 12, (Object) null);
        Braze.INSTANCE.getInstance(this.f14337d.f14340a).requestImmediateDataFlush();
        if (K.d(j5)) {
            return G.a;
        }
        this.f14336c = j5;
        this.f14334a = j6;
        this.f14335b = 2;
        Braze.INSTANCE.getInstance(this.f14337d.f14340a).requestImmediateDataFlush();
        if (K.d(j5)) {
            return G.a;
        }
        this.f14336c = j5;
        this.f14334a = j6;
        this.f14335b = 2;
    }
}
