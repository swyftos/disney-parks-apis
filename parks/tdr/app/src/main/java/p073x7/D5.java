package p073x7;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class D5 extends ViewDataBinding {
    public final ConstraintLayout w;
    public final OnlineCheckInInformationListView x;
    public final OlcTabLayout y;
    public final OlcToolbar z;

    protected D5(Object obj, View view, int i, ConstraintLayout constraintLayout, OnlineCheckInInformationListView onlineCheckInInformationListView, OlcTabLayout olcTabLayout, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = onlineCheckInInformationListView;
        this.y = olcTabLayout;
        this.z = olcToolbar;
    }

    public static D5 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static D5 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (D5) ViewDataBinding.q(layoutInflater, R$layout.fragment_online_check_in_information, viewGroup, z, obj);
    }
}
