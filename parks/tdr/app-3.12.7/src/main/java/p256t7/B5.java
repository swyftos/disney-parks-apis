package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcTabLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information.OnlineCheckInInformationListView;

/* JADX INFO: compiled from: FragmentOnlineCheckInInformationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class B5 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f51952w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final OnlineCheckInInformationListView f51953x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final OlcTabLayout f51954y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final OlcToolbar f51955z;

    protected B5(Object obj, View view, int i10, ConstraintLayout constraintLayout, OnlineCheckInInformationListView onlineCheckInInformationListView, OlcTabLayout olcTabLayout, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f51952w = constraintLayout;
        this.f51953x = onlineCheckInInformationListView;
        this.f51954y = olcTabLayout;
        this.f51955z = olcToolbar;
    }

    public static B5 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static B5 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (B5) ViewDataBinding.q(layoutInflater, R$layout.fragment_online_check_in_information, viewGroup, z10, obj);
    }
}
