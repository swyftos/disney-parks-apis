package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcLxIndicatorGroup;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentOnlineCheckInGuideBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class B5 extends ViewDataBinding {
    public final ViewPager A;
    public final OlcToolbar B;
    public final Button w;
    public final ConstraintLayout x;
    public final FrameLayout y;
    public final OlcLxIndicatorGroup z;

    protected B5(Object obj, View view, int i, Button button, ConstraintLayout constraintLayout, FrameLayout frameLayout, OlcLxIndicatorGroup olcLxIndicatorGroup, ViewPager viewPager, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = button;
        this.x = constraintLayout;
        this.y = frameLayout;
        this.z = olcLxIndicatorGroup;
        this.A = viewPager;
        this.B = olcToolbar;
    }

    public static B5 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static B5 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (B5) ViewDataBinding.q(layoutInflater, R$layout.fragment_online_check_in_guide, viewGroup, z, obj);
    }
}
