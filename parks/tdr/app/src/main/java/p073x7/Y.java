package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView;
import ya.M;

/* JADX INFO: compiled from: ActivityNewsDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class Y extends X {
    private static final ViewDataBinding.i F = null;
    private static final SparseIntArray G;
    private long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.progress_bar, 3);
        sparseIntArray.put(R$id.title, 4);
        sparseIntArray.put(R$id.start_at, 5);
        sparseIntArray.put(R$id.news_layout, 6);
        sparseIntArray.put(R$id.error_web_view, 7);
    }

    public Y(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, F, G));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.y, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.E = 1L;
        }
        y();
    }

    private Y(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (OlcWebViewErrorView) objArr[7], (NestedScrollView) objArr[1], (LinearLayout) objArr[6], (ProgressBar) objArr[3], (TextView) objArr[5], (TextView) objArr[4], (OlcToolbar) objArr[2]);
        this.E = -1L;
        this.w.setTag(null);
        this.y.setTag(null);
        B(view);
        r();
    }
}
