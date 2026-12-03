package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar;
import ya.M;

/* JADX INFO: renamed from: x7.w4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentAssignBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2155w4 extends AbstractC2146v4 {
    private static final ViewDataBinding.i C = null;
    private static final SparseIntArray D;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R$id.toolbar_online_check_in_assign, 2);
        sparseIntArray.put(R$id.text_how_to_use, 3);
        sparseIntArray.put(R$id.text_notes, 4);
    }

    public C2155w4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, C, D));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.w, true);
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

    private C2155w4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[1], (ConstraintLayout) objArr[0], (TextView) objArr[3], (TextView) objArr[4], (OnlineCheckInGroupToolbar) objArr[2]);
        this.B = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        B(view);
        r();
    }
}
