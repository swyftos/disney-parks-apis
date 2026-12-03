package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPurchaseHistoryBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2133u0 extends AbstractC2124t0 {
    private static final ViewDataBinding.i G = null;
    private static final SparseIntArray H;
    private long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 1);
        sparseIntArray.put(R$id.text_reservation_and_purchase_history, 2);
        sparseIntArray.put(R$id.mobile_order_divider, 3);
        sparseIntArray.put(R$id.mobile_order_history_text, 4);
        sparseIntArray.put(R$id.photo_divider, 5);
        sparseIntArray.put(R$id.text_photo_purchase_history, 6);
        sparseIntArray.put(R$id.purchase_divider, 7);
        sparseIntArray.put(R$id.text_merchandise_purchase_history, 8);
    }

    public C2133u0(e eVar, View view) {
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

    private C2133u0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (View) objArr[3], (TextView) objArr[4], (View) objArr[5], (View) objArr[7], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[2], (OlcToolbar) objArr[1]);
        this.F = -1L;
        this.w.setTag(null);
        B(view);
        r();
    }
}
