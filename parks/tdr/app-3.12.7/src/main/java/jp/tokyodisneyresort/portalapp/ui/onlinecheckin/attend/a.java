package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend;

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

/* JADX INFO: compiled from: RouteHeaderDecoration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u0018\u0000 =*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00011B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010$\u001a\u0004\u0018\u00010\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!¢\u0006\u0004\b$\u0010%J/\u0010+\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J'\u0010/\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b/\u00100R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R \u00108\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00028\u0000058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00107R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u000206098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "VH", "Landroidx/recyclerview/widget/RecyclerView$o;", "Lpa/e;", "adapter", "", "renderInline", "<init>", "(Lpa/e;Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "", "position", "h", "(Landroidx/recyclerview/widget/RecyclerView;I)Landroidx/recyclerview/widget/RecyclerView$F;", "k", "(I)Z", "Landroid/view/View;", "header", "Lza/G;", "m", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V", "child", "adapterPos", "layoutPos", "j", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/view/View;II)I", "l", "(ILandroidx/recyclerview/widget/RecyclerView;)Z", "g", "(Landroid/view/View;)I", "i", "", "x", "y", "f", "(FF)Landroid/view/View;", "Landroid/graphics/Rect;", "outRect", "view", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "Landroid/graphics/Canvas;", "c", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "a", "Lpa/e;", "b", "Z", "", "", "Ljava/util/Map;", "headerCache", "", "d", "Ljava/util/List;", "drawnHeaderIds", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a<VH extends RecyclerView.F> extends RecyclerView.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p207pa.e<VH> adapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean renderInline;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<Long, VH> headerCache;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<Long> drawnHeaderIds;

    public /* synthetic */ a(p207pa.e eVar, boolean z10, int i10, C4440k c4440k) {
        this(eVar, (i10 & 2) != 0 ? false : z10);
    }

    private final int g(View child) {
        return child.getTop() + ((int) child.getTranslationY());
    }

    private final VH h(RecyclerView parent, int position) {
        long jA = this.adapter.a(position);
        VH vh = this.headerCache.get(Long.valueOf(jA));
        if (vh == null) {
            vh = (VH) this.adapter.f(parent);
            View itemView = vh.itemView;
            C4448t.e(itemView, "itemView");
            if (jA != -1) {
                this.adapter.g(vh, position);
                m(parent, itemView);
            } else {
                itemView.measure(View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
                itemView.layout(0, 0, 0, 0);
            }
            this.headerCache.put(Long.valueOf(jA), vh);
        }
        return vh;
    }

    private final int i(View header) {
        if (this.renderInline) {
            return 0;
        }
        return header.getHeight();
    }

    private final int j(RecyclerView parent, View child, View header, int adapterPos, int layoutPos) {
        int iG = g(child) - i(header);
        if (!l(layoutPos, parent)) {
            return iG;
        }
        int childCount = parent.getChildCount();
        long jA = this.adapter.a(adapterPos);
        while (true) {
            layoutPos++;
            if (layoutPos < childCount) {
                View childAt = parent.getChildAt(layoutPos);
                int iR0 = parent.r0(childAt);
                if (iR0 != -1 && this.adapter.a(iR0) != jA) {
                    int height = header.getHeight() + h(parent, iR0).itemView.getHeight();
                    C4448t.c(childAt);
                    int iG2 = g(childAt) - height;
                    if (iG2 >= 0) {
                        break;
                    }
                    return iG2;
                }
            } else {
                break;
            }
        }
        return Math.max(0, iG);
    }

    private final boolean k(int position) {
        long jA = this.adapter.a(position);
        if (jA == -1) {
            return false;
        }
        if (position == 0) {
            return true;
        }
        long jA2 = this.adapter.a(position - 1);
        return jA2 == -1 || jA != jA2;
    }

    private final boolean l(int layoutPos, RecyclerView parent) {
        for (int i10 = layoutPos - 1; -1 < i10; i10--) {
            View childAt = parent.getChildAt(i10);
            if (parent.r0(childAt) != -1) {
                C4448t.c(childAt);
                if (g(childAt) > (-childAt.getHeight())) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void m(RecyclerView parent, View header) {
        header.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(parent.getWidth(), 1073741824), parent.getPaddingLeft() + parent.getPaddingRight(), header.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(parent.getHeight(), 0), parent.getPaddingTop() + parent.getPaddingBottom(), header.getLayoutParams().height));
        header.layout(0, 0, header.getMeasuredWidth(), header.getMeasuredHeight());
    }

    public final View f(float x10, float y10) {
        List<Long> list = this.drawnHeaderIds;
        Map<Long, VH> map = this.headerCache;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Long, VH> entry : map.entrySet()) {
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

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
        int i10;
        C4448t.f(outRect, "outRect");
        C4448t.f(view, "view");
        C4448t.f(parent, "parent");
        C4448t.f(state, "state");
        int iR0 = parent.r0(view);
        if (iR0 == -1 || !k(iR0)) {
            i10 = 0;
        } else {
            View view2 = h(parent, iR0).itemView;
            C4448t.c(view2);
            i10 = i(view2);
        }
        outRect.set(0, i10, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDrawOver(Canvas c10, RecyclerView parent, RecyclerView.B state) {
        boolean z10;
        RecyclerView parent2 = parent;
        C4448t.f(c10, "c");
        C4448t.f(parent2, "parent");
        C4448t.f(state, "state");
        int childCount = parent2.getChildCount();
        this.drawnHeaderIds.clear();
        boolean z11 = false;
        int i10 = 0;
        while (i10 < childCount) {
            boolean z12 = z11;
            View childAt = parent2.getChildAt(i10);
            C4448t.c(childAt);
            boolean z13 = g(childAt) > (-childAt.getHeight());
            int iR0 = parent2.r0(childAt);
            if (!z13 || iR0 == -1 || (z12 && !k(iR0))) {
                z11 = z12;
            } else {
                long jA = this.adapter.a(iR0);
                if (jA != -1) {
                    RecyclerView.F fH = h(parent2, iR0);
                    this.adapter.g(fH, iR0);
                    View itemView = fH.itemView;
                    C4448t.e(itemView, "itemView");
                    m(parent2, itemView);
                    View itemView2 = fH.itemView;
                    C4448t.e(itemView2, "itemView");
                    int i11 = i(itemView2);
                    int iJ = j(parent2, childAt, itemView2, iR0, i10);
                    int iG = g(childAt) - i11;
                    boolean z14 = fH instanceof e.C0406e;
                    if (z14) {
                        e.C0406e c0406e = (e.C0406e) fH;
                        Boolean isSticky = c0406e.getIsSticky();
                        boolean zBooleanValue = isSticky != null ? isSticky.booleanValue() : false;
                        int heightDiffPx = c0406e.getHeightDiffPx();
                        if (!zBooleanValue ? iG <= 0 : iG <= heightDiffPx) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                    } else if (iJ == iG || iJ > 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z14) {
                        ((e.C0406e) fH).m(z10);
                        m(parent2, itemView2);
                        iJ = j(parent2, childAt, itemView2, iR0, i10);
                    }
                    c10.save();
                    float left = childAt.getLeft();
                    float f10 = iJ;
                    c10.translate(left, f10);
                    itemView2.setTranslationX(left);
                    itemView2.setTranslationY(f10);
                    itemView2.draw(c10);
                    c10.restore();
                    this.drawnHeaderIds.add(Long.valueOf(jA));
                }
                z11 = true;
            }
            i10++;
            parent2 = parent;
        }
    }

    public a(p207pa.e<VH> adapter, boolean z10) {
        C4448t.f(adapter, "adapter");
        this.adapter = adapter;
        this.renderInline = z10;
        this.headerCache = new HashMap();
        this.drawnHeaderIds = new ArrayList();
    }
}
