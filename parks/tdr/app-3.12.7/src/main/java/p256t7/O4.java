package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import p311xa.N;

/* JADX INFO: compiled from: FragmentEntertainmentDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class O4 extends N4 {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final ViewDataBinding.i f52605R = null;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final SparseIntArray f52606S;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final NestedScrollView f52607P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private long f52608Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52606S = sparseIntArray;
        sparseIntArray.put(R$id.facility_detail_top_view, 2);
        sparseIntArray.put(R$id.operating_layout, 3);
        sparseIntArray.put(R$id.entry_request_text, 4);
        sparseIntArray.put(R$id.premier_access_text, 5);
        sparseIntArray.put(R$id.advance_reservation_text, 6);
        sparseIntArray.put(R$id.performing_time_layout, 7);
        sparseIntArray.put(R$id.facility_status_text, 8);
        sparseIntArray.put(R$id.menu_layout, 9);
        sparseIntArray.put(R$id.map_button, 10);
        sparseIntArray.put(R$id.entry_request_button, 11);
        sparseIntArray.put(R$id.reservation_button, 12);
        sparseIntArray.put(R$id.premier_access_button, 13);
        sparseIntArray.put(R$id.overview_layout, 14);
        sparseIntArray.put(R$id.overview_text, 15);
        sparseIntArray.put(R$id.announcement_layout, 16);
        sparseIntArray.put(R$id.explanation_layout, 17);
        sparseIntArray.put(R$id.notes_text, 18);
        sparseIntArray.put(R$id.back_button, 19);
    }

    public O4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 20, f52605R, f52606S));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52608Q;
            this.f52608Q = 0L;
        }
        if ((j10 & 1) != 0) {
            N.j(this.f52519z, true);
            N.h(this.f52607P, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52608Q != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52608Q = 1L;
        }
        y();
    }

    private O4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[6], (LinearLayout) objArr[16], (ImageButton) objArr[19], (ConstraintLayout) objArr[0], (Button) objArr[11], (TextView) objArr[4], (LinearLayout) objArr[17], (FacilityDetailTopView) objArr[2], (TextView) objArr[8], (Button) objArr[10], (LinearLayout) objArr[9], (TextView) objArr[18], (LinearLayout) objArr[3], (LinearLayout) objArr[14], (TextView) objArr[15], (LinearLayout) objArr[7], (Button) objArr[13], (TextView) objArr[5], (Button) objArr[12]);
        this.f52608Q = -1L;
        this.f52519z.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.f52607P = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
