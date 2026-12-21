package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.photomap.list.PhotoMapListFacilityRecyclerView;
import p311xa.N;

/* JADX INFO: compiled from: FragmentPhotoMapListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Y5 extends X5 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f53072D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f53073E;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final CoordinatorLayout f53074B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f53075C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53073E = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.layout_tab, 3);
        sparseIntArray.put(R$id.refresh, 4);
        sparseIntArray.put(R$id.button_sort_menu, 5);
    }

    public Y5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f53072D, f53073E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53075C;
            this.f53075C = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53044z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53075C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53075C = 1L;
        }
        y();
    }

    private Y5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[5], (FrameLayout) objArr[2], (LocationTabLayoutView) objArr[3], (PhotoMapListFacilityRecyclerView) objArr[1], (SwipeRefreshLayout) objArr[4]);
        this.f53075C = -1L;
        this.f53044z.setTag(null);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArr[0];
        this.f53074B = coordinatorLayout;
        coordinatorLayout.setTag(null);
        B(view);
        r();
    }
}
