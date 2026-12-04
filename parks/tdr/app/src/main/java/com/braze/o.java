package com.braze;

import Ca.e;
import Xa.J;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f14922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f14923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f14924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f14925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Braze f14926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ka.a f14927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ka.a f14928g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(boolean z4, boolean z5, boolean z6, Braze braze, Ka.a aVar, Ka.a aVar2, e eVar) {
        super(2, eVar);
        this.f14923b = z4;
        this.f14924c = z5;
        this.f14925d = z6;
        this.f14926e = braze;
        this.f14927f = aVar;
        this.f14928g = aVar2;
    }

    public static final String a(Ka.a aVar) {
        return "Early returning because the Braze instance isn't fully initialized. Always use Braze.getInstance(context) to get the latest Braze instance. Please report to Braze if the issue continues. > " + aVar.invoke();
    }

    public final e create(Object obj, e eVar) {
        o oVar = new o(this.f14923b, this.f14924c, this.f14925d, this.f14926e, this.f14927f, this.f14928g, eVar);
        oVar.f14922a = obj;
        return oVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Da.b.f();
        za.s.b(obj);
        J j5 = (J) this.f14922a;
        if (this.f14923b && Braze.INSTANCE.isDisabled()) {
            return G.a;
        }
        if (this.f14924c && Braze.INSTANCE.isDelayedInitializationEnabled()) {
            return G.a;
        }
        if (!this.f14925d || this.f14926e.udm != null) {
            this.f14927f.invoke();
            return G.a;
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.W;
        final Ka.a aVar = this.f14928g;
        BrazeLogger.brazelog$default(brazeLogger, (Object) j5, priority, (Throwable) null, false, new Ka.a() { // from class: C2.u3
            public final Object invoke() {
                return com.braze.o.a(aVar);
            }
        }, 6, (Object) null);
        return G.a;
    }
}
