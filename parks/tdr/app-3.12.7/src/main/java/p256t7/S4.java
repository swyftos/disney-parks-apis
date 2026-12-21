package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: compiled from: FragmentEntryRequestConflictBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class S4 extends R4 {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final ViewDataBinding.i f52823M = null;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final SparseIntArray f52824N;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final ConstraintLayout f52825J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final ScrollView f52826K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f52827L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52824N = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.confirm_conflict_text, 4);
        sparseIntArray.put(R$id.selected_show_text, 5);
        sparseIntArray.put(R$id.title_divider, 6);
        sparseIntArray.put(R$id.show_image, 7);
        sparseIntArray.put(R$id.show_name, 8);
        sparseIntArray.put(R$id.open_and_curtain_bold_time_text_view, 9);
        sparseIntArray.put(R$id.barrier, 10);
        sparseIntArray.put(R$id.use_time_divider, 11);
        sparseIntArray.put(R$id.reservation_of_near_text, 12);
        sparseIntArray.put(R$id.reservation_list_divider, 13);
        sparseIntArray.put(R$id.reservation_list_container, 14);
    }

    public S4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 15, f52823M, f52824N));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52827L;
            this.f52827L = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f52826K, true);
            N.g(this.f52789y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52827L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52827L = 1L;
        }
        y();
    }

    private S4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Barrier) objArr[10], (TextView) objArr[4], (TextView) objArr[1], (BoldTimeTextView) objArr[9], (LinearLayout) objArr[14], (View) objArr[13], (TextView) objArr[12], (TextView) objArr[5], (FacilityIconView) objArr[7], (TextView) objArr[8], (View) objArr[6], (OlcToolbar) objArr[3], (View) objArr[11]);
        this.f52827L = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52825J = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[2];
        this.f52826K = scrollView;
        scrollView.setTag(null);
        this.f52789y.setTag(null);
        B(view);
        r();
    }
}
