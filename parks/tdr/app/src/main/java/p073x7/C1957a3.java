package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.main.my.OlcHorizontalMenuRecyclerView;
import ya.M;

/* JADX INFO: renamed from: x7.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomRestaurantDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1957a3 extends Z2 {
    private static final ViewDataBinding.i P = null;
    private static final SparseIntArray Q;
    private long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 3);
        sparseIntArray.put(R$id.stand_by_time_layout, 4);
        sparseIntArray.put(R$id.text_advance_reservation, 5);
        sparseIntArray.put(R$id.mobile_order_status_text, 6);
        sparseIntArray.put(R$id.stand_by_time, 7);
        sparseIntArray.put(R$id.text_status_message, 8);
        sparseIntArray.put(R$id.text_all_night_day, 9);
        sparseIntArray.put(R$id.layout_open_time, 10);
        sparseIntArray.put(R$id.menu_button_container, 11);
        sparseIntArray.put(R$id.overview_layout, 12);
        sparseIntArray.put(R$id.text_overview, 13);
        sparseIntArray.put(R$id.layout_announcement, 14);
        sparseIntArray.put(R$id.explanation_item, 15);
        sparseIntArray.put(R$id.notes_text, 16);
        sparseIntArray.put(R$id.button_padding, 17);
    }

    public C1957a3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 18, P, Q));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.O;
            this.O = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.y, true);
            M.g(this.D, true);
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

    private C1957a3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Space) objArr[17], (ScrollView) objArr[0], (LinearLayout) objArr[15], (LinearLayout) objArr[14], (LinearLayout) objArr[10], (OlcHorizontalMenuRecyclerView) objArr[11], (TextView) objArr[2], (TextView) objArr[6], (TextView) objArr[16], (LinearLayout) objArr[12], (TextView) objArr[7], (LinearLayout) objArr[4], (TextView) objArr[5], (TextView) objArr[9], (TextView) objArr[13], (TextView) objArr[8], (FacilityDetailTopView) objArr[3]);
        this.O = -1L;
        this.w.setTag(null);
        this.y.setTag(null);
        this.D.setTag(null);
        C(viewArr);
        r();
    }
}
