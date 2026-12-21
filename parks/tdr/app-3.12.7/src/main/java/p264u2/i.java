package p264u2;

import android.graphics.PointF;
import p199p2.c;
import p199p2.n;
import p251t2.b;
import p251t2.m;

/* JADX INFO: compiled from: PolystarShape.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f54898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f54899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m<PointF, PointF> f54900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f54901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f54902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f54903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f54904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f54905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f54906j;

    /* JADX INFO: compiled from: PolystarShape.java */
    public enum a {
        STAR(1),
        POLYGON(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f54910a;

        a(int i10) {
            this.f54910a = i10;
        }

        public static a a(int i10) {
            for (a aVar : values()) {
                if (aVar.f54910a == i10) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public i(String str, a aVar, b bVar, m<PointF, PointF> mVar, b bVar2, b bVar3, b bVar4, b bVar5, b bVar6, boolean z10) {
        this.f54897a = str;
        this.f54898b = aVar;
        this.f54899c = bVar;
        this.f54900d = mVar;
        this.f54901e = bVar2;
        this.f54902f = bVar3;
        this.f54903g = bVar4;
        this.f54904h = bVar5;
        this.f54905i = bVar6;
        this.f54906j = z10;
    }

    @Override // p264u2.b
    public c a(com.airbnb.lottie.a aVar, p277v2.a aVar2) {
        return new n(aVar, aVar2, this);
    }

    public b b() {
        return this.f54902f;
    }

    public b c() {
        return this.f54904h;
    }

    public String d() {
        return this.f54897a;
    }

    public b e() {
        return this.f54903g;
    }

    public b f() {
        return this.f54905i;
    }

    public b g() {
        return this.f54899c;
    }

    public m<PointF, PointF> h() {
        return this.f54900d;
    }

    public b i() {
        return this.f54901e;
    }

    public a j() {
        return this.f54898b;
    }

    public boolean k() {
        return this.f54906j;
    }
}
