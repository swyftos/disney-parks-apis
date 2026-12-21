package p256t7;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class R1 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ConstraintLayout f52760A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final LocationTabLayoutView f52761B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageButton f52762w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FrameLayout f52763x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final FacilityRecyclerView f52764y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final SwipeRefreshLayout f52765z;

    protected R1(Object obj, View view, int i10, ImageButton imageButton, FrameLayout frameLayout, FacilityRecyclerView facilityRecyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout, LocationTabLayoutView locationTabLayoutView) {
        super(obj, view, i10);
        this.f52762w = imageButton;
        this.f52763x = frameLayout;
        this.f52764y = facilityRecyclerView;
        this.f52765z = swipeRefreshLayout;
        this.f52760A = constraintLayout;
        this.f52761B = locationTabLayoutView;
    }

    public static R1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static R1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (R1) ViewDataBinding.q(layoutInflater, R$layout.custom_list_mode_layout, viewGroup, z10, obj);
    }
}
