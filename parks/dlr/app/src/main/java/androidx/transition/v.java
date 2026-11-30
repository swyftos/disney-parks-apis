package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class v extends k {
    int S;
    ArrayList<k> Q = new ArrayList<>();
    private boolean R = true;
    boolean T = false;
    private int V = 0;

    class a extends r {
        final /* synthetic */ k a;

        a(k kVar) {
            this.a = kVar;
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void h(k kVar) {
            this.a.h0();
            kVar.d0(this);
        }
    }

    class b extends r {
        b() {
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void j(k kVar) {
            v.this.Q.remove(kVar);
            if (v.this.N()) {
                return;
            }
            v.this.Y(k.i.c, false);
            v vVar = v.this;
            vVar.B = true;
            vVar.Y(k.i.b, false);
        }
    }

    static class c extends r {
        v a;

        c(v vVar) {
            this.a = vVar;
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void d(k kVar) {
            v vVar = this.a;
            if (vVar.T) {
                return;
            }
            vVar.s0();
            this.a.T = true;
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void h(k kVar) {
            v vVar = this.a;
            int i = vVar.S - 1;
            vVar.S = i;
            if (i == 0) {
                vVar.T = false;
                vVar.t();
            }
            kVar.d0(this);
        }
    }

    private int A0(long j) {
        for (int i = 1; i < this.Q.size(); i++) {
            if (this.Q.get(i).K > j) {
                return i - 1;
            }
        }
        return this.Q.size() - 1;
    }

    private void H0() {
        c cVar = new c(this);
        Iterator<k> it = this.Q.iterator();
        while (it.hasNext()) {
            it.next().c(cVar);
        }
        this.S = this.Q.size();
    }

    private void x0(k kVar) {
        this.Q.add(kVar);
        kVar.r = this;
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public v d0(k.h hVar) {
        return (v) super.d0(hVar);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public v e0(View view) {
        for (int i = 0; i < this.Q.size(); i++) {
            this.Q.get(i).e0(view);
        }
        return (v) super.e0(view);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public v j0(long j) {
        ArrayList<k> arrayList;
        super.j0(j);
        if (this.c >= 0 && (arrayList = this.Q) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.Q.get(i).j0(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public v m0(TimeInterpolator timeInterpolator) {
        this.V |= 1;
        ArrayList<k> arrayList = this.Q;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.Q.get(i).m0(timeInterpolator);
            }
        }
        return (v) super.m0(timeInterpolator);
    }

    public v F0(int i) {
        if (i == 0) {
            this.R = true;
            return this;
        }
        if (i == 1) {
            this.R = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public v r0(long j) {
        return (v) super.r0(j);
    }

    @Override // androidx.transition.k
    boolean N() {
        for (int i = 0; i < this.Q.size(); i++) {
            if (this.Q.get(i).N()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.transition.k
    public boolean O() {
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            if (!this.Q.get(i).O()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.transition.k
    public void Z(View view) {
        super.Z(view);
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            this.Q.get(i).Z(view);
        }
    }

    @Override // androidx.transition.k
    void b0() {
        this.I = 0L;
        b bVar = new b();
        for (int i = 0; i < this.Q.size(); i++) {
            k kVar = this.Q.get(i);
            kVar.c(bVar);
            kVar.b0();
            long jK = kVar.K();
            if (this.R) {
                this.I = Math.max(this.I, jK);
            } else {
                long j = this.I;
                kVar.K = j;
                this.I = j + jK;
            }
        }
    }

    @Override // androidx.transition.k
    protected void cancel() {
        super.cancel();
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            this.Q.get(i).cancel();
        }
    }

    @Override // androidx.transition.k
    public void f0(View view) {
        super.f0(view);
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            this.Q.get(i).f0(view);
        }
    }

    @Override // androidx.transition.k
    public void h(x xVar) {
        if (Q(xVar.b)) {
            for (k kVar : this.Q) {
                if (kVar.Q(xVar.b)) {
                    kVar.h(xVar);
                    xVar.c.add(kVar);
                }
            }
        }
    }

    @Override // androidx.transition.k
    protected void h0() {
        if (this.Q.isEmpty()) {
            s0();
            t();
            return;
        }
        H0();
        if (this.R) {
            Iterator<k> it = this.Q.iterator();
            while (it.hasNext()) {
                it.next().h0();
            }
            return;
        }
        for (int i = 1; i < this.Q.size(); i++) {
            this.Q.get(i - 1).c(new a(this.Q.get(i)));
        }
        k kVar = this.Q.get(0);
        if (kVar != null) {
            kVar.h0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // androidx.transition.k
    void i0(long j, long j2) {
        long j3;
        long jK = K();
        long j4 = 0;
        if (this.r != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > jK && j2 > jK) {
                return;
            }
        }
        boolean z = j < j2;
        if ((j >= 0 && j2 < 0) || (j <= jK && j2 > jK)) {
            this.B = false;
            Y(k.i.a, z);
        }
        if (!this.R) {
            int iA0 = A0(j2);
            if (j >= j2) {
                while (true) {
                    if (iA0 < this.Q.size()) {
                        k kVar = this.Q.get(iA0);
                        long j5 = kVar.K;
                        j3 = j4;
                        long j10 = j - j5;
                        if (j10 < j3) {
                            break;
                        }
                        kVar.i0(j10, j2 - j5);
                        iA0++;
                        j4 = j3;
                    }
                }
            } else {
                j3 = 0;
                while (iA0 >= 0) {
                    k kVar2 = this.Q.get(iA0);
                    long j11 = kVar2.K;
                    long j12 = j - j11;
                    kVar2.i0(j12, j2 - j11);
                    if (j12 >= 0) {
                        break;
                    } else {
                        iA0--;
                    }
                }
            }
            if (this.r != null) {
                if ((j > jK || j2 > jK) && (j >= 0 || j2 < j3)) {
                    return;
                }
                if (j > jK) {
                    this.B = true;
                }
                Y(k.i.b, z);
            }
        }
        for (int i = 0; i < this.Q.size(); i++) {
            this.Q.get(i).i0(j, j2);
        }
        j3 = j4;
        if (this.r != null) {
            if (j > jK) {
                return;
            } else {
                return;
            }
            if (j > jK) {
                this.B = true;
            }
            Y(k.i.b, z);
        }
    }

    @Override // androidx.transition.k
    void j(x xVar) {
        super.j(xVar);
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            this.Q.get(i).j(xVar);
        }
    }

    @Override // androidx.transition.k
    public void k(x xVar) {
        if (Q(xVar.b)) {
            for (k kVar : this.Q) {
                if (kVar.Q(xVar.b)) {
                    kVar.k(xVar);
                    xVar.c.add(kVar);
                }
            }
        }
    }

    @Override // androidx.transition.k
    public void l0(k.e eVar) {
        super.l0(eVar);
        this.V |= 8;
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            this.Q.get(i).l0(eVar);
        }
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: o */
    public k clone() {
        v vVar = (v) super.clone();
        vVar.Q = new ArrayList<>();
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            vVar.x0(this.Q.get(i).clone());
        }
        return vVar;
    }

    @Override // androidx.transition.k
    public void p0(g gVar) {
        super.p0(gVar);
        this.V |= 4;
        if (this.Q != null) {
            for (int i = 0; i < this.Q.size(); i++) {
                this.Q.get(i).p0(gVar);
            }
        }
    }

    @Override // androidx.transition.k
    public void q0(t tVar) {
        super.q0(tVar);
        this.V |= 2;
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            this.Q.get(i).q0(tVar);
        }
    }

    @Override // androidx.transition.k
    void r(ViewGroup viewGroup, y yVar, y yVar2, ArrayList<x> arrayList, ArrayList<x> arrayList2) {
        long jE = E();
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            k kVar = this.Q.get(i);
            if (jE > 0 && (this.R || i == 0)) {
                long jE2 = kVar.E();
                if (jE2 > 0) {
                    kVar.r0(jE2 + jE);
                } else {
                    kVar.r0(jE);
                }
            }
            kVar.r(viewGroup, yVar, yVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.k
    String t0(String str) {
        String strT0 = super.t0(str);
        for (int i = 0; i < this.Q.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strT0);
            sb.append("\n");
            sb.append(this.Q.get(i).t0(str + "  "));
            strT0 = sb.toString();
        }
        return strT0;
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public v c(k.h hVar) {
        return (v) super.c(hVar);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public v d(View view) {
        for (int i = 0; i < this.Q.size(); i++) {
            this.Q.get(i).d(view);
        }
        return (v) super.d(view);
    }

    public v w0(k kVar) {
        x0(kVar);
        long j = this.c;
        if (j >= 0) {
            kVar.j0(j);
        }
        if ((this.V & 1) != 0) {
            kVar.m0(w());
        }
        if ((this.V & 2) != 0) {
            A();
            kVar.q0(null);
        }
        if ((this.V & 4) != 0) {
            kVar.p0(z());
        }
        if ((this.V & 8) != 0) {
            kVar.l0(v());
        }
        return this;
    }

    public k y0(int i) {
        if (i < 0 || i >= this.Q.size()) {
            return null;
        }
        return this.Q.get(i);
    }

    public int z0() {
        return this.Q.size();
    }
}
