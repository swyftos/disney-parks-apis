package com.disney.wdpro.tangram.vlayout.layout;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.tangram.vlayout.LayoutManagerHelper;
import com.disney.wdpro.tangram.vlayout.OrientationHelperEx;
import com.disney.wdpro.tangram.vlayout.VirtualLayoutManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class LinearLayoutHelper extends BaseLayoutHelper {
    private static final boolean DEBUG = false;
    private static final String TAG = "LinearLayoutHelper";
    private int mDividerHeight;
    private boolean mLayoutWithAnchor;

    public LinearLayoutHelper() {
        this(0);
    }

    public LinearLayoutHelper(int i) {
        this(i, 0);
    }

    public LinearLayoutHelper(int i, int i2) {
        this.mDividerHeight = 0;
        this.mLayoutWithAnchor = false;
        setItemCount(i2);
        setDividerHeight(i);
    }

    @Override // com.disney.wdpro.tangram.vlayout.LayoutHelper
    public void checkAnchorInfo(RecyclerView.State state, VirtualLayoutManager.AnchorInfoWrapper anchorInfoWrapper, LayoutManagerHelper layoutManagerHelper) {
        super.checkAnchorInfo(state, anchorInfoWrapper, layoutManagerHelper);
        this.mLayoutWithAnchor = true;
    }

    @Override // com.disney.wdpro.tangram.vlayout.layout.MarginLayoutHelper, com.disney.wdpro.tangram.vlayout.LayoutHelper
    public int computeAlignOffset(int i, boolean z, boolean z2, LayoutManagerHelper layoutManagerHelper) {
        boolean z3 = layoutManagerHelper.getOrientation() == 1;
        if (z) {
            if (i == getItemCount() - 1) {
                return z3 ? this.mMarginBottom + this.mPaddingBottom : this.mMarginRight + this.mPaddingRight;
            }
        } else if (i == 0) {
            return z3 ? (-this.mMarginTop) - this.mPaddingTop : (-this.mMarginLeft) - this.mPaddingLeft;
        }
        return super.computeAlignOffset(i, z, z2, layoutManagerHelper);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:72:0x0140  */
    @Override // com.disney.wdpro.tangram.vlayout.layout.BaseLayoutHelper
    public void layoutViews(RecyclerView.Recycler recycler, RecyclerView.State state, VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper) {
        int iMax;
        int childMeasureSpec;
        int i;
        View view;
        int i2;
        int i3;
        int i4;
        int paddingLeft;
        int decoratedMeasurementInOther;
        int decoratedMeasurement;
        int decoratedMeasurement2;
        if (isOutOfRange(layoutStateWrapper.getCurrentPosition())) {
            return;
        }
        int currentPosition = layoutStateWrapper.getCurrentPosition();
        View viewNextView = nextView(recycler, layoutStateWrapper, layoutManagerHelper, layoutChunkResult);
        if (viewNextView == null) {
            return;
        }
        boolean zIsEnableMarginOverLap = layoutManagerHelper.isEnableMarginOverLap();
        VirtualLayoutManager.LayoutParams layoutParams = (VirtualLayoutManager.LayoutParams) viewNextView.getLayoutParams();
        boolean z = layoutManagerHelper.getOrientation() == 1;
        boolean z2 = layoutStateWrapper.getLayoutDirection() == 1;
        boolean z3 = !z2 ? currentPosition != ((Integer) getRange().getUpper()).intValue() : currentPosition != ((Integer) getRange().getLower()).intValue();
        boolean z4 = !z2 ? currentPosition != ((Integer) getRange().getLower()).intValue() : currentPosition != ((Integer) getRange().getUpper()).intValue();
        int iComputeStartSpace = z3 ? computeStartSpace(layoutManagerHelper, z, z2, zIsEnableMarginOverLap) : 0;
        int iComputeEndSpace = z4 ? computeEndSpace(layoutManagerHelper, z, z2, zIsEnableMarginOverLap) : 0;
        if (z3) {
            iMax = 0;
        } else if (zIsEnableMarginOverLap) {
            if (z2) {
                int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                View viewFindViewByPosition = layoutManagerHelper.findViewByPosition(currentPosition - 1);
                int i6 = viewFindViewByPosition != null ? ((ViewGroup.MarginLayoutParams) ((VirtualLayoutManager.LayoutParams) viewFindViewByPosition.getLayoutParams())).bottomMargin : 0;
                iMax = (i6 < 0 || i5 < 0) ? i6 + i5 : Math.max(i6, i5);
            } else {
                int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                View viewFindViewByPosition2 = layoutManagerHelper.findViewByPosition(currentPosition + 1);
                int i8 = viewFindViewByPosition2 != null ? ((ViewGroup.MarginLayoutParams) ((VirtualLayoutManager.LayoutParams) viewFindViewByPosition2.getLayoutParams())).topMargin : 0;
                iMax = (i7 < 0 || i8 < 0) ? i8 + i7 : Math.max(i7, i8);
            }
        } else if (this.mLayoutWithAnchor) {
            iMax = 0;
        } else {
            iMax = this.mDividerHeight;
        }
        int contentWidth = (((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingLeft()) - layoutManagerHelper.getPaddingRight()) - getHorizontalMargin()) - getHorizontalPadding();
        int childMeasureSpec2 = layoutManagerHelper.getChildMeasureSpec(contentWidth, ((ViewGroup.MarginLayoutParams) layoutParams).width, !z);
        float f = layoutParams.mAspectRatio;
        if (!Float.isNaN(f) && f > 0.0f) {
            childMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) ((contentWidth / f) + 0.5f), 1073741824);
        } else if (Float.isNaN(this.mAspectRatio)) {
            childMeasureSpec = layoutManagerHelper.getChildMeasureSpec((((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingTop()) - layoutManagerHelper.getPaddingBottom()) - getVerticalMargin()) - getVerticalPadding(), ((ViewGroup.MarginLayoutParams) layoutParams).height, z);
        } else {
            float f2 = this.mAspectRatio;
            if (f2 > 0.0f) {
                childMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (((double) (contentWidth / f2)) + 0.5d), 1073741824);
            } else {
                childMeasureSpec = layoutManagerHelper.getChildMeasureSpec((((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingTop()) - layoutManagerHelper.getPaddingBottom()) - getVerticalMargin()) - getVerticalPadding(), ((ViewGroup.MarginLayoutParams) layoutParams).height, z);
            }
        }
        if (zIsEnableMarginOverLap) {
            layoutManagerHelper.measureChild(viewNextView, childMeasureSpec2, childMeasureSpec);
        } else {
            layoutManagerHelper.measureChildWithMargins(viewNextView, childMeasureSpec2, childMeasureSpec);
        }
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        layoutChunkResult.mConsumed = mainOrientationHelper.getDecoratedMeasurement(viewNextView) + iComputeStartSpace + iComputeEndSpace + iMax;
        if (layoutManagerHelper.getOrientation() == 1) {
            if (layoutManagerHelper.isDoLayoutRTL()) {
                decoratedMeasurementInOther = ((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingRight()) - this.mMarginRight) - this.mPaddingRight;
                paddingLeft = decoratedMeasurementInOther - mainOrientationHelper.getDecoratedMeasurementInOther(viewNextView);
            } else {
                paddingLeft = this.mPaddingLeft + layoutManagerHelper.getPaddingLeft() + this.mMarginLeft;
                decoratedMeasurementInOther = mainOrientationHelper.getDecoratedMeasurementInOther(viewNextView) + paddingLeft;
            }
            if (layoutStateWrapper.getLayoutDirection() == -1) {
                int offset = layoutStateWrapper.getOffset() - iComputeStartSpace;
                if (z3) {
                    iMax = 0;
                }
                decoratedMeasurement2 = offset - iMax;
                decoratedMeasurement = decoratedMeasurement2 - mainOrientationHelper.getDecoratedMeasurement(viewNextView);
            } else {
                int offset2 = layoutStateWrapper.getOffset() + iComputeStartSpace;
                if (z3) {
                    iMax = 0;
                }
                decoratedMeasurement = iMax + offset2;
                decoratedMeasurement2 = mainOrientationHelper.getDecoratedMeasurement(viewNextView) + decoratedMeasurement;
            }
            i2 = decoratedMeasurementInOther;
            i4 = decoratedMeasurement2;
            i3 = decoratedMeasurement;
            view = viewNextView;
            i = paddingLeft;
        } else {
            int paddingTop = layoutManagerHelper.getPaddingTop() + this.mMarginTop + this.mPaddingTop;
            int decoratedMeasurementInOther2 = mainOrientationHelper.getDecoratedMeasurementInOther(viewNextView) + paddingTop;
            if (layoutStateWrapper.getLayoutDirection() == -1) {
                int offset3 = layoutStateWrapper.getOffset() - iComputeStartSpace;
                if (z3) {
                    iMax = 0;
                }
                int i9 = offset3 - iMax;
                int decoratedMeasurement3 = i9 - mainOrientationHelper.getDecoratedMeasurement(viewNextView);
                i2 = i9;
                view = viewNextView;
                i = decoratedMeasurement3;
            } else {
                int offset4 = layoutStateWrapper.getOffset() + iComputeStartSpace;
                if (z3) {
                    iMax = 0;
                }
                int i10 = iMax + offset4;
                int decoratedMeasurement4 = mainOrientationHelper.getDecoratedMeasurement(viewNextView) + i10;
                i = i10;
                view = viewNextView;
                i2 = decoratedMeasurement4;
            }
            i3 = paddingTop;
            i4 = decoratedMeasurementInOther2;
        }
        layoutChildWithMargin(view, i, i3, i2, i4, layoutManagerHelper);
        handleStateOnResult(layoutChunkResult, view);
        this.mLayoutWithAnchor = false;
    }

    public void setDividerHeight(int i) {
        if (i < 0) {
            i = 0;
        }
        this.mDividerHeight = i;
    }
}
