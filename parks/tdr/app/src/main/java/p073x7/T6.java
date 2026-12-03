package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: ListItemCardSnapphotoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class T6 extends ViewDataBinding {
    public final TextView A;
    public final CardView w;
    public final FacilityIconView x;
    public final TextView y;
    public final TextView z;

    protected T6(Object obj, View view, int i, CardView cardView, FacilityIconView facilityIconView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.w = cardView;
        this.x = facilityIconView;
        this.y = textView;
        this.z = textView2;
        this.A = textView3;
    }
}
