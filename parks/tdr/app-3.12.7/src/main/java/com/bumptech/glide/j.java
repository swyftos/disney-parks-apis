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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j<TranscodeType> extends M3.a<j<TranscodeType>> implements Cloneable {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    protected static final M3.i f25065Z = new M3.i().j(p317y3.a.f60915c).l0(h.LOW).t0(true);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Context f25066A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final k f25067B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Class<TranscodeType> f25068C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final c f25069D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final e f25070E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private l<?, ? super TranscodeType> f25071F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Object f25072G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private List<M3.h<TranscodeType>> f25073H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private j<TranscodeType> f25074I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private j<TranscodeType> f25075J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Float f25076V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f25077W = true;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f25078X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f25079Y;

    /* JADX INFO: compiled from: RequestBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f25081b;

        static {
            int[] iArr = new int[h.values().length];
            f25081b = iArr;
            try {
                iArr[h.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25081b[h.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25081b[h.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25081b[h.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f25080a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25080a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25080a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25080a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25080a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25080a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f25080a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f25080a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    protected j(c cVar, k kVar, Class<TranscodeType> cls, Context context) {
        this.f25069D = cVar;
        this.f25067B = kVar;
        this.f25068C = cls;
        this.f25066A = context;
        this.f25071F = kVar.q(cls);
        this.f25070E = cVar.j();
        K0(kVar.n());
        b(kVar.p());
    }

    private j<TranscodeType> E0(j<TranscodeType> jVar) {
        return jVar.u0(this.f25066A.getTheme()).r0(P3.a.c(this.f25066A));
    }

    private M3.e F0(N3.i<TranscodeType> iVar, M3.h<TranscodeType> hVar, M3.a<?> aVar, Executor executor) {
        return G0(new Object(), iVar, hVar, null, this.f25071F, aVar.z(), aVar.w(), aVar.v(), aVar, executor);
    }

    private M3.e G0(Object obj, N3.i<TranscodeType> iVar, M3.h<TranscodeType> hVar, M3.f fVar, l<?, ? super TranscodeType> lVar, h hVar2, int i10, int i11, M3.a<?> aVar, Executor executor) {
        M3.b bVar;
        if (this.f25075J != null) {
            bVar = new M3.b(obj, fVar);
            fVar = bVar;
        } else {
            bVar = null;
        }
        M3.e eVarH0 = H0(obj, iVar, hVar, fVar, lVar, hVar2, i10, i11, aVar, executor);
        if (bVar == null) {
            return eVarH0;
        }
        int iW = this.f25075J.w();
        int iV = this.f25075J.v();
        if (Q3.l.v(i10, i11) && !this.f25075J.a0()) {
            iW = aVar.w();
            iV = aVar.v();
        }
        int i12 = iV;
        j<TranscodeType> jVar = this.f25075J;
        M3.b bVar2 = bVar;
        bVar2.q(eVarH0, jVar.G0(obj, iVar, hVar, bVar2, jVar.f25071F, jVar.z(), iW, i12, this.f25075J, executor));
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
    private M3.e H0(Object obj, N3.i<TranscodeType> iVar, M3.h<TranscodeType> hVar, M3.f fVar, l<?, ? super TranscodeType> lVar, h hVar2, int i10, int i11, M3.a<?> aVar, Executor executor) {
        j<TranscodeType> jVar = this.f25074I;
        if (jVar == null) {
            if (this.f25076V == null) {
                return W0(obj, iVar, hVar, aVar, fVar, lVar, hVar2, i10, i11, executor);
            }
            M3.l lVar2 = new M3.l(obj, fVar);
            lVar2.p(W0(obj, iVar, hVar, aVar, lVar2, lVar, hVar2, i10, i11, executor), W0(obj, iVar, hVar, aVar.clone().s0(this.f25076V.floatValue()), lVar2, lVar, J0(hVar2), i10, i11, executor));
            return lVar2;
        }
        if (this.f25079Y) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        l<?, ? super TranscodeType> lVar3 = jVar.f25077W ? lVar : jVar.f25071F;
        h hVarZ = jVar.P() ? this.f25074I.z() : J0(hVar2);
        int iW = this.f25074I.w();
        int iV = this.f25074I.v();
        if (Q3.l.v(i10, i11) && !this.f25074I.a0()) {
            iW = aVar.w();
            iV = aVar.v();
        }
        M3.l lVar4 = new M3.l(obj, fVar);
        M3.e eVarW0 = W0(obj, iVar, hVar, aVar, lVar4, lVar, hVar2, i10, i11, executor);
        this.f25079Y = true;
        j<TranscodeType> jVar2 = this.f25074I;
        M3.e eVarG0 = jVar2.G0(obj, iVar, hVar, lVar4, lVar3, hVarZ, iW, iV, jVar2, executor);
        this.f25079Y = false;
        lVar4.p(eVarW0, eVarG0);
        return lVar4;
    }

    private h J0(h hVar) {
        int i10 = a.f25081b[hVar.ordinal()];
        if (i10 == 1) {
            return h.NORMAL;
        }
        if (i10 == 2) {
            return h.HIGH;
        }
        if (i10 == 3 || i10 == 4) {
            return h.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + z());
    }

    @SuppressLint({"CheckResult"})
    private void K0(List<M3.h<Object>> list) {
        Iterator<M3.h<Object>> it = list.iterator();
        while (it.hasNext()) {
            C0((M3.h) it.next());
        }
    }

    private <Y extends N3.i<TranscodeType>> Y M0(Y y10, M3.h<TranscodeType> hVar, M3.a<?> aVar, Executor executor) {
        Q3.k.d(y10);
        if (!this.f25078X) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        M3.e eVarF0 = F0(y10, hVar, aVar, executor);
        M3.e eVarF = y10.f();
        if (eVarF0.d(eVarF) && !P0(aVar, eVarF)) {
            if (!((M3.e) Q3.k.d(eVarF)).isRunning()) {
                eVarF.k();
            }
            return y10;
        }
        this.f25067B.l(y10);
        y10.a(eVarF0);
        this.f25067B.C(y10, eVarF0);
        return y10;
    }

    private boolean P0(M3.a<?> aVar, M3.e eVar) {
        return !aVar.O() && eVar.h();
    }

    private j<TranscodeType> V0(Object obj) {
        if (L()) {
            return clone().V0(obj);
        }
        this.f25072G = obj;
        this.f25078X = true;
        return p0();
    }

    private M3.e W0(Object obj, N3.i<TranscodeType> iVar, M3.h<TranscodeType> hVar, M3.a<?> aVar, M3.f fVar, l<?, ? super TranscodeType> lVar, h hVar2, int i10, int i11, Executor executor) {
        Context context = this.f25066A;
        e eVar = this.f25070E;
        return M3.k.z(context, eVar, obj, this.f25072G, this.f25068C, aVar, i10, i11, hVar2, iVar, hVar, this.f25073H, fVar, eVar.f(), lVar.d(), executor);
    }

    public j<TranscodeType> C0(M3.h<TranscodeType> hVar) {
        if (L()) {
            return clone().C0(hVar);
        }
        if (hVar != null) {
            if (this.f25073H == null) {
                this.f25073H = new ArrayList();
            }
            this.f25073H.add(hVar);
        }
        return p0();
    }

    @Override // M3.a
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> b(M3.a<?> aVar) {
        Q3.k.d(aVar);
        return (j) super.b(aVar);
    }

    @Override // M3.a
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public j<TranscodeType> clone() {
        j<TranscodeType> jVar = (j) super.clone();
        jVar.f25071F = jVar.f25071F.clone();
        if (jVar.f25073H != null) {
            jVar.f25073H = new ArrayList(jVar.f25073H);
        }
        j<TranscodeType> jVar2 = jVar.f25074I;
        if (jVar2 != null) {
            jVar.f25074I = jVar2.clone();
        }
        j<TranscodeType> jVar3 = jVar.f25075J;
        if (jVar3 != null) {
            jVar.f25075J = jVar3.clone();
        }
        return jVar;
    }

    public <Y extends N3.i<TranscodeType>> Y L0(Y y10) {
        return (Y) N0(y10, null, Q3.e.b());
    }

    <Y extends N3.i<TranscodeType>> Y N0(Y y10, M3.h<TranscodeType> hVar, Executor executor) {
        return (Y) M0(y10, hVar, this, executor);
    }

    public N3.j<ImageView, TranscodeType> O0(ImageView imageView) {
        M3.a aVarD0;
        Q3.l.b();
        Q3.k.d(imageView);
        if (!Z() && X() && imageView.getScaleType() != null) {
            switch (a.f25080a[imageView.getScaleType().ordinal()]) {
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
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    aVarD0 = clone().e0();
                    break;
                default:
                    aVarD0 = this;
                    break;
            }
        } else {
            aVarD0 = this;
        }
        return (N3.j) M0(this.f25070E.a(imageView, this.f25068C), null, aVarD0, Q3.e.b());
    }

    public j<TranscodeType> Q0(M3.h<TranscodeType> hVar) {
        if (L()) {
            return clone().Q0(hVar);
        }
        this.f25073H = null;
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
        if (!jVarV0.M()) {
            jVarV0 = jVarV0.b(M3.i.D0(p317y3.a.f60914b));
        }
        return !jVarV0.W() ? jVarV0.b(M3.i.F0(true)) : jVarV0;
    }

    public N3.i<TranscodeType> X0() {
        return Y0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public N3.i<TranscodeType> Y0(int i10, int i11) {
        return L0(N3.g.d(this.f25067B, i10, i11));
    }

    public M3.d<TranscodeType> Z0() {
        return a1(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public M3.d<TranscodeType> a1(int i10, int i11) {
        M3.g gVar = new M3.g(i10, i11);
        return (M3.d) N0(gVar, gVar, Q3.e.a());
    }

    public j<TranscodeType> b1(l<?, ? super TranscodeType> lVar) {
        if (L()) {
            return clone().b1(lVar);
        }
        this.f25071F = (l) Q3.k.d(lVar);
        this.f25077W = false;
        return p0();
    }

    @Override // M3.a
    public boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (super.equals(jVar) && Objects.equals(this.f25068C, jVar.f25068C) && this.f25071F.equals(jVar.f25071F) && Objects.equals(this.f25072G, jVar.f25072G) && Objects.equals(this.f25073H, jVar.f25073H) && Objects.equals(this.f25074I, jVar.f25074I) && Objects.equals(this.f25075J, jVar.f25075J) && Objects.equals(this.f25076V, jVar.f25076V) && this.f25077W == jVar.f25077W && this.f25078X == jVar.f25078X) {
                return true;
            }
        }
        return false;
    }

    @Override // M3.a
    public int hashCode() {
        return Q3.l.r(this.f25078X, Q3.l.r(this.f25077W, Q3.l.q(this.f25076V, Q3.l.q(this.f25075J, Q3.l.q(this.f25074I, Q3.l.q(this.f25073H, Q3.l.q(this.f25072G, Q3.l.q(this.f25071F, Q3.l.q(this.f25068C, super.hashCode())))))))));
    }
}
