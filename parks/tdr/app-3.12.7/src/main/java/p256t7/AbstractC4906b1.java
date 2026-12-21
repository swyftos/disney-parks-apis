package p256t7;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.tabs.TabLayout;
import jp.tokyodisneyresort.portalapp.ui.main.ModeSwitchView;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.MarkerAppearAnimationView;

/* JADX INFO: renamed from: t7.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomAppearAnimationViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4906b1 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ModeSwitchView f53165A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TabLayout f53166B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinearLayout f53167w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final V7 f53168x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final MarkerAppearAnimationView f53169y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImageButton f53170z;

    protected AbstractC4906b1(Object obj, View view, int i10, LinearLayout linearLayout, V7 v10, MarkerAppearAnimationView markerAppearAnimationView, ImageButton imageButton, ModeSwitchView modeSwitchView, TabLayout tabLayout) {
        super(obj, view, i10);
        this.f53167w = linearLayout;
        this.f53168x = v10;
        this.f53169y = markerAppearAnimationView;
        this.f53170z = imageButton;
        this.f53165A = modeSwitchView;
        this.f53166B = tabLayout;
    }
}
