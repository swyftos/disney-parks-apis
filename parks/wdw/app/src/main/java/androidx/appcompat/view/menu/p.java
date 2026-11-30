package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class p extends m implements SubMenu {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p4.c f1355e;

    p(Context context, p4.c cVar) {
        super(context, cVar);
        this.f1355e = cVar;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.f1355e.clearHeader();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return c(this.f1355e.getItem());
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i6) {
        this.f1355e.setHeaderIcon(i6);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i6) {
        this.f1355e.setHeaderTitle(i6);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        this.f1355e.setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i6) {
        this.f1355e.setIcon(i6);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        this.f1355e.setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f1355e.setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f1355e.setIcon(drawable);
        return this;
    }
}
