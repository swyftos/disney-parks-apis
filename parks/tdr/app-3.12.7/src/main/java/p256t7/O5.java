package p256t7;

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
import p311xa.N;

/* JADX INFO: compiled from: FragmentOrderFixingBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class O5 extends N5 {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final ViewDataBinding.i f52609w0 = null;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final SparseIntArray f52610x0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final ConstraintLayout f52611u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private long f52612v0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52610x0 = sparseIntArray;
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

    public O5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 51, f52609w0, f52610x0));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52612v0;
            this.f52612v0 = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f52538S, true);
            N.h(this.f52552g0, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52612v0 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52612v0 = 1L;
        }
        y();
    }

    private O5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[41], (TextView) objArr[14], (Button) objArr[37], (Button) objArr[45], (Button) objArr[23], (Group) objArr[35], (Group) objArr[6], (TextView) objArr[12], (ConstraintLayout) objArr[4], (TextView) objArr[31], (TextView) objArr[25], (View) objArr[43], (TextView) objArr[10], (TextView) objArr[38], (TextView) objArr[39], (TextView) objArr[46], (View) objArr[47], (TextView) objArr[49], (ConstraintLayout) objArr[27], (TextView) objArr[30], (ClearEditTextView) objArr[29], (TextView) objArr[28], (TextView) objArr[2], (LinkTextView) objArr[50], (View) objArr[21], (TextView) objArr[26], (TextView) objArr[24], (Barrier) objArr[32], (Group) objArr[34], (View) objArr[33], (TextView) objArr[42], (TextView) objArr[40], (TextView) objArr[20], (TextView) objArr[8], (TextView) objArr[18], (View) objArr[15], (ScrollView) objArr[1], (TextView) objArr[48], (TextView) objArr[11], (TextView) objArr[36], (TextView) objArr[9], (TextView) objArr[44], (TextView) objArr[16], (TextView) objArr[22], (TextView) objArr[7], (TextView) objArr[17], (TextView) objArr[5], (TextView) objArr[19], (TextView) objArr[13], (OlcToolbar) objArr[3]);
        this.f52612v0 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52611u0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f52538S.setTag(null);
        this.f52552g0.setTag(null);
        B(view);
        r();
    }
}
