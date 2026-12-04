package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import ya.M;

/* JADX INFO: renamed from: x7.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityRecommendFoodsDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2151w0 extends AbstractC2142v0 {
    private static final ViewDataBinding.i I = null;
    private static final SparseIntArray J;
    private long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R$id.image, 2);
        sparseIntArray.put(R$id.name_text, 3);
        sparseIntArray.put(R$id.price_text, 4);
        sparseIntArray.put(R$id.menu_button_container, 5);
        sparseIntArray.put(R$id.map_button, 6);
        sparseIntArray.put(R$id.mobile_order_button, 7);
        sparseIntArray.put(R$id.detail_text, 8);
        sparseIntArray.put(R$id.overview_text, 9);
        sparseIntArray.put(R$id.close_button, 10);
    }

    public C2151w0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 11, I, J));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.H;
            this.H = 0L;
        }
        if ((j & 1) != 0) {
            M.j(this.x, true);
            M.h(this.G, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.H = 1L;
        }
        y();
    }

    private C2151w0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageView) objArr[10], (ConstraintLayout) objArr[0], (TextView) objArr[8], (ImageView) objArr[2], (Button) objArr[6], (LinearLayout) objArr[5], (Button) objArr[7], (TextView) objArr[3], (TextView) objArr[9], (TextView) objArr[4], (ScrollView) objArr[1]);
        this.H = -1L;
        this.x.setTag(null);
        this.G.setTag(null);
        B(view);
        r();
    }
}
