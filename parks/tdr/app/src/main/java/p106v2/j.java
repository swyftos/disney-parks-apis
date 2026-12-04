package p106v2;

import android.graphics.PointF;
import com.airbnb.lottie.a;
import p082q2.c;
import p082q2.o;
import p101u2.b;
import p101u2.m;

/* JADX INFO: compiled from: RectangleShape.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<PointF, PointF> f20334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m<PointF, PointF> f20335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f20336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f20337e;

    public j(String str, m<PointF, PointF> mVar, m<PointF, PointF> mVar2, b bVar, boolean z4) {
        this.f20333a = str;
        this.f20334b = mVar;
        this.f20335c = mVar2;
        this.f20336d = bVar;
        this.f20337e = z4;
    }

    @Override // p106v2.b
    public c a(a aVar, p110w2.a aVar2) {
        return new o(aVar, aVar2, this);
    }

    public b b() {
        return this.f20336d;
    }

    public String c() {
        return this.f20333a;
    }

    public m<PointF, PointF> d() {
        return this.f20334b;
    }

    public m<PointF, PointF> e() {
        return this.f20335c;
    }

    public boolean f() {
        return this.f20337e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f20334b + ", size=" + this.f20335c + '}';
    }
}
