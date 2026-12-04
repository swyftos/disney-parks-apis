package p049qa;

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
import n0.W;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: StickyHeaderDecoration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\u0018\u0000 A*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00014B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010%\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u001d¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u0004\u0018\u00010\u00142\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)¢\u0006\u0004\b,\u0010-J'\u00100\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b2\u00103R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R \u0010<\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00028\u0000088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u0002090=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lqa/h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "H", "Landroidx/recyclerview/widget/RecyclerView$o;", "Lqa/e;", "adapter", "", "renderInline", "<init>", "(Lqa/e;Z)V", "", "itemAdapterPosition", "r", "(I)Z", "position", "m", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "j", "(Landroidx/recyclerview/widget/RecyclerView;I)Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "child", "header", "adapterPos", "layoutPos", "l", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/view/View;II)I", "k", "(Landroid/view/View;)I", "Lza/G;", "n", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V", "Landroid/graphics/Rect;", "outRect", "view", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "h", "()V", "", "x", "y", "i", "(FF)Landroid/view/View;", "Landroid/graphics/Canvas;", "canvas", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "o", "(Landroidx/recyclerview/widget/RecyclerView;)V", "a", "Lqa/e;", "b", "Z", "", "", "c", "Ljava/util/Map;", "headerCache", "", "d", "Ljava/util/List;", "drawnHeaderIds", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class h<H extends RecyclerView.F> extends RecyclerView.o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e<H> adapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean renderInline;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map<Long, H> headerCache;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List<Long> drawnHeaderIds;

    public /* synthetic */ h(e eVar, boolean z, int i, C1338k c1338k) {
        this(eVar, (i & 2) != 0 ? false : z);
    }

    private final H j(RecyclerView parent, int position) {
        long jA = this.adapter.a(position);
        H h = this.headerCache.get(Long.valueOf(jA));
        if (h != null) {
            return h;
        }
        H h2 = (H) this.adapter.f(parent);
        View itemView = ((RecyclerView.F) h2).itemView;
        C1346t.e(itemView, "itemView");
        this.adapter.g(h2, position);
        n(parent, itemView);
        this.headerCache.put(Long.valueOf(jA), h2);
        return h2;
    }

    private final int k(View header) {
        if (this.renderInline) {
            return 0;
        }
        return header.getHeight();
    }

    private final int l(RecyclerView parent, View child, View header, int adapterPos, int layoutPos) {
        int iK = k(header);
        int y = ((int) child.getY()) - iK;
        if (layoutPos != 0) {
            return y;
        }
        int childCount = parent.getChildCount();
        long jA = this.adapter.a(adapterPos);
        for (int i = 1; i < childCount; i++) {
            int iP0 = parent.p0(parent.getChildAt(i));
            if (iP0 != -1 && this.adapter.a(iP0) != jA) {
                int y2 = ((int) parent.getChildAt(i).getY()) - (iK + j(parent, iP0).itemView.getHeight());
                if (y2 >= 0) {
                    break;
                }
                return y2;
            }
        }
        return Math.max(0, y);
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
        C1346t.f(it, "it");
        return recyclerView.p0(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(int i) {
        return i != -1;
    }

    private final boolean r(int itemAdapterPosition) {
        return itemAdapterPosition == 0 || this.adapter.a(itemAdapterPosition + (-1)) != this.adapter.a(itemAdapterPosition);
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
        int iK;
        C1346t.f(outRect, "outRect");
        C1346t.f(view, "view");
        C1346t.f(parent, "parent");
        C1346t.f(state, "state");
        int iP0 = parent.p0(view);
        if (iP0 != -1 && m(iP0) && r(iP0)) {
            View itemView = j(parent, iP0).itemView;
            C1346t.e(itemView, "itemView");
            iK = k(itemView);
        } else {
            iK = 0;
        }
        outRect.set(0, iK, 0, 0);
    }

    public final void h() {
        this.headerCache.clear();
    }

    public final View i(float x, float y) {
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
            C1346t.e(itemView, "itemView");
            float translationX = itemView.getTranslationX();
            float translationY = itemView.getTranslationY();
            if (x >= itemView.getLeft() + translationX && x <= itemView.getRight() + translationX && y >= itemView.getTop() + translationY && y <= itemView.getBottom() + translationY) {
                return itemView;
            }
        }
        return null;
    }

    public final void o(final RecyclerView parent) {
        C1346t.f(parent, "parent");
        Iterator it = m.y(m.I(W.a(parent), new l() { // from class: qa.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(h.p(parent, (View) obj));
            }
        }), new l() { // from class: qa.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(h.q(((Integer) obj).intValue()));
            }
        }).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            H h = this.headerCache.get(Long.valueOf(this.adapter.a(iIntValue)));
            if (h != null) {
                this.adapter.g(h, iIntValue);
                View itemView = ((RecyclerView.F) h).itemView;
                C1346t.e(itemView, "itemView");
                n(parent, itemView);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0085  */
    public void onDrawOver(Canvas canvas, RecyclerView parent, RecyclerView.B state) {
        h<H> hVar;
        RecyclerView recyclerView;
        C1346t.f(canvas, "canvas");
        C1346t.f(parent, "parent");
        C1346t.f(state, "state");
        int childCount = parent.getChildCount();
        this.drawnHeaderIds.clear();
        long j = -1;
        int i = 0;
        while (i < childCount) {
            View childAt = parent.getChildAt(i);
            int iP0 = parent.p0(childAt);
            if (iP0 == -1 || !this.m(iP0)) {
                hVar = this;
                recyclerView = parent;
            } else {
                long jA = this.adapter.a(iP0);
                if (jA != j) {
                    RecyclerView.F fJ = this.j(parent, iP0);
                    this.adapter.g(fJ, iP0);
                    View itemView = fJ.itemView;
                    C1346t.e(itemView, "itemView");
                    this.n(parent, itemView);
                    View view = fJ.itemView;
                    C1346t.e(view, "let(...)");
                    canvas.save();
                    int left = childAt.getLeft();
                    C1346t.c(childAt);
                    hVar = this;
                    recyclerView = parent;
                    float f = left;
                    float fL = hVar.l(recyclerView, childAt, view, iP0, i);
                    canvas.translate(f, fL);
                    view.setTranslationX(f);
                    view.setTranslationY(fL);
                    view.draw(canvas);
                    canvas.restore();
                    hVar.drawnHeaderIds.add(Long.valueOf(hVar.adapter.a(iP0)));
                    j = jA;
                } else {
                    hVar = this;
                    recyclerView = parent;
                }
            }
            i++;
            this = hVar;
            parent = recyclerView;
        }
    }

    public h(e<H> adapter, boolean z) {
        C1346t.f(adapter, "adapter");
        this.adapter = adapter;
        this.renderInline = z;
        this.headerCache = new HashMap();
        this.drawnHeaderIds = new ArrayList();
    }
}
