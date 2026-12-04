package p073x7;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: CustomUserPasswordEditLayoutBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class R3 extends ViewDataBinding {
    public final ConstraintLayout w;
    public final EditText x;
    public final TextView y;
    public final TextView z;

    protected R3(Object obj, View view, int i, ConstraintLayout constraintLayout, EditText editText, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = editText;
        this.y = textView;
        this.z = textView2;
    }
}
