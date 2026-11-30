package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class GridLayoutManager extends LinearLayoutManager {
    private static final Set<Integer> m = Collections.unmodifiableSet(new HashSet(Arrays.asList(17, 66, 33, 130)));
    boolean a;
    int b;
    int[] c;
    View[] d;
    final SparseIntArray e;
    final SparseIntArray f;
    d g;
    final Rect h;
    private boolean i;
    private int j;
    int k;
    int l;

    private static class a {
        static boolean a(View view) {
            return view.isAccessibilityFocused();
        }
    }

    public static final class b extends d {
        @Override // androidx.recyclerview.widget.GridLayoutManager.d
        public int getSpanIndex(int i, int i2) {
            return i % i2;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.d
        public int getSpanSize(int i) {
            return 1;
        }
    }

    public static abstract class d {
        final SparseIntArray mSpanIndexCache = new SparseIntArray();
        final SparseIntArray mSpanGroupIndexCache = new SparseIntArray();
        private boolean mCacheSpanIndices = false;
        private boolean mCacheSpanGroupIndices = false;

        static int findFirstKeyLessThan(SparseIntArray sparseIntArray, int i) {
            int size = sparseIntArray.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (sparseIntArray.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i4);
        }

        int getCachedSpanGroupIndex(int i, int i2) {
            if (!this.mCacheSpanGroupIndices) {
                return getSpanGroupIndex(i, i2);
            }
            int i3 = this.mSpanGroupIndexCache.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int spanGroupIndex = getSpanGroupIndex(i, i2);
            this.mSpanGroupIndexCache.put(i, spanGroupIndex);
            return spanGroupIndex;
        }

        int getCachedSpanIndex(int i, int i2) {
            if (!this.mCacheSpanIndices) {
                return getSpanIndex(i, i2);
            }
            int i3 = this.mSpanIndexCache.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int spanIndex = getSpanIndex(i, i2);
            this.mSpanIndexCache.put(i, spanIndex);
            return spanIndex;
        }

        public int getSpanGroupIndex(int i, int i2) {
            int i3;
            int i4;
            int cachedSpanIndex;
            int iFindFirstKeyLessThan;
            if (!this.mCacheSpanGroupIndices || (iFindFirstKeyLessThan = findFirstKeyLessThan(this.mSpanGroupIndexCache, i)) == -1) {
                i3 = 0;
                i4 = 0;
                cachedSpanIndex = 0;
            } else {
                i3 = this.mSpanGroupIndexCache.get(iFindFirstKeyLessThan);
                i4 = iFindFirstKeyLessThan + 1;
                cachedSpanIndex = getCachedSpanIndex(iFindFirstKeyLessThan, i2) + getSpanSize(iFindFirstKeyLessThan);
                if (cachedSpanIndex == i2) {
                    i3++;
                    cachedSpanIndex = 0;
                }
            }
            int spanSize = getSpanSize(i);
            while (i4 < i) {
                int spanSize2 = getSpanSize(i4);
                cachedSpanIndex += spanSize2;
                if (cachedSpanIndex == i2) {
                    i3++;
                    cachedSpanIndex = 0;
                } else if (cachedSpanIndex > i2) {
                    i3++;
                    cachedSpanIndex = spanSize2;
                }
                i4++;
            }
            return cachedSpanIndex + spanSize > i2 ? i3 + 1 : i3;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0024  */
        /* JADX WARN: Code duplicated, block: B:14:0x002b  */
        /* JADX WARN: Code duplicated, block: B:15:0x002d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x002f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public int getSpanIndex(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.getSpanSize(r6)
                r1 = 0
                if (r0 != r7) goto L8
                return r1
            L8:
                boolean r2 = r5.mCacheSpanIndices
                if (r2 == 0) goto L20
                android.util.SparseIntArray r2 = r5.mSpanIndexCache
                int r2 = findFirstKeyLessThan(r2, r6)
                if (r2 < 0) goto L20
                android.util.SparseIntArray r3 = r5.mSpanIndexCache
                int r3 = r3.get(r2)
                int r4 = r5.getSpanSize(r2)
                int r3 = r3 + r4
                goto L30
            L20:
                r2 = r1
                r3 = r2
            L22:
                if (r2 >= r6) goto L33
                int r4 = r5.getSpanSize(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L2d
                r3 = r1
                goto L30
            L2d:
                if (r3 <= r7) goto L30
                r3 = r4
            L30:
                int r2 = r2 + 1
                goto L22
            L33:
                int r0 = r0 + r3
                if (r0 > r7) goto L37
                return r3
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.d.getSpanIndex(int, int):int");
        }

        public abstract int getSpanSize(int i);

        public void invalidateSpanGroupIndexCache() {
            this.mSpanGroupIndexCache.clear();
        }

        public void invalidateSpanIndexCache() {
            this.mSpanIndexCache.clear();
        }

        public boolean isSpanGroupIndexCacheEnabled() {
            return this.mCacheSpanGroupIndices;
        }

        public boolean isSpanIndexCacheEnabled() {
            return this.mCacheSpanIndices;
        }

        public void setSpanGroupIndexCacheEnabled(boolean z) {
            if (!z) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanGroupIndices = z;
        }

        public void setSpanIndexCacheEnabled(boolean z) {
            if (!z) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanIndices = z;
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = false;
        this.b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new b();
        this.h = new Rect();
        this.j = -1;
        this.k = -1;
        this.l = -1;
        I(RecyclerView.q.getProperties(context, attributeSet, i, i2).b);
    }

    private int B(RecyclerView.x xVar, RecyclerView.c0 c0Var, int i) {
        if (!c0Var.e()) {
            return this.g.getCachedSpanGroupIndex(i, this.b);
        }
        int iG = xVar.g(i);
        if (iG == -1) {
            return 0;
        }
        return this.g.getCachedSpanGroupIndex(iG, this.b);
    }

    private int C(RecyclerView.x xVar, RecyclerView.c0 c0Var, int i) {
        if (!c0Var.e()) {
            return this.g.getCachedSpanIndex(i, this.b);
        }
        int i2 = this.f.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iG = xVar.g(i);
        if (iG == -1) {
            return 0;
        }
        return this.g.getCachedSpanIndex(iG, this.b);
    }

    private int D(RecyclerView.x xVar, RecyclerView.c0 c0Var, int i) {
        if (!c0Var.e()) {
            return this.g.getSpanSize(i);
        }
        int i2 = this.e.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iG = xVar.g(i);
        if (iG == -1) {
            return 1;
        }
        return this.g.getSpanSize(iG);
    }

    private void E(float f, int i) {
        g(Math.max(Math.round(f * this.b), i));
    }

    private boolean F(int i) {
        return (x(i).contains(Integer.valueOf(this.k)) && v(i).contains(Integer.valueOf(this.l))) ? false : true;
    }

    private void G(View view, int i, boolean z) {
        int childMeasureSpec;
        int childMeasureSpec2;
        c cVar = (c) view.getLayoutParams();
        Rect rect = cVar.b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) cVar).topMargin + ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) cVar).leftMargin + ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
        int iZ = z(cVar.e, cVar.f);
        if (this.mOrientation == 1) {
            childMeasureSpec2 = RecyclerView.q.getChildMeasureSpec(iZ, i, i3, ((ViewGroup.MarginLayoutParams) cVar).width, false);
            childMeasureSpec = RecyclerView.q.getChildMeasureSpec(this.mOrientationHelper.o(), getHeightMode(), i2, ((ViewGroup.MarginLayoutParams) cVar).height, true);
        } else {
            int childMeasureSpec3 = RecyclerView.q.getChildMeasureSpec(iZ, i, i2, ((ViewGroup.MarginLayoutParams) cVar).height, false);
            int childMeasureSpec4 = RecyclerView.q.getChildMeasureSpec(this.mOrientationHelper.o(), getWidthMode(), i3, ((ViewGroup.MarginLayoutParams) cVar).width, true);
            childMeasureSpec = childMeasureSpec3;
            childMeasureSpec2 = childMeasureSpec4;
        }
        H(view, childMeasureSpec2, childMeasureSpec, z);
    }

    private void H(View view, int i, int i2, boolean z) {
        RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
        if (z ? shouldReMeasureChild(view, i, i2, rVar) : shouldMeasureChild(view, i, i2, rVar)) {
            view.measure(i, i2);
        }
    }

    private void K() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        g(height - paddingTop);
    }

    private void d(RecyclerView.x xVar, RecyclerView.c0 c0Var, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (z) {
            i4 = 1;
            i3 = i;
            i2 = 0;
        } else {
            i2 = i - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View view = this.d[i2];
            c cVar = (c) view.getLayoutParams();
            int iD = D(xVar, c0Var, getPosition(view));
            cVar.f = iD;
            cVar.e = i5;
            i5 += iD;
            i2 += i4;
        }
    }

    private void e() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            c cVar = (c) getChildAt(i).getLayoutParams();
            int iB = cVar.b();
            this.e.put(iB, cVar.g());
            this.f.put(iB, cVar.f());
        }
    }

    private void g(int i) {
        this.c = h(this.c, this.b, i);
    }

    static int[] h(int[] iArr, int i, int i2) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i10 = i2 % i;
        int i11 = 0;
        for (int i12 = 1; i12 <= i; i12++) {
            i4 += i10;
            if (i4 <= 0 || i - i4 >= i10) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i11 += i3;
            iArr[i12] = i11;
        }
        return iArr;
    }

    private void i() {
        this.e.clear();
        this.f.clear();
    }

    private int j(RecyclerView.c0 c0Var) {
        if (getChildCount() != 0 && c0Var.b() != 0) {
            ensureLayoutState();
            boolean zIsSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!zIsSmoothScrollbarEnabled, true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!zIsSmoothScrollbarEnabled, true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                int cachedSpanGroupIndex = this.g.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToStart), this.b);
                int cachedSpanGroupIndex2 = this.g.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToEnd), this.b);
                int iMax = this.mShouldReverseLayout ? Math.max(0, ((this.g.getCachedSpanGroupIndex(c0Var.b() - 1, this.b) + 1) - Math.max(cachedSpanGroupIndex, cachedSpanGroupIndex2)) - 1) : Math.max(0, Math.min(cachedSpanGroupIndex, cachedSpanGroupIndex2));
                if (zIsSmoothScrollbarEnabled) {
                    return Math.round((iMax * (Math.abs(this.mOrientationHelper.d(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.g(viewFindFirstVisibleChildClosestToStart)) / ((this.g.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToEnd), this.b) - this.g.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToStart), this.b)) + 1))) + (this.mOrientationHelper.n() - this.mOrientationHelper.g(viewFindFirstVisibleChildClosestToStart)));
                }
                return iMax;
            }
        }
        return 0;
    }

    private int k(RecyclerView.c0 c0Var) {
        if (getChildCount() != 0 && c0Var.b() != 0) {
            ensureLayoutState();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                if (!isSmoothScrollbarEnabled()) {
                    return this.g.getCachedSpanGroupIndex(c0Var.b() - 1, this.b) + 1;
                }
                return (int) (((this.mOrientationHelper.d(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.g(viewFindFirstVisibleChildClosestToStart)) / ((this.g.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToEnd), this.b) - this.g.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToStart), this.b)) + 1)) * (this.g.getCachedSpanGroupIndex(c0Var.b() - 1, this.b) + 1));
            }
        }
        return 0;
    }

    private void l(RecyclerView.x xVar, RecyclerView.c0 c0Var, LinearLayoutManager.a aVar, int i) {
        boolean z = i == 1;
        int iC = C(xVar, c0Var, aVar.b);
        if (z) {
            while (iC > 0) {
                int i2 = aVar.b;
                if (i2 <= 0) {
                    return;
                }
                int i3 = i2 - 1;
                aVar.b = i3;
                iC = C(xVar, c0Var, i3);
            }
            return;
        }
        int iB = c0Var.b() - 1;
        int i4 = aVar.b;
        while (i4 < iB) {
            int i5 = i4 + 1;
            int iC2 = C(xVar, c0Var, i5);
            if (iC2 <= iC) {
                break;
            }
            i4 = i5;
            iC = iC2;
        }
        aVar.b = i4;
    }

    private void m() {
        View[] viewArr = this.d;
        if (viewArr == null || viewArr.length != this.b) {
            this.d = new View[this.b];
        }
    }

    private View n() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            Objects.requireNonNull(childAt);
            if (a.a(childAt)) {
                return getChildAt(i);
            }
        }
        return null;
    }

    private int q(int i, int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= 0; i4--) {
            int iW = w(i4);
            int iU = u(i4);
            if (iW < 0 || iU < 0) {
                break;
            }
            if (this.mOrientation == 1) {
                if (iW < i && v(i4).contains(Integer.valueOf(i2))) {
                    this.k = iW;
                    return i4;
                }
            } else if (iW < i && iU == i2) {
                this.k = ((Integer) Collections.max(x(i4))).intValue();
                return i4;
            }
        }
        return -1;
    }

    private int r(int i, int i2, int i3) {
        for (int i4 = i3 + 1; i4 < getItemCount(); i4++) {
            int iW = w(i4);
            int iU = u(i4);
            if (iW < 0 || iU < 0) {
                break;
            }
            if (this.mOrientation == 1) {
                if (iW > i && (iU == i2 || v(i4).contains(Integer.valueOf(i2)))) {
                    this.k = iW;
                    return i4;
                }
            } else if (iW > i && iU == i2) {
                this.k = w(i4);
                return i4;
            }
        }
        return -1;
    }

    private int s(int i, int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= 0; i4--) {
            int iW = w(i4);
            int iU = u(i4);
            if (iW < 0 || iU < 0) {
                break;
            }
            if (this.mOrientation == 1) {
                if ((iW == i && iU < i2) || iW < i) {
                    this.k = iW;
                    this.l = iU;
                    return i4;
                }
            } else if (x(i4).contains(Integer.valueOf(i)) && iU < i2) {
                this.l = iU;
                return i4;
            }
        }
        return -1;
    }

    private int t(int i, int i2, int i3) {
        for (int i4 = i3 + 1; i4 < getItemCount(); i4++) {
            int iW = w(i4);
            int iU = u(i4);
            if (iW < 0 || iU < 0) {
                break;
            }
            if (this.mOrientation == 1) {
                if ((iW == i && iU > i2) || iW > i) {
                    this.k = iW;
                    this.l = iU;
                    return i4;
                }
            } else if (iU > i2 && x(i4).contains(Integer.valueOf(i))) {
                this.l = iU;
                return i4;
            }
        }
        return -1;
    }

    private int u(int i) {
        if (this.mOrientation == 0) {
            RecyclerView recyclerView = this.mRecyclerView;
            return B(recyclerView.mRecycler, recyclerView.mState, i);
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        return C(recyclerView2.mRecycler, recyclerView2.mState, i);
    }

    private Set<Integer> v(int i) {
        return y(u(i), i);
    }

    private int w(int i) {
        if (this.mOrientation == 1) {
            RecyclerView recyclerView = this.mRecyclerView;
            return B(recyclerView.mRecycler, recyclerView.mState, i);
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        return C(recyclerView2.mRecycler, recyclerView2.mState, i);
    }

    private Set<Integer> x(int i) {
        return y(w(i), i);
    }

    private Set<Integer> y(int i, int i2) {
        HashSet hashSet = new HashSet();
        RecyclerView recyclerView = this.mRecyclerView;
        int iD = D(recyclerView.mRecycler, recyclerView.mState, i2);
        for (int i3 = i; i3 < i + iD; i3++) {
            hashSet.add(Integer.valueOf(i3));
        }
        return hashSet;
    }

    public int A() {
        return this.b;
    }

    public void I(int i) {
        if (i == this.b) {
            return;
        }
        this.a = true;
        if (i >= 1) {
            this.b = i;
            this.g.invalidateSpanIndexCache();
            requestLayout();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
    }

    public void J(d dVar) {
        this.g = dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean checkLayoutParams(RecyclerView.r rVar) {
        return rVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void collectPrefetchPositionsForLayoutState(RecyclerView.c0 c0Var, LinearLayoutManager.c cVar, RecyclerView.q.c cVar2) {
        int spanSize = this.b;
        for (int i = 0; i < this.b && cVar.c(c0Var) && spanSize > 0; i++) {
            int i2 = cVar.d;
            cVar2.a(i2, Math.max(0, cVar.g));
            spanSize -= this.g.getSpanSize(i2);
            cVar.d += cVar.e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public int computeHorizontalScrollOffset(RecyclerView.c0 c0Var) {
        return this.i ? j(c0Var) : super.computeHorizontalScrollOffset(c0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public int computeHorizontalScrollRange(RecyclerView.c0 c0Var) {
        return this.i ? k(c0Var) : super.computeHorizontalScrollRange(c0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public int computeVerticalScrollOffset(RecyclerView.c0 c0Var) {
        return this.i ? j(c0Var) : super.computeVerticalScrollOffset(c0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public int computeVerticalScrollRange(RecyclerView.c0 c0Var) {
        return this.i ? k(c0Var) : super.computeVerticalScrollRange(c0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View findReferenceChild(RecyclerView.x xVar, RecyclerView.c0 c0Var, boolean z, boolean z2) {
        int i;
        int childCount;
        int childCount2 = getChildCount();
        int i2 = 1;
        if (z2) {
            childCount = getChildCount() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = childCount2;
            childCount = 0;
        }
        int iB = c0Var.b();
        ensureLayoutState();
        int iN = this.mOrientationHelper.n();
        int i3 = this.mOrientationHelper.i();
        View view = null;
        View view2 = null;
        while (childCount != i) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            if (position >= 0 && position < iB && C(xVar, c0Var, position) == 0) {
                if (((RecyclerView.r) childAt.getLayoutParams()).d()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.g(childAt) < i3 && this.mOrientationHelper.d(childAt) >= iN) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            childCount += i2;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int getColumnCountForAccessibility(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (this.mOrientation == 1) {
            return Math.min(this.b, getItemCount());
        }
        if (c0Var.b() < 1) {
            return 0;
        }
        return B(xVar, c0Var, c0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int getRowCountForAccessibility(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (this.mOrientation == 0) {
            return Math.min(this.b, getItemCount());
        }
        if (c0Var.b() < 1) {
            return 0;
        }
        return B(xVar, c0Var, c0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void layoutChunk(RecyclerView.x xVar, RecyclerView.c0 c0Var, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i;
        int i2;
        int paddingLeft;
        int paddingTop;
        int iF;
        int iF2;
        int i3;
        int childMeasureSpec;
        int childMeasureSpec2;
        View viewD;
        int iM = this.mOrientationHelper.m();
        boolean z = iM != 1073741824;
        int i4 = getChildCount() > 0 ? this.c[this.b] : 0;
        if (z) {
            K();
        }
        boolean z2 = cVar.e == 1;
        int iC = this.b;
        if (!z2) {
            iC = C(xVar, c0Var, cVar.d) + D(xVar, c0Var, cVar.d);
        }
        int i5 = 0;
        while (i5 < this.b && cVar.c(c0Var) && iC > 0) {
            int i10 = cVar.d;
            int iD = D(xVar, c0Var, i10);
            if (iD > this.b) {
                throw new IllegalArgumentException("Item at position " + i10 + " requires " + iD + " spans but GridLayoutManager has only " + this.b + " spans.");
            }
            iC -= iD;
            if (iC < 0 || (viewD = cVar.d(xVar)) == null) {
                break;
            }
            this.d[i5] = viewD;
            i5++;
        }
        if (i5 == 0) {
            bVar.b = true;
            return;
        }
        d(xVar, c0Var, i5, z2);
        float f = 0.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < i5; i12++) {
            View view = this.d[i12];
            if (cVar.l == null) {
                if (z2) {
                    addView(view);
                } else {
                    addView(view, 0);
                }
            } else if (z2) {
                addDisappearingView(view);
            } else {
                addDisappearingView(view, 0);
            }
            calculateItemDecorationsForChild(view, this.h);
            G(view, iM, false);
            int iE = this.mOrientationHelper.e(view);
            if (iE > i11) {
                i11 = iE;
            }
            float f2 = (this.mOrientationHelper.f(view) * 1.0f) / ((c) view.getLayoutParams()).f;
            if (f2 > f) {
                f = f2;
            }
        }
        if (z) {
            E(f, i4);
            i11 = 0;
            for (int i13 = 0; i13 < i5; i13++) {
                View view2 = this.d[i13];
                G(view2, 1073741824, true);
                int iE2 = this.mOrientationHelper.e(view2);
                if (iE2 > i11) {
                    i11 = iE2;
                }
            }
        }
        for (int i14 = 0; i14 < i5; i14++) {
            View view3 = this.d[i14];
            if (this.mOrientationHelper.e(view3) != i11) {
                c cVar2 = (c) view3.getLayoutParams();
                Rect rect = cVar2.b;
                int i15 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) cVar2).topMargin + ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin;
                int i16 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin + ((ViewGroup.MarginLayoutParams) cVar2).rightMargin;
                int iZ = z(cVar2.e, cVar2.f);
                if (this.mOrientation == 1) {
                    childMeasureSpec2 = RecyclerView.q.getChildMeasureSpec(iZ, 1073741824, i16, ((ViewGroup.MarginLayoutParams) cVar2).width, false);
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11 - i15, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11 - i16, 1073741824);
                    childMeasureSpec = RecyclerView.q.getChildMeasureSpec(iZ, 1073741824, i15, ((ViewGroup.MarginLayoutParams) cVar2).height, false);
                    childMeasureSpec2 = iMakeMeasureSpec;
                }
                H(view3, childMeasureSpec2, childMeasureSpec, true);
            }
        }
        bVar.a = i11;
        if (this.mOrientation == 1) {
            if (cVar.f == -1) {
                iF2 = cVar.b;
                i3 = iF2 - i11;
            } else {
                i3 = cVar.b;
                iF2 = i3 + i11;
            }
            paddingTop = i3;
            iF = 0;
            paddingLeft = 0;
        } else {
            if (cVar.f == -1) {
                i2 = cVar.b;
                i = i2 - i11;
            } else {
                i = cVar.b;
                i2 = i + i11;
            }
            paddingLeft = i;
            paddingTop = 0;
            iF = i2;
            iF2 = 0;
        }
        for (int i17 = 0; i17 < i5; i17++) {
            View view4 = this.d[i17];
            c cVar3 = (c) view4.getLayoutParams();
            if (this.mOrientation != 1) {
                paddingTop = this.c[cVar3.e] + getPaddingTop();
                iF2 = this.mOrientationHelper.f(view4) + paddingTop;
            } else if (isLayoutRTL()) {
                iF = getPaddingLeft() + this.c[this.b - cVar3.e];
                paddingLeft = iF - this.mOrientationHelper.f(view4);
            } else {
                paddingLeft = this.c[cVar3.e] + getPaddingLeft();
                iF = this.mOrientationHelper.f(view4) + paddingLeft;
            }
            int i18 = iF2;
            int i19 = paddingTop;
            int i20 = iF;
            int i21 = paddingLeft;
            layoutDecoratedWithMargins(view4, i21, i19, i20, i18);
            iF2 = i18;
            paddingLeft = i21;
            iF = i20;
            paddingTop = i19;
            if (cVar3.d() || cVar3.c()) {
                bVar.c = true;
            }
            bVar.d = view4.hasFocusable() | bVar.d;
        }
        Arrays.fill(this.d, (Object) null);
    }

    int o(int i) {
        if (i < 0 || this.mOrientation == 1) {
            return -1;
        }
        TreeMap treeMap = new TreeMap();
        for (int i2 = 0; i2 < getItemCount(); i2++) {
            for (Integer num : x(i2)) {
                if (num.intValue() < 0) {
                    return -1;
                }
                if (!treeMap.containsKey(num)) {
                    treeMap.put(num, Integer.valueOf(i2));
                }
            }
        }
        for (Integer num2 : treeMap.keySet()) {
            int iIntValue = num2.intValue();
            if (iIntValue > i) {
                int iIntValue2 = ((Integer) treeMap.get(num2)).intValue();
                this.k = iIntValue;
                this.l = 0;
                return iIntValue2;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void onAnchorReady(RecyclerView.x xVar, RecyclerView.c0 c0Var, LinearLayoutManager.a aVar, int i) {
        super.onAnchorReady(xVar, c0Var, aVar, i);
        K();
        if (c0Var.b() > 0 && !c0Var.e()) {
            l(xVar, c0Var, aVar, i);
        }
        m();
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onFocusSearchFailed(View view, int i, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        int childCount;
        int i2;
        int childCount2;
        View view2;
        View view3;
        View view4;
        int i3;
        int i4;
        int i5;
        RecyclerView.x xVar2 = xVar;
        RecyclerView.c0 c0Var2 = c0Var;
        View viewFindContainingItemView = findContainingItemView(view);
        View view5 = null;
        if (viewFindContainingItemView == null) {
            return null;
        }
        c cVar = (c) viewFindContainingItemView.getLayoutParams();
        int i10 = cVar.e;
        int i11 = cVar.f + i10;
        if (super.onFocusSearchFailed(view, i, xVar, c0Var) == null) {
            return null;
        }
        if ((convertFocusDirectionToLayoutDirection(i) == 1) != this.mShouldReverseLayout) {
            childCount2 = getChildCount() - 1;
            childCount = -1;
            i2 = -1;
        } else {
            childCount = getChildCount();
            i2 = 1;
            childCount2 = 0;
        }
        boolean z = this.mOrientation == 1 && isLayoutRTL();
        int iB = B(xVar2, c0Var2, childCount2);
        int i12 = -1;
        int i13 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i14 = childCount2;
        View view6 = null;
        while (i14 != childCount) {
            int iB2 = B(xVar2, c0Var2, i14);
            View childAt = getChildAt(i14);
            if (childAt == viewFindContainingItemView) {
                break;
            }
            if (!childAt.hasFocusable() || iB2 == iB) {
                c cVar2 = (c) childAt.getLayoutParams();
                int i15 = cVar2.e;
                view2 = viewFindContainingItemView;
                int i16 = cVar2.f + i15;
                if (childAt.hasFocusable() && i15 == i10 && i16 == i11) {
                    return childAt;
                }
                if (!(childAt.hasFocusable() && view5 == null) && (childAt.hasFocusable() || view6 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i16, i11) - Math.max(i15, i10);
                    if (!childAt.hasFocusable()) {
                        if (view3 == null) {
                            view4 = view6;
                            i3 = iMin;
                            if (isViewPartiallyVisible(childAt, false, true)) {
                                i4 = iMin2;
                                if (iMin3 > i4) {
                                    i5 = i13;
                                } else if (iMin3 == i4) {
                                    i5 = i13;
                                    if (z == (i15 > i5)) {
                                    }
                                    iMin = i3;
                                    view5 = view3;
                                    i14 += i2;
                                    xVar2 = xVar;
                                    c0Var2 = c0Var;
                                    viewFindContainingItemView = view2;
                                } else {
                                    i5 = i13;
                                }
                                if (childAt.hasFocusable()) {
                                    i13 = i5;
                                    iMin2 = i4;
                                    i12 = cVar2.e;
                                    view6 = view4;
                                    view5 = childAt;
                                    iMin = Math.min(i16, i11) - Math.max(i15, i10);
                                } else {
                                    int i17 = cVar2.e;
                                    iMin2 = Math.min(i16, i11) - Math.max(i15, i10);
                                    view6 = childAt;
                                    i13 = i17;
                                    iMin = i3;
                                    view5 = view3;
                                }
                                i14 += i2;
                                xVar2 = xVar;
                                c0Var2 = c0Var;
                                viewFindContainingItemView = view2;
                            }
                            i13 = i5;
                            iMin2 = i4;
                            view6 = view4;
                            iMin = i3;
                            view5 = view3;
                            i14 += i2;
                            xVar2 = xVar;
                            c0Var2 = c0Var;
                            viewFindContainingItemView = view2;
                        }
                        i5 = i13;
                        i4 = iMin2;
                        i13 = i5;
                        iMin2 = i4;
                        view6 = view4;
                        iMin = i3;
                        view5 = view3;
                        i14 += i2;
                        xVar2 = xVar;
                        c0Var2 = c0Var;
                        viewFindContainingItemView = view2;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                view4 = view6;
                i3 = iMin;
                i5 = i13;
                i4 = iMin2;
                if (childAt.hasFocusable()) {
                    i13 = i5;
                    iMin2 = i4;
                    i12 = cVar2.e;
                    view6 = view4;
                    view5 = childAt;
                    iMin = Math.min(i16, i11) - Math.max(i15, i10);
                } else {
                    int i18 = cVar2.e;
                    iMin2 = Math.min(i16, i11) - Math.max(i15, i10);
                    view6 = childAt;
                    i13 = i18;
                    iMin = i3;
                    view5 = view3;
                }
                i14 += i2;
                xVar2 = xVar;
                c0Var2 = c0Var;
                viewFindContainingItemView = view2;
            } else {
                if (view5 != null) {
                    break;
                }
                view2 = viewFindContainingItemView;
                view3 = view5;
            }
            view4 = view6;
            i3 = iMin;
            i5 = i13;
            i4 = iMin2;
            i13 = i5;
            iMin2 = i4;
            view6 = view4;
            iMin = i3;
            view5 = view3;
            i14 += i2;
            xVar2 = xVar;
            c0Var2 = c0Var;
            viewFindContainingItemView = view2;
        }
        View view7 = view5;
        return view7 != null ? view7 : view6;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public void onInitializeAccessibilityNodeInfo(RecyclerView.x xVar, RecyclerView.c0 c0Var, y4.j jVar) {
        super.onInitializeAccessibilityNodeInfo(xVar, c0Var, jVar);
        jVar.q0(GridView.class.getName());
        RecyclerView.h hVar = this.mRecyclerView.mAdapter;
        if (hVar == null || hVar.getItemCount() <= 1) {
            return;
        }
        jVar.b(y4.j.a.V);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.x xVar, RecyclerView.c0 c0Var, View view, y4.j jVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, jVar);
            return;
        }
        c cVar = (c) layoutParams;
        int iB = B(xVar, c0Var, cVar.b());
        if (this.mOrientation == 0) {
            jVar.t0(y4.j.h.a(cVar.f(), cVar.g(), iB, 1, false, false));
        } else {
            jVar.t0(y4.j.h.a(iB, 1, cVar.f(), cVar.g(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        this.g.invalidateSpanIndexCache();
        this.g.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onItemsChanged(RecyclerView recyclerView) {
        this.g.invalidateSpanIndexCache();
        this.g.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        this.g.invalidateSpanIndexCache();
        this.g.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        this.g.invalidateSpanIndexCache();
        this.g.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.g.invalidateSpanIndexCache();
        this.g.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public void onLayoutChildren(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (c0Var.e()) {
            e();
        }
        super.onLayoutChildren(xVar, c0Var);
        i();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public void onLayoutCompleted(RecyclerView.c0 c0Var) {
        View viewFindViewByPosition;
        super.onLayoutCompleted(c0Var);
        this.a = false;
        int i = this.j;
        if (i == -1 || (viewFindViewByPosition = findViewByPosition(i)) == null) {
            return;
        }
        viewFindViewByPosition.sendAccessibilityEvent(67108864);
        this.j = -1;
    }

    int p(int i) {
        if (i < 0 || this.mOrientation == 1) {
            return -1;
        }
        TreeMap treeMap = new TreeMap(Collections.reverseOrder());
        for (int i2 = 0; i2 < getItemCount(); i2++) {
            for (Integer num : x(i2)) {
                if (num.intValue() < 0) {
                    return -1;
                }
                treeMap.put(num, Integer.valueOf(i2));
            }
        }
        for (Integer num2 : treeMap.keySet()) {
            int iIntValue = num2.intValue();
            if (iIntValue < i) {
                int iIntValue2 = ((Integer) treeMap.get(num2)).intValue();
                this.k = iIntValue;
                this.l = u(iIntValue2);
                return iIntValue2;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    boolean performAccessibilityAction(int i, Bundle bundle) {
        RecyclerView.g0 childViewHolder;
        int iS;
        if (i != y4.j.a.V.b() || i == -1) {
            if (i != 16908343 || bundle == null) {
                return super.performAccessibilityAction(i, bundle);
            }
            int i2 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
            int i3 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
            if (i2 != -1 && i3 != -1) {
                int itemCount = this.mRecyclerView.mAdapter.getItemCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= itemCount) {
                        i4 = -1;
                        break;
                    }
                    RecyclerView recyclerView = this.mRecyclerView;
                    int iC = C(recyclerView.mRecycler, recyclerView.mState, i4);
                    RecyclerView recyclerView2 = this.mRecyclerView;
                    int iB = B(recyclerView2.mRecycler, recyclerView2.mState, i4);
                    if (this.mOrientation != 1) {
                        if (iC == i2 && iB == i3) {
                            break;
                        }
                        i4++;
                    } else {
                        if (iC == i3 && iB == i2) {
                            break;
                        }
                        i4++;
                    }
                }
                if (i4 > -1) {
                    scrollToPositionWithOffset(i4, 0);
                    return true;
                }
            }
            return false;
        }
        View viewN = n();
        if (viewN == null || bundle == null) {
            return false;
        }
        int i5 = bundle.getInt("android.view.accessibility.action.ARGUMENT_DIRECTION_INT", -1);
        if (!m.contains(Integer.valueOf(i5)) || (childViewHolder = this.mRecyclerView.getChildViewHolder(viewN)) == null) {
            return false;
        }
        int absoluteAdapterPosition = childViewHolder.getAbsoluteAdapterPosition();
        int iW = w(absoluteAdapterPosition);
        int iU = u(absoluteAdapterPosition);
        if (iW >= 0 && iU >= 0) {
            if (F(absoluteAdapterPosition)) {
                this.k = iW;
                this.l = iU;
            }
            int i10 = this.k;
            if (i10 == -1) {
                i10 = iW;
            }
            int i11 = this.l;
            if (i11 != -1) {
                iU = i11;
            }
            if (i5 == 17) {
                iS = s(i10, iU, absoluteAdapterPosition);
            } else if (i5 == 33) {
                iS = q(i10, iU, absoluteAdapterPosition);
            } else if (i5 == 66) {
                iS = t(i10, iU, absoluteAdapterPosition);
            } else {
                if (i5 != 130) {
                    return false;
                }
                iS = r(i10, iU, absoluteAdapterPosition);
            }
            if (iS == -1 && this.mOrientation == 0) {
                if (i5 == 17) {
                    iS = p(iW);
                } else if (i5 == 66) {
                    iS = o(iW);
                }
            }
            if (iS != -1) {
                scrollToPosition(iS);
                this.j = iS;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public int scrollHorizontallyBy(int i, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        K();
        m();
        return super.scrollHorizontallyBy(i, xVar, c0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public int scrollVerticallyBy(int i, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        K();
        m();
        return super.scrollVerticallyBy(i, xVar, c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int iChooseSize;
        int iChooseSize2;
        if (this.c == null) {
            super.setMeasuredDimension(rect, i, i2);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            iChooseSize2 = RecyclerView.q.chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.c;
            iChooseSize = RecyclerView.q.chooseSize(i, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.q.chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.c;
            iChooseSize2 = RecyclerView.q.chooseSize(i2, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.setStackFromEnd(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.a;
    }

    int z(int i, int i2) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.c;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.c;
        int i3 = this.b;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public static class c extends RecyclerView.r {
        int e;
        int f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.e = -1;
            this.f = 0;
        }

        public int f() {
            return this.e;
        }

        public int g() {
            return this.f;
        }

        public c(int i, int i2) {
            super(i, i2);
            this.e = -1;
            this.f = 0;
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.e = -1;
            this.f = 0;
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.e = -1;
            this.f = 0;
        }
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        this.a = false;
        this.b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new b();
        this.h = new Rect();
        this.j = -1;
        this.k = -1;
        this.l = -1;
        I(i);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        this.a = false;
        this.b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new b();
        this.h = new Rect();
        this.j = -1;
        this.k = -1;
        this.l = -1;
        I(i);
    }
}
