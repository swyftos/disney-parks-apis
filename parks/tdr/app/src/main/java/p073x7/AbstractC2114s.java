package p073x7;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFastPassInfoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2114s extends ViewDataBinding {
    public final OlcToolbar A;
    public final ConstraintLayout w;
    public final ViewPager x;
    public final H6 y;
    public final ConstraintLayout z;

    protected AbstractC2114s(Object obj, View view, int i, ConstraintLayout constraintLayout, ViewPager viewPager, H6 h9, ConstraintLayout constraintLayout2, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = viewPager;
        this.y = h9;
        this.z = constraintLayout2;
        this.A = olcToolbar;
    }
}
