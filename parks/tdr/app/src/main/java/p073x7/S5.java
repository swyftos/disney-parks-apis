package p073x7;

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
import ya.M;

/* JADX INFO: compiled from: FragmentPaymentDeliveryTargetBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class S5 extends R5 {
    private static final ViewDataBinding.i P = null;
    private static final SparseIntArray Q;
    private final ScrollView N;
    private long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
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

    public S5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 18, P, Q));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.O;
            this.O = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.N, true);
            M.g(this.I, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.O = 1L;
        }
        y();
    }

    private S5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ClearEditTextView) objArr[15], (ClearEditTextView) objArr[14], (ClearEditTextView) objArr[6], (ClearEditTextView) objArr[5], (ClearEditTextView) objArr[7], (ClearEditTextView) objArr[17], (ClearEditTextView) objArr[9], (ClearEditTextView) objArr[11], (EditText) objArr[13], (ConstraintLayout) objArr[0], (TextView) objArr[12], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[16], (TextView) objArr[8], (OlcToolbar) objArr[3], (View) objArr[10]);
        this.O = -1L;
        this.F.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.N = scrollView;
        scrollView.setTag(null);
        this.I.setTag(null);
        B(view);
        r();
    }
}
