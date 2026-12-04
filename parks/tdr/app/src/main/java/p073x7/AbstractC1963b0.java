package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityNicknameChangeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1963b0 extends ViewDataBinding {
    public final OlcToolbar A;
    public final TextView B;
    public final TextView w;
    public final ConstraintLayout x;
    public final ClearEditTextView y;
    public final Button z;

    protected AbstractC1963b0(Object obj, View view, int i, TextView textView, ConstraintLayout constraintLayout, ClearEditTextView clearEditTextView, Button button, OlcToolbar olcToolbar, TextView textView2) {
        super(obj, view, i);
        this.w = textView;
        this.x = constraintLayout;
        this.y = clearEditTextView;
        this.z = button;
        this.A = olcToolbar;
        this.B = textView2;
    }
}
