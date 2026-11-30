package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.preference.Preference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class StaggeredGridLayoutManager extends RecyclerView.q implements RecyclerView.b0.b {
    d[] b;
    u c;
    u d;
    private int e;
    private int f;
    private final o g;
    private BitSet j;
    private boolean o;
    private boolean p;
    private SavedState q;
    private int r;
    private int[] w;
    private int a = -1;
    boolean h = false;
    boolean i = false;
    int k = -1;
    int l = Integer.MIN_VALUE;
    LazySpanLookup m = new LazySpanLookup();
    private int n = 2;
    private final Rect s = new Rect();
    private final b t = new b();
    private boolean u = false;
    private boolean v = true;
    private final Runnable x = new a();

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int a;
        int b;
        int c;
        int[] d;
        int e;
        int[] f;
        List<LazySpanLookup.FullSpanItem> g;
        boolean h;
        boolean i;
        boolean j;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState() {
        }

        void a() {
            this.d = null;
            this.c = 0;
            this.a = -1;
            this.b = -1;
        }

        void b() {
            this.d = null;
            this.c = 0;
            this.e = 0;
            this.f = null;
            this.g = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            if (this.c > 0) {
                parcel.writeIntArray(this.d);
            }
            parcel.writeInt(this.e);
            if (this.e > 0) {
                parcel.writeIntArray(this.f);
            }
            parcel.writeInt(this.h ? 1 : 0);
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeList(this.g);
        }

        SavedState(Parcel parcel) {
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            int i = parcel.readInt();
            this.c = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.d = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.e = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.h = parcel.readInt() == 1;
            this.i = parcel.readInt() == 1;
            this.j = parcel.readInt() == 1;
            this.g = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.c = savedState.c;
            this.a = savedState.a;
            this.b = savedState.b;
            this.d = savedState.d;
            this.e = savedState.e;
            this.f = savedState.f;
            this.h = savedState.h;
            this.i = savedState.i;
            this.j = savedState.j;
            this.g = savedState.g;
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.k();
        }
    }

    class b {
        int a;
        int b;
        boolean c;
        boolean d;
        boolean e;
        int[] f;

        b() {
            c();
        }

        void a() {
            this.b = this.c ? StaggeredGridLayoutManager.this.c.i() : StaggeredGridLayoutManager.this.c.n();
        }

        void b(int i) {
            if (this.c) {
                this.b = StaggeredGridLayoutManager.this.c.i() - i;
            } else {
                this.b = StaggeredGridLayoutManager.this.c.n() + i;
            }
        }

        void c() {
            this.a = -1;
            this.b = Integer.MIN_VALUE;
            this.c = false;
            this.d = false;
            this.e = false;
            int[] iArr = this.f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(d[] dVarArr) {
            int length = dVarArr.length;
            int[] iArr = this.f;
            if (iArr == null || iArr.length < length) {
                this.f = new int[StaggeredGridLayoutManager.this.b.length];
            }
            for (int i = 0; i < length; i++) {
                this.f[i] = dVarArr[i].u(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.r {
        d e;
        boolean f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int f() {
            d dVar = this.e;
            if (dVar == null) {
                return -1;
            }
            return dVar.e;
        }

        public boolean g() {
            return this.f;
        }

        public void h(boolean z) {
            this.f = z;
        }

        public c(int i, int i2) {
            super(i, i2);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    class d {
        ArrayList<View> a = new ArrayList<>();
        int b = Integer.MIN_VALUE;
        int c = Integer.MIN_VALUE;
        int d = 0;
        final int e;

        d(int i) {
            this.e = i;
        }

        void A(int i) {
            this.b = i;
            this.c = i;
        }

        void a(View view) {
            c cVarS = s(view);
            cVarS.e = this;
            this.a.add(view);
            this.c = Integer.MIN_VALUE;
            if (this.a.size() == 1) {
                this.b = Integer.MIN_VALUE;
            }
            if (cVarS.d() || cVarS.c()) {
                this.d += StaggeredGridLayoutManager.this.c.e(view);
            }
        }

        void b(boolean z, int i) {
            int iQ = z ? q(Integer.MIN_VALUE) : u(Integer.MIN_VALUE);
            e();
            if (iQ == Integer.MIN_VALUE) {
                return;
            }
            if (!z || iQ >= StaggeredGridLayoutManager.this.c.i()) {
                if (z || iQ <= StaggeredGridLayoutManager.this.c.n()) {
                    if (i != Integer.MIN_VALUE) {
                        iQ += i;
                    }
                    this.c = iQ;
                    this.b = iQ;
                }
            }
        }

        void c() {
            LazySpanLookup.FullSpanItem fullSpanItemF;
            ArrayList<View> arrayList = this.a;
            View view = arrayList.get(arrayList.size() - 1);
            c cVarS = s(view);
            this.c = StaggeredGridLayoutManager.this.c.d(view);
            if (cVarS.f && (fullSpanItemF = StaggeredGridLayoutManager.this.m.f(cVarS.b())) != null && fullSpanItemF.b == 1) {
                this.c += fullSpanItemF.a(this.e);
            }
        }

        void d() {
            LazySpanLookup.FullSpanItem fullSpanItemF;
            View view = this.a.get(0);
            c cVarS = s(view);
            this.b = StaggeredGridLayoutManager.this.c.g(view);
            if (cVarS.f && (fullSpanItemF = StaggeredGridLayoutManager.this.m.f(cVarS.b())) != null && fullSpanItemF.b == -1) {
                this.b -= fullSpanItemF.a(this.e);
            }
        }

        void e() {
            this.a.clear();
            v();
            this.d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.h ? n(this.a.size() - 1, -1, true) : n(0, this.a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.h ? m(this.a.size() - 1, -1, true) : m(0, this.a.size(), true);
        }

        public int h() {
            return StaggeredGridLayoutManager.this.h ? n(this.a.size() - 1, -1, false) : n(0, this.a.size(), false);
        }

        public int i() {
            return StaggeredGridLayoutManager.this.h ? n(0, this.a.size(), true) : n(this.a.size() - 1, -1, true);
        }

        public int j() {
            return StaggeredGridLayoutManager.this.h ? m(0, this.a.size(), true) : m(this.a.size() - 1, -1, true);
        }

        public int k() {
            return StaggeredGridLayoutManager.this.h ? n(0, this.a.size(), false) : n(this.a.size() - 1, -1, false);
        }

        int l(int i, int i2, boolean z, boolean z2, boolean z3) {
            int iN = StaggeredGridLayoutManager.this.c.n();
            int i3 = StaggeredGridLayoutManager.this.c.i();
            int i4 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.a.get(i);
                int iG = StaggeredGridLayoutManager.this.c.g(view);
                int iD = StaggeredGridLayoutManager.this.c.d(view);
                boolean z4 = false;
                boolean z10 = !z3 ? iG >= i3 : iG > i3;
                if (!z3 ? iD > iN : iD >= iN) {
                    z4 = true;
                }
                if (z10 && z4) {
                    if (z && z2) {
                        if (iG >= iN && iD <= i3) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (iG < iN || iD > i3) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    }
                }
                i += i4;
            }
            return -1;
        }

        int m(int i, int i2, boolean z) {
            return l(i, i2, false, false, z);
        }

        int n(int i, int i2, boolean z) {
            return l(i, i2, z, true, false);
        }

        public int o() {
            return this.d;
        }

        int p() {
            int i = this.c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            c();
            return this.c;
        }

        int q(int i) {
            int i2 = this.c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            c();
            return this.c;
        }

        public View r(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.a.size() - 1;
                while (size >= 0) {
                    View view2 = this.a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.h && staggeredGridLayoutManager.getPosition(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.h && staggeredGridLayoutManager2.getPosition(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.a.size();
            int i3 = 0;
            while (i3 < size2) {
                View view3 = this.a.get(i3);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.h && staggeredGridLayoutManager3.getPosition(view3) <= i) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.h && staggeredGridLayoutManager4.getPosition(view3) >= i) || !view3.hasFocusable()) {
                    break;
                }
                i3++;
                view = view3;
            }
            return view;
        }

        c s(View view) {
            return (c) view.getLayoutParams();
        }

        int t() {
            int i = this.b;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            d();
            return this.b;
        }

        int u(int i) {
            int i2 = this.b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            d();
            return this.b;
        }

        void v() {
            this.b = Integer.MIN_VALUE;
            this.c = Integer.MIN_VALUE;
        }

        void w(int i) {
            int i2 = this.b;
            if (i2 != Integer.MIN_VALUE) {
                this.b = i2 + i;
            }
            int i3 = this.c;
            if (i3 != Integer.MIN_VALUE) {
                this.c = i3 + i;
            }
        }

        void x() {
            int size = this.a.size();
            View viewRemove = this.a.remove(size - 1);
            c cVarS = s(viewRemove);
            cVarS.e = null;
            if (cVarS.d() || cVarS.c()) {
                this.d -= StaggeredGridLayoutManager.this.c.e(viewRemove);
            }
            if (size == 1) {
                this.b = Integer.MIN_VALUE;
            }
            this.c = Integer.MIN_VALUE;
        }

        void y() {
            View viewRemove = this.a.remove(0);
            c cVarS = s(viewRemove);
            cVarS.e = null;
            if (this.a.size() == 0) {
                this.c = Integer.MIN_VALUE;
            }
            if (cVarS.d() || cVarS.c()) {
                this.d -= StaggeredGridLayoutManager.this.c.e(viewRemove);
            }
            this.b = Integer.MIN_VALUE;
        }

        void z(View view) {
            c cVarS = s(view);
            cVarS.e = this;
            this.a.add(0, view);
            this.b = Integer.MIN_VALUE;
            if (this.a.size() == 1) {
                this.c = Integer.MIN_VALUE;
            }
            if (cVarS.d() || cVarS.c()) {
                this.d += StaggeredGridLayoutManager.this.c.e(view);
            }
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.q.d properties = RecyclerView.q.getProperties(context, attributeSet, i, i2);
        setOrientation(properties.a);
        X(properties.b);
        setReverseLayout(properties.c);
        this.g = new o();
        o();
    }

    private void A(RecyclerView.x xVar, RecyclerView.c0 c0Var, boolean z) {
        int iN;
        int iG = G(Preference.DEFAULT_ORDER);
        if (iG != Integer.MAX_VALUE && (iN = iG - this.c.n()) > 0) {
            int iScrollBy = iN - scrollBy(iN, xVar, c0Var);
            if (!z || iScrollBy <= 0) {
                return;
            }
            this.c.s(-iScrollBy);
        }
    }

    private int D(int i) {
        int iQ = this.b[0].q(i);
        for (int i2 = 1; i2 < this.a; i2++) {
            int iQ2 = this.b[i2].q(i);
            if (iQ2 > iQ) {
                iQ = iQ2;
            }
        }
        return iQ;
    }

    private int E(int i) {
        int iU = this.b[0].u(i);
        for (int i2 = 1; i2 < this.a; i2++) {
            int iU2 = this.b[i2].u(i);
            if (iU2 > iU) {
                iU = iU2;
            }
        }
        return iU;
    }

    private int F(int i) {
        int iQ = this.b[0].q(i);
        for (int i2 = 1; i2 < this.a; i2++) {
            int iQ2 = this.b[i2].q(i);
            if (iQ2 < iQ) {
                iQ = iQ2;
            }
        }
        return iQ;
    }

    private int G(int i) {
        int iU = this.b[0].u(i);
        for (int i2 = 1; i2 < this.a; i2++) {
            int iU2 = this.b[i2].u(i);
            if (iU2 < iU) {
                iU = iU2;
            }
        }
        return iU;
    }

    private d H(o oVar) {
        int i;
        int i2;
        int i3;
        if (O(oVar.e)) {
            i2 = this.a - 1;
            i = -1;
            i3 = -1;
        } else {
            i = this.a;
            i2 = 0;
            i3 = 1;
        }
        d dVar = null;
        if (oVar.e == 1) {
            int iN = this.c.n();
            int i4 = Preference.DEFAULT_ORDER;
            while (i2 != i) {
                d dVar2 = this.b[i2];
                int iQ = dVar2.q(iN);
                if (iQ < i4) {
                    dVar = dVar2;
                    i4 = iQ;
                }
                i2 += i3;
            }
            return dVar;
        }
        int i5 = this.c.i();
        int i10 = Integer.MIN_VALUE;
        while (i2 != i) {
            d dVar3 = this.b[i2];
            int iU = dVar3.u(i5);
            if (iU > i10) {
                dVar = dVar3;
                i10 = iU;
            }
            i2 += i3;
        }
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private void I(int i, int i2, int i3) {
        int i4;
        int i5;
        int iC;
        int iC2 = this.i ? C() : B();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            this.m.h(i5);
            if (i3 != 1) {
                this.m.j(i, i2);
            } else if (i3 != 2) {
                this.m.k(i, i2);
            } else if (i3 == 8) {
                this.m.k(i, 1);
                this.m.j(i2, 1);
            }
            if (i4 <= iC2) {
                return;
            }
            if (this.i) {
                iC = B();
            } else {
                iC = C();
            }
            if (i5 <= iC) {
                requestLayout();
            }
        }
        i4 = i + i2;
        i5 = i;
        this.m.h(i5);
        if (i3 != 1) {
            this.m.j(i, i2);
        } else if (i3 != 2) {
            this.m.k(i, i2);
        } else if (i3 == 8) {
            this.m.k(i, 1);
            this.m.j(i2, 1);
        }
        if (i4 <= iC2) {
            return;
        }
        if (this.i) {
            iC = B();
        } else {
            iC = C();
        }
        if (i5 <= iC) {
            requestLayout();
        }
    }

    private void L(View view, int i, int i2, boolean z) {
        calculateItemDecorationsForChild(view, this.s);
        c cVar = (c) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.s;
        int iF0 = f0(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.s;
        int iF1 = f0(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z ? shouldReMeasureChild(view, iF0, iF1, cVar) : shouldMeasureChild(view, iF0, iF1, cVar)) {
            view.measure(iF0, iF1);
        }
    }

    private void M(View view, c cVar, boolean z) {
        if (cVar.f) {
            if (this.e == 1) {
                L(view, this.r, RecyclerView.q.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z);
                return;
            } else {
                L(view, RecyclerView.q.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.r, z);
                return;
            }
        }
        if (this.e == 1) {
            L(view, RecyclerView.q.getChildMeasureSpec(this.f, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.q.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z);
        } else {
            L(view, RecyclerView.q.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.q.getChildMeasureSpec(this.f, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    private void N(RecyclerView.x xVar, RecyclerView.c0 c0Var, boolean z) {
        boolean z2;
        SavedState savedState;
        b bVar = this.t;
        if (!(this.q == null && this.k == -1) && c0Var.b() == 0) {
            removeAndRecycleAllViews(xVar);
            bVar.c();
            return;
        }
        boolean z3 = (bVar.e && this.k == -1 && this.q == null) ? false : true;
        if (z3) {
            bVar.c();
            if (this.q != null) {
                e(bVar);
            } else {
                resolveShouldLayoutReverse();
                bVar.c = this.i;
            }
            b0(c0Var, bVar);
            bVar.e = true;
        }
        if (this.q == null && this.k == -1 && (bVar.c != this.o || isLayoutRTL() != this.p)) {
            this.m.b();
            bVar.d = true;
        }
        if (getChildCount() > 0 && ((savedState = this.q) == null || savedState.c < 1)) {
            if (bVar.d) {
                for (int i = 0; i < this.a; i++) {
                    this.b[i].e();
                    int i2 = bVar.b;
                    if (i2 != Integer.MIN_VALUE) {
                        this.b[i].A(i2);
                    }
                }
            } else if (z3 || this.t.f == null) {
                for (int i3 = 0; i3 < this.a; i3++) {
                    this.b[i3].b(this.i, bVar.b);
                }
                this.t.d(this.b);
            } else {
                for (int i4 = 0; i4 < this.a; i4++) {
                    d dVar = this.b[i4];
                    dVar.e();
                    dVar.A(this.t.f[i4]);
                }
            }
        }
        detachAndScrapAttachedViews(xVar);
        this.g.a = false;
        this.u = false;
        d0(this.d.o());
        c0(bVar.a, c0Var);
        if (bVar.c) {
            W(-1);
            p(xVar, this.g, c0Var);
            W(1);
            o oVar = this.g;
            oVar.c = bVar.a + oVar.d;
            p(xVar, oVar, c0Var);
        } else {
            W(1);
            p(xVar, this.g, c0Var);
            W(-1);
            o oVar2 = this.g;
            oVar2.c = bVar.a + oVar2.d;
            p(xVar, oVar2, c0Var);
        }
        U();
        if (getChildCount() > 0) {
            if (this.i) {
                z(xVar, c0Var, true);
                A(xVar, c0Var, false);
            } else {
                A(xVar, c0Var, true);
                z(xVar, c0Var, false);
            }
        }
        if (z && !c0Var.e() && this.n != 0 && getChildCount() > 0 && (this.u || J() != null)) {
            removeCallbacks(this.x);
            z2 = k();
        }
        if (c0Var.e()) {
            this.t.c();
        }
        this.o = bVar.c;
        this.p = isLayoutRTL();
        if (z2) {
            this.t.c();
            N(xVar, c0Var, false);
        }
    }

    private boolean O(int i) {
        if (this.e == 0) {
            return (i == -1) != this.i;
        }
        return ((i == -1) == this.i) == isLayoutRTL();
    }

    private void Q(View view) {
        for (int i = this.a - 1; i >= 0; i--) {
            this.b[i].z(view);
        }
    }

    private void R(RecyclerView.x xVar, o oVar) {
        int iMin;
        if (!oVar.a || oVar.i) {
            return;
        }
        if (oVar.b == 0) {
            if (oVar.e == -1) {
                S(xVar, oVar.g);
                return;
            } else {
                T(xVar, oVar.f);
                return;
            }
        }
        if (oVar.e == -1) {
            int i = oVar.f;
            int iE = i - E(i);
            S(xVar, iE < 0 ? oVar.g : oVar.g - Math.min(iE, oVar.b));
        } else {
            int iF = F(oVar.g) - oVar.g;
            if (iF < 0) {
                iMin = oVar.f;
            } else {
                iMin = Math.min(iF, oVar.b) + oVar.f;
            }
            T(xVar, iMin);
        }
    }

    private void S(RecyclerView.x xVar, int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.c.g(childAt) < i || this.c.r(childAt) < i) {
                return;
            }
            c cVar = (c) childAt.getLayoutParams();
            if (cVar.f) {
                for (int i2 = 0; i2 < this.a; i2++) {
                    if (this.b[i2].a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.a; i3++) {
                    this.b[i3].x();
                }
            } else if (cVar.e.a.size() == 1) {
                return;
            } else {
                cVar.e.x();
            }
            removeAndRecycleView(childAt, xVar);
        }
    }

    private void T(RecyclerView.x xVar, int i) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.c.d(childAt) > i || this.c.q(childAt) > i) {
                return;
            }
            c cVar = (c) childAt.getLayoutParams();
            if (cVar.f) {
                for (int i2 = 0; i2 < this.a; i2++) {
                    if (this.b[i2].a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.a; i3++) {
                    this.b[i3].y();
                }
            } else if (cVar.e.a.size() == 1) {
                return;
            } else {
                cVar.e.y();
            }
            removeAndRecycleView(childAt, xVar);
        }
    }

    private void U() {
        if (this.d.l() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            float fE = this.d.e(childAt);
            if (fE >= fMax) {
                if (((c) childAt.getLayoutParams()).g()) {
                    fE = (fE * 1.0f) / this.a;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i2 = this.f;
        int iRound = Math.round(fMax * this.a);
        if (this.d.l() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.d.o());
        }
        d0(iRound);
        if (this.f == i2) {
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            c cVar = (c) childAt2.getLayoutParams();
            if (!cVar.f) {
                if (isLayoutRTL() && this.e == 1) {
                    int i4 = this.a;
                    int i5 = cVar.e.e;
                    childAt2.offsetLeftAndRight(((-((i4 - 1) - i5)) * this.f) - ((-((i4 - 1) - i5)) * i2));
                } else {
                    int i10 = cVar.e.e;
                    int i11 = this.f * i10;
                    int i12 = i10 * i2;
                    if (this.e == 1) {
                        childAt2.offsetLeftAndRight(i11 - i12);
                    } else {
                        childAt2.offsetTopAndBottom(i11 - i12);
                    }
                }
            }
        }
    }

    private void W(int i) {
        o oVar = this.g;
        oVar.e = i;
        oVar.d = this.i != (i == -1) ? -1 : 1;
    }

    private void Y(int i, int i2) {
        for (int i3 = 0; i3 < this.a; i3++) {
            if (!this.b[i3].a.isEmpty()) {
                e0(this.b[i3], i, i2);
            }
        }
    }

    private boolean Z(RecyclerView.c0 c0Var, b bVar) {
        bVar.a = this.o ? x(c0Var.b()) : r(c0Var.b());
        bVar.b = Integer.MIN_VALUE;
        return true;
    }

    private void c0(int i, RecyclerView.c0 c0Var) {
        int iO;
        int iO2;
        int iC;
        o oVar = this.g;
        boolean z = false;
        oVar.b = 0;
        oVar.c = i;
        if (!isSmoothScrolling() || (iC = c0Var.c()) == -1) {
            iO = 0;
            iO2 = 0;
        } else {
            if (this.i == (iC < i)) {
                iO = this.c.o();
                iO2 = 0;
            } else {
                iO2 = this.c.o();
                iO = 0;
            }
        }
        if (getClipToPadding()) {
            this.g.f = this.c.n() - iO2;
            this.g.g = this.c.i() + iO;
        } else {
            this.g.g = this.c.h() + iO;
            this.g.f = -iO2;
        }
        o oVar2 = this.g;
        oVar2.h = false;
        oVar2.a = true;
        if (this.c.l() == 0 && this.c.h() == 0) {
            z = true;
        }
        oVar2.i = z;
    }

    private int computeScrollExtent(RecyclerView.c0 c0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return x.a(c0Var, this.c, t(!this.v), s(!this.v), this, this.v);
    }

    private int computeScrollOffset(RecyclerView.c0 c0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return x.b(c0Var, this.c, t(!this.v), s(!this.v), this, this.v, this.i);
    }

    private int computeScrollRange(RecyclerView.c0 c0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return x.c(c0Var, this.c, t(!this.v), s(!this.v), this, this.v);
    }

    private int convertFocusDirectionToLayoutDirection(int i) {
        if (i == 1) {
            return (this.e != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.e != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i == 17) {
            return this.e == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.e == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.e == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.e == 0 ? 1 : Integer.MIN_VALUE;
    }

    private void d(View view) {
        for (int i = this.a - 1; i >= 0; i--) {
            this.b[i].a(view);
        }
    }

    private void e(b bVar) {
        SavedState savedState = this.q;
        int i = savedState.c;
        if (i > 0) {
            if (i == this.a) {
                for (int i2 = 0; i2 < this.a; i2++) {
                    this.b[i2].e();
                    SavedState savedState2 = this.q;
                    int i3 = savedState2.d[i2];
                    if (i3 != Integer.MIN_VALUE) {
                        i3 += savedState2.i ? this.c.i() : this.c.n();
                    }
                    this.b[i2].A(i3);
                }
            } else {
                savedState.b();
                SavedState savedState3 = this.q;
                savedState3.a = savedState3.b;
            }
        }
        SavedState savedState4 = this.q;
        this.p = savedState4.j;
        setReverseLayout(savedState4.h);
        resolveShouldLayoutReverse();
        SavedState savedState5 = this.q;
        int i4 = savedState5.a;
        if (i4 != -1) {
            this.k = i4;
            bVar.c = savedState5.i;
        } else {
            bVar.c = this.i;
        }
        if (savedState5.e > 1) {
            LazySpanLookup lazySpanLookup = this.m;
            lazySpanLookup.a = savedState5.f;
            lazySpanLookup.b = savedState5.g;
        }
    }

    private void e0(d dVar, int i, int i2) {
        int iO = dVar.o();
        if (i == -1) {
            if (dVar.t() + iO <= i2) {
                this.j.set(dVar.e, false);
            }
        } else if (dVar.p() - iO >= i2) {
            this.j.set(dVar.e, false);
        }
    }

    private int f0(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    private void i(View view, c cVar, o oVar) {
        if (oVar.e == 1) {
            if (cVar.f) {
                d(view);
                return;
            } else {
                cVar.e.a(view);
                return;
            }
        }
        if (cVar.f) {
            Q(view);
        } else {
            cVar.e.z(view);
        }
    }

    private int j(int i) {
        if (getChildCount() == 0) {
            return this.i ? 1 : -1;
        }
        return (i < B()) != this.i ? -1 : 1;
    }

    private boolean l(d dVar) {
        boolean z;
        if (!this.i) {
            if (dVar.t() > this.c.n()) {
                z = dVar.s(dVar.a.get(0)).f;
                return !z;
            }
            return false;
        }
        if (dVar.p() < this.c.i()) {
            ArrayList<View> arrayList = dVar.a;
            z = dVar.s(arrayList.get(arrayList.size() - 1)).f;
            return !z;
        }
        return false;
    }

    private LazySpanLookup.FullSpanItem m(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.c = new int[this.a];
        for (int i2 = 0; i2 < this.a; i2++) {
            fullSpanItem.c[i2] = i - this.b[i2].q(i);
        }
        return fullSpanItem;
    }

    private LazySpanLookup.FullSpanItem n(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.c = new int[this.a];
        for (int i2 = 0; i2 < this.a; i2++) {
            fullSpanItem.c[i2] = this.b[i2].u(i) - i;
        }
        return fullSpanItem;
    }

    private void o() {
        this.c = u.b(this, this.e);
        this.d = u.b(this, 1 - this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$q, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    private int p(RecyclerView.x xVar, o oVar, RecyclerView.c0 c0Var) {
        int i;
        int iD;
        d dVarH;
        int iG;
        int iE;
        int iN;
        int iE2;
        ?? r0;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r10 = 0;
        staggeredGridLayoutManager.j.set(0, staggeredGridLayoutManager.a, true);
        if (staggeredGridLayoutManager.g.i) {
            i = oVar.e == 1 ? Preference.DEFAULT_ORDER : Integer.MIN_VALUE;
        } else {
            i = oVar.e == 1 ? oVar.g + oVar.b : oVar.f - oVar.b;
        }
        int i2 = i;
        staggeredGridLayoutManager.Y(oVar.e, i2);
        int i3 = staggeredGridLayoutManager.i ? staggeredGridLayoutManager.c.i() : staggeredGridLayoutManager.c.n();
        boolean z = false;
        ?? r1 = staggeredGridLayoutManager;
        while (oVar.a(c0Var) && (r1.g.i || !r1.j.isEmpty())) {
            View viewB = oVar.b(xVar);
            c cVar = (c) viewB.getLayoutParams();
            int iB = cVar.b();
            int iG2 = r1.m.g(iB);
            ?? r5 = iG2 == -1 ? 1 : r10;
            if (r5 != 0) {
                dVarH = cVar.f ? r1.b[r10] : r1.H(oVar);
                r1.m.n(iB, dVarH);
            } else {
                dVarH = r1.b[iG2];
            }
            d dVar = dVarH;
            cVar.e = dVar;
            if (oVar.e == 1) {
                r1.addView(viewB);
            } else {
                r1.addView(viewB, r10);
            }
            r1.M(viewB, cVar, r10);
            if (oVar.e == 1) {
                iE = cVar.f ? r1.D(i3) : dVar.q(i3);
                iG = r1.c.e(viewB) + iE;
                if (r5 != 0 && cVar.f) {
                    LazySpanLookup.FullSpanItem fullSpanItemM = r1.m(iE);
                    fullSpanItemM.b = -1;
                    fullSpanItemM.a = iB;
                    r1.m.a(fullSpanItemM);
                }
            } else {
                iG = cVar.f ? r1.G(i3) : dVar.u(i3);
                iE = iG - r1.c.e(viewB);
                if (r5 != 0 && cVar.f) {
                    LazySpanLookup.FullSpanItem fullSpanItemN = r1.n(iG);
                    fullSpanItemN.b = 1;
                    fullSpanItemN.a = iB;
                    r1.m.a(fullSpanItemN);
                }
            }
            if (cVar.f && oVar.d == -1) {
                if (r5 != 0) {
                    r1.u = true;
                } else {
                    if (!(oVar.e == 1 ? r1.g() : r1.h())) {
                        LazySpanLookup.FullSpanItem fullSpanItemF = r1.m.f(iB);
                        if (fullSpanItemF != null) {
                            fullSpanItemF.d = true;
                        }
                        r1.u = true;
                    }
                }
            }
            r1.i(viewB, cVar, oVar);
            if (r1.isLayoutRTL() && r1.e == 1) {
                iE2 = cVar.f ? r1.d.i() : r1.d.i() - (((r1.a - 1) - dVar.e) * r1.f);
                iN = iE2 - r1.d.e(viewB);
            } else {
                iN = cVar.f ? r1.d.n() : (dVar.e * r1.f) + r1.d.n();
                iE2 = r1.d.e(viewB) + iN;
            }
            int i4 = iE2;
            int i5 = iN;
            if (r1.e == 1) {
                r1.layoutDecoratedWithMargins(viewB, i5, iE, i4, iG);
                r0 = this;
            } else {
                r1.layoutDecoratedWithMargins(viewB, iE, i5, iG, i4);
                r0 = r1;
            }
            if (cVar.f) {
                r0.Y(r0.g.e, i2);
            } else {
                r0.e0(dVar, r0.g.e, i2);
            }
            r0.R(xVar, r0.g);
            if (r0.g.h && viewB.hasFocusable()) {
                if (cVar.f) {
                    r0.j.clear();
                } else {
                    r0.j.set(dVar.e, false);
                }
            }
            z = true;
            r10 = 0;
            r1 = r0;
        }
        if (!z) {
            r1.R(xVar, r1.g);
        }
        if (r1.g.e == -1) {
            iD = r1.c.n() - r1.G(r1.c.n());
        } else {
            iD = r1.D(r1.c.i()) - r1.c.i();
        }
        if (iD > 0) {
            return Math.min(oVar.b, iD);
        }
        return 0;
    }

    private int r(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int position = getPosition(getChildAt(i2));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    private void resolveShouldLayoutReverse() {
        if (this.e == 1 || !isLayoutRTL()) {
            this.i = this.h;
        } else {
            this.i = !this.h;
        }
    }

    private int x(int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    private void z(RecyclerView.x xVar, RecyclerView.c0 c0Var, boolean z) {
        int i;
        int iD = D(Integer.MIN_VALUE);
        if (iD != Integer.MIN_VALUE && (i = this.c.i() - iD) > 0) {
            int i2 = i - (-scrollBy(-i, xVar, c0Var));
            if (!z || i2 <= 0) {
                return;
            }
            this.c.s(i2);
        }
    }

    int B() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    int C() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    View J() {
        int i;
        View childAt;
        int iG;
        int iG2;
        boolean z;
        boolean z2;
        int iD;
        int iD2;
        int childCount = getChildCount();
        int i2 = childCount - 1;
        BitSet bitSet = new BitSet(this.a);
        bitSet.set(0, this.a, true);
        byte b2 = (this.e == 1 && isLayoutRTL()) ? (byte) 1 : (byte) -1;
        if (this.i) {
            childCount = -1;
        } else {
            i2 = 0;
        }
        int i3 = i2 < childCount ? 1 : -1;
        while (i2 != childCount) {
            View childAt2 = getChildAt(i2);
            c cVar = (c) childAt2.getLayoutParams();
            if (!bitSet.get(cVar.e.e)) {
                if (!cVar.f && (i = i2 + i3) != childCount) {
                    childAt = getChildAt(i);
                    if (this.i) {
                        iD = this.c.d(childAt2);
                        iD2 = this.c.d(childAt);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (cVar.e.e - ((c) childAt.getLayoutParams()).e.e < 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (b2 < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z != z2) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = this.c.g(childAt2);
                        iG2 = this.c.g(childAt);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (cVar.e.e - ((c) childAt.getLayoutParams()).e.e < 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (b2 < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z != z2) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i2 += i3;
            } else if (!l(cVar.e)) {
                bitSet.clear(cVar.e.e);
                if (!cVar.f) {
                    childAt = getChildAt(i);
                    if (this.i) {
                        iD = this.c.d(childAt2);
                        iD2 = this.c.d(childAt);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (cVar.e.e - ((c) childAt.getLayoutParams()).e.e < 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (b2 < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z != z2) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = this.c.g(childAt2);
                        iG2 = this.c.g(childAt);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (cVar.e.e - ((c) childAt.getLayoutParams()).e.e < 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (b2 < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z != z2) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i2 += i3;
            }
            return childAt2;
        }
        return null;
    }

    public void K() {
        this.m.b();
        requestLayout();
    }

    void P(int i, RecyclerView.c0 c0Var) {
        int iB;
        int i2;
        if (i > 0) {
            iB = C();
            i2 = 1;
        } else {
            iB = B();
            i2 = -1;
        }
        this.g.a = true;
        c0(iB, c0Var);
        W(i2);
        o oVar = this.g;
        oVar.c = iB + oVar.d;
        oVar.b = Math.abs(i);
    }

    public void V(int i) {
        assertNotInLayoutOrScroll(null);
        if (i == this.n) {
            return;
        }
        if (i != 0 && i != 2) {
            throw new IllegalArgumentException("invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS");
        }
        this.n = i;
        requestLayout();
    }

    public void X(int i) {
        assertNotInLayoutOrScroll(null);
        if (i != this.a) {
            K();
            this.a = i;
            this.j = new BitSet(this.a);
            this.b = new d[this.a];
            for (int i2 = 0; i2 < this.a; i2++) {
                this.b[i2] = new d(i2);
            }
            requestLayout();
        }
    }

    boolean a0(RecyclerView.c0 c0Var, b bVar) {
        int i;
        if (!c0Var.e() && (i = this.k) != -1) {
            if (i >= 0 && i < c0Var.b()) {
                SavedState savedState = this.q;
                if (savedState == null || savedState.a == -1 || savedState.c < 1) {
                    View viewFindViewByPosition = findViewByPosition(this.k);
                    if (viewFindViewByPosition != null) {
                        bVar.a = this.i ? C() : B();
                        if (this.l != Integer.MIN_VALUE) {
                            if (bVar.c) {
                                bVar.b = (this.c.i() - this.l) - this.c.d(viewFindViewByPosition);
                            } else {
                                bVar.b = (this.c.n() + this.l) - this.c.g(viewFindViewByPosition);
                            }
                            return true;
                        }
                        if (this.c.e(viewFindViewByPosition) > this.c.o()) {
                            bVar.b = bVar.c ? this.c.i() : this.c.n();
                            return true;
                        }
                        int iG = this.c.g(viewFindViewByPosition) - this.c.n();
                        if (iG < 0) {
                            bVar.b = -iG;
                            return true;
                        }
                        int i2 = this.c.i() - this.c.d(viewFindViewByPosition);
                        if (i2 < 0) {
                            bVar.b = i2;
                            return true;
                        }
                        bVar.b = Integer.MIN_VALUE;
                    } else {
                        int i3 = this.k;
                        bVar.a = i3;
                        int i4 = this.l;
                        if (i4 == Integer.MIN_VALUE) {
                            bVar.c = j(i3) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i4);
                        }
                        bVar.d = true;
                    }
                } else {
                    bVar.b = Integer.MIN_VALUE;
                    bVar.a = this.k;
                }
                return true;
            }
            this.k = -1;
            this.l = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void assertNotInLayoutOrScroll(String str) {
        if (this.q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    void b0(RecyclerView.c0 c0Var, b bVar) {
        if (a0(c0Var, bVar) || Z(c0Var, bVar)) {
            return;
        }
        bVar.a();
        bVar.a = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean canScrollHorizontally() {
        return this.e == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean canScrollVertically() {
        return this.e == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean checkLayoutParams(RecyclerView.r rVar) {
        return rVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.c0 c0Var, RecyclerView.q.c cVar) {
        int iQ;
        int iU;
        if (this.e != 0) {
            i = i2;
        }
        if (getChildCount() == 0 || i == 0) {
            return;
        }
        P(i, c0Var);
        int[] iArr = this.w;
        if (iArr == null || iArr.length < this.a) {
            this.w = new int[this.a];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.a; i4++) {
            o oVar = this.g;
            if (oVar.d == -1) {
                iQ = oVar.f;
                iU = this.b[i4].u(iQ);
            } else {
                iQ = this.b[i4].q(oVar.g);
                iU = this.g.g;
            }
            int i5 = iQ - iU;
            if (i5 >= 0) {
                this.w[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.w, 0, i3);
        for (int i10 = 0; i10 < i3 && this.g.a(c0Var); i10++) {
            cVar.a(this.g.c, this.w[i10]);
            o oVar2 = this.g;
            oVar2.c += oVar2.d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int computeHorizontalScrollExtent(RecyclerView.c0 c0Var) {
        return computeScrollExtent(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int computeHorizontalScrollOffset(RecyclerView.c0 c0Var) {
        return computeScrollOffset(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int computeHorizontalScrollRange(RecyclerView.c0 c0Var) {
        return computeScrollRange(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.b0.b
    public PointF computeScrollVectorForPosition(int i) {
        int iJ = j(i);
        PointF pointF = new PointF();
        if (iJ == 0) {
            return null;
        }
        if (this.e == 0) {
            pointF.x = iJ;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iJ;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int computeVerticalScrollExtent(RecyclerView.c0 c0Var) {
        return computeScrollExtent(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int computeVerticalScrollOffset(RecyclerView.c0 c0Var) {
        return computeScrollOffset(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int computeVerticalScrollRange(RecyclerView.c0 c0Var) {
        return computeScrollRange(c0Var);
    }

    void d0(int i) {
        this.f = i / this.a;
        this.r = View.MeasureSpec.makeMeasureSpec(i, this.d.l());
    }

    boolean g() {
        int iQ = this.b[0].q(Integer.MIN_VALUE);
        for (int i = 1; i < this.a; i++) {
            if (this.b[i].q(Integer.MIN_VALUE) != iQ) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r generateDefaultLayoutParams() {
        return this.e == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int getColumnCountForAccessibility(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (this.e == 1) {
            return Math.min(this.a, c0Var.b());
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int getRowCountForAccessibility(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (this.e == 0) {
            return Math.min(this.a, c0Var.b());
        }
        return -1;
    }

    boolean h() {
        int iU = this.b[0].u(Integer.MIN_VALUE);
        for (int i = 1; i < this.a; i++) {
            if (this.b[i].u(Integer.MIN_VALUE) != iU) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean isAutoMeasureEnabled() {
        return this.n != 0;
    }

    boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean isLayoutReversed() {
        return this.h;
    }

    boolean k() {
        int iB;
        int iC;
        if (getChildCount() == 0 || this.n == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.i) {
            iB = C();
            iC = B();
        } else {
            iB = B();
            iC = C();
        }
        if (iB == 0 && J() != null) {
            this.m.b();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.u) {
            return false;
        }
        int i = this.i ? -1 : 1;
        int i2 = iC + 1;
        LazySpanLookup.FullSpanItem fullSpanItemE = this.m.e(iB, i2, i, true);
        if (fullSpanItemE == null) {
            this.u = false;
            this.m.d(i2);
            return false;
        }
        LazySpanLookup.FullSpanItem fullSpanItemE2 = this.m.e(iB, fullSpanItemE.a, i * (-1), true);
        if (fullSpanItemE2 == null) {
            this.m.d(fullSpanItemE.a);
        } else {
            this.m.d(fullSpanItemE2.a + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        for (int i2 = 0; i2 < this.a; i2++) {
            this.b[i2].w(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        for (int i2 = 0; i2 < this.a; i2++) {
            this.b[i2].w(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onAdapterChanged(RecyclerView.h hVar, RecyclerView.h hVar2) {
        this.m.b();
        for (int i = 0; i < this.a; i++) {
            this.b[i].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.x xVar) {
        super.onDetachedFromWindow(recyclerView, xVar);
        removeCallbacks(this.x);
        for (int i = 0; i < this.a; i++) {
            this.b[i].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public View onFocusSearchFailed(View view, int i, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        View viewFindContainingItemView;
        View viewR;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        resolveShouldLayoutReverse();
        int iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i);
        if (iConvertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewFindContainingItemView.getLayoutParams();
        boolean z = cVar.f;
        d dVar = cVar.e;
        int iC = iConvertFocusDirectionToLayoutDirection == 1 ? C() : B();
        c0(iC, c0Var);
        W(iConvertFocusDirectionToLayoutDirection);
        o oVar = this.g;
        oVar.c = oVar.d + iC;
        oVar.b = (int) (this.c.o() * 0.33333334f);
        o oVar2 = this.g;
        oVar2.h = true;
        oVar2.a = false;
        p(xVar, oVar2, c0Var);
        this.o = this.i;
        if (!z && (viewR = dVar.r(iC, iConvertFocusDirectionToLayoutDirection)) != null && viewR != viewFindContainingItemView) {
            return viewR;
        }
        if (O(iConvertFocusDirectionToLayoutDirection)) {
            for (int i2 = this.a - 1; i2 >= 0; i2--) {
                View viewR2 = this.b[i2].r(iC, iConvertFocusDirectionToLayoutDirection);
                if (viewR2 != null && viewR2 != viewFindContainingItemView) {
                    return viewR2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.a; i3++) {
                View viewR3 = this.b[i3].r(iC, iConvertFocusDirectionToLayoutDirection);
                if (viewR3 != null && viewR3 != viewFindContainingItemView) {
                    return viewR3;
                }
            }
        }
        boolean z2 = (this.h ^ true) == (iConvertFocusDirectionToLayoutDirection == -1);
        if (!z) {
            View viewFindViewByPosition = findViewByPosition(z2 ? dVar.g() : dVar.j());
            if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
                return viewFindViewByPosition;
            }
        }
        if (O(iConvertFocusDirectionToLayoutDirection)) {
            for (int i4 = this.a - 1; i4 >= 0; i4--) {
                if (i4 != dVar.e) {
                    View viewFindViewByPosition2 = findViewByPosition(z2 ? this.b[i4].g() : this.b[i4].j());
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.a; i5++) {
                View viewFindViewByPosition3 = findViewByPosition(z2 ? this.b[i5].g() : this.b[i5].j());
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewT = t(false);
            View viewS = s(false);
            if (viewT == null || viewS == null) {
                return;
            }
            int position = getPosition(viewT);
            int position2 = getPosition(viewS);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onInitializeAccessibilityNodeInfo(RecyclerView.x xVar, RecyclerView.c0 c0Var, y4.j jVar) {
        super.onInitializeAccessibilityNodeInfo(xVar, c0Var, jVar);
        jVar.q0("androidx.recyclerview.widget.StaggeredGridLayoutManager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.x xVar, RecyclerView.c0 c0Var, View view, y4.j jVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, jVar);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.e == 0) {
            jVar.t0(y4.j.h.a(cVar.f(), cVar.f ? this.a : 1, -1, -1, false, false));
        } else {
            jVar.t0(y4.j.h.a(-1, -1, cVar.f(), cVar.f ? this.a : 1, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        I(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onItemsChanged(RecyclerView recyclerView) {
        this.m.b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        I(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        I(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        I(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onLayoutChildren(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        N(xVar, c0Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onLayoutCompleted(RecyclerView.c0 c0Var) {
        super.onLayoutCompleted(c0Var);
        this.k = -1;
        this.l = Integer.MIN_VALUE;
        this.q = null;
        this.t.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.q = savedState;
            if (this.k != -1) {
                savedState.a();
                this.q.b();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public Parcelable onSaveInstanceState() {
        int iU;
        int iN;
        int[] iArr;
        if (this.q != null) {
            return new SavedState(this.q);
        }
        SavedState savedState = new SavedState();
        savedState.h = this.h;
        savedState.i = this.o;
        savedState.j = this.p;
        LazySpanLookup lazySpanLookup = this.m;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.a) == null) {
            savedState.e = 0;
        } else {
            savedState.f = iArr;
            savedState.e = iArr.length;
            savedState.g = lazySpanLookup.b;
        }
        if (getChildCount() <= 0) {
            savedState.a = -1;
            savedState.b = -1;
            savedState.c = 0;
            return savedState;
        }
        savedState.a = this.o ? C() : B();
        savedState.b = u();
        int i = this.a;
        savedState.c = i;
        savedState.d = new int[i];
        for (int i2 = 0; i2 < this.a; i2++) {
            if (this.o) {
                iU = this.b[i2].q(Integer.MIN_VALUE);
                if (iU != Integer.MIN_VALUE) {
                    iN = this.c.i();
                    iU -= iN;
                }
            } else {
                iU = this.b[i2].u(Integer.MIN_VALUE);
                if (iU != Integer.MIN_VALUE) {
                    iN = this.c.n();
                    iU -= iN;
                }
            }
            savedState.d[i2] = iU;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(int i) {
        if (i == 0) {
            k();
        }
    }

    public int[] q(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.a];
        } else if (iArr.length < this.a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.a; i++) {
            iArr[i] = this.b[i].f();
        }
        return iArr;
    }

    View s(boolean z) {
        int iN = this.c.n();
        int i = this.c.i();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iG = this.c.g(childAt);
            int iD = this.c.d(childAt);
            if (iD > iN && iG < i) {
                if (iD <= i || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    int scrollBy(int i, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        P(i, c0Var);
        int iP = p(xVar, this.g, c0Var);
        if (this.g.b >= iP) {
            i = i < 0 ? -iP : iP;
        }
        this.c.s(-i);
        this.o = this.i;
        o oVar = this.g;
        oVar.b = 0;
        R(xVar, oVar);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int scrollHorizontallyBy(int i, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        return scrollBy(i, xVar, c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void scrollToPosition(int i) {
        SavedState savedState = this.q;
        if (savedState != null && savedState.a != i) {
            savedState.a();
        }
        this.k = i;
        this.l = Integer.MIN_VALUE;
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i, int i2) {
        SavedState savedState = this.q;
        if (savedState != null) {
            savedState.a();
        }
        this.k = i;
        this.l = i2;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int scrollVerticallyBy(int i, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        return scrollBy(i, xVar, c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.e == 1) {
            iChooseSize2 = RecyclerView.q.chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = RecyclerView.q.chooseSize(i, (this.f * this.a) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.q.chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = RecyclerView.q.chooseSize(i2, (this.f * this.a) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    public void setOrientation(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i == this.e) {
            return;
        }
        this.e = i;
        u uVar = this.c;
        this.c = this.d;
        this.d = uVar;
        requestLayout();
    }

    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.q;
        if (savedState != null && savedState.h != z) {
            savedState.h = z;
        }
        this.h = z;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.c0 c0Var, int i) {
        p pVar = new p(recyclerView.getContext());
        pVar.setTargetPosition(i);
        startSmoothScroll(pVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean supportsPredictiveItemAnimations() {
        return this.q == null;
    }

    View t(boolean z) {
        int iN = this.c.n();
        int i = this.c.i();
        int childCount = getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int iG = this.c.g(childAt);
            if (this.c.d(childAt) > iN && iG < i) {
                if (iG >= iN || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    int u() {
        View viewS = this.i ? s(true) : t(true);
        if (viewS == null) {
            return -1;
        }
        return getPosition(viewS);
    }

    public int[] v(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.a];
        } else if (iArr.length < this.a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.a; i++) {
            iArr[i] = this.b[i].h();
        }
        return iArr;
    }

    public int[] w(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.a];
        } else if (iArr.length < this.a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.a; i++) {
            iArr[i] = this.b[i].i();
        }
        return iArr;
    }

    public int[] y(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.a];
        } else if (iArr.length < this.a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.a; i++) {
            iArr[i] = this.b[i].k();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    static class LazySpanLookup {
        int[] a;
        List<FullSpanItem> b;

        LazySpanLookup() {
        }

        private int i(int i) {
            if (this.b == null) {
                return -1;
            }
            FullSpanItem fullSpanItemF = f(i);
            if (fullSpanItemF != null) {
                this.b.remove(fullSpanItemF);
            }
            int size = this.b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                if (this.b.get(i2).a >= i) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = this.b.get(i2);
            this.b.remove(i2);
            return fullSpanItem.a;
        }

        private void l(int i, int i2) {
            List<FullSpanItem> list = this.b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.b.get(size);
                int i3 = fullSpanItem.a;
                if (i3 >= i) {
                    fullSpanItem.a = i3 + i2;
                }
            }
        }

        private void m(int i, int i2) {
            List<FullSpanItem> list = this.b;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.b.get(size);
                int i4 = fullSpanItem.a;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.b.remove(size);
                    } else {
                        fullSpanItem.a = i4 - i2;
                    }
                }
            }
        }

        public void a(FullSpanItem fullSpanItem) {
            if (this.b == null) {
                this.b = new ArrayList();
            }
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                FullSpanItem fullSpanItem2 = this.b.get(i);
                if (fullSpanItem2.a == fullSpanItem.a) {
                    this.b.remove(i);
                }
                if (fullSpanItem2.a >= fullSpanItem.a) {
                    this.b.add(i, fullSpanItem);
                    return;
                }
            }
            this.b.add(fullSpanItem);
        }

        void b() {
            int[] iArr = this.a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.b = null;
        }

        void c(int i) {
            int[] iArr = this.a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int[] iArr3 = new int[o(i)];
                this.a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i) {
            List<FullSpanItem> list = this.b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.b.get(size).a >= i) {
                        this.b.remove(size);
                    }
                }
            }
            return h(i);
        }

        public FullSpanItem e(int i, int i2, int i3, boolean z) {
            List<FullSpanItem> list = this.b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                FullSpanItem fullSpanItem = this.b.get(i4);
                int i5 = fullSpanItem.a;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || fullSpanItem.b == i3 || (z && fullSpanItem.d))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public FullSpanItem f(int i) {
            List<FullSpanItem> list = this.b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.b.get(size);
                if (fullSpanItem.a == i) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        int g(int i) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        int h(int i) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int i2 = i(i);
            if (i2 == -1) {
                int[] iArr2 = this.a;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.a.length;
            }
            int iMin = Math.min(i2 + 1, this.a.length);
            Arrays.fill(this.a, i, iMin, -1);
            return iMin;
        }

        void j(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            c(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.a, i, i3, -1);
            l(i, i2);
        }

        void k(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            c(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.a;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            m(i, i2);
        }

        void n(int i, d dVar) {
            c(i);
            this.a[i] = dVar.e;
        }

        int o(int i) {
            int length = this.a.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        @SuppressLint({"BanParcelableUsage"})
        static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new a();
            int a;
            int b;
            int[] c;
            boolean d;

            class a implements Parcelable.Creator<FullSpanItem> {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i) {
                    return new FullSpanItem[i];
                }
            }

            FullSpanItem(Parcel parcel) {
                this.a = parcel.readInt();
                this.b = parcel.readInt();
                this.d = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i) {
                int[] iArr = this.c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.a + ", mGapDir=" + this.b + ", mHasUnwantedGapAfter=" + this.d + ", mGapPerSpan=" + Arrays.toString(this.c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.a);
                parcel.writeInt(this.b);
                parcel.writeInt(this.d ? 1 : 0);
                int[] iArr = this.c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.c);
                }
            }

            FullSpanItem() {
            }
        }
    }

    public StaggeredGridLayoutManager(int i, int i2) {
        this.e = i2;
        X(i);
        this.g = new o();
        o();
    }
}
