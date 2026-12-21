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

/* JADX INFO: renamed from: t7.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomEntertainmentDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5041q1 extends AbstractC5032p1 {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final ViewDataBinding.i f53942Q = null;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final SparseIntArray f53943R;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f53944P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53943R = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.operating_layout, 3);
        sparseIntArray.put(R$id.text_premier_access, 4);
        sparseIntArray.put(R$id.text_entry_request, 5);
        sparseIntArray.put(R$id.text_advance_reservation, 6);
        sparseIntArray.put(R$id.layout_performing_time, 7);
        sparseIntArray.put(R$id.text_facility_status, 8);
        sparseIntArray.put(R$id.menu_button_container, 9);
        sparseIntArray.put(R$id.button_map, 10);
        sparseIntArray.put(R$id.button_premier_access, 11);
        sparseIntArray.put(R$id.button_entry_request, 12);
        sparseIntArray.put(R$id.button_reservation, 13);
        sparseIntArray.put(R$id.overview_layout, 14);
        sparseIntArray.put(R$id.text_overview, 15);
        sparseIntArray.put(R$id.layout_announcement, 16);
        sparseIntArray.put(R$id.explanation_item, 17);
        sparseIntArray.put(R$id.notes_text, 18);
    }

    public C5041q1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 19, f53942Q, f53943R));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53944P;
            this.f53944P = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53858B, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53944P != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53944P = 1L;
        }
        y();
    }

    private C5041q1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Button) objArr[12], (Button) objArr[10], (Button) objArr[11], (Button) objArr[13], (ScrollView) objArr[0], (LinearLayout) objArr[17], (LinearLayout) objArr[16], (LinearLayout) objArr[7], (LinearLayout) objArr[9], (TextView) objArr[18], (LinearLayout) objArr[3], (LinearLayout) objArr[14], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[8], (TextView) objArr[15], (TextView) objArr[4], (FacilityDetailTopView) objArr[2]);
        this.f53944P = -1L;
        this.f53872w.setTag(null);
        this.f53858B.setTag(null);
        C(viewArr);
        r();
    }
}
