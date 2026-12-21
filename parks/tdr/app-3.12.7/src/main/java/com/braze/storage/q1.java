package com.braze.storage;

import java.util.Map;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class q1 extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p091gb.a f24751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s1 f24752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f24753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f24755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f24756f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(s1 s1Var, String str, Ca.e eVar) {
        super(2, eVar);
        this.f24755e = s1Var;
        this.f24756f = str;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new q1(this.f24755e, this.f24756f, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new q1(this.f24755e, this.f24756f, (Ca.e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        s1 s1Var;
        p091gb.a aVar;
        String str;
        Object objF = Da.b.f();
        int i10 = this.f24754d;
        if (i10 == 0) {
            p337za.s.b(obj);
            s1Var = this.f24755e;
            p091gb.a aVar2 = s1Var.f24771b;
            String str2 = this.f24756f;
            this.f24751a = aVar2;
            this.f24752b = s1Var;
            this.f24753c = str2;
            this.f24754d = 1;
            if (aVar2.d(null, this) == objF) {
                return objF;
            }
            aVar = aVar2;
            str = str2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.f24753c;
            s1Var = this.f24752b;
            aVar = this.f24751a;
            p337za.s.b(obj);
        }
        try {
            Map mapA = s1Var.a();
            mapA.remove(str);
            s1.a(s1Var, mapA);
            return G.f62060a;
        } finally {
            aVar.g(null);
        }
    }
}
