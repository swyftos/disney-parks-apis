package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: SubMenuBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class r extends g implements SubMenu {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private g f15846B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private i f15847C;

    public r(Context context, g gVar, i iVar) {
        super(context);
        this.f15846B = gVar;
        this.f15847C = iVar;
    }

    @Override // androidx.appcompat.view.menu.g
    public g D() {
        return this.f15846B.D();
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean F() {
        return this.f15846B.F();
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean G() {
        return this.f15846B.G();
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean H() {
        return this.f15846B.H();
    }

    @Override // androidx.appcompat.view.menu.g
    public void R(g.a aVar) {
        this.f15846B.R(aVar);
    }

    public Menu e0() {
        return this.f15846B;
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean f(i iVar) {
        return this.f15846B.f(iVar);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f15847C;
    }

    @Override // androidx.appcompat.view.menu.g
    boolean h(g gVar, MenuItem menuItem) {
        return super.h(gVar, menuItem) || this.f15846B.h(gVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean k(i iVar) {
        return this.f15846B.k(iVar);
    }

    @Override // androidx.appcompat.view.menu.g, android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f15846B.setGroupDividerEnabled(z10);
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
        this.f15847C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.g, android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f15846B.setQwertyMode(z10);
    }

    @Override // androidx.appcompat.view.menu.g
    public String t() {
        i iVar = this.f15847C;
        int itemId = iVar != null ? iVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.t() + ":" + itemId;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i10) {
        return (SubMenu) super.U(i10);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i10) {
        return (SubMenu) super.X(i10);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i10) {
        this.f15847C.setIcon(i10);
        return this;
    }
}
