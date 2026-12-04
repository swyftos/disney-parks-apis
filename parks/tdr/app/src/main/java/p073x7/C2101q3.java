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

/* JADX INFO: renamed from: x7.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomSnapphotoDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2101q3 extends AbstractC2092p3 {
    private static final ViewDataBinding.i M = null;
    private static final SparseIntArray N;
    private long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.stand_by_time_layout, 3);
        sparseIntArray.put(R$id.text_snap_photo_status, 4);
        sparseIntArray.put(R$id.stand_by_time, 5);
        sparseIntArray.put(R$id.text_operating_status, 6);
        sparseIntArray.put(R$id.text_all_night_day, 7);
        sparseIntArray.put(R$id.layout_guide_time, 8);
        sparseIntArray.put(R$id.menu_button_container, 9);
        sparseIntArray.put(R$id.button_map, 10);
        sparseIntArray.put(R$id.overview_layout, 11);
        sparseIntArray.put(R$id.text_overview, 12);
        sparseIntArray.put(R$id.layout_announcement, 13);
        sparseIntArray.put(R$id.notes_text, 14);
    }

    public C2101q3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 15, M, N));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.L;
            this.L = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.y, true);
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

    private C2101q3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Button) objArr[10], (ScrollView) objArr[0], (LinearLayout) objArr[13], (LinearLayout) objArr[8], (LinearLayout) objArr[9], (TextView) objArr[14], (LinearLayout) objArr[11], (TextView) objArr[5], (LinearLayout) objArr[3], (TextView) objArr[7], (TextView) objArr[6], (TextView) objArr[12], (TextView) objArr[4], (FacilityDetailTopView) objArr[2]);
        this.L = -1L;
        this.w.setTag(null);
        this.y.setTag(null);
        C(viewArr);
        r();
    }
}
