package androidx.viewpager.widget;

import Ta.C1292a;
import Ta.G;
import Ta.Q;
import Ta.f0;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ViewPager extends ViewGroup {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f12810A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f12811B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f12812C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private float f12813D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f12814E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f12815F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private float f12816G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f12817H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private VelocityTracker f12818I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f12819J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f12820V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f12821W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<f> f12823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f12824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f12825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    androidx.viewpager.widget.a f12826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f12827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Parcelable f12829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ClassLoader f12830i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f12831i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Scroller f12832j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f12833j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12834k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private EdgeEffect f12835k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private k f12836l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private EdgeEffect f12837l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f12838m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f12839m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f12840n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f12841n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f12842o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f12843o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12844p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f12845p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f12846q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private List<j> f12847q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f12848r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private j f12849r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f12850s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private j f12851s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f12852t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private List<i> f12853t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f12854u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f12855u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12856v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private ArrayList<View> f12857v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f12858w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final Runnable f12859w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f12860x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f12861x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f12862y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f12863z;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    static final int[] f12808y0 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final Comparator<f> f12809z0 = new a();

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private static final Interpolator f12806A0 = new b();

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private static final m f12807B0 = new m();

    static class a implements Comparator<f> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(f fVar, f fVar2) {
            return fVar.f12868b - fVar2.f12868b;
        }
    }

    static class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            float f6 = f5 - 1.0f;
            return (f6 * f6 * f6 * f6 * f6) + 1.0f;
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
        private final Rect f12865a = new Rect();

        d() {
        }

        @Override // Ta.G
        public f0 a(View view, f0 f0Var) {
            f0 f0VarW = Q.W(view, f0Var);
            if (f0VarW.n()) {
                return f0VarW;
            }
            Rect rect = this.f12865a;
            rect.left = f0VarW.i();
            rect.top = f0VarW.k();
            rect.right = f0VarW.j();
            rect.bottom = f0VarW.h();
            int childCount = ViewPager.this.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                f0 f0VarG = Q.g(ViewPager.this.getChildAt(i5), f0VarW);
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
        Object f12867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f12869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f12870d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f12871e;

        f() {
        }
    }

    class h extends C1292a {
        h() {
        }

        private boolean n() {
            androidx.viewpager.widget.a aVar = ViewPager.this.f12826e;
            return aVar != null && aVar.d() > 1;
        }

        @Override // Ta.C1292a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            androidx.viewpager.widget.a aVar;
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(n());
            if (accessibilityEvent.getEventType() != 4096 || (aVar = ViewPager.this.f12826e) == null) {
                return;
            }
            accessibilityEvent.setItemCount(aVar.d());
            accessibilityEvent.setFromIndex(ViewPager.this.f12827f);
            accessibilityEvent.setToIndex(ViewPager.this.f12827f);
        }

        @Override // Ta.C1292a
        public void g(View view, p071o0.h hVar) {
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

        @Override // Ta.C1292a
        public boolean j(View view, int i5, Bundle bundle) {
            if (super.j(view, i5, bundle)) {
                return true;
            }
            if (i5 == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f12827f + 1);
                return true;
            }
            if (i5 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.f12827f - 1);
            return true;
        }
    }

    public interface i {
        void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2);
    }

    public interface j {
        void a(int i5, float f5, int i6);

        void e(int i5);

        void f(int i5);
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

    public static class l extends p095t0.a {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12880c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Parcelable f12881d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ClassLoader f12882e;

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
            public l[] newArray(int i5) {
                return new l[i5];
            }
        }

        public l(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f12880c + "}";
        }

        @Override // p095t0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f12880c);
            parcel.writeParcelable(this.f12881d, i5);
        }

        l(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f12880c = parcel.readInt();
            this.f12881d = parcel.readParcelable(classLoader);
            this.f12882e = classLoader;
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
            boolean z4 = gVar.f12872a;
            if (z4 != gVar2.f12872a) {
                return z4 ? 1 : -1;
            }
            return gVar.f12876e - gVar2.f12876e;
        }
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12823b = new ArrayList<>();
        this.f12824c = new f();
        this.f12825d = new Rect();
        this.f12828g = -1;
        this.f12829h = null;
        this.f12830i = null;
        this.f12846q = -3.4028235E38f;
        this.f12848r = Float.MAX_VALUE;
        this.f12860x = 1;
        this.f12817H = -1;
        this.f12839m0 = true;
        this.f12841n0 = false;
        this.f12859w0 = new c();
        this.f12861x0 = 0;
        u();
    }

    private boolean B(int i5) {
        if (this.f12823b.size() == 0) {
            if (this.f12839m0) {
                return false;
            }
            this.f12843o0 = false;
            x(0, 0.0f, 0);
            if (this.f12843o0) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        f fVarS = s();
        int clientWidth = getClientWidth();
        int i6 = this.f12838m;
        int i7 = clientWidth + i6;
        float f5 = clientWidth;
        int i8 = fVarS.f12868b;
        float f6 = ((i5 / f5) - fVarS.f12871e) / (fVarS.f12870d + (i6 / f5));
        this.f12843o0 = false;
        x(i8, f6, (int) (i7 * f6));
        if (this.f12843o0) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean C(float f5) {
        boolean z4;
        boolean z5;
        float f6 = this.f12813D - f5;
        this.f12813D = f5;
        float scrollX = getScrollX() + f6;
        float clientWidth = getClientWidth();
        float f7 = this.f12846q * clientWidth;
        float f8 = this.f12848r * clientWidth;
        boolean z6 = false;
        f fVar = this.f12823b.get(0);
        ArrayList<f> arrayList = this.f12823b;
        f fVar2 = arrayList.get(arrayList.size() - 1);
        if (fVar.f12868b != 0) {
            f7 = fVar.f12871e * clientWidth;
            z4 = false;
        } else {
            z4 = true;
        }
        if (fVar2.f12868b != this.f12826e.d() - 1) {
            f8 = fVar2.f12871e * clientWidth;
            z5 = false;
        } else {
            z5 = true;
        }
        if (scrollX < f7) {
            if (z4) {
                this.f12835k0.onPull(Math.abs(f7 - scrollX) / clientWidth);
                z6 = true;
            }
            scrollX = f7;
        } else if (scrollX > f8) {
            if (z5) {
                this.f12837l0.onPull(Math.abs(scrollX - f8) / clientWidth);
                z6 = true;
            }
            scrollX = f8;
        }
        int i5 = (int) scrollX;
        this.f12813D += scrollX - i5;
        scrollTo(i5, getScrollY());
        B(i5);
        return z6;
    }

    private void F(int i5, int i6, int i7, int i8) {
        if (i6 > 0 && !this.f12823b.isEmpty()) {
            if (!this.f12832j.isFinished()) {
                this.f12832j.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i6 - getPaddingLeft()) - getPaddingRight()) + i8)) * (((i5 - getPaddingLeft()) - getPaddingRight()) + i7)), getScrollY());
                return;
            }
        }
        f fVarT = t(this.f12827f);
        int iMin = (int) ((fVarT != null ? Math.min(fVarT.f12871e, this.f12848r) : 0.0f) * ((i5 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            g(false);
            scrollTo(iMin, getScrollY());
        }
    }

    private void G() {
        int i5 = 0;
        while (i5 < getChildCount()) {
            if (!((g) getChildAt(i5).getLayoutParams()).f12872a) {
                removeViewAt(i5);
                i5--;
            }
            i5++;
        }
    }

    private void J(boolean z4) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z4);
        }
    }

    private boolean K() {
        this.f12817H = -1;
        n();
        this.f12835k0.onRelease();
        this.f12837l0.onRelease();
        return this.f12835k0.isFinished() || this.f12837l0.isFinished();
    }

    private void L(int i5, boolean z4, int i6, boolean z5) {
        f fVarT = t(i5);
        int clientWidth = fVarT != null ? (int) (getClientWidth() * Math.max(this.f12846q, Math.min(fVarT.f12871e, this.f12848r))) : 0;
        if (z4) {
            P(clientWidth, 0, i6);
            if (z5) {
                k(i5);
                return;
            }
            return;
        }
        if (z5) {
            k(i5);
        }
        g(false);
        scrollTo(clientWidth, 0);
        B(clientWidth);
    }

    private void Q() {
        if (this.f12855u0 != 0) {
            ArrayList<View> arrayList = this.f12857v0;
            if (arrayList == null) {
                this.f12857v0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                this.f12857v0.add(getChildAt(i5));
            }
            Collections.sort(this.f12857v0, f12807B0);
        }
    }

    private void e(f fVar, int i5, f fVar2) {
        int i6;
        int i7;
        f fVar3;
        f fVar4;
        int iD = this.f12826e.d();
        int clientWidth = getClientWidth();
        float f5 = clientWidth > 0 ? this.f12838m / clientWidth : 0.0f;
        if (fVar2 != null) {
            int i8 = fVar2.f12868b;
            int i9 = fVar.f12868b;
            if (i8 < i9) {
                float fG = fVar2.f12871e + fVar2.f12870d + f5;
                int i10 = i8 + 1;
                int i11 = 0;
                while (i10 <= fVar.f12868b && i11 < this.f12823b.size()) {
                    f fVar5 = this.f12823b.get(i11);
                    while (true) {
                        fVar4 = fVar5;
                        if (i10 <= fVar4.f12868b || i11 >= this.f12823b.size() - 1) {
                            break;
                        }
                        i11++;
                        fVar5 = this.f12823b.get(i11);
                    }
                    while (i10 < fVar4.f12868b) {
                        fG += this.f12826e.g(i10) + f5;
                        i10++;
                    }
                    fVar4.f12871e = fG;
                    fG += fVar4.f12870d + f5;
                    i10++;
                }
            } else if (i8 > i9) {
                int size = this.f12823b.size() - 1;
                float fG2 = fVar2.f12871e;
                while (true) {
                    i8--;
                    if (i8 < fVar.f12868b || size < 0) {
                        break;
                    }
                    f fVar6 = this.f12823b.get(size);
                    while (true) {
                        fVar3 = fVar6;
                        if (i8 >= fVar3.f12868b || size <= 0) {
                            break;
                        }
                        size--;
                        fVar6 = this.f12823b.get(size);
                    }
                    while (i8 > fVar3.f12868b) {
                        fG2 -= this.f12826e.g(i8) + f5;
                        i8--;
                    }
                    fG2 -= fVar3.f12870d + f5;
                    fVar3.f12871e = fG2;
                }
            }
        }
        int size2 = this.f12823b.size();
        float fG3 = fVar.f12871e;
        int i12 = fVar.f12868b;
        int i13 = i12 - 1;
        this.f12846q = i12 == 0 ? fG3 : -3.4028235E38f;
        int i14 = iD - 1;
        this.f12848r = i12 == i14 ? (fVar.f12870d + fG3) - 1.0f : Float.MAX_VALUE;
        int i15 = i5 - 1;
        while (i15 >= 0) {
            f fVar7 = this.f12823b.get(i15);
            while (true) {
                i7 = fVar7.f12868b;
                if (i13 <= i7) {
                    break;
                }
                fG3 -= this.f12826e.g(i13) + f5;
                i13--;
            }
            fG3 -= fVar7.f12870d + f5;
            fVar7.f12871e = fG3;
            if (i7 == 0) {
                this.f12846q = fG3;
            }
            i15--;
            i13--;
        }
        float fG4 = fVar.f12871e + fVar.f12870d + f5;
        int i16 = fVar.f12868b + 1;
        int i17 = i5 + 1;
        while (i17 < size2) {
            f fVar8 = this.f12823b.get(i17);
            while (true) {
                i6 = fVar8.f12868b;
                if (i16 >= i6) {
                    break;
                }
                fG4 += this.f12826e.g(i16) + f5;
                i16++;
            }
            if (i6 == i14) {
                this.f12848r = (fVar8.f12870d + fG4) - 1.0f;
            }
            fVar8.f12871e = fG4;
            fG4 += fVar8.f12870d + f5;
            i17++;
            i16++;
        }
        this.f12841n0 = false;
    }

    private void g(boolean z4) {
        boolean z5 = this.f12861x0 == 2;
        if (z5) {
            setScrollingCacheEnabled(false);
            if (!this.f12832j.isFinished()) {
                this.f12832j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f12832j.getCurrX();
                int currY = this.f12832j.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        B(currX);
                    }
                }
            }
        }
        this.f12858w = false;
        for (int i5 = 0; i5 < this.f12823b.size(); i5++) {
            f fVar = this.f12823b.get(i5);
            if (fVar.f12869c) {
                fVar.f12869c = false;
                z5 = true;
            }
        }
        if (z5) {
            if (z4) {
                Q.c0(this, this.f12859w0);
            } else {
                this.f12859w0.run();
            }
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private int i(int i5, float f5, int i6, int i7) {
        if (Math.abs(i7) <= this.f12821W || Math.abs(i6) <= this.f12819J) {
            i5 += (int) (f5 + (i5 >= this.f12827f ? 0.4f : 0.6f));
        } else if (i6 <= 0) {
            i5++;
        }
        if (this.f12823b.size() <= 0) {
            return i5;
        }
        f fVar = this.f12823b.get(0);
        ArrayList<f> arrayList = this.f12823b;
        return Math.max(fVar.f12868b, Math.min(i5, arrayList.get(arrayList.size() - 1).f12868b));
    }

    private void j(int i5, float f5, int i6) {
        j jVar = this.f12849r0;
        if (jVar != null) {
            jVar.a(i5, f5, i6);
        }
        List<j> list = this.f12847q0;
        if (list != null) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                j jVar2 = this.f12847q0.get(i7);
                if (jVar2 != null) {
                    jVar2.a(i5, f5, i6);
                }
            }
        }
        j jVar3 = this.f12851s0;
        if (jVar3 != null) {
            jVar3.a(i5, f5, i6);
        }
    }

    private void k(int i5) {
        j jVar = this.f12849r0;
        if (jVar != null) {
            jVar.f(i5);
        }
        List<j> list = this.f12847q0;
        if (list != null) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                j jVar2 = this.f12847q0.get(i6);
                if (jVar2 != null) {
                    jVar2.f(i5);
                }
            }
        }
        j jVar3 = this.f12851s0;
        if (jVar3 != null) {
            jVar3.f(i5);
        }
    }

    private void l(int i5) {
        j jVar = this.f12849r0;
        if (jVar != null) {
            jVar.e(i5);
        }
        List<j> list = this.f12847q0;
        if (list != null) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                j jVar2 = this.f12847q0.get(i6);
                if (jVar2 != null) {
                    jVar2.e(i5);
                }
            }
        }
        j jVar3 = this.f12851s0;
        if (jVar3 != null) {
            jVar3.e(i5);
        }
    }

    private void n() {
        this.f12862y = false;
        this.f12863z = false;
        VelocityTracker velocityTracker = this.f12818I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f12818I = null;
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
        int i5;
        int clientWidth = getClientWidth();
        float f5 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f6 = clientWidth > 0 ? this.f12838m / clientWidth : 0.0f;
        int i6 = 0;
        boolean z4 = true;
        f fVar = null;
        int i7 = -1;
        float f7 = 0.0f;
        while (i6 < this.f12823b.size()) {
            f fVar2 = this.f12823b.get(i6);
            if (!z4 && fVar2.f12868b != (i5 = i7 + 1)) {
                fVar2 = this.f12824c;
                fVar2.f12871e = f5 + f7 + f6;
                fVar2.f12868b = i5;
                fVar2.f12870d = this.f12826e.g(i5);
                i6--;
            }
            f fVar3 = fVar2;
            f5 = fVar3.f12871e;
            float f8 = fVar3.f12870d + f5 + f6;
            if (!z4 && scrollX < f5) {
                break;
            }
            if (scrollX < f8 || i6 == this.f12823b.size() - 1) {
                return fVar3;
            }
            int i8 = fVar3.f12868b;
            float f9 = fVar3.f12870d;
            i6++;
            i7 = i8;
            f7 = f9;
            fVar = fVar3;
            z4 = false;
        }
        return fVar;
    }

    private void setScrollingCacheEnabled(boolean z4) {
        if (this.f12856v != z4) {
            this.f12856v = z4;
        }
    }

    private static boolean v(View view) {
        return view.getClass().getAnnotation(e.class) != null;
    }

    private boolean w(float f5, float f6) {
        if (f5 >= this.f12811B || f6 <= 0.0f) {
            return f5 > ((float) (getWidth() - this.f12811B)) && f6 < 0.0f;
        }
        return true;
    }

    private void y(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f12817H) {
            int i5 = actionIndex == 0 ? 1 : 0;
            this.f12813D = motionEvent.getX(i5);
            this.f12817H = motionEvent.getPointerId(i5);
            VelocityTracker velocityTracker = this.f12818I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    boolean A() {
        androidx.viewpager.widget.a aVar = this.f12826e;
        if (aVar == null || this.f12827f >= aVar.d() - 1) {
            return false;
        }
        M(this.f12827f + 1, true);
        return true;
    }

    void D() {
        E(this.f12827f);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[PHI: r7 r10 r15
  0x00cc: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    void E(int i5) {
        f fVarT;
        String hexString;
        f fVarA;
        f fVarR;
        f fVar;
        int i6 = this.f12827f;
        if (i6 != i5) {
            fVarT = t(i6);
            this.f12827f = i5;
        } else {
            fVarT = null;
        }
        if (this.f12826e == null) {
            Q();
            return;
        }
        if (this.f12858w) {
            Q();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.f12826e.r(this);
        int i7 = this.f12860x;
        int iMax = Math.max(0, this.f12827f - i7);
        int iD = this.f12826e.d();
        int iMin = Math.min(iD - 1, this.f12827f + i7);
        if (iD != this.f12822a) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f12822a + ", found: " + iD + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f12826e.getClass());
        }
        int i8 = 0;
        while (true) {
            if (i8 < this.f12823b.size()) {
                fVarA = this.f12823b.get(i8);
                int i9 = fVarA.f12868b;
                int i10 = this.f12827f;
                if (i9 >= i10) {
                    if (i9 != i10) {
                        break;
                    } else {
                        break;
                    }
                }
                i8++;
            }
            fVarA = null;
            break;
        }
        if (fVarA == null && iD > 0) {
            fVarA = a(this.f12827f, i8);
        }
        if (fVarA != null) {
            int i11 = i8 - 1;
            f fVar2 = i11 >= 0 ? this.f12823b.get(i11) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - fVarA.f12870d) + (getPaddingLeft() / clientWidth);
            float f5 = 0.0f;
            for (int i12 = this.f12827f - 1; i12 >= 0; i12--) {
                if (f5 < paddingLeft || i12 >= iMax) {
                    if (fVar2 == null || i12 != fVar2.f12868b) {
                        f5 += a(i12, i11 + 1).f12870d;
                        i8++;
                        if (i11 >= 0) {
                            fVar = this.f12823b.get(i11);
                        } else {
                            fVar = null;
                        }
                    } else {
                        f5 += fVar2.f12870d;
                        i11--;
                        if (i11 >= 0) {
                            fVar = this.f12823b.get(i11);
                        } else {
                            fVar = null;
                        }
                    }
                    fVar2 = fVar;
                } else {
                    if (fVar2 == null) {
                        break;
                    }
                    if (i12 == fVar2.f12868b && !fVar2.f12869c) {
                        this.f12823b.remove(i11);
                        this.f12826e.a(this, i12, fVar2.f12867a);
                        i11--;
                        i8--;
                        if (i11 >= 0) {
                            fVar = this.f12823b.get(i11);
                        } else {
                            fVar = null;
                        }
                        fVar2 = fVar;
                    }
                }
            }
            float f6 = fVarA.f12870d;
            int i13 = i8 + 1;
            if (f6 < 2.0f) {
                f fVar3 = i13 < this.f12823b.size() ? this.f12823b.get(i13) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i14 = this.f12827f;
                while (true) {
                    i14++;
                    if (i14 >= iD) {
                        break;
                    }
                    if (f6 >= paddingRight && i14 > iMin) {
                        if (fVar3 == null) {
                            break;
                        }
                        if (i14 == fVar3.f12868b && !fVar3.f12869c) {
                            this.f12823b.remove(i13);
                            this.f12826e.a(this, i14, fVar3.f12867a);
                            if (i13 < this.f12823b.size()) {
                                fVar3 = this.f12823b.get(i13);
                            }
                        }
                    } else if (fVar3 == null || i14 != fVar3.f12868b) {
                        f fVarA2 = a(i14, i13);
                        i13++;
                        f6 += fVarA2.f12870d;
                        fVar3 = i13 < this.f12823b.size() ? this.f12823b.get(i13) : null;
                    } else {
                        f6 += fVar3.f12870d;
                        i13++;
                        if (i13 < this.f12823b.size()) {
                            fVar3 = this.f12823b.get(i13);
                        }
                    }
                }
            }
            e(fVarA, i8, fVarT);
            this.f12826e.o(this, this.f12827f, fVarA.f12867a);
        }
        this.f12826e.c(this);
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            g gVar = (g) childAt.getLayoutParams();
            gVar.f12877f = i15;
            if (!gVar.f12872a && gVar.f12874c == 0.0f && (fVarR = r(childAt)) != null) {
                gVar.f12874c = fVarR.f12870d;
                gVar.f12876e = fVarR.f12868b;
            }
        }
        Q();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            f fVarQ = viewFindFocus != null ? q(viewFindFocus) : null;
            if (fVarQ == null || fVarQ.f12868b != this.f12827f) {
                for (int i16 = 0; i16 < getChildCount(); i16++) {
                    View childAt2 = getChildAt(i16);
                    f fVarR2 = r(childAt2);
                    if (fVarR2 != null && fVarR2.f12868b == this.f12827f && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void H(i iVar) {
        List<i> list = this.f12853t0;
        if (list != null) {
            list.remove(iVar);
        }
    }

    public void I(j jVar) {
        List<j> list = this.f12847q0;
        if (list != null) {
            list.remove(jVar);
        }
    }

    public void M(int i5, boolean z4) {
        this.f12858w = false;
        N(i5, z4, false);
    }

    void N(int i5, boolean z4, boolean z5) {
        O(i5, z4, z5, 0);
    }

    void O(int i5, boolean z4, boolean z5, int i6) {
        androidx.viewpager.widget.a aVar = this.f12826e;
        if (aVar == null || aVar.d() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z5 && this.f12827f == i5 && this.f12823b.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i5 < 0) {
            i5 = 0;
        } else if (i5 >= this.f12826e.d()) {
            i5 = this.f12826e.d() - 1;
        }
        int i7 = this.f12860x;
        int i8 = this.f12827f;
        if (i5 > i8 + i7 || i5 < i8 - i7) {
            for (int i9 = 0; i9 < this.f12823b.size(); i9++) {
                this.f12823b.get(i9).f12869c = true;
            }
        }
        boolean z6 = this.f12827f != i5;
        if (!this.f12839m0) {
            E(i5);
            L(i5, z4, i6, z6);
        } else {
            this.f12827f = i5;
            if (z6) {
                k(i5);
            }
            requestLayout();
        }
    }

    void P(int i5, int i6, int i7) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f12832j;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.f12834k ? this.f12832j.getCurrX() : this.f12832j.getStartX();
            this.f12832j.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i8 = scrollX;
        int scrollY = getScrollY();
        int i9 = i5 - i8;
        int i10 = i6 - scrollY;
        if (i9 == 0 && i10 == 0) {
            g(false);
            D();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i11 = clientWidth / 2;
        float f5 = clientWidth;
        float f6 = i11;
        float fM = f6 + (m(Math.min(1.0f, (Math.abs(i9) * 1.0f) / f5)) * f6);
        int iAbs2 = Math.abs(i7);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fM / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i9) / ((f5 * this.f12826e.g(this.f12827f)) + this.f12838m)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.f12834k = false;
        this.f12832j.startScroll(i8, scrollY, i9, i10, iMin);
        Q.b0(this);
    }

    f a(int i5, int i6) {
        f fVar = new f();
        fVar.f12868b = i5;
        fVar.f12867a = this.f12826e.h(this, i5);
        fVar.f12870d = this.f12826e.g(i5);
        if (i6 < 0 || i6 >= this.f12823b.size()) {
            this.f12823b.add(fVar);
            return fVar;
        }
        this.f12823b.add(i6, fVar);
        return fVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i5, int i6) {
        f fVarR;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                View childAt = getChildAt(i7);
                if (childAt.getVisibility() == 0 && (fVarR = r(childAt)) != null && fVarR.f12868b == this.f12827f) {
                    childAt.addFocusables(arrayList, i5, i6);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i6 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        f fVarR;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() == 0 && (fVarR = r(childAt)) != null && fVarR.f12868b == this.f12827f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        g gVar = (g) layoutParams;
        boolean zV = gVar.f12872a | v(view);
        gVar.f12872a = zV;
        if (!this.f12854u) {
            super.addView(view, i5, layoutParams);
        } else {
            if (zV) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            gVar.f12875d = true;
            addViewInLayout(view, i5, layoutParams);
        }
    }

    public void b(i iVar) {
        if (this.f12853t0 == null) {
            this.f12853t0 = new ArrayList();
        }
        this.f12853t0.add(iVar);
    }

    public void c(j jVar) {
        if (this.f12847q0 == null) {
            this.f12847q0 = new ArrayList();
        }
        this.f12847q0.add(jVar);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i5) {
        if (this.f12826e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i5 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.f12846q));
        }
        return i5 > 0 && scrollX < ((int) (((float) clientWidth) * this.f12848r));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f12834k = true;
        if (this.f12832j.isFinished() || !this.f12832j.computeScrollOffset()) {
            g(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f12832j.getCurrX();
        int currY = this.f12832j.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!B(currX)) {
                this.f12832j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        Q.b0(this);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    public boolean d(int i5) {
        boolean z4;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i5);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i5 == 17 || i5 == 1) {
                z4 = z();
            } else if (i5 == 66 || i5 == 2) {
                z4 = A();
            } else {
                z4 = false;
            }
        } else if (i5 == 17) {
            z4 = (viewFindFocus == null || p(this.f12825d, viewFindNextFocus).left < p(this.f12825d, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : z();
        } else if (i5 == 66) {
            z4 = (viewFindFocus == null || p(this.f12825d, viewFindNextFocus).left > p(this.f12825d, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : A();
        } else {
            z4 = false;
        }
        if (z4) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i5));
        }
        return z4;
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
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() == 0 && (fVarR = r(childAt)) != null && fVarR.f12868b == this.f12827f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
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
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f12826e) != null && aVar.d() > 1)) {
            if (!this.f12835k0.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f12846q * width);
                this.f12835k0.setSize(height, width);
                zDraw = this.f12835k0.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f12837l0.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f12848r + 1.0f)) * width2);
                this.f12837l0.setSize(height2, width2);
                zDraw |= this.f12837l0.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f12835k0.finish();
            this.f12837l0.finish();
        }
        if (zDraw) {
            Q.b0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f12840n;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    protected boolean f(View view, boolean z4, int i5, int i6, int i7) {
        int i8;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i9 = i6 + scrollX;
                if (i9 >= childAt.getLeft() && i9 < childAt.getRight() && (i8 = i7 + scrollY) >= childAt.getTop() && i8 < childAt.getBottom() && f(childAt, true, i5, i9 - childAt.getLeft(), i8 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z4 && view.canScrollHorizontally(-i5);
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
        return this.f12826e;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i5, int i6) {
        if (this.f12855u0 == 2) {
            i6 = (i5 - 1) - i6;
        }
        return ((g) this.f12857v0.get(i6).getLayoutParams()).f12877f;
    }

    public int getCurrentItem() {
        return this.f12827f;
    }

    public int getOffscreenPageLimit() {
        return this.f12860x;
    }

    public int getPageMargin() {
        return this.f12838m;
    }

    void h() {
        int iD = this.f12826e.d();
        this.f12822a = iD;
        boolean z4 = this.f12823b.size() < (this.f12860x * 2) + 1 && this.f12823b.size() < iD;
        int iMax = this.f12827f;
        int i5 = 0;
        boolean z5 = false;
        while (i5 < this.f12823b.size()) {
            f fVar = this.f12823b.get(i5);
            int iE = this.f12826e.e(fVar.f12867a);
            if (iE != -1) {
                if (iE == -2) {
                    this.f12823b.remove(i5);
                    i5--;
                    if (!z5) {
                        this.f12826e.r(this);
                        z5 = true;
                    }
                    this.f12826e.a(this, fVar.f12868b, fVar.f12867a);
                    int i6 = this.f12827f;
                    if (i6 == fVar.f12868b) {
                        iMax = Math.max(0, Math.min(i6, iD - 1));
                    }
                } else {
                    int i7 = fVar.f12868b;
                    if (i7 != iE) {
                        if (i7 == this.f12827f) {
                            iMax = iE;
                        }
                        fVar.f12868b = iE;
                    }
                }
                z4 = true;
            }
            i5++;
        }
        if (z5) {
            this.f12826e.c(this);
        }
        Collections.sort(this.f12823b, f12809z0);
        if (z4) {
            int childCount = getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                g gVar = (g) getChildAt(i8).getLayoutParams();
                if (!gVar.f12872a) {
                    gVar.f12874c = 0.0f;
                }
            }
            N(iMax, false, true);
            requestLayout();
        }
    }

    float m(float f5) {
        return (float) Math.sin((f5 - 0.5f) * 0.47123894f);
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
        this.f12839m0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f12859w0);
        Scroller scroller = this.f12832j;
        if (scroller != null && !scroller.isFinished()) {
            this.f12832j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i5;
        float f5;
        super.onDraw(canvas);
        if (this.f12838m <= 0 || this.f12840n == null || this.f12823b.size() <= 0 || this.f12826e == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f6 = width;
        float f7 = this.f12838m / f6;
        int i6 = 0;
        f fVar = this.f12823b.get(0);
        float f8 = fVar.f12871e;
        int size = this.f12823b.size();
        int i7 = fVar.f12868b;
        int i8 = this.f12823b.get(size - 1).f12868b;
        while (i7 < i8) {
            while (true) {
                i5 = fVar.f12868b;
                if (i7 <= i5 || i6 >= size) {
                    break;
                }
                i6++;
                fVar = this.f12823b.get(i6);
            }
            if (i7 == i5) {
                float f9 = fVar.f12871e;
                float f10 = fVar.f12870d;
                f5 = (f9 + f10) * f6;
                f8 = f9 + f10 + f7;
            } else {
                float fG = this.f12826e.g(i7);
                f5 = (f8 + fG) * f6;
                f8 += fG + f7;
            }
            if (this.f12838m + f5 > scrollX) {
                this.f12840n.setBounds(Math.round(f5), this.f12842o, Math.round(this.f12838m + f5), this.f12844p);
                this.f12840n.draw(canvas);
            }
            if (f5 > scrollX + width) {
                return;
            }
            i7++;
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
            if (this.f12862y) {
                return true;
            }
            if (this.f12863z) {
                return false;
            }
        }
        if (action == 0) {
            float x4 = motionEvent.getX();
            this.f12815F = x4;
            this.f12813D = x4;
            float y4 = motionEvent.getY();
            this.f12816G = y4;
            this.f12814E = y4;
            this.f12817H = motionEvent.getPointerId(0);
            this.f12863z = false;
            this.f12834k = true;
            this.f12832j.computeScrollOffset();
            if (this.f12861x0 != 2 || Math.abs(this.f12832j.getFinalX() - this.f12832j.getCurrX()) <= this.f12831i0) {
                g(false);
                this.f12862y = false;
            } else {
                this.f12832j.abortAnimation();
                this.f12858w = false;
                D();
                this.f12862y = true;
                J(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i5 = this.f12817H;
            if (i5 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i5);
                float x5 = motionEvent.getX(iFindPointerIndex);
                float f5 = x5 - this.f12813D;
                float fAbs = Math.abs(f5);
                float y5 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y5 - this.f12816G);
                if (f5 != 0.0f && !w(this.f12813D, f5) && f(this, false, (int) f5, (int) x5, (int) y5)) {
                    this.f12813D = x5;
                    this.f12814E = y5;
                    this.f12863z = true;
                    return false;
                }
                int i6 = this.f12812C;
                if (fAbs > i6 && fAbs * 0.5f > fAbs2) {
                    this.f12862y = true;
                    J(true);
                    setScrollState(1);
                    float f6 = this.f12815F;
                    float f7 = this.f12812C;
                    this.f12813D = f5 > 0.0f ? f6 + f7 : f6 - f7;
                    this.f12814E = y5;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i6) {
                    this.f12863z = true;
                }
                if (this.f12862y && C(x5)) {
                    Q.b0(this);
                }
            }
        } else if (action == 6) {
            y(motionEvent);
        }
        if (this.f12818I == null) {
            this.f12818I = VelocityTracker.obtain();
        }
        this.f12818I.addMovement(motionEvent);
        return this.f12862y;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        boolean z5;
        f fVarR;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i9 = i7 - i5;
        int i10 = i8 - i6;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f12872a) {
                    int i13 = gVar.f12873b;
                    int i14 = i13 & 7;
                    int i15 = i13 & 112;
                    if (i14 != 1) {
                        if (i14 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i14 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i9 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i15 != 16) {
                            if (i15 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i15 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i10 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i16 = paddingLeft + scrollX;
                            childAt.layout(i16, paddingTop, childAt.getMeasuredWidth() + i16, paddingTop + childAt.getMeasuredHeight());
                            i11++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i10 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i17 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i17;
                        int i18 = paddingLeft + scrollX;
                        childAt.layout(i18, paddingTop, childAt.getMeasuredWidth() + i18, paddingTop + childAt.getMeasuredHeight());
                        i11++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i9 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i19 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i19;
                    if (i15 != 16) {
                        if (i15 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i15 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i10 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i110 = paddingLeft + scrollX;
                        childAt.layout(i110, paddingTop, childAt.getMeasuredWidth() + i110, paddingTop + childAt.getMeasuredHeight());
                        i11++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i10 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i111 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i111;
                    int i112 = paddingLeft + scrollX;
                    childAt.layout(i112, paddingTop, childAt.getMeasuredWidth() + i112, paddingTop + childAt.getMeasuredHeight());
                    i11++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i20 = (i9 - paddingLeft) - paddingRight;
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8) {
                g gVar2 = (g) childAt2.getLayoutParams();
                if (!gVar2.f12872a && (fVarR = r(childAt2)) != null) {
                    float f5 = i20;
                    int i22 = ((int) (fVarR.f12871e * f5)) + paddingLeft;
                    if (gVar2.f12875d) {
                        gVar2.f12875d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f5 * gVar2.f12874c), 1073741824), View.MeasureSpec.makeMeasureSpec((i10 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i22, paddingTop, childAt2.getMeasuredWidth() + i22, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f12842o = paddingTop;
        this.f12844p = i10 - paddingBottom;
        this.f12845p0 = i11;
        if (this.f12839m0) {
            z5 = false;
            L(this.f12827f, false, 0, false);
        } else {
            z5 = false;
        }
        this.f12839m0 = z5;
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        g gVar;
        g gVar2;
        int i7;
        setMeasuredDimension(View.getDefaultSize(0, i5), View.getDefaultSize(0, i6));
        int measuredWidth = getMeasuredWidth();
        this.f12811B = Math.min(measuredWidth / 10, this.f12810A);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i8 = 0;
        while (true) {
            boolean z4 = true;
            int i9 = 1073741824;
            if (i8 >= childCount) {
                break;
            }
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8 && (gVar2 = (g) childAt.getLayoutParams()) != null && gVar2.f12872a) {
                int i10 = gVar2.f12873b;
                int i11 = i10 & 7;
                int i12 = i10 & 112;
                boolean z5 = i12 == 48 || i12 == 80;
                if (i11 != 3 && i11 != 5) {
                    z4 = false;
                }
                int i13 = Integer.MIN_VALUE;
                if (z5) {
                    i7 = Integer.MIN_VALUE;
                    i13 = 1073741824;
                } else {
                    i7 = z4 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i14 = ((ViewGroup.LayoutParams) gVar2).width;
                if (i14 != -2) {
                    if (i14 == -1) {
                        i14 = paddingLeft;
                    }
                    i13 = 1073741824;
                } else {
                    i14 = paddingLeft;
                }
                int i15 = ((ViewGroup.LayoutParams) gVar2).height;
                if (i15 == -2) {
                    i15 = measuredHeight;
                    i9 = i7;
                } else if (i15 == -1) {
                    i15 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i14, i13), View.MeasureSpec.makeMeasureSpec(i15, i9));
                if (z5) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z4) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i8++;
        }
        this.f12850s = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f12852t = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f12854u = true;
        D();
        this.f12854u = false;
        int childCount2 = getChildCount();
        for (int i16 = 0; i16 < childCount2; i16++) {
            View childAt2 = getChildAt(i16);
            if (childAt2.getVisibility() != 8 && ((gVar = (g) childAt2.getLayoutParams()) == null || !gVar.f12872a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * gVar.f12874c), 1073741824), this.f12852t);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i5, Rect rect) {
        int i6;
        int i7;
        int i8;
        f fVarR;
        int childCount = getChildCount();
        if ((i5 & 2) != 0) {
            i7 = childCount;
            i6 = 0;
            i8 = 1;
        } else {
            i6 = childCount - 1;
            i7 = -1;
            i8 = -1;
        }
        while (i6 != i7) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 0 && (fVarR = r(childAt)) != null && fVarR.f12868b == this.f12827f && childAt.requestFocus(i5, rect)) {
                return true;
            }
            i6 += i8;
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
        androidx.viewpager.widget.a aVar = this.f12826e;
        if (aVar != null) {
            aVar.l(lVar.f12881d, lVar.f12882e);
            N(lVar.f12880c, false, true);
        } else {
            this.f12828g = lVar.f12880c;
            this.f12829h = lVar.f12881d;
            this.f12830i = lVar.f12882e;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        l lVar = new l(super.onSaveInstanceState());
        lVar.f12880c = this.f12827f;
        androidx.viewpager.widget.a aVar = this.f12826e;
        if (aVar != null) {
            lVar.f12881d = aVar.m();
        }
        return lVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        if (i5 != i7) {
            int i9 = this.f12838m;
            F(i5, i7, i9, i9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.viewpager.widget.a aVar;
        if (this.f12833j0) {
            return true;
        }
        boolean zK = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f12826e) == null || aVar.d() == 0) {
            return false;
        }
        if (this.f12818I == null) {
            this.f12818I = VelocityTracker.obtain();
        }
        this.f12818I.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f12832j.abortAnimation();
            this.f12858w = false;
            D();
            float x4 = motionEvent.getX();
            this.f12815F = x4;
            this.f12813D = x4;
            float y4 = motionEvent.getY();
            this.f12816G = y4;
            this.f12814E = y4;
            this.f12817H = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.f12813D = motionEvent.getX(actionIndex);
                        this.f12817H = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        y(motionEvent);
                        this.f12813D = motionEvent.getX(motionEvent.findPointerIndex(this.f12817H));
                    }
                } else if (this.f12862y) {
                    L(this.f12827f, true, 0, false);
                    zK = K();
                }
            } else if (!this.f12862y) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f12817H);
                if (iFindPointerIndex == -1) {
                    zK = K();
                } else {
                    float x5 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x5 - this.f12813D);
                    float y5 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y5 - this.f12814E);
                    if (fAbs > this.f12812C && fAbs > fAbs2) {
                        this.f12862y = true;
                        J(true);
                        float f5 = this.f12815F;
                        this.f12813D = x5 - f5 > 0.0f ? f5 + this.f12812C : f5 - this.f12812C;
                        this.f12814E = y5;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.f12862y) {
                        zK = C(motionEvent.getX(motionEvent.findPointerIndex(this.f12817H)));
                    }
                }
            } else if (this.f12862y) {
                zK = C(motionEvent.getX(motionEvent.findPointerIndex(this.f12817H)));
            }
        } else if (this.f12862y) {
            VelocityTracker velocityTracker = this.f12818I;
            velocityTracker.computeCurrentVelocity(1000, this.f12820V);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f12817H);
            this.f12858w = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            f fVarS = s();
            float f6 = clientWidth;
            O(i(fVarS.f12868b, ((scrollX / f6) - fVarS.f12871e) / (fVarS.f12870d + (this.f12838m / f6)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f12817H)) - this.f12815F)), true, true, xVelocity);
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
        for (int i5 = 0; i5 < this.f12823b.size(); i5++) {
            f fVar = this.f12823b.get(i5);
            if (this.f12826e.i(view, fVar.f12867a)) {
                return fVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f12854u) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(androidx.viewpager.widget.a aVar) {
        androidx.viewpager.widget.a aVar2 = this.f12826e;
        if (aVar2 != null) {
            aVar2.p(null);
            this.f12826e.r(this);
            for (int i5 = 0; i5 < this.f12823b.size(); i5++) {
                f fVar = this.f12823b.get(i5);
                this.f12826e.a(this, fVar.f12868b, fVar.f12867a);
            }
            this.f12826e.c(this);
            this.f12823b.clear();
            G();
            this.f12827f = 0;
            scrollTo(0, 0);
        }
        androidx.viewpager.widget.a aVar3 = this.f12826e;
        this.f12826e = aVar;
        this.f12822a = 0;
        if (aVar != null) {
            if (this.f12836l == null) {
                this.f12836l = new k();
            }
            this.f12826e.p(this.f12836l);
            this.f12858w = false;
            boolean z4 = this.f12839m0;
            this.f12839m0 = true;
            this.f12822a = this.f12826e.d();
            if (this.f12828g >= 0) {
                this.f12826e.l(this.f12829h, this.f12830i);
                N(this.f12828g, false, true);
                this.f12828g = -1;
                this.f12829h = null;
                this.f12830i = null;
            } else if (z4) {
                requestLayout();
            } else {
                D();
            }
        }
        List<i> list = this.f12853t0;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f12853t0.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f12853t0.get(i6).a(this, aVar3, aVar);
        }
    }

    public void setCurrentItem(int i5) {
        this.f12858w = false;
        N(i5, !this.f12839m0, false);
    }

    public void setOffscreenPageLimit(int i5) {
        if (i5 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i5 + " too small; defaulting to 1");
            i5 = 1;
        }
        if (i5 != this.f12860x) {
            this.f12860x = i5;
            D();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(j jVar) {
        this.f12849r0 = jVar;
    }

    public void setPageMargin(int i5) {
        int i6 = this.f12838m;
        this.f12838m = i5;
        int width = getWidth();
        F(width, width, i5, i6);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f12840n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i5) {
        if (this.f12861x0 == i5) {
            return;
        }
        this.f12861x0 = i5;
        l(i5);
    }

    f t(int i5) {
        for (int i6 = 0; i6 < this.f12823b.size(); i6++) {
            f fVar = this.f12823b.get(i6);
            if (fVar.f12868b == i5) {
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
        this.f12832j = new Scroller(context, f12806A0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f5 = context.getResources().getDisplayMetrics().density;
        this.f12812C = viewConfiguration.getScaledPagingTouchSlop();
        this.f12819J = (int) (400.0f * f5);
        this.f12820V = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f12835k0 = new EdgeEffect(context);
        this.f12837l0 = new EdgeEffect(context);
        this.f12821W = (int) (25.0f * f5);
        this.f12831i0 = (int) (2.0f * f5);
        this.f12810A = (int) (f5 * 16.0f);
        Q.k0(this, new h());
        if (Q.w(this) == 0) {
            Q.v0(this, 1);
        }
        Q.y0(this, new d());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f12840n;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    protected void x(int i5, float f5, int i6) {
        int iMax;
        int width;
        int left;
        if (this.f12845p0 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f12872a) {
                    int i8 = gVar.f12873b & 7;
                    if (i8 != 1) {
                        if (i8 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i8 != 5) {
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
                    int i9 = iMax;
                    width = paddingLeft;
                    paddingLeft = i9;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        j(i5, f5, i6);
        this.f12843o0 = true;
    }

    boolean z() {
        int i5 = this.f12827f;
        if (i5 <= 0) {
            return false;
        }
        M(i5 - 1, true);
        return true;
    }

    public static class g extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f12874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f12875d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12876e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f12877f;

        public g() {
            super(-1, -1);
            this.f12874c = 0.0f;
        }

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f12874c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f12808y0);
            this.f12873b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(int i5) {
        setPageMarginDrawable(androidx.core.content.a.e(getContext(), i5));
    }
}
