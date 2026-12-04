package p073x7;

import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentConvenienceStorePrepaidBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class L4 extends ViewDataBinding {
    public final TextView w;
    public final RadioGroup x;
    public final OlcToolbar y;

    protected L4(Object obj, View view, int i, TextView textView, RadioGroup radioGroup, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = textView;
        this.x = radioGroup;
        this.y = olcToolbar;
    }
}
