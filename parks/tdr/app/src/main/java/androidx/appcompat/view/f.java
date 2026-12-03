package androidx.appcompat.view;

import S.k;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.o;
import java.util.ArrayList;

/* JADX INFO: compiled from: SupportActionModeWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f6206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f6207b;

    /* JADX INFO: compiled from: SupportActionModeWrapper.java */
    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f6208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f6209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<f> f6210c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final k<Menu, Menu> f6211d = new k<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f6209b = context;
            this.f6208a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.f6211d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            o oVar = new o(this.f6209b, (p027f0.a) menu);
            this.f6211d.put(menu, oVar);
            return oVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(b bVar) {
            this.f6208a.onDestroyActionMode(e(bVar));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f6208a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, MenuItem menuItem) {
            return this.f6208a.onActionItemClicked(e(bVar), new j(this.f6209b, (p027f0.b) menuItem));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(b bVar, Menu menu) {
            return this.f6208a.onPrepareActionMode(e(bVar), f(menu));
        }

        public ActionMode e(b bVar) {
            int size = this.f6210c.size();
            for (int i5 = 0; i5 < size; i5++) {
                f fVar = this.f6210c.get(i5);
                if (fVar != null && fVar.f6207b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f6209b, bVar);
            this.f6210c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f6206a = context;
        this.f6207b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f6207b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f6207b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f6206a, (p027f0.a) this.f6207b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f6207b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f6207b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f6207b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f6207b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f6207b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f6207b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f6207b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f6207b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f6207b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f6207b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f6207b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z4) {
        this.f6207b.s(z4);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i5) {
        this.f6207b.n(i5);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i5) {
        this.f6207b.q(i5);
    }
}
