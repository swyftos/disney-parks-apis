package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: compiled from: FragmentContentTimeSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class I4 extends H4 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f52207B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f52208C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f52209A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f52210z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52208C = sparseIntArray;
        sparseIntArray.put(R$id.olcToolbar, 3);
    }

    public I4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f52207B, f52208C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52209A;
            this.f52209A = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f52159w, true);
            N.h(this.f52161y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52209A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52209A = 1L;
        }
        y();
    }

    private I4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[2], (OlcToolbar) objArr[3], (RecyclerView) objArr[1]);
        this.f52209A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52210z = constraintLayout;
        constraintLayout.setTag(null);
        this.f52159w.setTag(null);
        this.f52161y.setTag(null);
        B(view);
        r();
    }
}
