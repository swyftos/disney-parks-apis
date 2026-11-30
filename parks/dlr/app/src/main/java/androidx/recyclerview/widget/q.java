package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.preference.Preference;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class q extends z {
    private static final float INVALID_DISTANCE = 1.0f;
    private u mHorizontalHelper;
    private u mVerticalHelper;

    private float computeDistancePerChild(RecyclerView.q qVar, u uVar) {
        int childCount = qVar.getChildCount();
        if (childCount == 0) {
            return INVALID_DISTANCE;
        }
        View view = null;
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MAX_VALUE;
        View view2 = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = qVar.getChildAt(i3);
            int position = qVar.getPosition(childAt);
            if (position != -1) {
                if (position < i2) {
                    view = childAt;
                    i2 = position;
                }
                if (position > i) {
                    view2 = childAt;
                    i = position;
                }
            }
        }
        if (view == null || view2 == null) {
            return INVALID_DISTANCE;
        }
        int iMax = Math.max(uVar.d(view), uVar.d(view2)) - Math.min(uVar.g(view), uVar.g(view2));
        return iMax == 0 ? INVALID_DISTANCE : (iMax * INVALID_DISTANCE) / ((i - i2) + 1);
    }

    private int distanceToCenter(View view, u uVar) {
        return (uVar.g(view) + (uVar.e(view) / 2)) - (uVar.n() + (uVar.o() / 2));
    }

    private int estimateNextPositionDiffForFling(RecyclerView.q qVar, u uVar, int i, int i2) {
        int[] iArrCalculateScrollDistance = calculateScrollDistance(i, i2);
        float fComputeDistancePerChild = computeDistancePerChild(qVar, uVar);
        if (fComputeDistancePerChild <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrCalculateScrollDistance[0]) > Math.abs(iArrCalculateScrollDistance[1]) ? iArrCalculateScrollDistance[0] : iArrCalculateScrollDistance[1]) / fComputeDistancePerChild);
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
        u uVar = this.mHorizontalHelper;
        if (uVar == null || uVar.a != qVar) {
            this.mHorizontalHelper = u.a(qVar);
        }
        return this.mHorizontalHelper;
    }

    private u getVerticalHelper(RecyclerView.q qVar) {
        u uVar = this.mVerticalHelper;
        if (uVar == null || uVar.a != qVar) {
            this.mVerticalHelper = u.c(qVar);
        }
        return this.mVerticalHelper;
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
    public View findSnapView(RecyclerView.q qVar) {
        if (qVar.canScrollVertically()) {
            return findCenterView(qVar, getVerticalHelper(qVar));
        }
        if (qVar.canScrollHorizontally()) {
            return findCenterView(qVar, getHorizontalHelper(qVar));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.z
    public int findTargetSnapPosition(RecyclerView.q qVar, int i, int i2) {
        int itemCount;
        View viewFindSnapView;
        int position;
        int i3;
        PointF pointFComputeScrollVectorForPosition;
        int iEstimateNextPositionDiffForFling;
        int iEstimateNextPositionDiffForFling2;
        if (!(qVar instanceof RecyclerView.b0.b) || (itemCount = qVar.getItemCount()) == 0 || (viewFindSnapView = findSnapView(qVar)) == null || (position = qVar.getPosition(viewFindSnapView)) == -1 || (pointFComputeScrollVectorForPosition = ((RecyclerView.b0.b) qVar).computeScrollVectorForPosition((i3 = itemCount - 1))) == null) {
            return -1;
        }
        if (qVar.canScrollHorizontally()) {
            iEstimateNextPositionDiffForFling = estimateNextPositionDiffForFling(qVar, getHorizontalHelper(qVar), i, 0);
            if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                iEstimateNextPositionDiffForFling = -iEstimateNextPositionDiffForFling;
            }
        } else {
            iEstimateNextPositionDiffForFling = 0;
        }
        if (qVar.canScrollVertically()) {
            iEstimateNextPositionDiffForFling2 = estimateNextPositionDiffForFling(qVar, getVerticalHelper(qVar), 0, i2);
            if (pointFComputeScrollVectorForPosition.y < 0.0f) {
                iEstimateNextPositionDiffForFling2 = -iEstimateNextPositionDiffForFling2;
            }
        } else {
            iEstimateNextPositionDiffForFling2 = 0;
        }
        if (qVar.canScrollVertically()) {
            iEstimateNextPositionDiffForFling = iEstimateNextPositionDiffForFling2;
        }
        if (iEstimateNextPositionDiffForFling == 0) {
            return -1;
        }
        int i4 = position + iEstimateNextPositionDiffForFling;
        int i5 = i4 >= 0 ? i4 : 0;
        return i5 >= itemCount ? i3 : i5;
    }
}
