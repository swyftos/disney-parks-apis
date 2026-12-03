package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.b6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPhotoPurchaseHistoryListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1969b6 extends ViewDataBinding {
    public final ConstraintLayout w;
    public final TextView x;
    public final RecyclerView y;
    public final OlcToolbar z;

    protected AbstractC1969b6(Object obj, View view, int i, ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = textView;
        this.y = recyclerView;
        this.z = olcToolbar;
    }
}
