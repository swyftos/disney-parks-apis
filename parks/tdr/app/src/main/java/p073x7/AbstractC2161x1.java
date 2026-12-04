package p073x7;

import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.flexbox.FlexboxLayout;

/* JADX INFO: renamed from: x7.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomEntryRequestTimeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2161x1 extends ViewDataBinding {
    public final RadioButton A;
    public final FlexboxLayout B;
    public final TextView C;
    public final TextView w;
    public final ConstraintLayout x;
    public final TextView y;
    public final ImageView z;

    protected AbstractC2161x1(Object obj, View view, int i, TextView textView, ConstraintLayout constraintLayout, TextView textView2, ImageView imageView, RadioButton radioButton, FlexboxLayout flexboxLayout, TextView textView3) {
        super(obj, view, i);
        this.w = textView;
        this.x = constraintLayout;
        this.y = textView2;
        this.z = imageView;
        this.A = radioButton;
        this.B = flexboxLayout;
        this.C = textView3;
    }
}
