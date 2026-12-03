package androidx.appcompat.app;

import Ta.Q;
import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.F;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.c0;
import java.util.ArrayList;

/* JADX INFO: compiled from: ToolbarActionBar.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class w extends androidx.appcompat.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final F f6125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Window.Callback f6126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final g.f f6127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f6128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<androidx.appcompat.app.a.b> f6131g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f6132h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Toolbar.h f6133i;

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w.this.z();
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    class b implements Toolbar.h {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return w.this.f6126b.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private final class c implements androidx.appcompat.view.menu.m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6136a;

        c() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z4) {
            if (this.f6136a) {
                return;
            }
            this.f6136a = true;
            w.this.f6125a.q();
            w.this.f6126b.onPanelClosed(108, gVar);
            this.f6136a = false;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            w.this.f6126b.onMenuOpened(108, gVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private final class d implements androidx.appcompat.view.menu.g.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (w.this.f6125a.e()) {
                w.this.f6126b.onPanelClosed(108, gVar);
            } else if (w.this.f6126b.onPreparePanel(0, null, gVar)) {
                w.this.f6126b.onMenuOpened(108, gVar);
            }
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private class e implements g.f {
        e() {
        }

        @Override // androidx.appcompat.app.g.f
        public boolean a(int i5) {
            if (i5 != 0) {
                return false;
            }
            w wVar = w.this;
            if (wVar.f6128d) {
                return false;
            }
            wVar.f6125a.f();
            w.this.f6128d = true;
            return false;
        }

        @Override // androidx.appcompat.app.g.f
        public View onCreatePanelView(int i5) {
            if (i5 == 0) {
                return new View(w.this.f6125a.getContext());
            }
            return null;
        }
    }

    w(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f6133i = bVar;
        p062m0.h.g(toolbar);
        c0 c0Var = new c0(toolbar, false);
        this.f6125a = c0Var;
        this.f6126b = (Window.Callback) p062m0.h.g(callback);
        c0Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        c0Var.setWindowTitle(charSequence);
        this.f6127c = new e();
    }

    private Menu y() {
        if (!this.f6129e) {
            this.f6125a.t(new c(), new d());
            this.f6129e = true;
        }
        return this.f6125a.j();
    }

    public void A(int i5, int i6) {
        this.f6125a.i((i5 & i6) | ((~i6) & this.f6125a.v()));
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        return this.f6125a.b();
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        if (!this.f6125a.h()) {
            return false;
        }
        this.f6125a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z4) {
        if (z4 == this.f6130f) {
            return;
        }
        this.f6130f = z4;
        int size = this.f6131g.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f6131g.get(i5).a(z4);
        }
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f6125a.v();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        return this.f6125a.getContext();
    }

    @Override // androidx.appcompat.app.a
    public boolean l() {
        this.f6125a.m().removeCallbacks(this.f6132h);
        Q.c0(this.f6125a.m(), this.f6132h);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        super.m(configuration);
    }

    @Override // androidx.appcompat.app.a
    void n() {
        this.f6125a.m().removeCallbacks(this.f6132h);
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i5, KeyEvent keyEvent) {
        Menu menuY = y();
        if (menuY == null) {
            return false;
        }
        menuY.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuY.performShortcut(i5, keyEvent, 0);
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
        return this.f6125a.c();
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z4) {
        A(z4 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z4) {
        A(z4 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void v(CharSequence charSequence) {
        this.f6125a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f6125a.setWindowTitle(charSequence);
    }

    void z() {
        Menu menuY = y();
        androidx.appcompat.view.menu.g gVar = menuY instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menuY : null;
        if (gVar != null) {
            gVar.d0();
        }
        try {
            menuY.clear();
            if (!this.f6126b.onCreatePanelMenu(0, menuY) || !this.f6126b.onPreparePanel(0, null, menuY)) {
                menuY.clear();
            }
        } finally {
            if (gVar != null) {
                gVar.c0();
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z4) {
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z4) {
    }
}
