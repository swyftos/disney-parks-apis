package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.y4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentAttractionDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5115y4 extends AbstractC5106x4 {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final ViewDataBinding.i f54393U = null;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final SparseIntArray f54394V;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final NestedScrollView f54395S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f54396T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54394V = sparseIntArray;
        sparseIntArray.put(R$id.facility_detail_top_view, 2);
        sparseIntArray.put(R$id.operating_layout, 3);
        sparseIntArray.put(R$id.status_layout, 4);
        sparseIntArray.put(R$id.special_ticketing_status_text, 5);
        sparseIntArray.put(R$id.premier_access_status_text, 6);
        sparseIntArray.put(R$id.priority_pass_ticketing_status_text, 7);
        sparseIntArray.put(R$id.stand_by_time_text, 8);
        sparseIntArray.put(R$id.facility_status_text, 9);
        sparseIntArray.put(R$id.time_open_layout, 10);
        sparseIntArray.put(R$id.menu_layout, 11);
        sparseIntArray.put(R$id.map_button, 12);
        sparseIntArray.put(R$id.premier_access_button, 13);
        sparseIntArray.put(R$id.priority_pass_button, 14);
        sparseIntArray.put(R$id.standby_pass_button, 15);
        sparseIntArray.put(R$id.entry_request_button, 16);
        sparseIntArray.put(R$id.overview_layout, 17);
        sparseIntArray.put(R$id.overview_text, 18);
        sparseIntArray.put(R$id.announcement_layout, 19);
        sparseIntArray.put(R$id.explanation_layout, 20);
        sparseIntArray.put(R$id.notes_text, 21);
        sparseIntArray.put(R$id.toolbar, 22);
    }

    public C5115y4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 23, f54393U, f54394V));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54396T;
            this.f54396T = 0L;
        }
        if ((j10 & 1) != 0) {
            N.j(this.f54334x, true);
            N.h(this.f54395S, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54396T != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54396T = 1L;
        }
        y();
    }

    private C5115y4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (LinearLayout) objArr[19], (ConstraintLayout) objArr[0], (Button) objArr[16], (LinearLayout) objArr[20], (FacilityDetailTopView) objArr[2], (TextView) objArr[9], (Button) objArr[12], (LinearLayout) objArr[11], (TextView) objArr[21], (LinearLayout) objArr[3], (LinearLayout) objArr[17], (TextView) objArr[18], (Button) objArr[13], (TextView) objArr[6], (Button) objArr[14], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[8], (Button) objArr[15], (LinearLayout) objArr[4], (LinearLayout) objArr[10], (OlcToolbar) objArr[22]);
        this.f54396T = -1L;
        this.f54334x.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.f54395S = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
