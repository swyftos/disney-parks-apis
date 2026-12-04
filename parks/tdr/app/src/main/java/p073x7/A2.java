package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: CustomRecommendFoodsCardBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class A2 extends AbstractC2180z2 {
    private static final ViewDataBinding.i A = null;
    private static final SparseIntArray B;
    private long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R$id.card, 1);
        sparseIntArray.put(R$id.recommend_foods_image, 2);
    }

    public A2(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 3, A, B));
    }

    protected void h() {
        synchronized (this) {
            this.z = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.z = 1L;
        }
        y();
    }

    private A2(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (CardView) objArr[1], (ConstraintLayout) objArr[0], (ImageView) objArr[2]);
        this.z = -1L;
        this.x.setTag(null);
        B(view);
        r();
    }
}
