package androidx.appcompat.view.menu;

import Ta.C1309s;
import Ta.Q;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.R$dimen;

/* JADX INFO: compiled from: MenuPopupHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f6458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f6462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private m.a f6465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k f6466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f6467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f6468l;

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

    public l(Context context, g gVar, View view, boolean z4, int i5) {
        this(context, gVar, view, z4, i5, 0);
    }

    private k a() {
        Display defaultDisplay = ((WindowManager) this.f6457a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        b.a(defaultDisplay, point);
        k dVar = Math.min(point.x, point.y) >= this.f6457a.getResources().getDimensionPixelSize(R$dimen.abc_cascading_menus_min_smallest_width) ? new d(this.f6457a, this.f6462f, this.f6460d, this.f6461e, this.f6459c) : new q(this.f6457a, this.f6458b, this.f6462f, this.f6460d, this.f6461e, this.f6459c);
        dVar.k(this.f6458b);
        dVar.u(this.f6468l);
        dVar.o(this.f6462f);
        dVar.e(this.f6465i);
        dVar.r(this.f6464h);
        dVar.s(this.f6463g);
        return dVar;
    }

    private void l(int i5, int i6, boolean z4, boolean z5) {
        k kVarC = c();
        kVarC.v(z5);
        if (z4) {
            if ((C1309s.b(this.f6463g, Q.y(this.f6462f)) & 7) == 5) {
                i5 -= this.f6462f.getWidth();
            }
            kVarC.t(i5);
            kVarC.w(i6);
            int i7 = (int) ((this.f6457a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            kVarC.q(new Rect(i5 - i7, i6 - i7, i5 + i7, i6 + i7));
        }
        kVarC.c();
    }

    public void b() {
        if (d()) {
            this.f6466j.dismiss();
        }
    }

    public k c() {
        if (this.f6466j == null) {
            this.f6466j = a();
        }
        return this.f6466j;
    }

    public boolean d() {
        k kVar = this.f6466j;
        return kVar != null && kVar.a();
    }

    protected void e() {
        this.f6466j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f6467k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f6462f = view;
    }

    public void g(boolean z4) {
        this.f6464h = z4;
        k kVar = this.f6466j;
        if (kVar != null) {
            kVar.r(z4);
        }
    }

    public void h(int i5) {
        this.f6463g = i5;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f6467k = onDismissListener;
    }

    public void j(m.a aVar) {
        this.f6465i = aVar;
        k kVar = this.f6466j;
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
        if (this.f6462f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i5, int i6) {
        if (d()) {
            return true;
        }
        if (this.f6462f == null) {
            return false;
        }
        l(i5, i6, true, true);
        return true;
    }

    public l(Context context, g gVar, View view, boolean z4, int i5, int i6) {
        this.f6463g = 8388611;
        this.f6468l = new a();
        this.f6457a = context;
        this.f6458b = gVar;
        this.f6462f = view;
        this.f6459c = z4;
        this.f6460d = i5;
        this.f6461e = i6;
    }
}
