package p256t7;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListAnchorTextView;
import jp.tokyodisneyresort.portalapp.ui.photo.list.detail.PhotoDetailViewPager;

/* JADX INFO: renamed from: t7.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPhotoDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5050r2 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final PhotoListAnchorTextView f53975w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View f53976x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final OlcToolbar f53977y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final PhotoDetailViewPager f53978z;

    protected AbstractC5050r2(Object obj, View view, int i10, PhotoListAnchorTextView photoListAnchorTextView, View view2, OlcToolbar olcToolbar, PhotoDetailViewPager photoDetailViewPager) {
        super(obj, view, i10);
        this.f53975w = photoListAnchorTextView;
        this.f53976x = view2;
        this.f53977y = olcToolbar;
        this.f53978z = photoDetailViewPager;
    }
}
