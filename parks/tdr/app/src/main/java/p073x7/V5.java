package p073x7;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcTabLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListAnchorTextView;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListRecyclerView;

/* JADX INFO: compiled from: FragmentPhotoListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class V5 extends ViewDataBinding {
    public final PhotoListRecyclerView A;
    public final SwipeRefreshLayout B;
    public final FrameLayout C;
    public final OlcToolbar D;
    public final PhotoListAnchorTextView w;
    public final ImageView x;
    public final FrameLayout y;
    public final OlcTabLayout z;

    protected V5(Object obj, View view, int i, PhotoListAnchorTextView photoListAnchorTextView, ImageView imageView, FrameLayout frameLayout, OlcTabLayout olcTabLayout, PhotoListRecyclerView photoListRecyclerView, SwipeRefreshLayout swipeRefreshLayout, FrameLayout frameLayout2, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = photoListAnchorTextView;
        this.x = imageView;
        this.y = frameLayout;
        this.z = olcTabLayout;
        this.A = photoListRecyclerView;
        this.B = swipeRefreshLayout;
        this.C = frameLayout2;
        this.D = olcToolbar;
    }
}
