package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.LinkTextView;
import ya.M;

/* JADX INFO: compiled from: FragmentOrderCompleteBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class K5 extends J5 {
    private static final ViewDataBinding.i Q = null;
    private static final SparseIntArray R;
    private final ConstraintLayout N;
    private final ScrollView O;
    private long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R$id.constraint_layout, 2);
        sparseIntArray.put(R$id.order_complete_title, 3);
        sparseIntArray.put(R$id.order_complete_message, 4);
        sparseIntArray.put(R$id.payment_due_message, 5);
        sparseIntArray.put(R$id.table_layout, 6);
        sparseIntArray.put(R$id.text_order_number, 7);
        sparseIntArray.put(R$id.order_number, 8);
        sparseIntArray.put(R$id.text_receipt_authority_number_or_convenience_name, 9);
        sparseIntArray.put(R$id.receipt_authority_number_or_convenience_name, 10);
        sparseIntArray.put(R$id.text_customer_number_or_transfer_url, 11);
        sparseIntArray.put(R$id.customer_number_or_transfer_url, 12);
        sparseIntArray.put(R$id.text_confirmation_number_or_reception_number, 13);
        sparseIntArray.put(R$id.confirmation_number_or_reception_number, 14);
        sparseIntArray.put(R$id.space, 15);
        sparseIntArray.put(R$id.cd_image, 16);
        sparseIntArray.put(R$id.button_cd_buy, 17);
        sparseIntArray.put(R$id.button_close, 18);
    }

    public K5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 19, Q, R));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.P;
            this.P = 0L;
        }
        if ((j & 1) != 0) {
            M.j(this.N, true);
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

    private K5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[17], (Button) objArr[18], (ImageView) objArr[16], (TextView) objArr[14], (ConstraintLayout) objArr[2], (TextView) objArr[12], (LinkTextView) objArr[4], (TextView) objArr[3], (TextView) objArr[8], (LinkTextView) objArr[5], (TextView) objArr[10], (Space) objArr[15], (TableLayout) objArr[6], (TextView) objArr[13], (TextView) objArr[11], (TextView) objArr[7], (TextView) objArr[9]);
        this.P = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.N = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.O = scrollView;
        scrollView.setTag(null);
        B(view);
        r();
    }
}
