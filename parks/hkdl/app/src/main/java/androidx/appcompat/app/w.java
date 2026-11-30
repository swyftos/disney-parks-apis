package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.l0;
import androidx.core.view.q0;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class w extends androidx.appcompat.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.appcompat.widget.r f1112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Window.Callback f1113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AppCompatDelegateImpl.g f1114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f1115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<androidx.appcompat.app.a.b> f1118g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f1119h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Toolbar.h f1120i;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w.this.A();
        }
    }

    class b implements Toolbar.h {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return w.this.f1113b.onMenuItemSelected(0, menuItem);
        }
    }

    private final class c implements androidx.appcompat.view.menu.k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1123a;

        c() {
        }

        @Override // androidx.appcompat.view.menu.k.a
        public void b(androidx.appcompat.view.menu.f fVar, boolean z6) {
            if (this.f1123a) {
                return;
            }
            this.f1123a = true;
            w.this.f1112a.m();
            w.this.f1113b.onPanelClosed(108, fVar);
            this.f1123a = false;
        }

        @Override // androidx.appcompat.view.menu.k.a
        public boolean c(androidx.appcompat.view.menu.f fVar) {
            w.this.f1113b.onMenuOpened(108, fVar);
            return true;
        }
    }

    private final class d implements androidx.appcompat.view.menu.f.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public void b(androidx.appcompat.view.menu.f fVar) {
            if (w.this.f1112a.c()) {
                w.this.f1113b.onPanelClosed(108, fVar);
            } else if (w.this.f1113b.onPreparePanel(0, null, fVar)) {
                w.this.f1113b.onMenuOpened(108, fVar);
            }
        }
    }

    private class e implements AppCompatDelegateImpl.g {
        e() {
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.g
        public boolean a(int i6) {
            if (i6 != 0) {
                return false;
            }
            w wVar = w.this;
            if (wVar.f1115d) {
                return false;
            }
            wVar.f1112a.f();
            w.this.f1115d = true;
            return false;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.g
        public View onCreatePanelView(int i6) {
            if (i6 == 0) {
                return new View(w.this.f1112a.getContext());
            }
            return null;
        }
    }

    w(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f1120i = bVar;
        t4.j.j(toolbar);
        l0 l0Var = new l0(toolbar, false);
        this.f1112a = l0Var;
        this.f1113b = (Window.Callback) t4.j.j(callback);
        l0Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        l0Var.setWindowTitle(charSequence);
        this.f1114c = new e();
    }

    private Menu z() {
        if (!this.f1116e) {
            this.f1112a.v(new c(), new d());
            this.f1116e = true;
        }
        return this.f1112a.p();
    }

    void A() {
        Menu menuZ = z();
        androidx.appcompat.view.menu.f fVar = menuZ instanceof androidx.appcompat.view.menu.f ? (androidx.appcompat.view.menu.f) menuZ : null;
        if (fVar != null) {
            fVar.e0();
        }
        try {
            menuZ.clear();
            if (!this.f1113b.onCreatePanelMenu(0, menuZ) || !this.f1113b.onPreparePanel(0, null, menuZ)) {
                menuZ.clear();
            }
        } finally {
            if (fVar != null) {
                fVar.d0();
            }
        }
    }

    public void B(int i6, int i7) {
        this.f1112a.i((i6 & i7) | ((~i7) & this.f1112a.n()));
    }

    @Override // androidx.appcompat.app.a
    public boolean f() {
        return this.f1112a.d();
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        if (!this.f1112a.h()) {
            return false;
        }
        this.f1112a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z6) {
        if (z6 == this.f1117f) {
            return;
        }
        this.f1117f = z6;
        int size = this.f1118g.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f1118g.get(i6).a(z6);
        }
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f1112a.n();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        return this.f1112a.getContext();
    }

    @Override // androidx.appcompat.app.a
    public void k() {
        this.f1112a.setVisibility(8);
    }

    @Override // androidx.appcompat.app.a
    public boolean l() {
        this.f1112a.r().removeCallbacks(this.f1119h);
        q0.d0(this.f1112a.r(), this.f1119h);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        super.m(configuration);
    }

    @Override // androidx.appcompat.app.a
    void n() {
        this.f1112a.r().removeCallbacks(this.f1119h);
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i6, KeyEvent keyEvent) {
        Menu menuZ = z();
        if (menuZ == null) {
            return false;
        }
        menuZ.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuZ.performShortcut(i6, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public boolean p(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            q();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean q() {
        return this.f1112a.b();
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z6) {
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z6) {
        B(z6 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z6) {
        B(z6 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z6) {
    }

    @Override // androidx.appcompat.app.a
    public void v(boolean z6) {
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f1112a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void x(CharSequence charSequence) {
        this.f1112a.setWindowTitle(charSequence);
    }
}
