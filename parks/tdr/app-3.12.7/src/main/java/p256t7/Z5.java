package p256t7;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentPhotoPurchaseHistoryListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class Z5 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f53115w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f53116x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RecyclerView f53117y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final OlcToolbar f53118z;

    protected Z5(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53115w = constraintLayout;
        this.f53116x = textView;
        this.f53117y = recyclerView;
        this.f53118z = olcToolbar;
    }
}
