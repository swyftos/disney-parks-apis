package com.braze.storage;

import Xa.J;
import com.braze.storage.v1;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v1 extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ka.a f15322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w1 f15323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f15324d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(Ka.a aVar, w1 w1Var, String str, Ca.e eVar) {
        super(2, eVar);
        this.f15322b = aVar;
        this.f15323c = w1Var;
        this.f15324d = str;
    }

    public static final String a(String str) {
        return "Failed to " + str;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        v1 v1Var = new v1(this.f15322b, this.f15323c, this.f15324d, eVar);
        v1Var.f15321a = obj;
        return v1Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Da.b.f();
        za.s.b(obj);
        J j5 = (J) this.f15321a;
        try {
            this.f15322b.invoke();
        } catch (Exception e5) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.E;
            final String str = this.f15324d;
            BrazeLogger.brazelog$default(brazeLogger, (Object) j5, priority, (Throwable) e5, false, new Ka.a() { // from class: b3.m3
                public final Object invoke() {
                    return v1.a(str);
                }
            }, 4, (Object) null);
            this.f15323c.a(e5);
        }
        return G.a;
    }
}
