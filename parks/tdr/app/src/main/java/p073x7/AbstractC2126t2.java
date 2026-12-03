package p073x7;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListAnchorTextView;
import jp.tokyodisneyresort.portalapp.ui.photo.list.detail.PhotoDetailViewPager;

/* JADX INFO: renamed from: x7.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPhotoDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2126t2 extends ViewDataBinding {
    public final PhotoListAnchorTextView w;
    public final View x;
    public final OlcToolbar y;
    public final PhotoDetailViewPager z;

    protected AbstractC2126t2(Object obj, View view, int i, PhotoListAnchorTextView photoListAnchorTextView, View view2, OlcToolbar olcToolbar, PhotoDetailViewPager photoDetailViewPager) {
        super(obj, view, i);
        this.w = photoListAnchorTextView;
        this.x = view2;
        this.y = olcToolbar;
        this.z = photoDetailViewPager;
    }
}
