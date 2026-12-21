package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import p311xa.N;

/* JADX INFO: renamed from: t7.o6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPriorityPassConfirmScreenBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5028o6 extends AbstractC5019n6 {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final ViewDataBinding.i f53844M = null;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final SparseIntArray f53845N;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final ConstraintLayout f53846K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f53847L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53845N = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.attraction_icon, 4);
        sparseIntArray.put(R$id.attraction_name, 5);
        sparseIntArray.put(R$id.title_divider, 6);
        sparseIntArray.put(R$id.use_time_title, 7);
        sparseIntArray.put(R$id.use_time, 8);
        sparseIntArray.put(R$id.use_time_caption, 9);
        sparseIntArray.put(R$id.use_time_divider, 10);
        sparseIntArray.put(R$id.ticket_num, 11);
        sparseIntArray.put(R$id.ticket_list_label, 12);
        sparseIntArray.put(R$id.ticket_list_container, 13);
        sparseIntArray.put(R$id.ticket_list_divider, 14);
    }

    public C5028o6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 15, f53844M, f53845N));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53847L;
            this.f53847L = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53816y, true);
            N.g(this.f53817z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53847L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53847L = 1L;
        }
        y();
    }

    private C5028o6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FacilityIconView) objArr[4], (TextView) objArr[5], (ScrollView) objArr[1], (TextView) objArr[2], (LinearLayout) objArr[13], (View) objArr[14], (TextView) objArr[12], (ReservationExplanationItemView) objArr[11], (View) objArr[6], (OlcToolbar) objArr[3], (TextView) objArr[8], (TextView) objArr[9], (View) objArr[10], (TextView) objArr[7]);
        this.f53847L = -1L;
        this.f53816y.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53846K = constraintLayout;
        constraintLayout.setTag(null);
        this.f53817z.setTag(null);
        B(view);
        r();
    }
}
