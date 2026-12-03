package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import ya.M;

/* JADX INFO: renamed from: x7.q6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPriorityPassConfirmScreenBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2104q6 extends AbstractC2095p6 {
    private static final ViewDataBinding.i M = null;
    private static final SparseIntArray N;
    private final ConstraintLayout K;
    private long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.attraction_icon, 4);
        sparseIntArray.put(R$id.attraction_name, 5);
        sparseIntArray.put(R$id.title_divider, 6);
        sparseIntArray.put(R$id.use_time_title, 7);
        sparseIntArray.put(R$id.use_time, 8);
        sparseIntArray.put(R$id.use_time_caption, 9);
        sparseIntArray.put(R$id.use_time_divider, 10);
        sparseIntArray.put(R$id.ticket_num, 11);
        sparseIntArray.put(R$id.ticket_list_label, 12);
        sparseIntArray.put(R$id.ticket_list_container, 13);
        sparseIntArray.put(R$id.ticket_list_divider, 14);
    }

    public C2104q6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 15, M, N));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.L;
            this.L = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.y, true);
            M.g(this.z, true);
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

    private C2104q6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FacilityIconView) objArr[4], (TextView) objArr[5], (ScrollView) objArr[1], (TextView) objArr[2], (LinearLayout) objArr[13], (View) objArr[14], (TextView) objArr[12], (ReservationExplanationItemView) objArr[11], (View) objArr[6], (OlcToolbar) objArr[3], (TextView) objArr[8], (TextView) objArr[9], (View) objArr[10], (TextView) objArr[7]);
        this.L = -1L;
        this.y.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        this.z.setTag(null);
        B(view);
        r();
    }
}
