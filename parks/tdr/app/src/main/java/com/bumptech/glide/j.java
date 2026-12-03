package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: RequestBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j<TranscodeType> extends N3.a<j<TranscodeType>> implements Cloneable {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    protected static final N3.i f15587Z = new N3.i().j(p126z3.a.f21896c).l0(h.LOW).t0(true);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Context f15588A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final k f15589B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Class<TranscodeType> f15590C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final c f15591D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final e f15592E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private l<?, ? super TranscodeType> f15593F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Object f15594G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private List<N3.h<TranscodeType>> f15595H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private j<TranscodeType> f15596I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private j<TranscodeType> f15597J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Float f15598V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f15599W = true;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f15600X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f15601Y;

    /* JADX INFO: compiled from: RequestBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f15603b;

        static {
            int[] iArr = new int[h.values().length];
            f15603b = iArr;
            try {
                iArr[h.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15603b[h.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15603b[h.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15603b[h.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f15602a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15602a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15602a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15602a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15602a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15602a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f15602a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f15602a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    protected j(c cVar, k kVar, Class<TranscodeType> cls, Context context) {
        this.f15591D = cVar;
        this.f15589B = kVar;
        this.f15590C = cls;
        this.f15588A = context;
        this.f15593F = kVar.q(cls);
        this.f15592E = cVar.j();
        K0(kVar.n());
        b(kVar.p());
    }

    private j<TranscodeType> E0(j<TranscodeType> jVar) {
        return jVar.u0(this.f15588A.getTheme()).r0(Q3.a.c(this.f15588A));
    }

    private N3.e F0(O3.i<TranscodeType> iVar, N3.h<TranscodeType> hVar, N3.a<?> aVar, Executor executor) {
        return G0(new Object(), iVar, hVar, null, this.f15593F, aVar.z(), aVar.w(), aVar.v(), aVar, executor);
    }

    private N3.e G0(Object obj, O3.i<TranscodeType> iVar, N3.h<TranscodeType> hVar, N3.f fVar, l<?, ? super TranscodeType> lVar, h hVar2, int i5, int i6, N3.a<?> aVar, Executor executor) {
        N3.b bVar;
        if (this.f15597J != null) {
            bVar = new N3.b(obj, fVar);
            fVar = bVar;
        } else {
            bVar = null;
        }
        N3.e eVarH0 = H0(obj, iVar, hVar, fVar, lVar, hVar2, i5, i6, aVar, executor);
        if (bVar == null) {
            return eVarH0;
        }
        int iW = this.f15597J.w();
        int iV = this.f15597J.v();
        if (R3.l.v(i5, i6) && !this.f15597J.a0()) {
            iW = aVar.w();
            iV = aVar.v();
        }
        int i7 = iV;
        j<TranscodeType> jVar = this.f15597J;
        N3.b bVar2 = bVar;
        bVar2.q(eVarH0, jVar.G0(obj, iVar, hVar, bVar2, jVar.f15593F, jVar.z(), iW, i7, this.f15597J, executor));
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
    private N3.e H0(Object obj, O3.i<TranscodeType> iVar, N3.h<TranscodeType> hVar, N3.f fVar, l<?, ? super TranscodeType> lVar, h hVar2, int i5, int i6, N3.a<?> aVar, Executor executor) {
        j<TranscodeType> jVar = this.f15596I;
        if (jVar == null) {
            if (this.f15598V == null) {
                return W0(obj, iVar, hVar, aVar, fVar, lVar, hVar2, i5, i6, executor);
            }
            N3.l lVar2 = new N3.l(obj, fVar);
            lVar2.p(W0(obj, iVar, hVar, aVar, lVar2, lVar, hVar2, i5, i6, executor), W0(obj, iVar, hVar, aVar.clone().s0(this.f15598V.floatValue()), lVar2, lVar, J0(hVar2), i5, i6, executor));
            return lVar2;
        }
        if (this.f15601Y) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        l<?, ? super TranscodeType> lVar3 = jVar.f15599W ? lVar : jVar.f15593F;
        h hVarZ = jVar.N() ? this.f15596I.z() : J0(hVar2);
        int iW = this.f15596I.w();
        int iV = this.f15596I.v();
        if (R3.l.v(i5, i6) && !this.f15596I.a0()) {
            iW = aVar.w();
            iV = aVar.v();
        }
        N3.l lVar4 = new N3.l(obj, fVar);
        N3.e eVarW0 = W0(obj, iVar, hVar, aVar, lVar4, lVar, hVar2, i5, i6, executor);
        this.f15601Y = true;
        j jVar2 = (j<TranscodeType>) this.f15596I;
        N3.e eVarG0 = jVar2.G0(obj, iVar, hVar, lVar4, lVar3, hVarZ, iW, iV, jVar2, executor);
        this.f15601Y = false;
        lVar4.p(eVarW0, eVarG0);
        return lVar4;
    }

    private h J0(h hVar) {
        int i5 = a.f15603b[hVar.ordinal()];
        if (i5 == 1) {
            return h.NORMAL;
        }
        if (i5 == 2) {
            return h.HIGH;
        }
        if (i5 == 3 || i5 == 4) {
            return h.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + z());
    }

    @SuppressLint({"CheckResult"})
    private void K0(List<N3.h<Object>> list) {
        Iterator<N3.h<Object>> it = list.iterator();
        while (it.hasNext()) {
            C0((N3.h) it.next());
        }
    }

    private <Y extends O3.i<TranscodeType>> Y M0(Y y4, N3.h<TranscodeType> hVar, N3.a<?> aVar, Executor executor) {
        R3.k.d(y4);
        if (!this.f15600X) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        N3.e eVarF0 = F0(y4, hVar, aVar, executor);
        N3.e eVarH = y4.h();
        if (eVarF0.h(eVarH) && !P0(aVar, eVarH)) {
            if (!((N3.e) R3.k.d(eVarH)).isRunning()) {
                eVarH.k();
            }
            return y4;
        }
        this.f15589B.l(y4);
        y4.e(eVarF0);
        this.f15589B.C(y4, eVarF0);
        return y4;
    }

    private boolean P0(N3.a<?> aVar, N3.e eVar) {
        return !aVar.M() && eVar.g();
    }

    private j<TranscodeType> V0(Object obj) {
        if (J()) {
            return clone().V0(obj);
        }
        this.f15594G = obj;
        this.f15600X = true;
        return p0();
    }

    private N3.e W0(Object obj, O3.i<TranscodeType> iVar, N3.h<TranscodeType> hVar, N3.a<?> aVar, N3.f fVar, l<?, ? super TranscodeType> lVar, h hVar2, int i5, int i6, Executor executor) {
        Context context = this.f15588A;
        e eVar = this.f15592E;
        return N3.k.z(context, eVar, obj, this.f15594G, this.f15590C, aVar, i5, i6, hVar2, iVar, hVar, this.f15595H, fVar, eVar.f(), lVar.d(), executor);
    }

    public j<TranscodeType> C0(N3.h<TranscodeType> hVar) {
        if (J()) {
            return clone().C0(hVar);
        }
        if (hVar != null) {
            if (this.f15595H == null) {
                this.f15595H = new ArrayList();
            }
            this.f15595H.add(hVar);
        }
        return p0();
    }

    @Override // N3.a
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> b(N3.a<?> aVar) {
        R3.k.d(aVar);
        return (j) super.b(aVar);
    }

    @Override // N3.a
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> clone() {
        j<TranscodeType> jVar = (j) super.clone();
        jVar.f15593F = jVar.f15593F.clone();
        if (jVar.f15595H != null) {
            jVar.f15595H = new ArrayList(jVar.f15595H);
        }
        j<TranscodeType> jVar2 = jVar.f15596I;
        if (jVar2 != null) {
            jVar.f15596I = jVar2.clone();
        }
        j<TranscodeType> jVar3 = jVar.f15597J;
        if (jVar3 != null) {
            jVar.f15597J = jVar3.clone();
        }
        return jVar;
    }

    public <Y extends O3.i<TranscodeType>> Y L0(Y y4) {
        return (Y) N0(y4, null, R3.e.b());
    }

    <Y extends O3.i<TranscodeType>> Y N0(Y y4, N3.h<TranscodeType> hVar, Executor executor) {
        return (Y) M0(y4, hVar, this, executor);
    }

    public O3.j<ImageView, TranscodeType> O0(ImageView imageView) {
        N3.a aVarD0;
        R3.l.b();
        R3.k.d(imageView);
        if (!Z() && X() && imageView.getScaleType() != null) {
            switch (a.f15602a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarD0 = clone().d0();
                    break;
                case 2:
                    aVarD0 = clone().e0();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarD0 = clone().f0();
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    aVarD0 = clone().e0();
                    break;
                default:
                    aVarD0 = this;
                    break;
            }
        } else {
            aVarD0 = this;
        }
        return (O3.j) M0(this.f15592E.a(imageView, this.f15590C), null, aVarD0, R3.e.b());
    }

    public j<TranscodeType> Q0(N3.h<TranscodeType> hVar) {
        if (J()) {
            return clone().Q0(hVar);
        }
        this.f15595H = null;
        return C0(hVar);
    }

    public j<TranscodeType> R0(Integer num) {
        return E0(V0(num));
    }

    public j<TranscodeType> S0(Object obj) {
        return V0(obj);
    }

    public j<TranscodeType> T0(String str) {
        return V0(str);
    }

    public j<TranscodeType> U0(byte[] bArr) {
        j<TranscodeType> jVarV0 = V0(bArr);
        if (!jVarV0.K()) {
            jVarV0 = jVarV0.b(N3.i.D0(p126z3.a.f21895b));
        }
        return !jVarV0.W() ? jVarV0.b(N3.i.F0(true)) : jVarV0;
    }

    public O3.i<TranscodeType> X0() {
        return Y0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public O3.i<TranscodeType> Y0(int i5, int i6) {
        return L0(O3.g.f(this.f15589B, i5, i6));
    }

    public N3.d<TranscodeType> Z0() {
        return a1(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public N3.d<TranscodeType> a1(int i5, int i6) {
        N3.g gVar = new N3.g(i5, i6);
        return (N3.d) N0(gVar, gVar, R3.e.a());
    }

    public j<TranscodeType> b1(l<?, ? super TranscodeType> lVar) {
        if (J()) {
            return clone().b1(lVar);
        }
        this.f15593F = (l) R3.k.d(lVar);
        this.f15599W = false;
        return p0();
    }

    @Override // N3.a
    public boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (super.equals(jVar) && Objects.equals(this.f15590C, jVar.f15590C) && this.f15593F.equals(jVar.f15593F) && Objects.equals(this.f15594G, jVar.f15594G) && Objects.equals(this.f15595H, jVar.f15595H) && Objects.equals(this.f15596I, jVar.f15596I) && Objects.equals(this.f15597J, jVar.f15597J) && Objects.equals(this.f15598V, jVar.f15598V) && this.f15599W == jVar.f15599W && this.f15600X == jVar.f15600X) {
                return true;
            }
        }
        return false;
    }

    @Override // N3.a
    public int hashCode() {
        return R3.l.r(this.f15600X, R3.l.r(this.f15599W, R3.l.q(this.f15598V, R3.l.q(this.f15597J, R3.l.q(this.f15596I, R3.l.q(this.f15595H, R3.l.q(this.f15594G, R3.l.q(this.f15593F, R3.l.q(this.f15590C, super.hashCode())))))))));
    }
}
