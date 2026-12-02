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
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: RouteHeaderDecoration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u0018\u0000 =*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00011B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010$\u001a\u0004\u0018\u00010\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!¢\u0006\u0004\b$\u0010%J/\u0010+\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J'\u0010/\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b/\u00100R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R \u00108\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00028\u0000058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00107R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u000206098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "VH", "Landroidx/recyclerview/widget/RecyclerView$o;", "Lqa/e;", "adapter", "", "renderInline", "<init>", "(Lqa/e;Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "", "position", "h", "(Landroidx/recyclerview/widget/RecyclerView;I)Landroidx/recyclerview/widget/RecyclerView$F;", "k", "(I)Z", "Landroid/view/View;", "header", "Lza/G;", "m", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V", "child", "adapterPos", "layoutPos", "j", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/view/View;II)I", "l", "(ILandroidx/recyclerview/widget/RecyclerView;)Z", "g", "(Landroid/view/View;)I", "i", "", "x", "y", "f", "(FF)Landroid/view/View;", "Landroid/graphics/Rect;", "outRect", "view", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "Landroid/graphics/Canvas;", "c", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "a", "Lqa/e;", "b", "Z", "", "", "Ljava/util/Map;", "headerCache", "", "d", "Ljava/util/List;", "drawnHeaderIds", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a<VH extends RecyclerView.F> extends RecyclerView.o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p049qa.e<VH> adapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean renderInline;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map<Long, VH> headerCache;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List<Long> drawnHeaderIds;

    public /* synthetic */ a(p049qa.e eVar, boolean z, int i, C1338k c1338k) {
        this(eVar, (i & 2) != 0 ? false : z);
    }

    private final int g(View child) {
        return child.getTop() + ((int) child.getTranslationY());
    }

    private final VH h(RecyclerView parent, int position) {
        long jA = this.adapter.a(position);
        VH vh = this.headerCache.get(Long.valueOf(jA));
        if (vh == null) {
            vh = (VH) this.adapter.f(parent);
            View itemView = ((RecyclerView.F) vh).itemView;
            C1346t.e(itemView, "itemView");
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
                int iP0 = parent.p0(childAt);
                if (iP0 != -1 && this.adapter.a(iP0) != jA) {
                    int height = header.getHeight() + h(parent, iP0).itemView.getHeight();
                    C1346t.c(childAt);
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
        for (int i = layoutPos - 1; -1 < i; i--) {
            View childAt = parent.getChildAt(i);
            if (parent.p0(childAt) != -1) {
                C1346t.c(childAt);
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

    public final View f(float x, float y) {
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
            C1346t.e(itemView, "itemView");
            float translationX = itemView.getTranslationX();
            float translationY = itemView.getTranslationY();
            if (x >= itemView.getLeft() + translationX && x <= itemView.getRight() + translationX && y >= itemView.getTop() + translationY && y <= itemView.getBottom() + translationY) {
                return itemView;
            }
        }
        return null;
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
        int i;
        C1346t.f(outRect, "outRect");
        C1346t.f(view, "view");
        C1346t.f(parent, "parent");
        C1346t.f(state, "state");
        int iP0 = parent.p0(view);
        if (iP0 == -1 || !k(iP0)) {
            i = 0;
        } else {
            View view2 = h(parent, iP0).itemView;
            C1346t.c(view2);
            i = i(view2);
        }
        outRect.set(0, i, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
    public void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.B state) {
        boolean z;
        RecyclerView parent2 = parent;
        C1346t.f(c, "c");
        C1346t.f(parent2, "parent");
        C1346t.f(state, "state");
        int childCount = parent2.getChildCount();
        this.drawnHeaderIds.clear();
        boolean z2 = false;
        int i = 0;
        while (i < childCount) {
            boolean z3 = z2;
            View childAt = parent2.getChildAt(i);
            C1346t.c(childAt);
            boolean z4 = g(childAt) > (-childAt.getHeight());
            int iP0 = parent2.p0(childAt);
            if (!z4 || iP0 == -1 || (z3 && !k(iP0))) {
                z2 = z3;
            } else {
                long jA = this.adapter.a(iP0);
                if (jA != -1) {
                    RecyclerView.F fH = h(parent2, iP0);
                    this.adapter.g(fH, iP0);
                    View itemView = fH.itemView;
                    C1346t.e(itemView, "itemView");
                    m(parent2, itemView);
                    View itemView2 = fH.itemView;
                    C1346t.e(itemView2, "itemView");
                    int i2 = i(itemView2);
                    int iJ = j(parent2, childAt, itemView2, iP0, i);
                    int iG = g(childAt) - i2;
                    boolean z5 = fH instanceof e.C0137e;
                    if (z5) {
                        e.C0137e c0137e = (e.C0137e) fH;
                        Boolean isSticky = c0137e.getIsSticky();
                        boolean zBooleanValue = isSticky != null ? isSticky.booleanValue() : false;
                        int heightDiffPx = c0137e.getHeightDiffPx();
                        if (!zBooleanValue ? iG <= 0 : iG <= heightDiffPx) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } else if (iJ == iG || iJ > 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z5) {
                        ((e.C0137e) fH).m(z);
                        m(parent2, itemView2);
                        iJ = j(parent2, childAt, itemView2, iP0, i);
                    }
                    c.save();
                    float left = childAt.getLeft();
                    float f = iJ;
                    c.translate(left, f);
                    itemView2.setTranslationX(left);
                    itemView2.setTranslationY(f);
                    itemView2.draw(c);
                    c.restore();
                    this.drawnHeaderIds.add(Long.valueOf(jA));
                }
                z2 = true;
            }
            i++;
            parent2 = parent;
        }
    }

    public a(p049qa.e<VH> adapter, boolean z) {
        C1346t.f(adapter, "adapter");
        this.adapter = adapter;
        this.renderInline = z;
        this.headerCache = new HashMap();
        this.drawnHeaderIds = new ArrayList();
    }
}
