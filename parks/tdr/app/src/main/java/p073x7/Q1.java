package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import ya.M;

/* JADX INFO: compiled from: CustomGreetingDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class Q1 extends P1 {
    private static final ViewDataBinding.i Q = null;
    private static final SparseIntArray R;
    private long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.stand_by_time_layout, 3);
        sparseIntArray.put(R$id.status_layout, 4);
        sparseIntArray.put(R$id.text_special_ticketing_status, 5);
        sparseIntArray.put(R$id.stand_by_time, 6);
        sparseIntArray.put(R$id.text_operating_status, 7);
        sparseIntArray.put(R$id.text_all_night_day, 8);
        sparseIntArray.put(R$id.layout_guide_time, 9);
        sparseIntArray.put(R$id.menu_button_container, 10);
        sparseIntArray.put(R$id.button_map, 11);
        sparseIntArray.put(R$id.button_premier_access, 12);
        sparseIntArray.put(R$id.button_entry_request, 13);
        sparseIntArray.put(R$id.overview_layout, 14);
        sparseIntArray.put(R$id.text_overview, 15);
        sparseIntArray.put(R$id.layout_announcement, 16);
        sparseIntArray.put(R$id.explanation_item, 17);
        sparseIntArray.put(R$id.notes_text, 18);
    }

    public Q1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 19, Q, R));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.P;
            this.P = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.A, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.P != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.P = 1L;
        }
        y();
    }

    private Q1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Button) objArr[13], (Button) objArr[11], (Button) objArr[12], (ScrollView) objArr[0], (LinearLayout) objArr[17], (LinearLayout) objArr[16], (LinearLayout) objArr[9], (LinearLayout) objArr[10], (TextView) objArr[18], (LinearLayout) objArr[14], (TextView) objArr[6], (LinearLayout) objArr[3], (LinearLayout) objArr[4], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[15], (TextView) objArr[5], (FacilityDetailTopView) objArr[2]);
        this.P = -1L;
        this.w.setTag(null);
        this.A.setTag(null);
        C(viewArr);
        r();
    }
}
