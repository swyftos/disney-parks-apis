package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: ListItemOnlineCheckInInformationNoticeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class B7 extends ViewDataBinding {
    public final ConstraintLayout w;
    public final View x;
    public final TextView y;
    public final TextView z;

    protected B7(Object obj, View view, int i, ConstraintLayout constraintLayout, View view2, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = view2;
        this.y = textView;
        this.z = textView2;
    }
}
