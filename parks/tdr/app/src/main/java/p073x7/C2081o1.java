package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: renamed from: x7.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomCreditInfoInputScreenBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2081o1 extends AbstractC2072n1 {
    private static final ViewDataBinding.i I = null;
    private static final SparseIntArray J;
    private long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.card_number_title_text, 3);
        sparseIntArray.put(R$id.card_number_edit_text, 4);
        sparseIntArray.put(R$id.card_holder_title_text, 5);
        sparseIntArray.put(R$id.card_holder_edit_text, 6);
        sparseIntArray.put(R$id.expiry_date_title_text, 7);
        sparseIntArray.put(R$id.expiry_date_text, 8);
        sparseIntArray.put(R$id.security_code_title_text, 9);
        sparseIntArray.put(R$id.security_code_text, 10);
    }

    public C2081o1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 11, I, J));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.H;
            this.H = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.D, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.H = 1L;
        }
        y();
    }

    private C2081o1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ClearEditTextView) objArr[6], (TextView) objArr[5], (ClearEditTextView) objArr[4], (TextView) objArr[3], (ConstraintLayout) objArr[0], (OlcEditTextView) objArr[8], (TextView) objArr[7], (Button) objArr[1], (OlcEditTextView) objArr[10], (TextView) objArr[9], (OlcToolbar) objArr[2]);
        this.H = -1L;
        this.A.setTag(null);
        this.D.setTag(null);
        B(view);
        r();
    }
}
