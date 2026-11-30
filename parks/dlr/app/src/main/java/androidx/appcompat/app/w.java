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
import androidx.core.view.r0;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class w extends androidx.appcompat.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.appcompat.widget.r f1032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Window.Callback f1033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AppCompatDelegateImpl.g f1034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f1035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<androidx.appcompat.app.a.b> f1038g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f1039h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Toolbar.h f1040i;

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
            return w.this.f1033b.onMenuItemSelected(0, menuItem);
        }
    }

    private final class c implements androidx.appcompat.view.menu.k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1043a;

        c() {
        }

        @Override // androidx.appcompat.view.menu.k.a
        public void b(androidx.appcompat.view.menu.f fVar, boolean z5) {
            if (this.f1043a) {
                return;
            }
            this.f1043a = true;
            w.this.f1032a.m();
            w.this.f1033b.onPanelClosed(108, fVar);
            this.f1043a = false;
        }

        @Override // androidx.appcompat.view.menu.k.a
        public boolean c(androidx.appcompat.view.menu.f fVar) {
            w.this.f1033b.onMenuOpened(108, fVar);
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
            if (w.this.f1032a.c()) {
                w.this.f1033b.onPanelClosed(108, fVar);
            } else if (w.this.f1033b.onPreparePanel(0, null, fVar)) {
                w.this.f1033b.onMenuOpened(108, fVar);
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
            if (wVar.f1035d) {
                return false;
            }
            wVar.f1032a.f();
            w.this.f1035d = true;
            return false;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.g
        public View onCreatePanelView(int i6) {
            if (i6 == 0) {
                return new View(w.this.f1032a.getContext());
            }
            return null;
        }
    }

    w(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f1040i = bVar;
        x4.j.j(toolbar);
        l0 l0Var = new l0(toolbar, false);
        this.f1032a = l0Var;
        this.f1033b = (Window.Callback) x4.j.j(callback);
        l0Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        l0Var.setWindowTitle(charSequence);
        this.f1034c = new e();
    }

    private Menu z() {
        if (!this.f1036e) {
            this.f1032a.v(new c(), new d());
            this.f1036e = true;
        }
        return this.f1032a.p();
    }

    void A() {
        Menu menuZ = z();
        androidx.appcompat.view.menu.f fVar = menuZ instanceof androidx.appcompat.view.menu.f ? (androidx.appcompat.view.menu.f) menuZ : null;
        if (fVar != null) {
            fVar.e0();
        }
        try {
            menuZ.clear();
            if (!this.f1033b.onCreatePanelMenu(0, menuZ) || !this.f1033b.onPreparePanel(0, null, menuZ)) {
                menuZ.clear();
            }
        } finally {
            if (fVar != null) {
                fVar.d0();
            }
        }
    }

    public void B(int i6, int i7) {
        this.f1032a.i((i6 & i7) | ((~i7) & this.f1032a.n()));
    }

    @Override // androidx.appcompat.app.a
    public boolean f() {
        return this.f1032a.d();
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        if (!this.f1032a.h()) {
            return false;
        }
        this.f1032a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z5) {
        if (z5 == this.f1037f) {
            return;
        }
        this.f1037f = z5;
        int size = this.f1038g.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f1038g.get(i6).onMenuVisibilityChanged(z5);
        }
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f1032a.n();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        return this.f1032a.getContext();
    }

    @Override // androidx.appcompat.app.a
    public void k() {
        this.f1032a.setVisibility(8);
    }

    @Override // androidx.appcompat.app.a
    public boolean l() {
        this.f1032a.r().removeCallbacks(this.f1039h);
        r0.f0(this.f1032a.r(), this.f1039h);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        super.m(configuration);
    }

    @Override // androidx.appcompat.app.a
    void n() {
        this.f1032a.r().removeCallbacks(this.f1039h);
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
        return this.f1032a.b();
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z5) {
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z5) {
        B(z5 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z5) {
        B(z5 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z5) {
        B(z5 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void v(boolean z5) {
    }

    @Override // androidx.appcompat.app.a
    public void w(boolean z5) {
    }

    @Override // androidx.appcompat.app.a
    public void x(CharSequence charSequence) {
        this.f1032a.setWindowTitle(charSequence);
    }
}
