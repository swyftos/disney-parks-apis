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

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class j<TranscodeType> extends com.bumptech.glide.request.a<j<TranscodeType>> implements Cloneable {
    protected static final com.bumptech.glide.request.i O = new com.bumptech.glide.request.i().g(zg.j.c).Z(g.LOW).i0(true);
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
        z0(kVar.g());
        a(kVar.h());
    }

    private <Y extends ph.j<TranscodeType>> Y B0(Y y, com.bumptech.glide.request.h<TranscodeType> hVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        sh.k.d(y);
        if (!this.M) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        com.bumptech.glide.request.e eVarU0 = u0(y, hVar, aVar, executor);
        com.bumptech.glide.request.e request = y.getRequest();
        if (eVarU0.g(request) && !E0(aVar, request)) {
            if (!((com.bumptech.glide.request.e) sh.k.d(request)).isRunning()) {
                request.i();
            }
            return y;
        }
        this.B.f(y);
        y.setRequest(eVarU0);
        this.B.r(y, eVarU0);
        return y;
    }

    private boolean E0(com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.e eVar) {
        return !aVar.I() && eVar.a();
    }

    private j<TranscodeType> L0(Object obj) {
        if (G()) {
            return clone().L0(obj);
        }
        this.G = obj;
        this.M = true;
        return e0();
    }

    private com.bumptech.glide.request.e M0(Object obj, ph.j<TranscodeType> jVar, com.bumptech.glide.request.h<TranscodeType> hVar, com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.f fVar, l<?, ? super TranscodeType> lVar, g gVar, int i, int i2, Executor executor) {
        Context context = this.A;
        d dVar = this.E;
        return com.bumptech.glide.request.k.x(context, dVar, obj, this.G, this.C, aVar, i, i2, gVar, jVar, hVar, this.H, fVar, dVar.f(), lVar.b(), executor);
    }

    private com.bumptech.glide.request.e u0(ph.j<TranscodeType> jVar, com.bumptech.glide.request.h<TranscodeType> hVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        return v0(new Object(), jVar, hVar, null, this.F, aVar.x(), aVar.u(), aVar.t(), aVar, executor);
    }

    private com.bumptech.glide.request.e v0(Object obj, ph.j<TranscodeType> jVar, com.bumptech.glide.request.h<TranscodeType> hVar, com.bumptech.glide.request.f fVar, l<?, ? super TranscodeType> lVar, g gVar, int i, int i2, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        com.bumptech.glide.request.b bVar;
        if (this.J != null) {
            bVar = new com.bumptech.glide.request.b(obj, fVar);
            fVar = bVar;
        } else {
            bVar = null;
        }
        com.bumptech.glide.request.e eVarW0 = w0(obj, jVar, hVar, fVar, lVar, gVar, i, i2, aVar, executor);
        if (bVar == null) {
            return eVarW0;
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
        bVar2.o(eVarW0, jVar2.v0(obj, jVar, hVar, bVar2, jVar2.F, jVar2.x(), iU, i3, this.J, executor));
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
    private com.bumptech.glide.request.e w0(Object obj, ph.j<TranscodeType> jVar, com.bumptech.glide.request.h<TranscodeType> hVar, com.bumptech.glide.request.f fVar, l<?, ? super TranscodeType> lVar, g gVar, int i, int i2, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        j<TranscodeType> jVar2 = this.I;
        if (jVar2 == null) {
            if (this.K == null) {
                return M0(obj, jVar, hVar, aVar, fVar, lVar, gVar, i, i2, executor);
            }
            com.bumptech.glide.request.l lVar2 = new com.bumptech.glide.request.l(obj, fVar);
            lVar2.n(M0(obj, jVar, hVar, aVar, lVar2, lVar, gVar, i, i2, executor), M0(obj, jVar, hVar, aVar.e().h0(this.K.floatValue()), lVar2, lVar, y0(gVar), i, i2, executor));
            return lVar2;
        }
        if (this.N) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        l<?, ? super TranscodeType> lVar3 = jVar2.L ? lVar : jVar2.F;
        g gVarX = jVar2.J() ? this.I.x() : y0(gVar);
        int iU = this.I.u();
        int iT = this.I.t();
        if (sh.l.t(i, i2) && !this.I.Q()) {
            iU = aVar.u();
            iT = aVar.t();
        }
        com.bumptech.glide.request.l lVar4 = new com.bumptech.glide.request.l(obj, fVar);
        com.bumptech.glide.request.e eVarM0 = M0(obj, jVar, hVar, aVar, lVar4, lVar, gVar, i, i2, executor);
        this.N = true;
        j jVar3 = (j<TranscodeType>) this.I;
        com.bumptech.glide.request.e eVarV0 = jVar3.v0(obj, jVar, hVar, lVar4, lVar3, gVarX, iU, iT, jVar3, executor);
        this.N = false;
        lVar4.n(eVarM0, eVarV0);
        return lVar4;
    }

    private g y0(g gVar) {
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
    private void z0(List<com.bumptech.glide.request.h<Object>> list) {
        Iterator<com.bumptech.glide.request.h<Object>> it = list.iterator();
        while (it.hasNext()) {
            s0((com.bumptech.glide.request.h) it.next());
        }
    }

    public <Y extends ph.j<TranscodeType>> Y A0(Y y) {
        return (Y) C0(y, null, sh.e.b());
    }

    <Y extends ph.j<TranscodeType>> Y C0(Y y, com.bumptech.glide.request.h<TranscodeType> hVar, Executor executor) {
        return (Y) B0(y, hVar, this, executor);
    }

    public ph.k<ImageView, TranscodeType> D0(ImageView imageView) {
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
        return (ph.k) B0(this.E.a(imageView, this.C), null, aVarS, sh.e.b());
    }

    public j<TranscodeType> F0(com.bumptech.glide.request.h<TranscodeType> hVar) {
        if (G()) {
            return clone().F0(hVar);
        }
        this.H = null;
        return s0(hVar);
    }

    public j<TranscodeType> G0(Bitmap bitmap) {
        return L0(bitmap).a(com.bumptech.glide.request.i.t0(zg.j.b));
    }

    public j<TranscodeType> H0(Uri uri) {
        return L0(uri);
    }

    public j<TranscodeType> I0(Integer num) {
        return L0(num).a(com.bumptech.glide.request.i.u0(rh.a.c(this.A)));
    }

    public j<TranscodeType> J0(Object obj) {
        return L0(obj);
    }

    public j<TranscodeType> K0(String str) {
        return L0(str);
    }

    public ph.j<TranscodeType> N0() {
        return O0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public ph.j<TranscodeType> O0(int i, int i2) {
        return A0(ph.h.b(this.B, i, i2));
    }

    public com.bumptech.glide.request.d<TranscodeType> P0() {
        return Q0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public com.bumptech.glide.request.d<TranscodeType> Q0(int i, int i2) {
        com.bumptech.glide.request.g gVar = new com.bumptech.glide.request.g(i, i2);
        return (com.bumptech.glide.request.d) C0(gVar, gVar, sh.e.a());
    }

    @Deprecated
    public j<TranscodeType> R0(float f) {
        if (G()) {
            return clone().R0(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.K = Float.valueOf(f);
        return e0();
    }

    public j<TranscodeType> s0(com.bumptech.glide.request.h<TranscodeType> hVar) {
        if (G()) {
            return clone().s0(hVar);
        }
        if (hVar != null) {
            if (this.H == null) {
                this.H = new ArrayList();
            }
            this.H.add(hVar);
        }
        return e0();
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> a(com.bumptech.glide.request.a<?> aVar) {
        sh.k.d(aVar);
        return (j) super.a(aVar);
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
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
}
