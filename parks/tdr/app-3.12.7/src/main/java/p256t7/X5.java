package p256t7;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.databinding.ViewDataBinding;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.photomap.list.PhotoMapListFacilityRecyclerView;

/* JADX INFO: compiled from: FragmentPhotoMapListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class X5 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final SwipeRefreshLayout f53040A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageButton f53041w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FrameLayout f53042x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final LocationTabLayoutView f53043y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final PhotoMapListFacilityRecyclerView f53044z;

    protected X5(Object obj, View view, int i10, ImageButton imageButton, FrameLayout frameLayout, LocationTabLayoutView locationTabLayoutView, PhotoMapListFacilityRecyclerView photoMapListFacilityRecyclerView, SwipeRefreshLayout swipeRefreshLayout) {
        super(obj, view, i10);
        this.f53041w = imageButton;
        this.f53042x = frameLayout;
        this.f53043y = locationTabLayoutView;
        this.f53044z = photoMapListFacilityRecyclerView;
        this.f53040A = swipeRefreshLayout;
    }
}
