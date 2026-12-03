package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;

/* JADX INFO: compiled from: CustomReservationShowRestaurantDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class X2 extends ViewDataBinding {
    public final ScrollView A;
    public final LinearLayout B;
    public final LinearLayout C;
    public final FacilityDetailTopView D;
    public final ImageButton w;
    public final Button x;
    public final Button y;
    public final Button z;

    protected X2(Object obj, View view, int i, ImageButton imageButton, Button button, Button button2, Button button3, ScrollView scrollView, LinearLayout linearLayout, LinearLayout linearLayout2, FacilityDetailTopView facilityDetailTopView) {
        super(obj, view, i);
        this.w = imageButton;
        this.x = button;
        this.y = button2;
        this.z = button3;
        this.A = scrollView;
        this.B = linearLayout;
        this.C = linearLayout2;
        this.D = facilityDetailTopView;
    }
}
