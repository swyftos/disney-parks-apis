package p256t7;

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

/* JADX INFO: renamed from: t7.z5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentOnlineCheckInGuideBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5124z5 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ViewPager f54427A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final OlcToolbar f54428B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Button f54429w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ConstraintLayout f54430x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final FrameLayout f54431y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final OlcLxIndicatorGroup f54432z;

    protected AbstractC5124z5(Object obj, View view, int i10, Button button, ConstraintLayout constraintLayout, FrameLayout frameLayout, OlcLxIndicatorGroup olcLxIndicatorGroup, ViewPager viewPager, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f54429w = button;
        this.f54430x = constraintLayout;
        this.f54431y = frameLayout;
        this.f54432z = olcLxIndicatorGroup;
        this.f54427A = viewPager;
        this.f54428B = olcToolbar;
    }

    public static AbstractC5124z5 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5124z5 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5124z5) ViewDataBinding.q(layoutInflater, R$layout.fragment_online_check_in_guide, viewGroup, z10, obj);
    }
}
