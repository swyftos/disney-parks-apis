package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.fragment.app.FragmentContainerView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: ActivityGoodsBarcodeScanBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class H extends G {
    private static final SparseIntArray A;
    private static final ViewDataBinding.i z = null;
    private long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R$id.fragment_container, 1);
    }

    public H(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 2, z, A));
    }

    protected void h() {
        synchronized (this) {
            this.y = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.y = 1L;
        }
        y();
    }

    private H(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (FragmentContainerView) objArr[1]);
        this.y = -1L;
        this.w.setTag(null);
        B(view);
        r();
    }
}
