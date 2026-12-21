package W1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p159m0.Q;

/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class m implements Cloneable {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final int[] f12536G = {2, 1, 3, 4};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final AbstractC1967g f12537H = new a();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static ThreadLocal<S.a<Animator, d>> f12538I = new ThreadLocal<>();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    p f12541C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private e f12542D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private S.a<String, String> f12543E;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<s> f12564t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<s> f12565u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12545a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f12546b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f12547c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeInterpolator f12548d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<Integer> f12549e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<View> f12550f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<String> f12551g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<Class<?>> f12552h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<Integer> f12553i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<View> f12554j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList<Class<?>> f12555k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList<String> f12556l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList<Integer> f12557m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList<View> f12558n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList<Class<?>> f12559o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private t f12560p = new t();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private t f12561q = new t();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    q f12562r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int[] f12563s = f12536G;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f12566v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ArrayList<Animator> f12567w = new ArrayList<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f12568x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f12569y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f12570z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ArrayList<f> f12539A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ArrayList<Animator> f12540B = new ArrayList<>();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private AbstractC1967g f12544F = f12537H;

    /* JADX INFO: compiled from: Transition.java */
    class a extends AbstractC1967g {
        a() {
        }

        @Override // W1.AbstractC1967g
        public Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ S.a f12571a;

        b(S.a aVar) {
            this.f12571a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f12571a.remove(animator);
            m.this.f12567w.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            m.this.f12567w.add(animator);
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m.this.t();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f12574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f12575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        s f12576c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        K f12577d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        m f12578e;

        d(View view, String str, m mVar, K k10, s sVar) {
            this.f12574a = view;
            this.f12575b = str;
            this.f12576c = sVar;
            this.f12577d = k10;
            this.f12578e = mVar;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    public static abstract class e {
        public abstract Rect a(m mVar);
    }

    /* JADX INFO: compiled from: Transition.java */
    public interface f {
        void a(m mVar);

        void b(m mVar);

        void c(m mVar);

        void d(m mVar);

        void e(m mVar);
    }

    private static S.a<Animator, d> C() {
        S.a<Animator, d> aVar = f12538I.get();
        if (aVar != null) {
            return aVar;
        }
        S.a<Animator, d> aVar2 = new S.a<>();
        f12538I.set(aVar2);
        return aVar2;
    }

    private static boolean Q(s sVar, s sVar2, String str) {
        Object obj = sVar.f12597a.get(str);
        Object obj2 = sVar2.f12597a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void U(S.a<View, s> aVar, S.a<View, s> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View viewValueAt = sparseArray.valueAt(i10);
            if (viewValueAt != null && P(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i10))) != null && P(view)) {
                s sVar = aVar.get(viewValueAt);
                s sVar2 = aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.f12564t.add(sVar);
                    this.f12565u.add(sVar2);
                    aVar.remove(viewValueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void V(S.a<View, s> aVar, S.a<View, s> aVar2) {
        s sVarRemove;
        for (int size = aVar.getSize() - 1; size >= 0; size--) {
            View viewF = aVar.f(size);
            if (viewF != null && P(viewF) && (sVarRemove = aVar2.remove(viewF)) != null && P(sVarRemove.f12598b)) {
                this.f12564t.add(aVar.h(size));
                this.f12565u.add(sVarRemove);
            }
        }
    }

    private void W(S.a<View, s> aVar, S.a<View, s> aVar2, S.h<View> hVar, S.h<View> hVar2) {
        View viewF;
        int iO = hVar.o();
        for (int i10 = 0; i10 < iO; i10++) {
            View viewP = hVar.p(i10);
            if (viewP != null && P(viewP) && (viewF = hVar2.f(hVar.j(i10))) != null && P(viewF)) {
                s sVar = aVar.get(viewP);
                s sVar2 = aVar2.get(viewF);
                if (sVar != null && sVar2 != null) {
                    this.f12564t.add(sVar);
                    this.f12565u.add(sVar2);
                    aVar.remove(viewP);
                    aVar2.remove(viewF);
                }
            }
        }
    }

    private void X(S.a<View, s> aVar, S.a<View, s> aVar2, S.a<String, View> aVar3, S.a<String, View> aVar4) {
        View view;
        int size = aVar3.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            View viewJ = aVar3.j(i10);
            if (viewJ != null && P(viewJ) && (view = aVar4.get(aVar3.f(i10))) != null && P(view)) {
                s sVar = aVar.get(viewJ);
                s sVar2 = aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.f12564t.add(sVar);
                    this.f12565u.add(sVar2);
                    aVar.remove(viewJ);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void Y(t tVar, t tVar2) {
        S.a<View, s> aVar = new S.a<>(tVar.f12600a);
        S.a<View, s> aVar2 = new S.a<>(tVar2.f12600a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f12563s;
            if (i10 >= iArr.length) {
                e(aVar, aVar2);
                return;
            }
            int i11 = iArr[i10];
            if (i11 == 1) {
                V(aVar, aVar2);
            } else if (i11 == 2) {
                X(aVar, aVar2, tVar.f12603d, tVar2.f12603d);
            } else if (i11 == 3) {
                U(aVar, aVar2, tVar.f12601b, tVar2.f12601b);
            } else if (i11 == 4) {
                W(aVar, aVar2, tVar.f12602c, tVar2.f12602c);
            }
            i10++;
        }
    }

    private void e(S.a<View, s> aVar, S.a<View, s> aVar2) {
        for (int i10 = 0; i10 < aVar.getSize(); i10++) {
            s sVarJ = aVar.j(i10);
            if (P(sVarJ.f12598b)) {
                this.f12564t.add(sVarJ);
                this.f12565u.add(null);
            }
        }
        for (int i11 = 0; i11 < aVar2.getSize(); i11++) {
            s sVarJ2 = aVar2.j(i11);
            if (P(sVarJ2.f12598b)) {
                this.f12565u.add(sVarJ2);
                this.f12564t.add(null);
            }
        }
    }

    private void e0(Animator animator, S.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            g(animator);
        }
    }

    private static void f(t tVar, View view, s sVar) {
        tVar.f12600a.put(view, sVar);
        int id = view.getId();
        if (id >= 0) {
            if (tVar.f12601b.indexOfKey(id) >= 0) {
                tVar.f12601b.put(id, null);
            } else {
                tVar.f12601b.put(id, view);
            }
        }
        String strG = Q.G(view);
        if (strG != null) {
            if (tVar.f12603d.containsKey(strG)) {
                tVar.f12603d.put(strG, null);
            } else {
                tVar.f12603d.put(strG, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (tVar.f12602c.g(itemIdAtPosition) < 0) {
                    Q.u0(view, true);
                    tVar.f12602c.l(itemIdAtPosition, view);
                    return;
                }
                View viewF = tVar.f12602c.f(itemIdAtPosition);
                if (viewF != null) {
                    Q.u0(viewF, false);
                    tVar.f12602c.l(itemIdAtPosition, null);
                }
            }
        }
    }

    private void l(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f12553i;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.f12554j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f12555k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f12555k.get(i10).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    s sVar = new s(view);
                    if (z10) {
                        n(sVar);
                    } else {
                        j(sVar);
                    }
                    sVar.f12599c.add(this);
                    m(sVar);
                    if (z10) {
                        f(this.f12560p, view, sVar);
                    } else {
                        f(this.f12561q, view, sVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f12557m;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.f12558n;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f12559o;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    if (this.f12559o.get(i11).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                l(viewGroup.getChildAt(i12), z10);
                            }
                        }
                    }
                }
            }
        }
    }

    public AbstractC1967g A() {
        return this.f12544F;
    }

    public p B() {
        return this.f12541C;
    }

    public long E() {
        return this.f12546b;
    }

    public List<Integer> F() {
        return this.f12549e;
    }

    public List<String> G() {
        return this.f12551g;
    }

    public List<Class<?>> J() {
        return this.f12552h;
    }

    public List<View> L() {
        return this.f12550f;
    }

    public String[] M() {
        return null;
    }

    public s N(View view, boolean z10) {
        q qVar = this.f12562r;
        if (qVar != null) {
            return qVar.N(view, z10);
        }
        return (z10 ? this.f12560p : this.f12561q).f12600a.get(view);
    }

    public boolean O(s sVar, s sVar2) {
        if (sVar != null && sVar2 != null) {
            String[] strArrM = M();
            if (strArrM != null) {
                for (String str : strArrM) {
                    if (Q(sVar, sVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator<String> it = sVar.f12597a.keySet().iterator();
                while (it.hasNext()) {
                    if (Q(sVar, sVar2, it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean P(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f12553i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f12554j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f12555k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (this.f12555k.get(i10).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f12556l != null && Q.G(view) != null && this.f12556l.contains(Q.G(view))) {
            return false;
        }
        if ((this.f12549e.size() == 0 && this.f12550f.size() == 0 && (((arrayList = this.f12552h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f12551g) == null || arrayList2.isEmpty()))) || this.f12549e.contains(Integer.valueOf(id)) || this.f12550f.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f12551g;
        if (arrayList6 != null && arrayList6.contains(Q.G(view))) {
            return true;
        }
        if (this.f12552h != null) {
            for (int i11 = 0; i11 < this.f12552h.size(); i11++) {
                if (this.f12552h.get(i11).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void Z(View view) {
        if (this.f12570z) {
            return;
        }
        for (int size = this.f12567w.size() - 1; size >= 0; size--) {
            C1961a.b(this.f12567w.get(size));
        }
        ArrayList<f> arrayList = this.f12539A;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f12539A.clone();
            int size2 = arrayList2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                ((f) arrayList2.get(i10)).e(this);
            }
        }
        this.f12569y = true;
    }

    void a0(ViewGroup viewGroup) {
        d dVar;
        this.f12564t = new ArrayList<>();
        this.f12565u = new ArrayList<>();
        Y(this.f12560p, this.f12561q);
        S.a<Animator, d> aVarC = C();
        int size = aVarC.getSize();
        K kD = A.d(viewGroup);
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animatorF = aVarC.f(i10);
            if (animatorF != null && (dVar = aVarC.get(animatorF)) != null && dVar.f12574a != null && kD.equals(dVar.f12577d)) {
                s sVar = dVar.f12576c;
                View view = dVar.f12574a;
                s sVarN = N(view, true);
                s sVarY = y(view, true);
                if (sVarN == null && sVarY == null) {
                    sVarY = this.f12561q.f12600a.get(view);
                }
                if ((sVarN != null || sVarY != null) && dVar.f12578e.O(sVar, sVarY)) {
                    if (animatorF.isRunning() || animatorF.isStarted()) {
                        animatorF.cancel();
                    } else {
                        aVarC.remove(animatorF);
                    }
                }
            }
        }
        s(viewGroup, this.f12560p, this.f12561q, this.f12564t, this.f12565u);
        f0();
    }

    public m b(f fVar) {
        if (this.f12539A == null) {
            this.f12539A = new ArrayList<>();
        }
        this.f12539A.add(fVar);
        return this;
    }

    public m b0(f fVar) {
        ArrayList<f> arrayList = this.f12539A;
        if (arrayList != null) {
            arrayList.remove(fVar);
            if (this.f12539A.size() == 0) {
                this.f12539A = null;
            }
        }
        return this;
    }

    public m c0(View view) {
        this.f12550f.remove(view);
        return this;
    }

    protected void cancel() {
        for (int size = this.f12567w.size() - 1; size >= 0; size--) {
            this.f12567w.get(size).cancel();
        }
        ArrayList<f> arrayList = this.f12539A;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.f12539A.clone();
        int size2 = arrayList2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            ((f) arrayList2.get(i10)).d(this);
        }
    }

    public m d(View view) {
        this.f12550f.add(view);
        return this;
    }

    public void d0(View view) {
        if (this.f12569y) {
            if (!this.f12570z) {
                for (int size = this.f12567w.size() - 1; size >= 0; size--) {
                    C1961a.c(this.f12567w.get(size));
                }
                ArrayList<f> arrayList = this.f12539A;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f12539A.clone();
                    int size2 = arrayList2.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        ((f) arrayList2.get(i10)).c(this);
                    }
                }
            }
            this.f12569y = false;
        }
    }

    protected void f0() {
        m0();
        S.a<Animator, d> aVarC = C();
        for (Animator animator : this.f12540B) {
            if (aVarC.containsKey(animator)) {
                m0();
                e0(animator, aVarC);
            }
        }
        this.f12540B.clear();
        t();
    }

    protected void g(Animator animator) {
        if (animator == null) {
            t();
            return;
        }
        if (u() >= 0) {
            animator.setDuration(u());
        }
        if (E() >= 0) {
            animator.setStartDelay(E() + animator.getStartDelay());
        }
        if (x() != null) {
            animator.setInterpolator(x());
        }
        animator.addListener(new c());
        animator.start();
    }

    public m g0(long j10) {
        this.f12547c = j10;
        return this;
    }

    public void h0(e eVar) {
        this.f12542D = eVar;
    }

    public m i0(TimeInterpolator timeInterpolator) {
        this.f12548d = timeInterpolator;
        return this;
    }

    public abstract void j(s sVar);

    public void j0(AbstractC1967g abstractC1967g) {
        if (abstractC1967g == null) {
            this.f12544F = f12537H;
        } else {
            this.f12544F = abstractC1967g;
        }
    }

    public void k0(p pVar) {
        this.f12541C = pVar;
    }

    public m l0(long j10) {
        this.f12546b = j10;
        return this;
    }

    void m(s sVar) {
        String[] strArrB;
        if (this.f12541C == null || sVar.f12597a.isEmpty() || (strArrB = this.f12541C.b()) == null) {
            return;
        }
        for (String str : strArrB) {
            if (!sVar.f12597a.containsKey(str)) {
                this.f12541C.a(sVar);
                return;
            }
        }
    }

    protected void m0() {
        if (this.f12568x == 0) {
            ArrayList<f> arrayList = this.f12539A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f12539A.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((f) arrayList2.get(i10)).a(this);
                }
            }
            this.f12570z = false;
        }
        this.f12568x++;
    }

    public abstract void n(s sVar);

    String n0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f12547c != -1) {
            str2 = str2 + "dur(" + this.f12547c + ") ";
        }
        if (this.f12546b != -1) {
            str2 = str2 + "dly(" + this.f12546b + ") ";
        }
        if (this.f12548d != null) {
            str2 = str2 + "interp(" + this.f12548d + ") ";
        }
        if (this.f12549e.size() <= 0 && this.f12550f.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f12549e.size() > 0) {
            for (int i10 = 0; i10 < this.f12549e.size(); i10++) {
                if (i10 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f12549e.get(i10);
            }
        }
        if (this.f12550f.size() > 0) {
            for (int i11 = 0; i11 < this.f12550f.size(); i11++) {
                if (i11 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f12550f.get(i11);
            }
        }
        return str3 + ")";
    }

    void o(ViewGroup viewGroup, boolean z10) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        S.a<String, String> aVar;
        p(z10);
        if ((this.f12549e.size() > 0 || this.f12550f.size() > 0) && (((arrayList = this.f12551g) == null || arrayList.isEmpty()) && ((arrayList2 = this.f12552h) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.f12549e.size(); i10++) {
                View viewFindViewById = viewGroup.findViewById(this.f12549e.get(i10).intValue());
                if (viewFindViewById != null) {
                    s sVar = new s(viewFindViewById);
                    if (z10) {
                        n(sVar);
                    } else {
                        j(sVar);
                    }
                    sVar.f12599c.add(this);
                    m(sVar);
                    if (z10) {
                        f(this.f12560p, viewFindViewById, sVar);
                    } else {
                        f(this.f12561q, viewFindViewById, sVar);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f12550f.size(); i11++) {
                View view = this.f12550f.get(i11);
                s sVar2 = new s(view);
                if (z10) {
                    n(sVar2);
                } else {
                    j(sVar2);
                }
                sVar2.f12599c.add(this);
                m(sVar2);
                if (z10) {
                    f(this.f12560p, view, sVar2);
                } else {
                    f(this.f12561q, view, sVar2);
                }
            }
        } else {
            l(viewGroup, z10);
        }
        if (z10 || (aVar = this.f12543E) == null) {
            return;
        }
        int size = aVar.getSize();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList3.add(this.f12560p.f12603d.remove(this.f12543E.f(i12)));
        }
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.f12560p.f12603d.put(this.f12543E.j(i13), view2);
            }
        }
    }

    void p(boolean z10) {
        if (z10) {
            this.f12560p.f12600a.clear();
            this.f12560p.f12601b.clear();
            this.f12560p.f12602c.b();
        } else {
            this.f12561q.f12600a.clear();
            this.f12561q.f12601b.clear();
            this.f12561q.f12602c.b();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public m clone() {
        try {
            m mVar = (m) super.clone();
            mVar.f12540B = new ArrayList<>();
            mVar.f12560p = new t();
            mVar.f12561q = new t();
            mVar.f12564t = null;
            mVar.f12565u = null;
            return mVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator r(ViewGroup viewGroup, s sVar, s sVar2) {
        return null;
    }

    protected void s(ViewGroup viewGroup, t tVar, t tVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        Animator animatorR;
        int i10;
        int i11;
        View view;
        s sVar;
        Animator animator;
        s sVar2;
        int i12;
        S.a<Animator, d> aVarC = C();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long jMin = Long.MAX_VALUE;
        int i13 = 0;
        while (i13 < size) {
            s sVar3 = arrayList.get(i13);
            s sVar4 = arrayList2.get(i13);
            if (sVar3 != null && !sVar3.f12599c.contains(this)) {
                sVar3 = null;
            }
            if (sVar4 != null && !sVar4.f12599c.contains(this)) {
                sVar4 = null;
            }
            if (!(sVar3 == null && sVar4 == null) && ((sVar3 == null || sVar4 == null || O(sVar3, sVar4)) && (animatorR = r(viewGroup, sVar3, sVar4)) != null)) {
                if (sVar4 != null) {
                    view = sVar4.f12598b;
                    String[] strArrM = M();
                    if (strArrM != null && strArrM.length > 0) {
                        sVar2 = new s(view);
                        i10 = size;
                        i11 = i13;
                        s sVar5 = tVar2.f12600a.get(view);
                        if (sVar5 != null) {
                            int i14 = 0;
                            while (i14 < strArrM.length) {
                                Map<String, Object> map = sVar2.f12597a;
                                String[] strArr = strArrM;
                                String str = strArr[i14];
                                map.put(str, sVar5.f12597a.get(str));
                                i14++;
                                strArrM = strArr;
                            }
                        }
                        int size2 = aVarC.getSize();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size2) {
                                animator = animatorR;
                                break;
                            }
                            d dVar = aVarC.get(aVarC.f(i15));
                            if (dVar.f12576c != null && dVar.f12574a == view) {
                                i12 = size2;
                                if (dVar.f12575b.equals(z()) && dVar.f12576c.equals(sVar2)) {
                                    animator = null;
                                    break;
                                }
                            } else {
                                i12 = size2;
                            }
                            i15++;
                            size2 = i12;
                        }
                    } else {
                        i10 = size;
                        i11 = i13;
                        animator = animatorR;
                        sVar2 = null;
                    }
                    animatorR = animator;
                    sVar = sVar2;
                } else {
                    i10 = size;
                    i11 = i13;
                    view = sVar3.f12598b;
                    sVar = null;
                }
                if (animatorR != null) {
                    p pVar = this.f12541C;
                    if (pVar != null) {
                        long jC = pVar.c(viewGroup, this, sVar3, sVar4);
                        sparseIntArray.put(this.f12540B.size(), (int) jC);
                        jMin = Math.min(jC, jMin);
                    }
                    aVarC.put(animatorR, new d(view, z(), this, A.d(viewGroup), sVar));
                    this.f12540B.add(animatorR);
                    jMin = jMin;
                }
            } else {
                i10 = size;
                i11 = i13;
            }
            i13 = i11 + 1;
            size = i10;
        }
        if (sparseIntArray.size() != 0) {
            for (int i16 = 0; i16 < sparseIntArray.size(); i16++) {
                Animator animator2 = this.f12540B.get(sparseIntArray.keyAt(i16));
                animator2.setStartDelay((((long) sparseIntArray.valueAt(i16)) - jMin) + animator2.getStartDelay());
            }
        }
    }

    protected void t() {
        int i10 = this.f12568x - 1;
        this.f12568x = i10;
        if (i10 == 0) {
            ArrayList<f> arrayList = this.f12539A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f12539A.clone();
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((f) arrayList2.get(i11)).b(this);
                }
            }
            for (int i12 = 0; i12 < this.f12560p.f12602c.o(); i12++) {
                View viewP = this.f12560p.f12602c.p(i12);
                if (viewP != null) {
                    Q.u0(viewP, false);
                }
            }
            for (int i13 = 0; i13 < this.f12561q.f12602c.o(); i13++) {
                View viewP2 = this.f12561q.f12602c.p(i13);
                if (viewP2 != null) {
                    Q.u0(viewP2, false);
                }
            }
            this.f12570z = true;
        }
    }

    public String toString() {
        return n0("");
    }

    public long u() {
        return this.f12547c;
    }

    public Rect v() {
        e eVar = this.f12542D;
        if (eVar == null) {
            return null;
        }
        return eVar.a(this);
    }

    public e w() {
        return this.f12542D;
    }

    public TimeInterpolator x() {
        return this.f12548d;
    }

    s y(View view, boolean z10) {
        q qVar = this.f12562r;
        if (qVar != null) {
            return qVar.y(view, z10);
        }
        ArrayList<s> arrayList = z10 ? this.f12564t : this.f12565u;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            s sVar = arrayList.get(i10);
            if (sVar == null) {
                return null;
            }
            if (sVar.f12598b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (z10 ? this.f12565u : this.f12564t).get(i10);
        }
        return null;
    }

    public String z() {
        return this.f12545a;
    }
}
