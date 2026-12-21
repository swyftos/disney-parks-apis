package p256t7;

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
import p311xa.N;

/* JADX INFO: compiled from: FragmentOrderConfirmationBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class K5 extends J5 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final ViewDataBinding.i f52315L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final SparseIntArray f52316M;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final ConstraintLayout f52317J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f52318K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52316M = sparseIntArray;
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

    public K5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 14, f52315L, f52316M));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52318K;
            this.f52318K = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f52264A, true);
            N.h(this.f52269F, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52318K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52318K = 1L;
        }
        y();
    }

    private K5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[4], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[9], (TextView) objArr[2], (OlcTwoButtonRadioGroup) objArr[6], (View) objArr[10], (FrameLayout) objArr[11], (PaymentOptionsRadioGroupView) objArr[13], (ScrollView) objArr[1], (TextView) objArr[12], (TextView) objArr[5], (OlcToolbar) objArr[3]);
        this.f52318K = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52317J = constraintLayout;
        constraintLayout.setTag(null);
        this.f52264A.setTag(null);
        this.f52269F.setTag(null);
        B(view);
        r();
    }
}
