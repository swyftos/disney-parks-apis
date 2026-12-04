package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;

/* JADX INFO: renamed from: x7.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityDetailMapBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2061m extends ViewDataBinding {
    public final FacilityCardListViewPager w;
    public final LinearLayout x;
    public final DetailMapView y;
    public final OlcToolbar z;

    protected AbstractC2061m(Object obj, View view, int i, FacilityCardListViewPager facilityCardListViewPager, LinearLayout linearLayout, DetailMapView detailMapView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = facilityCardListViewPager;
        this.x = linearLayout;
        this.y = detailMapView;
        this.z = olcToolbar;
    }

    public static AbstractC2061m D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2061m E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2061m) ViewDataBinding.q(layoutInflater, R$layout.activity_detail_map, (ViewGroup) null, false, obj);
    }
}
