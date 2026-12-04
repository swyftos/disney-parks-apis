package X1;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TransitionSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class q extends m {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    int f5093W;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private ArrayList<m> f5091J = new ArrayList<>();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f5092V = true;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    boolean f5094X = false;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private int f5095Y = 0;

    /* JADX INFO: compiled from: TransitionSet.java */
    class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f5096a;

        a(m mVar) {
            this.f5096a = mVar;
        }

        @Override // X1.m.f
        public void c(m mVar) {
            this.f5096a.f0();
            mVar.b0(this);
        }
    }

    /* JADX INFO: compiled from: TransitionSet.java */
    static class b extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        q f5098a;

        b(q qVar) {
            this.f5098a = qVar;
        }

        @Override // X1.m.f
        public void c(m mVar) {
            q qVar = this.f5098a;
            int i5 = qVar.f5093W - 1;
            qVar.f5093W = i5;
            if (i5 == 0) {
                qVar.f5094X = false;
                qVar.t();
            }
            mVar.b0(this);
        }

        @Override // X1.n, X1.m.f
        public void e(m mVar) {
            q qVar = this.f5098a;
            if (qVar.f5094X) {
                return;
            }
            qVar.m0();
            this.f5098a.f5094X = true;
        }
    }

    private void A0() {
        b bVar = new b(this);
        Iterator<m> it = this.f5091J.iterator();
        while (it.hasNext()) {
            it.next().b(bVar);
        }
        this.f5093W = this.f5091J.size();
    }

    private void r0(m mVar) {
        this.f5091J.add(mVar);
        mVar.f5067r = this;
    }

    @Override // X1.m
    public void Z(View view) {
        super.Z(view);
        int size = this.f5091J.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f5091J.get(i5).Z(view);
        }
    }

    @Override // X1.m
    protected void cancel() {
        super.cancel();
        int size = this.f5091J.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f5091J.get(i5).cancel();
        }
    }

    @Override // X1.m
    public void d0(View view) {
        super.d0(view);
        int size = this.f5091J.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f5091J.get(i5).d0(view);
        }
    }

    @Override // X1.m
    protected void f0() {
        if (this.f5091J.isEmpty()) {
            m0();
            t();
            return;
        }
        A0();
        if (this.f5092V) {
            Iterator<m> it = this.f5091J.iterator();
            while (it.hasNext()) {
                it.next().f0();
            }
            return;
        }
        for (int i5 = 1; i5 < this.f5091J.size(); i5++) {
            this.f5091J.get(i5 - 1).b(new a(this.f5091J.get(i5)));
        }
        m mVar = this.f5091J.get(0);
        if (mVar != null) {
            mVar.f0();
        }
    }

    @Override // X1.m
    public void h0(m.e eVar) {
        super.h0(eVar);
        this.f5095Y |= 8;
        int size = this.f5091J.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f5091J.get(i5).h0(eVar);
        }
    }

    @Override // X1.m
    public void j(s sVar) {
        if (N(sVar.f5103b)) {
            for (m mVar : this.f5091J) {
                if (mVar.N(sVar.f5103b)) {
                    mVar.j(sVar);
                    sVar.f5104c.add(mVar);
                }
            }
        }
    }

    @Override // X1.m
    public void j0(AbstractC0729g abstractC0729g) {
        super.j0(abstractC0729g);
        this.f5095Y |= 4;
        if (this.f5091J != null) {
            for (int i5 = 0; i5 < this.f5091J.size(); i5++) {
                this.f5091J.get(i5).j0(abstractC0729g);
            }
        }
    }

    @Override // X1.m
    public void k0(p pVar) {
        super.k0(pVar);
        this.f5095Y |= 2;
        int size = this.f5091J.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f5091J.get(i5).k0(pVar);
        }
    }

    @Override // X1.m
    void m(s sVar) {
        super.m(sVar);
        int size = this.f5091J.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f5091J.get(i5).m(sVar);
        }
    }

    @Override // X1.m
    public void n(s sVar) {
        if (N(sVar.f5103b)) {
            for (m mVar : this.f5091J) {
                if (mVar.N(sVar.f5103b)) {
                    mVar.n(sVar);
                    sVar.f5104c.add(mVar);
                }
            }
        }
    }

    @Override // X1.m
    String n0(String str) {
        String strN0 = super.n0(str);
        for (int i5 = 0; i5 < this.f5091J.size(); i5++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strN0);
            sb.append("\n");
            sb.append(this.f5091J.get(i5).n0(str + "  "));
            strN0 = sb.toString();
        }
        return strN0;
    }

    @Override // X1.m
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public q b(m.f fVar) {
        return (q) super.b(fVar);
    }

    @Override // X1.m
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public q d(View view) {
        for (int i5 = 0; i5 < this.f5091J.size(); i5++) {
            this.f5091J.get(i5).d(view);
        }
        return (q) super.d(view);
    }

    @Override // X1.m
    /* JADX INFO: renamed from: q */
    public m clone() {
        q qVar = (q) super.clone();
        qVar.f5091J = new ArrayList<>();
        int size = this.f5091J.size();
        for (int i5 = 0; i5 < size; i5++) {
            qVar.r0(this.f5091J.get(i5).clone());
        }
        return qVar;
    }

    public q q0(m mVar) {
        r0(mVar);
        long j5 = this.f5052c;
        if (j5 >= 0) {
            mVar.g0(j5);
        }
        if ((this.f5095Y & 1) != 0) {
            mVar.i0(x());
        }
        if ((this.f5095Y & 2) != 0) {
            mVar.k0(B());
        }
        if ((this.f5095Y & 4) != 0) {
            mVar.j0(A());
        }
        if ((this.f5095Y & 8) != 0) {
            mVar.h0(w());
        }
        return this;
    }

    @Override // X1.m
    protected void s(ViewGroup viewGroup, t tVar, t tVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        long jD = D();
        int size = this.f5091J.size();
        for (int i5 = 0; i5 < size; i5++) {
            m mVar = this.f5091J.get(i5);
            if (jD > 0 && (this.f5092V || i5 == 0)) {
                long jD2 = mVar.D();
                if (jD2 > 0) {
                    mVar.l0(jD2 + jD);
                } else {
                    mVar.l0(jD);
                }
            }
            mVar.s(viewGroup, tVar, tVar2, arrayList, arrayList2);
        }
    }

    public m s0(int i5) {
        if (i5 < 0 || i5 >= this.f5091J.size()) {
            return null;
        }
        return this.f5091J.get(i5);
    }

    public int t0() {
        return this.f5091J.size();
    }

    @Override // X1.m
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public q b0(m.f fVar) {
        return (q) super.b0(fVar);
    }

    @Override // X1.m
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public q c0(View view) {
        for (int i5 = 0; i5 < this.f5091J.size(); i5++) {
            this.f5091J.get(i5).c0(view);
        }
        return (q) super.c0(view);
    }

    @Override // X1.m
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public q g0(long j5) {
        ArrayList<m> arrayList;
        super.g0(j5);
        if (this.f5052c >= 0 && (arrayList = this.f5091J) != null) {
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.f5091J.get(i5).g0(j5);
            }
        }
        return this;
    }

    @Override // X1.m
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public q i0(TimeInterpolator timeInterpolator) {
        this.f5095Y |= 1;
        ArrayList<m> arrayList = this.f5091J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.f5091J.get(i5).i0(timeInterpolator);
            }
        }
        return (q) super.i0(timeInterpolator);
    }

    public q y0(int i5) {
        if (i5 == 0) {
            this.f5092V = true;
            return this;
        }
        if (i5 == 1) {
            this.f5092V = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i5);
    }

    @Override // X1.m
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public q l0(long j5) {
        return (q) super.l0(j5);
    }
}
