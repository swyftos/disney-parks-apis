package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f1322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f1326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k.a f1329i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i f1330j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1331k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f1332l;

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
        Display defaultDisplay = ((WindowManager) this.f1321a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        i cVar = Math.min(point.x, point.y) >= this.f1321a.getResources().getDimensionPixelSize(i.d.f12184c) ? new c(this.f1321a, this.f1326f, this.f1324d, this.f1325e, this.f1323c) : new n(this.f1321a, this.f1322b, this.f1326f, this.f1324d, this.f1325e, this.f1323c);
        cVar.k(this.f1322b);
        cVar.t(this.f1332l);
        cVar.o(this.f1326f);
        cVar.h(this.f1329i);
        cVar.q(this.f1328h);
        cVar.r(this.f1327g);
        return cVar;
    }

    private void l(int i6, int i7, boolean z5, boolean z6) {
        i iVarC = c();
        iVarC.u(z6);
        if (z5) {
            if ((androidx.core.view.o.b(this.f1327g, this.f1326f.getLayoutDirection()) & 7) == 5) {
                i6 -= this.f1326f.getWidth();
            }
            iVarC.s(i6);
            iVarC.v(i7);
            int i8 = (int) ((this.f1321a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            iVarC.p(new Rect(i6 - i8, i7 - i8, i6 + i8, i7 + i8));
        }
        iVarC.show();
    }

    public void b() {
        if (d()) {
            this.f1330j.dismiss();
        }
    }

    public i c() {
        if (this.f1330j == null) {
            this.f1330j = a();
        }
        return this.f1330j;
    }

    public boolean d() {
        i iVar = this.f1330j;
        return iVar != null && iVar.a();
    }

    protected void e() {
        this.f1330j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f1331k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f1326f = view;
    }

    public void g(boolean z5) {
        this.f1328h = z5;
        i iVar = this.f1330j;
        if (iVar != null) {
            iVar.q(z5);
        }
    }

    public void h(int i6) {
        this.f1327g = i6;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f1331k = onDismissListener;
    }

    public void j(k.a aVar) {
        this.f1329i = aVar;
        i iVar = this.f1330j;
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
        if (this.f1326f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i6, int i7) {
        if (d()) {
            return true;
        }
        if (this.f1326f == null) {
            return false;
        }
        l(i6, i7, true, true);
        return true;
    }

    public j(Context context, f fVar, View view, boolean z5, int i6, int i7) {
        this.f1327g = 8388611;
        this.f1332l = new a();
        this.f1321a = context;
        this.f1322b = fVar;
        this.f1326f = view;
        this.f1323c = z5;
        this.f1324d = i6;
        this.f1325e = i7;
    }
}
