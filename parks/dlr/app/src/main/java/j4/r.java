package j4;

import android.annotation.SuppressLint;
import android.util.Property;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class r extends w {
    private WeakReference<Object> E;
    private String F;
    private Property G;
    private boolean H = false;

    public r() {
    }

    private boolean g0(d dVar) {
        if (dVar instanceof r) {
            r rVar = (r) dVar;
            t[] tVarArrM = rVar.M();
            if (rVar.f0() == f0() && this.f17209y.length == tVarArrM.length) {
                int i6 = 0;
                while (true) {
                    t[] tVarArr = this.f17209y;
                    if (i6 >= tVarArr.length) {
                        return true;
                    }
                    t tVar = tVarArr[i6];
                    t tVar2 = tVarArrM[i6];
                    if (tVar.g() == null || !tVar.g().equals(tVar2.g())) {
                        return false;
                    }
                    i6++;
                }
            }
        }
        return false;
    }

    public static <T> r h0(T t5, Property<T, Float> property, float... fArr) {
        r rVar = new r(t5, property);
        rVar.W(fArr);
        return rVar;
    }

    public static r i0(Object obj, String str, float... fArr) {
        r rVar = new r(obj, str);
        rVar.W(fArr);
        return rVar;
    }

    @Override // j4.w
    void A(float f6) {
        Object objF0 = f0();
        if (this.E != null && objF0 == null) {
            cancel();
            return;
        }
        super.A(f6);
        int length = this.f17209y.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f17209y[i6].k(objF0);
        }
    }

    @Override // j4.w
    public String K() {
        String str = this.B;
        if (str != null) {
            return str;
        }
        return "animator:" + e0();
    }

    @Override // j4.w
    void N() {
        if (this.f17200p) {
            return;
        }
        Object objF0 = f0();
        if (objF0 != null) {
            int length = this.f17209y.length;
            for (int i6 = 0; i6 < length; i6++) {
                this.f17209y[i6].s(objF0);
            }
        }
        super.N();
    }

    @Override // j4.w
    public void W(float... fArr) {
        t[] tVarArr = this.f17209y;
        if (tVarArr != null && tVarArr.length != 0) {
            super.W(fArr);
            return;
        }
        Property property = this.G;
        if (property != null) {
            Y(t.i(property, fArr));
        } else {
            Y(t.j(this.F, fArr));
        }
    }

    @Override // j4.w, j4.d
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public r clone() {
        return (r) super.clone();
    }

    public String e0() {
        String str = this.F;
        if (str != null) {
            return str;
        }
        Property property = this.G;
        if (property != null) {
            return property.getName();
        }
        t[] tVarArr = this.f17209y;
        String str2 = null;
        if (tVarArr != null && tVarArr.length > 0) {
            for (int i6 = 0; i6 < this.f17209y.length; i6++) {
                str2 = (i6 == 0 ? "" : str2 + ",") + this.f17209y[i6].g();
            }
        }
        return str2;
    }

    public Object f0() {
        WeakReference<Object> weakReference = this.E;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // j4.w, j4.d
    boolean j() {
        return this.f17200p;
    }

    @Override // j4.w, j4.d
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public r t(long j6) {
        super.t(j6);
        return this;
    }

    public void l0(Property property) {
        t[] tVarArr = this.f17209y;
        if (tVarArr != null) {
            t tVar = tVarArr[0];
            String strG = tVar.g();
            tVar.n(property);
            this.f17210z.remove(strG);
            this.f17210z.put(this.F, tVar);
        }
        if (this.G != null) {
            this.F = property.getName();
        }
        this.G = property;
        this.f17200p = false;
    }

    public void m0(String str) {
        t[] tVarArr = this.f17209y;
        if (tVarArr != null) {
            t tVar = tVarArr[0];
            String strG = tVar.g();
            tVar.o(str);
            this.f17210z.remove(strG);
            this.f17210z.put(str, tVar);
        }
        this.F = str;
        this.f17200p = false;
    }

    public void p0(Object obj) {
        if (f0() != obj) {
            if (l()) {
                cancel();
            }
            this.E = obj == null ? null : new WeakReference<>(obj);
            this.f17200p = false;
        }
    }

    boolean q0(c.b bVar) {
        if (bVar != null && (bVar instanceof r)) {
            r rVar = (r) bVar;
            if (rVar.H && g0(rVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // j4.w
    public String toString() {
        String str = "ObjectAnimator@" + Integer.toHexString(hashCode()) + ", target " + f0();
        if (this.f17209y != null) {
            for (int i6 = 0; i6 < this.f17209y.length; i6++) {
                str = str + "\n    " + this.f17209y[i6].toString();
            }
        }
        return str;
    }

    @Override // j4.w, j4.d
    public void w() {
        c.g().b(this);
        super.w();
    }

    private r(Object obj, String str) {
        p0(obj);
        m0(str);
    }

    private <T> r(T t5, Property<T, ?> property) {
        p0(t5);
        l0(property);
    }
}
