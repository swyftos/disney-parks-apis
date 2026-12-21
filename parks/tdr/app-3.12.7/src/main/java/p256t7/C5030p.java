package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.fragment.app.FragmentContainerView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityEntryRequestBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5030p extends AbstractC5021o {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f53852A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f53853z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ConstraintLayout f53854x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f53855y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53852A = sparseIntArray;
        sparseIntArray.put(R$id.nav_host_fragment, 1);
    }

    public C5030p(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 2, f53853z, f53852A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53855y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53855y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53855y = 1L;
        }
        y();
    }

    private C5030p(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FragmentContainerView) objArr[1]);
        this.f53855y = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53854x = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
