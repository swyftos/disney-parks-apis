package p264u2;

import android.graphics.PointF;
import p199p2.c;
import p251t2.f;
import p251t2.m;

/* JADX INFO: compiled from: CircleShape.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<PointF, PointF> f54847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f54848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f54849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f54850e;

    public a(String str, m<PointF, PointF> mVar, f fVar, boolean z10, boolean z11) {
        this.f54846a = str;
        this.f54847b = mVar;
        this.f54848c = fVar;
        this.f54849d = z10;
        this.f54850e = z11;
    }

    @Override // p264u2.b
    public c a(com.airbnb.lottie.a aVar, p277v2.a aVar2) {
        return new p199p2.f(aVar, aVar2, this);
    }

    public String b() {
        return this.f54846a;
    }

    public m<PointF, PointF> c() {
        return this.f54847b;
    }

    public f d() {
        return this.f54848c;
    }

    public boolean e() {
        return this.f54850e;
    }

    public boolean f() {
        return this.f54849d;
    }
}
