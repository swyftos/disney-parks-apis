package p207pa;

import Ka.l;
import Ta.m;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.F;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p159m0.W;

/* JADX INFO: compiled from: StickyHeaderDecoration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\u0018\u0000 A*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00014B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010%\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u001d¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u0004\u0018\u00010\u00142\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)¢\u0006\u0004\b,\u0010-J'\u00100\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b2\u00103R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R \u0010<\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00028\u0000088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u0002090=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lpa/h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "H", "Landroidx/recyclerview/widget/RecyclerView$o;", "Lpa/e;", "adapter", "", "renderInline", "<init>", "(Lpa/e;Z)V", "", "itemAdapterPosition", "r", "(I)Z", "position", "m", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "j", "(Landroidx/recyclerview/widget/RecyclerView;I)Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "child", "header", "adapterPos", "layoutPos", "l", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/view/View;II)I", "k", "(Landroid/view/View;)I", "Lza/G;", "n", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V", "Landroid/graphics/Rect;", "outRect", "view", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "h", "()V", "", "x", "y", "i", "(FF)Landroid/view/View;", "Landroid/graphics/Canvas;", "canvas", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "o", "(Landroidx/recyclerview/widget/RecyclerView;)V", "a", "Lpa/e;", "b", "Z", "", "", "c", "Ljava/util/Map;", "headerCache", "", "d", "Ljava/util/List;", "drawnHeaderIds", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h<H extends RecyclerView.F> extends RecyclerView.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e<H> adapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean renderInline;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<Long, H> headerCache;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<Long> drawnHeaderIds;

    public /* synthetic */ h(e eVar, boolean z10, int i10, C4440k c4440k) {
        this(eVar, (i10 & 2) != 0 ? false : z10);
    }

    private final H j(RecyclerView parent, int position) {
        long jA = this.adapter.a(position);
        H h10 = this.headerCache.get(Long.valueOf(jA));
        if (h10 != null) {
            return h10;
        }
        H h11 = (H) this.adapter.f(parent);
        View itemView = h11.itemView;
        C4448t.e(itemView, "itemView");
        this.adapter.g(h11, position);
        n(parent, itemView);
        this.headerCache.put(Long.valueOf(jA), h11);
        return h11;
    }

    private final int k(View header) {
        if (this.renderInline) {
            return 0;
        }
        return header.getHeight();
    }

    private final int l(RecyclerView parent, View child, View header, int adapterPos, int layoutPos) {
        int iK = k(header);
        int y10 = ((int) child.getY()) - iK;
        if (layoutPos != 0) {
            return y10;
        }
        int childCount = parent.getChildCount();
        long jA = this.adapter.a(adapterPos);
        for (int i10 = 1; i10 < childCount; i10++) {
            int iR0 = parent.r0(parent.getChildAt(i10));
            if (iR0 != -1 && this.adapter.a(iR0) != jA) {
                int y11 = ((int) parent.getChildAt(i10).getY()) - (iK + j(parent, iR0).itemView.getHeight());
                if (y11 >= 0) {
                    break;
                }
                return y11;
            }
        }
        return Math.max(0, y10);
    }

    private final boolean m(int position) {
        return this.adapter.a(position) != -1;
    }

    private final void n(RecyclerView parent, View header) {
        header.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(parent.getMeasuredWidth(), 1073741824), parent.getPaddingLeft() + parent.getPaddingRight(), header.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(parent.getMeasuredHeight(), 0), parent.getPaddingTop() + parent.getPaddingBottom(), header.getLayoutParams().height));
        header.layout(0, 0, header.getMeasuredWidth(), header.getMeasuredHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(RecyclerView recyclerView, View it) {
        C4448t.f(it, "it");
        return recyclerView.r0(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(int i10) {
        return i10 != -1;
    }

    private final boolean r(int itemAdapterPosition) {
        return itemAdapterPosition == 0 || this.adapter.a(itemAdapterPosition + (-1)) != this.adapter.a(itemAdapterPosition);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
        int iK;
        C4448t.f(outRect, "outRect");
        C4448t.f(view, "view");
        C4448t.f(parent, "parent");
        C4448t.f(state, "state");
        int iR0 = parent.r0(view);
        if (iR0 != -1 && m(iR0) && r(iR0)) {
            View itemView = j(parent, iR0).itemView;
            C4448t.e(itemView, "itemView");
            iK = k(itemView);
        } else {
            iK = 0;
        }
        outRect.set(0, iK, 0, 0);
    }

    public final void h() {
        this.headerCache.clear();
    }

    public final View i(float x10, float y10) {
        List<Long> list = this.drawnHeaderIds;
        Map<Long, H> map = this.headerCache;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Long, H> entry : map.entrySet()) {
            if (list.contains(Long.valueOf(entry.getKey().longValue()))) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            View itemView = ((RecyclerView.F) it.next()).itemView;
            C4448t.e(itemView, "itemView");
            float translationX = itemView.getTranslationX();
            float translationY = itemView.getTranslationY();
            if (x10 >= itemView.getLeft() + translationX && x10 <= itemView.getRight() + translationX && y10 >= itemView.getTop() + translationY && y10 <= itemView.getBottom() + translationY) {
                return itemView;
            }
        }
        return null;
    }

    public final void o(final RecyclerView parent) {
        C4448t.f(parent, "parent");
        Iterator it = m.y(m.I(W.a(parent), new l() { // from class: pa.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(h.p(parent, (View) obj));
            }
        }), new l() { // from class: pa.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(h.q(((Integer) obj).intValue()));
            }
        }).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            H h10 = this.headerCache.get(Long.valueOf(this.adapter.a(iIntValue)));
            if (h10 != null) {
                this.adapter.g(h10, iIntValue);
                View itemView = h10.itemView;
                C4448t.e(itemView, "itemView");
                n(parent, itemView);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0085  */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDrawOver(Canvas canvas, RecyclerView parent, RecyclerView.B state) {
        h<H> hVar;
        RecyclerView recyclerView;
        C4448t.f(canvas, "canvas");
        C4448t.f(parent, "parent");
        C4448t.f(state, "state");
        int childCount = parent.getChildCount();
        this.drawnHeaderIds.clear();
        long j10 = -1;
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = parent.getChildAt(i10);
            int iR0 = parent.r0(childAt);
            if (iR0 == -1 || !this.m(iR0)) {
                hVar = this;
                recyclerView = parent;
            } else {
                long jA = this.adapter.a(iR0);
                if (jA != j10) {
                    RecyclerView.F fJ = this.j(parent, iR0);
                    this.adapter.g(fJ, iR0);
                    View itemView = fJ.itemView;
                    C4448t.e(itemView, "itemView");
                    this.n(parent, itemView);
                    View view = fJ.itemView;
                    C4448t.e(view, "let(...)");
                    canvas.save();
                    int left = childAt.getLeft();
                    C4448t.c(childAt);
                    hVar = this;
                    recyclerView = parent;
                    float f10 = left;
                    float fL = hVar.l(recyclerView, childAt, view, iR0, i10);
                    canvas.translate(f10, fL);
                    view.setTranslationX(f10);
                    view.setTranslationY(fL);
                    view.draw(canvas);
                    canvas.restore();
                    hVar.drawnHeaderIds.add(Long.valueOf(hVar.adapter.a(iR0)));
                    j10 = jA;
                } else {
                    hVar = this;
                    recyclerView = parent;
                }
            }
            i10++;
            this = hVar;
            parent = recyclerView;
        }
    }

    public h(e<H> adapter, boolean z10) {
        C4448t.f(adapter, "adapter");
        this.adapter = adapter;
        this.renderInline = z10;
        this.headerCache = new HashMap();
        this.drawnHeaderIds = new ArrayList();
    }
}
