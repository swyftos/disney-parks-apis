package n5;

import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.r0;
import java.util.ArrayList;
import n5.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class e<T extends e<T>> implements n5.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f19442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f19443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f19444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f19445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final n5.f f19446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f19448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f19449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f19450i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f19451j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ArrayList<q> f19452k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList<r> f19453l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n5.b f19454m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final s f19429n = new g("translationX");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final s f19430o = new h("translationY");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final s f19431p = new i("translationZ");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final s f19432q = new j("scaleX");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final s f19433r = new k("scaleY");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final s f19434s = new l("rotation");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final s f19435t = new m("rotationX");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final s f19436u = new n("rotationY");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final s f19437v = new o("x");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final s f19438w = new a("y");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final s f19439x = new b("z");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final s f19440y = new c("alpha");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final s f19441z = new d("scrollX");
    public static final s A = new C0237e("scrollY");

    class a extends s {
        a(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getY();
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setY(f6);
        }
    }

    class b extends s {
        b(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return r0.O(view);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            r0.K0(view, f6);
        }
    }

    class c extends s {
        c(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getAlpha();
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setAlpha(f6);
        }
    }

    class d extends s {
        d(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScrollX();
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setScrollX((int) f6);
        }
    }

    /* JADX INFO: renamed from: n5.e$e, reason: collision with other inner class name */
    class C0237e extends s {
        C0237e(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScrollY();
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setScrollY((int) f6);
        }
    }

    class f extends n5.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n5.g f19455b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, n5.g gVar) {
            super(str);
            this.f19455b = gVar;
        }

        @Override // n5.f
        public float a(Object obj) {
            return this.f19455b.a();
        }

        @Override // n5.f
        public void b(Object obj, float f6) {
            this.f19455b.b(f6);
        }
    }

    class g extends s {
        g(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getTranslationX();
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setTranslationX(f6);
        }
    }

    class h extends s {
        h(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getTranslationY();
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setTranslationY(f6);
        }
    }

    class i extends s {
        i(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return r0.L(view);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            r0.I0(view, f6);
        }
    }

    class j extends s {
        j(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleX();
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setScaleX(f6);
        }
    }

    class k extends s {
        k(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleY();
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setScaleY(f6);
        }
    }

    class l extends s {
        l(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotation();
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setRotation(f6);
        }
    }

    class m extends s {
        m(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationX();
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setRotationX(f6);
        }
    }

    class n extends s {
        n(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationY();
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setRotationY(f6);
        }
    }

    class o extends s {
        o(String str) {
            super(str, null);
        }

        @Override // n5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getX();
        }

        @Override // n5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setX(f6);
        }
    }

    static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f19457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f19458b;

        p() {
        }
    }

    public interface q {
        void a(e eVar, boolean z5, float f6, float f7);
    }

    public interface r {
        void b(e eVar, float f6, float f7);
    }

    public static abstract class s extends n5.f<View> {
        /* synthetic */ s(String str, g gVar) {
            this(str);
        }

        private s(String str) {
            super(str);
        }
    }

    e(n5.g gVar) {
        this.f19442a = 0.0f;
        this.f19443b = Float.MAX_VALUE;
        this.f19444c = false;
        this.f19447f = false;
        this.f19448g = Float.MAX_VALUE;
        this.f19449h = -Float.MAX_VALUE;
        this.f19450i = 0L;
        this.f19452k = new ArrayList<>();
        this.f19453l = new ArrayList<>();
        this.f19445d = null;
        this.f19446e = new f("FloatValueHolder", gVar);
        this.f19451j = 1.0f;
    }

    private void d(boolean z5) {
        this.f19447f = false;
        e().k(this);
        this.f19450i = 0L;
        this.f19444c = false;
        for (int i6 = 0; i6 < this.f19452k.size(); i6++) {
            if (this.f19452k.get(i6) != null) {
                this.f19452k.get(i6).a(this, z5, this.f19443b, this.f19442a);
            }
        }
        i(this.f19452k);
    }

    private float f() {
        return this.f19446e.a(this.f19445d);
    }

    private static <T> void i(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void r() {
        if (this.f19447f) {
            return;
        }
        this.f19447f = true;
        if (!this.f19444c) {
            this.f19443b = f();
        }
        float f6 = this.f19443b;
        if (f6 > this.f19448g || f6 < this.f19449h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        e().d(this, 0L);
    }

    @Override // n5.b.c
    public boolean a(long j6) {
        long j7 = this.f19450i;
        if (j7 == 0) {
            this.f19450i = j6;
            m(this.f19443b);
            return false;
        }
        long j8 = j6 - j7;
        this.f19450i = j6;
        float fG = e().g();
        boolean zS = s(fG == 0.0f ? 2147483647L : (long) (j8 / fG));
        float fMin = Math.min(this.f19443b, this.f19448g);
        this.f19443b = fMin;
        float fMax = Math.max(fMin, this.f19449h);
        this.f19443b = fMax;
        m(fMax);
        if (zS) {
            d(false);
        }
        return zS;
    }

    public T b(q qVar) {
        if (!this.f19452k.contains(qVar)) {
            this.f19452k.add(qVar);
        }
        return this;
    }

    public T c(r rVar) {
        if (h()) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!this.f19453l.contains(rVar)) {
            this.f19453l.add(rVar);
        }
        return this;
    }

    public n5.b e() {
        n5.b bVar = this.f19454m;
        return bVar != null ? bVar : n5.b.h();
    }

    float g() {
        return this.f19451j * 0.75f;
    }

    public boolean h() {
        return this.f19447f;
    }

    public T j(float f6) {
        this.f19448g = f6;
        return this;
    }

    public T k(float f6) {
        this.f19449h = f6;
        return this;
    }

    public T l(float f6) {
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f19451j = f6;
        p(f6 * 0.75f);
        return this;
    }

    void m(float f6) {
        this.f19446e.b(this.f19445d, f6);
        for (int i6 = 0; i6 < this.f19453l.size(); i6++) {
            if (this.f19453l.get(i6) != null) {
                this.f19453l.get(i6).b(this, this.f19443b, this.f19442a);
            }
        }
        i(this.f19453l);
    }

    public T n(float f6) {
        this.f19443b = f6;
        this.f19444c = true;
        return this;
    }

    public T o(float f6) {
        this.f19442a = f6;
        return this;
    }

    abstract void p(float f6);

    public void q() {
        if (!e().j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f19447f) {
            return;
        }
        r();
    }

    abstract boolean s(long j6);

    <K> e(K k6, n5.f<K> fVar) {
        this.f19442a = 0.0f;
        this.f19443b = Float.MAX_VALUE;
        this.f19444c = false;
        this.f19447f = false;
        this.f19448g = Float.MAX_VALUE;
        this.f19449h = -Float.MAX_VALUE;
        this.f19450i = 0L;
        this.f19452k = new ArrayList<>();
        this.f19453l = new ArrayList<>();
        this.f19445d = k6;
        this.f19446e = fVar;
        if (fVar != f19434s && fVar != f19435t && fVar != f19436u) {
            if (fVar == f19440y) {
                this.f19451j = 0.00390625f;
                return;
            } else if (fVar != f19432q && fVar != f19433r) {
                this.f19451j = 1.0f;
                return;
            } else {
                this.f19451j = 0.002f;
                return;
            }
        }
        this.f19451j = 0.1f;
    }
}
