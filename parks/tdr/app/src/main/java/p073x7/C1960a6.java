package p073x7;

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
import ya.M;

/* JADX INFO: renamed from: x7.a6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPhotoMapListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1960a6 extends Z5 {
    private static final ViewDataBinding.i D = null;
    private static final SparseIntArray E;
    private final CoordinatorLayout B;
    private long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.layout_tab, 3);
        sparseIntArray.put(R$id.refresh, 4);
        sparseIntArray.put(R$id.button_sort_menu, 5);
    }

    public C1960a6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, D, E));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.z, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.C = 1L;
        }
        y();
    }

    private C1960a6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[5], (FrameLayout) objArr[2], (LocationTabLayoutView) objArr[3], (PhotoMapListFacilityRecyclerView) objArr[1], (SwipeRefreshLayout) objArr[4]);
        this.C = -1L;
        this.z.setTag(null);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArr[0];
        this.B = coordinatorLayout;
        coordinatorLayout.setTag(null);
        B(view);
        r();
    }
}
