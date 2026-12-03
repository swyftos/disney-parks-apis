package com.braze;

import Ca.e;
import Xa.J;
import Xa.L;
import Xa.Q;
import Xa.g;
import com.braze.coroutine.f;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f15381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f15383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f15384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Braze f15385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ka.p f15386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Ka.a f15387h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(boolean z4, Object obj, boolean z5, boolean z6, Braze braze, Ka.p pVar, Ka.a aVar, e eVar) {
        super(2, eVar);
        this.f15381b = z4;
        this.f15382c = obj;
        this.f15383d = z5;
        this.f15384e = z6;
        this.f15385f = braze;
        this.f15386g = pVar;
        this.f15387h = aVar;
    }

    public final e create(Object obj, e eVar) {
        return new t(this.f15381b, this.f15382c, this.f15383d, this.f15384e, this.f15385f, this.f15386g, this.f15387h, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i5 = this.f15380a;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            za.s.b(obj);
            return obj;
        }
        za.s.b(obj);
        Q qB = g.b(f.f14328a, (Ca.i) null, (L) null, new s(this.f15381b, this.f15382c, this.f15383d, this.f15384e, this.f15385f, this.f15386g, this.f15387h, null), 3, (Object) null);
        this.f15380a = 1;
        Object objK0 = qB.K0(this);
        return objK0 == objF ? objF : objK0;
    }
}
