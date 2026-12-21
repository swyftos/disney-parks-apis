package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;

/* JADX INFO: renamed from: t7.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityDetailMapBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5003m extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FacilityCardListViewPager f53720w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinearLayout f53721x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final DetailMapView f53722y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final OlcToolbar f53723z;

    protected AbstractC5003m(Object obj, View view, int i10, FacilityCardListViewPager facilityCardListViewPager, LinearLayout linearLayout, DetailMapView detailMapView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53720w = facilityCardListViewPager;
        this.f53721x = linearLayout;
        this.f53722y = detailMapView;
        this.f53723z = olcToolbar;
    }

    public static AbstractC5003m D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC5003m E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC5003m) ViewDataBinding.q(layoutInflater, R$layout.activity_detail_map, null, false, obj);
    }
}
