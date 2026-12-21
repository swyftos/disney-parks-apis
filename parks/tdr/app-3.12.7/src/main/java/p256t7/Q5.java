package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: compiled from: FragmentPaymentDeliveryTargetBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Q5 extends P5 {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final ViewDataBinding.i f52732P = null;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final SparseIntArray f52733Q;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final ScrollView f52734N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f52735O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52733Q = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.text_name_label, 4);
        sparseIntArray.put(R$id.edit_last_name, 5);
        sparseIntArray.put(R$id.edit_first_name, 6);
        sparseIntArray.put(R$id.edit_name_kana, 7);
        sparseIntArray.put(R$id.text_postcode_label, 8);
        sparseIntArray.put(R$id.edit_postcode_first, 9);
        sparseIntArray.put(R$id.view_postcode_hyphen, 10);
        sparseIntArray.put(R$id.edit_postcode_last, 11);
        sparseIntArray.put(R$id.text_address_auto_entry, 12);
        sparseIntArray.put(R$id.edit_prefectures, 13);
        sparseIntArray.put(R$id.edit_city, 14);
        sparseIntArray.put(R$id.edit_address, 15);
        sparseIntArray.put(R$id.text_phone_number_label, 16);
        sparseIntArray.put(R$id.edit_phone_number, 17);
    }

    public Q5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 18, f52732P, f52733Q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52735O;
            this.f52735O = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f52734N, true);
            N.g(this.f52691I, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52735O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52735O = 1L;
        }
        y();
    }

    private Q5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ClearEditTextView) objArr[15], (ClearEditTextView) objArr[14], (ClearEditTextView) objArr[6], (ClearEditTextView) objArr[5], (ClearEditTextView) objArr[7], (ClearEditTextView) objArr[17], (ClearEditTextView) objArr[9], (ClearEditTextView) objArr[11], (EditText) objArr[13], (ConstraintLayout) objArr[0], (TextView) objArr[12], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[16], (TextView) objArr[8], (OlcToolbar) objArr[3], (View) objArr[10]);
        this.f52735O = -1L;
        this.f52688F.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.f52734N = scrollView;
        scrollView.setTag(null);
        this.f52691I.setTag(null);
        B(view);
        r();
    }
}
