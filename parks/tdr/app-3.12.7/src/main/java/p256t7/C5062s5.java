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

/* JADX INFO: renamed from: t7.s5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentGreetingDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5062s5 extends AbstractC5053r5 {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final ViewDataBinding.i f54053P = null;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final SparseIntArray f54054Q;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final NestedScrollView f54055N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f54056O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54054Q = sparseIntArray;
        sparseIntArray.put(R$id.facility_detail_top_view, 2);
        sparseIntArray.put(R$id.operating_layout, 3);
        sparseIntArray.put(R$id.special_ticketing_status_text, 4);
        sparseIntArray.put(R$id.stand_by_time_text, 5);
        sparseIntArray.put(R$id.facility_status_text, 6);
        sparseIntArray.put(R$id.time_open_layout, 7);
        sparseIntArray.put(R$id.menu_layout, 8);
        sparseIntArray.put(R$id.map_button, 9);
        sparseIntArray.put(R$id.premier_access_button, 10);
        sparseIntArray.put(R$id.entry_request_button, 11);
        sparseIntArray.put(R$id.overview_layout, 12);
        sparseIntArray.put(R$id.overview_text, 13);
        sparseIntArray.put(R$id.announcement_layout, 14);
        sparseIntArray.put(R$id.explanation_layout, 15);
        sparseIntArray.put(R$id.notes_text, 16);
        sparseIntArray.put(R$id.back_button, 17);
    }

    public C5062s5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 18, f54053P, f54054Q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54056O;
            this.f54056O = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f54055N, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54056O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54056O = 1L;
        }
        y();
    }

    private C5062s5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (LinearLayout) objArr[14], (ImageButton) objArr[17], (ConstraintLayout) objArr[0], (Button) objArr[11], (LinearLayout) objArr[15], (FacilityDetailTopView) objArr[2], (TextView) objArr[6], (Button) objArr[9], (LinearLayout) objArr[8], (TextView) objArr[16], (LinearLayout) objArr[3], (LinearLayout) objArr[12], (TextView) objArr[13], (Button) objArr[10], (TextView) objArr[4], (TextView) objArr[5], (LinearLayout) objArr[7]);
        this.f54056O = -1L;
        this.f54008y.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.f54055N = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
