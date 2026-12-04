package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.Y;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class ExpandedMenuView extends ListView implements g.b, n, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f6275c = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f6276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6277b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.n
    public void a(g gVar) {
        this.f6276a = gVar;
    }

    @Override // androidx.appcompat.view.menu.g.b
    public boolean d(i iVar) {
        return this.f6276a.L(iVar, 0);
    }

    public int getWindowAnimations() {
        return this.f6277b;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i5, long j5) {
        d((i) getAdapter().getItem(i5));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        Y yV = Y.v(context, attributeSet, f6275c, i5, 0);
        if (yV.s(0)) {
            setBackgroundDrawable(yV.g(0));
        }
        if (yV.s(1)) {
            setDivider(yV.g(1));
        }
        yV.w();
    }
}
