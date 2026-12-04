package com.braze.storage;

import Xa.J;
import java.util.Map;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p1 extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public gb.a f15263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s1 f15264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f15265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f15266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s1 f15268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f15269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f15270h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(s1 s1Var, String str, long j5, Ca.e eVar) {
        super(2, eVar);
        this.f15268f = s1Var;
        this.f15269g = str;
        this.f15270h = j5;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new p1(this.f15268f, this.f15269g, this.f15270h, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        s1 s1Var;
        gb.a aVar;
        String str;
        long j5;
        Object objF = Da.b.f();
        int i5 = this.f15267e;
        if (i5 == 0) {
            za.s.b(obj);
            s1Var = this.f15268f;
            gb.a aVar2 = s1Var.f15293b;
            String str2 = this.f15269g;
            long j6 = this.f15270h;
            this.f15263a = aVar2;
            this.f15264b = s1Var;
            this.f15265c = str2;
            this.f15266d = j6;
            this.f15267e = 1;
            if (aVar2.d((Object) null, this) == objF) {
                return objF;
            }
            aVar = aVar2;
            str = str2;
            j5 = j6;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j5 = this.f15266d;
            str = this.f15265c;
            s1Var = this.f15264b;
            aVar = this.f15263a;
            za.s.b(obj);
        }
        try {
            Map mapA = s1Var.a();
            mapA.put(str, kotlin.coroutines.jvm.internal.b.c(j5));
            s1.a(s1Var, mapA);
            return G.a;
        } finally {
            aVar.g((Object) null);
        }
    }
}
