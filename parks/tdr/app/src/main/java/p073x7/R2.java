package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;

/* JADX INFO: compiled from: CustomReservationProgramsDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class R2 extends ViewDataBinding {
    public final LinearLayout A;
    public final LinearLayout B;
    public final FacilityDetailTopView C;
    public final ImageButton w;
    public final Button x;
    public final Button y;
    public final ScrollView z;

    protected R2(Object obj, View view, int i, ImageButton imageButton, Button button, Button button2, ScrollView scrollView, LinearLayout linearLayout, LinearLayout linearLayout2, FacilityDetailTopView facilityDetailTopView) {
        super(obj, view, i);
        this.w = imageButton;
        this.x = button;
        this.y = button2;
        this.z = scrollView;
        this.A = linearLayout;
        this.B = linearLayout2;
        this.C = facilityDetailTopView;
    }
}
