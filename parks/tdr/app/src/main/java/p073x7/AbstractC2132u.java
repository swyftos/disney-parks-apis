package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFastpassCancelBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2132u extends ViewDataBinding {
    public final OlcToolbar A;
    public final ConstraintLayout w;
    public final TextView x;
    public final TextView y;
    public final RecyclerView z;

    protected AbstractC2132u(Object obj, View view, int i, ConstraintLayout constraintLayout, TextView textView, TextView textView2, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = textView;
        this.y = textView2;
        this.z = recyclerView;
        this.A = olcToolbar;
    }
}
