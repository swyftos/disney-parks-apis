package j4;

import android.annotation.SuppressLint;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class w extends d implements c.b {
    private static float C = 1.0f;
    private static final m D = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f16546g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16548i;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    t[] f16564y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    HashMap<String, t> f16565z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f16544e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f16545f = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16547h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f16549j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f16550k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f16551l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16552m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f16553n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f16554o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f16555p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f16556q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f16557r = 300;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f16558s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f16559t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f16560u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f16561v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f16562w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private m f16563x = D;
    private float A = -1.0f;
    String B = null;

    private float B(float f6) {
        if (f6 < 0.0f) {
            return 0.0f;
        }
        int i6 = this.f16559t;
        return i6 != -1 ? Math.min(f6, i6 + 1) : f6;
    }

    private void D() {
        ArrayList<d.a> arrayList;
        if (this.f16556q) {
            return;
        }
        R();
        this.f16556q = true;
        this.f16466d = false;
        boolean z5 = (this.f16553n || this.f16552m) && this.f16463a != null;
        if (z5 && !this.f16552m) {
            P();
        }
        this.f16552m = false;
        this.f16553n = false;
        this.f16554o = false;
        this.f16551l = -1L;
        this.f16544e = -1L;
        if (z5 && (arrayList = this.f16463a) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((d.a) arrayList2.get(i6)).onAnimationEnd(this, this.f16548i);
            }
        }
        this.f16548i = false;
        t4.o.b();
    }

    private int F(float f6) {
        float fB = B(f6);
        double d6 = fB;
        double dFloor = Math.floor(d6);
        if (d6 == dFloor && fB > 0.0f) {
            dFloor -= 1.0d;
        }
        return (int) dFloor;
    }

    private float G(float f6, boolean z5) {
        float fB = B(f6);
        int iF = F(fB);
        float f7 = fB - iF;
        return Z(iF, z5) ? 1.0f - f7 : f7;
    }

    static float I() {
        return C;
    }

    private long L() {
        return (long) (this.f16557r * S());
    }

    private boolean O() {
        return this.f16551l >= 0;
    }

    private void P() {
        ArrayList<d.a> arrayList = this.f16463a;
        if (arrayList != null && !this.f16554o) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((d.a) arrayList2.get(i6)).onAnimationStart(this, this.f16548i);
            }
        }
        this.f16554o = true;
    }

    public static w Q(float... fArr) {
        w wVar = new w();
        wVar.W(fArr);
        return wVar;
    }

    private void R() {
        if (this.f16561v) {
            d.p(this);
        }
    }

    private float S() {
        float f6 = this.A;
        return f6 >= 0.0f ? f6 : C;
    }

    private boolean Z(int i6, boolean z5) {
        if (i6 > 0 && this.f16560u == 2) {
            int i7 = this.f16559t;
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
        this.f16548i = z5;
        this.f16561v = !this.f16562w;
        if (z5) {
            float f6 = this.f16545f;
            if (f6 != -1.0f && f6 != 0.0f) {
                int i6 = this.f16559t;
                if (i6 == -1) {
                    this.f16545f = 1.0f - ((float) (((double) f6) - Math.floor(f6)));
                } else {
                    this.f16545f = (i6 + 1) - f6;
                }
            }
        }
        this.f16553n = true;
        this.f16466d = false;
        this.f16552m = false;
        this.f16556q = false;
        this.f16551l = -1L;
        this.f16544e = -1L;
        if (this.f16558s == 0 || this.f16545f >= 0.0f || this.f16548i) {
            b0();
            float f7 = this.f16545f;
            if (f7 == -1.0f) {
                U(0L);
            } else {
                T(f7);
            }
        }
        y();
    }

    private void b0() {
        t4.o.a(J());
        this.f16556q = false;
        N();
        this.f16552m = true;
        float f6 = this.f16545f;
        if (f6 >= 0.0f) {
            this.f16549j = f6;
        } else {
            this.f16549j = 0.0f;
        }
        if (this.f16463a != null) {
            P();
        }
    }

    private void y() {
        if (this.f16561v) {
            d.b(this);
        }
    }

    void A(float f6) {
        float interpolation = this.f16563x.getInterpolation(f6);
        this.f16550k = interpolation;
        int length = this.f16564y.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f16564y[i6].a(interpolation);
        }
        ArrayList<d.b> arrayList = this.f16465c;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                this.f16465c.get(i7).a(this);
            }
        }
    }

    @Override // j4.d
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public w clone() {
        w wVar = (w) super.clone();
        if (this.f16465c != null) {
            wVar.f16465c = new ArrayList<>(this.f16465c);
        }
        wVar.f16545f = -1.0f;
        wVar.f16548i = false;
        wVar.f16555p = false;
        wVar.f16553n = false;
        wVar.f16552m = false;
        wVar.f16466d = false;
        wVar.f16547h = false;
        wVar.f16554o = false;
        wVar.f16544e = -1L;
        wVar.f16556q = false;
        wVar.f16546g = -1L;
        wVar.f16551l = -1L;
        wVar.f16549j = 0.0f;
        wVar.f16550k = 0.0f;
        wVar.f16561v = true;
        wVar.f16562w = false;
        t[] tVarArr = this.f16564y;
        if (tVarArr != null) {
            int length = tVarArr.length;
            wVar.f16564y = new t[length];
            wVar.f16565z = new HashMap<>(length);
            for (int i6 = 0; i6 < length; i6++) {
                t tVarClone = tVarArr[i6].clone();
                wVar.f16564y[i6] = tVarClone;
                wVar.f16565z.put(tVarClone.g(), tVarClone);
            }
        }
        return wVar;
    }

    public Object E() {
        t[] tVarArr = this.f16564y;
        if (tVarArr == null || tVarArr.length <= 0) {
            return null;
        }
        return tVarArr[0].d();
    }

    public String J() {
        String str = this.B;
        return str == null ? "animator" : str;
    }

    @SuppressLint({"ArrayReturn"})
    public t[] M() {
        return this.f16564y;
    }

    void N() {
        if (this.f16555p) {
            return;
        }
        int length = this.f16564y.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f16564y[i6].h();
        }
        this.f16555p = true;
    }

    public void T(float f6) {
        N();
        float fB = B(f6);
        if (O()) {
            this.f16544e = AnimationUtils.currentAnimationTimeMillis() - ((long) (L() * fB));
        } else {
            this.f16545f = fB;
        }
        this.f16549j = fB;
        A(G(fB, this.f16548i));
    }

    public void U(long j6) {
        long j7 = this.f16557r;
        T(j7 > 0 ? j6 / j7 : 1.0f);
    }

    @Override // j4.d
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public w t(long j6) {
        if (j6 >= 0) {
            this.f16557r = j6;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j6);
    }

    public void W(float... fArr) {
        if (fArr == null || fArr.length == 0) {
            return;
        }
        t[] tVarArr = this.f16564y;
        if (tVarArr == null || tVarArr.length == 0) {
            Y(t.j("", fArr));
        } else {
            tVarArr[0].m(fArr);
        }
        this.f16555p = false;
    }

    public void X(long j6) {
        if (j6 < 0) {
            j6 = 0;
        }
        this.f16558s = j6;
    }

    public void Y(t... tVarArr) {
        int length = tVarArr.length;
        this.f16564y = tVarArr;
        this.f16565z = new HashMap<>(length);
        for (t tVar : tVarArr) {
            this.f16565z.put(tVar.g(), tVar);
        }
        this.f16555p = false;
    }

    @Override // j4.c.b
    public final boolean a(long j6) {
        if (this.f16544e < 0) {
            this.f16544e = this.f16548i ? j6 : ((long) (this.f16558s * S())) + j6;
        }
        if (this.f16466d) {
            this.f16546g = j6;
            R();
            return false;
        }
        if (this.f16547h) {
            this.f16547h = false;
            long j7 = this.f16546g;
            if (j7 > 0) {
                this.f16544e += j6 - j7;
            }
        }
        if (!this.f16552m) {
            if (this.f16544e > j6 && this.f16545f == -1.0f) {
                return false;
            }
            this.f16552m = true;
            b0();
        }
        if (this.f16551l < 0 && this.f16545f >= 0.0f) {
            this.f16544e = j6 - ((long) (L() * this.f16545f));
            this.f16545f = -1.0f;
        }
        this.f16551l = j6;
        boolean z5 = z(Math.max(j6, this.f16544e));
        if (z5) {
            D();
        }
        return z5;
    }

    @Override // j4.d
    public void cancel() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (this.f16556q) {
            return;
        }
        if ((this.f16553n || this.f16552m) && this.f16463a != null) {
            if (!this.f16552m) {
                P();
            }
            Iterator it = ((ArrayList) this.f16463a.clone()).iterator();
            while (it.hasNext()) {
                ((d.a) it.next()).onAnimationCancel(this);
            }
        }
        D();
    }

    @Override // j4.d
    public void f() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (!this.f16552m) {
            b0();
            this.f16553n = true;
        } else if (!this.f16555p) {
            N();
        }
        A(Z(this.f16559t, this.f16548i) ? 0.0f : 1.0f);
        D();
    }

    @Override // j4.d
    public long g() {
        return this.f16557r;
    }

    @Override // j4.d
    public long h() {
        return this.f16558s;
    }

    @Override // j4.d
    public long i() {
        int i6 = this.f16559t;
        if (i6 == -1) {
            return -1L;
        }
        return this.f16558s + (this.f16557r * ((long) (i6 + 1)));
    }

    @Override // j4.d
    boolean j() {
        return this.f16555p;
    }

    @Override // j4.d
    public boolean k() {
        return this.f16552m;
    }

    @Override // j4.d
    public boolean m() {
        return this.f16553n;
    }

    @Override // j4.d
    boolean n(long j6) {
        if (this.f16561v) {
            return false;
        }
        return a(j6);
    }

    @Override // j4.d
    public void s() {
        if (O()) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f16544e = jCurrentAnimationTimeMillis - (L() - (jCurrentAnimationTimeMillis - this.f16544e));
            this.f16548i = !this.f16548i;
            return;
        }
        if (!this.f16553n) {
            a0(true);
        } else {
            this.f16548i = !this.f16548i;
            f();
        }
    }

    public String toString() {
        String str = "ValueAnimator@" + Integer.toHexString(hashCode());
        if (this.f16564y != null) {
            for (int i6 = 0; i6 < this.f16564y.length; i6++) {
                str = str + "\n    " + this.f16564y[i6].toString();
            }
        }
        return str;
    }

    @Override // j4.d
    public void u(m mVar) {
        if (mVar != null) {
            this.f16563x = mVar;
        } else {
            this.f16563x = new q();
        }
    }

    @Override // j4.d
    void v(boolean z5) {
        N();
        A((this.f16559t % 2 == 1 && this.f16560u == 2) ? 0.0f : z5 ? 0.0f : 1.0f);
    }

    @Override // j4.d
    public void w() {
        a0(false);
    }

    @Override // j4.d
    void x(boolean z5) {
        this.f16562w = true;
        if (z5) {
            s();
        } else {
            w();
        }
        this.f16562w = false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    boolean z(long j6) {
        boolean z5 = false;
        if (this.f16552m) {
            long jL = L();
            float f6 = jL > 0 ? (j6 - this.f16544e) / jL : 1.0f;
            boolean z6 = ((int) f6) > ((int) this.f16549j);
            int i6 = this.f16559t;
            boolean z7 = f6 >= ((float) (i6 + 1)) && i6 != -1;
            if (jL == 0) {
                z5 = true;
            } else if (z6 && !z7) {
                ArrayList<d.a> arrayList = this.f16463a;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        this.f16463a.get(i7).onAnimationRepeat(this);
                    }
                }
            } else if (z7) {
                z5 = true;
            }
            float fB = B(f6);
            this.f16549j = fB;
            A(G(fB, this.f16548i));
        }
        return z5;
    }
}
