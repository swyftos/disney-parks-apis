package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: compiled from: ActivityTpsTicketSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class E0 extends D0 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f52038D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f52039E;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f52040C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52039E = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.location_tab, 4);
        sparseIntArray.put(R$id.refresh, 5);
    }

    public E0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f52038D, f52039E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52040C;
            this.f52040C = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f51999y, true);
            N.h(this.f51995A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52040C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52040C = 1L;
        }
        y();
    }

    private E0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (LocationTabLayoutView) objArr[4], (Button) objArr[2], (SwipeRefreshLayout) objArr[5], (RecyclerView) objArr[1], (OlcToolbar) objArr[3]);
        this.f52040C = -1L;
        this.f51997w.setTag(null);
        this.f51999y.setTag(null);
        this.f51995A.setTag(null);
        B(view);
        r();
    }
}
