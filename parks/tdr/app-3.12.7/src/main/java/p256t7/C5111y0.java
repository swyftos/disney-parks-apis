package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.fragment.app.FragmentContainerView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityRefactoredFastpassBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5111y0 extends AbstractC5102x0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f54381A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f54382z = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f54383y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54381A = sparseIntArray;
        sparseIntArray.put(R$id.nav_host_fragment, 1);
    }

    public C5111y0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 2, f54382z, f54381A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f54383y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54383y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54383y = 1L;
        }
        y();
    }

    private C5111y0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (FragmentContainerView) objArr[1]);
        this.f54383y = -1L;
        this.f54304w.setTag(null);
        B(view);
        r();
    }
}
