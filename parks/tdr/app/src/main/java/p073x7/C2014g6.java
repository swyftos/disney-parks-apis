package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: renamed from: x7.g6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessPurchaseAgreementBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2014g6 extends AbstractC2005f6 {
    private static final ViewDataBinding.i F = null;
    private static final SparseIntArray G;
    private final ConstraintLayout D;
    private long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R$id.olcToolbar, 2);
        sparseIntArray.put(R$id.container, 3);
        sparseIntArray.put(R$id.confirm_agreement, 4);
        sparseIntArray.put(R$id.confirm_check, 5);
        sparseIntArray.put(R$id.confirm_check_box, 6);
        sparseIntArray.put(R$id.confirm_description, 7);
    }

    public C2014g6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, F, G));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.B, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.E = 1L;
        }
        y();
    }

    private C2014g6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[4], (LinearLayout) objArr[5], (CheckBox) objArr[6], (TextView) objArr[7], (ScrollView) objArr[3], (TextView) objArr[1], (OlcToolbar) objArr[2]);
        this.E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        this.B.setTag(null);
        B(view);
        r();
    }
}
