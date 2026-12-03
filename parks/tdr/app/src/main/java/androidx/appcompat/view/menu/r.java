package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: SubMenuBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class r extends g implements SubMenu {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private g f6494B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private i f6495C;

    public r(Context context, g gVar, i iVar) {
        super(context);
        this.f6494B = gVar;
        this.f6495C = iVar;
    }

    @Override // androidx.appcompat.view.menu.g
    public g D() {
        return this.f6494B.D();
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean F() {
        return this.f6494B.F();
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean G() {
        return this.f6494B.G();
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean H() {
        return this.f6494B.H();
    }

    @Override // androidx.appcompat.view.menu.g
    public void R(g.a aVar) {
        this.f6494B.R(aVar);
    }

    public Menu e0() {
        return this.f6494B;
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean f(i iVar) {
        return this.f6494B.f(iVar);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f6495C;
    }

    @Override // androidx.appcompat.view.menu.g
    boolean h(g gVar, MenuItem menuItem) {
        return super.h(gVar, menuItem) || this.f6494B.h(gVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean k(i iVar) {
        return this.f6494B.k(iVar);
    }

    @Override // androidx.appcompat.view.menu.g, android.view.Menu
    public void setGroupDividerEnabled(boolean z4) {
        this.f6494B.setGroupDividerEnabled(z4);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.V(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.Y(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.Z(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f6495C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.g, android.view.Menu
    public void setQwertyMode(boolean z4) {
        this.f6494B.setQwertyMode(z4);
    }

    @Override // androidx.appcompat.view.menu.g
    public String t() {
        i iVar = this.f6495C;
        int itemId = iVar != null ? iVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.t() + ":" + itemId;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i5) {
        return (SubMenu) super.U(i5);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i5) {
        return (SubMenu) super.X(i5);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i5) {
        this.f6495C.setIcon(i5);
        return this;
    }
}
