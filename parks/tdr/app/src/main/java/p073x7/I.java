package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityJoinGroupIdBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class I extends ViewDataBinding {
    public final OlcToolbar A;
    public final ConstraintLayout w;
    public final ClearEditTextView x;
    public final TextView y;
    public final Button z;

    protected I(Object obj, View view, int i, ConstraintLayout constraintLayout, ClearEditTextView clearEditTextView, TextView textView, Button button, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = clearEditTextView;
        this.y = textView;
        this.z = button;
        this.A = olcToolbar;
    }
}
