package p256t7;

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
import p311xa.N;

/* JADX INFO: compiled from: CustomRestaurantDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Y2 extends X2 {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final ViewDataBinding.i f53059O = null;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final SparseIntArray f53060P;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private long f53061N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53060P = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 3);
        sparseIntArray.put(R$id.stand_by_time_layout, 4);
        sparseIntArray.put(R$id.text_advance_reservation, 5);
        sparseIntArray.put(R$id.mobile_order_status_text, 6);
        sparseIntArray.put(R$id.stand_by_time, 7);
        sparseIntArray.put(R$id.text_status_message, 8);
        sparseIntArray.put(R$id.layout_open_time, 9);
        sparseIntArray.put(R$id.menu_button_container, 10);
        sparseIntArray.put(R$id.overview_layout, 11);
        sparseIntArray.put(R$id.text_overview, 12);
        sparseIntArray.put(R$id.layout_announcement, 13);
        sparseIntArray.put(R$id.explanation_item, 14);
        sparseIntArray.put(R$id.notes_text, 15);
        sparseIntArray.put(R$id.button_padding, 16);
    }

    public Y2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 17, f53059O, f53060P));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53061N;
            this.f53061N = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53019y, true);
            N.g(this.f53007D, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53061N != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53061N = 1L;
        }
        y();
    }

    private Y2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Space) objArr[16], (ScrollView) objArr[0], (LinearLayout) objArr[14], (LinearLayout) objArr[13], (LinearLayout) objArr[9], (OlcHorizontalMenuRecyclerView) objArr[10], (TextView) objArr[2], (TextView) objArr[6], (TextView) objArr[15], (LinearLayout) objArr[11], (TextView) objArr[7], (LinearLayout) objArr[4], (TextView) objArr[5], (TextView) objArr[12], (TextView) objArr[8], (FacilityDetailTopView) objArr[3]);
        this.f53061N = -1L;
        this.f53017w.setTag(null);
        this.f53019y.setTag(null);
        this.f53007D.setTag(null);
        C(viewArr);
        r();
    }
}
