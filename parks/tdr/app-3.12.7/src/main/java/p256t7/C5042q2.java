package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPaymentOptionsBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5042q2 extends AbstractC5033p2 {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final ViewDataBinding.i f53945K = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final SparseIntArray f53946L;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f53947J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53946L = sparseIntArray;
        sparseIntArray.put(R$id.text_credit_card_number, 11);
        sparseIntArray.put(R$id.label_credit_card_payment_methods, 12);
    }

    public C5042q2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 13, f53945K, f53946L));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53947J = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53947J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53947J = 1L;
        }
        y();
    }

    private C5042q2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (RadioButton) objArr[9], (Button) objArr[8], (Button) objArr[2], (RadioButton) objArr[4], (RadioButton) objArr[3], (RadioButton) objArr[5], (RadioButton) objArr[6], (RadioButton) objArr[0], (LinearLayout) objArr[1], (RadioButton) objArr[10], (TextView) objArr[12], (TextView) objArr[7], (TextView) objArr[11]);
        this.f53947J = -1L;
        this.f53885w.setTag(null);
        this.f53886x.setTag(null);
        this.f53887y.setTag(null);
        this.f53888z.setTag(null);
        this.f53876A.setTag(null);
        this.f53877B.setTag(null);
        this.f53878C.setTag(null);
        this.f53879D.setTag(null);
        this.f53880E.setTag(null);
        this.f53881F.setTag(null);
        this.f53883H.setTag(null);
        C(viewArr);
        r();
    }
}
