package p256t7;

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
import p311xa.N;

/* JADX INFO: compiled from: CustomGreetingDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class O1 extends N1 {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final ViewDataBinding.i f52596P = null;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final SparseIntArray f52597Q;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f52598O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52597Q = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.stand_by_time_layout, 3);
        sparseIntArray.put(R$id.status_layout, 4);
        sparseIntArray.put(R$id.text_special_ticketing_status, 5);
        sparseIntArray.put(R$id.stand_by_time, 6);
        sparseIntArray.put(R$id.text_operating_status, 7);
        sparseIntArray.put(R$id.layout_guide_time, 8);
        sparseIntArray.put(R$id.menu_button_container, 9);
        sparseIntArray.put(R$id.button_map, 10);
        sparseIntArray.put(R$id.button_premier_access, 11);
        sparseIntArray.put(R$id.button_entry_request, 12);
        sparseIntArray.put(R$id.overview_layout, 13);
        sparseIntArray.put(R$id.text_overview, 14);
        sparseIntArray.put(R$id.layout_announcement, 15);
        sparseIntArray.put(R$id.explanation_item, 16);
        sparseIntArray.put(R$id.notes_text, 17);
    }

    public O1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 18, f52596P, f52597Q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52598O;
            this.f52598O = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f52473A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52598O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52598O = 1L;
        }
        y();
    }

    private O1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Button) objArr[12], (Button) objArr[10], (Button) objArr[11], (ScrollView) objArr[0], (LinearLayout) objArr[16], (LinearLayout) objArr[15], (LinearLayout) objArr[8], (LinearLayout) objArr[9], (TextView) objArr[17], (LinearLayout) objArr[13], (TextView) objArr[6], (LinearLayout) objArr[3], (LinearLayout) objArr[4], (TextView) objArr[7], (TextView) objArr[14], (TextView) objArr[5], (FacilityDetailTopView) objArr[2]);
        this.f52598O = -1L;
        this.f52487w.setTag(null);
        this.f52473A.setTag(null);
        C(viewArr);
        r();
    }
}
