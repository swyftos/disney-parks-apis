package p073x7;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.tabs.TabLayout;
import jp.tokyodisneyresort.portalapp.ui.main.ModeSwitchView;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.MarkerAppearAnimationView;

/* JADX INFO: renamed from: x7.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomAppearAnimationViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1982d1 extends ViewDataBinding {
    public final ModeSwitchView A;
    public final TabLayout B;
    public final LinearLayout w;
    public final X7 x;
    public final MarkerAppearAnimationView y;
    public final ImageButton z;

    protected AbstractC1982d1(Object obj, View view, int i, LinearLayout linearLayout, X7 x8, MarkerAppearAnimationView markerAppearAnimationView, ImageButton imageButton, ModeSwitchView modeSwitchView, TabLayout tabLayout) {
        super(obj, view, i);
        this.w = linearLayout;
        this.x = x8;
        this.y = markerAppearAnimationView;
        this.z = imageButton;
        this.A = modeSwitchView;
        this.B = tabLayout;
    }
}
