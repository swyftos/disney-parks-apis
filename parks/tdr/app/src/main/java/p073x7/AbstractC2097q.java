package p073x7;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityEntryRequestInfoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2097q extends ViewDataBinding {
    public final OlcToolbar A;
    public final ConstraintLayout w;
    public final H6 x;
    public final ConstraintLayout y;
    public final ViewPager z;

    protected AbstractC2097q(Object obj, View view, int i, ConstraintLayout constraintLayout, H6 h9, ConstraintLayout constraintLayout2, ViewPager viewPager, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = h9;
        this.y = constraintLayout2;
        this.z = viewPager;
        this.A = olcToolbar;
    }
}
