package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomRecommendFoodsCardBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5113y2 extends AbstractC5104x2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f54387A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f54388B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f54389z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54388B = sparseIntArray;
        sparseIntArray.put(R$id.card, 1);
        sparseIntArray.put(R$id.recommend_foods_image, 2);
    }

    public C5113y2(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 3, f54387A, f54388B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f54389z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54389z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54389z = 1L;
        }
        y();
    }

    private C5113y2(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (CardView) objArr[1], (ConstraintLayout) objArr[0], (ImageView) objArr[2]);
        this.f54389z = -1L;
        this.f54309x.setTag(null);
        B(view);
        r();
    }
}
