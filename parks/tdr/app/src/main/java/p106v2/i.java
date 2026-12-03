package p106v2;

import android.graphics.PointF;
import p082q2.c;
import p082q2.n;
import p101u2.b;
import p101u2.m;

/* JADX INFO: compiled from: PolystarShape.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f20320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f20321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m<PointF, PointF> f20322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f20323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f20324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f20325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f20326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f20327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f20328j;

    /* JADX INFO: compiled from: PolystarShape.java */
    public enum a {
        STAR(1),
        POLYGON(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f20332a;

        a(int i5) {
            this.f20332a = i5;
        }

        public static a a(int i5) {
            for (a aVar : values()) {
                if (aVar.f20332a == i5) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public i(String str, a aVar, b bVar, m<PointF, PointF> mVar, b bVar2, b bVar3, b bVar4, b bVar5, b bVar6, boolean z4) {
        this.f20319a = str;
        this.f20320b = aVar;
        this.f20321c = bVar;
        this.f20322d = mVar;
        this.f20323e = bVar2;
        this.f20324f = bVar3;
        this.f20325g = bVar4;
        this.f20326h = bVar5;
        this.f20327i = bVar6;
        this.f20328j = z4;
    }

    @Override // p106v2.b
    public c a(com.airbnb.lottie.a aVar, p110w2.a aVar2) {
        return new n(aVar, aVar2, this);
    }

    public b b() {
        return this.f20324f;
    }

    public b c() {
        return this.f20326h;
    }

    public String d() {
        return this.f20319a;
    }

    public b e() {
        return this.f20325g;
    }

    public b f() {
        return this.f20327i;
    }

    public b g() {
        return this.f20321c;
    }

    public m<PointF, PointF> h() {
        return this.f20322d;
    }

    public b i() {
        return this.f20323e;
    }

    public a j() {
        return this.f20320b;
    }

    public boolean k() {
        return this.f20328j;
    }
}
