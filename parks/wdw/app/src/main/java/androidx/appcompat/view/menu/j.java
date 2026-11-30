package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f1319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f1323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k.a f1326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i f1327j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1328k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f1329l;

    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            j.this.e();
        }
    }

    public j(Context context, f fVar, View view, boolean z5, int i6) {
        this(context, fVar, view, z5, i6, 0);
    }

    private i a() {
        Display defaultDisplay = ((WindowManager) this.f1318a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        i cVar = Math.min(point.x, point.y) >= this.f1318a.getResources().getDimensionPixelSize(i.d.abc_cascading_menus_min_smallest_width) ? new c(this.f1318a, this.f1323f, this.f1321d, this.f1322e, this.f1320c) : new n(this.f1318a, this.f1319b, this.f1323f, this.f1321d, this.f1322e, this.f1320c);
        cVar.k(this.f1319b);
        cVar.t(this.f1329l);
        cVar.o(this.f1323f);
        cVar.h(this.f1326i);
        cVar.q(this.f1325h);
        cVar.r(this.f1324g);
        return cVar;
    }

    private void l(int i6, int i7, boolean z5, boolean z6) {
        i iVarC = c();
        iVarC.u(z6);
        if (z5) {
            if ((androidx.core.view.o.b(this.f1324g, this.f1323f.getLayoutDirection()) & 7) == 5) {
                i6 -= this.f1323f.getWidth();
            }
            iVarC.s(i6);
            iVarC.v(i7);
            int i8 = (int) ((this.f1318a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            iVarC.p(new Rect(i6 - i8, i7 - i8, i6 + i8, i7 + i8));
        }
        iVarC.show();
    }

    public void b() {
        if (d()) {
            this.f1327j.dismiss();
        }
    }

    public i c() {
        if (this.f1327j == null) {
            this.f1327j = a();
        }
        return this.f1327j;
    }

    public boolean d() {
        i iVar = this.f1327j;
        return iVar != null && iVar.a();
    }

    protected void e() {
        this.f1327j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f1328k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f1323f = view;
    }

    public void g(boolean z5) {
        this.f1325h = z5;
        i iVar = this.f1327j;
        if (iVar != null) {
            iVar.q(z5);
        }
    }

    public void h(int i6) {
        this.f1324g = i6;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f1328k = onDismissListener;
    }

    public void j(k.a aVar) {
        this.f1326i = aVar;
        i iVar = this.f1327j;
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
        if (this.f1323f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i6, int i7) {
        if (d()) {
            return true;
        }
        if (this.f1323f == null) {
            return false;
        }
        l(i6, i7, true, true);
        return true;
    }

    public j(Context context, f fVar, View view, boolean z5, int i6, int i7) {
        this.f1324g = 8388611;
        this.f1329l = new a();
        this.f1318a = context;
        this.f1319b = fVar;
        this.f1323f = view;
        this.f1320c = z5;
        this.f1321d = i6;
        this.f1322e = i7;
    }
}
