package f4;

import android.annotation.SuppressLint;
import android.util.Property;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class r extends w {
    private WeakReference<Object> E;
    private String F;
    private Property G;
    private boolean H = false;

    public r() {
    }

    private boolean m0(d dVar) {
        if (dVar instanceof r) {
            r rVar = (r) dVar;
            t[] tVarArrO = rVar.O();
            if (rVar.k0() == k0() && this.f12521y.length == tVarArrO.length) {
                int i6 = 0;
                while (true) {
                    t[] tVarArr = this.f12521y;
                    if (i6 >= tVarArr.length) {
                        return true;
                    }
                    t tVar = tVarArr[i6];
                    t tVar2 = tVarArrO[i6];
                    if (tVar.h() == null || !tVar.h().equals(tVar2.h())) {
                        return false;
                    }
                    i6++;
                }
            }
        }
        return false;
    }

    public static <T> r n0(T t6, Property<T, Float> property, float... fArr) {
        r rVar = new r(t6, property);
        rVar.b0(fArr);
        return rVar;
    }

    public static r o0(Object obj, String str, float... fArr) {
        r rVar = new r(obj, str);
        rVar.b0(fArr);
        return rVar;
    }

    @Override // f4.w
    void D(float f6) {
        Object objK0 = k0();
        if (this.E != null && objK0 == null) {
            cancel();
            return;
        }
        super.D(f6);
        int length = this.f12521y.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f12521y[i6].m(objK0);
        }
    }

    @Override // f4.w
    public String M() {
        String str = this.B;
        if (str != null) {
            return str;
        }
        return "animator:" + i0();
    }

    @Override // f4.w
    void P() {
        if (this.f12512p) {
            return;
        }
        Object objK0 = k0();
        if (objK0 != null) {
            int length = this.f12521y.length;
            for (int i6 = 0; i6 < length; i6++) {
                this.f12521y[i6].t(objK0);
            }
        }
        super.P();
    }

    @Override // f4.w
    public void b0(float... fArr) {
        t[] tVarArr = this.f12521y;
        if (tVarArr != null && tVarArr.length != 0) {
            super.b0(fArr);
            return;
        }
        Property property = this.G;
        if (property != null) {
            d0(t.k(property, fArr));
        } else {
            d0(t.l(this.F, fArr));
        }
    }

    @Override // f4.w, f4.d
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public r clone() {
        return (r) super.clone();
    }

    public String i0() {
        String str = this.F;
        if (str != null) {
            return str;
        }
        Property property = this.G;
        if (property != null) {
            return property.getName();
        }
        t[] tVarArr = this.f12521y;
        String str2 = null;
        if (tVarArr != null && tVarArr.length > 0) {
            for (int i6 = 0; i6 < this.f12521y.length; i6++) {
                str2 = (i6 == 0 ? "" : str2 + ",") + this.f12521y[i6].h();
            }
        }
        return str2;
    }

    public Object k0() {
        WeakReference<Object> weakReference = this.E;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // f4.w, f4.d
    boolean l() {
        return this.f12512p;
    }

    @Override // f4.w, f4.d
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public r u(long j6) {
        super.u(j6);
        return this;
    }

    public void q0(Property property) {
        t[] tVarArr = this.f12521y;
        if (tVarArr != null) {
            t tVar = tVarArr[0];
            String strH = tVar.h();
            tVar.o(property);
            this.f12522z.remove(strH);
            this.f12522z.put(this.F, tVar);
        }
        if (this.G != null) {
            this.F = property.getName();
        }
        this.G = property;
        this.f12512p = false;
    }

    public void r0(String str) {
        t[] tVarArr = this.f12521y;
        if (tVarArr != null) {
            t tVar = tVarArr[0];
            String strH = tVar.h();
            tVar.p(str);
            this.f12522z.remove(strH);
            this.f12522z.put(str, tVar);
        }
        this.F = str;
        this.f12512p = false;
    }

    public void s0(Object obj) {
        if (k0() != obj) {
            if (n()) {
                cancel();
            }
            this.E = obj == null ? null : new WeakReference<>(obj);
            this.f12512p = false;
        }
    }

    boolean t0(c.b bVar) {
        if (bVar != null && (bVar instanceof r)) {
            r rVar = (r) bVar;
            if (rVar.H && m0(rVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // f4.w
    public String toString() {
        String str = "ObjectAnimator@" + Integer.toHexString(hashCode()) + ", target " + k0();
        if (this.f12521y != null) {
            for (int i6 = 0; i6 < this.f12521y.length; i6++) {
                str = str + "\n    " + this.f12521y[i6].toString();
            }
        }
        return str;
    }

    @Override // f4.w, f4.d
    public void x() {
        c.g().b(this);
        super.x();
    }

    private r(Object obj, String str) {
        s0(obj);
        r0(str);
    }

    private <T> r(T t6, Property<T, ?> property) {
        s0(t6);
        q0(property);
    }
}
