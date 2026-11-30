package com.disney.wdpro.tangram_ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram_ui/TangramRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mTouchSlop", "mScrollPointerId", "mInitialTouchX", "mInitialTouchY", "onInterceptTouchEvent", "", "e", "Landroid/view/MotionEvent;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TangramRecyclerView extends RecyclerView {
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mScrollPointerId;
    private final int mTouchSlop;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TangramRecyclerView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TangramRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TangramRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public /* synthetic */ TangramRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e) {
        boolean z;
        Intrinsics.checkNotNullParameter(e, "e");
        int actionMasked = e.getActionMasked();
        int actionIndex = e.getActionIndex();
        if (actionMasked == 0) {
            this.mScrollPointerId = e.getPointerId(0);
            this.mInitialTouchX = (int) (e.getX() + 0.5f);
            this.mInitialTouchY = (int) (e.getY() + 0.5f);
        } else {
            if (actionMasked == 2) {
                try {
                    int iFindPointerIndex = e.findPointerIndex(this.mScrollPointerId);
                    int x = (int) (e.getX(iFindPointerIndex) + 0.5f);
                    int y = (int) (e.getY(iFindPointerIndex) + 0.5f);
                    if (getScrollState() != 1) {
                        int i = x - this.mInitialTouchX;
                        int i2 = y - this.mInitialTouchY;
                        RecyclerView.LayoutManager layoutManager = getLayoutManager();
                        Intrinsics.checkNotNull(layoutManager);
                        if (!layoutManager.canScrollHorizontally() || Math.abs(i) <= this.mTouchSlop) {
                            z = false;
                        } else {
                            RecyclerView.LayoutManager layoutManager2 = getLayoutManager();
                            Intrinsics.checkNotNull(layoutManager2);
                            if (layoutManager2.canScrollVertically() || Math.abs(i) > Math.abs(i2)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        try {
                            RecyclerView.LayoutManager layoutManager3 = getLayoutManager();
                            Intrinsics.checkNotNull(layoutManager3);
                            if (layoutManager3.canScrollVertically() && Math.abs(i2) > this.mTouchSlop) {
                                RecyclerView.LayoutManager layoutManager4 = getLayoutManager();
                                Intrinsics.checkNotNull(layoutManager4);
                                if (layoutManager4.canScrollHorizontally() || Math.abs(i2) > Math.abs(i)) {
                                    z = true;
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            e.getMessage();
                        }
                    } else {
                        z = false;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
                return z && super.onInterceptTouchEvent(e);
            }
            if (actionMasked == 5) {
                this.mScrollPointerId = e.getPointerId(actionIndex);
                this.mInitialTouchX = (int) (e.getX() + 0.5f);
                this.mInitialTouchY = (int) (e.getY() + 0.5f);
            }
        }
        return super.onInterceptTouchEvent(e);
    }
}
