package X1;

import Ta.Q;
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

/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class m implements Cloneable {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final int[] f5041G = {2, 1, 3, 4};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final AbstractC0729g f5042H = new a();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static ThreadLocal<S.a<Animator, d>> f5043I = new ThreadLocal<>();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    p f5046C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private e f5047D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private S.a<String, String> f5048E;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<s> f5069t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<s> f5070u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5050a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5051b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f5052c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeInterpolator f5053d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<Integer> f5054e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<View> f5055f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<String> f5056g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<Class<?>> f5057h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<Integer> f5058i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<View> f5059j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList<Class<?>> f5060k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList<String> f5061l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList<Integer> f5062m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList<View> f5063n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList<Class<?>> f5064o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private t f5065p = new t();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private t f5066q = new t();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    q f5067r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int[] f5068s = f5041G;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f5071v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ArrayList<Animator> f5072w = new ArrayList<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f5073x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f5074y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f5075z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ArrayList<f> f5044A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ArrayList<Animator> f5045B = new ArrayList<>();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private AbstractC0729g f5049F = f5042H;

    /* JADX INFO: compiled from: Transition.java */
    class a extends AbstractC0729g {
        a() {
        }

        @Override // X1.AbstractC0729g
        public Path a(float f5, float f6, float f7, float f8) {
            Path path = new Path();
            path.moveTo(f5, f6);
            path.lineTo(f7, f8);
            return path;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ S.a f5076a;

        b(S.a aVar) {
            this.f5076a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5076a.remove(animator);
            m.this.f5072w.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            m.this.f5072w.add(animator);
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
        View f5079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f5080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        s f5081c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        K f5082d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        m f5083e;

        d(View view, String str, m mVar, K k5, s sVar) {
            this.f5079a = view;
            this.f5080b = str;
            this.f5081c = sVar;
            this.f5082d = k5;
            this.f5083e = mVar;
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
        S.a<Animator, d> aVar = f5043I.get();
        if (aVar != null) {
            return aVar;
        }
        S.a<Animator, d> aVar2 = new S.a<>();
        f5043I.set(aVar2);
        return aVar2;
    }

    private static boolean S(s sVar, s sVar2, String str) {
        Object obj = sVar.f5102a.get(str);
        Object obj2 = sVar2.f5102a.get(str);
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
        for (int i5 = 0; i5 < size; i5++) {
            View viewValueAt = sparseArray.valueAt(i5);
            if (viewValueAt != null && N(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i5))) != null && N(view)) {
                s sVar = aVar.get(viewValueAt);
                s sVar2 = aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.f5069t.add(sVar);
                    this.f5070u.add(sVar2);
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
            if (viewF != null && N(viewF) && (sVarRemove = aVar2.remove(viewF)) != null && N(sVarRemove.f5103b)) {
                this.f5069t.add(aVar.h(size));
                this.f5070u.add(sVarRemove);
            }
        }
    }

    private void W(S.a<View, s> aVar, S.a<View, s> aVar2, S.h<View> hVar, S.h<View> hVar2) {
        View viewF;
        int iO = hVar.o();
        for (int i5 = 0; i5 < iO; i5++) {
            View viewP = hVar.p(i5);
            if (viewP != null && N(viewP) && (viewF = hVar2.f(hVar.j(i5))) != null && N(viewF)) {
                s sVar = aVar.get(viewP);
                s sVar2 = aVar2.get(viewF);
                if (sVar != null && sVar2 != null) {
                    this.f5069t.add(sVar);
                    this.f5070u.add(sVar2);
                    aVar.remove(viewP);
                    aVar2.remove(viewF);
                }
            }
        }
    }

    private void X(S.a<View, s> aVar, S.a<View, s> aVar2, S.a<String, View> aVar3, S.a<String, View> aVar4) {
        View view;
        int size = aVar3.getSize();
        for (int i5 = 0; i5 < size; i5++) {
            View viewK = aVar3.k(i5);
            if (viewK != null && N(viewK) && (view = aVar4.get(aVar3.f(i5))) != null && N(view)) {
                s sVar = aVar.get(viewK);
                s sVar2 = aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.f5069t.add(sVar);
                    this.f5070u.add(sVar2);
                    aVar.remove(viewK);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void Y(t tVar, t tVar2) {
        S.a<View, s> aVar = new S.a<>(tVar.f5105a);
        S.a<View, s> aVar2 = new S.a<>(tVar2.f5105a);
        int i5 = 0;
        while (true) {
            int[] iArr = this.f5068s;
            if (i5 >= iArr.length) {
                e(aVar, aVar2);
                return;
            }
            int i6 = iArr[i5];
            if (i6 == 1) {
                V(aVar, aVar2);
            } else if (i6 == 2) {
                X(aVar, aVar2, tVar.f5108d, tVar2.f5108d);
            } else if (i6 == 3) {
                U(aVar, aVar2, tVar.f5106b, tVar2.f5106b);
            } else if (i6 == 4) {
                W(aVar, aVar2, tVar.f5107c, tVar2.f5107c);
            }
            i5++;
        }
    }

    private void e(S.a<View, s> aVar, S.a<View, s> aVar2) {
        for (int i5 = 0; i5 < aVar.getSize(); i5++) {
            s sVarK = aVar.k(i5);
            if (N(sVarK.f5103b)) {
                this.f5069t.add(sVarK);
                this.f5070u.add(null);
            }
        }
        for (int i6 = 0; i6 < aVar2.getSize(); i6++) {
            s sVarK2 = aVar2.k(i6);
            if (N(sVarK2.f5103b)) {
                this.f5070u.add(sVarK2);
                this.f5069t.add(null);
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
        tVar.f5105a.put(view, sVar);
        int id = view.getId();
        if (id >= 0) {
            if (tVar.f5106b.indexOfKey(id) >= 0) {
                tVar.f5106b.put(id, null);
            } else {
                tVar.f5106b.put(id, view);
            }
        }
        String strG = Q.G(view);
        if (strG != null) {
            if (tVar.f5108d.containsKey(strG)) {
                tVar.f5108d.put(strG, null);
            } else {
                tVar.f5108d.put(strG, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (tVar.f5107c.g(itemIdAtPosition) < 0) {
                    Q.u0(view, true);
                    tVar.f5107c.l(itemIdAtPosition, view);
                    return;
                }
                View viewF = tVar.f5107c.f(itemIdAtPosition);
                if (viewF != null) {
                    Q.u0(viewF, false);
                    tVar.f5107c.l(itemIdAtPosition, null);
                }
            }
        }
    }

    private void l(View view, boolean z4) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f5058i;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.f5059j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f5060k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        if (this.f5060k.get(i5).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    s sVar = new s(view);
                    if (z4) {
                        n(sVar);
                    } else {
                        j(sVar);
                    }
                    sVar.f5104c.add(this);
                    m(sVar);
                    if (z4) {
                        f(this.f5065p, view, sVar);
                    } else {
                        f(this.f5066q, view, sVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f5062m;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.f5063n;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f5064o;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i6 = 0; i6 < size2; i6++) {
                                    if (this.f5064o.get(i6).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                                l(viewGroup.getChildAt(i7), z4);
                            }
                        }
                    }
                }
            }
        }
    }

    public AbstractC0729g A() {
        return this.f5049F;
    }

    public p B() {
        return this.f5046C;
    }

    public long D() {
        return this.f5051b;
    }

    public List<Integer> F() {
        return this.f5054e;
    }

    public List<String> H() {
        return this.f5056g;
    }

    public List<Class<?>> I() {
        return this.f5057h;
    }

    public List<View> J() {
        return this.f5055f;
    }

    public String[] K() {
        return null;
    }

    public s L(View view, boolean z4) {
        q qVar = this.f5067r;
        if (qVar != null) {
            return qVar.L(view, z4);
        }
        return (z4 ? this.f5065p : this.f5066q).f5105a.get(view);
    }

    public boolean M(s sVar, s sVar2) {
        if (sVar != null && sVar2 != null) {
            String[] strArrK = K();
            if (strArrK != null) {
                for (String str : strArrK) {
                    if (S(sVar, sVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator<String> it = sVar.f5102a.keySet().iterator();
                while (it.hasNext()) {
                    if (S(sVar, sVar2, it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean N(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f5058i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f5059j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f5060k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (this.f5060k.get(i5).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f5061l != null && Q.G(view) != null && this.f5061l.contains(Q.G(view))) {
            return false;
        }
        if ((this.f5054e.size() == 0 && this.f5055f.size() == 0 && (((arrayList = this.f5057h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f5056g) == null || arrayList2.isEmpty()))) || this.f5054e.contains(Integer.valueOf(id)) || this.f5055f.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f5056g;
        if (arrayList6 != null && arrayList6.contains(Q.G(view))) {
            return true;
        }
        if (this.f5057h != null) {
            for (int i6 = 0; i6 < this.f5057h.size(); i6++) {
                if (this.f5057h.get(i6).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void Z(View view) {
        if (this.f5075z) {
            return;
        }
        for (int size = this.f5072w.size() - 1; size >= 0; size--) {
            C0723a.b(this.f5072w.get(size));
        }
        ArrayList<f> arrayList = this.f5044A;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f5044A.clone();
            int size2 = arrayList2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                ((f) arrayList2.get(i5)).d(this);
            }
        }
        this.f5074y = true;
    }

    void a0(ViewGroup viewGroup) {
        d dVar;
        this.f5069t = new ArrayList<>();
        this.f5070u = new ArrayList<>();
        Y(this.f5065p, this.f5066q);
        S.a<Animator, d> aVarC = C();
        int size = aVarC.getSize();
        K kD = A.d(viewGroup);
        for (int i5 = size - 1; i5 >= 0; i5--) {
            Animator animatorF = aVarC.f(i5);
            if (animatorF != null && (dVar = aVarC.get(animatorF)) != null && dVar.f5079a != null && kD.equals(dVar.f5082d)) {
                s sVar = dVar.f5081c;
                View view = dVar.f5079a;
                s sVarL = L(view, true);
                s sVarY = y(view, true);
                if (sVarL == null && sVarY == null) {
                    sVarY = this.f5066q.f5105a.get(view);
                }
                if ((sVarL != null || sVarY != null) && dVar.f5083e.M(sVar, sVarY)) {
                    if (animatorF.isRunning() || animatorF.isStarted()) {
                        animatorF.cancel();
                    } else {
                        aVarC.remove(animatorF);
                    }
                }
            }
        }
        s(viewGroup, this.f5065p, this.f5066q, this.f5069t, this.f5070u);
        f0();
    }

    public m b(f fVar) {
        if (this.f5044A == null) {
            this.f5044A = new ArrayList<>();
        }
        this.f5044A.add(fVar);
        return this;
    }

    public m b0(f fVar) {
        ArrayList<f> arrayList = this.f5044A;
        if (arrayList != null) {
            arrayList.remove(fVar);
            if (this.f5044A.size() == 0) {
                this.f5044A = null;
            }
        }
        return this;
    }

    public m c0(View view) {
        this.f5055f.remove(view);
        return this;
    }

    protected void cancel() {
        for (int size = this.f5072w.size() - 1; size >= 0; size--) {
            this.f5072w.get(size).cancel();
        }
        ArrayList<f> arrayList = this.f5044A;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.f5044A.clone();
        int size2 = arrayList2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ((f) arrayList2.get(i5)).b(this);
        }
    }

    public m d(View view) {
        this.f5055f.add(view);
        return this;
    }

    public void d0(View view) {
        if (this.f5074y) {
            if (!this.f5075z) {
                for (int size = this.f5072w.size() - 1; size >= 0; size--) {
                    C0723a.c(this.f5072w.get(size));
                }
                ArrayList<f> arrayList = this.f5044A;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f5044A.clone();
                    int size2 = arrayList2.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        ((f) arrayList2.get(i5)).a(this);
                    }
                }
            }
            this.f5074y = false;
        }
    }

    protected void f0() {
        m0();
        S.a<Animator, d> aVarC = C();
        for (Animator animator : this.f5045B) {
            if (aVarC.containsKey(animator)) {
                m0();
                e0(animator, aVarC);
            }
        }
        this.f5045B.clear();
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
        if (D() >= 0) {
            animator.setStartDelay(D() + animator.getStartDelay());
        }
        if (x() != null) {
            animator.setInterpolator(x());
        }
        animator.addListener(new c());
        animator.start();
    }

    public m g0(long j5) {
        this.f5052c = j5;
        return this;
    }

    public void h0(e eVar) {
        this.f5047D = eVar;
    }

    public m i0(TimeInterpolator timeInterpolator) {
        this.f5053d = timeInterpolator;
        return this;
    }

    public abstract void j(s sVar);

    public void j0(AbstractC0729g abstractC0729g) {
        if (abstractC0729g == null) {
            this.f5049F = f5042H;
        } else {
            this.f5049F = abstractC0729g;
        }
    }

    public void k0(p pVar) {
        this.f5046C = pVar;
    }

    public m l0(long j5) {
        this.f5051b = j5;
        return this;
    }

    void m(s sVar) {
        String[] strArrB;
        if (this.f5046C == null || sVar.f5102a.isEmpty() || (strArrB = this.f5046C.b()) == null) {
            return;
        }
        for (String str : strArrB) {
            if (!sVar.f5102a.containsKey(str)) {
                this.f5046C.a(sVar);
                return;
            }
        }
    }

    protected void m0() {
        if (this.f5073x == 0) {
            ArrayList<f> arrayList = this.f5044A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f5044A.clone();
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((f) arrayList2.get(i5)).e(this);
                }
            }
            this.f5075z = false;
        }
        this.f5073x++;
    }

    public abstract void n(s sVar);

    String n0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f5052c != -1) {
            str2 = str2 + "dur(" + this.f5052c + ") ";
        }
        if (this.f5051b != -1) {
            str2 = str2 + "dly(" + this.f5051b + ") ";
        }
        if (this.f5053d != null) {
            str2 = str2 + "interp(" + this.f5053d + ") ";
        }
        if (this.f5054e.size() <= 0 && this.f5055f.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f5054e.size() > 0) {
            for (int i5 = 0; i5 < this.f5054e.size(); i5++) {
                if (i5 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f5054e.get(i5);
            }
        }
        if (this.f5055f.size() > 0) {
            for (int i6 = 0; i6 < this.f5055f.size(); i6++) {
                if (i6 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f5055f.get(i6);
            }
        }
        return str3 + ")";
    }

    void o(ViewGroup viewGroup, boolean z4) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        S.a<String, String> aVar;
        p(z4);
        if ((this.f5054e.size() > 0 || this.f5055f.size() > 0) && (((arrayList = this.f5056g) == null || arrayList.isEmpty()) && ((arrayList2 = this.f5057h) == null || arrayList2.isEmpty()))) {
            for (int i5 = 0; i5 < this.f5054e.size(); i5++) {
                View viewFindViewById = viewGroup.findViewById(this.f5054e.get(i5).intValue());
                if (viewFindViewById != null) {
                    s sVar = new s(viewFindViewById);
                    if (z4) {
                        n(sVar);
                    } else {
                        j(sVar);
                    }
                    sVar.f5104c.add(this);
                    m(sVar);
                    if (z4) {
                        f(this.f5065p, viewFindViewById, sVar);
                    } else {
                        f(this.f5066q, viewFindViewById, sVar);
                    }
                }
            }
            for (int i6 = 0; i6 < this.f5055f.size(); i6++) {
                View view = this.f5055f.get(i6);
                s sVar2 = new s(view);
                if (z4) {
                    n(sVar2);
                } else {
                    j(sVar2);
                }
                sVar2.f5104c.add(this);
                m(sVar2);
                if (z4) {
                    f(this.f5065p, view, sVar2);
                } else {
                    f(this.f5066q, view, sVar2);
                }
            }
        } else {
            l(viewGroup, z4);
        }
        if (z4 || (aVar = this.f5048E) == null) {
            return;
        }
        int size = aVar.getSize();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            arrayList3.add(this.f5065p.f5108d.remove(this.f5048E.f(i7)));
        }
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = (View) arrayList3.get(i8);
            if (view2 != null) {
                this.f5065p.f5108d.put(this.f5048E.k(i8), view2);
            }
        }
    }

    void p(boolean z4) {
        if (z4) {
            this.f5065p.f5105a.clear();
            this.f5065p.f5106b.clear();
            this.f5065p.f5107c.b();
        } else {
            this.f5066q.f5105a.clear();
            this.f5066q.f5106b.clear();
            this.f5066q.f5107c.b();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public m clone() {
        try {
            m mVar = (m) super.clone();
            mVar.f5045B = new ArrayList<>();
            mVar.f5065p = new t();
            mVar.f5066q = new t();
            mVar.f5069t = null;
            mVar.f5070u = null;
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
        int i5;
        int i6;
        View view;
        s sVar;
        Animator animator;
        s sVar2;
        int i7;
        S.a<Animator, d> aVarC = C();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long jMin = Long.MAX_VALUE;
        int i8 = 0;
        while (i8 < size) {
            s sVar3 = arrayList.get(i8);
            s sVar4 = arrayList2.get(i8);
            if (sVar3 != null && !sVar3.f5104c.contains(this)) {
                sVar3 = null;
            }
            if (sVar4 != null && !sVar4.f5104c.contains(this)) {
                sVar4 = null;
            }
            if (!(sVar3 == null && sVar4 == null) && ((sVar3 == null || sVar4 == null || M(sVar3, sVar4)) && (animatorR = r(viewGroup, sVar3, sVar4)) != null)) {
                if (sVar4 != null) {
                    view = sVar4.f5103b;
                    String[] strArrK = K();
                    if (strArrK != null && strArrK.length > 0) {
                        sVar2 = new s(view);
                        i5 = size;
                        i6 = i8;
                        s sVar5 = tVar2.f5105a.get(view);
                        if (sVar5 != null) {
                            int i9 = 0;
                            while (i9 < strArrK.length) {
                                Map<String, Object> map = sVar2.f5102a;
                                String[] strArr = strArrK;
                                String str = strArr[i9];
                                map.put(str, sVar5.f5102a.get(str));
                                i9++;
                                strArrK = strArr;
                            }
                        }
                        int size2 = aVarC.getSize();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size2) {
                                animator = animatorR;
                                break;
                            }
                            d dVar = aVarC.get(aVarC.f(i10));
                            if (dVar.f5081c != null && dVar.f5079a == view) {
                                i7 = size2;
                                if (dVar.f5080b.equals(z()) && dVar.f5081c.equals(sVar2)) {
                                    animator = null;
                                    break;
                                }
                            } else {
                                i7 = size2;
                            }
                            i10++;
                            size2 = i7;
                        }
                    } else {
                        i5 = size;
                        i6 = i8;
                        animator = animatorR;
                        sVar2 = null;
                    }
                    animatorR = animator;
                    sVar = sVar2;
                } else {
                    i5 = size;
                    i6 = i8;
                    view = sVar3.f5103b;
                    sVar = null;
                }
                if (animatorR != null) {
                    p pVar = this.f5046C;
                    if (pVar != null) {
                        long jC = pVar.c(viewGroup, this, sVar3, sVar4);
                        sparseIntArray.put(this.f5045B.size(), (int) jC);
                        jMin = Math.min(jC, jMin);
                    }
                    aVarC.put(animatorR, new d(view, z(), this, A.d(viewGroup), sVar));
                    this.f5045B.add(animatorR);
                    jMin = jMin;
                }
            } else {
                i5 = size;
                i6 = i8;
            }
            i8 = i6 + 1;
            size = i5;
        }
        if (sparseIntArray.size() != 0) {
            for (int i11 = 0; i11 < sparseIntArray.size(); i11++) {
                Animator animator2 = this.f5045B.get(sparseIntArray.keyAt(i11));
                animator2.setStartDelay((((long) sparseIntArray.valueAt(i11)) - jMin) + animator2.getStartDelay());
            }
        }
    }

    protected void t() {
        int i5 = this.f5073x - 1;
        this.f5073x = i5;
        if (i5 == 0) {
            ArrayList<f> arrayList = this.f5044A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f5044A.clone();
                int size = arrayList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((f) arrayList2.get(i6)).c(this);
                }
            }
            for (int i7 = 0; i7 < this.f5065p.f5107c.o(); i7++) {
                View viewP = this.f5065p.f5107c.p(i7);
                if (viewP != null) {
                    Q.u0(viewP, false);
                }
            }
            for (int i8 = 0; i8 < this.f5066q.f5107c.o(); i8++) {
                View viewP2 = this.f5066q.f5107c.p(i8);
                if (viewP2 != null) {
                    Q.u0(viewP2, false);
                }
            }
            this.f5075z = true;
        }
    }

    public String toString() {
        return n0("");
    }

    public long u() {
        return this.f5052c;
    }

    public Rect v() {
        e eVar = this.f5047D;
        if (eVar == null) {
            return null;
        }
        return eVar.a(this);
    }

    public e w() {
        return this.f5047D;
    }

    public TimeInterpolator x() {
        return this.f5053d;
    }

    s y(View view, boolean z4) {
        q qVar = this.f5067r;
        if (qVar != null) {
            return qVar.y(view, z4);
        }
        ArrayList<s> arrayList = z4 ? this.f5069t : this.f5070u;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            }
            s sVar = arrayList.get(i5);
            if (sVar == null) {
                return null;
            }
            if (sVar.f5103b == view) {
                break;
            }
            i5++;
        }
        if (i5 >= 0) {
            return (z4 ? this.f5070u : this.f5069t).get(i5);
        }
        return null;
    }

    public String z() {
        return this.f5050a;
    }
}
