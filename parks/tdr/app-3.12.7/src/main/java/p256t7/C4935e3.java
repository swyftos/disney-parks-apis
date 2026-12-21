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

/* JADX INFO: renamed from: t7.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomServiceDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4935e3 extends AbstractC4926d3 {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final ViewDataBinding.i f53333K = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final SparseIntArray f53334L;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f53335J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53334L = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.advance_reservation_layout, 3);
        sparseIntArray.put(R$id.text_advance_reservation, 4);
        sparseIntArray.put(R$id.menu_button_container, 5);
        sparseIntArray.put(R$id.button_map, 6);
        sparseIntArray.put(R$id.button_reservation, 7);
        sparseIntArray.put(R$id.overview_layout, 8);
        sparseIntArray.put(R$id.text_overview, 9);
        sparseIntArray.put(R$id.layout_announcement, 10);
        sparseIntArray.put(R$id.explanation_item, 11);
        sparseIntArray.put(R$id.notes_text, 12);
    }

    public C4935e3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 13, f53333K, f53334L));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53335J;
            this.f53335J = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53284A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53335J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53335J = 1L;
        }
        y();
    }

    private C4935e3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (LinearLayout) objArr[3], (ImageButton) objArr[1], (Button) objArr[6], (Button) objArr[7], (ScrollView) objArr[0], (LinearLayout) objArr[11], (LinearLayout) objArr[10], (LinearLayout) objArr[5], (TextView) objArr[12], (LinearLayout) objArr[8], (TextView) objArr[4], (TextView) objArr[9], (FacilityDetailTopView) objArr[2]);
        this.f53335J = -1L;
        this.f53294x.setTag(null);
        this.f53284A.setTag(null);
        C(viewArr);
        r();
    }
}
