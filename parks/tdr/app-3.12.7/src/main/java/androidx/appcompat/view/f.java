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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f15558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f15559b;

    /* JADX INFO: compiled from: SupportActionModeWrapper.java */
    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f15560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f15561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<f> f15562c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final k<Menu, Menu> f15563d = new k<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f15561b = context;
            this.f15560a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.f15563d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            o oVar = new o(this.f15561b, (p054e0.a) menu);
            this.f15563d.put(menu, oVar);
            return oVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(b bVar) {
            this.f15560a.onDestroyActionMode(e(bVar));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f15560a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, MenuItem menuItem) {
            return this.f15560a.onActionItemClicked(e(bVar), new j(this.f15561b, (p054e0.b) menuItem));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(b bVar, Menu menu) {
            return this.f15560a.onPrepareActionMode(e(bVar), f(menu));
        }

        public ActionMode e(b bVar) {
            int size = this.f15562c.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = this.f15562c.get(i10);
                if (fVar != null && fVar.f15559b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f15561b, bVar);
            this.f15562c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f15558a = context;
        this.f15559b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f15559b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f15559b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f15558a, (p054e0.a) this.f15559b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f15559b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f15559b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f15559b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f15559b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f15559b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f15559b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f15559b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f15559b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f15559b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f15559b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f15559b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.f15559b.s(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.f15559b.n(i10);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.f15559b.q(i10);
    }
}
