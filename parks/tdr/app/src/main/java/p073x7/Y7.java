package p073x7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: ViewPhotoCardBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class Y7 extends ViewDataBinding {
    public final ImageView w;
    public final TextView x;

    protected Y7(Object obj, View view, int i, ImageView imageView, TextView textView) {
        super(obj, view, i);
        this.w = imageView;
        this.x = textView;
    }
}
