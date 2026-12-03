package p073x7;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.tabs.TabLayout;
import jp.tokyodisneyresort.portalapp.ui.common.NoSwipeViewPager;
import jp.tokyodisneyresort.portalapp.ui.main.ModeSwitchView;
import jp.tokyodisneyresort.portalapp.ui.main.ReloadButton;
import jp.tokyodisneyresort.portalapp.ui.main.list.ListModeView;
import jp.tokyodisneyresort.portalapp.ui.main.map.MainMapView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;

/* JADX INFO: renamed from: x7.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentMainMapBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2165x5 extends ViewDataBinding {
    public final CoordinatorLayout A;
    public final ListModeView B;
    public final MainMapView C;
    public final ImageButton D;
    public final ModeSwitchView E;
    public final NoSwipeViewPager F;
    public final TabLayout G;
    public final View w;
    public final FrameLayout x;
    public final ReloadButton y;
    public final FacilityCardListViewPager z;

    protected AbstractC2165x5(Object obj, View view, int i, View view2, FrameLayout frameLayout, ReloadButton reloadButton, FacilityCardListViewPager facilityCardListViewPager, CoordinatorLayout coordinatorLayout, ListModeView listModeView, MainMapView mainMapView, ImageButton imageButton, ModeSwitchView modeSwitchView, NoSwipeViewPager noSwipeViewPager, TabLayout tabLayout) {
        super(obj, view, i);
        this.w = view2;
        this.x = frameLayout;
        this.y = reloadButton;
        this.z = facilityCardListViewPager;
        this.A = coordinatorLayout;
        this.B = listModeView;
        this.C = mainMapView;
        this.D = imageButton;
        this.E = modeSwitchView;
        this.F = noSwipeViewPager;
        this.G = tabLayout;
    }
}
