package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;

/* JADX INFO: renamed from: x7.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomServiceDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2002f3 extends ViewDataBinding {
    public final ScrollView A;
    public final LinearLayout B;
    public final LinearLayout C;
    public final LinearLayout D;
    public final TextView E;
    public final LinearLayout F;
    public final TextView G;
    public final TextView H;
    public final FacilityDetailTopView I;
    public final LinearLayout w;
    public final ImageButton x;
    public final Button y;
    public final Button z;

    protected AbstractC2002f3(Object obj, View view, int i, LinearLayout linearLayout, ImageButton imageButton, Button button, Button button2, ScrollView scrollView, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView, LinearLayout linearLayout5, TextView textView2, TextView textView3, FacilityDetailTopView facilityDetailTopView) {
        super(obj, view, i);
        this.w = linearLayout;
        this.x = imageButton;
        this.y = button;
        this.z = button2;
        this.A = scrollView;
        this.B = linearLayout2;
        this.C = linearLayout3;
        this.D = linearLayout4;
        this.E = textView;
        this.F = linearLayout5;
        this.G = textView2;
        this.H = textView3;
        this.I = facilityDetailTopView;
    }
}
