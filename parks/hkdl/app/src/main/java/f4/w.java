package f4;

import android.annotation.SuppressLint;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class w extends d implements c.b {
    private static float C = 1.0f;
    private static final m D = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f12503g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f12505i;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    t[] f12521y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    HashMap<String, t> f12522z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f12501e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f12502f = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f12504h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f12506j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f12507k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f12508l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f12509m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f12510n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f12511o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f12512p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f12513q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f12514r = 300;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f12515s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f12516t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f12517u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12518v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f12519w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private m f12520x = D;
    private float A = -1.0f;
    String B = null;

    private float E(float f6) {
        if (f6 < 0.0f) {
            return 0.0f;
        }
        int i6 = this.f12516t;
        return i6 != -1 ? Math.min(f6, i6 + 1) : f6;
    }

    private void H() {
        ArrayList<d.a> arrayList;
        if (this.f12513q) {
            return;
        }
        T();
        this.f12513q = true;
        this.f12423d = false;
        boolean z6 = (this.f12510n || this.f12509m) && this.f12420a != null;
        if (z6 && !this.f12509m) {
            R();
        }
        this.f12509m = false;
        this.f12510n = false;
        this.f12511o = false;
        this.f12508l = -1L;
        this.f12501e = -1L;
        if (z6 && (arrayList = this.f12420a) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((d.a) arrayList2.get(i6)).c(this, this.f12505i);
            }
        }
        this.f12505i = false;
        p4.n.b();
    }

    private int J(float f6) {
        float fE = E(f6);
        double d7 = fE;
        double dFloor = Math.floor(d7);
        if (d7 == dFloor && fE > 0.0f) {
            dFloor -= 1.0d;
        }
        return (int) dFloor;
    }

    private float K(float f6, boolean z6) {
        float fE = E(f6);
        int iJ = J(fE);
        float f7 = fE - iJ;
        return e0(iJ, z6) ? 1.0f - f7 : f7;
    }

    static float L() {
        return C;
    }

    private long N() {
        return (long) (this.f12514r * U());
    }

    private boolean Q() {
        return this.f12508l >= 0;
    }

    private void R() {
        ArrayList<d.a> arrayList = this.f12420a;
        if (arrayList != null && !this.f12511o) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((d.a) arrayList2.get(i6)).e(this, this.f12505i);
            }
        }
        this.f12511o = true;
    }

    public static w S(float... fArr) {
        w wVar = new w();
        wVar.b0(fArr);
        return wVar;
    }

    private void T() {
        if (this.f12518v) {
            d.r(this);
        }
    }

    private float U() {
        float f6 = this.A;
        return f6 >= 0.0f ? f6 : C;
    }

    private boolean e0(int i6, boolean z6) {
        if (i6 > 0 && this.f12517u == 2) {
            int i7 = this.f12516t;
            if (i6 < i7 + 1 || i7 == -1) {
                if (z6) {
                    return i6 % 2 == 0;
                }
                return i6 % 2 != 0;
            }
        }
        return z6;
    }

    private void f0(boolean z6) {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        this.f12505i = z6;
        this.f12518v = !this.f12519w;
        if (z6) {
            float f6 = this.f12502f;
            if (f6 != -1.0f && f6 != 0.0f) {
                int i6 = this.f12516t;
                if (i6 == -1) {
                    this.f12502f = 1.0f - ((float) (((double) f6) - Math.floor(f6)));
                } else {
                    this.f12502f = (i6 + 1) - f6;
                }
            }
        }
        this.f12510n = true;
        this.f12423d = false;
        this.f12509m = false;
        this.f12513q = false;
        this.f12508l = -1L;
        this.f12501e = -1L;
        if (this.f12515s == 0 || this.f12502f >= 0.0f || this.f12505i) {
            g0();
            float f7 = this.f12502f;
            if (f7 == -1.0f) {
                Y(0L);
            } else {
                V(f7);
            }
        }
        z();
    }

    private void g0() {
        p4.n.a(M());
        this.f12513q = false;
        P();
        this.f12509m = true;
        float f6 = this.f12502f;
        if (f6 >= 0.0f) {
            this.f12506j = f6;
        } else {
            this.f12506j = 0.0f;
        }
        if (this.f12420a != null) {
            R();
        }
    }

    private void z() {
        if (this.f12518v) {
            d.b(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    boolean C(long j6) {
        boolean z6 = false;
        if (this.f12509m) {
            long jN = N();
            float f6 = jN > 0 ? (j6 - this.f12501e) / jN : 1.0f;
            boolean z7 = ((int) f6) > ((int) this.f12506j);
            int i6 = this.f12516t;
            boolean z8 = f6 >= ((float) (i6 + 1)) && i6 != -1;
            if (jN == 0) {
                z6 = true;
            } else if (z7 && !z8) {
                ArrayList<d.a> arrayList = this.f12420a;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        this.f12420a.get(i7).a(this);
                    }
                }
            } else if (z8) {
                z6 = true;
            }
            float fE = E(f6);
            this.f12506j = fE;
            D(K(fE, this.f12505i));
        }
        return z6;
    }

    void D(float f6) {
        float interpolation = this.f12520x.getInterpolation(f6);
        this.f12507k = interpolation;
        int length = this.f12521y.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f12521y[i6].a(interpolation);
        }
        ArrayList<d.b> arrayList = this.f12422c;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                this.f12422c.get(i7).a(this);
            }
        }
    }

    @Override // f4.d
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public w clone() {
        w wVar = (w) super.clone();
        if (this.f12422c != null) {
            wVar.f12422c = new ArrayList<>(this.f12422c);
        }
        wVar.f12502f = -1.0f;
        wVar.f12505i = false;
        wVar.f12512p = false;
        wVar.f12510n = false;
        wVar.f12509m = false;
        wVar.f12423d = false;
        wVar.f12504h = false;
        wVar.f12511o = false;
        wVar.f12501e = -1L;
        wVar.f12513q = false;
        wVar.f12503g = -1L;
        wVar.f12508l = -1L;
        wVar.f12506j = 0.0f;
        wVar.f12507k = 0.0f;
        wVar.f12518v = true;
        wVar.f12519w = false;
        t[] tVarArr = this.f12521y;
        if (tVarArr != null) {
            int length = tVarArr.length;
            wVar.f12521y = new t[length];
            wVar.f12522z = new HashMap<>(length);
            for (int i6 = 0; i6 < length; i6++) {
                t tVarClone = tVarArr[i6].clone();
                wVar.f12521y[i6] = tVarClone;
                wVar.f12522z.put(tVarClone.h(), tVarClone);
            }
        }
        return wVar;
    }

    public Object I() {
        t[] tVarArr = this.f12521y;
        if (tVarArr == null || tVarArr.length <= 0) {
            return null;
        }
        return tVarArr[0].d();
    }

    public String M() {
        String str = this.B;
        return str == null ? "animator" : str;
    }

    @SuppressLint({"ArrayReturn"})
    public t[] O() {
        return this.f12521y;
    }

    void P() {
        if (this.f12512p) {
            return;
        }
        int length = this.f12521y.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f12521y[i6].j();
        }
        this.f12512p = true;
    }

    public void V(float f6) {
        P();
        float fE = E(f6);
        if (Q()) {
            this.f12501e = AnimationUtils.currentAnimationTimeMillis() - ((long) (N() * fE));
        } else {
            this.f12502f = fE;
        }
        this.f12506j = fE;
        D(K(fE, this.f12505i));
    }

    public void Y(long j6) {
        long j7 = this.f12514r;
        V(j7 > 0 ? j6 / j7 : 1.0f);
    }

    @Override // f4.d
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public w u(long j6) {
        if (j6 >= 0) {
            this.f12514r = j6;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j6);
    }

    @Override // f4.c.b
    public final boolean a(long j6) {
        if (this.f12501e < 0) {
            this.f12501e = this.f12505i ? j6 : ((long) (this.f12515s * U())) + j6;
        }
        if (this.f12423d) {
            this.f12503g = j6;
            T();
            return false;
        }
        if (this.f12504h) {
            this.f12504h = false;
            long j7 = this.f12503g;
            if (j7 > 0) {
                this.f12501e += j6 - j7;
            }
        }
        if (!this.f12509m) {
            if (this.f12501e > j6 && this.f12502f == -1.0f) {
                return false;
            }
            this.f12509m = true;
            g0();
        }
        if (this.f12508l < 0 && this.f12502f >= 0.0f) {
            this.f12501e = j6 - ((long) (N() * this.f12502f));
            this.f12502f = -1.0f;
        }
        this.f12508l = j6;
        boolean zC = C(Math.max(j6, this.f12501e));
        if (zC) {
            H();
        }
        return zC;
    }

    public void b0(float... fArr) {
        if (fArr == null || fArr.length == 0) {
            return;
        }
        t[] tVarArr = this.f12521y;
        if (tVarArr == null || tVarArr.length == 0) {
            d0(t.l("", fArr));
        } else {
            tVarArr[0].n(fArr);
        }
        this.f12512p = false;
    }

    public void c0(long j6) {
        if (j6 < 0) {
            j6 = 0;
        }
        this.f12515s = j6;
    }

    @Override // f4.d
    public void cancel() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (this.f12513q) {
            return;
        }
        if ((this.f12510n || this.f12509m) && this.f12420a != null) {
            if (!this.f12509m) {
                R();
            }
            Iterator it = ((ArrayList) this.f12420a.clone()).iterator();
            while (it.hasNext()) {
                ((d.a) it.next()).f(this);
            }
        }
        H();
    }

    public void d0(t... tVarArr) {
        int length = tVarArr.length;
        this.f12521y = tVarArr;
        this.f12522z = new HashMap<>(length);
        for (t tVar : tVarArr) {
            this.f12522z.put(tVar.h(), tVar);
        }
        this.f12512p = false;
    }

    @Override // f4.d
    public void g() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (!this.f12509m) {
            g0();
            this.f12510n = true;
        } else if (!this.f12512p) {
            P();
        }
        D(e0(this.f12516t, this.f12505i) ? 0.0f : 1.0f);
        H();
    }

    @Override // f4.d
    public long h() {
        return this.f12514r;
    }

    @Override // f4.d
    public long j() {
        return this.f12515s;
    }

    @Override // f4.d
    public long k() {
        int i6 = this.f12516t;
        if (i6 == -1) {
            return -1L;
        }
        return this.f12515s + (this.f12514r * ((long) (i6 + 1)));
    }

    @Override // f4.d
    boolean l() {
        return this.f12512p;
    }

    @Override // f4.d
    public boolean m() {
        return this.f12509m;
    }

    @Override // f4.d
    public boolean n() {
        return this.f12510n;
    }

    @Override // f4.d
    boolean o(long j6) {
        if (this.f12518v) {
            return false;
        }
        return a(j6);
    }

    @Override // f4.d
    public void t() {
        if (Q()) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f12501e = jCurrentAnimationTimeMillis - (N() - (jCurrentAnimationTimeMillis - this.f12501e));
            this.f12505i = !this.f12505i;
            return;
        }
        if (!this.f12510n) {
            f0(true);
        } else {
            this.f12505i = !this.f12505i;
            g();
        }
    }

    public String toString() {
        String str = "ValueAnimator@" + Integer.toHexString(hashCode());
        if (this.f12521y != null) {
            for (int i6 = 0; i6 < this.f12521y.length; i6++) {
                str = str + "\n    " + this.f12521y[i6].toString();
            }
        }
        return str;
    }

    @Override // f4.d
    public void v(m mVar) {
        if (mVar != null) {
            this.f12520x = mVar;
        } else {
            this.f12520x = new q();
        }
    }

    @Override // f4.d
    void w(boolean z6) {
        P();
        D((this.f12516t % 2 == 1 && this.f12517u == 2) ? 0.0f : z6 ? 0.0f : 1.0f);
    }

    @Override // f4.d
    public void x() {
        f0(false);
    }

    @Override // f4.d
    void y(boolean z6) {
        this.f12519w = true;
        if (z6) {
            t();
        } else {
            x();
        }
        this.f12519w = false;
    }
}
