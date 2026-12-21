package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.w6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentTicketSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5099w6 extends AbstractC5090v6 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f54294F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f54295G;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ConstraintLayout f54296D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f54297E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54295G = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.header_container, 4);
        sparseIntArray.put(R$id.tab_location, 5);
        sparseIntArray.put(R$id.top_divider, 6);
        sparseIntArray.put(R$id.swipe_container, 7);
    }

    public C5099w6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f54294F, f54295G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54297E;
            this.f54297E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f54236x, true);
            N.h(this.f54232A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54297E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54297E = 1L;
        }
        y();
    }

    private C5099w6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FrameLayout) objArr[4], (TextView) objArr[2], (SwipeRefreshLayout) objArr[7], (LocationTabLayoutView) objArr[5], (RecyclerView) objArr[1], (OlcToolbar) objArr[3], (View) objArr[6]);
        this.f54297E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f54296D = constraintLayout;
        constraintLayout.setTag(null);
        this.f54236x.setTag(null);
        this.f54232A.setTag(null);
        B(view);
        r();
    }
}
