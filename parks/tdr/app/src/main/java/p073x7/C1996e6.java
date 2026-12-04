package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConfirmUseTimeAndTicketView;
import ya.M;

/* JADX INFO: renamed from: x7.e6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessConfirmScreenBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1996e6 extends AbstractC1987d6 {
    private static final ViewDataBinding.i R = null;
    private static final SparseIntArray S;
    private final ConstraintLayout N;
    private final C2171y2 O;
    private final C2162x2 P;
    private long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 7);
        sparseIntArray.put(R$id.attraction_icon, 8);
        sparseIntArray.put(R$id.attraction_name, 9);
        sparseIntArray.put(R$id.title_divider, 10);
        sparseIntArray.put(R$id.price_divider, 11);
        sparseIntArray.put(R$id.use_time_and_ticket_view, 12);
        sparseIntArray.put(R$id.ticket_list_divider, 13);
        sparseIntArray.put(R$id.credit_info_divider, 14);
        sparseIntArray.put(R$id.notes_info_container, 15);
        sparseIntArray.put(R$id.notes_info_label, 16);
        sparseIntArray.put(R$id.notes_info_divider, 17);
        sparseIntArray.put(R$id.guideline_start, 18);
        sparseIntArray.put(R$id.guideline_end, 19);
    }

    public C1996e6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 20, R, S));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.Q;
            this.Q = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.C, true);
            M.h(this.I, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.Q != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.Q = 1L;
        }
        y();
    }

    private C1996e6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FacilityIconView) objArr[8], (TextView) objArr[9], (ConstraintLayout) objArr[3], (View) objArr[14], (Guideline) objArr[19], (Guideline) objArr[18], (TextView) objArr[4], (ConstraintLayout) objArr[15], (View) objArr[17], (TextView) objArr[16], (ConstraintLayout) objArr[2], (View) objArr[11], (ScrollView) objArr[1], (View) objArr[13], (View) objArr[10], (OlcToolbar) objArr[7], (PremierAccessConfirmUseTimeAndTicketView) objArr[12]);
        this.Q = -1L;
        this.y.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.N = constraintLayout;
        constraintLayout.setTag(null);
        Object obj = objArr[5];
        this.O = obj != null ? C2171y2.a((View) obj) : null;
        Object obj2 = objArr[6];
        this.P = obj2 != null ? C2162x2.a((View) obj2) : null;
        this.C.setTag(null);
        this.G.setTag(null);
        this.I.setTag(null);
        B(view);
        r();
    }
}
