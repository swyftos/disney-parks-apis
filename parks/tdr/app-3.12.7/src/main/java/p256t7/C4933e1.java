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

/* JADX INFO: renamed from: t7.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomAttractionDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4933e1 extends AbstractC4924d1 {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final ViewDataBinding.i f53326W = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final SparseIntArray f53327X;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private long f53328V;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53327X = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.stand_by_time_layout, 3);
        sparseIntArray.put(R$id.status_layout, 4);
        sparseIntArray.put(R$id.text_premier_access_status, 5);
        sparseIntArray.put(R$id.text_priority_pass_ticketing_status, 6);
        sparseIntArray.put(R$id.text_special_ticketing_status, 7);
        sparseIntArray.put(R$id.stand_by_time, 8);
        sparseIntArray.put(R$id.text_operating_status, 9);
        sparseIntArray.put(R$id.layout_time_open, 10);
        sparseIntArray.put(R$id.menu_button_container, 11);
        sparseIntArray.put(R$id.button_map, 12);
        sparseIntArray.put(R$id.button_premier_access, 13);
        sparseIntArray.put(R$id.button_priority_pass, 14);
        sparseIntArray.put(R$id.button_fast_pass, 15);
        sparseIntArray.put(R$id.ride_shot_layout, 16);
        sparseIntArray.put(R$id.ride_shot_title, 17);
        sparseIntArray.put(R$id.ride_shot_message, 18);
        sparseIntArray.put(R$id.ride_shot_setting, 19);
        sparseIntArray.put(R$id.overview_layout, 20);
        sparseIntArray.put(R$id.text_overview, 21);
        sparseIntArray.put(R$id.layout_announcement, 22);
        sparseIntArray.put(R$id.explanation_item, 23);
        sparseIntArray.put(R$id.notes_text, 24);
    }

    public C4933e1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 25, f53326W, f53327X));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53328V;
            this.f53328V = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53259B, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53328V != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53328V = 1L;
        }
        y();
    }

    private C4933e1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Button) objArr[15], (Button) objArr[12], (Button) objArr[13], (Button) objArr[14], (ScrollView) objArr[0], (LinearLayout) objArr[23], (LinearLayout) objArr[22], (LinearLayout) objArr[10], (LinearLayout) objArr[11], (TextView) objArr[24], (LinearLayout) objArr[20], (LinearLayout) objArr[16], (TextView) objArr[18], (TextView) objArr[19], (TextView) objArr[17], (TextView) objArr[8], (LinearLayout) objArr[3], (LinearLayout) objArr[4], (TextView) objArr[9], (TextView) objArr[21], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[7], (FacilityDetailTopView) objArr[2]);
        this.f53328V = -1L;
        this.f53279w.setTag(null);
        this.f53259B.setTag(null);
        C(viewArr);
        r();
    }
}
