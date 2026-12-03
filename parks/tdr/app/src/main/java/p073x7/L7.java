package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: ListItemPhotoListHeaderBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class L7 extends ViewDataBinding {
    protected String A;
    protected String B;
    protected Boolean C;
    protected Boolean D;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final View z;

    protected L7(Object obj, View view, int i, TextView textView, TextView textView2, TextView textView3, View view2) {
        super(obj, view, i);
        this.w = textView;
        this.x = textView2;
        this.y = textView3;
        this.z = view2;
    }

    public abstract void D(Boolean bool);

    public abstract void E(String str);

    public abstract void F(Boolean bool);

    public abstract void G(String str);
}
