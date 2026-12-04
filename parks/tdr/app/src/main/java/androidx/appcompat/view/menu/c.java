package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: compiled from: BaseMenuWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f6325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private S.k<p027f0.b, MenuItem> f6326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private S.k<p027f0.c, SubMenu> f6327c;

    c(Context context) {
        this.f6325a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof p027f0.b)) {
            return menuItem;
        }
        p027f0.b bVar = (p027f0.b) menuItem;
        if (this.f6326b == null) {
            this.f6326b = new S.k<>();
        }
        MenuItem menuItem2 = this.f6326b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j jVar = new j(this.f6325a, bVar);
        this.f6326b.put(bVar, jVar);
        return jVar;
    }

    final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof p027f0.c)) {
            return subMenu;
        }
        p027f0.c cVar = (p027f0.c) subMenu;
        if (this.f6327c == null) {
            this.f6327c = new S.k<>();
        }
        SubMenu subMenu2 = this.f6327c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        s sVar = new s(this.f6325a, cVar);
        this.f6327c.put(cVar, sVar);
        return sVar;
    }

    final void e() {
        S.k<p027f0.b, MenuItem> kVar = this.f6326b;
        if (kVar != null) {
            kVar.clear();
        }
        S.k<p027f0.c, SubMenu> kVar2 = this.f6327c;
        if (kVar2 != null) {
            kVar2.clear();
        }
    }

    final void f(int i5) {
        if (this.f6326b == null) {
            return;
        }
        int i6 = 0;
        while (i6 < this.f6326b.getSize()) {
            if (this.f6326b.f(i6).getGroupId() == i5) {
                this.f6326b.h(i6);
                i6--;
            }
            i6++;
        }
    }

    final void g(int i5) {
        if (this.f6326b == null) {
            return;
        }
        for (int i6 = 0; i6 < this.f6326b.getSize(); i6++) {
            if (this.f6326b.f(i6).getItemId() == i5) {
                this.f6326b.h(i6);
                return;
            }
        }
    }
}
