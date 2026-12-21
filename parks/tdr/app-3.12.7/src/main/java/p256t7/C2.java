package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: CustomRecommendGoodsCardBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2 extends B2 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f51971B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f51972C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f51973A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51972C = sparseIntArray;
        sparseIntArray.put(R$id.card, 1);
        sparseIntArray.put(R$id.recommend_goods_image, 2);
        sparseIntArray.put(R$id.recommend_goods_name, 3);
    }

    public C2(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f51971B, f51972C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f51973A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51973A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51973A = 1L;
        }
        y();
    }

    private C2(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (CardView) objArr[1], (ConstraintLayout) objArr[0], (ImageView) objArr[2], (TextView) objArr[3]);
        this.f51973A = -1L;
        this.f51941x.setTag(null);
        B(view);
        r();
    }
}
