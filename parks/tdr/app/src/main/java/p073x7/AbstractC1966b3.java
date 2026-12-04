package p073x7;

import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: renamed from: x7.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomSelectAreaBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1966b3 extends ViewDataBinding {
    public final RadioButton A;
    public final TextView B;
    public final TextView w;
    public final ConstraintLayout x;
    public final ImageView y;
    public final TextView z;

    protected AbstractC1966b3(Object obj, View view, int i, TextView textView, ConstraintLayout constraintLayout, ImageView imageView, TextView textView2, RadioButton radioButton, TextView textView3) {
        super(obj, view, i);
        this.w = textView;
        this.x = constraintLayout;
        this.y = imageView;
        this.z = textView2;
        this.A = radioButton;
        this.B = textView3;
    }
}
