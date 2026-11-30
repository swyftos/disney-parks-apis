package j4;

import android.annotation.SuppressLint;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class w extends d implements c.b {
    private static float C = 1.0f;
    private static final m D = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f17191g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17193i;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    t[] f17209y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    HashMap<String, t> f17210z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f17189e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f17190f = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17192h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f17194j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f17195k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f17196l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f17197m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f17198n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f17199o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f17200p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f17201q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f17202r = 300;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f17203s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f17204t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f17205u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f17206v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f17207w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private m f17208x = D;
    private float A = -1.0f;
    String B = null;

    private float B(float f6) {
        if (f6 < 0.0f) {
            return 0.0f;
        }
        int i6 = this.f17204t;
        return i6 != -1 ? Math.min(f6, i6 + 1) : f6;
    }

    private void E() {
        ArrayList<d.a> arrayList;
        if (this.f17201q) {
            return;
        }
        R();
        this.f17201q = true;
        this.f17111d = false;
        boolean z5 = (this.f17198n || this.f17197m) && this.f17108a != null;
        if (z5 && !this.f17197m) {
            P();
        }
        this.f17197m = false;
        this.f17198n = false;
        this.f17199o = false;
        this.f17196l = -1L;
        this.f17189e = -1L;
        if (z5 && (arrayList = this.f17108a) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((d.a) arrayList2.get(i6)).onAnimationEnd(this, this.f17193i);
            }
        }
        this.f17193i = false;
        t4.o.b();
    }

    private int G(float f6) {
        float fB = B(f6);
        double d6 = fB;
        double dFloor = Math.floor(d6);
        if (d6 == dFloor && fB > 0.0f) {
            dFloor -= 1.0d;
        }
        return (int) dFloor;
    }

    private float I(float f6, boolean z5) {
        float fB = B(f6);
        int iG = G(fB);
        float f7 = fB - iG;
        return Z(iG, z5) ? 1.0f - f7 : f7;
    }

    static float J() {
        return C;
    }

    private long L() {
        return (long) (this.f17202r * S());
    }

    private boolean O() {
        return this.f17196l >= 0;
    }

    private void P() {
        ArrayList<d.a> arrayList = this.f17108a;
        if (arrayList != null && !this.f17199o) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((d.a) arrayList2.get(i6)).onAnimationStart(this, this.f17193i);
            }
        }
        this.f17199o = true;
    }

    public static w Q(float... fArr) {
        w wVar = new w();
        wVar.W(fArr);
        return wVar;
    }

    private void R() {
        if (this.f17206v) {
            d.p(this);
        }
    }

    private float S() {
        float f6 = this.A;
        return f6 >= 0.0f ? f6 : C;
    }

    private boolean Z(int i6, boolean z5) {
        if (i6 > 0 && this.f17205u == 2) {
            int i7 = this.f17204t;
            if (i6 < i7 + 1 || i7 == -1) {
                if (z5) {
                    return i6 % 2 == 0;
                }
                return i6 % 2 != 0;
            }
        }
        return z5;
    }

    private void a0(boolean z5) {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        this.f17193i = z5;
        this.f17206v = !this.f17207w;
        if (z5) {
            float f6 = this.f17190f;
            if (f6 != -1.0f && f6 != 0.0f) {
                int i6 = this.f17204t;
                if (i6 == -1) {
                    this.f17190f = 1.0f - ((float) (((double) f6) - Math.floor(f6)));
                } else {
                    this.f17190f = (i6 + 1) - f6;
                }
            }
        }
        this.f17198n = true;
        this.f17111d = false;
        this.f17197m = false;
        this.f17201q = false;
        this.f17196l = -1L;
        this.f17189e = -1L;
        if (this.f17203s == 0 || this.f17190f >= 0.0f || this.f17193i) {
            b0();
            float f7 = this.f17190f;
            if (f7 == -1.0f) {
                U(0L);
            } else {
                T(f7);
            }
        }
        y();
    }

    private void b0() {
        t4.o.a(K());
        this.f17201q = false;
        N();
        this.f17197m = true;
        float f6 = this.f17190f;
        if (f6 >= 0.0f) {
            this.f17194j = f6;
        } else {
            this.f17194j = 0.0f;
        }
        if (this.f17108a != null) {
            P();
        }
    }

    private void y() {
        if (this.f17206v) {
            d.b(this);
        }
    }

    void A(float f6) {
        float interpolation = this.f17208x.getInterpolation(f6);
        this.f17195k = interpolation;
        int length = this.f17209y.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f17209y[i6].a(interpolation);
        }
        ArrayList<d.b> arrayList = this.f17110c;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                this.f17110c.get(i7).a(this);
            }
        }
    }

    @Override // j4.d
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public w clone() {
        w wVar = (w) super.clone();
        if (this.f17110c != null) {
            wVar.f17110c = new ArrayList<>(this.f17110c);
        }
        wVar.f17190f = -1.0f;
        wVar.f17193i = false;
        wVar.f17200p = false;
        wVar.f17198n = false;
        wVar.f17197m = false;
        wVar.f17111d = false;
        wVar.f17192h = false;
        wVar.f17199o = false;
        wVar.f17189e = -1L;
        wVar.f17201q = false;
        wVar.f17191g = -1L;
        wVar.f17196l = -1L;
        wVar.f17194j = 0.0f;
        wVar.f17195k = 0.0f;
        wVar.f17206v = true;
        wVar.f17207w = false;
        t[] tVarArr = this.f17209y;
        if (tVarArr != null) {
            int length = tVarArr.length;
            wVar.f17209y = new t[length];
            wVar.f17210z = new HashMap<>(length);
            for (int i6 = 0; i6 < length; i6++) {
                t tVarClone = tVarArr[i6].clone();
                wVar.f17209y[i6] = tVarClone;
                wVar.f17210z.put(tVarClone.g(), tVarClone);
            }
        }
        return wVar;
    }

    public Object F() {
        t[] tVarArr = this.f17209y;
        if (tVarArr == null || tVarArr.length <= 0) {
            return null;
        }
        return tVarArr[0].d();
    }

    public String K() {
        String str = this.B;
        return str == null ? "animator" : str;
    }

    @SuppressLint({"ArrayReturn"})
    public t[] M() {
        return this.f17209y;
    }

    void N() {
        if (this.f17200p) {
            return;
        }
        int length = this.f17209y.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f17209y[i6].h();
        }
        this.f17200p = true;
    }

    public void T(float f6) {
        N();
        float fB = B(f6);
        if (O()) {
            this.f17189e = AnimationUtils.currentAnimationTimeMillis() - ((long) (L() * fB));
        } else {
            this.f17190f = fB;
        }
        this.f17194j = fB;
        A(I(fB, this.f17193i));
    }

    public void U(long j6) {
        long j7 = this.f17202r;
        T(j7 > 0 ? j6 / j7 : 1.0f);
    }

    @Override // j4.d
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public w t(long j6) {
        if (j6 >= 0) {
            this.f17202r = j6;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j6);
    }

    public void W(float... fArr) {
        if (fArr == null || fArr.length == 0) {
            return;
        }
        t[] tVarArr = this.f17209y;
        if (tVarArr == null || tVarArr.length == 0) {
            Y(t.j("", fArr));
        } else {
            tVarArr[0].l(fArr);
        }
        this.f17200p = false;
    }

    public void X(long j6) {
        if (j6 < 0) {
            j6 = 0;
        }
        this.f17203s = j6;
    }

    public void Y(t... tVarArr) {
        int length = tVarArr.length;
        this.f17209y = tVarArr;
        this.f17210z = new HashMap<>(length);
        for (t tVar : tVarArr) {
            this.f17210z.put(tVar.g(), tVar);
        }
        this.f17200p = false;
    }

    @Override // j4.c.b
    public final boolean a(long j6) {
        if (this.f17189e < 0) {
            this.f17189e = this.f17193i ? j6 : ((long) (this.f17203s * S())) + j6;
        }
        if (this.f17111d) {
            this.f17191g = j6;
            R();
            return false;
        }
        if (this.f17192h) {
            this.f17192h = false;
            long j7 = this.f17191g;
            if (j7 > 0) {
                this.f17189e += j6 - j7;
            }
        }
        if (!this.f17197m) {
            if (this.f17189e > j6 && this.f17190f == -1.0f) {
                return false;
            }
            this.f17197m = true;
            b0();
        }
        if (this.f17196l < 0 && this.f17190f >= 0.0f) {
            this.f17189e = j6 - ((long) (L() * this.f17190f));
            this.f17190f = -1.0f;
        }
        this.f17196l = j6;
        boolean z5 = z(Math.max(j6, this.f17189e));
        if (z5) {
            E();
        }
        return z5;
    }

    @Override // j4.d
    public void cancel() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (this.f17201q) {
            return;
        }
        if ((this.f17198n || this.f17197m) && this.f17108a != null) {
            if (!this.f17197m) {
                P();
            }
            Iterator it = ((ArrayList) this.f17108a.clone()).iterator();
            while (it.hasNext()) {
                ((d.a) it.next()).onAnimationCancel(this);
            }
        }
        E();
    }

    @Override // j4.d
    public void f() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (!this.f17197m) {
            b0();
            this.f17198n = true;
        } else if (!this.f17200p) {
            N();
        }
        A(Z(this.f17204t, this.f17193i) ? 0.0f : 1.0f);
        E();
    }

    @Override // j4.d
    public long g() {
        return this.f17202r;
    }

    @Override // j4.d
    public long h() {
        return this.f17203s;
    }

    @Override // j4.d
    public long i() {
        int i6 = this.f17204t;
        if (i6 == -1) {
            return -1L;
        }
        return this.f17203s + (this.f17202r * ((long) (i6 + 1)));
    }

    @Override // j4.d
    boolean j() {
        return this.f17200p;
    }

    @Override // j4.d
    public boolean k() {
        return this.f17197m;
    }

    @Override // j4.d
    public boolean l() {
        return this.f17198n;
    }

    @Override // j4.d
    boolean n(long j6) {
        if (this.f17206v) {
            return false;
        }
        return a(j6);
    }

    @Override // j4.d
    public void s() {
        if (O()) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f17189e = jCurrentAnimationTimeMillis - (L() - (jCurrentAnimationTimeMillis - this.f17189e));
            this.f17193i = !this.f17193i;
            return;
        }
        if (!this.f17198n) {
            a0(true);
        } else {
            this.f17193i = !this.f17193i;
            f();
        }
    }

    public String toString() {
        String str = "ValueAnimator@" + Integer.toHexString(hashCode());
        if (this.f17209y != null) {
            for (int i6 = 0; i6 < this.f17209y.length; i6++) {
                str = str + "\n    " + this.f17209y[i6].toString();
            }
        }
        return str;
    }

    @Override // j4.d
    public void u(m mVar) {
        if (mVar != null) {
            this.f17208x = mVar;
        } else {
            this.f17208x = new q();
        }
    }

    @Override // j4.d
    void v(boolean z5) {
        N();
        A((this.f17204t % 2 == 1 && this.f17205u == 2) ? 0.0f : z5 ? 0.0f : 1.0f);
    }

    @Override // j4.d
    public void w() {
        a0(false);
    }

    @Override // j4.d
    void x(boolean z5) {
        this.f17207w = true;
        if (z5) {
            s();
        } else {
            w();
        }
        this.f17207w = false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    boolean z(long j6) {
        boolean z5 = false;
        if (this.f17197m) {
            long jL = L();
            float f6 = jL > 0 ? (j6 - this.f17189e) / jL : 1.0f;
            boolean z6 = ((int) f6) > ((int) this.f17194j);
            int i6 = this.f17204t;
            boolean z7 = f6 >= ((float) (i6 + 1)) && i6 != -1;
            if (jL == 0) {
                z5 = true;
            } else if (z6 && !z7) {
                ArrayList<d.a> arrayList = this.f17108a;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        this.f17108a.get(i7).onAnimationRepeat(this);
                    }
                }
            } else if (z7) {
                z5 = true;
            }
            float fB = B(f6);
            this.f17194j = fB;
            A(I(fB, this.f17193i));
        }
        return z5;
    }
}
