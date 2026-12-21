package p199p2;

import A2.c;
import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p173n2.j;
import p238s2.e;
import p264u2.i;
import p264u2.q;
import p329z2.g;

/* JADX INFO: compiled from: PolystarContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class n implements m, q2.a.b, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f49925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.a f49926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i.a f49927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f49928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p212q2.a<?, Float> f49929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p212q2.a<?, PointF> f49930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p212q2.a<?, Float> f49931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p212q2.a<?, Float> f49932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p212q2.a<?, Float> f49933j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p212q2.a<?, Float> f49934k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p212q2.a<?, Float> f49935l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f49937n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f49924a = new Path();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b f49936m = new b();

    /* JADX INFO: compiled from: PolystarContent.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f49938a;

        static {
            int[] iArr = new int[i.a.values().length];
            f49938a = iArr;
            try {
                iArr[i.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49938a[i.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public n(com.airbnb.lottie.a aVar, p277v2.a aVar2, i iVar) {
        this.f49926c = aVar;
        this.f49925b = iVar.d();
        i.a aVarJ = iVar.j();
        this.f49927d = aVarJ;
        this.f49928e = iVar.k();
        p212q2.a<Float, Float> aVarA = iVar.g().a();
        this.f49929f = aVarA;
        p212q2.a<PointF, PointF> aVarA2 = iVar.h().a();
        this.f49930g = aVarA2;
        p212q2.a<Float, Float> aVarA3 = iVar.i().a();
        this.f49931h = aVarA3;
        p212q2.a<Float, Float> aVarA4 = iVar.e().a();
        this.f49933j = aVarA4;
        p212q2.a<Float, Float> aVarA5 = iVar.f().a();
        this.f49935l = aVarA5;
        i.a aVar3 = i.a.STAR;
        if (aVarJ == aVar3) {
            this.f49932i = iVar.b().a();
            this.f49934k = iVar.c().a();
        } else {
            this.f49932i = null;
            this.f49934k = null;
        }
        aVar2.i(aVarA);
        aVar2.i(aVarA2);
        aVar2.i(aVarA3);
        aVar2.i(aVarA4);
        aVar2.i(aVarA5);
        if (aVarJ == aVar3) {
            aVar2.i(this.f49932i);
            aVar2.i(this.f49934k);
        }
        aVarA.a(this);
        aVarA2.a(this);
        aVarA3.a(this);
        aVarA4.a(this);
        aVarA5.a(this);
        if (aVarJ == aVar3) {
            this.f49932i.a(this);
            this.f49934k.a(this);
        }
    }

    private void f() {
        int iFloor = (int) Math.floor(this.f49929f.h().floatValue());
        p212q2.a<?, Float> aVar = this.f49931h;
        double radians = Math.toRadians((aVar == null ? 0.0d : aVar.h().floatValue()) - 90.0d);
        double d10 = iFloor;
        float fFloatValue = this.f49935l.h().floatValue() / 100.0f;
        float fFloatValue2 = this.f49933j.h().floatValue();
        double d11 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d11);
        float fSin = (float) (Math.sin(radians) * d11);
        this.f49924a.moveTo(fCos, fSin);
        double d12 = (float) (6.283185307179586d / d10);
        double d13 = radians + d12;
        int i10 = 0;
        for (double dCeil = Math.ceil(d10); i10 < dCeil; dCeil = dCeil) {
            float fCos2 = (float) (Math.cos(d13) * d11);
            int i11 = i10;
            double d14 = d13;
            float fSin2 = (float) (d11 * Math.sin(d13));
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f10 = fFloatValue2 * fFloatValue * 0.25f;
                this.f49924a.cubicTo(fCos - (f10 * fCos3), fSin - (f10 * fSin3), fCos2 + (((float) Math.cos(dAtan3)) * f10), fSin2 + (f10 * ((float) Math.sin(dAtan3))), fCos2, fSin2);
                fCos = fCos2;
                fSin = fSin2;
            } else {
                fSin = fSin2;
                fCos = fCos2;
                this.f49924a.lineTo(fCos, fSin);
            }
            d13 = d14 + d12;
            i10 = i11 + 1;
        }
        PointF pointFH = this.f49930g.h();
        this.f49924a.offset(pointFH.x, pointFH.y);
        this.f49924a.close();
    }

    private void h() {
        float f10;
        float f11;
        float fCos;
        float fSin;
        float f12;
        double d10;
        float f13;
        float f14;
        float f15;
        float fFloatValue = this.f49929f.h().floatValue();
        p212q2.a<?, Float> aVar = this.f49931h;
        double radians = Math.toRadians((aVar == null ? 0.0d : aVar.h().floatValue()) - 90.0d);
        double d11 = fFloatValue;
        float f16 = (float) (6.283185307179586d / d11);
        float f17 = f16 / 2.0f;
        float f18 = fFloatValue - ((int) fFloatValue);
        if (f18 != 0.0f) {
            radians += (double) ((1.0f - f18) * f17);
        }
        float fFloatValue2 = this.f49933j.h().floatValue();
        float fFloatValue3 = this.f49932i.h().floatValue();
        p212q2.a<?, Float> aVar2 = this.f49934k;
        float fFloatValue4 = aVar2 != null ? aVar2.h().floatValue() / 100.0f : 0.0f;
        p212q2.a<?, Float> aVar3 = this.f49935l;
        float fFloatValue5 = aVar3 != null ? aVar3.h().floatValue() / 100.0f : 0.0f;
        if (f18 != 0.0f) {
            f13 = ((fFloatValue2 - fFloatValue3) * f18) + fFloatValue3;
            f11 = 0.0f;
            double d12 = f13;
            f10 = 2.0f;
            float fCos2 = (float) (d12 * Math.cos(radians));
            fSin = (float) (d12 * Math.sin(radians));
            this.f49924a.moveTo(fCos2, fSin);
            d10 = radians + ((double) ((f16 * f18) / 2.0f));
            fCos = fCos2;
            f12 = f17;
        } else {
            f10 = 2.0f;
            f11 = 0.0f;
            double d13 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d13);
            fSin = (float) (d13 * Math.sin(radians));
            this.f49924a.moveTo(fCos, fSin);
            f12 = f17;
            d10 = radians + ((double) f12);
            f13 = 0.0f;
        }
        double dCeil = Math.ceil(d11) * 2.0d;
        int i10 = 0;
        boolean z10 = false;
        double d14 = d10;
        float f19 = fSin;
        float f20 = fCos;
        double d15 = d14;
        while (true) {
            double d16 = i10;
            if (d16 >= dCeil) {
                PointF pointFH = this.f49930g.h();
                this.f49924a.offset(pointFH.x, pointFH.y);
                this.f49924a.close();
                return;
            }
            float f21 = z10 ? fFloatValue2 : fFloatValue3;
            float f22 = (f13 == f11 || d16 != dCeil - 2.0d) ? f12 : (f16 * f18) / f10;
            double d17 = (f13 == f11 || d16 != dCeil - 1.0d) ? f21 : f13;
            float fCos3 = (float) (d17 * Math.cos(d15));
            float f23 = f16;
            float fSin2 = (float) (d17 * Math.sin(d15));
            if (fFloatValue4 == f11 && fFloatValue5 == f11) {
                this.f49924a.lineTo(fCos3, fSin2);
                f15 = fCos3;
                f14 = fSin2;
            } else {
                double dAtan2 = (float) (Math.atan2(f19, f20) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f24 = f20;
                float f25 = f19;
                f14 = fSin2;
                double dAtan3 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin4 = (float) Math.sin(dAtan3);
                float f26 = z10 ? fFloatValue4 : fFloatValue5;
                float f27 = z10 ? fFloatValue5 : fFloatValue4;
                float f28 = (z10 ? fFloatValue3 : fFloatValue2) * f26 * 0.47829f;
                float f29 = fCos4 * f28;
                float f30 = f28 * fSin3;
                float f31 = (z10 ? fFloatValue2 : fFloatValue3) * f27 * 0.47829f;
                float f32 = fCos5 * f31;
                float f33 = f31 * fSin4;
                if (f18 != 0.0f) {
                    if (i10 == 0) {
                        f29 *= f18;
                        f30 *= f18;
                    } else if (d16 == dCeil - 1.0d) {
                        f32 *= f18;
                        f33 *= f18;
                    }
                }
                f15 = fCos3;
                this.f49924a.cubicTo(f24 - f29, f25 - f30, fCos3 + f32, f14 + f33, f15, f14);
            }
            d15 += (double) f22;
            z10 = !z10;
            i10++;
            f12 = f12;
            f20 = f15;
            f19 = f14;
            f16 = f23;
        }
    }

    private void i() {
        this.f49937n = false;
        this.f49926c.invalidateSelf();
    }

    @Override // q2.a.b
    public void a() {
        i();
    }

    @Override // p199p2.c
    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == q.a.SIMULTANEOUSLY) {
                    this.f49936m.a(sVar);
                    sVar.c(this);
                }
            }
        }
    }

    @Override // p238s2.f
    public void c(e eVar, int i10, List<e> list, e eVar2) {
        g.m(eVar, i10, list, eVar2, this);
    }

    @Override // p238s2.f
    public <T> void d(T t10, c<T> cVar) {
        p212q2.a<?, Float> aVar;
        p212q2.a<?, Float> aVar2;
        if (t10 == j.f48807u) {
            this.f49929f.n(cVar);
            return;
        }
        if (t10 == j.f48808v) {
            this.f49931h.n(cVar);
            return;
        }
        if (t10 == j.f48798l) {
            this.f49930g.n(cVar);
            return;
        }
        if (t10 == j.f48809w && (aVar2 = this.f49932i) != null) {
            aVar2.n(cVar);
            return;
        }
        if (t10 == j.f48810x) {
            this.f49933j.n(cVar);
            return;
        }
        if (t10 == j.f48811y && (aVar = this.f49934k) != null) {
            aVar.n(cVar);
        } else if (t10 == j.f48812z) {
            this.f49935l.n(cVar);
        }
    }

    @Override // p199p2.c
    public String getName() {
        return this.f49925b;
    }

    @Override // p199p2.m
    public Path getPath() {
        if (this.f49937n) {
            return this.f49924a;
        }
        this.f49924a.reset();
        if (this.f49928e) {
            this.f49937n = true;
            return this.f49924a;
        }
        int i10 = a.f49938a[this.f49927d.ordinal()];
        if (i10 == 1) {
            h();
        } else if (i10 == 2) {
            f();
        }
        this.f49924a.close();
        this.f49936m.b(this.f49924a);
        this.f49937n = true;
        return this.f49924a;
    }
}
