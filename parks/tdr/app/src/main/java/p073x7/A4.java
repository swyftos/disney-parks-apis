package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: compiled from: FragmentAttractionDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class A4 extends AbstractC2182z4 {
    private static final ViewDataBinding.i V = null;
    private static final SparseIntArray W;
    private final NestedScrollView T;
    private long U;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R$id.facility_detail_top_view, 2);
        sparseIntArray.put(R$id.operating_layout, 3);
        sparseIntArray.put(R$id.status_layout, 4);
        sparseIntArray.put(R$id.special_ticketing_status_text, 5);
        sparseIntArray.put(R$id.premier_access_status_text, 6);
        sparseIntArray.put(R$id.priority_pass_ticketing_status_text, 7);
        sparseIntArray.put(R$id.stand_by_time_text, 8);
        sparseIntArray.put(R$id.facility_status_text, 9);
        sparseIntArray.put(R$id.all_night_day_text, 10);
        sparseIntArray.put(R$id.time_open_layout, 11);
        sparseIntArray.put(R$id.menu_layout, 12);
        sparseIntArray.put(R$id.map_button, 13);
        sparseIntArray.put(R$id.premier_access_button, 14);
        sparseIntArray.put(R$id.priority_pass_button, 15);
        sparseIntArray.put(R$id.standby_pass_button, 16);
        sparseIntArray.put(R$id.entry_request_button, 17);
        sparseIntArray.put(R$id.overview_layout, 18);
        sparseIntArray.put(R$id.overview_text, 19);
        sparseIntArray.put(R$id.announcement_layout, 20);
        sparseIntArray.put(R$id.explanation_layout, 21);
        sparseIntArray.put(R$id.notes_text, 22);
        sparseIntArray.put(R$id.toolbar, 23);
    }

    public A4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 24, V, W));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.U;
            this.U = 0L;
        }
        if ((j & 1) != 0) {
            M.j(this.y, true);
            M.h(this.T, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.U != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.U = 1L;
        }
        y();
    }

    private A4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[10], (LinearLayout) objArr[20], (ConstraintLayout) objArr[0], (Button) objArr[17], (LinearLayout) objArr[21], (FacilityDetailTopView) objArr[2], (TextView) objArr[9], (Button) objArr[13], (LinearLayout) objArr[12], (TextView) objArr[22], (LinearLayout) objArr[3], (LinearLayout) objArr[18], (TextView) objArr[19], (Button) objArr[14], (TextView) objArr[6], (Button) objArr[15], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[8], (Button) objArr[16], (LinearLayout) objArr[4], (LinearLayout) objArr[11], (OlcToolbar) objArr[23]);
        this.U = -1L;
        this.y.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.T = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
