package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.j6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessSelectDurationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4983j6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final View f53549A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final OlcToolbar f53550B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FacilityIconView f53551w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f53552x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f53553y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RecyclerView f53554z;

    protected AbstractC4983j6(Object obj, View view, int i10, FacilityIconView facilityIconView, TextView textView, TextView textView2, RecyclerView recyclerView, View view2, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53551w = facilityIconView;
        this.f53552x = textView;
        this.f53553y = textView2;
        this.f53554z = recyclerView;
        this.f53549A = view2;
        this.f53550B = olcToolbar;
    }

    public static AbstractC4983j6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4983j6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4983j6) ViewDataBinding.q(layoutInflater, R$layout.fragment_premier_access_select_duration, null, false, obj);
    }
}
