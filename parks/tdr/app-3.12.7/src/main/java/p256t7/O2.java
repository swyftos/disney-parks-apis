package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import p311xa.N;

/* JADX INFO: compiled from: CustomReservationNehopsHotelDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class O2 extends N2 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f52599F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f52600G;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f52601E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52600G = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.menu_button_container, 3);
        sparseIntArray.put(R$id.button_smart_key, 4);
        sparseIntArray.put(R$id.button_map, 5);
        sparseIntArray.put(R$id.button_reservation, 6);
        sparseIntArray.put(R$id.explanation_item, 7);
    }

    public O2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 8, f52599F, f52600G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52601E;
            this.f52601E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f52491A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52601E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52601E = 1L;
        }
        y();
    }

    private O2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Button) objArr[5], (Button) objArr[6], (Button) objArr[4], (ScrollView) objArr[0], (LinearLayout) objArr[7], (LinearLayout) objArr[3], (FacilityDetailTopView) objArr[2]);
        this.f52601E = -1L;
        this.f52495w.setTag(null);
        this.f52491A.setTag(null);
        C(viewArr);
        r();
    }
}
