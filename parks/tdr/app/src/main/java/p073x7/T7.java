package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: ListItemSnapphotoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class T7 extends ViewDataBinding {
    public final TextView A;
    public final ConstraintLayout w;
    public final FacilityIconView x;
    public final TextView y;
    public final TextView z;

    protected T7(Object obj, View view, int i, ConstraintLayout constraintLayout, FacilityIconView facilityIconView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = facilityIconView;
        this.y = textView;
        this.z = textView2;
        this.A = textView3;
    }
}
