package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: renamed from: t7.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomContentFacilityViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4978j1 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final BoldTimeTextView f53526A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f53527B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FacilityIconView f53528w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f53529x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f53530y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53531z;

    protected AbstractC4978j1(Object obj, View view, int i10, FacilityIconView facilityIconView, TextView textView, TextView textView2, TextView textView3, BoldTimeTextView boldTimeTextView, TextView textView4) {
        super(obj, view, i10);
        this.f53528w = facilityIconView;
        this.f53529x = textView;
        this.f53530y = textView2;
        this.f53531z = textView3;
        this.f53526A = boldTimeTextView;
        this.f53527B = textView4;
    }

    public static AbstractC4978j1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC4978j1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC4978j1) ViewDataBinding.q(layoutInflater, R$layout.custom_content_facility_view, viewGroup, z10, obj);
    }
}
