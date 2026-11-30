package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.preference.Preference;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class v extends z {
    private u a;
    private u b;

    class a extends p {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.p
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.p
        protected int calculateTimeForScrolling(int i) {
            return Math.min(100, super.calculateTimeForScrolling(i));
        }

        @Override // androidx.recyclerview.widget.p, androidx.recyclerview.widget.RecyclerView.b0
        protected void onTargetFound(View view, RecyclerView.c0 c0Var, RecyclerView.b0.a aVar) {
            v vVar = v.this;
            int[] iArrCalculateDistanceToFinalSnap = vVar.calculateDistanceToFinalSnap(vVar.mRecyclerView.getLayoutManager(), view);
            int i = iArrCalculateDistanceToFinalSnap[0];
            int i2 = iArrCalculateDistanceToFinalSnap[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
            if (iCalculateTimeForDeceleration > 0) {
                aVar.d(i, i2, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    private boolean a(RecyclerView.q qVar, int i, int i2) {
        if (qVar.canScrollHorizontally()) {
            return i > 0;
        }
        return i2 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean b(RecyclerView.q qVar) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = qVar.getItemCount();
        if (!(qVar instanceof RecyclerView.b0.b) || (pointFComputeScrollVectorForPosition = ((RecyclerView.b0.b) qVar).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f;
    }

    private int distanceToCenter(View view, u uVar) {
        return (uVar.g(view) + (uVar.e(view) / 2)) - (uVar.n() + (uVar.o() / 2));
    }

    private View findCenterView(RecyclerView.q qVar, u uVar) {
        int childCount = qVar.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iN = uVar.n() + (uVar.o() / 2);
        int i = Preference.DEFAULT_ORDER;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = qVar.getChildAt(i2);
            int iAbs = Math.abs((uVar.g(childAt) + (uVar.e(childAt) / 2)) - iN);
            if (iAbs < i) {
                view = childAt;
                i = iAbs;
            }
        }
        return view;
    }

    private u getHorizontalHelper(RecyclerView.q qVar) {
        u uVar = this.b;
        if (uVar == null || uVar.a != qVar) {
            this.b = u.a(qVar);
        }
        return this.b;
    }

    private u getOrientationHelper(RecyclerView.q qVar) {
        if (qVar.canScrollVertically()) {
            return getVerticalHelper(qVar);
        }
        if (qVar.canScrollHorizontally()) {
            return getHorizontalHelper(qVar);
        }
        return null;
    }

    private u getVerticalHelper(RecyclerView.q qVar) {
        u uVar = this.a;
        if (uVar == null || uVar.a != qVar) {
            this.a = u.c(qVar);
        }
        return this.a;
    }

    @Override // androidx.recyclerview.widget.z
    public int[] calculateDistanceToFinalSnap(RecyclerView.q qVar, View view) {
        int[] iArr = new int[2];
        if (qVar.canScrollHorizontally()) {
            iArr[0] = distanceToCenter(view, getHorizontalHelper(qVar));
        } else {
            iArr[0] = 0;
        }
        if (qVar.canScrollVertically()) {
            iArr[1] = distanceToCenter(view, getVerticalHelper(qVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.z
    protected RecyclerView.b0 createScroller(RecyclerView.q qVar) {
        if (qVar instanceof RecyclerView.b0.b) {
            return new a(this.mRecyclerView.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.z
    @SuppressLint({"UnknownNullness"})
    public View findSnapView(RecyclerView.q qVar) {
        if (qVar.canScrollVertically()) {
            return findCenterView(qVar, getVerticalHelper(qVar));
        }
        if (qVar.canScrollHorizontally()) {
            return findCenterView(qVar, getHorizontalHelper(qVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.z
    @SuppressLint({"UnknownNullness"})
    public int findTargetSnapPosition(RecyclerView.q qVar, int i, int i2) {
        u orientationHelper;
        int itemCount = qVar.getItemCount();
        if (itemCount == 0 || (orientationHelper = getOrientationHelper(qVar)) == null) {
            return -1;
        }
        int childCount = qVar.getChildCount();
        View view = null;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = qVar.getChildAt(i5);
            if (childAt != null) {
                int iDistanceToCenter = distanceToCenter(childAt, orientationHelper);
                if (iDistanceToCenter <= 0 && iDistanceToCenter > i4) {
                    view2 = childAt;
                    i4 = iDistanceToCenter;
                }
                if (iDistanceToCenter >= 0 && iDistanceToCenter < i3) {
                    view = childAt;
                    i3 = iDistanceToCenter;
                }
            }
        }
        boolean zA = a(qVar, i, i2);
        if (zA && view != null) {
            return qVar.getPosition(view);
        }
        if (!zA && view2 != null) {
            return qVar.getPosition(view2);
        }
        if (zA) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = qVar.getPosition(view) + (b(qVar) == zA ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }
}
