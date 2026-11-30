package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.view.menu.f f1956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f1957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final androidx.appcompat.view.menu.j f1958d;

    class a implements androidx.appcompat.view.menu.f.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            x.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public void b(androidx.appcompat.view.menu.f fVar) {
        }
    }

    class b implements PopupWindow.OnDismissListener {
        b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            x.this.getClass();
        }
    }

    public x(Context context, View view) {
        this(context, view, 0);
    }

    public Menu a() {
        return this.f1956b;
    }

    public void b() {
        this.f1958d.k();
    }

    public x(Context context, View view, int i6) {
        this(context, view, i6, i.a.I, 0);
    }

    public x(Context context, View view, int i6, int i7, int i8) {
        this.f1955a = context;
        this.f1957c = view;
        androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(context);
        this.f1956b = fVar;
        fVar.S(new a());
        androidx.appcompat.view.menu.j jVar = new androidx.appcompat.view.menu.j(context, fVar, view, false, i7, i8);
        this.f1958d = jVar;
        jVar.h(i6);
        jVar.i(new b());
    }
}
