package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: compiled from: BaseMenuWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f15677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private S.k<p054e0.b, MenuItem> f15678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private S.k<p054e0.c, SubMenu> f15679c;

    c(Context context) {
        this.f15677a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof p054e0.b)) {
            return menuItem;
        }
        p054e0.b bVar = (p054e0.b) menuItem;
        if (this.f15678b == null) {
            this.f15678b = new S.k<>();
        }
        MenuItem menuItem2 = this.f15678b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j jVar = new j(this.f15677a, bVar);
        this.f15678b.put(bVar, jVar);
        return jVar;
    }

    final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof p054e0.c)) {
            return subMenu;
        }
        p054e0.c cVar = (p054e0.c) subMenu;
        if (this.f15679c == null) {
            this.f15679c = new S.k<>();
        }
        SubMenu subMenu2 = this.f15679c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        s sVar = new s(this.f15677a, cVar);
        this.f15679c.put(cVar, sVar);
        return sVar;
    }

    final void e() {
        S.k<p054e0.b, MenuItem> kVar = this.f15678b;
        if (kVar != null) {
            kVar.clear();
        }
        S.k<p054e0.c, SubMenu> kVar2 = this.f15679c;
        if (kVar2 != null) {
            kVar2.clear();
        }
    }

    final void f(int i10) {
        if (this.f15678b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f15678b.getSize()) {
            if (this.f15678b.f(i11).getGroupId() == i10) {
                this.f15678b.h(i11);
                i11--;
            }
            i11++;
        }
    }

    final void g(int i10) {
        if (this.f15678b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f15678b.getSize(); i11++) {
            if (this.f15678b.f(i11).getItemId() == i10) {
                this.f15678b.h(i11);
                return;
            }
        }
    }
}
