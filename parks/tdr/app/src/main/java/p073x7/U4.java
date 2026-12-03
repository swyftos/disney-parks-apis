package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: compiled from: FragmentEntryRequestConflictBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class U4 extends T4 {
    private static final ViewDataBinding.i M = null;
    private static final SparseIntArray N;
    private final ConstraintLayout J;
    private final ScrollView K;
    private long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.confirm_conflict_text, 4);
        sparseIntArray.put(R$id.selected_show_text, 5);
        sparseIntArray.put(R$id.title_divider, 6);
        sparseIntArray.put(R$id.show_image, 7);
        sparseIntArray.put(R$id.show_name, 8);
        sparseIntArray.put(R$id.open_and_curtain_bold_time_text_view, 9);
        sparseIntArray.put(R$id.barrier, 10);
        sparseIntArray.put(R$id.use_time_divider, 11);
        sparseIntArray.put(R$id.reservation_of_near_text, 12);
        sparseIntArray.put(R$id.reservation_list_divider, 13);
        sparseIntArray.put(R$id.reservation_list_container, 14);
    }

    public U4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 15, M, N));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.L;
            this.L = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.K, true);
            M.g(this.y, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.L = 1L;
        }
        y();
    }

    private U4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Barrier) objArr[10], (TextView) objArr[4], (TextView) objArr[1], (BoldTimeTextView) objArr[9], (LinearLayout) objArr[14], (View) objArr[13], (TextView) objArr[12], (TextView) objArr[5], (FacilityIconView) objArr[7], (TextView) objArr[8], (View) objArr[6], (OlcToolbar) objArr[3], (View) objArr[11]);
        this.L = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.J = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[2];
        this.K = scrollView;
        scrollView.setTag(null);
        this.y.setTag(null);
        B(view);
        r();
    }
}
