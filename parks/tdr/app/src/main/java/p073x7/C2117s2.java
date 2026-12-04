package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: x7.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPaymentOptionsBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2117s2 extends AbstractC2108r2 {
    private static final ViewDataBinding.i K = null;
    private static final SparseIntArray L;
    private long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R$id.text_credit_card_number, 11);
        sparseIntArray.put(R$id.label_credit_card_payment_methods, 12);
    }

    public C2117s2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 13, K, L));
    }

    protected void h() {
        synchronized (this) {
            this.J = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.J = 1L;
        }
        y();
    }

    private C2117s2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (RadioButton) objArr[9], (Button) objArr[8], (Button) objArr[2], (RadioButton) objArr[4], (RadioButton) objArr[3], (RadioButton) objArr[5], (RadioButton) objArr[6], (RadioButton) objArr[0], (LinearLayout) objArr[1], (RadioButton) objArr[10], (TextView) objArr[12], (TextView) objArr[7], (TextView) objArr[11]);
        this.J = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.H.setTag(null);
        C(viewArr);
        r();
    }
}
