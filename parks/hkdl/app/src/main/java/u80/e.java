package u80;

import android.graphics.Canvas;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class e extends RecyclerView.p {
    private RecyclerView.h mAdapter;
    private a mPinnedHeaderAdapter;
    private View mPinnedHeaderView;
    private int mStickyHeaderHeight;
    private b stickyHeaderListener;
    private int mHeaderPosition = -1;
    private final SparseBooleanArray mPinnedViewTypes = new SparseBooleanArray();

    public interface a {
        boolean H(int i);
    }

    public interface b {
        void a(int i);
    }

    public e() {
    }

    private void d(RecyclerView recyclerView) {
        n(recyclerView);
        this.mHeaderPosition = -1;
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
            int iG = g(iFindFirstVisibleItemPosition);
            int iF = f();
            if (iF == -1 || iG < iF || this.mHeaderPosition == iG) {
                if (iFindFirstVisibleItemPosition < iF) {
                    this.mPinnedHeaderView = null;
                    return;
                }
                return;
            }
            this.mHeaderPosition = iG;
            RecyclerView.f0 f0VarCreateViewHolder = this.mAdapter.createViewHolder(recyclerView, this.mAdapter.getItemViewType(iG));
            this.mAdapter.bindViewHolder(f0VarCreateViewHolder, iG);
            View view = f0VarCreateViewHolder.itemView;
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

    private void e(Canvas canvas, View view, int i) {
        canvas.save();
        canvas.translate(0.0f, i);
        view.draw(canvas);
        canvas.restore();
    }

    private int f() {
        for (int i = 0; i < this.mAdapter.getItemCount(); i++) {
            if (l(this.mAdapter.getItemViewType(i))) {
                return i;
            }
        }
        return -1;
    }

    private int g(int i) {
        if (i > this.mAdapter.getItemCount()) {
            return -1;
        }
        while (i >= 0) {
            if (l(this.mAdapter.getItemViewType(i))) {
                return i;
            }
            i--;
        }
        return -1;
    }

    private void h(ViewGroup viewGroup, View view) {
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), 1073741824), viewGroup.getPaddingLeft() + viewGroup.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getHeight(), 0), viewGroup.getPaddingTop() + viewGroup.getPaddingBottom(), view.getLayoutParams().height));
        this.mStickyHeaderHeight = view.getMeasuredHeight();
        view.layout(0, 0, view.getMeasuredWidth(), this.mStickyHeaderHeight);
    }

    private View i(RecyclerView recyclerView, int i, int i2) {
        int i3 = 0;
        while (i3 < recyclerView.getChildCount()) {
            View childAt = recyclerView.getChildAt(i3);
            if ((childAt.getTop() > 0 ? childAt.getBottom() + ((i2 == i3 || !k(recyclerView, childAt)) ? 0 : this.mStickyHeaderHeight - childAt.getHeight()) : childAt.getBottom()) > i && childAt.getTop() <= i) {
                return childAt;
            }
            i3++;
        }
        return null;
    }

    private a j() {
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

    private boolean k(RecyclerView recyclerView, View view) {
        int iX0 = recyclerView.x0(view);
        if (iX0 == -1) {
            return false;
        }
        return l(this.mAdapter.getItemViewType(iX0));
    }

    private boolean l(int i) {
        if (!this.mPinnedViewTypes.get(i)) {
            try {
                this.mPinnedViewTypes.put(i, j().H(i));
            } catch (NullPointerException unused) {
            }
        }
        return this.mPinnedViewTypes.get(i);
    }

    private void m() {
        this.mPinnedHeaderView = null;
        this.mPinnedViewTypes.clear();
    }

    private void n(RecyclerView recyclerView) {
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (this.mAdapter != adapter) {
            m();
            this.mAdapter = adapter;
        }
    }

    public void o(b bVar) {
        this.stickyHeaderListener = bVar;
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
        d(recyclerView);
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
        super.onDrawOver(canvas, recyclerView, b0Var);
        if (this.mPinnedHeaderView != null) {
            int top = 0;
            View childAt = recyclerView.getChildAt(0);
            if (childAt == null || recyclerView.x0(childAt) == -1) {
                return;
            }
            int iF = f();
            h(recyclerView, this.mPinnedHeaderView);
            View viewI = i(recyclerView, this.mPinnedHeaderView.getBottom(), iF);
            if (viewI != null && k(recyclerView, viewI)) {
                top = viewI.getTop() - this.mPinnedHeaderView.getHeight();
            }
            e(canvas, this.mPinnedHeaderView, top);
        }
    }

    public boolean p(MotionEvent motionEvent) {
        b bVar;
        if (motionEvent.getY() >= this.mStickyHeaderHeight || (bVar = this.stickyHeaderListener) == null) {
            return false;
        }
        bVar.a(this.mHeaderPosition);
        return true;
    }

    public e(a aVar) {
        this.mPinnedHeaderAdapter = aVar;
    }
}
