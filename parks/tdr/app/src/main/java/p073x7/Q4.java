package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import ya.M;

/* JADX INFO: compiled from: FragmentEntertainmentDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class Q4 extends P4 {
    private static final ViewDataBinding.i S = null;
    private static final SparseIntArray T;
    private final NestedScrollView Q;
    private long R;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(R$id.facility_detail_top_view, 2);
        sparseIntArray.put(R$id.operating_layout, 3);
        sparseIntArray.put(R$id.entry_request_text, 4);
        sparseIntArray.put(R$id.premier_access_text, 5);
        sparseIntArray.put(R$id.advance_reservation_text, 6);
        sparseIntArray.put(R$id.all_night_day_text, 7);
        sparseIntArray.put(R$id.performing_time_layout, 8);
        sparseIntArray.put(R$id.facility_status_text, 9);
        sparseIntArray.put(R$id.menu_layout, 10);
        sparseIntArray.put(R$id.map_button, 11);
        sparseIntArray.put(R$id.entry_request_button, 12);
        sparseIntArray.put(R$id.reservation_button, 13);
        sparseIntArray.put(R$id.premier_access_button, 14);
        sparseIntArray.put(R$id.overview_layout, 15);
        sparseIntArray.put(R$id.overview_text, 16);
        sparseIntArray.put(R$id.announcement_layout, 17);
        sparseIntArray.put(R$id.explanation_layout, 18);
        sparseIntArray.put(R$id.notes_text, 19);
        sparseIntArray.put(R$id.back_button, 20);
    }

    public Q4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 21, S, T));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.R;
            this.R = 0L;
        }
        if ((j & 1) != 0) {
            M.j(this.A, true);
            M.h(this.Q, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.R != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.R = 1L;
        }
        y();
    }

    private Q4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[6], (TextView) objArr[7], (LinearLayout) objArr[17], (ImageButton) objArr[20], (ConstraintLayout) objArr[0], (Button) objArr[12], (TextView) objArr[4], (LinearLayout) objArr[18], (FacilityDetailTopView) objArr[2], (TextView) objArr[9], (Button) objArr[11], (LinearLayout) objArr[10], (TextView) objArr[19], (LinearLayout) objArr[3], (LinearLayout) objArr[15], (TextView) objArr[16], (LinearLayout) objArr[8], (Button) objArr[14], (TextView) objArr[5], (Button) objArr[13]);
        this.R = -1L;
        this.A.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.Q = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
