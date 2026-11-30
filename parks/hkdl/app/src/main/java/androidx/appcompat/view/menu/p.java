package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class p extends m implements SubMenu {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l4.c f1438e;

    p(Context context, l4.c cVar) {
        super(context, cVar);
        this.f1438e = cVar;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.f1438e.clearHeader();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return c(this.f1438e.getItem());
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i6) {
        this.f1438e.setHeaderIcon(i6);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i6) {
        this.f1438e.setHeaderTitle(i6);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        this.f1438e.setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i6) {
        this.f1438e.setIcon(i6);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        this.f1438e.setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f1438e.setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f1438e.setIcon(drawable);
        return this;
    }
}
