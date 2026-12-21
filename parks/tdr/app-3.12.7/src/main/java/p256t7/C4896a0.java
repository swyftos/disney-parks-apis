package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityNewsListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4896a0 extends Z {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f53127C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f53128D;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f53129B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53128D = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.refresh, 3);
        sparseIntArray.put(R$id.empty, 4);
    }

    public C4896a0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f53127C, f53128D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53129B;
            this.f53129B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53082y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53129B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53129B = 1L;
        }
        y();
    }

    private C4896a0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (TextView) objArr[4], (RecyclerView) objArr[1], (SwipeRefreshLayout) objArr[3], (OlcToolbar) objArr[2]);
        this.f53129B = -1L;
        this.f53080w.setTag(null);
        this.f53082y.setTag(null);
        B(view);
        r();
    }
}
