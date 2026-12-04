package p073x7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: renamed from: x7.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomSpotlightItemBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2109r3 extends ViewDataBinding {
    public final CardView w;
    public final ConstraintLayout x;
    public final TextView y;
    public final ImageView z;

    protected AbstractC2109r3(Object obj, View view, int i, CardView cardView, ConstraintLayout constraintLayout, TextView textView, ImageView imageView) {
        super(obj, view, i);
        this.w = cardView;
        this.x = constraintLayout;
        this.y = textView;
        this.z = imageView;
    }
}
