package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.c6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessConfirmScreenBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4920c6 extends AbstractC4911b6 {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final ViewDataBinding.i f53231R = null;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final SparseIntArray f53232S;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final ConstraintLayout f53233N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final C5095w2 f53234O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final C5086v2 f53235P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private long f53236Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53232S = sparseIntArray;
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

    public C4920c6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 20, f53231R, f53232S));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53236Q;
            this.f53236Q = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53190C, true);
            N.h(this.f53196I, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53236Q != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53236Q = 1L;
        }
        y();
    }

    private C4920c6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FacilityIconView) objArr[8], (TextView) objArr[9], (ConstraintLayout) objArr[3], (View) objArr[14], (Guideline) objArr[19], (Guideline) objArr[18], (TextView) objArr[4], (ConstraintLayout) objArr[15], (View) objArr[17], (TextView) objArr[16], (ConstraintLayout) objArr[2], (View) objArr[11], (ScrollView) objArr[1], (View) objArr[13], (View) objArr[10], (OlcToolbar) objArr[7], (PremierAccessConfirmUseTimeAndTicketView) objArr[12]);
        this.f53236Q = -1L;
        this.f53203y.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53233N = constraintLayout;
        constraintLayout.setTag(null);
        Object obj = objArr[5];
        this.f53234O = obj != null ? C5095w2.a((View) obj) : null;
        Object obj2 = objArr[6];
        this.f53235P = obj2 != null ? C5086v2.a((View) obj2) : null;
        this.f53190C.setTag(null);
        this.f53194G.setTag(null);
        this.f53196I.setTag(null);
        B(view);
        r();
    }
}
