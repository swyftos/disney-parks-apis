package com.disney.wdpro.support.sticky_header;

import android.graphics.Canvas;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class e extends RecyclerView.p {
    private RecyclerView.h mAdapter;
    private a mPinnedHeaderAdapter;
    private View mPinnedHeaderView;
    private int mStickyHeaderHeight;
    private b stickyHeaderListener;
    private int mHeaderPosition = -1;
    private final SparseBooleanArray mPinnedViewTypes = new SparseBooleanArray();

    public interface a {
        boolean isPinnedViewType(int i);
    }

    public interface b {
        void a(int i);
    }

    public e() {
    }

    private void a(RecyclerView recyclerView) {
        i(recyclerView);
        this.mHeaderPosition = -1;
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
            int iC = c(iFindFirstVisibleItemPosition);
            int iB = b();
            if (iB == -1 || iC < iB || this.mHeaderPosition == iC) {
                if (iFindFirstVisibleItemPosition < iB) {
                    this.mPinnedHeaderView = null;
                    return;
                }
                return;
            }
            this.mHeaderPosition = iC;
            RecyclerView.g0 g0VarCreateViewHolder = this.mAdapter.createViewHolder(recyclerView, this.mAdapter.getItemViewType(iC));
            this.mAdapter.bindViewHolder(g0VarCreateViewHolder, iC);
            View view = g0VarCreateViewHolder.itemView;
            this.mPinnedHeaderView = view;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -2);
                this.mPinnedHeaderView.setLayoutParams(layoutParams);
            }
            int mode = View.MeasureSpec.getMode(layoutParams.height);
            int size = View.MeasureSpec.getSize(layoutParams.height);
            if (mode == 0) {
                mode = 1073741824;
            }
            int height = (recyclerView.getHeight() - recyclerView.getPaddingTop()) - recyclerView.getPaddingBottom();
            if (size > height) {
                size = height;
            }
            this.mPinnedHeaderView.measure(View.MeasureSpec.makeMeasureSpec((recyclerView.getWidth() - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec(size, mode));
            View view2 = this.mPinnedHeaderView;
            view2.layout(0, 0, view2.getMeasuredWidth(), this.mPinnedHeaderView.getMeasuredHeight());
        }
    }

    private int b() {
        for (int i = 0; i < this.mAdapter.getItemCount(); i++) {
            if (g(this.mAdapter.getItemViewType(i))) {
                return i;
            }
        }
        return -1;
    }

    private int c(int i) {
        if (i > this.mAdapter.getItemCount()) {
            return -1;
        }
        while (i >= 0) {
            if (g(this.mAdapter.getItemViewType(i))) {
                return i;
            }
            i--;
        }
        return -1;
    }

    private View d(RecyclerView recyclerView, int i, int i2) {
        int i3 = 0;
        while (i3 < recyclerView.getChildCount()) {
            View childAt = recyclerView.getChildAt(i3);
            if ((childAt.getTop() > 0 ? childAt.getBottom() + ((i2 == i3 || !f(recyclerView, childAt)) ? 0 : this.mStickyHeaderHeight - childAt.getHeight()) : childAt.getBottom()) > i && childAt.getTop() <= i) {
                return childAt;
            }
            i3++;
        }
        return null;
    }

    private void drawHeader(Canvas canvas, View view, int i) {
        canvas.save();
        canvas.translate(0.0f, i);
        view.draw(canvas);
        canvas.restore();
    }

    private a e() {
        a aVar = this.mPinnedHeaderAdapter;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = this.mAdapter;
        if (aVar2 instanceof a) {
            return aVar2;
        }
        return null;
    }

    private boolean f(RecyclerView recyclerView, View view) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == -1) {
            return false;
        }
        return g(this.mAdapter.getItemViewType(childAdapterPosition));
    }

    private void fixLayoutSize(ViewGroup viewGroup, View view) {
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), 1073741824), viewGroup.getPaddingLeft() + viewGroup.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getHeight(), 0), viewGroup.getPaddingTop() + viewGroup.getPaddingBottom(), view.getLayoutParams().height));
        this.mStickyHeaderHeight = view.getMeasuredHeight();
        view.layout(0, 0, view.getMeasuredWidth(), this.mStickyHeaderHeight);
    }

    private boolean g(int i) {
        if (!this.mPinnedViewTypes.get(i)) {
            try {
                this.mPinnedViewTypes.put(i, e().isPinnedViewType(i));
            } catch (NullPointerException unused) {
            }
        }
        return this.mPinnedViewTypes.get(i);
    }

    private void h() {
        this.mPinnedHeaderView = null;
        this.mPinnedViewTypes.clear();
    }

    private void i(RecyclerView recyclerView) {
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (this.mAdapter != adapter) {
            h();
            this.mAdapter = adapter;
        }
    }

    public void j(b bVar) {
        this.stickyHeaderListener = bVar;
    }

    public boolean k(MotionEvent motionEvent) {
        b bVar;
        if (motionEvent.getY() >= this.mStickyHeaderHeight || (bVar = this.stickyHeaderListener) == null) {
            return false;
        }
        bVar.a(this.mHeaderPosition);
        return true;
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        a(recyclerView);
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.onDrawOver(canvas, recyclerView, c0Var);
        if (this.mPinnedHeaderView != null) {
            int top = 0;
            View childAt = recyclerView.getChildAt(0);
            if (childAt == null || recyclerView.getChildAdapterPosition(childAt) == -1) {
                return;
            }
            int iB = b();
            fixLayoutSize(recyclerView, this.mPinnedHeaderView);
            View viewD = d(recyclerView, this.mPinnedHeaderView.getBottom(), iB);
            if (viewD != null && f(recyclerView, viewD)) {
                top = viewD.getTop() - this.mPinnedHeaderView.getHeight();
            }
            drawHeader(canvas, this.mPinnedHeaderView, top);
        }
    }

    public e(a aVar) {
        this.mPinnedHeaderAdapter = aVar;
    }
}
