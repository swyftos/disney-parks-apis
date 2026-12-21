package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.fragment.app.FragmentContainerView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityBrazeContentCardsBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4922d extends AbstractC4913c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f53241A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f53242z = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f53243y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53241A = sparseIntArray;
        sparseIntArray.put(R$id.fragment_container, 1);
    }

    public C4922d(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 2, f53242z, f53241A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53243y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53243y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53243y = 1L;
        }
        y();
    }

    private C4922d(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (FragmentContainerView) objArr[1]);
        this.f53243y = -1L;
        this.f53207w.setTag(null);
        B(view);
        r();
    }
}
