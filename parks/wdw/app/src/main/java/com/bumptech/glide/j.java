package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
public class j<TranscodeType> extends com.bumptech.glide.request.a<j<TranscodeType>> implements Cloneable {
    protected static final com.bumptech.glide.request.i O = new com.bumptech.glide.request.i().g(zg.j.c).Z(g.LOW).h0(true);
    private final Context A;
    private final k B;
    private final Class<TranscodeType> C;
    private final b D;
    private final d E;
    private l<?, ? super TranscodeType> F;
    private Object G;
    private List<com.bumptech.glide.request.h<TranscodeType>> H;
    private j<TranscodeType> I;
    private j<TranscodeType> J;
    private Float K;
    private boolean L = true;
    private boolean M;
    private boolean N;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[g.values().length];
            b = iArr;
            try {
                iArr[g.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[g.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[g.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[g.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    protected j(b bVar, k kVar, Class<TranscodeType> cls, Context context) {
        this.D = bVar;
        this.B = kVar;
        this.C = cls;
        this.A = context;
        this.F = kVar.i(cls);
        this.E = bVar.i();
        v0(kVar.g());
        a(kVar.h());
    }

    private boolean A0(com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.e eVar) {
        return !aVar.G() && eVar.a();
    }

    private j<TranscodeType> H0(Object obj) {
        if (F()) {
            return clone().H0(obj);
        }
        this.G = obj;
        this.M = true;
        return d0();
    }

    private com.bumptech.glide.request.e I0(Object obj, ph.j<TranscodeType> jVar, com.bumptech.glide.request.h<TranscodeType> hVar, com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.f fVar, l<?, ? super TranscodeType> lVar, g gVar, int i, int i2, Executor executor) {
        Context context = this.A;
        d dVar = this.E;
        return com.bumptech.glide.request.k.x(context, dVar, obj, this.G, this.C, aVar, i, i2, gVar, jVar, hVar, this.H, fVar, dVar.f(), lVar.b(), executor);
    }

    private com.bumptech.glide.request.e q0(ph.j<TranscodeType> jVar, com.bumptech.glide.request.h<TranscodeType> hVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        return r0(new Object(), jVar, hVar, null, this.F, aVar.x(), aVar.u(), aVar.t(), aVar, executor);
    }

    private com.bumptech.glide.request.e r0(Object obj, ph.j<TranscodeType> jVar, com.bumptech.glide.request.h<TranscodeType> hVar, com.bumptech.glide.request.f fVar, l<?, ? super TranscodeType> lVar, g gVar, int i, int i2, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        com.bumptech.glide.request.b bVar;
        if (this.J != null) {
            bVar = new com.bumptech.glide.request.b(obj, fVar);
            fVar = bVar;
        } else {
            bVar = null;
        }
        com.bumptech.glide.request.e eVarS0 = s0(obj, jVar, hVar, fVar, lVar, gVar, i, i2, aVar, executor);
        if (bVar == null) {
            return eVarS0;
        }
        int iU = this.J.u();
        int iT = this.J.t();
        if (sh.l.t(i, i2) && !this.J.Q()) {
            iU = aVar.u();
            iT = aVar.t();
        }
        int i3 = iT;
        j<TranscodeType> jVar2 = this.J;
        com.bumptech.glide.request.b bVar2 = bVar;
        bVar2.o(eVarS0, jVar2.r0(obj, jVar, hVar, bVar2, jVar2.F, jVar2.x(), iU, i3, this.J, executor));
        return bVar2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private com.bumptech.glide.request.e s0(Object obj, ph.j<TranscodeType> jVar, com.bumptech.glide.request.h<TranscodeType> hVar, com.bumptech.glide.request.f fVar, l<?, ? super TranscodeType> lVar, g gVar, int i, int i2, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        j<TranscodeType> jVar2 = this.I;
        if (jVar2 == null) {
            if (this.K == null) {
                return I0(obj, jVar, hVar, aVar, fVar, lVar, gVar, i, i2, executor);
            }
            com.bumptech.glide.request.l lVar2 = new com.bumptech.glide.request.l(obj, fVar);
            lVar2.n(I0(obj, jVar, hVar, aVar, lVar2, lVar, gVar, i, i2, executor), I0(obj, jVar, hVar, aVar.e().g0(this.K.floatValue()), lVar2, lVar, u0(gVar), i, i2, executor));
            return lVar2;
        }
        if (this.N) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        l<?, ? super TranscodeType> lVar3 = jVar2.L ? lVar : jVar2.F;
        g gVarX = jVar2.I() ? this.I.x() : u0(gVar);
        int iU = this.I.u();
        int iT = this.I.t();
        if (sh.l.t(i, i2) && !this.I.Q()) {
            iU = aVar.u();
            iT = aVar.t();
        }
        com.bumptech.glide.request.l lVar4 = new com.bumptech.glide.request.l(obj, fVar);
        com.bumptech.glide.request.e eVarI0 = I0(obj, jVar, hVar, aVar, lVar4, lVar, gVar, i, i2, executor);
        this.N = true;
        j jVar3 = (j<TranscodeType>) this.I;
        com.bumptech.glide.request.e eVarR0 = jVar3.r0(obj, jVar, hVar, lVar4, lVar3, gVarX, iU, iT, jVar3, executor);
        this.N = false;
        lVar4.n(eVarI0, eVarR0);
        return lVar4;
    }

    private g u0(g gVar) {
        int i = a.b[gVar.ordinal()];
        if (i == 1) {
            return g.NORMAL;
        }
        if (i == 2) {
            return g.HIGH;
        }
        if (i == 3 || i == 4) {
            return g.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + x());
    }

    @SuppressLint({"CheckResult"})
    private void v0(List<com.bumptech.glide.request.h<Object>> list) {
        Iterator<com.bumptech.glide.request.h<Object>> it = list.iterator();
        while (it.hasNext()) {
            o0((com.bumptech.glide.request.h) it.next());
        }
    }

    private <Y extends ph.j<TranscodeType>> Y x0(Y y, com.bumptech.glide.request.h<TranscodeType> hVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        sh.k.d(y);
        if (!this.M) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        com.bumptech.glide.request.e eVarQ0 = q0(y, hVar, aVar, executor);
        com.bumptech.glide.request.e request = y.getRequest();
        if (eVarQ0.g(request) && !A0(aVar, request)) {
            if (!((com.bumptech.glide.request.e) sh.k.d(request)).isRunning()) {
                request.i();
            }
            return y;
        }
        this.B.f(y);
        y.setRequest(eVarQ0);
        this.B.r(y, eVarQ0);
        return y;
    }

    public j<TranscodeType> B0(com.bumptech.glide.request.h<TranscodeType> hVar) {
        if (F()) {
            return clone().B0(hVar);
        }
        this.H = null;
        return o0(hVar);
    }

    public j<TranscodeType> C0(Bitmap bitmap) {
        return H0(bitmap).a(com.bumptech.glide.request.i.p0(zg.j.b));
    }

    public j<TranscodeType> D0(Uri uri) {
        return H0(uri);
    }

    public j<TranscodeType> E0(Integer num) {
        return H0(num).a(com.bumptech.glide.request.i.q0(rh.a.c(this.A)));
    }

    public j<TranscodeType> F0(Object obj) {
        return H0(obj);
    }

    public j<TranscodeType> G0(String str) {
        return H0(str);
    }

    public ph.j<TranscodeType> J0() {
        return K0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public ph.j<TranscodeType> K0(int i, int i2) {
        return w0(ph.h.b(this.B, i, i2));
    }

    public com.bumptech.glide.request.d<TranscodeType> L0() {
        return M0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public com.bumptech.glide.request.d<TranscodeType> M0(int i, int i2) {
        com.bumptech.glide.request.g gVar = new com.bumptech.glide.request.g(i, i2);
        return (com.bumptech.glide.request.d) y0(gVar, gVar, sh.e.a());
    }

    @Deprecated
    public j<TranscodeType> N0(float f) {
        if (F()) {
            return clone().N0(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.K = Float.valueOf(f);
        return d0();
    }

    public j<TranscodeType> O0(l<?, ? super TranscodeType> lVar) {
        if (F()) {
            return clone().O0(lVar);
        }
        this.F = (l) sh.k.d(lVar);
        this.L = false;
        return d0();
    }

    public j<TranscodeType> o0(com.bumptech.glide.request.h<TranscodeType> hVar) {
        if (F()) {
            return clone().o0(hVar);
        }
        if (hVar != null) {
            if (this.H == null) {
                this.H = new ArrayList();
            }
            this.H.add(hVar);
        }
        return d0();
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> a(com.bumptech.glide.request.a<?> aVar) {
        sh.k.d(aVar);
        return (j) super.a(aVar);
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public j<TranscodeType> e() {
        j<TranscodeType> jVar = (j) super.e();
        jVar.F = jVar.F.clone();
        if (jVar.H != null) {
            jVar.H = new ArrayList(jVar.H);
        }
        j<TranscodeType> jVar2 = jVar.I;
        if (jVar2 != null) {
            jVar.I = jVar2.clone();
        }
        j<TranscodeType> jVar3 = jVar.J;
        if (jVar3 != null) {
            jVar.J = jVar3.clone();
        }
        return jVar;
    }

    public <Y extends ph.j<TranscodeType>> Y w0(Y y) {
        return (Y) y0(y, null, sh.e.b());
    }

    <Y extends ph.j<TranscodeType>> Y y0(Y y, com.bumptech.glide.request.h<TranscodeType> hVar, Executor executor) {
        return (Y) x0(y, hVar, this, executor);
    }

    public ph.k<ImageView, TranscodeType> z0(ImageView imageView) {
        com.bumptech.glide.request.a aVarS;
        sh.l.b();
        sh.k.d(imageView);
        if (!P() && N() && imageView.getScaleType() != null) {
            switch (a.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarS = e().S();
                    break;
                case 2:
                    aVarS = e().T();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarS = e().U();
                    break;
                case 6:
                    aVarS = e().T();
                    break;
                default:
                    aVarS = this;
                    break;
            }
        } else {
            aVarS = this;
        }
        return (ph.k) x0(this.E.a(imageView, this.C), null, aVarS, sh.e.b());
    }
}
