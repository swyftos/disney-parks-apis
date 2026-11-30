package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class o extends f implements SubMenu {
    private f B;
    private h C;

    public o(Context context, f fVar, h hVar) {
        super(context);
        this.B = fVar;
        this.C = hVar;
    }

    @Override // androidx.appcompat.view.menu.f
    public f D() {
        return this.B.D();
    }

    @Override // androidx.appcompat.view.menu.f
    public boolean G() {
        return this.B.G();
    }

    @Override // androidx.appcompat.view.menu.f
    public boolean H() {
        return this.B.H();
    }

    @Override // androidx.appcompat.view.menu.f
    public boolean I() {
        return this.B.I();
    }

    @Override // androidx.appcompat.view.menu.f
    public void S(f.a aVar) {
        this.B.S(aVar);
    }

    @Override // androidx.appcompat.view.menu.f
    public boolean f(h hVar) {
        return this.B.f(hVar);
    }

    public Menu f0() {
        return this.B;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.C;
    }

    @Override // androidx.appcompat.view.menu.f
    boolean h(f fVar, MenuItem menuItem) {
        return super.h(fVar, menuItem) || this.B.h(fVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.f
    public boolean k(h hVar) {
        return this.B.k(hVar);
    }

    @Override // androidx.appcompat.view.menu.f, android.view.Menu
    public void setGroupDividerEnabled(boolean z6) {
        this.B.setGroupDividerEnabled(z6);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.W(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.Z(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.a0(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.f, android.view.Menu
    public void setQwertyMode(boolean z6) {
        this.B.setQwertyMode(z6);
    }

    @Override // androidx.appcompat.view.menu.f
    public String t() {
        h hVar = this.C;
        int itemId = hVar != null ? hVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.t() + ":" + itemId;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i6) {
        return (SubMenu) super.V(i6);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i6) {
        return (SubMenu) super.Y(i6);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i6) {
        this.C.setIcon(i6);
        return this;
    }
}
