package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.ui.common.OlcLxIndicatorGroup;

/* JADX INFO: compiled from: CustomTutorialBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class L3 extends ViewDataBinding {
    public final OlcLxIndicatorGroup A;
    public final TextView B;
    public final TextView C;
    public final ViewPager D;
    public final Button w;
    public final TextView x;
    public final TextView y;
    public final ConstraintLayout z;

    protected L3(Object obj, View view, int i, Button button, TextView textView, TextView textView2, ConstraintLayout constraintLayout, OlcLxIndicatorGroup olcLxIndicatorGroup, TextView textView3, TextView textView4, ViewPager viewPager) {
        super(obj, view, i);
        this.w = button;
        this.x = textView;
        this.y = textView2;
        this.z = constraintLayout;
        this.A = olcLxIndicatorGroup;
        this.B = textView3;
        this.C = textView4;
        this.D = viewPager;
    }
}
