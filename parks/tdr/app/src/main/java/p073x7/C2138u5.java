package p073x7;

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
import ya.M;

/* JADX INFO: renamed from: x7.u5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentGreetingDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2138u5 extends AbstractC2129t5 {
    private static final ViewDataBinding.i Q = null;
    private static final SparseIntArray R;
    private final NestedScrollView O;
    private long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R$id.facility_detail_top_view, 2);
        sparseIntArray.put(R$id.operating_layout, 3);
        sparseIntArray.put(R$id.special_ticketing_status_text, 4);
        sparseIntArray.put(R$id.stand_by_time_text, 5);
        sparseIntArray.put(R$id.facility_status_text, 6);
        sparseIntArray.put(R$id.all_night_day_text, 7);
        sparseIntArray.put(R$id.time_open_layout, 8);
        sparseIntArray.put(R$id.menu_layout, 9);
        sparseIntArray.put(R$id.map_button, 10);
        sparseIntArray.put(R$id.premier_access_button, 11);
        sparseIntArray.put(R$id.entry_request_button, 12);
        sparseIntArray.put(R$id.overview_layout, 13);
        sparseIntArray.put(R$id.overview_text, 14);
        sparseIntArray.put(R$id.announcement_layout, 15);
        sparseIntArray.put(R$id.explanation_layout, 16);
        sparseIntArray.put(R$id.notes_text, 17);
        sparseIntArray.put(R$id.back_button, 18);
    }

    public C2138u5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 19, Q, R));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.P;
            this.P = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.O, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.P != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.P = 1L;
        }
        y();
    }

    private C2138u5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[7], (LinearLayout) objArr[15], (ImageButton) objArr[18], (ConstraintLayout) objArr[0], (Button) objArr[12], (LinearLayout) objArr[16], (FacilityDetailTopView) objArr[2], (TextView) objArr[6], (Button) objArr[10], (LinearLayout) objArr[9], (TextView) objArr[17], (LinearLayout) objArr[3], (LinearLayout) objArr[13], (TextView) objArr[14], (Button) objArr[11], (TextView) objArr[4], (TextView) objArr[5], (LinearLayout) objArr[8]);
        this.P = -1L;
        this.z.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.O = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
