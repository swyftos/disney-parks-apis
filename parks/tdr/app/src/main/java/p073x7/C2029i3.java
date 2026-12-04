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

/* JADX INFO: renamed from: x7.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomShopDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2029i3 extends AbstractC2020h3 {
    private static final ViewDataBinding.i O = null;
    private static final SparseIntArray P;
    private long N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.operating_status_layout, 3);
        sparseIntArray.put(R$id.text_advance_reservation, 4);
        sparseIntArray.put(R$id.text_status, 5);
        sparseIntArray.put(R$id.text_all_night_day, 6);
        sparseIntArray.put(R$id.layout_time_open, 7);
        sparseIntArray.put(R$id.menu_button_container, 8);
        sparseIntArray.put(R$id.button_map, 9);
        sparseIntArray.put(R$id.button_standby_pass, 10);
        sparseIntArray.put(R$id.button_reservation, 11);
        sparseIntArray.put(R$id.overview_layout, 12);
        sparseIntArray.put(R$id.text_overview, 13);
        sparseIntArray.put(R$id.layout_announcement, 14);
        sparseIntArray.put(R$id.explanation_item, 15);
        sparseIntArray.put(R$id.notes_text, 16);
    }

    public C2029i3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 17, O, P));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.N;
            this.N = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.A, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.N != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.N = 1L;
        }
        y();
    }

    private C2029i3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Button) objArr[9], (Button) objArr[11], (Button) objArr[10], (ScrollView) objArr[0], (LinearLayout) objArr[15], (LinearLayout) objArr[14], (LinearLayout) objArr[7], (LinearLayout) objArr[8], (TextView) objArr[16], (LinearLayout) objArr[3], (LinearLayout) objArr[12], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[13], (TextView) objArr[5], (FacilityDetailTopView) objArr[2]);
        this.N = -1L;
        this.w.setTag(null);
        this.A.setTag(null);
        C(viewArr);
        r();
    }
}
