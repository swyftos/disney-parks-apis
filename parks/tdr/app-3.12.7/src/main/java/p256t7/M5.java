package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: compiled from: FragmentOrderDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class M5 extends L5 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final ViewDataBinding.i f52427g0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final SparseIntArray f52428h0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final ConstraintLayout f52429d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final ScrollView f52430e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f52431f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52428h0 = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.constraint_layout, 4);
        sparseIntArray.put(R$id.text_storage_period_excess, 5);
        sparseIntArray.put(R$id.guideline_start, 6);
        sparseIntArray.put(R$id.guideline_end, 7);
        sparseIntArray.put(R$id.item_purchase_product, 8);
        sparseIntArray.put(R$id.purchase_product, 9);
        sparseIntArray.put(R$id.item_quantity, 10);
        sparseIntArray.put(R$id.quantity, 11);
        sparseIntArray.put(R$id.item_order_datetime, 12);
        sparseIntArray.put(R$id.order_datetime, 13);
        sparseIntArray.put(R$id.item_order_number, 14);
        sparseIntArray.put(R$id.order_number, 15);
        sparseIntArray.put(R$id.product_border, 16);
        sparseIntArray.put(R$id.item_total_amount, 17);
        sparseIntArray.put(R$id.total_amount, 18);
        sparseIntArray.put(R$id.item_payment_method, 19);
        sparseIntArray.put(R$id.payment_method, 20);
        sparseIntArray.put(R$id.credit_card_number, 21);
        sparseIntArray.put(R$id.credit_payment_method, 22);
        sparseIntArray.put(R$id.view, 23);
        sparseIntArray.put(R$id.group_delivery, 24);
        sparseIntArray.put(R$id.group_delivery_time, 25);
        sparseIntArray.put(R$id.item_shipping_info, 26);
        sparseIntArray.put(R$id.shipping_name, 27);
        sparseIntArray.put(R$id.shipping_name_kana, 28);
        sparseIntArray.put(R$id.shipping_postal_code, 29);
        sparseIntArray.put(R$id.shipping_address, 30);
        sparseIntArray.put(R$id.item_phone_number, 31);
        sparseIntArray.put(R$id.phone_number, 32);
        sparseIntArray.put(R$id.item_delivery_time, 33);
        sparseIntArray.put(R$id.delivery_time, 34);
    }

    public M5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 35, f52427g0, f52428h0));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52431f0;
            this.f52431f0 = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f52430e0, true);
            N.g(this.f52381U, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52431f0 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52431f0 = 1L;
        }
        y();
    }

    private M5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[4], (TextView) objArr[21], (TextView) objArr[22], (TextView) objArr[34], (Group) objArr[24], (Group) objArr[25], (Guideline) objArr[7], (Guideline) objArr[6], (TextView) objArr[33], (TextView) objArr[12], (TextView) objArr[14], (TextView) objArr[19], (TextView) objArr[31], (TextView) objArr[8], (TextView) objArr[10], (TextView) objArr[26], (TextView) objArr[17], (TextView) objArr[13], (TextView) objArr[15], (TextView) objArr[20], (TextView) objArr[32], (View) objArr[16], (TextView) objArr[9], (TextView) objArr[11], (TextView) objArr[2], (TextView) objArr[30], (TextView) objArr[27], (TextView) objArr[28], (TextView) objArr[29], (TextView) objArr[5], (OlcToolbar) objArr[3], (TextView) objArr[18], (View) objArr[23]);
        this.f52431f0 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52429d0 = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.f52430e0 = scrollView;
        scrollView.setTag(null);
        this.f52381U.setTag(null);
        B(view);
        r();
    }
}
