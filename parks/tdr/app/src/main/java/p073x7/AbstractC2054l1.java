package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: renamed from: x7.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomContentFacilityViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2054l1 extends ViewDataBinding {
    public final BoldTimeTextView A;
    public final TextView B;
    public final FacilityIconView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    protected AbstractC2054l1(Object obj, View view, int i, FacilityIconView facilityIconView, TextView textView, TextView textView2, TextView textView3, BoldTimeTextView boldTimeTextView, TextView textView4) {
        super(obj, view, i);
        this.w = facilityIconView;
        this.x = textView;
        this.y = textView2;
        this.z = textView3;
        this.A = boldTimeTextView;
        this.B = textView4;
    }

    public static AbstractC2054l1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2054l1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2054l1) ViewDataBinding.q(layoutInflater, R$layout.custom_content_facility_view, viewGroup, z, obj);
    }
}
