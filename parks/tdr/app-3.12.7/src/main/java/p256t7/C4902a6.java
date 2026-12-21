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

/* JADX INFO: renamed from: t7.a6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPhotoPurchaseHistoryListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4902a6 extends Z5 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f53150B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f53151C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f53152A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53151C = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.purchase_history_considerations, 3);
    }

    public C4902a6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f53150B, f53151C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53152A;
            this.f53152A = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53117y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53152A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53152A = 1L;
        }
        y();
    }

    private C4902a6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (TextView) objArr[3], (RecyclerView) objArr[1], (OlcToolbar) objArr[2]);
        this.f53152A = -1L;
        this.f53115w.setTag(null);
        this.f53117y.setTag(null);
        B(view);
        r();
    }
}
