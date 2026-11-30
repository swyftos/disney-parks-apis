package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.l1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f1208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l1<p4.b, MenuItem> f1209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l1<p4.c, SubMenu> f1210c;

    b(Context context) {
        this.f1208a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof p4.b)) {
            return menuItem;
        }
        p4.b bVar = (p4.b) menuItem;
        if (this.f1209b == null) {
            this.f1209b = new l1<>();
        }
        MenuItem menuItem2 = this.f1209b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemWrapperICS menuItemWrapperICS = new MenuItemWrapperICS(this.f1208a, bVar);
        this.f1209b.put(bVar, menuItemWrapperICS);
        return menuItemWrapperICS;
    }

    final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof p4.c)) {
            return subMenu;
        }
        p4.c cVar = (p4.c) subMenu;
        if (this.f1210c == null) {
            this.f1210c = new l1<>();
        }
        SubMenu subMenu2 = this.f1210c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        p pVar = new p(this.f1208a, cVar);
        this.f1210c.put(cVar, pVar);
        return pVar;
    }

    final void e() {
        l1<p4.b, MenuItem> l1Var = this.f1209b;
        if (l1Var != null) {
            l1Var.clear();
        }
        l1<p4.c, SubMenu> l1Var2 = this.f1210c;
        if (l1Var2 != null) {
            l1Var2.clear();
        }
    }

    final void f(int i6) {
        if (this.f1209b == null) {
            return;
        }
        int i7 = 0;
        while (i7 < this.f1209b.getSize()) {
            if (this.f1209b.i(i7).getGroupId() == i6) {
                this.f1209b.k(i7);
                i7--;
            }
            i7++;
        }
    }

    final void g(int i6) {
        if (this.f1209b == null) {
            return;
        }
        for (int i7 = 0; i7 < this.f1209b.getSize(); i7++) {
            if (this.f1209b.i(i7).getItemId() == i6) {
                this.f1209b.k(i7);
                return;
            }
        }
    }
}
