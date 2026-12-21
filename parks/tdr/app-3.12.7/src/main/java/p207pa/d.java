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
import p144kotlin.jvm.internal.C4448t;
import p159m0.W;

/* JADX INFO: compiled from: DoubleHeaderDecoration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0004B%\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00028\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J?\u0010\u001e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ?\u0010 \u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010!\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0014¢\u0006\u0004\b(\u0010'J\r\u0010)\u001a\u00020\u0014¢\u0006\u0004\b)\u0010'J\u001f\u0010-\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*¢\u0006\u0004\b/\u0010.J/\u00105\u001a\u00020\u00142\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J'\u00109\u001a\u00020\u00142\u0006\u00108\u001a\u0002072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b;\u0010<R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R \u0010D\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00028\u00010A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010CR \u0010F\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00028\u00000A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010CR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020B0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020B0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010I¨\u0006M"}, d2 = {"Lpa/d;", "Landroidx/recyclerview/widget/RecyclerView$F;", "H", "S", "Landroidx/recyclerview/widget/RecyclerView$o;", "Lpa/a;", "adapter", "", "renderInline", "<init>", "(Lpa/a;Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "", "position", "p", "(Landroidx/recyclerview/widget/RecyclerView;I)Landroidx/recyclerview/widget/RecyclerView$F;", "n", "Landroid/view/View;", "header", "Lza/G;", "v", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V", "t", "(I)Z", "s", "child", "subHeader", "adapterPos", "layoutPos", "r", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/view/View;Landroid/view/View;II)I", "o", "u", "(ILandroidx/recyclerview/widget/RecyclerView;)Z", "m", "(Landroid/view/View;)I", "q", "h", "()V", "j", "i", "", "x", "y", "k", "(FF)Landroid/view/View;", "l", "Landroid/graphics/Rect;", "outRect", "view", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "Landroid/graphics/Canvas;", "c", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "w", "(Landroidx/recyclerview/widget/RecyclerView;)V", "a", "Lpa/a;", "b", "Z", "", "", "Ljava/util/Map;", "subHeaderCache", "d", "headerCache", "", "e", "Ljava/util/List;", "drawnSubHeaderIds", "f", "drawnHeaderIds", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d<H extends RecyclerView.F, S extends RecyclerView.F> extends RecyclerView.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a<H, S> adapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean renderInline;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<Long, S> subHeaderCache;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Map<Long, H> headerCache;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<Long> drawnSubHeaderIds;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<Long> drawnHeaderIds;

    public d(a<H, S> adapter, boolean z10) {
        C4448t.f(adapter, "adapter");
        this.adapter = adapter;
        this.renderInline = z10;
        this.subHeaderCache = new HashMap();
        this.headerCache = new HashMap();
        this.drawnSubHeaderIds = new ArrayList();
        this.drawnHeaderIds = new ArrayList();
    }

    private final int m(View child) {
        return child.getTop() + ((int) child.getTranslationY());
    }

    private final H n(RecyclerView parent, int position) {
        long jA = this.adapter.a(position);
        H h10 = this.headerCache.get(Long.valueOf(jA));
        if (h10 != null) {
            return h10;
        }
        H h11 = (H) this.adapter.i(parent);
        View itemView = h11.itemView;
        C4448t.e(itemView, "itemView");
        this.adapter.h(h11, position);
        v(parent, itemView);
        this.headerCache.put(Long.valueOf(jA), h11);
        return h11;
    }

    private final int o(RecyclerView parent, View child, View header, View subHeader, int adapterPos, int layoutPos) {
        int iM = (m(child) - header.getHeight()) - q(subHeader);
        if (!u(layoutPos, parent)) {
            return iM;
        }
        int childCount = parent.getChildCount();
        long jA = this.adapter.a(adapterPos);
        while (true) {
            layoutPos++;
            if (layoutPos < childCount) {
                View childAt = parent.getChildAt(layoutPos);
                int iR0 = parent.r0(childAt);
                if (iR0 != -1 && this.adapter.a(iR0) != jA) {
                    int height = header.getHeight() + n(parent, iR0).itemView.getHeight();
                    C4448t.c(childAt);
                    int iM2 = (m(childAt) - height) - q(subHeader);
                    if (iM2 >= 0) {
                        break;
                    }
                    return iM2;
                }
            } else {
                break;
            }
        }
        return Math.max(0, iM);
    }

    private final S p(RecyclerView parent, int position) {
        long jE = this.adapter.e(position);
        S s10 = this.subHeaderCache.get(Long.valueOf(jE));
        if (s10 != null) {
            return s10;
        }
        S s11 = (S) this.adapter.c(parent);
        View itemView = s11.itemView;
        C4448t.e(itemView, "itemView");
        this.adapter.b(s11, position);
        v(parent, itemView);
        this.subHeaderCache.put(Long.valueOf(jE), s11);
        return s11;
    }

    private final int q(View header) {
        if (this.renderInline) {
            return 0;
        }
        return header.getHeight();
    }

    private final int r(RecyclerView parent, View child, View header, View subHeader, int adapterPos, int layoutPos) {
        int iM = m(child) - q(subHeader);
        if (u(layoutPos, parent)) {
            int childCount = parent.getChildCount();
            long jA = this.adapter.a(adapterPos);
            long jE = this.adapter.e(adapterPos);
            for (int i10 = layoutPos + 1; i10 < childCount; i10++) {
                View childAt = parent.getChildAt(i10);
                int iR0 = parent.r0(childAt);
                if (iR0 != -1) {
                    long jA2 = this.adapter.a(iR0);
                    if (this.adapter.e(iR0) != jE) {
                        int iQ = q(subHeader) + p(parent, iR0).itemView.getHeight();
                        if (jA2 != jA) {
                            iQ += n(parent, iR0).itemView.getHeight();
                        }
                        C4448t.c(childAt);
                        int iM2 = m(childAt) - iQ;
                        if (iM2 >= header.getHeight()) {
                            break;
                        }
                        return iM2;
                    }
                }
            }
        }
        return Math.max(header.getHeight(), iM);
    }

    private final boolean s(int position) {
        if (position == 0) {
            return true;
        }
        return this.adapter.a(position) != this.adapter.a(position + (-1));
    }

    private final boolean t(int position) {
        if (position == 0) {
            return true;
        }
        return this.adapter.e(position) != this.adapter.e(position + (-1));
    }

    private final boolean u(int layoutPos, RecyclerView parent) {
        for (int i10 = layoutPos - 1; -1 < i10; i10--) {
            View childAt = parent.getChildAt(i10);
            if (parent.r0(childAt) != -1) {
                C4448t.c(childAt);
                if (m(childAt) > (-childAt.getHeight())) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void v(RecyclerView parent, View header) {
        header.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(parent.getWidth(), 1073741824), parent.getPaddingLeft() + parent.getPaddingRight(), header.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(parent.getHeight(), 0), parent.getPaddingTop() + parent.getPaddingBottom(), header.getLayoutParams().height));
        header.layout(0, 0, header.getMeasuredWidth(), header.getMeasuredHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int x(RecyclerView recyclerView, View it) {
        C4448t.f(it, "it");
        return recyclerView.r0(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(int i10) {
        return i10 != -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
        int iQ;
        C4448t.f(outRect, "outRect");
        C4448t.f(view, "view");
        C4448t.f(parent, "parent");
        C4448t.f(state, "state");
        int iR0 = parent.r0(view);
        if (iR0 == -1 || !t(iR0)) {
            iQ = 0;
        } else {
            int height = s(iR0) ? n(parent, iR0).itemView.getHeight() : 0;
            View itemView = p(parent, iR0).itemView;
            C4448t.e(itemView, "itemView");
            iQ = height + q(itemView);
        }
        outRect.set(0, iQ, 0, 0);
    }

    public final void h() {
        j();
        i();
    }

    public final void i() {
        this.headerCache.clear();
    }

    public final void j() {
        this.subHeaderCache.clear();
    }

    public final View k(float x10, float y10) {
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

    public final View l(float x10, float y10) {
        List<Long> list = this.drawnSubHeaderIds;
        Map<Long, S> map = this.subHeaderCache;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Long, S> entry : map.entrySet()) {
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
    public void onDrawOver(Canvas c10, RecyclerView parent, RecyclerView.B state) {
        d<H, S> dVar;
        RecyclerView recyclerView;
        C4448t.f(c10, "c");
        C4448t.f(parent, "parent");
        C4448t.f(state, "state");
        int childCount = parent.getChildCount();
        this.drawnSubHeaderIds.clear();
        this.drawnHeaderIds.clear();
        int i10 = 0;
        boolean z10 = false;
        while (i10 < childCount) {
            View childAt = parent.getChildAt(i10);
            C4448t.c(childAt);
            boolean z11 = this.m(childAt) > (-childAt.getHeight());
            int iR0 = parent.r0(childAt);
            if (!z11 || iR0 == -1 || (z10 && !this.t(iR0))) {
                dVar = this;
                recyclerView = parent;
            } else {
                RecyclerView.F fN = this.n(parent, iR0);
                this.adapter.h(fN, iR0);
                View itemView = fN.itemView;
                C4448t.e(itemView, "itemView");
                this.v(parent, itemView);
                View view = fN.itemView;
                C4448t.e(view, "let(...)");
                RecyclerView.F fP = this.p(parent, iR0);
                this.adapter.b(fP, iR0);
                View itemView2 = fP.itemView;
                C4448t.e(itemView2, "itemView");
                this.v(parent, itemView2);
                View view2 = fP.itemView;
                C4448t.e(view2, "let(...)");
                c10.save();
                recyclerView = parent;
                dVar = this;
                float left = childAt.getLeft();
                float fR = dVar.r(recyclerView, childAt, view, view2, iR0, i10);
                c10.translate(left, fR);
                view2.setTranslationX(left);
                view2.setTranslationY(fR);
                view2.draw(c10);
                c10.restore();
                if (!z10 || dVar.s(iR0)) {
                    c10.save();
                    float left2 = childAt.getLeft();
                    float fO = dVar.o(recyclerView, childAt, view, view2, iR0, i10);
                    c10.translate(left2, fO);
                    view.setTranslationX(left2);
                    view.setTranslationY(fO);
                    view.draw(c10);
                    c10.restore();
                    dVar.drawnHeaderIds.add(Long.valueOf(dVar.adapter.a(iR0)));
                }
                dVar.drawnSubHeaderIds.add(Long.valueOf(dVar.adapter.e(iR0)));
                z10 = true;
            }
            i10++;
            this = dVar;
            parent = recyclerView;
        }
    }

    public final void w(final RecyclerView parent) {
        C4448t.f(parent, "parent");
        Iterator it = m.y(m.I(W.a(parent), new l() { // from class: pa.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(d.x(parent, (View) obj));
            }
        }), new l() { // from class: pa.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(d.y(((Integer) obj).intValue()));
            }
        }).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            H h10 = this.headerCache.get(Long.valueOf(this.adapter.a(iIntValue)));
            if (h10 != null) {
                this.adapter.h(h10, iIntValue);
                View itemView = h10.itemView;
                C4448t.e(itemView, "itemView");
                v(parent, itemView);
            }
            S s10 = this.subHeaderCache.get(Long.valueOf(this.adapter.e(iIntValue)));
            if (s10 != null) {
                this.adapter.b(s10, iIntValue);
                View itemView2 = s10.itemView;
                C4448t.e(itemView2, "itemView");
                v(parent, itemView2);
            }
        }
    }
}
