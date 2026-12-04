package p106v2;

import android.graphics.PointF;
import p082q2.c;
import p101u2.f;
import p101u2.m;

/* JADX INFO: compiled from: CircleShape.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<PointF, PointF> f20269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f20270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f20271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f20272e;

    public a(String str, m<PointF, PointF> mVar, f fVar, boolean z4, boolean z5) {
        this.f20268a = str;
        this.f20269b = mVar;
        this.f20270c = fVar;
        this.f20271d = z4;
        this.f20272e = z5;
    }

    @Override // p106v2.b
    public c a(com.airbnb.lottie.a aVar, p110w2.a aVar2) {
        return new p082q2.f(aVar, aVar2, this);
    }

    public String b() {
        return this.f20268a;
    }

    public m<PointF, PointF> c() {
        return this.f20269b;
    }

    public f d() {
        return this.f20270c;
    }

    public boolean e() {
        return this.f20272e;
    }

    public boolean f() {
        return this.f20271d;
    }
}
