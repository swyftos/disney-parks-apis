package n5;

import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.r0;
import java.util.ArrayList;
import n5.e;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class e<T extends e<T>> implements n5.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f20097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f20098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f20099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f20100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final n5.f f20101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f20102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f20103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f20104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f20105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f20106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ArrayList<q> f20107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList<r> f20108l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n5.b f20109m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final s f20084n = new g("translationX");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final s f20085o = new h("translationY");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final s f20086p = new i("translationZ");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final s f20087q = new j("scaleX");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final s f20088r = new k("scaleY");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final s f20089s = new l("rotation");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final s f20090t = new m("rotationX");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final s f20091u = new n("rotationY");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final s f20092v = new o("x");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final s f20093w = new a("y");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final s f20094x = new b("z");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final s f20095y = new c("alpha");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final s f20096z = new d("scrollX");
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
        final /* synthetic */ n5.g f20110b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, n5.g gVar) {
            super(str);
            this.f20110b = gVar;
        }

        @Override // n5.f
        public float a(Object obj) {
            return this.f20110b.a();
        }

        @Override // n5.f
        public void b(Object obj, float f6) {
            this.f20110b.b(f6);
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
        float f20112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f20113b;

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
        this.f20097a = 0.0f;
        this.f20098b = Float.MAX_VALUE;
        this.f20099c = false;
        this.f20102f = false;
        this.f20103g = Float.MAX_VALUE;
        this.f20104h = -Float.MAX_VALUE;
        this.f20105i = 0L;
        this.f20107k = new ArrayList<>();
        this.f20108l = new ArrayList<>();
        this.f20100d = null;
        this.f20101e = new f("FloatValueHolder", gVar);
        this.f20106j = 1.0f;
    }

    private void d(boolean z5) {
        this.f20102f = false;
        e().k(this);
        this.f20105i = 0L;
        this.f20099c = false;
        for (int i6 = 0; i6 < this.f20107k.size(); i6++) {
            if (this.f20107k.get(i6) != null) {
                this.f20107k.get(i6).a(this, z5, this.f20098b, this.f20097a);
            }
        }
        i(this.f20107k);
    }

    private float f() {
        return this.f20101e.a(this.f20100d);
    }

    private static <T> void i(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void r() {
        if (this.f20102f) {
            return;
        }
        this.f20102f = true;
        if (!this.f20099c) {
            this.f20098b = f();
        }
        float f6 = this.f20098b;
        if (f6 > this.f20103g || f6 < this.f20104h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        e().d(this, 0L);
    }

    @Override // n5.b.c
    public boolean a(long j6) {
        long j7 = this.f20105i;
        if (j7 == 0) {
            this.f20105i = j6;
            m(this.f20098b);
            return false;
        }
        long j8 = j6 - j7;
        this.f20105i = j6;
        float fG = e().g();
        boolean zS = s(fG == 0.0f ? 2147483647L : (long) (j8 / fG));
        float fMin = Math.min(this.f20098b, this.f20103g);
        this.f20098b = fMin;
        float fMax = Math.max(fMin, this.f20104h);
        this.f20098b = fMax;
        m(fMax);
        if (zS) {
            d(false);
        }
        return zS;
    }

    public T b(q qVar) {
        if (!this.f20107k.contains(qVar)) {
            this.f20107k.add(qVar);
        }
        return this;
    }

    public T c(r rVar) {
        if (h()) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!this.f20108l.contains(rVar)) {
            this.f20108l.add(rVar);
        }
        return this;
    }

    public n5.b e() {
        n5.b bVar = this.f20109m;
        return bVar != null ? bVar : n5.b.h();
    }

    float g() {
        return this.f20106j * 0.75f;
    }

    public boolean h() {
        return this.f20102f;
    }

    public T j(float f6) {
        this.f20103g = f6;
        return this;
    }

    public T k(float f6) {
        this.f20104h = f6;
        return this;
    }

    public T l(float f6) {
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f20106j = f6;
        p(f6 * 0.75f);
        return this;
    }

    void m(float f6) {
        this.f20101e.b(this.f20100d, f6);
        for (int i6 = 0; i6 < this.f20108l.size(); i6++) {
            if (this.f20108l.get(i6) != null) {
                this.f20108l.get(i6).b(this, this.f20098b, this.f20097a);
            }
        }
        i(this.f20108l);
    }

    public T n(float f6) {
        this.f20098b = f6;
        this.f20099c = true;
        return this;
    }

    public T o(float f6) {
        this.f20097a = f6;
        return this;
    }

    abstract void p(float f6);

    public void q() {
        if (!e().j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f20102f) {
            return;
        }
        r();
    }

    abstract boolean s(long j6);

    <K> e(K k6, n5.f<K> fVar) {
        this.f20097a = 0.0f;
        this.f20098b = Float.MAX_VALUE;
        this.f20099c = false;
        this.f20102f = false;
        this.f20103g = Float.MAX_VALUE;
        this.f20104h = -Float.MAX_VALUE;
        this.f20105i = 0L;
        this.f20107k = new ArrayList<>();
        this.f20108l = new ArrayList<>();
        this.f20100d = k6;
        this.f20101e = fVar;
        if (fVar != f20089s && fVar != f20090t && fVar != f20091u) {
            if (fVar == f20095y) {
                this.f20106j = 0.00390625f;
                return;
            } else if (fVar != f20087q && fVar != f20088r) {
                this.f20106j = 1.0f;
                return;
            } else {
                this.f20106j = 0.002f;
                return;
            }
        }
        this.f20106j = 0.1f;
    }
}
