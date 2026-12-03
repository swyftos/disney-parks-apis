package p082q2;

import A2.g;
import B2.c;
import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p072o2.j;
import p097t2.e;
import p106v2.i;
import p106v2.q;

/* JADX INFO: compiled from: PolystarContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class n implements m, r2.a.b, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.a f19489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i.a f19490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f19491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p087r2.a<?, Float> f19492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p087r2.a<?, PointF> f19493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p087r2.a<?, Float> f19494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p087r2.a<?, Float> f19495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p087r2.a<?, Float> f19496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p087r2.a<?, Float> f19497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p087r2.a<?, Float> f19498l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f19500n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f19487a = new Path();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b f19499m = new b();

    /* JADX INFO: compiled from: PolystarContent.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19501a;

        static {
            int[] iArr = new int[i.a.values().length];
            f19501a = iArr;
            try {
                iArr[i.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19501a[i.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public n(com.airbnb.lottie.a aVar, p110w2.a aVar2, i iVar) {
        this.f19489c = aVar;
        this.f19488b = iVar.d();
        i.a aVarJ = iVar.j();
        this.f19490d = aVarJ;
        this.f19491e = iVar.k();
        p087r2.a<Float, Float> aVarA = iVar.g().a();
        this.f19492f = aVarA;
        p087r2.a<PointF, PointF> aVarA2 = iVar.h().a();
        this.f19493g = aVarA2;
        p087r2.a<Float, Float> aVarA3 = iVar.i().a();
        this.f19494h = aVarA3;
        p087r2.a<Float, Float> aVarA4 = iVar.e().a();
        this.f19496j = aVarA4;
        p087r2.a<Float, Float> aVarA5 = iVar.f().a();
        this.f19498l = aVarA5;
        i.a aVar3 = i.a.STAR;
        if (aVarJ == aVar3) {
            this.f19495i = iVar.b().a();
            this.f19497k = iVar.c().a();
        } else {
            this.f19495i = null;
            this.f19497k = null;
        }
        aVar2.i(aVarA);
        aVar2.i(aVarA2);
        aVar2.i(aVarA3);
        aVar2.i(aVarA4);
        aVar2.i(aVarA5);
        if (aVarJ == aVar3) {
            aVar2.i(this.f19495i);
            aVar2.i(this.f19497k);
        }
        aVarA.a(this);
        aVarA2.a(this);
        aVarA3.a(this);
        aVarA4.a(this);
        aVarA5.a(this);
        if (aVarJ == aVar3) {
            this.f19495i.a(this);
            this.f19497k.a(this);
        }
    }

    private void f() {
        int iFloor = (int) Math.floor(this.f19492f.h().floatValue());
        p087r2.a<?, Float> aVar = this.f19494h;
        double radians = Math.toRadians((aVar == null ? 0.0d : aVar.h().floatValue()) - 90.0d);
        double d5 = iFloor;
        float fFloatValue = this.f19498l.h().floatValue() / 100.0f;
        float fFloatValue2 = this.f19496j.h().floatValue();
        double d6 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d6);
        float fSin = (float) (Math.sin(radians) * d6);
        this.f19487a.moveTo(fCos, fSin);
        double d7 = (float) (6.283185307179586d / d5);
        double d8 = radians + d7;
        int i5 = 0;
        for (double dCeil = Math.ceil(d5); i5 < dCeil; dCeil = dCeil) {
            float fCos2 = (float) (Math.cos(d8) * d6);
            int i6 = i5;
            double d9 = d8;
            float fSin2 = (float) (d6 * Math.sin(d8));
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f5 = fFloatValue2 * fFloatValue * 0.25f;
                this.f19487a.cubicTo(fCos - (f5 * fCos3), fSin - (f5 * fSin3), fCos2 + (((float) Math.cos(dAtan3)) * f5), fSin2 + (f5 * ((float) Math.sin(dAtan3))), fCos2, fSin2);
                fCos = fCos2;
                fSin = fSin2;
            } else {
                fSin = fSin2;
                fCos = fCos2;
                this.f19487a.lineTo(fCos, fSin);
            }
            d8 = d9 + d7;
            i5 = i6 + 1;
        }
        PointF pointFH = this.f19493g.h();
        this.f19487a.offset(pointFH.x, pointFH.y);
        this.f19487a.close();
    }

    private void h() {
        float f5;
        float f6;
        float fCos;
        float fSin;
        float f7;
        double d5;
        float f8;
        float f9;
        float f10;
        float fFloatValue = this.f19492f.h().floatValue();
        p087r2.a<?, Float> aVar = this.f19494h;
        double radians = Math.toRadians((aVar == null ? 0.0d : aVar.h().floatValue()) - 90.0d);
        double d6 = fFloatValue;
        float f11 = (float) (6.283185307179586d / d6);
        float f12 = f11 / 2.0f;
        float f13 = fFloatValue - ((int) fFloatValue);
        if (f13 != 0.0f) {
            radians += (double) ((1.0f - f13) * f12);
        }
        float fFloatValue2 = this.f19496j.h().floatValue();
        float fFloatValue3 = this.f19495i.h().floatValue();
        p087r2.a<?, Float> aVar2 = this.f19497k;
        float fFloatValue4 = aVar2 != null ? aVar2.h().floatValue() / 100.0f : 0.0f;
        p087r2.a<?, Float> aVar3 = this.f19498l;
        float fFloatValue5 = aVar3 != null ? aVar3.h().floatValue() / 100.0f : 0.0f;
        if (f13 != 0.0f) {
            f8 = ((fFloatValue2 - fFloatValue3) * f13) + fFloatValue3;
            f6 = 0.0f;
            double d7 = f8;
            f5 = 2.0f;
            float fCos2 = (float) (d7 * Math.cos(radians));
            fSin = (float) (d7 * Math.sin(radians));
            this.f19487a.moveTo(fCos2, fSin);
            d5 = radians + ((double) ((f11 * f13) / 2.0f));
            fCos = fCos2;
            f7 = f12;
        } else {
            f5 = 2.0f;
            f6 = 0.0f;
            double d8 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d8);
            fSin = (float) (d8 * Math.sin(radians));
            this.f19487a.moveTo(fCos, fSin);
            f7 = f12;
            d5 = radians + ((double) f7);
            f8 = 0.0f;
        }
        double dCeil = Math.ceil(d6) * 2.0d;
        int i5 = 0;
        boolean z4 = false;
        double d9 = d5;
        float f14 = fSin;
        float f15 = fCos;
        double d10 = d9;
        while (true) {
            double d11 = i5;
            if (d11 >= dCeil) {
                PointF pointFH = this.f19493g.h();
                this.f19487a.offset(pointFH.x, pointFH.y);
                this.f19487a.close();
                return;
            }
            float f16 = z4 ? fFloatValue2 : fFloatValue3;
            float f17 = (f8 == f6 || d11 != dCeil - 2.0d) ? f7 : (f11 * f13) / f5;
            double d12 = (f8 == f6 || d11 != dCeil - 1.0d) ? f16 : f8;
            float fCos3 = (float) (d12 * Math.cos(d10));
            float f18 = f11;
            float fSin2 = (float) (d12 * Math.sin(d10));
            if (fFloatValue4 == f6 && fFloatValue5 == f6) {
                this.f19487a.lineTo(fCos3, fSin2);
                f10 = fCos3;
                f9 = fSin2;
            } else {
                double dAtan2 = (float) (Math.atan2(f14, f15) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f19 = f15;
                float f20 = f14;
                f9 = fSin2;
                double dAtan3 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin4 = (float) Math.sin(dAtan3);
                float f21 = z4 ? fFloatValue4 : fFloatValue5;
                float f22 = z4 ? fFloatValue5 : fFloatValue4;
                float f23 = (z4 ? fFloatValue3 : fFloatValue2) * f21 * 0.47829f;
                float f24 = fCos4 * f23;
                float f25 = f23 * fSin3;
                float f26 = (z4 ? fFloatValue2 : fFloatValue3) * f22 * 0.47829f;
                float f27 = fCos5 * f26;
                float f28 = f26 * fSin4;
                if (f13 != 0.0f) {
                    if (i5 == 0) {
                        f24 *= f13;
                        f25 *= f13;
                    } else if (d11 == dCeil - 1.0d) {
                        f27 *= f13;
                        f28 *= f13;
                    }
                }
                f10 = fCos3;
                this.f19487a.cubicTo(f19 - f24, f20 - f25, fCos3 + f27, f9 + f28, f10, f9);
            }
            d10 += (double) f17;
            z4 = !z4;
            i5++;
            f7 = f7;
            f15 = f10;
            f14 = f9;
            f11 = f18;
        }
    }

    private void i() {
        this.f19500n = false;
        this.f19489c.invalidateSelf();
    }

    @Override // r2.a.b
    public void a() {
        i();
    }

    @Override // p082q2.c
    public void b(List<c> list, List<c> list2) {
        for (int i5 = 0; i5 < list.size(); i5++) {
            c cVar = list.get(i5);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == q.a.SIMULTANEOUSLY) {
                    this.f19499m.a(sVar);
                    sVar.c(this);
                }
            }
        }
    }

    @Override // p097t2.f
    public <T> void c(T t5, c<T> cVar) {
        p087r2.a<?, Float> aVar;
        p087r2.a<?, Float> aVar2;
        if (t5 == j.f19213u) {
            this.f19492f.n(cVar);
            return;
        }
        if (t5 == j.f19214v) {
            this.f19494h.n(cVar);
            return;
        }
        if (t5 == j.f19204l) {
            this.f19493g.n(cVar);
            return;
        }
        if (t5 == j.f19215w && (aVar2 = this.f19495i) != null) {
            aVar2.n(cVar);
            return;
        }
        if (t5 == j.f19216x) {
            this.f19496j.n(cVar);
            return;
        }
        if (t5 == j.f19217y && (aVar = this.f19497k) != null) {
            aVar.n(cVar);
        } else if (t5 == j.f19218z) {
            this.f19498l.n(cVar);
        }
    }

    @Override // p097t2.f
    public void d(e eVar, int i5, List<e> list, e eVar2) {
        g.m(eVar, i5, list, eVar2, this);
    }

    @Override // p082q2.c
    public String getName() {
        return this.f19488b;
    }

    @Override // p082q2.m
    public Path getPath() {
        if (this.f19500n) {
            return this.f19487a;
        }
        this.f19487a.reset();
        if (this.f19491e) {
            this.f19500n = true;
            return this.f19487a;
        }
        int i5 = a.f19501a[this.f19490d.ordinal()];
        if (i5 == 1) {
            h();
        } else if (i5 == 2) {
            f();
        }
        this.f19487a.close();
        this.f19499m.b(this.f19487a);
        this.f19500n = true;
        return this.f19487a;
    }
}
