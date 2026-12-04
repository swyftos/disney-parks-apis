package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import ya.M;

/* JADX INFO: compiled from: FragmentUnlockTutorialBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class A6 extends AbstractC2184z6 {
    private static final ViewDataBinding.i C = null;
    private static final SparseIntArray D;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R$id.layout_online_check_in_video, 2);
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.text_title, 4);
    }

    public A6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, C, D));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.y, true);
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

    private A6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (OnlineCheckInVideoView) objArr[2], (TextView) objArr[1], (TextView) objArr[4], (OlcToolbar) objArr[3]);
        this.B = -1L;
        this.w.setTag(null);
        this.y.setTag(null);
        B(view);
        r();
    }
}
