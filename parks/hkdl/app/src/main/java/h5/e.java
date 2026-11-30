package h5;

import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.q0;
import h5.e;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class e<T extends e<T>> implements h5.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f16733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f16734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f16735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f16736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final h5.f f16737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f16738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f16739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f16740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f16741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f16742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ArrayList<q> f16743k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList<r> f16744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private h5.b f16745m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final s f16720n = new g("translationX");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final s f16721o = new h("translationY");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final s f16722p = new i("translationZ");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final s f16723q = new j("scaleX");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final s f16724r = new k("scaleY");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final s f16725s = new l("rotation");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final s f16726t = new m("rotationX");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final s f16727u = new n("rotationY");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final s f16728v = new o("x");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final s f16729w = new a("y");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final s f16730x = new b("z");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final s f16731y = new c("alpha");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final s f16732z = new d("scrollX");
    public static final s A = new C0220e("scrollY");

    class a extends s {
        a(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getY();
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setY(f6);
        }
    }

    class b extends s {
        b(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return q0.M(view);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            q0.H0(view, f6);
        }
    }

    class c extends s {
        c(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getAlpha();
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setAlpha(f6);
        }
    }

    class d extends s {
        d(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScrollX();
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setScrollX((int) f6);
        }
    }

    /* JADX INFO: renamed from: h5.e$e, reason: collision with other inner class name */
    class C0220e extends s {
        C0220e(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScrollY();
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setScrollY((int) f6);
        }
    }

    class f extends h5.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h5.g f16746b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, h5.g gVar) {
            super(str);
            this.f16746b = gVar;
        }

        @Override // h5.f
        public float a(Object obj) {
            return this.f16746b.a();
        }

        @Override // h5.f
        public void b(Object obj, float f6) {
            this.f16746b.b(f6);
        }
    }

    class g extends s {
        g(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getTranslationX();
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setTranslationX(f6);
        }
    }

    class h extends s {
        h(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getTranslationY();
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setTranslationY(f6);
        }
    }

    class i extends s {
        i(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return q0.J(view);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            q0.F0(view, f6);
        }
    }

    class j extends s {
        j(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleX();
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setScaleX(f6);
        }
    }

    class k extends s {
        k(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleY();
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setScaleY(f6);
        }
    }

    class l extends s {
        l(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotation();
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setRotation(f6);
        }
    }

    class m extends s {
        m(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationX();
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setRotationX(f6);
        }
    }

    class n extends s {
        n(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationY();
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setRotationY(f6);
        }
    }

    class o extends s {
        o(String str) {
            super(str, null);
        }

        @Override // h5.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getX();
        }

        @Override // h5.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f6) {
            view.setX(f6);
        }
    }

    static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f16748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f16749b;

        p() {
        }
    }

    public interface q {
        void a(e eVar, boolean z6, float f6, float f7);
    }

    public interface r {
        void b(e eVar, float f6, float f7);
    }

    public static abstract class s extends h5.f<View> {
        /* synthetic */ s(String str, g gVar) {
            this(str);
        }

        private s(String str) {
            super(str);
        }
    }

    e(h5.g gVar) {
        this.f16733a = 0.0f;
        this.f16734b = Float.MAX_VALUE;
        this.f16735c = false;
        this.f16738f = false;
        this.f16739g = Float.MAX_VALUE;
        this.f16740h = -Float.MAX_VALUE;
        this.f16741i = 0L;
        this.f16743k = new ArrayList<>();
        this.f16744l = new ArrayList<>();
        this.f16736d = null;
        this.f16737e = new f("FloatValueHolder", gVar);
        this.f16742j = 1.0f;
    }

    private void d(boolean z6) {
        this.f16738f = false;
        e().k(this);
        this.f16741i = 0L;
        this.f16735c = false;
        for (int i6 = 0; i6 < this.f16743k.size(); i6++) {
            if (this.f16743k.get(i6) != null) {
                this.f16743k.get(i6).a(this, z6, this.f16734b, this.f16733a);
            }
        }
        i(this.f16743k);
    }

    private float f() {
        return this.f16737e.a(this.f16736d);
    }

    private static <T> void i(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void r() {
        if (this.f16738f) {
            return;
        }
        this.f16738f = true;
        if (!this.f16735c) {
            this.f16734b = f();
        }
        float f6 = this.f16734b;
        if (f6 > this.f16739g || f6 < this.f16740h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        e().d(this, 0L);
    }

    @Override // h5.b.c
    public boolean a(long j6) {
        long j7 = this.f16741i;
        if (j7 == 0) {
            this.f16741i = j6;
            m(this.f16734b);
            return false;
        }
        long j8 = j6 - j7;
        this.f16741i = j6;
        float fG = e().g();
        boolean zS = s(fG == 0.0f ? 2147483647L : (long) (j8 / fG));
        float fMin = Math.min(this.f16734b, this.f16739g);
        this.f16734b = fMin;
        float fMax = Math.max(fMin, this.f16740h);
        this.f16734b = fMax;
        m(fMax);
        if (zS) {
            d(false);
        }
        return zS;
    }

    public T b(q qVar) {
        if (!this.f16743k.contains(qVar)) {
            this.f16743k.add(qVar);
        }
        return this;
    }

    public T c(r rVar) {
        if (h()) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!this.f16744l.contains(rVar)) {
            this.f16744l.add(rVar);
        }
        return this;
    }

    public h5.b e() {
        h5.b bVar = this.f16745m;
        return bVar != null ? bVar : h5.b.h();
    }

    float g() {
        return this.f16742j * 0.75f;
    }

    public boolean h() {
        return this.f16738f;
    }

    public T j(float f6) {
        this.f16739g = f6;
        return this;
    }

    public T k(float f6) {
        this.f16740h = f6;
        return this;
    }

    public T l(float f6) {
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f16742j = f6;
        p(f6 * 0.75f);
        return this;
    }

    void m(float f6) {
        this.f16737e.b(this.f16736d, f6);
        for (int i6 = 0; i6 < this.f16744l.size(); i6++) {
            if (this.f16744l.get(i6) != null) {
                this.f16744l.get(i6).b(this, this.f16734b, this.f16733a);
            }
        }
        i(this.f16744l);
    }

    public T n(float f6) {
        this.f16734b = f6;
        this.f16735c = true;
        return this;
    }

    public T o(float f6) {
        this.f16733a = f6;
        return this;
    }

    abstract void p(float f6);

    public void q() {
        if (!e().j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f16738f) {
            return;
        }
        r();
    }

    abstract boolean s(long j6);

    <K> e(K k6, h5.f<K> fVar) {
        this.f16733a = 0.0f;
        this.f16734b = Float.MAX_VALUE;
        this.f16735c = false;
        this.f16738f = false;
        this.f16739g = Float.MAX_VALUE;
        this.f16740h = -Float.MAX_VALUE;
        this.f16741i = 0L;
        this.f16743k = new ArrayList<>();
        this.f16744l = new ArrayList<>();
        this.f16736d = k6;
        this.f16737e = fVar;
        if (fVar != f16725s && fVar != f16726t && fVar != f16727u) {
            if (fVar == f16731y) {
                this.f16742j = 0.00390625f;
                return;
            } else if (fVar != f16723q && fVar != f16724r) {
                this.f16742j = 1.0f;
                return;
            } else {
                this.f16742j = 0.002f;
                return;
            }
        }
        this.f16742j = 0.1f;
    }
}
