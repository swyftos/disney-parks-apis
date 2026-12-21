package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityUserAgreementAndCommercialItemsBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class M0 extends L0 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final ViewDataBinding.i f52408G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final SparseIntArray f52409H;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f52410F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52409H = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 1);
        sparseIntArray.put(R$id.premier_access_text, 2);
        sparseIntArray.put(R$id.mobile_order_divider, 3);
        sparseIntArray.put(R$id.mobile_order_text, 4);
        sparseIntArray.put(R$id.photo_divider, 5);
        sparseIntArray.put(R$id.photo_text, 6);
        sparseIntArray.put(R$id.guideline_start, 7);
        sparseIntArray.put(R$id.guideline_end, 8);
    }

    public M0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 9, f52408G, f52409H));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52410F = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52410F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52410F = 1L;
        }
        y();
    }

    private M0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (Guideline) objArr[8], (Guideline) objArr[7], (View) objArr[3], (TextView) objArr[4], (View) objArr[5], (TextView) objArr[6], (TextView) objArr[2], (OlcToolbar) objArr[1]);
        this.f52410F = -1L;
        this.f52336w.setTag(null);
        B(view);
        r();
    }
}
