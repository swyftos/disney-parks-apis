package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: compiled from: ActivityFilterBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class B extends A {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f51931B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f51932C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f51933A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51932C = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
    }

    public B(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f51931B, f51932C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f51933A;
            this.f51933A = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f51899x, true);
            N.g(this.f51900y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51933A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51933A = 1L;
        }
        y();
    }

    private B(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (RecyclerView) objArr[1], (Button) objArr[2], (OlcToolbar) objArr[3]);
        this.f51933A = -1L;
        this.f51898w.setTag(null);
        this.f51899x.setTag(null);
        this.f51900y.setTag(null);
        B(view);
        r();
    }
}
