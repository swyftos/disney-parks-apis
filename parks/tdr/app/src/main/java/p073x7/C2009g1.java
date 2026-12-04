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

/* JADX INFO: renamed from: x7.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomAttractionDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2009g1 extends AbstractC2000f1 {
    private static final ViewDataBinding.i X = null;
    private static final SparseIntArray Y;
    private long W;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Y = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.stand_by_time_layout, 3);
        sparseIntArray.put(R$id.status_layout, 4);
        sparseIntArray.put(R$id.text_premier_access_status, 5);
        sparseIntArray.put(R$id.text_priority_pass_ticketing_status, 6);
        sparseIntArray.put(R$id.text_special_ticketing_status, 7);
        sparseIntArray.put(R$id.stand_by_time, 8);
        sparseIntArray.put(R$id.text_operating_status, 9);
        sparseIntArray.put(R$id.text_all_night_day, 10);
        sparseIntArray.put(R$id.layout_time_open, 11);
        sparseIntArray.put(R$id.menu_button_container, 12);
        sparseIntArray.put(R$id.button_map, 13);
        sparseIntArray.put(R$id.button_premier_access, 14);
        sparseIntArray.put(R$id.button_priority_pass, 15);
        sparseIntArray.put(R$id.button_fast_pass, 16);
        sparseIntArray.put(R$id.ride_shot_layout, 17);
        sparseIntArray.put(R$id.ride_shot_title, 18);
        sparseIntArray.put(R$id.ride_shot_message, 19);
        sparseIntArray.put(R$id.ride_shot_setting, 20);
        sparseIntArray.put(R$id.overview_layout, 21);
        sparseIntArray.put(R$id.text_overview, 22);
        sparseIntArray.put(R$id.layout_announcement, 23);
        sparseIntArray.put(R$id.explanation_item, 24);
        sparseIntArray.put(R$id.notes_text, 25);
    }

    public C2009g1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 26, X, Y));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.W;
            this.W = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.B, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.W != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.W = 1L;
        }
        y();
    }

    private C2009g1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Button) objArr[16], (Button) objArr[13], (Button) objArr[14], (Button) objArr[15], (ScrollView) objArr[0], (LinearLayout) objArr[24], (LinearLayout) objArr[23], (LinearLayout) objArr[11], (LinearLayout) objArr[12], (TextView) objArr[25], (LinearLayout) objArr[21], (LinearLayout) objArr[17], (TextView) objArr[19], (TextView) objArr[20], (TextView) objArr[18], (TextView) objArr[8], (LinearLayout) objArr[3], (LinearLayout) objArr[4], (TextView) objArr[10], (TextView) objArr[9], (TextView) objArr[22], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[7], (FacilityDetailTopView) objArr[2]);
        this.W = -1L;
        this.w.setTag(null);
        this.B.setTag(null);
        C(viewArr);
        r();
    }
}
