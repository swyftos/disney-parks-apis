package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.e6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessPurchaseAgreementBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4938e6 extends AbstractC4929d6 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f53344F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f53345G;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ConstraintLayout f53346D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f53347E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53345G = sparseIntArray;
        sparseIntArray.put(R$id.olcToolbar, 2);
        sparseIntArray.put(R$id.container, 3);
        sparseIntArray.put(R$id.confirm_agreement, 4);
        sparseIntArray.put(R$id.confirm_check, 5);
        sparseIntArray.put(R$id.confirm_check_box, 6);
        sparseIntArray.put(R$id.confirm_description, 7);
    }

    public C4938e6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f53344F, f53345G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53347E;
            this.f53347E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53308B, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53347E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53347E = 1L;
        }
        y();
    }

    private C4938e6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[4], (LinearLayout) objArr[5], (CheckBox) objArr[6], (TextView) objArr[7], (ScrollView) objArr[3], (TextView) objArr[1], (OlcToolbar) objArr[2]);
        this.f53347E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53346D = constraintLayout;
        constraintLayout.setTag(null);
        this.f53308B.setTag(null);
        B(view);
        r();
    }
}
