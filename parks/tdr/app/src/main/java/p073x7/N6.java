package p073x7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: ListItemBottomSheetCategorySelectViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class N6 extends ViewDataBinding {
    public final View w;
    public final ImageView x;
    public final ConstraintLayout y;
    public final TextView z;

    protected N6(Object obj, View view, int i, View view2, ImageView imageView, ConstraintLayout constraintLayout, TextView textView) {
        super(obj, view, i);
        this.w = view2;
        this.x = imageView;
        this.y = constraintLayout;
        this.z = textView;
    }
}
