package p256t7;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class T5 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final PhotoListRecyclerView f52873A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final SwipeRefreshLayout f52874B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final FrameLayout f52875C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final OlcToolbar f52876D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final PhotoListAnchorTextView f52877w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ImageView f52878x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final FrameLayout f52879y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final OlcTabLayout f52880z;

    protected T5(Object obj, View view, int i10, PhotoListAnchorTextView photoListAnchorTextView, ImageView imageView, FrameLayout frameLayout, OlcTabLayout olcTabLayout, PhotoListRecyclerView photoListRecyclerView, SwipeRefreshLayout swipeRefreshLayout, FrameLayout frameLayout2, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f52877w = photoListAnchorTextView;
        this.f52878x = imageView;
        this.f52879y = frameLayout;
        this.f52880z = olcTabLayout;
        this.f52873A = photoListRecyclerView;
        this.f52874B = swipeRefreshLayout;
        this.f52875C = frameLayout2;
        this.f52876D = olcToolbar;
    }
}
