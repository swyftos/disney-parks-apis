package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.fragment.app.FragmentContainerView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: ActivityGoodsBarcodeScanBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class H extends G {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f52125A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f52126z = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f52127y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52125A = sparseIntArray;
        sparseIntArray.put(R$id.fragment_container, 1);
    }

    public H(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 2, f52126z, f52125A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52127y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52127y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52127y = 1L;
        }
        y();
    }

    private H(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (FragmentContainerView) objArr[1]);
        this.f52127y = -1L;
        this.f52093w.setTag(null);
        B(view);
        r();
    }
}
