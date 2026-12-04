package p073x7;

import android.view.View;
import android.widget.ImageButton;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.main.map.MainMapView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;

/* JADX INFO: compiled from: FragmentPhotoMapBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class X5 extends ViewDataBinding {
    public final ImageButton w;
    public final MainMapView x;
    public final FacilityCardListViewPager y;

    protected X5(Object obj, View view, int i, ImageButton imageButton, MainMapView mainMapView, FacilityCardListViewPager facilityCardListViewPager) {
        super(obj, view, i);
        this.w = imageButton;
        this.x = mainMapView;
        this.y = facilityCardListViewPager;
    }
}
