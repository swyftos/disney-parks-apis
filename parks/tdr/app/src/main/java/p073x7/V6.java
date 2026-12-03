package p073x7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: ListItemDataUtilizationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class V6 extends ViewDataBinding {
    public final CardView w;
    public final ImageView x;
    public final TextView y;

    protected V6(Object obj, View view, int i, CardView cardView, ImageView imageView, TextView textView) {
        super(obj, view, i);
        this.w = cardView;
        this.x = imageView;
        this.y = textView;
    }
}
