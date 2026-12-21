package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomCreditInfoInputScreenBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5005m1 extends AbstractC4996l1 {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final ViewDataBinding.i f53727I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final SparseIntArray f53728J;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private long f53729H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53728J = sparseIntArray;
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

    public C5005m1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 11, f53727I, f53728J));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53729H;
            this.f53729H = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53654D, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53729H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53729H = 1L;
        }
        y();
    }

    private C5005m1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ClearEditTextView) objArr[6], (TextView) objArr[5], (ClearEditTextView) objArr[4], (TextView) objArr[3], (ConstraintLayout) objArr[0], (OlcEditTextView) objArr[8], (TextView) objArr[7], (Button) objArr[1], (OlcEditTextView) objArr[10], (TextView) objArr[9], (OlcToolbar) objArr[2]);
        this.f53729H = -1L;
        this.f53651A.setTag(null);
        this.f53654D.setTag(null);
        B(view);
        r();
    }
}
