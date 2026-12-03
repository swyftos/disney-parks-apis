package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.main.list.FacilityRecyclerView;

/* JADX INFO: compiled from: CustomListModeLayoutBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class T1 extends ViewDataBinding {
    public final ConstraintLayout A;
    public final LocationTabLayoutView B;
    public final ImageButton w;
    public final FrameLayout x;
    public final FacilityRecyclerView y;
    public final SwipeRefreshLayout z;

    protected T1(Object obj, View view, int i, ImageButton imageButton, FrameLayout frameLayout, FacilityRecyclerView facilityRecyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout, LocationTabLayoutView locationTabLayoutView) {
        super(obj, view, i);
        this.w = imageButton;
        this.x = frameLayout;
        this.y = facilityRecyclerView;
        this.z = swipeRefreshLayout;
        this.A = constraintLayout;
        this.B = locationTabLayoutView;
    }

    public static T1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static T1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (T1) ViewDataBinding.q(layoutInflater, R$layout.custom_list_mode_layout, viewGroup, z, obj);
    }
}
