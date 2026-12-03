package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.webview.BrazeWebView;
import ya.M;

/* JADX INFO: renamed from: x7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityBrazeWebViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1998f extends AbstractC1989e {
    private static final ViewDataBinding.i C = null;
    private static final SparseIntArray D;
    private final ConstraintLayout A;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R$id.error_container, 2);
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.progress_bar, 4);
    }

    public C1998f(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, C, D));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.z, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.B = 1L;
        }
        y();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private C1998f(e eVar, View view, Object[] objArr) {
        Object obj = objArr[2];
        super(eVar, view, 0, obj != null ? I6.a((View) obj) : null, (ProgressBar) objArr[4], (OlcToolbar) objArr[3], (BrazeWebView) objArr[1]);
        this.B = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        this.z.setTag(null);
        B(view);
        r();
    }
}
