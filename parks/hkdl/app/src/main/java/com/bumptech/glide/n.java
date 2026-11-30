package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class n<TranscodeType> extends com.bumptech.glide.request.a<n<TranscodeType>> implements Cloneable {
    protected static final com.bumptech.glide.request.g O = new com.bumptech.glide.request.g().g(wg.j.c).g0(j.LOW).r0(true);
    private final Context A;
    private final o B;
    private final Class<TranscodeType> C;
    private final b D;
    private final d E;
    private p<?, ? super TranscodeType> F;
    private Object G;
    private List<com.bumptech.glide.request.f<TranscodeType>> H;
    private n<TranscodeType> I;
    private n<TranscodeType> J;
    private Float K;
    private boolean L = true;
    private boolean M;
    private boolean N;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[j.values().length];
            b = iArr;
            try {
                iArr[j.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[j.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[j.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[j.IMMEDIATE.ordinal()] = 4;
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
    protected n(b bVar, o oVar, Class<TranscodeType> cls, Context context) {
        this.D = bVar;
        this.B = oVar;
        this.C = cls;
        this.A = context;
        this.F = oVar.j(cls);
        this.E = bVar.i();
        K0(oVar.h());
        a(oVar.i());
    }

    private n<TranscodeType> C0(n<TranscodeType> nVar) {
        return nVar.s0(this.A.getTheme()).p0(oh.a.c(this.A));
    }

    private com.bumptech.glide.request.d D0(mh.i<TranscodeType> iVar, com.bumptech.glide.request.f<TranscodeType> fVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        return E0(new Object(), iVar, fVar, null, this.F, aVar.y(), aVar.v(), aVar.u(), aVar, executor);
    }

    private com.bumptech.glide.request.d E0(Object obj, mh.i<TranscodeType> iVar, com.bumptech.glide.request.f<TranscodeType> fVar, com.bumptech.glide.request.e eVar, p<?, ? super TranscodeType> pVar, j jVar, int i, int i2, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        com.bumptech.glide.request.b bVar;
        if (this.J != null) {
            bVar = new com.bumptech.glide.request.b(obj, eVar);
            eVar = bVar;
        } else {
            bVar = null;
        }
        com.bumptech.glide.request.d dVarF0 = F0(obj, iVar, fVar, eVar, pVar, jVar, i, i2, aVar, executor);
        if (bVar == null) {
            return dVarF0;
        }
        int iV = this.J.v();
        int iU = this.J.u();
        if (ph.l.u(i, i2) && !this.J.T()) {
            iV = aVar.v();
            iU = aVar.u();
        }
        int i3 = iU;
        n<TranscodeType> nVar = this.J;
        com.bumptech.glide.request.b bVar2 = bVar;
        bVar2.o(dVarF0, nVar.E0(obj, iVar, fVar, bVar2, nVar.F, nVar.y(), iV, i3, this.J, executor));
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
    private com.bumptech.glide.request.d F0(Object obj, mh.i<TranscodeType> iVar, com.bumptech.glide.request.f<TranscodeType> fVar, com.bumptech.glide.request.e eVar, p<?, ? super TranscodeType> pVar, j jVar, int i, int i2, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        n<TranscodeType> nVar = this.I;
        if (nVar == null) {
            if (this.K == null) {
                return Y0(obj, iVar, fVar, aVar, eVar, pVar, jVar, i, i2, executor);
            }
            com.bumptech.glide.request.j jVar2 = new com.bumptech.glide.request.j(obj, eVar);
            jVar2.n(Y0(obj, iVar, fVar, aVar, jVar2, pVar, jVar, i, i2, executor), Y0(obj, iVar, fVar, aVar.clone().q0(this.K.floatValue()), jVar2, pVar, J0(jVar), i, i2, executor));
            return jVar2;
        }
        if (this.N) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        p<?, ? super TranscodeType> pVar2 = nVar.L ? pVar : nVar.F;
        j jVarY = nVar.M() ? this.I.y() : J0(jVar);
        int iV = this.I.v();
        int iU = this.I.u();
        if (ph.l.u(i, i2) && !this.I.T()) {
            iV = aVar.v();
            iU = aVar.u();
        }
        com.bumptech.glide.request.j jVar3 = new com.bumptech.glide.request.j(obj, eVar);
        com.bumptech.glide.request.d dVarY0 = Y0(obj, iVar, fVar, aVar, jVar3, pVar, jVar, i, i2, executor);
        this.N = true;
        n nVar2 = (n<TranscodeType>) this.I;
        com.bumptech.glide.request.d dVarE0 = nVar2.E0(obj, iVar, fVar, jVar3, pVar2, jVarY, iV, iU, nVar2, executor);
        this.N = false;
        jVar3.n(dVarY0, dVarE0);
        return jVar3;
    }

    private j J0(j jVar) {
        int i = a.b[jVar.ordinal()];
        if (i == 1) {
            return j.NORMAL;
        }
        if (i == 2) {
            return j.HIGH;
        }
        if (i == 3 || i == 4) {
            return j.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + y());
    }

    @SuppressLint({"CheckResult"})
    private void K0(List<com.bumptech.glide.request.f<Object>> list) {
        Iterator<com.bumptech.glide.request.f<Object>> it = list.iterator();
        while (it.hasNext()) {
            A0((com.bumptech.glide.request.f) it.next());
        }
    }

    private <Y extends mh.i<TranscodeType>> Y M0(Y y, com.bumptech.glide.request.f<TranscodeType> fVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        ph.k.e(y);
        if (!this.M) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        com.bumptech.glide.request.d dVarD0 = D0(y, fVar, aVar, executor);
        com.bumptech.glide.request.d request = y.getRequest();
        if (dVarD0.g(request) && !P0(aVar, request)) {
            if (!((com.bumptech.glide.request.d) ph.k.e(request)).isRunning()) {
                request.i();
            }
            return y;
        }
        this.B.f(y);
        y.setRequest(dVarD0);
        this.B.t(y, dVarD0);
        return y;
    }

    private boolean P0(com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.d dVar) {
        return !aVar.L() && dVar.a();
    }

    private n<TranscodeType> W0(Object obj) {
        if (J()) {
            return clone().W0(obj);
        }
        this.G = obj;
        this.M = true;
        return n0();
    }

    private n<TranscodeType> X0(Uri uri, n<TranscodeType> nVar) {
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? nVar : C0(nVar);
    }

    private com.bumptech.glide.request.d Y0(Object obj, mh.i<TranscodeType> iVar, com.bumptech.glide.request.f<TranscodeType> fVar, com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.e eVar, p<?, ? super TranscodeType> pVar, j jVar, int i, int i2, Executor executor) {
        Context context = this.A;
        d dVar = this.E;
        return com.bumptech.glide.request.i.x(context, dVar, obj, this.G, this.C, aVar, i, i2, jVar, iVar, fVar, this.H, eVar, dVar.f(), pVar.b(), executor);
    }

    public n<TranscodeType> A0(com.bumptech.glide.request.f<TranscodeType> fVar) {
        if (J()) {
            return clone().A0(fVar);
        }
        if (fVar != null) {
            if (this.H == null) {
                this.H = new ArrayList();
            }
            this.H.add(fVar);
        }
        return n0();
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public n<TranscodeType> a(com.bumptech.glide.request.a<?> aVar) {
        ph.k.e(aVar);
        return (n) super.a(aVar);
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public n<TranscodeType> clone() {
        n<TranscodeType> nVar = (n) super.clone();
        nVar.F = nVar.F.clone();
        if (nVar.H != null) {
            nVar.H = new ArrayList(nVar.H);
        }
        n<TranscodeType> nVar2 = nVar.I;
        if (nVar2 != null) {
            nVar.I = nVar2.clone();
        }
        n<TranscodeType> nVar3 = nVar.J;
        if (nVar3 != null) {
            nVar.J = nVar3.clone();
        }
        return nVar;
    }

    Object H0() {
        return this.G;
    }

    o I0() {
        return this.B;
    }

    public <Y extends mh.i<TranscodeType>> Y L0(Y y) {
        return (Y) N0(y, null, ph.e.b());
    }

    <Y extends mh.i<TranscodeType>> Y N0(Y y, com.bumptech.glide.request.f<TranscodeType> fVar, Executor executor) {
        return (Y) M0(y, fVar, this, executor);
    }

    public mh.j<ImageView, TranscodeType> O0(ImageView imageView) {
        com.bumptech.glide.request.a aVarV;
        ph.l.a();
        ph.k.e(imageView);
        if (!S() && Q() && imageView.getScaleType() != null) {
            switch (a.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarV = clone().V();
                    break;
                case 2:
                    aVarV = clone().Y();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarV = clone().Z();
                    break;
                case 6:
                    aVarV = clone().Y();
                    break;
                default:
                    aVarV = this;
                    break;
            }
        } else {
            aVarV = this;
        }
        return (mh.j) M0(this.E.a(imageView, this.C), null, aVarV, ph.e.b());
    }

    public n<TranscodeType> Q0(com.bumptech.glide.request.f<TranscodeType> fVar) {
        if (J()) {
            return clone().Q0(fVar);
        }
        this.H = null;
        return A0(fVar);
    }

    public n<TranscodeType> R0(Drawable drawable) {
        return W0(drawable).a(com.bumptech.glide.request.g.B0(wg.j.b));
    }

    public n<TranscodeType> S0(Uri uri) {
        return X0(uri, W0(uri));
    }

    public n<TranscodeType> T0(Integer num) {
        return C0(W0(num));
    }

    public n<TranscodeType> U0(Object obj) {
        return W0(obj);
    }

    public n<TranscodeType> V0(String str) {
        return W0(str);
    }

    @Override // com.bumptech.glide.request.a
    public boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (super.equals(nVar) && Objects.equals(this.C, nVar.C) && this.F.equals(nVar.F) && Objects.equals(this.G, nVar.G) && Objects.equals(this.H, nVar.H) && Objects.equals(this.I, nVar.I) && Objects.equals(this.J, nVar.J) && Objects.equals(this.K, nVar.K) && this.L == nVar.L && this.M == nVar.M) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.a
    public int hashCode() {
        return ph.l.q(this.M, ph.l.q(this.L, ph.l.p(this.K, ph.l.p(this.J, ph.l.p(this.I, ph.l.p(this.H, ph.l.p(this.G, ph.l.p(this.F, ph.l.p(this.C, super.hashCode())))))))));
    }
}
