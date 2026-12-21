package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentOptionsRadioGroupView;
import p311xa.N;

/* JADX INFO: compiled from: FragmentPaymentMethodsChangeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class S5 extends R5 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f52828C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f52829D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ConstraintLayout f52830A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f52831B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52829D = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.payment_options_radio_groupView, 4);
    }

    public S5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f52828C, f52829D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52831B;
            this.f52831B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f52791w, true);
            N.h(this.f52793y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52831B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52831B = 1L;
        }
        y();
    }

    private S5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[2], (PaymentOptionsRadioGroupView) objArr[4], (ScrollView) objArr[1], (OlcToolbar) objArr[3]);
        this.f52831B = -1L;
        this.f52791w.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52830A = constraintLayout;
        constraintLayout.setTag(null);
        this.f52793y.setTag(null);
        B(view);
        r();
    }
}
