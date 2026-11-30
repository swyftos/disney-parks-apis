package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f1402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f1406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k.a f1409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i f1410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1411k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f1412l;

    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            j.this.e();
        }
    }

    public j(Context context, f fVar, View view, boolean z6, int i6) {
        this(context, fVar, view, z6, i6, 0);
    }

    private i a() {
        Display defaultDisplay = ((WindowManager) this.f1401a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        i cVar = Math.min(point.x, point.y) >= this.f1401a.getResources().getDimensionPixelSize(i.d.f16799c) ? new c(this.f1401a, this.f1406f, this.f1404d, this.f1405e, this.f1403c) : new n(this.f1401a, this.f1402b, this.f1406f, this.f1404d, this.f1405e, this.f1403c);
        cVar.k(this.f1402b);
        cVar.t(this.f1412l);
        cVar.o(this.f1406f);
        cVar.h(this.f1409i);
        cVar.q(this.f1408h);
        cVar.r(this.f1407g);
        return cVar;
    }

    private void l(int i6, int i7, boolean z6, boolean z7) {
        i iVarC = c();
        iVarC.u(z7);
        if (z6) {
            if ((androidx.core.view.m.b(this.f1407g, this.f1406f.getLayoutDirection()) & 7) == 5) {
                i6 -= this.f1406f.getWidth();
            }
            iVarC.s(i6);
            iVarC.v(i7);
            int i8 = (int) ((this.f1401a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            iVarC.p(new Rect(i6 - i8, i7 - i8, i6 + i8, i7 + i8));
        }
        iVarC.show();
    }

    public void b() {
        if (d()) {
            this.f1410j.dismiss();
        }
    }

    public i c() {
        if (this.f1410j == null) {
            this.f1410j = a();
        }
        return this.f1410j;
    }

    public boolean d() {
        i iVar = this.f1410j;
        return iVar != null && iVar.a();
    }

    protected void e() {
        this.f1410j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f1411k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f1406f = view;
    }

    public void g(boolean z6) {
        this.f1408h = z6;
        i iVar = this.f1410j;
        if (iVar != null) {
            iVar.q(z6);
        }
    }

    public void h(int i6) {
        this.f1407g = i6;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f1411k = onDismissListener;
    }

    public void j(k.a aVar) {
        this.f1409i = aVar;
        i iVar = this.f1410j;
        if (iVar != null) {
            iVar.h(aVar);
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
        if (this.f1406f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i6, int i7) {
        if (d()) {
            return true;
        }
        if (this.f1406f == null) {
            return false;
        }
        l(i6, i7, true, true);
        return true;
    }

    public j(Context context, f fVar, View view, boolean z6, int i6, int i7) {
        this.f1407g = 8388611;
        this.f1412l = new a();
        this.f1401a = context;
        this.f1402b = fVar;
        this.f1406f = view;
        this.f1403c = z6;
        this.f1404d = i6;
        this.f1405e = i7;
    }
}
