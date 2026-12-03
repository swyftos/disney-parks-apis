package p073x7;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.databinding.ViewDataBinding;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.photomap.list.PhotoMapListFacilityRecyclerView;

/* JADX INFO: compiled from: FragmentPhotoMapListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class Z5 extends ViewDataBinding {
    public final SwipeRefreshLayout A;
    public final ImageButton w;
    public final FrameLayout x;
    public final LocationTabLayoutView y;
    public final PhotoMapListFacilityRecyclerView z;

    protected Z5(Object obj, View view, int i, ImageButton imageButton, FrameLayout frameLayout, LocationTabLayoutView locationTabLayoutView, PhotoMapListFacilityRecyclerView photoMapListFacilityRecyclerView, SwipeRefreshLayout swipeRefreshLayout) {
        super(obj, view, i);
        this.w = imageButton;
        this.x = frameLayout;
        this.y = locationTabLayoutView;
        this.z = photoMapListFacilityRecyclerView;
        this.A = swipeRefreshLayout;
    }
}
