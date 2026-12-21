package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPurchaseHistoryBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5075u0 extends AbstractC5066t0 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final ViewDataBinding.i f54137G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final SparseIntArray f54138H;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f54139F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54138H = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 1);
        sparseIntArray.put(R$id.text_reservation_and_purchase_history, 2);
        sparseIntArray.put(R$id.mobile_order_divider, 3);
        sparseIntArray.put(R$id.mobile_order_history_text, 4);
        sparseIntArray.put(R$id.photo_divider, 5);
        sparseIntArray.put(R$id.text_photo_purchase_history, 6);
        sparseIntArray.put(R$id.purchase_divider, 7);
        sparseIntArray.put(R$id.text_merchandise_purchase_history, 8);
    }

    public C5075u0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 9, f54137G, f54138H));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f54139F = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54139F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54139F = 1L;
        }
        y();
    }

    private C5075u0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (View) objArr[3], (TextView) objArr[4], (View) objArr[5], (View) objArr[7], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[2], (OlcToolbar) objArr[1]);
        this.f54139F = -1L;
        this.f54073w.setTag(null);
        B(view);
        r();
    }
}
