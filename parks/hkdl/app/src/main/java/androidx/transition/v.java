package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class v extends k {
    int R;
    ArrayList<k> P = new ArrayList<>();
    private boolean Q = true;
    boolean S = false;
    private int T = 0;

    class a extends r {
        final /* synthetic */ k a;

        a(k kVar) {
            this.a = kVar;
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void i(k kVar) {
            this.a.n0();
            kVar.h0(this);
        }
    }

    class b extends r {
        b() {
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void k(k kVar) {
            v.this.P.remove(kVar);
            if (v.this.P()) {
                return;
            }
            v.this.d0(k.i.c, false);
            v vVar = v.this;
            vVar.B = true;
            vVar.d0(k.i.b, false);
        }
    }

    static class c extends r {
        v a;

        c(v vVar) {
            this.a = vVar;
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void e(k kVar) {
            v vVar = this.a;
            if (vVar.S) {
                return;
            }
            vVar.v0();
            this.a.S = true;
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void i(k kVar) {
            v vVar = this.a;
            int i = vVar.R - 1;
            vVar.R = i;
            if (i == 0) {
                vVar.S = false;
                vVar.u();
            }
            kVar.h0(this);
        }
    }

    private void A0(k kVar) {
        this.P.add(kVar);
        kVar.r = this;
    }

    private int D0(long j) {
        for (int i = 1; i < this.P.size(); i++) {
            if (this.P.get(i).K > j) {
                return i - 1;
            }
        }
        return this.P.size() - 1;
    }

    private void K0() {
        c cVar = new c(this);
        Iterator<k> it = this.P.iterator();
        while (it.hasNext()) {
            it.next().c(cVar);
        }
        this.R = this.P.size();
    }

    public k B0(int i) {
        if (i < 0 || i >= this.P.size()) {
            return null;
        }
        return this.P.get(i);
    }

    public int C0() {
        return this.P.size();
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public v h0(k.h hVar) {
        return (v) super.h0(hVar);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public v i0(View view) {
        for (int i = 0; i < this.P.size(); i++) {
            this.P.get(i).i0(view);
        }
        return (v) super.i0(view);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public v p0(long j) {
        ArrayList<k> arrayList;
        super.p0(j);
        if (this.c >= 0 && (arrayList = this.P) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.P.get(i).p0(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public v r0(TimeInterpolator timeInterpolator) {
        this.T |= 1;
        ArrayList<k> arrayList = this.P;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.P.get(i).r0(timeInterpolator);
            }
        }
        return (v) super.r0(timeInterpolator);
    }

    public v I0(int i) {
        if (i == 0) {
            this.Q = true;
            return this;
        }
        if (i == 1) {
            this.Q = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public v u0(long j) {
        return (v) super.u0(j);
    }

    @Override // androidx.transition.k
    boolean P() {
        for (int i = 0; i < this.P.size(); i++) {
            if (this.P.get(i).P()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.transition.k
    public boolean Q() {
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            if (!this.P.get(i).Q()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.transition.k
    protected void cancel() {
        super.cancel();
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            this.P.get(i).cancel();
        }
    }

    @Override // androidx.transition.k
    public void e0(View view) {
        super.e0(view);
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            this.P.get(i).e0(view);
        }
    }

    @Override // androidx.transition.k
    void g0() {
        this.I = 0L;
        b bVar = new b();
        for (int i = 0; i < this.P.size(); i++) {
            k kVar = this.P.get(i);
            kVar.c(bVar);
            kVar.g0();
            long jM = kVar.M();
            if (this.Q) {
                this.I = Math.max(this.I, jM);
            } else {
                long j = this.I;
                kVar.K = j;
                this.I = j + jM;
            }
        }
    }

    @Override // androidx.transition.k
    public void j(x xVar) {
        if (S(xVar.b)) {
            for (k kVar : this.P) {
                if (kVar.S(xVar.b)) {
                    kVar.j(xVar);
                    xVar.c.add(kVar);
                }
            }
        }
    }

    @Override // androidx.transition.k
    public void k0(View view) {
        super.k0(view);
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            this.P.get(i).k0(view);
        }
    }

    @Override // androidx.transition.k
    void l(x xVar) {
        super.l(xVar);
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            this.P.get(i).l(xVar);
        }
    }

    @Override // androidx.transition.k
    public void m(x xVar) {
        if (S(xVar.b)) {
            for (k kVar : this.P) {
                if (kVar.S(xVar.b)) {
                    kVar.m(xVar);
                    xVar.c.add(kVar);
                }
            }
        }
    }

    @Override // androidx.transition.k
    protected void n0() {
        if (this.P.isEmpty()) {
            v0();
            u();
            return;
        }
        K0();
        if (this.Q) {
            Iterator<k> it = this.P.iterator();
            while (it.hasNext()) {
                it.next().n0();
            }
            return;
        }
        for (int i = 1; i < this.P.size(); i++) {
            this.P.get(i - 1).c(new a(this.P.get(i)));
        }
        k kVar = this.P.get(0);
        if (kVar != null) {
            kVar.n0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // androidx.transition.k
    void o0(long j, long j2) {
        long j3;
        long jM = M();
        long j4 = 0;
        if (this.r != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > jM && j2 > jM) {
                return;
            }
        }
        boolean z = j < j2;
        if ((j >= 0 && j2 < 0) || (j <= jM && j2 > jM)) {
            this.B = false;
            d0(k.i.a, z);
        }
        if (!this.Q) {
            int iD0 = D0(j2);
            if (j >= j2) {
                while (true) {
                    if (iD0 < this.P.size()) {
                        k kVar = this.P.get(iD0);
                        long j5 = kVar.K;
                        j3 = j4;
                        long j10 = j - j5;
                        if (j10 < j3) {
                            break;
                        }
                        kVar.o0(j10, j2 - j5);
                        iD0++;
                        j4 = j3;
                    }
                }
            } else {
                j3 = 0;
                while (iD0 >= 0) {
                    k kVar2 = this.P.get(iD0);
                    long j11 = kVar2.K;
                    long j12 = j - j11;
                    kVar2.o0(j12, j2 - j11);
                    if (j12 >= 0) {
                        break;
                    } else {
                        iD0--;
                    }
                }
            }
            if (this.r != null) {
                if ((j > jM || j2 > jM) && (j >= 0 || j2 < j3)) {
                    return;
                }
                if (j > jM) {
                    this.B = true;
                }
                d0(k.i.b, z);
            }
        }
        for (int i = 0; i < this.P.size(); i++) {
            this.P.get(i).o0(j, j2);
        }
        j3 = j4;
        if (this.r != null) {
            if (j > jM) {
                return;
            } else {
                return;
            }
            if (j > jM) {
                this.B = true;
            }
            d0(k.i.b, z);
        }
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: p */
    public k clone() {
        v vVar = (v) super.clone();
        vVar.P = new ArrayList<>();
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            vVar.A0(this.P.get(i).clone());
        }
        return vVar;
    }

    @Override // androidx.transition.k
    public void q0(k.e eVar) {
        super.q0(eVar);
        this.T |= 8;
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            this.P.get(i).q0(eVar);
        }
    }

    @Override // androidx.transition.k
    void s(ViewGroup viewGroup, y yVar, y yVar2, ArrayList<x> arrayList, ArrayList<x> arrayList2) {
        long jH = H();
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            k kVar = this.P.get(i);
            if (jH > 0 && (this.Q || i == 0)) {
                long jH2 = kVar.H();
                if (jH2 > 0) {
                    kVar.u0(jH2 + jH);
                } else {
                    kVar.u0(jH);
                }
            }
            kVar.s(viewGroup, yVar, yVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.k
    public void s0(g gVar) {
        super.s0(gVar);
        this.T |= 4;
        if (this.P != null) {
            for (int i = 0; i < this.P.size(); i++) {
                this.P.get(i).s0(gVar);
            }
        }
    }

    @Override // androidx.transition.k
    public void t0(t tVar) {
        super.t0(tVar);
        this.T |= 2;
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            this.P.get(i).t0(tVar);
        }
    }

    @Override // androidx.transition.k
    String w0(String str) {
        String strW0 = super.w0(str);
        for (int i = 0; i < this.P.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strW0);
            sb.append("\n");
            sb.append(this.P.get(i).w0(str + "  "));
            strW0 = sb.toString();
        }
        return strW0;
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public v c(k.h hVar) {
        return (v) super.c(hVar);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public v d(View view) {
        for (int i = 0; i < this.P.size(); i++) {
            this.P.get(i).d(view);
        }
        return (v) super.d(view);
    }

    public v z0(k kVar) {
        A0(kVar);
        long j = this.c;
        if (j >= 0) {
            kVar.p0(j);
        }
        if ((this.T & 1) != 0) {
            kVar.r0(x());
        }
        if ((this.T & 2) != 0) {
            D();
            kVar.t0(null);
        }
        if ((this.T & 4) != 0) {
            kVar.s0(C());
        }
        if ((this.T & 8) != 0) {
            kVar.q0(w());
        }
        return this;
    }
}
