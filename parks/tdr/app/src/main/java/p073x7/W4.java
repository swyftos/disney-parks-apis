package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import ya.M;

/* JADX INFO: compiled from: FragmentEntryRequestDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class W4 extends V4 {
    private static final ViewDataBinding.i P = null;
    private static final SparseIntArray Q;
    private final ConstraintLayout N;
    private long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 3);
        sparseIntArray.put(R$id.operating_layout, 4);
        sparseIntArray.put(R$id.text_all_night_day, 5);
        sparseIntArray.put(R$id.layout_performing_time, 6);
        sparseIntArray.put(R$id.text_entry_request, 7);
        sparseIntArray.put(R$id.text_facility_status, 8);
        sparseIntArray.put(R$id.menu_button_container, 9);
        sparseIntArray.put(R$id.button_map, 10);
        sparseIntArray.put(R$id.overview_layout, 11);
        sparseIntArray.put(R$id.text_overview, 12);
        sparseIntArray.put(R$id.layout_announcement, 13);
        sparseIntArray.put(R$id.explanation_item, 14);
        sparseIntArray.put(R$id.notes_text, 15);
        sparseIntArray.put(R$id.button_padding, 16);
        sparseIntArray.put(R$id.button_back, 17);
    }

    public W4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 18, P, Q));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.O;
            this.O = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.z, true);
            M.j(this.N, true);
            M.g(this.E, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.O = 1L;
        }
        y();
    }

    private W4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[17], (Button) objArr[10], (Space) objArr[16], (ScrollView) objArr[1], (LinearLayout) objArr[14], (LinearLayout) objArr[13], (LinearLayout) objArr[6], (LinearLayout) objArr[9], (TextView) objArr[2], (TextView) objArr[15], (LinearLayout) objArr[4], (LinearLayout) objArr[11], (TextView) objArr[5], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[12], (FacilityDetailTopView) objArr[3]);
        this.O = -1L;
        this.z.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.N = constraintLayout;
        constraintLayout.setTag(null);
        this.E.setTag(null);
        B(view);
        r();
    }
}
