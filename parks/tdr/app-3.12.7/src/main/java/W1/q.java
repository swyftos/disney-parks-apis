package W1;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TransitionSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class q extends m {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    int f12588W;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private ArrayList<m> f12586J = new ArrayList<>();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f12587V = true;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    boolean f12589X = false;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private int f12590Y = 0;

    /* JADX INFO: compiled from: TransitionSet.java */
    class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f12591a;

        a(m mVar) {
            this.f12591a = mVar;
        }

        @Override // W1.m.f
        public void b(m mVar) {
            this.f12591a.f0();
            mVar.b0(this);
        }
    }

    /* JADX INFO: compiled from: TransitionSet.java */
    static class b extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        q f12593a;

        b(q qVar) {
            this.f12593a = qVar;
        }

        @Override // W1.n, W1.m.f
        public void a(m mVar) {
            q qVar = this.f12593a;
            if (qVar.f12589X) {
                return;
            }
            qVar.m0();
            this.f12593a.f12589X = true;
        }

        @Override // W1.m.f
        public void b(m mVar) {
            q qVar = this.f12593a;
            int i10 = qVar.f12588W - 1;
            qVar.f12588W = i10;
            if (i10 == 0) {
                qVar.f12589X = false;
                qVar.t();
            }
            mVar.b0(this);
        }
    }

    private void A0() {
        b bVar = new b(this);
        Iterator<m> it = this.f12586J.iterator();
        while (it.hasNext()) {
            it.next().b(bVar);
        }
        this.f12588W = this.f12586J.size();
    }

    private void r0(m mVar) {
        this.f12586J.add(mVar);
        mVar.f12562r = this;
    }

    @Override // W1.m
    public void Z(View view) {
        super.Z(view);
        int size = this.f12586J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f12586J.get(i10).Z(view);
        }
    }

    @Override // W1.m
    protected void cancel() {
        super.cancel();
        int size = this.f12586J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f12586J.get(i10).cancel();
        }
    }

    @Override // W1.m
    public void d0(View view) {
        super.d0(view);
        int size = this.f12586J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f12586J.get(i10).d0(view);
        }
    }

    @Override // W1.m
    protected void f0() {
        if (this.f12586J.isEmpty()) {
            m0();
            t();
            return;
        }
        A0();
        if (this.f12587V) {
            Iterator<m> it = this.f12586J.iterator();
            while (it.hasNext()) {
                it.next().f0();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f12586J.size(); i10++) {
            this.f12586J.get(i10 - 1).b(new a(this.f12586J.get(i10)));
        }
        m mVar = this.f12586J.get(0);
        if (mVar != null) {
            mVar.f0();
        }
    }

    @Override // W1.m
    public void h0(m.e eVar) {
        super.h0(eVar);
        this.f12590Y |= 8;
        int size = this.f12586J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f12586J.get(i10).h0(eVar);
        }
    }

    @Override // W1.m
    public void j(s sVar) {
        if (P(sVar.f12598b)) {
            for (m mVar : this.f12586J) {
                if (mVar.P(sVar.f12598b)) {
                    mVar.j(sVar);
                    sVar.f12599c.add(mVar);
                }
            }
        }
    }

    @Override // W1.m
    public void j0(AbstractC1967g abstractC1967g) {
        super.j0(abstractC1967g);
        this.f12590Y |= 4;
        if (this.f12586J != null) {
            for (int i10 = 0; i10 < this.f12586J.size(); i10++) {
                this.f12586J.get(i10).j0(abstractC1967g);
            }
        }
    }

    @Override // W1.m
    public void k0(p pVar) {
        super.k0(pVar);
        this.f12590Y |= 2;
        int size = this.f12586J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f12586J.get(i10).k0(pVar);
        }
    }

    @Override // W1.m
    void m(s sVar) {
        super.m(sVar);
        int size = this.f12586J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f12586J.get(i10).m(sVar);
        }
    }

    @Override // W1.m
    public void n(s sVar) {
        if (P(sVar.f12598b)) {
            for (m mVar : this.f12586J) {
                if (mVar.P(sVar.f12598b)) {
                    mVar.n(sVar);
                    sVar.f12599c.add(mVar);
                }
            }
        }
    }

    @Override // W1.m
    String n0(String str) {
        String strN0 = super.n0(str);
        for (int i10 = 0; i10 < this.f12586J.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strN0);
            sb2.append("\n");
            sb2.append(this.f12586J.get(i10).n0(str + "  "));
            strN0 = sb2.toString();
        }
        return strN0;
    }

    @Override // W1.m
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public q b(m.f fVar) {
        return (q) super.b(fVar);
    }

    @Override // W1.m
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public q d(View view) {
        for (int i10 = 0; i10 < this.f12586J.size(); i10++) {
            this.f12586J.get(i10).d(view);
        }
        return (q) super.d(view);
    }

    @Override // W1.m
    /* JADX INFO: renamed from: q */
    public m clone() {
        q qVar = (q) super.clone();
        qVar.f12586J = new ArrayList<>();
        int size = this.f12586J.size();
        for (int i10 = 0; i10 < size; i10++) {
            qVar.r0(this.f12586J.get(i10).clone());
        }
        return qVar;
    }

    public q q0(m mVar) {
        r0(mVar);
        long j10 = this.f12547c;
        if (j10 >= 0) {
            mVar.g0(j10);
        }
        if ((this.f12590Y & 1) != 0) {
            mVar.i0(x());
        }
        if ((this.f12590Y & 2) != 0) {
            mVar.k0(B());
        }
        if ((this.f12590Y & 4) != 0) {
            mVar.j0(A());
        }
        if ((this.f12590Y & 8) != 0) {
            mVar.h0(w());
        }
        return this;
    }

    @Override // W1.m
    protected void s(ViewGroup viewGroup, t tVar, t tVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        long jE = E();
        int size = this.f12586J.size();
        for (int i10 = 0; i10 < size; i10++) {
            m mVar = this.f12586J.get(i10);
            if (jE > 0 && (this.f12587V || i10 == 0)) {
                long jE2 = mVar.E();
                if (jE2 > 0) {
                    mVar.l0(jE2 + jE);
                } else {
                    mVar.l0(jE);
                }
            }
            mVar.s(viewGroup, tVar, tVar2, arrayList, arrayList2);
        }
    }

    public m s0(int i10) {
        if (i10 < 0 || i10 >= this.f12586J.size()) {
            return null;
        }
        return this.f12586J.get(i10);
    }

    public int t0() {
        return this.f12586J.size();
    }

    @Override // W1.m
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public q b0(m.f fVar) {
        return (q) super.b0(fVar);
    }

    @Override // W1.m
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public q c0(View view) {
        for (int i10 = 0; i10 < this.f12586J.size(); i10++) {
            this.f12586J.get(i10).c0(view);
        }
        return (q) super.c0(view);
    }

    @Override // W1.m
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public q g0(long j10) {
        ArrayList<m> arrayList;
        super.g0(j10);
        if (this.f12547c >= 0 && (arrayList = this.f12586J) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f12586J.get(i10).g0(j10);
            }
        }
        return this;
    }

    @Override // W1.m
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public q i0(TimeInterpolator timeInterpolator) {
        this.f12590Y |= 1;
        ArrayList<m> arrayList = this.f12586J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f12586J.get(i10).i0(timeInterpolator);
            }
        }
        return (q) super.i0(timeInterpolator);
    }

    public q y0(int i10) {
        if (i10 == 0) {
            this.f12587V = true;
            return this;
        }
        if (i10 == 1) {
            this.f12587V = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
    }

    @Override // W1.m
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public q l0(long j10) {
        return (q) super.l0(j10);
    }
}
