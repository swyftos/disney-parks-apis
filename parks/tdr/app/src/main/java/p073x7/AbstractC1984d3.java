package p073x7;

import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: renamed from: x7.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomSelectDurationTimeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1984d3 extends ViewDataBinding {
    public final RadioButton A;
    public final TextView B;
    public final TextView C;
    public final View w;
    public final ConstraintLayout x;
    public final ImageView y;
    public final Guideline z;

    protected AbstractC1984d3(Object obj, View view, int i, View view2, ConstraintLayout constraintLayout, ImageView imageView, Guideline guideline, RadioButton radioButton, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.w = view2;
        this.x = constraintLayout;
        this.y = imageView;
        this.z = guideline;
        this.A = radioButton;
        this.B = textView;
        this.C = textView2;
    }
}
