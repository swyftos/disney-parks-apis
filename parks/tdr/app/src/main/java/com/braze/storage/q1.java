package com.braze.storage;

import java.util.Map;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q1 extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public gb.a f15273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s1 f15274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f15275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f15277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f15278f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(s1 s1Var, String str, Ca.e eVar) {
        super(2, eVar);
        this.f15277e = s1Var;
        this.f15278f = str;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new q1(this.f15277e, this.f15278f, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new q1(this.f15277e, this.f15278f, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        s1 s1Var;
        gb.a aVar;
        String str;
        Object objF = Da.b.f();
        int i5 = this.f15276d;
        if (i5 == 0) {
            za.s.b(obj);
            s1Var = this.f15277e;
            gb.a aVar2 = s1Var.f15293b;
            String str2 = this.f15278f;
            this.f15273a = aVar2;
            this.f15274b = s1Var;
            this.f15275c = str2;
            this.f15276d = 1;
            if (aVar2.d((Object) null, this) == objF) {
                return objF;
            }
            aVar = aVar2;
            str = str2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.f15275c;
            s1Var = this.f15274b;
            aVar = this.f15273a;
            za.s.b(obj);
        }
        try {
            Map mapA = s1Var.a();
            mapA.remove(str);
            s1.a(s1Var, mapA);
            return G.a;
        } finally {
            aVar.g((Object) null);
        }
    }
}
