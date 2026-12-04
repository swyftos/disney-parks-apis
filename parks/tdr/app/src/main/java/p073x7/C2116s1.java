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

/* JADX INFO: renamed from: x7.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomEntertainmentDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2116s1 extends AbstractC2107r1 {
    private static final ViewDataBinding.i R = null;
    private static final SparseIntArray S;
    private long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.operating_layout, 3);
        sparseIntArray.put(R$id.text_premier_access, 4);
        sparseIntArray.put(R$id.text_entry_request, 5);
        sparseIntArray.put(R$id.text_advance_reservation, 6);
        sparseIntArray.put(R$id.text_all_night_day, 7);
        sparseIntArray.put(R$id.layout_performing_time, 8);
        sparseIntArray.put(R$id.text_facility_status, 9);
        sparseIntArray.put(R$id.menu_button_container, 10);
        sparseIntArray.put(R$id.button_map, 11);
        sparseIntArray.put(R$id.button_premier_access, 12);
        sparseIntArray.put(R$id.button_entry_request, 13);
        sparseIntArray.put(R$id.button_reservation, 14);
        sparseIntArray.put(R$id.overview_layout, 15);
        sparseIntArray.put(R$id.text_overview, 16);
        sparseIntArray.put(R$id.layout_announcement, 17);
        sparseIntArray.put(R$id.explanation_item, 18);
        sparseIntArray.put(R$id.notes_text, 19);
    }

    public C2116s1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 20, R, S));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.Q;
            this.Q = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.B, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.Q != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.Q = 1L;
        }
        y();
    }

    private C2116s1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Button) objArr[13], (Button) objArr[11], (Button) objArr[12], (Button) objArr[14], (ScrollView) objArr[0], (LinearLayout) objArr[18], (LinearLayout) objArr[17], (LinearLayout) objArr[8], (LinearLayout) objArr[10], (TextView) objArr[19], (LinearLayout) objArr[3], (LinearLayout) objArr[15], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[9], (TextView) objArr[16], (TextView) objArr[4], (FacilityDetailTopView) objArr[2]);
        this.Q = -1L;
        this.w.setTag(null);
        this.B.setTag(null);
        C(viewArr);
        r();
    }
}
