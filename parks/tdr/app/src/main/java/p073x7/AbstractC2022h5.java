package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.h5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentExperienceShareGroupMemberListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2022h5 extends ViewDataBinding {
    public final TextView A;
    public final OlcToolbar B;
    public final ConstraintLayout w;
    public final AppCompatTextView x;
    public final RecyclerView y;
    public final SwipeRefreshLayout z;

    protected AbstractC2022h5(Object obj, View view, int i, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = appCompatTextView;
        this.y = recyclerView;
        this.z = swipeRefreshLayout;
        this.A = textView;
        this.B = olcToolbar;
    }
}
