package p073x7;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class M0 extends L0 {
    private static final ViewDataBinding.i G = null;
    private static final SparseIntArray H;
    private long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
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
        this(eVar, view, ViewDataBinding.u(eVar, view, 9, G, H));
    }

    protected void h() {
        synchronized (this) {
            this.F = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.F = 1L;
        }
        y();
    }

    private M0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (Guideline) objArr[8], (Guideline) objArr[7], (View) objArr[3], (TextView) objArr[4], (View) objArr[5], (TextView) objArr[6], (TextView) objArr[2], (OlcToolbar) objArr[1]);
        this.F = -1L;
        this.w.setTag(null);
        B(view);
        r();
    }
}
