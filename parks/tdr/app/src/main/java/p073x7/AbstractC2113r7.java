package p073x7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: renamed from: x7.r7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemGreetingBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2113r7 extends ViewDataBinding {
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final ConstraintLayout w;
    public final FacilityIconView x;
    public final ImageView y;
    public final TextView z;

    protected AbstractC2113r7(Object obj, View view, int i, ConstraintLayout constraintLayout, FacilityIconView facilityIconView, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = facilityIconView;
        this.y = imageView;
        this.z = textView;
        this.A = textView2;
        this.B = textView3;
        this.C = textView4;
    }
}
