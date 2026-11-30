package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes13.dex */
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
            this.a.g0();
            kVar.c0(this);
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
            vVar.o0();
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
            kVar.c0(this);
        }
    }

    private void D0() {
        c cVar = new c(this);
        Iterator<k> it = this.Q.iterator();
        while (it.hasNext()) {
            it.next().c(cVar);
        }
        this.S = this.Q.size();
    }

    private void t0(k kVar) {
        this.Q.add(kVar);
        kVar.r = this;
    }

    private int w0(long j) {
        for (int i = 1; i < this.Q.size(); i++) {
            if (this.Q.get(i).K > j) {
                return i - 1;
            }
        }
        return this.Q.size() - 1;
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public v k0(TimeInterpolator timeInterpolator) {
        this.V |= 1;
        ArrayList<k> arrayList = this.Q;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.Q.get(i).k0(timeInterpolator);
            }
        }
        return (v) super.k0(timeInterpolator);
    }

    public v B0(int i) {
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
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public v n0(long j) {
        return (v) super.n0(j);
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
            long J = kVar.J();
            if (this.R) {
                this.I = Math.max(this.I, J);
            } else {
                long j = this.I;
                kVar.K = j;
                this.I = j + J;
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
    public void e0(View view) {
        super.e0(view);
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            this.Q.get(i).e0(view);
        }
    }

    @Override // androidx.transition.k
    protected void g0() {
        if (this.Q.isEmpty()) {
            o0();
            t();
            return;
        }
        D0();
        if (this.R) {
            Iterator<k> it = this.Q.iterator();
            while (it.hasNext()) {
                it.next().g0();
            }
            return;
        }
        for (int i = 1; i < this.Q.size(); i++) {
            this.Q.get(i - 1).c(new a(this.Q.get(i)));
        }
        k kVar = this.Q.get(0);
        if (kVar != null) {
            kVar.g0();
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

    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // androidx.transition.k
    void h0(long j, long j2) {
        long j3;
        long J = J();
        long j4 = 0;
        if (this.r != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > J && j2 > J) {
                return;
            }
        }
        boolean z = j < j2;
        if ((j >= 0 && j2 < 0) || (j <= J && j2 > J)) {
            this.B = false;
            Y(k.i.a, z);
        }
        if (!this.R) {
            int iW0 = w0(j2);
            if (j >= j2) {
                while (true) {
                    if (iW0 < this.Q.size()) {
                        k kVar = this.Q.get(iW0);
                        long j5 = kVar.K;
                        j3 = j4;
                        long j10 = j - j5;
                        if (j10 < j3) {
                            break;
                        }
                        kVar.h0(j10, j2 - j5);
                        iW0++;
                        j4 = j3;
                    }
                }
            } else {
                j3 = 0;
                while (iW0 >= 0) {
                    k kVar2 = this.Q.get(iW0);
                    long j11 = kVar2.K;
                    long j12 = j - j11;
                    kVar2.h0(j12, j2 - j11);
                    if (j12 >= 0) {
                        break;
                    } else {
                        iW0--;
                    }
                }
            }
            if (this.r != null) {
                if ((j > J || j2 > J) && (j >= 0 || j2 < j3)) {
                    return;
                }
                if (j > J) {
                    this.B = true;
                }
                Y(k.i.b, z);
            }
        }
        for (int i = 0; i < this.Q.size(); i++) {
            this.Q.get(i).h0(j, j2);
        }
        j3 = j4;
        if (this.r != null) {
            if (j > J) {
                return;
            } else {
                return;
            }
            if (j > J) {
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
    public void j0(k.e eVar) {
        super.j0(eVar);
        this.V |= 8;
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            this.Q.get(i).j0(eVar);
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
    public void l0(g gVar) {
        super.l0(gVar);
        this.V |= 4;
        if (this.Q != null) {
            for (int i = 0; i < this.Q.size(); i++) {
                this.Q.get(i).l0(gVar);
            }
        }
    }

    @Override // androidx.transition.k
    public void m0(t tVar) {
        super.m0(tVar);
        this.V |= 2;
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            this.Q.get(i).m0(tVar);
        }
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: o */
    public k clone() {
        v vVar = (v) super.clone();
        vVar.Q = new ArrayList<>();
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            vVar.t0(this.Q.get(i).clone());
        }
        return vVar;
    }

    @Override // androidx.transition.k
    String p0(String str) {
        String strP0 = super.p0(str);
        for (int i = 0; i < this.Q.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strP0);
            sb.append("\n");
            sb.append(this.Q.get(i).p0(str + "  "));
            strP0 = sb.toString();
        }
        return strP0;
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public v c(k.h hVar) {
        return (v) super.c(hVar);
    }

    @Override // androidx.transition.k
    void r(ViewGroup viewGroup, y yVar, y yVar2, ArrayList<x> arrayList, ArrayList<x> arrayList2) {
        long jD = D();
        int size = this.Q.size();
        for (int i = 0; i < size; i++) {
            k kVar = this.Q.get(i);
            if (jD > 0 && (this.R || i == 0)) {
                long jD2 = kVar.D();
                if (jD2 > 0) {
                    kVar.n0(jD2 + jD);
                } else {
                    kVar.n0(jD);
                }
            }
            kVar.r(viewGroup, yVar, yVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public v d(View view) {
        for (int i = 0; i < this.Q.size(); i++) {
            this.Q.get(i).d(view);
        }
        return (v) super.d(view);
    }

    public v s0(k kVar) {
        t0(kVar);
        long j = this.c;
        if (j >= 0) {
            kVar.i0(j);
        }
        if ((this.V & 1) != 0) {
            kVar.k0(w());
        }
        if ((this.V & 2) != 0) {
            A();
            kVar.m0(null);
        }
        if ((this.V & 4) != 0) {
            kVar.l0(z());
        }
        if ((this.V & 8) != 0) {
            kVar.j0(v());
        }
        return this;
    }

    public k u0(int i) {
        if (i < 0 || i >= this.Q.size()) {
            return null;
        }
        return this.Q.get(i);
    }

    public int v0() {
        return this.Q.size();
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public v c0(k.h hVar) {
        return (v) super.c0(hVar);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public v d0(View view) {
        for (int i = 0; i < this.Q.size(); i++) {
            this.Q.get(i).d0(view);
        }
        return (v) super.d0(view);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public v i0(long j) {
        ArrayList<k> arrayList;
        super.i0(j);
        if (this.c >= 0 && (arrayList = this.Q) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.Q.get(i).i0(j);
            }
        }
        return this;
    }
}
