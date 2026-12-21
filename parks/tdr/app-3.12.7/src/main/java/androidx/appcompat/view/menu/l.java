package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.R$dimen;
import p159m0.C4523s;
import p159m0.Q;

/* JADX INFO: compiled from: MenuPopupHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f15810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f15811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f15814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f15816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private m.a f15817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k f15818j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f15819k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f15820l;

    /* JADX INFO: compiled from: MenuPopupHelper.java */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            l.this.e();
        }
    }

    /* JADX INFO: compiled from: MenuPopupHelper.java */
    static class b {
        static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public l(Context context, g gVar, View view, boolean z10, int i10) {
        this(context, gVar, view, z10, i10, 0);
    }

    private k a() {
        Display defaultDisplay = ((WindowManager) this.f15809a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        b.a(defaultDisplay, point);
        k dVar = Math.min(point.x, point.y) >= this.f15809a.getResources().getDimensionPixelSize(R$dimen.abc_cascading_menus_min_smallest_width) ? new d(this.f15809a, this.f15814f, this.f15812d, this.f15813e, this.f15811c) : new q(this.f15809a, this.f15810b, this.f15814f, this.f15812d, this.f15813e, this.f15811c);
        dVar.k(this.f15810b);
        dVar.u(this.f15820l);
        dVar.o(this.f15814f);
        dVar.e(this.f15817i);
        dVar.r(this.f15816h);
        dVar.s(this.f15815g);
        return dVar;
    }

    private void l(int i10, int i11, boolean z10, boolean z11) {
        k kVarC = c();
        kVarC.v(z11);
        if (z10) {
            if ((C4523s.b(this.f15815g, Q.y(this.f15814f)) & 7) == 5) {
                i10 -= this.f15814f.getWidth();
            }
            kVarC.t(i10);
            kVarC.w(i11);
            int i12 = (int) ((this.f15809a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            kVarC.q(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        kVarC.c();
    }

    public void b() {
        if (d()) {
            this.f15818j.dismiss();
        }
    }

    public k c() {
        if (this.f15818j == null) {
            this.f15818j = a();
        }
        return this.f15818j;
    }

    public boolean d() {
        k kVar = this.f15818j;
        return kVar != null && kVar.a();
    }

    protected void e() {
        this.f15818j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f15819k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f15814f = view;
    }

    public void g(boolean z10) {
        this.f15816h = z10;
        k kVar = this.f15818j;
        if (kVar != null) {
            kVar.r(z10);
        }
    }

    public void h(int i10) {
        this.f15815g = i10;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f15819k = onDismissListener;
    }

    public void j(m.a aVar) {
        this.f15817i = aVar;
        k kVar = this.f15818j;
        if (kVar != null) {
            kVar.e(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f15814f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i10, int i11) {
        if (d()) {
            return true;
        }
        if (this.f15814f == null) {
            return false;
        }
        l(i10, i11, true, true);
        return true;
    }

    public l(Context context, g gVar, View view, boolean z10, int i10, int i11) {
        this.f15815g = 8388611;
        this.f15820l = new a();
        this.f15809a = context;
        this.f15810b = gVar;
        this.f15814f = view;
        this.f15811c = z10;
        this.f15812d = i10;
        this.f15813e = i11;
    }
}
