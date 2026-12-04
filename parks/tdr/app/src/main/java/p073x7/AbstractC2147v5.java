package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.v5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentHowToUseOnlineCheckInBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2147v5 extends ViewDataBinding {
    public final LinearLayout w;
    public final TextView x;
    public final OlcToolbar y;

    protected AbstractC2147v5(Object obj, View view, int i, LinearLayout linearLayout, TextView textView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = linearLayout;
        this.x = textView;
        this.y = olcToolbar;
    }

    public static AbstractC2147v5 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2147v5 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2147v5) ViewDataBinding.q(layoutInflater, R$layout.fragment_how_to_use_online_check_in, viewGroup, z, obj);
    }
}
