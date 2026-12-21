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

/* JADX INFO: renamed from: t7.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomShopDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4953g3 extends AbstractC4944f3 {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final ViewDataBinding.i f53421N = null;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final SparseIntArray f53422O;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private long f53423M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53422O = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.operating_status_layout, 3);
        sparseIntArray.put(R$id.text_advance_reservation, 4);
        sparseIntArray.put(R$id.text_status, 5);
        sparseIntArray.put(R$id.layout_time_open, 6);
        sparseIntArray.put(R$id.menu_button_container, 7);
        sparseIntArray.put(R$id.button_map, 8);
        sparseIntArray.put(R$id.button_standby_pass, 9);
        sparseIntArray.put(R$id.button_reservation, 10);
        sparseIntArray.put(R$id.overview_layout, 11);
        sparseIntArray.put(R$id.text_overview, 12);
        sparseIntArray.put(R$id.layout_announcement, 13);
        sparseIntArray.put(R$id.explanation_item, 14);
        sparseIntArray.put(R$id.notes_text, 15);
    }

    public C4953g3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 16, f53421N, f53422O));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53423M;
            this.f53423M = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53368A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53423M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53423M = 1L;
        }
        y();
    }

    private C4953g3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Button) objArr[8], (Button) objArr[10], (Button) objArr[9], (ScrollView) objArr[0], (LinearLayout) objArr[14], (LinearLayout) objArr[13], (LinearLayout) objArr[6], (LinearLayout) objArr[7], (TextView) objArr[15], (LinearLayout) objArr[3], (LinearLayout) objArr[11], (TextView) objArr[4], (TextView) objArr[12], (TextView) objArr[5], (FacilityDetailTopView) objArr[2]);
        this.f53423M = -1L;
        this.f53380w.setTag(null);
        this.f53368A.setTag(null);
        C(viewArr);
        r();
    }
}
