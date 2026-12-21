package com.braze.storage;

import Xa.L;
import java.util.Map;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class p1 extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p091gb.a f24741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s1 f24742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f24743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s1 f24746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f24747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f24748h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(s1 s1Var, String str, long j10, Ca.e eVar) {
        super(2, eVar);
        this.f24746f = s1Var;
        this.f24747g = str;
        this.f24748h = j10;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new p1(this.f24746f, this.f24747g, this.f24748h, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((p1) create((L) obj, (Ca.e) obj2)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        s1 s1Var;
        p091gb.a aVar;
        String str;
        long j10;
        Object objF = Da.b.f();
        int i10 = this.f24745e;
        if (i10 == 0) {
            p337za.s.b(obj);
            s1Var = this.f24746f;
            p091gb.a aVar2 = s1Var.f24771b;
            String str2 = this.f24747g;
            long j11 = this.f24748h;
            this.f24741a = aVar2;
            this.f24742b = s1Var;
            this.f24743c = str2;
            this.f24744d = j11;
            this.f24745e = 1;
            if (aVar2.d(null, this) == objF) {
                return objF;
            }
            aVar = aVar2;
            str = str2;
            j10 = j11;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = this.f24744d;
            str = this.f24743c;
            s1Var = this.f24742b;
            aVar = this.f24741a;
            p337za.s.b(obj);
        }
        try {
            Map mapA = s1Var.a();
            mapA.put(str, p144kotlin.coroutines.jvm.internal.b.c(j10));
            s1.a(s1Var, mapA);
            return G.f62060a;
        } finally {
            aVar.g(null);
        }
    }
}
