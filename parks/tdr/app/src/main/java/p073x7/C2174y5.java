package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.google.android.material.tabs.TabLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.NoSwipeViewPager;
import jp.tokyodisneyresort.portalapp.ui.main.ModeSwitchView;
import jp.tokyodisneyresort.portalapp.ui.main.ReloadButton;
import jp.tokyodisneyresort.portalapp.ui.main.list.ListModeView;
import jp.tokyodisneyresort.portalapp.ui.main.map.MainMapView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;
import ya.M;

/* JADX INFO: renamed from: x7.y5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentMainMapBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2174y5 extends AbstractC2165x5 {
    private static final ViewDataBinding.i I = null;
    private static final SparseIntArray J;
    private long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R$id.map_view, 5);
        sparseIntArray.put(R$id.list_layout_view, 6);
        sparseIntArray.put(R$id.background, 7);
        sparseIntArray.put(R$id.bottom_sheet, 8);
        sparseIntArray.put(R$id.tabs, 9);
        sparseIntArray.put(R$id.tab_content_view_pager, 10);
    }

    public C2174y5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 11, I, J));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.H;
            this.H = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.y, true);
            M.g(this.z, true);
            M.g(this.D, true);
            M.g(this.E, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.H = 1L;
        }
        y();
    }

    private C2174y5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (View) objArr[7], (FrameLayout) objArr[8], (ReloadButton) objArr[4], (FacilityCardListViewPager) objArr[2], (CoordinatorLayout) objArr[0], (ListModeView) objArr[6], (MainMapView) objArr[5], (ImageButton) objArr[3], (ModeSwitchView) objArr[1], (NoSwipeViewPager) objArr[10], (TabLayout) objArr[9]);
        this.H = -1L;
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        B(view);
        r();
    }
}
