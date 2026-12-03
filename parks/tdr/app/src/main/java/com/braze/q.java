package com.braze;

import Ca.e;
import Xa.J;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f14938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Braze f14939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f14940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ka.p f14941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ka.a f14942g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(boolean z4, Braze braze, Object obj, Ka.p pVar, Ka.a aVar, e eVar) {
        super(2, eVar);
        this.f14938c = z4;
        this.f14939d = braze;
        this.f14940e = obj;
        this.f14941f = pVar;
        this.f14942g = aVar;
    }

    public static final String a(Ka.a aVar) {
        return "Early returning because the Braze instance isn't fully initialized. Always use Braze.getInstance(context) to get the latest Braze instance. Please report to Braze if the issue continues. > " + aVar.invoke();
    }

    public final e create(Object obj, e eVar) {
        q qVar = new q(this.f14938c, this.f14939d, this.f14940e, this.f14941f, this.f14942g, eVar);
        qVar.f14937b = obj;
        return qVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object objF = Da.b.f();
        int i5 = this.f14936a;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            za.s.b(obj);
            return obj;
        }
        za.s.b(obj);
        J j5 = (J) this.f14937b;
        if (!this.f14938c || this.f14939d.udm != null) {
            Ka.p pVar = this.f14941f;
            this.f14936a = 1;
            Object objInvoke = pVar.invoke(j5, this);
            return objInvoke == objF ? objF : objInvoke;
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.W;
        final Ka.a aVar = this.f14942g;
        BrazeLogger.brazelog$default(brazeLogger, (Object) j5, priority, (Throwable) null, false, new Ka.a() { // from class: C2.v3
            public final Object invoke() {
                return com.braze.q.a(aVar);
            }
        }, 6, (Object) null);
        return this.f14940e;
    }
}
