package com.braze.models.inappmessage;

import Ka.p;
import Xa.J;
import com.braze.managers.m0;
import com.braze.managers.r;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.l;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f14785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f14786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f14788d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, String str2, m0 m0Var, Ca.e eVar) {
        super(2, eVar);
        this.f14786b = str;
        this.f14787c = str2;
        this.f14788d = m0Var;
    }

    public static final String a() {
        return "Logging click on in-app message";
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        b bVar = new b(this.f14786b, this.f14787c, this.f14788d, eVar);
        bVar.f14785a = obj;
        return bVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Da.b.f();
        s.b(obj);
        J j5 = (J) this.f14785a;
        String str = this.f14786b;
        if (str == null || Ua.s.i0(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) j5, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: Q2.B
                public final Object invoke() {
                    return com.braze.models.inappmessage.b.a();
                }
            }, 6, (Object) null);
            com.braze.models.k kVarK = com.braze.models.outgoing.event.b.f14798g.k(this.f14787c);
            if (kVarK != null) {
                ((r) this.f14788d).a(kVarK);
            }
        } else {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.V;
            final String str2 = this.f14786b;
            BrazeLogger.brazelog$default(brazeLogger, (Object) j5, priority, (Throwable) null, false, new Ka.a() { // from class: Q2.A
                public final Object invoke() {
                    return com.braze.models.inappmessage.b.a(str2);
                }
            }, 6, (Object) null);
            com.braze.models.k kVarI = com.braze.models.outgoing.event.b.f14798g.i(this.f14787c, this.f14786b);
            if (kVarI != null) {
                ((r) this.f14788d).a(kVarI);
            }
        }
        return G.a;
    }

    public static final String a(String str) {
        return "Logging click on in-app message with button id: " + str;
    }
}
