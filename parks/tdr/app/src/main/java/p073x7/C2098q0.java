package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.fragment.app.FragmentContainerView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: x7.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPremierAccessBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2098q0 extends AbstractC2089p0 {
    private static final SparseIntArray A;
    private static final ViewDataBinding.i z = null;
    private final ConstraintLayout x;
    private long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R$id.nav_host_fragment, 1);
    }

    public C2098q0(e eVar, View view) {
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

    private C2098q0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FragmentContainerView) objArr[1]);
        this.y = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.x = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
