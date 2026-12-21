package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityRecommendFoodsDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5093w0 extends AbstractC5084v0 {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final ViewDataBinding.i f54274I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final SparseIntArray f54275J;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private long f54276H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54275J = sparseIntArray;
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

    public C5093w0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 11, f54274I, f54275J));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54276H;
            this.f54276H = 0L;
        }
        if ((j10 & 1) != 0) {
            N.j(this.f54178x, true);
            N.h(this.f54176G, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54276H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54276H = 1L;
        }
        y();
    }

    private C5093w0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageView) objArr[10], (ConstraintLayout) objArr[0], (TextView) objArr[8], (ImageView) objArr[2], (Button) objArr[6], (LinearLayout) objArr[5], (Button) objArr[7], (TextView) objArr[3], (TextView) objArr[9], (TextView) objArr[4], (ScrollView) objArr[1]);
        this.f54276H = -1L;
        this.f54178x.setTag(null);
        this.f54176G.setTag(null);
        B(view);
        r();
    }
}
