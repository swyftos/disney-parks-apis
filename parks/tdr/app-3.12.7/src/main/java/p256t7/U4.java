package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import p311xa.N;

/* JADX INFO: compiled from: FragmentEntryRequestDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class U4 extends T4 {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final ViewDataBinding.i f52902O = null;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final SparseIntArray f52903P;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final ConstraintLayout f52904M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private long f52905N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52903P = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 3);
        sparseIntArray.put(R$id.operating_layout, 4);
        sparseIntArray.put(R$id.layout_performing_time, 5);
        sparseIntArray.put(R$id.text_entry_request, 6);
        sparseIntArray.put(R$id.text_facility_status, 7);
        sparseIntArray.put(R$id.menu_button_container, 8);
        sparseIntArray.put(R$id.button_map, 9);
        sparseIntArray.put(R$id.overview_layout, 10);
        sparseIntArray.put(R$id.text_overview, 11);
        sparseIntArray.put(R$id.layout_announcement, 12);
        sparseIntArray.put(R$id.explanation_item, 13);
        sparseIntArray.put(R$id.notes_text, 14);
        sparseIntArray.put(R$id.button_padding, 15);
        sparseIntArray.put(R$id.button_back, 16);
    }

    public U4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 17, f52902O, f52903P));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52905N;
            this.f52905N = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f52872z, true);
            N.j(this.f52904M, true);
            N.g(this.f52861E, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52905N != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52905N = 1L;
        }
        y();
    }

    private U4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[16], (Button) objArr[9], (Space) objArr[15], (ScrollView) objArr[1], (LinearLayout) objArr[13], (LinearLayout) objArr[12], (LinearLayout) objArr[5], (LinearLayout) objArr[8], (TextView) objArr[2], (TextView) objArr[14], (LinearLayout) objArr[4], (LinearLayout) objArr[10], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[11], (FacilityDetailTopView) objArr[3]);
        this.f52905N = -1L;
        this.f52872z.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52904M = constraintLayout;
        constraintLayout.setTag(null);
        this.f52861E.setTag(null);
        B(view);
        r();
    }
}
