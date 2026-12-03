package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.OlcTwoButtonRadioGroup;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentOptionsRadioGroupView;
import ya.M;

/* JADX INFO: compiled from: FragmentOrderConfirmationBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class M5 extends L5 {
    private static final ViewDataBinding.i L = null;
    private static final SparseIntArray M;
    private final ConstraintLayout J;
    private long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.constraint_layout, 4);
        sparseIntArray.put(R$id.text_purchase_method, 5);
        sparseIntArray.put(R$id.olc_two_radio_button_group, 6);
        sparseIntArray.put(R$id.label_online_photo_recommended_buy, 7);
        sparseIntArray.put(R$id.label_online_photo_not_available_purchase, 8);
        sparseIntArray.put(R$id.label_online_photo_subtotal_amount_notes, 9);
        sparseIntArray.put(R$id.order_border, 10);
        sparseIntArray.put(R$id.order_detail_layout, 11);
        sparseIntArray.put(R$id.text_payment_methods, 12);
        sparseIntArray.put(R$id.payment_options_radio_group, 13);
    }

    public M5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 14, L, M));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.K;
            this.K = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.A, true);
            M.h(this.F, true);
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

    private M5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[4], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[9], (TextView) objArr[2], (OlcTwoButtonRadioGroup) objArr[6], (View) objArr[10], (FrameLayout) objArr[11], (PaymentOptionsRadioGroupView) objArr[13], (ScrollView) objArr[1], (TextView) objArr[12], (TextView) objArr[5], (OlcToolbar) objArr[3]);
        this.K = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.J = constraintLayout;
        constraintLayout.setTag(null);
        this.A.setTag(null);
        this.F.setTag(null);
        B(view);
        r();
    }
}
