package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p159m0.C4506a;
import p159m0.G;
import p159m0.Q;
import p159m0.f0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ViewPager extends ViewGroup {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f22162A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f22163B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f22164C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private float f22165D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f22166E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f22167F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private float f22168G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f22169H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private VelocityTracker f22170I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f22171J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f22172V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f22173W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<f> f22175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f22176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f22177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    androidx.viewpager.widget.a f22178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f22179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Parcelable f22181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ClassLoader f22182i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f22183i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Scroller f22184j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f22185j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f22186k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private EdgeEffect f22187k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private k f22188l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private EdgeEffect f22189l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22190m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f22191m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f22192n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f22193n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22194o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f22195o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22196p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f22197p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f22198q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private List<j> f22199q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f22200r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private j f22201r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22202s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private j f22203s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22204t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private List<i> f22205t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f22206u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f22207u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f22208v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private ArrayList<View> f22209v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f22210w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final Runnable f22211w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f22212x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f22213x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f22214y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f22215z;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    static final int[] f22160y0 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final Comparator<f> f22161z0 = new a();

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private static final Interpolator f22158A0 = new b();

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private static final m f22159B0 = new m();

    static class a implements Comparator<f> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(f fVar, f fVar2) {
            return fVar.f22220b - fVar2.f22220b;
        }
    }

    static class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.D();
        }
    }

    class d implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f22217a = new Rect();

        d() {
        }

        @Override // p159m0.G
        public f0 a(View view, f0 f0Var) {
            f0 f0VarW = Q.W(view, f0Var);
            if (f0VarW.n()) {
                return f0VarW;
            }
            Rect rect = this.f22217a;
            rect.left = f0VarW.i();
            rect.top = f0VarW.k();
            rect.right = f0VarW.j();
            rect.bottom = f0VarW.h();
            int childCount = ViewPager.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                f0 f0VarG = Q.g(ViewPager.this.getChildAt(i10), f0VarW);
                rect.left = Math.min(f0VarG.i(), rect.left);
                rect.top = Math.min(f0VarG.k(), rect.top);
                rect.right = Math.min(f0VarG.j(), rect.right);
                rect.bottom = Math.min(f0VarG.h(), rect.bottom);
            }
            return f0VarW.p(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface e {
    }

    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f22219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f22220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f22221c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f22222d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f22223e;

        f() {
        }
    }

    class h extends C4506a {
        h() {
        }

        private boolean n() {
            androidx.viewpager.widget.a aVar = ViewPager.this.f22178e;
            return aVar != null && aVar.d() > 1;
        }

        @Override // p159m0.C4506a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            androidx.viewpager.widget.a aVar;
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(n());
            if (accessibilityEvent.getEventType() != 4096 || (aVar = ViewPager.this.f22178e) == null) {
                return;
            }
            accessibilityEvent.setItemCount(aVar.d());
            accessibilityEvent.setFromIndex(ViewPager.this.f22179f);
            accessibilityEvent.setToIndex(ViewPager.this.f22179f);
        }

        @Override // p159m0.C4506a
        public void g(View view, p172n0.h hVar) {
            super.g(view, hVar);
            hVar.d0(ViewPager.class.getName());
            hVar.x0(n());
            if (ViewPager.this.canScrollHorizontally(1)) {
                hVar.a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                hVar.a(8192);
            }
        }

        @Override // p159m0.C4506a
        public boolean j(View view, int i10, Bundle bundle) {
            if (super.j(view, i10, bundle)) {
                return true;
            }
            if (i10 == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f22179f + 1);
                return true;
            }
            if (i10 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.f22179f - 1);
            return true;
        }
    }

    public interface i {
        void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2);
    }

    public interface j {
        void a(int i10, float f10, int i11);

        void e(int i10);

        void f(int i10);
    }

    private class k extends DataSetObserver {
        k() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.h();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.h();
        }
    }

    public static class l extends p236s0.a {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f22232c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Parcelable f22233d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ClassLoader f22234e;

        static class a implements Parcelable.ClassLoaderCreator<l> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public l createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new l(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public l[] newArray(int i10) {
                return new l[i10];
            }
        }

        public l(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f22232c + "}";
        }

        @Override // p236s0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f22232c);
            parcel.writeParcelable(this.f22233d, i10);
        }

        l(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f22232c = parcel.readInt();
            this.f22233d = parcel.readParcelable(classLoader);
            this.f22234e = classLoader;
        }
    }

    static class m implements Comparator<View> {
        m() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            g gVar = (g) view.getLayoutParams();
            g gVar2 = (g) view2.getLayoutParams();
            boolean z10 = gVar.f22224a;
            if (z10 != gVar2.f22224a) {
                return z10 ? 1 : -1;
            }
            return gVar.f22228e - gVar2.f22228e;
        }
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22175b = new ArrayList<>();
        this.f22176c = new f();
        this.f22177d = new Rect();
        this.f22180g = -1;
        this.f22181h = null;
        this.f22182i = null;
        this.f22198q = -3.4028235E38f;
        this.f22200r = Float.MAX_VALUE;
        this.f22212x = 1;
        this.f22169H = -1;
        this.f22191m0 = true;
        this.f22193n0 = false;
        this.f22211w0 = new c();
        this.f22213x0 = 0;
        u();
    }

    private boolean B(int i10) {
        if (this.f22175b.size() == 0) {
            if (this.f22191m0) {
                return false;
            }
            this.f22195o0 = false;
            x(0, 0.0f, 0);
            if (this.f22195o0) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        f fVarS = s();
        int clientWidth = getClientWidth();
        int i11 = this.f22190m;
        int i12 = clientWidth + i11;
        float f10 = clientWidth;
        int i13 = fVarS.f22220b;
        float f11 = ((i10 / f10) - fVarS.f22223e) / (fVarS.f22222d + (i11 / f10));
        this.f22195o0 = false;
        x(i13, f11, (int) (i12 * f11));
        if (this.f22195o0) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean C(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.f22165D - f10;
        this.f22165D = f10;
        float scrollX = getScrollX() + f11;
        float clientWidth = getClientWidth();
        float f12 = this.f22198q * clientWidth;
        float f13 = this.f22200r * clientWidth;
        boolean z12 = false;
        f fVar = this.f22175b.get(0);
        ArrayList<f> arrayList = this.f22175b;
        f fVar2 = arrayList.get(arrayList.size() - 1);
        if (fVar.f22220b != 0) {
            f12 = fVar.f22223e * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (fVar2.f22220b != this.f22178e.d() - 1) {
            f13 = fVar2.f22223e * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.f22187k0.onPull(Math.abs(f12 - scrollX) / clientWidth);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.f22189l0.onPull(Math.abs(scrollX - f13) / clientWidth);
                z12 = true;
            }
            scrollX = f13;
        }
        int i10 = (int) scrollX;
        this.f22165D += scrollX - i10;
        scrollTo(i10, getScrollY());
        B(i10);
        return z12;
    }

    private void F(int i10, int i11, int i12, int i13) {
        if (i11 > 0 && !this.f22175b.isEmpty()) {
            if (!this.f22184j.isFinished()) {
                this.f22184j.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)) * (((i10 - getPaddingLeft()) - getPaddingRight()) + i12)), getScrollY());
                return;
            }
        }
        f fVarT = t(this.f22179f);
        int iMin = (int) ((fVarT != null ? Math.min(fVarT.f22223e, this.f22200r) : 0.0f) * ((i10 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            g(false);
            scrollTo(iMin, getScrollY());
        }
    }

    private void G() {
        int i10 = 0;
        while (i10 < getChildCount()) {
            if (!((g) getChildAt(i10).getLayoutParams()).f22224a) {
                removeViewAt(i10);
                i10--;
            }
            i10++;
        }
    }

    private void J(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    private boolean K() {
        this.f22169H = -1;
        n();
        this.f22187k0.onRelease();
        this.f22189l0.onRelease();
        return this.f22187k0.isFinished() || this.f22189l0.isFinished();
    }

    private void L(int i10, boolean z10, int i11, boolean z11) {
        f fVarT = t(i10);
        int clientWidth = fVarT != null ? (int) (getClientWidth() * Math.max(this.f22198q, Math.min(fVarT.f22223e, this.f22200r))) : 0;
        if (z10) {
            P(clientWidth, 0, i11);
            if (z11) {
                k(i10);
                return;
            }
            return;
        }
        if (z11) {
            k(i10);
        }
        g(false);
        scrollTo(clientWidth, 0);
        B(clientWidth);
    }

    private void Q() {
        if (this.f22207u0 != 0) {
            ArrayList<View> arrayList = this.f22209v0;
            if (arrayList == null) {
                this.f22209v0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.f22209v0.add(getChildAt(i10));
            }
            Collections.sort(this.f22209v0, f22159B0);
        }
    }

    private void e(f fVar, int i10, f fVar2) {
        int i11;
        int i12;
        f fVar3;
        f fVar4;
        int iD = this.f22178e.d();
        int clientWidth = getClientWidth();
        float f10 = clientWidth > 0 ? this.f22190m / clientWidth : 0.0f;
        if (fVar2 != null) {
            int i13 = fVar2.f22220b;
            int i14 = fVar.f22220b;
            if (i13 < i14) {
                float fG = fVar2.f22223e + fVar2.f22222d + f10;
                int i15 = i13 + 1;
                int i16 = 0;
                while (i15 <= fVar.f22220b && i16 < this.f22175b.size()) {
                    f fVar5 = this.f22175b.get(i16);
                    while (true) {
                        fVar4 = fVar5;
                        if (i15 <= fVar4.f22220b || i16 >= this.f22175b.size() - 1) {
                            break;
                        }
                        i16++;
                        fVar5 = this.f22175b.get(i16);
                    }
                    while (i15 < fVar4.f22220b) {
                        fG += this.f22178e.g(i15) + f10;
                        i15++;
                    }
                    fVar4.f22223e = fG;
                    fG += fVar4.f22222d + f10;
                    i15++;
                }
            } else if (i13 > i14) {
                int size = this.f22175b.size() - 1;
                float fG2 = fVar2.f22223e;
                while (true) {
                    i13--;
                    if (i13 < fVar.f22220b || size < 0) {
                        break;
                    }
                    f fVar6 = this.f22175b.get(size);
                    while (true) {
                        fVar3 = fVar6;
                        if (i13 >= fVar3.f22220b || size <= 0) {
                            break;
                        }
                        size--;
                        fVar6 = this.f22175b.get(size);
                    }
                    while (i13 > fVar3.f22220b) {
                        fG2 -= this.f22178e.g(i13) + f10;
                        i13--;
                    }
                    fG2 -= fVar3.f22222d + f10;
                    fVar3.f22223e = fG2;
                }
            }
        }
        int size2 = this.f22175b.size();
        float fG3 = fVar.f22223e;
        int i17 = fVar.f22220b;
        int i18 = i17 - 1;
        this.f22198q = i17 == 0 ? fG3 : -3.4028235E38f;
        int i19 = iD - 1;
        this.f22200r = i17 == i19 ? (fVar.f22222d + fG3) - 1.0f : Float.MAX_VALUE;
        int i20 = i10 - 1;
        while (i20 >= 0) {
            f fVar7 = this.f22175b.get(i20);
            while (true) {
                i12 = fVar7.f22220b;
                if (i18 <= i12) {
                    break;
                }
                fG3 -= this.f22178e.g(i18) + f10;
                i18--;
            }
            fG3 -= fVar7.f22222d + f10;
            fVar7.f22223e = fG3;
            if (i12 == 0) {
                this.f22198q = fG3;
            }
            i20--;
            i18--;
        }
        float fG4 = fVar.f22223e + fVar.f22222d + f10;
        int i21 = fVar.f22220b + 1;
        int i22 = i10 + 1;
        while (i22 < size2) {
            f fVar8 = this.f22175b.get(i22);
            while (true) {
                i11 = fVar8.f22220b;
                if (i21 >= i11) {
                    break;
                }
                fG4 += this.f22178e.g(i21) + f10;
                i21++;
            }
            if (i11 == i19) {
                this.f22200r = (fVar8.f22222d + fG4) - 1.0f;
            }
            fVar8.f22223e = fG4;
            fG4 += fVar8.f22222d + f10;
            i22++;
            i21++;
        }
        this.f22193n0 = false;
    }

    private void g(boolean z10) {
        boolean z11 = this.f22213x0 == 2;
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.f22184j.isFinished()) {
                this.f22184j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f22184j.getCurrX();
                int currY = this.f22184j.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        B(currX);
                    }
                }
            }
        }
        this.f22210w = false;
        for (int i10 = 0; i10 < this.f22175b.size(); i10++) {
            f fVar = this.f22175b.get(i10);
            if (fVar.f22221c) {
                fVar.f22221c = false;
                z11 = true;
            }
        }
        if (z11) {
            if (z10) {
                Q.c0(this, this.f22211w0);
            } else {
                this.f22211w0.run();
            }
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private int i(int i10, float f10, int i11, int i12) {
        if (Math.abs(i12) <= this.f22173W || Math.abs(i11) <= this.f22171J) {
            i10 += (int) (f10 + (i10 >= this.f22179f ? 0.4f : 0.6f));
        } else if (i11 <= 0) {
            i10++;
        }
        if (this.f22175b.size() <= 0) {
            return i10;
        }
        f fVar = this.f22175b.get(0);
        ArrayList<f> arrayList = this.f22175b;
        return Math.max(fVar.f22220b, Math.min(i10, arrayList.get(arrayList.size() - 1).f22220b));
    }

    private void j(int i10, float f10, int i11) {
        j jVar = this.f22201r0;
        if (jVar != null) {
            jVar.a(i10, f10, i11);
        }
        List<j> list = this.f22199q0;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                j jVar2 = this.f22199q0.get(i12);
                if (jVar2 != null) {
                    jVar2.a(i10, f10, i11);
                }
            }
        }
        j jVar3 = this.f22203s0;
        if (jVar3 != null) {
            jVar3.a(i10, f10, i11);
        }
    }

    private void k(int i10) {
        j jVar = this.f22201r0;
        if (jVar != null) {
            jVar.f(i10);
        }
        List<j> list = this.f22199q0;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                j jVar2 = this.f22199q0.get(i11);
                if (jVar2 != null) {
                    jVar2.f(i10);
                }
            }
        }
        j jVar3 = this.f22203s0;
        if (jVar3 != null) {
            jVar3.f(i10);
        }
    }

    private void l(int i10) {
        j jVar = this.f22201r0;
        if (jVar != null) {
            jVar.e(i10);
        }
        List<j> list = this.f22199q0;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                j jVar2 = this.f22199q0.get(i11);
                if (jVar2 != null) {
                    jVar2.e(i10);
                }
            }
        }
        j jVar3 = this.f22203s0;
        if (jVar3 != null) {
            jVar3.e(i10);
        }
    }

    private void n() {
        this.f22214y = false;
        this.f22215z = false;
        VelocityTracker velocityTracker = this.f22170I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f22170I = null;
        }
    }

    private Rect p(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private f s() {
        int i10;
        int clientWidth = getClientWidth();
        float f10 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f11 = clientWidth > 0 ? this.f22190m / clientWidth : 0.0f;
        int i11 = 0;
        boolean z10 = true;
        f fVar = null;
        int i12 = -1;
        float f12 = 0.0f;
        while (i11 < this.f22175b.size()) {
            f fVar2 = this.f22175b.get(i11);
            if (!z10 && fVar2.f22220b != (i10 = i12 + 1)) {
                fVar2 = this.f22176c;
                fVar2.f22223e = f10 + f12 + f11;
                fVar2.f22220b = i10;
                fVar2.f22222d = this.f22178e.g(i10);
                i11--;
            }
            f fVar3 = fVar2;
            f10 = fVar3.f22223e;
            float f13 = fVar3.f22222d + f10 + f11;
            if (!z10 && scrollX < f10) {
                break;
            }
            if (scrollX < f13 || i11 == this.f22175b.size() - 1) {
                return fVar3;
            }
            int i13 = fVar3.f22220b;
            float f14 = fVar3.f22222d;
            i11++;
            i12 = i13;
            f12 = f14;
            fVar = fVar3;
            z10 = false;
        }
        return fVar;
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.f22208v != z10) {
            this.f22208v = z10;
        }
    }

    private static boolean v(View view) {
        return view.getClass().getAnnotation(e.class) != null;
    }

    private boolean w(float f10, float f11) {
        if (f10 >= this.f22163B || f11 <= 0.0f) {
            return f10 > ((float) (getWidth() - this.f22163B)) && f11 < 0.0f;
        }
        return true;
    }

    private void y(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f22169H) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f22165D = motionEvent.getX(i10);
            this.f22169H = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f22170I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    boolean A() {
        androidx.viewpager.widget.a aVar = this.f22178e;
        if (aVar == null || this.f22179f >= aVar.d() - 1) {
            return false;
        }
        M(this.f22179f + 1, true);
        return true;
    }

    void D() {
        E(this.f22179f);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[PHI: r7 r10 r15
  0x00cc: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    void E(int i10) {
        f fVarT;
        String hexString;
        f fVarA;
        f fVarR;
        f fVar;
        int i11 = this.f22179f;
        if (i11 != i10) {
            fVarT = t(i11);
            this.f22179f = i10;
        } else {
            fVarT = null;
        }
        if (this.f22178e == null) {
            Q();
            return;
        }
        if (this.f22210w) {
            Q();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.f22178e.r(this);
        int i12 = this.f22212x;
        int iMax = Math.max(0, this.f22179f - i12);
        int iD = this.f22178e.d();
        int iMin = Math.min(iD - 1, this.f22179f + i12);
        if (iD != this.f22174a) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f22174a + ", found: " + iD + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f22178e.getClass());
        }
        int i13 = 0;
        while (true) {
            if (i13 < this.f22175b.size()) {
                fVarA = this.f22175b.get(i13);
                int i14 = fVarA.f22220b;
                int i15 = this.f22179f;
                if (i14 >= i15) {
                    if (i14 != i15) {
                        break;
                    } else {
                        break;
                    }
                }
                i13++;
            }
            fVarA = null;
            break;
        }
        if (fVarA == null && iD > 0) {
            fVarA = a(this.f22179f, i13);
        }
        if (fVarA != null) {
            int i16 = i13 - 1;
            f fVar2 = i16 >= 0 ? this.f22175b.get(i16) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - fVarA.f22222d) + (getPaddingLeft() / clientWidth);
            float f10 = 0.0f;
            for (int i17 = this.f22179f - 1; i17 >= 0; i17--) {
                if (f10 < paddingLeft || i17 >= iMax) {
                    if (fVar2 == null || i17 != fVar2.f22220b) {
                        f10 += a(i17, i16 + 1).f22222d;
                        i13++;
                        if (i16 >= 0) {
                            fVar = this.f22175b.get(i16);
                        } else {
                            fVar = null;
                        }
                    } else {
                        f10 += fVar2.f22222d;
                        i16--;
                        if (i16 >= 0) {
                            fVar = this.f22175b.get(i16);
                        } else {
                            fVar = null;
                        }
                    }
                    fVar2 = fVar;
                } else {
                    if (fVar2 == null) {
                        break;
                    }
                    if (i17 == fVar2.f22220b && !fVar2.f22221c) {
                        this.f22175b.remove(i16);
                        this.f22178e.a(this, i17, fVar2.f22219a);
                        i16--;
                        i13--;
                        if (i16 >= 0) {
                            fVar = this.f22175b.get(i16);
                        } else {
                            fVar = null;
                        }
                        fVar2 = fVar;
                    }
                }
            }
            float f11 = fVarA.f22222d;
            int i18 = i13 + 1;
            if (f11 < 2.0f) {
                f fVar3 = i18 < this.f22175b.size() ? this.f22175b.get(i18) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i19 = this.f22179f;
                while (true) {
                    i19++;
                    if (i19 >= iD) {
                        break;
                    }
                    if (f11 >= paddingRight && i19 > iMin) {
                        if (fVar3 == null) {
                            break;
                        }
                        if (i19 == fVar3.f22220b && !fVar3.f22221c) {
                            this.f22175b.remove(i18);
                            this.f22178e.a(this, i19, fVar3.f22219a);
                            if (i18 < this.f22175b.size()) {
                                fVar3 = this.f22175b.get(i18);
                            }
                        }
                    } else if (fVar3 == null || i19 != fVar3.f22220b) {
                        f fVarA2 = a(i19, i18);
                        i18++;
                        f11 += fVarA2.f22222d;
                        fVar3 = i18 < this.f22175b.size() ? this.f22175b.get(i18) : null;
                    } else {
                        f11 += fVar3.f22222d;
                        i18++;
                        if (i18 < this.f22175b.size()) {
                            fVar3 = this.f22175b.get(i18);
                        }
                    }
                }
            }
            e(fVarA, i13, fVarT);
            this.f22178e.o(this, this.f22179f, fVarA.f22219a);
        }
        this.f22178e.c(this);
        int childCount = getChildCount();
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            g gVar = (g) childAt.getLayoutParams();
            gVar.f22229f = i20;
            if (!gVar.f22224a && gVar.f22226c == 0.0f && (fVarR = r(childAt)) != null) {
                gVar.f22226c = fVarR.f22222d;
                gVar.f22228e = fVarR.f22220b;
            }
        }
        Q();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            f fVarQ = viewFindFocus != null ? q(viewFindFocus) : null;
            if (fVarQ == null || fVarQ.f22220b != this.f22179f) {
                for (int i21 = 0; i21 < getChildCount(); i21++) {
                    View childAt2 = getChildAt(i21);
                    f fVarR2 = r(childAt2);
                    if (fVarR2 != null && fVarR2.f22220b == this.f22179f && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void H(i iVar) {
        List<i> list = this.f22205t0;
        if (list != null) {
            list.remove(iVar);
        }
    }

    public void I(j jVar) {
        List<j> list = this.f22199q0;
        if (list != null) {
            list.remove(jVar);
        }
    }

    public void M(int i10, boolean z10) {
        this.f22210w = false;
        N(i10, z10, false);
    }

    void N(int i10, boolean z10, boolean z11) {
        O(i10, z10, z11, 0);
    }

    void O(int i10, boolean z10, boolean z11, int i11) {
        androidx.viewpager.widget.a aVar = this.f22178e;
        if (aVar == null || aVar.d() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z11 && this.f22179f == i10 && this.f22175b.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        } else if (i10 >= this.f22178e.d()) {
            i10 = this.f22178e.d() - 1;
        }
        int i12 = this.f22212x;
        int i13 = this.f22179f;
        if (i10 > i13 + i12 || i10 < i13 - i12) {
            for (int i14 = 0; i14 < this.f22175b.size(); i14++) {
                this.f22175b.get(i14).f22221c = true;
            }
        }
        boolean z12 = this.f22179f != i10;
        if (!this.f22191m0) {
            E(i10);
            L(i10, z10, i11, z12);
        } else {
            this.f22179f = i10;
            if (z12) {
                k(i10);
            }
            requestLayout();
        }
    }

    void P(int i10, int i11, int i12) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f22184j;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.f22186k ? this.f22184j.getCurrX() : this.f22184j.getStartX();
            this.f22184j.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i13 = scrollX;
        int scrollY = getScrollY();
        int i14 = i10 - i13;
        int i15 = i11 - scrollY;
        if (i14 == 0 && i15 == 0) {
            g(false);
            D();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i16 = clientWidth / 2;
        float f10 = clientWidth;
        float f11 = i16;
        float fM = f11 + (m(Math.min(1.0f, (Math.abs(i14) * 1.0f) / f10)) * f11);
        int iAbs2 = Math.abs(i12);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fM / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i14) / ((f10 * this.f22178e.g(this.f22179f)) + this.f22190m)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.f22186k = false;
        this.f22184j.startScroll(i13, scrollY, i14, i15, iMin);
        Q.b0(this);
    }

    f a(int i10, int i11) {
        f fVar = new f();
        fVar.f22220b = i10;
        fVar.f22219a = this.f22178e.h(this, i10);
        fVar.f22222d = this.f22178e.g(i10);
        if (i11 < 0 || i11 >= this.f22175b.size()) {
            this.f22175b.add(fVar);
            return fVar;
        }
        this.f22175b.add(i11, fVar);
        return fVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        f fVarR;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0 && (fVarR = r(childAt)) != null && fVarR.f22220b == this.f22179f) {
                    childAt.addFocusables(arrayList, i10, i11);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i11 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        f fVarR;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (fVarR = r(childAt)) != null && fVarR.f22220b == this.f22179f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        g gVar = (g) layoutParams;
        boolean zV = gVar.f22224a | v(view);
        gVar.f22224a = zV;
        if (!this.f22206u) {
            super.addView(view, i10, layoutParams);
        } else {
            if (zV) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            gVar.f22227d = true;
            addViewInLayout(view, i10, layoutParams);
        }
    }

    public void b(i iVar) {
        if (this.f22205t0 == null) {
            this.f22205t0 = new ArrayList();
        }
        this.f22205t0.add(iVar);
    }

    public void c(j jVar) {
        if (this.f22199q0 == null) {
            this.f22199q0 = new ArrayList();
        }
        this.f22199q0.add(jVar);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        if (this.f22178e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i10 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.f22198q));
        }
        return i10 > 0 && scrollX < ((int) (((float) clientWidth) * this.f22200r));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f22186k = true;
        if (this.f22184j.isFinished() || !this.f22184j.computeScrollOffset()) {
            g(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f22184j.getCurrX();
        int currY = this.f22184j.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!B(currX)) {
                this.f22184j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        Q.b0(this);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    public boolean d(int i10) {
        boolean z10;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb2.append(" => ");
                        sb2.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb2.toString());
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i10);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i10 == 17 || i10 == 1) {
                z10 = z();
            } else if (i10 == 66 || i10 == 2) {
                z10 = A();
            } else {
                z10 = false;
            }
        } else if (i10 == 17) {
            z10 = (viewFindFocus == null || p(this.f22177d, viewFindNextFocus).left < p(this.f22177d, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : z();
        } else if (i10 == 66) {
            z10 = (viewFindFocus == null || p(this.f22177d, viewFindNextFocus).left > p(this.f22177d, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : A();
        } else {
            z10 = false;
        }
        if (z10) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i10));
        }
        return z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || o(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        f fVarR;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (fVarR = r(childAt)) != null && fVarR.f22220b == this.f22179f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        androidx.viewpager.widget.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f22178e) != null && aVar.d() > 1)) {
            if (!this.f22187k0.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f22198q * width);
                this.f22187k0.setSize(height, width);
                zDraw = this.f22187k0.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f22189l0.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f22200r + 1.0f)) * width2);
                this.f22189l0.setSize(height2, width2);
                zDraw |= this.f22189l0.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f22187k0.finish();
            this.f22189l0.finish();
        }
        if (zDraw) {
            Q.b0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f22192n;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    protected boolean f(View view, boolean z10, int i10, int i11, int i12) {
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom() && f(childAt, true, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z10 && view.canScrollHorizontally(-i10);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public androidx.viewpager.widget.a getAdapter() {
        return this.f22178e;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        if (this.f22207u0 == 2) {
            i11 = (i10 - 1) - i11;
        }
        return ((g) this.f22209v0.get(i11).getLayoutParams()).f22229f;
    }

    public int getCurrentItem() {
        return this.f22179f;
    }

    public int getOffscreenPageLimit() {
        return this.f22212x;
    }

    public int getPageMargin() {
        return this.f22190m;
    }

    void h() {
        int iD = this.f22178e.d();
        this.f22174a = iD;
        boolean z10 = this.f22175b.size() < (this.f22212x * 2) + 1 && this.f22175b.size() < iD;
        int iMax = this.f22179f;
        int i10 = 0;
        boolean z11 = false;
        while (i10 < this.f22175b.size()) {
            f fVar = this.f22175b.get(i10);
            int iE = this.f22178e.e(fVar.f22219a);
            if (iE != -1) {
                if (iE == -2) {
                    this.f22175b.remove(i10);
                    i10--;
                    if (!z11) {
                        this.f22178e.r(this);
                        z11 = true;
                    }
                    this.f22178e.a(this, fVar.f22220b, fVar.f22219a);
                    int i11 = this.f22179f;
                    if (i11 == fVar.f22220b) {
                        iMax = Math.max(0, Math.min(i11, iD - 1));
                    }
                } else {
                    int i12 = fVar.f22220b;
                    if (i12 != iE) {
                        if (i12 == this.f22179f) {
                            iMax = iE;
                        }
                        fVar.f22220b = iE;
                    }
                }
                z10 = true;
            }
            i10++;
        }
        if (z11) {
            this.f22178e.c(this);
        }
        Collections.sort(this.f22175b, f22161z0);
        if (z10) {
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                g gVar = (g) getChildAt(i13).getLayoutParams();
                if (!gVar.f22224a) {
                    gVar.f22226c = 0.0f;
                }
            }
            N(iMax, false, true);
            requestLayout();
        }
    }

    float m(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    public boolean o(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 21) {
            return keyEvent.hasModifiers(2) ? z() : d(17);
        }
        if (keyCode == 22) {
            return keyEvent.hasModifiers(2) ? A() : d(66);
        }
        if (keyCode != 61) {
            return false;
        }
        if (keyEvent.hasNoModifiers()) {
            return d(2);
        }
        if (keyEvent.hasModifiers(1)) {
            return d(1);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f22191m0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f22211w0);
        Scroller scroller = this.f22184j;
        if (scroller != null && !scroller.isFinished()) {
            this.f22184j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i10;
        float f10;
        super.onDraw(canvas);
        if (this.f22190m <= 0 || this.f22192n == null || this.f22175b.size() <= 0 || this.f22178e == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f11 = width;
        float f12 = this.f22190m / f11;
        int i11 = 0;
        f fVar = this.f22175b.get(0);
        float f13 = fVar.f22223e;
        int size = this.f22175b.size();
        int i12 = fVar.f22220b;
        int i13 = this.f22175b.get(size - 1).f22220b;
        while (i12 < i13) {
            while (true) {
                i10 = fVar.f22220b;
                if (i12 <= i10 || i11 >= size) {
                    break;
                }
                i11++;
                fVar = this.f22175b.get(i11);
            }
            if (i12 == i10) {
                float f14 = fVar.f22223e;
                float f15 = fVar.f22222d;
                f10 = (f14 + f15) * f11;
                f13 = f14 + f15 + f12;
            } else {
                float fG = this.f22178e.g(i12);
                f10 = (f13 + fG) * f11;
                f13 += fG + f12;
            }
            if (this.f22190m + f10 > scrollX) {
                this.f22192n.setBounds(Math.round(f10), this.f22194o, Math.round(this.f22190m + f10), this.f22196p);
                this.f22192n.draw(canvas);
            }
            if (f10 > scrollX + width) {
                return;
            }
            i12++;
            scrollX = scrollX;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            K();
            return false;
        }
        if (action != 0) {
            if (this.f22214y) {
                return true;
            }
            if (this.f22215z) {
                return false;
            }
        }
        if (action == 0) {
            float x10 = motionEvent.getX();
            this.f22167F = x10;
            this.f22165D = x10;
            float y10 = motionEvent.getY();
            this.f22168G = y10;
            this.f22166E = y10;
            this.f22169H = motionEvent.getPointerId(0);
            this.f22215z = false;
            this.f22186k = true;
            this.f22184j.computeScrollOffset();
            if (this.f22213x0 != 2 || Math.abs(this.f22184j.getFinalX() - this.f22184j.getCurrX()) <= this.f22183i0) {
                g(false);
                this.f22214y = false;
            } else {
                this.f22184j.abortAnimation();
                this.f22210w = false;
                D();
                this.f22214y = true;
                J(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i10 = this.f22169H;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                float x11 = motionEvent.getX(iFindPointerIndex);
                float f10 = x11 - this.f22165D;
                float fAbs = Math.abs(f10);
                float y11 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y11 - this.f22168G);
                if (f10 != 0.0f && !w(this.f22165D, f10) && f(this, false, (int) f10, (int) x11, (int) y11)) {
                    this.f22165D = x11;
                    this.f22166E = y11;
                    this.f22215z = true;
                    return false;
                }
                int i11 = this.f22164C;
                if (fAbs > i11 && fAbs * 0.5f > fAbs2) {
                    this.f22214y = true;
                    J(true);
                    setScrollState(1);
                    float f11 = this.f22167F;
                    float f12 = this.f22164C;
                    this.f22165D = f10 > 0.0f ? f11 + f12 : f11 - f12;
                    this.f22166E = y11;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i11) {
                    this.f22215z = true;
                }
                if (this.f22214y && C(x11)) {
                    Q.b0(this);
                }
            }
        } else if (action == 6) {
            y(motionEvent);
        }
        if (this.f22170I == null) {
            this.f22170I = VelocityTracker.obtain();
        }
        this.f22170I.addMovement(motionEvent);
        return this.f22214y;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        f fVarR;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f22224a) {
                    int i18 = gVar.f22225b;
                    int i19 = i18 & 7;
                    int i20 = i18 & 112;
                    if (i19 != 1) {
                        if (i19 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i19 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i14 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i20 != 16) {
                            if (i20 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i20 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i15 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i21 = paddingLeft + scrollX;
                            childAt.layout(i21, paddingTop, childAt.getMeasuredWidth() + i21, paddingTop + childAt.getMeasuredHeight());
                            i16++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i15 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i22 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i22;
                        int i23 = paddingLeft + scrollX;
                        childAt.layout(i23, paddingTop, childAt.getMeasuredWidth() + i23, paddingTop + childAt.getMeasuredHeight());
                        i16++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i14 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i24 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i24;
                    if (i20 != 16) {
                        if (i20 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i20 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i15 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i25 = paddingLeft + scrollX;
                        childAt.layout(i25, paddingTop, childAt.getMeasuredWidth() + i25, paddingTop + childAt.getMeasuredHeight());
                        i16++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i15 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i26 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i26;
                    int i27 = paddingLeft + scrollX;
                    childAt.layout(i27, paddingTop, childAt.getMeasuredWidth() + i27, paddingTop + childAt.getMeasuredHeight());
                    i16++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i28 = (i14 - paddingLeft) - paddingRight;
        for (int i29 = 0; i29 < childCount; i29++) {
            View childAt2 = getChildAt(i29);
            if (childAt2.getVisibility() != 8) {
                g gVar2 = (g) childAt2.getLayoutParams();
                if (!gVar2.f22224a && (fVarR = r(childAt2)) != null) {
                    float f10 = i28;
                    int i30 = ((int) (fVarR.f22223e * f10)) + paddingLeft;
                    if (gVar2.f22227d) {
                        gVar2.f22227d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f10 * gVar2.f22226c), 1073741824), View.MeasureSpec.makeMeasureSpec((i15 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i30, paddingTop, childAt2.getMeasuredWidth() + i30, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f22194o = paddingTop;
        this.f22196p = i15 - paddingBottom;
        this.f22197p0 = i16;
        if (this.f22191m0) {
            z11 = false;
            L(this.f22179f, false, 0, false);
        } else {
            z11 = false;
        }
        this.f22191m0 = z11;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        g gVar;
        g gVar2;
        int i12;
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int measuredWidth = getMeasuredWidth();
        this.f22163B = Math.min(measuredWidth / 10, this.f22162A);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            boolean z10 = true;
            int i14 = 1073741824;
            if (i13 >= childCount) {
                break;
            }
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && (gVar2 = (g) childAt.getLayoutParams()) != null && gVar2.f22224a) {
                int i15 = gVar2.f22225b;
                int i16 = i15 & 7;
                int i17 = i15 & 112;
                boolean z11 = i17 == 48 || i17 == 80;
                if (i16 != 3 && i16 != 5) {
                    z10 = false;
                }
                int i18 = Integer.MIN_VALUE;
                if (z11) {
                    i12 = Integer.MIN_VALUE;
                    i18 = 1073741824;
                } else {
                    i12 = z10 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i19 = ((ViewGroup.LayoutParams) gVar2).width;
                if (i19 != -2) {
                    if (i19 == -1) {
                        i19 = paddingLeft;
                    }
                    i18 = 1073741824;
                } else {
                    i19 = paddingLeft;
                }
                int i20 = ((ViewGroup.LayoutParams) gVar2).height;
                if (i20 == -2) {
                    i20 = measuredHeight;
                    i14 = i12;
                } else if (i20 == -1) {
                    i20 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i19, i18), View.MeasureSpec.makeMeasureSpec(i20, i14));
                if (z11) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z10) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i13++;
        }
        this.f22202s = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f22204t = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f22206u = true;
        D();
        this.f22206u = false;
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8 && ((gVar = (g) childAt2.getLayoutParams()) == null || !gVar.f22224a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * gVar.f22226c), 1073741824), this.f22204t);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        int i13;
        f fVarR;
        int childCount = getChildCount();
        if ((i10 & 2) != 0) {
            i12 = childCount;
            i11 = 0;
            i13 = 1;
        } else {
            i11 = childCount - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (fVarR = r(childAt)) != null && fVarR.f22220b == this.f22179f && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i11 += i13;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l lVar = (l) parcelable;
        super.onRestoreInstanceState(lVar.a());
        androidx.viewpager.widget.a aVar = this.f22178e;
        if (aVar != null) {
            aVar.l(lVar.f22233d, lVar.f22234e);
            N(lVar.f22232c, false, true);
        } else {
            this.f22180g = lVar.f22232c;
            this.f22181h = lVar.f22233d;
            this.f22182i = lVar.f22234e;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        l lVar = new l(super.onSaveInstanceState());
        lVar.f22232c = this.f22179f;
        androidx.viewpager.widget.a aVar = this.f22178e;
        if (aVar != null) {
            lVar.f22233d = aVar.m();
        }
        return lVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.f22190m;
            F(i10, i12, i14, i14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.viewpager.widget.a aVar;
        if (this.f22185j0) {
            return true;
        }
        boolean zK = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f22178e) == null || aVar.d() == 0) {
            return false;
        }
        if (this.f22170I == null) {
            this.f22170I = VelocityTracker.obtain();
        }
        this.f22170I.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f22184j.abortAnimation();
            this.f22210w = false;
            D();
            float x10 = motionEvent.getX();
            this.f22167F = x10;
            this.f22165D = x10;
            float y10 = motionEvent.getY();
            this.f22168G = y10;
            this.f22166E = y10;
            this.f22169H = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.f22165D = motionEvent.getX(actionIndex);
                        this.f22169H = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        y(motionEvent);
                        this.f22165D = motionEvent.getX(motionEvent.findPointerIndex(this.f22169H));
                    }
                } else if (this.f22214y) {
                    L(this.f22179f, true, 0, false);
                    zK = K();
                }
            } else if (!this.f22214y) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f22169H);
                if (iFindPointerIndex == -1) {
                    zK = K();
                } else {
                    float x11 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x11 - this.f22165D);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y11 - this.f22166E);
                    if (fAbs > this.f22164C && fAbs > fAbs2) {
                        this.f22214y = true;
                        J(true);
                        float f10 = this.f22167F;
                        this.f22165D = x11 - f10 > 0.0f ? f10 + this.f22164C : f10 - this.f22164C;
                        this.f22166E = y11;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.f22214y) {
                        zK = C(motionEvent.getX(motionEvent.findPointerIndex(this.f22169H)));
                    }
                }
            } else if (this.f22214y) {
                zK = C(motionEvent.getX(motionEvent.findPointerIndex(this.f22169H)));
            }
        } else if (this.f22214y) {
            VelocityTracker velocityTracker = this.f22170I;
            velocityTracker.computeCurrentVelocity(1000, this.f22172V);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f22169H);
            this.f22210w = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            f fVarS = s();
            float f11 = clientWidth;
            O(i(fVarS.f22220b, ((scrollX / f11) - fVarS.f22223e) / (fVarS.f22222d + (this.f22190m / f11)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f22169H)) - this.f22167F)), true, true, xVelocity);
            zK = K();
        }
        if (zK) {
            Q.b0(this);
        }
        return true;
    }

    f q(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return r(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    f r(View view) {
        for (int i10 = 0; i10 < this.f22175b.size(); i10++) {
            f fVar = this.f22175b.get(i10);
            if (this.f22178e.i(view, fVar.f22219a)) {
                return fVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f22206u) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(androidx.viewpager.widget.a aVar) {
        androidx.viewpager.widget.a aVar2 = this.f22178e;
        if (aVar2 != null) {
            aVar2.p(null);
            this.f22178e.r(this);
            for (int i10 = 0; i10 < this.f22175b.size(); i10++) {
                f fVar = this.f22175b.get(i10);
                this.f22178e.a(this, fVar.f22220b, fVar.f22219a);
            }
            this.f22178e.c(this);
            this.f22175b.clear();
            G();
            this.f22179f = 0;
            scrollTo(0, 0);
        }
        androidx.viewpager.widget.a aVar3 = this.f22178e;
        this.f22178e = aVar;
        this.f22174a = 0;
        if (aVar != null) {
            if (this.f22188l == null) {
                this.f22188l = new k();
            }
            this.f22178e.p(this.f22188l);
            this.f22210w = false;
            boolean z10 = this.f22191m0;
            this.f22191m0 = true;
            this.f22174a = this.f22178e.d();
            if (this.f22180g >= 0) {
                this.f22178e.l(this.f22181h, this.f22182i);
                N(this.f22180g, false, true);
                this.f22180g = -1;
                this.f22181h = null;
                this.f22182i = null;
            } else if (z10) {
                requestLayout();
            } else {
                D();
            }
        }
        List<i> list = this.f22205t0;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f22205t0.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f22205t0.get(i11).a(this, aVar3, aVar);
        }
    }

    public void setCurrentItem(int i10) {
        this.f22210w = false;
        N(i10, !this.f22191m0, false);
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i10 + " too small; defaulting to 1");
            i10 = 1;
        }
        if (i10 != this.f22212x) {
            this.f22212x = i10;
            D();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(j jVar) {
        this.f22201r0 = jVar;
    }

    public void setPageMargin(int i10) {
        int i11 = this.f22190m;
        this.f22190m = i10;
        int width = getWidth();
        F(width, width, i10, i11);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f22192n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i10) {
        if (this.f22213x0 == i10) {
            return;
        }
        this.f22213x0 = i10;
        l(i10);
    }

    f t(int i10) {
        for (int i11 = 0; i11 < this.f22175b.size(); i11++) {
            f fVar = this.f22175b.get(i11);
            if (fVar.f22220b == i10) {
                return fVar;
            }
        }
        return null;
    }

    void u() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f22184j = new Scroller(context, f22158A0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f22164C = viewConfiguration.getScaledPagingTouchSlop();
        this.f22171J = (int) (400.0f * f10);
        this.f22172V = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f22187k0 = new EdgeEffect(context);
        this.f22189l0 = new EdgeEffect(context);
        this.f22173W = (int) (25.0f * f10);
        this.f22183i0 = (int) (2.0f * f10);
        this.f22162A = (int) (f10 * 16.0f);
        Q.k0(this, new h());
        if (Q.w(this) == 0) {
            Q.v0(this, 1);
        }
        Q.y0(this, new d());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f22192n;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    protected void x(int i10, float f10, int i11) {
        int iMax;
        int width;
        int left;
        if (this.f22197p0 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f22224a) {
                    int i13 = gVar.f22225b & 7;
                    if (i13 != 1) {
                        if (i13 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i13 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i14 = iMax;
                    width = paddingLeft;
                    paddingLeft = i14;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        j(i10, f10, i11);
        this.f22195o0 = true;
    }

    boolean z() {
        int i10 = this.f22179f;
        if (i10 <= 0) {
            return false;
        }
        M(i10 - 1, true);
        return true;
    }

    public static class g extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f22224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f22226c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f22227d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f22228e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f22229f;

        public g() {
            super(-1, -1);
            this.f22226c = 0.0f;
        }

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f22226c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f22160y0);
            this.f22225b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(int i10) {
        setPageMarginDrawable(androidx.core.content.a.e(getContext(), i10));
    }
}
