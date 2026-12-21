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

/* JADX INFO: renamed from: t7.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomSpotlightItemBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5043q3 extends AbstractC5034p3 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f53948B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f53949C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f53950A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53949C = sparseIntArray;
        sparseIntArray.put(R$id.card, 1);
        sparseIntArray.put(R$id.image, 2);
        sparseIntArray.put(R$id.description, 3);
    }

    public C5043q3(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f53948B, f53949C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53950A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53950A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53950A = 1L;
        }
        y();
    }

    private C5043q3(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (CardView) objArr[1], (ConstraintLayout) objArr[0], (TextView) objArr[3], (ImageView) objArr[2]);
        this.f53950A = -1L;
        this.f53890x.setTag(null);
        B(view);
        r();
    }
}
