package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: StandaloneActionMode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e extends b implements androidx.appcompat.view.menu.g.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f15551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActionBarContextView f15552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f15553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference<View> f15554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f15555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f15556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f15557i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f15551c = context;
        this.f15552d = actionBarContextView;
        this.f15553e = aVar;
        androidx.appcompat.view.menu.g gVarS = new androidx.appcompat.view.menu.g(actionBarContextView.getContext()).S(1);
        this.f15557i = gVarS;
        gVarS.R(this);
        this.f15556h = z10;
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        return this.f15553e.c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        k();
        this.f15552d.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f15555g) {
            return;
        }
        this.f15555g = true;
        this.f15553e.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference<View> weakReference = this.f15554f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f15557i;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f15552d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f15552d.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f15552d.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f15553e.d(this, this.f15557i);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f15552d.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f15552d.setCustomView(view);
        this.f15554f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i10) {
        o(this.f15551c.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f15552d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i10) {
        r(this.f15551c.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f15552d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z10) {
        super.s(z10);
        this.f15552d.setTitleOptional(z10);
    }
}
