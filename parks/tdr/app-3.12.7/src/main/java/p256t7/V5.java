package p256t7;

import android.view.View;
import android.widget.ImageButton;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.main.map.MainMapView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;

/* JADX INFO: compiled from: FragmentPhotoMapBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class V5 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageButton f52950w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final MainMapView f52951x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final FacilityCardListViewPager f52952y;

    protected V5(Object obj, View view, int i10, ImageButton imageButton, MainMapView mainMapView, FacilityCardListViewPager facilityCardListViewPager) {
        super(obj, view, i10);
        this.f52950w = imageButton;
        this.f52951x = mainMapView;
        this.f52952y = facilityCardListViewPager;
    }
}
