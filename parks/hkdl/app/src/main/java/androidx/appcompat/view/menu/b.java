package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.l1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f1288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l1<l4.b, MenuItem> f1289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l1<l4.c, SubMenu> f1290c;

    b(Context context) {
        this.f1288a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof l4.b)) {
            return menuItem;
        }
        l4.b bVar = (l4.b) menuItem;
        if (this.f1289b == null) {
            this.f1289b = new l1<>();
        }
        MenuItem menuItem2 = this.f1289b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemWrapperICS menuItemWrapperICS = new MenuItemWrapperICS(this.f1288a, bVar);
        this.f1289b.put(bVar, menuItemWrapperICS);
        return menuItemWrapperICS;
    }

    final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof l4.c)) {
            return subMenu;
        }
        l4.c cVar = (l4.c) subMenu;
        if (this.f1290c == null) {
            this.f1290c = new l1<>();
        }
        SubMenu subMenu2 = this.f1290c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        p pVar = new p(this.f1288a, cVar);
        this.f1290c.put(cVar, pVar);
        return pVar;
    }

    final void e() {
        l1<l4.b, MenuItem> l1Var = this.f1289b;
        if (l1Var != null) {
            l1Var.clear();
        }
        l1<l4.c, SubMenu> l1Var2 = this.f1290c;
        if (l1Var2 != null) {
            l1Var2.clear();
        }
    }

    final void f(int i6) {
        if (this.f1289b == null) {
            return;
        }
        int i7 = 0;
        while (i7 < this.f1289b.getSize()) {
            if (this.f1289b.i(i7).getGroupId() == i6) {
                this.f1289b.k(i7);
                i7--;
            }
            i7++;
        }
    }

    final void g(int i6) {
        if (this.f1289b == null) {
            return;
        }
        for (int i7 = 0; i7 < this.f1289b.getSize(); i7++) {
            if (this.f1289b.i(i7).getItemId() == i6) {
                this.f1289b.k(i7);
                return;
            }
        }
    }
}
