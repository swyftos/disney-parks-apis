package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.LinkTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: compiled from: FragmentOrderFixingBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class Q5 extends P5 {
    private static final ViewDataBinding.i w0 = null;
    private static final SparseIntArray x0;
    private final ConstraintLayout u0;
    private long v0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x0 = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.constraint_layout, 4);
        sparseIntArray.put(R$id.text_label_request_amount, 5);
        sparseIntArray.put(R$id.cd_only_group, 6);
        sparseIntArray.put(R$id.text_label_product_sum, 7);
        sparseIntArray.put(R$id.product_sum, 8);
        sparseIntArray.put(R$id.text_label_delivery_fee, 9);
        sparseIntArray.put(R$id.delivery_fee, 10);
        sparseIntArray.put(R$id.text_label_collect_on_delivery_fee, 11);
        sparseIntArray.put(R$id.collect_on_delivery_fee, 12);
        sparseIntArray.put(R$id.text_label_sum, 13);
        sparseIntArray.put(R$id.all_sum_price, 14);
        sparseIntArray.put(R$id.request_amount_border, 15);
        sparseIntArray.put(R$id.text_label_order_detail, 16);
        sparseIntArray.put(R$id.text_label_purchase_product, 17);
        sparseIntArray.put(R$id.purchase_product, 18);
        sparseIntArray.put(R$id.text_label_set_count, 19);
        sparseIntArray.put(R$id.product_set_count, 20);
        sparseIntArray.put(R$id.order_detail_border, 21);
        sparseIntArray.put(R$id.text_label_payment_methods, 22);
        sparseIntArray.put(R$id.button_payment_methods_change, 23);
        sparseIntArray.put(R$id.payment_method, 24);
        sparseIntArray.put(R$id.credit_card_number, 25);
        sparseIntArray.put(R$id.payment_credit_method, 26);
        sparseIntArray.put(R$id.email_address, 27);
        sparseIntArray.put(R$id.email_address_title, 28);
        sparseIntArray.put(R$id.email_address_edit, 29);
        sparseIntArray.put(R$id.email_address_description, 30);
        sparseIntArray.put(R$id.convenience_store_name, 31);
        sparseIntArray.put(R$id.payment_method_barrier, 32);
        sparseIntArray.put(R$id.payment_methods_border, 33);
        sparseIntArray.put(R$id.payment_method_group, 34);
        sparseIntArray.put(R$id.cd_only_delivery_group, 35);
        sparseIntArray.put(R$id.text_label_delivery, 36);
        sparseIntArray.put(R$id.button_delivery_change, 37);
        sparseIntArray.put(R$id.delivery_name, 38);
        sparseIntArray.put(R$id.delivery_name_kana, 39);
        sparseIntArray.put(R$id.postal_code, 40);
        sparseIntArray.put(R$id.address, 41);
        sparseIntArray.put(R$id.phone_number, 42);
        sparseIntArray.put(R$id.delivery_border, 43);
        sparseIntArray.put(R$id.text_label_delivery_time, 44);
        sparseIntArray.put(R$id.button_delivery_time_change, 45);
        sparseIntArray.put(R$id.delivery_time, 46);
        sparseIntArray.put(R$id.delivery_time_border, 47);
        sparseIntArray.put(R$id.subtotal_amount_notes, 48);
        sparseIntArray.put(R$id.download_caution, 49);
        sparseIntArray.put(R$id.order_caution, 50);
    }

    public Q5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 51, w0, x0));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.v0;
            this.v0 = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.S, true);
            M.h(this.g0, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.v0 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.v0 = 1L;
        }
        y();
    }

    private Q5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[41], (TextView) objArr[14], (Button) objArr[37], (Button) objArr[45], (Button) objArr[23], (Group) objArr[35], (Group) objArr[6], (TextView) objArr[12], (ConstraintLayout) objArr[4], (TextView) objArr[31], (TextView) objArr[25], (View) objArr[43], (TextView) objArr[10], (TextView) objArr[38], (TextView) objArr[39], (TextView) objArr[46], (View) objArr[47], (TextView) objArr[49], (ConstraintLayout) objArr[27], (TextView) objArr[30], (ClearEditTextView) objArr[29], (TextView) objArr[28], (TextView) objArr[2], (LinkTextView) objArr[50], (View) objArr[21], (TextView) objArr[26], (TextView) objArr[24], (Barrier) objArr[32], (Group) objArr[34], (View) objArr[33], (TextView) objArr[42], (TextView) objArr[40], (TextView) objArr[20], (TextView) objArr[8], (TextView) objArr[18], (View) objArr[15], (ScrollView) objArr[1], (TextView) objArr[48], (TextView) objArr[11], (TextView) objArr[36], (TextView) objArr[9], (TextView) objArr[44], (TextView) objArr[16], (TextView) objArr[22], (TextView) objArr[7], (TextView) objArr[17], (TextView) objArr[5], (TextView) objArr[19], (TextView) objArr[13], (OlcToolbar) objArr[3]);
        this.v0 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.u0 = constraintLayout;
        constraintLayout.setTag(null);
        this.S.setTag(null);
        this.g0.setTag(null);
        B(view);
        r();
    }
}
