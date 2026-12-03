package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: StandaloneActionMode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e extends b implements androidx.appcompat.view.menu.g.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f6199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActionBarContextView f6200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f6201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference<View> f6202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f6205i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z4) {
        this.f6199c = context;
        this.f6200d = actionBarContextView;
        this.f6201e = aVar;
        androidx.appcompat.view.menu.g gVarS = new androidx.appcompat.view.menu.g(actionBarContextView.getContext()).S(1);
        this.f6205i = gVarS;
        gVarS.R(this);
        this.f6204h = z4;
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        return this.f6201e.c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        k();
        this.f6200d.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f6203g) {
            return;
        }
        this.f6203g = true;
        this.f6201e.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference<View> weakReference = this.f6202f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f6205i;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f6200d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f6200d.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f6200d.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f6201e.d(this, this.f6205i);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f6200d.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f6200d.setCustomView(view);
        this.f6202f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i5) {
        o(this.f6199c.getString(i5));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f6200d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i5) {
        r(this.f6199c.getString(i5));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f6200d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z4) {
        super.s(z4);
        this.f6200d.setTitleOptional(z4);
    }
}
