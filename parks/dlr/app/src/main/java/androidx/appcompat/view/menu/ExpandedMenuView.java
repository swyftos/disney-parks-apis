package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.h0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class ExpandedMenuView extends ListView implements f.b, l, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f1169c = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f1170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1171b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.f.b
    public boolean b(h hVar) {
        return this.f1170a.M(hVar, 0);
    }

    @Override // androidx.appcompat.view.menu.l
    public void c(f fVar) {
        this.f1170a = fVar;
    }

    public int getWindowAnimations() {
        return this.f1171b;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
        b((h) getAdapter().getItem(i6));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        h0 h0VarV = h0.v(context, attributeSet, f1169c, i6, 0);
        if (h0VarV.s(0)) {
            setBackgroundDrawable(h0VarV.g(0));
        }
        if (h0VarV.s(1)) {
            setDivider(h0VarV.g(1));
        }
        h0VarV.x();
    }
}
