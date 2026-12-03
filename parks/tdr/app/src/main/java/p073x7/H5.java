package p073x7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentOnlinePhotoCdLabelBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class H5 extends ViewDataBinding {
    public final ImageView w;
    public final TextView x;
    public final OlcToolbar y;

    protected H5(Object obj, View view, int i, ImageView imageView, TextView textView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = imageView;
        this.x = textView;
        this.y = olcToolbar;
    }
}
