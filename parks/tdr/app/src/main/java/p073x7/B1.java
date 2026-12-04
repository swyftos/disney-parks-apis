package p073x7;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.CircleScaleImageView;

/* JADX INFO: compiled from: CustomFacilityDetailTopBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class B1 extends ViewDataBinding {
    public final TextView A;
    public final CircleScaleImageView B;
    public final CircleScaleImageView w;
    public final FrameLayout x;
    public final TextView y;
    public final TextView z;

    protected B1(Object obj, View view, int i, CircleScaleImageView circleScaleImageView, FrameLayout frameLayout, TextView textView, TextView textView2, TextView textView3, CircleScaleImageView circleScaleImageView2) {
        super(obj, view, i);
        this.w = circleScaleImageView;
        this.x = frameLayout;
        this.y = textView;
        this.z = textView2;
        this.A = textView3;
        this.B = circleScaleImageView2;
    }
}
