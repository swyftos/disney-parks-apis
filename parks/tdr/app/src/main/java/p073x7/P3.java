package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;

/* JADX INFO: compiled from: CustomUserIdEditLayoutBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class P3 extends ViewDataBinding {
    public final ClearEditTextView w;
    public final TextView x;

    protected P3(Object obj, View view, int i, ClearEditTextView clearEditTextView, TextView textView) {
        super(obj, view, i);
        this.w = clearEditTextView;
        this.x = textView;
    }
}
