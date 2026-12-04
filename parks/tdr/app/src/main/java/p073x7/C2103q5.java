package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.facilitySelect.ContentFacilityView;
import ya.M;

/* JADX INFO: renamed from: x7.q5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentFacilitySelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2103q5 extends AbstractC2094p5 {
    private static final ViewDataBinding.i L = null;
    private static final SparseIntArray M;
    private final ConstraintLayout I;
    private final ScrollView J;
    private long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.empty_view, 3);
        sparseIntArray.put(R$id.refresh_layout, 4);
        sparseIntArray.put(R$id.selected_container, 5);
        sparseIntArray.put(R$id.selected_attraction_text, 6);
        sparseIntArray.put(R$id.selected_attraction, 7);
        sparseIntArray.put(R$id.available_attraction_section, 8);
        sparseIntArray.put(R$id.available_attraction_text, 9);
        sparseIntArray.put(R$id.available_attraction_container, 10);
        sparseIntArray.put(R$id.unavailable_attraction_section, 11);
        sparseIntArray.put(R$id.unavailable_attraction_text, 12);
        sparseIntArray.put(R$id.unavailable_attraction_container, 13);
    }

    public C2103q5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 14, L, M));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.K;
            this.K = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.J, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.K = 1L;
        }
        y();
    }

    private C2103q5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (LinearLayout) objArr[10], (LinearLayout) objArr[8], (TextView) objArr[9], (TextView) objArr[3], (SwipeRefreshLayout) objArr[4], (ContentFacilityView) objArr[7], (TextView) objArr[6], (LinearLayout) objArr[5], (OlcToolbar) objArr[2], (LinearLayout) objArr[13], (LinearLayout) objArr[11], (TextView) objArr[12]);
        this.K = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.J = scrollView;
        scrollView.setTag(null);
        B(view);
        r();
    }
}
