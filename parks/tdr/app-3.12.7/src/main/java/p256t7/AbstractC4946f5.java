package p256t7;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.f5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentExperienceShareGroupMemberListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4946f5 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f53390A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final OlcToolbar f53391B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f53392w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final AppCompatTextView f53393x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RecyclerView f53394y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final SwipeRefreshLayout f53395z;

    protected AbstractC4946f5(Object obj, View view, int i10, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53392w = constraintLayout;
        this.f53393x = appCompatTextView;
        this.f53394y = recyclerView;
        this.f53395z = swipeRefreshLayout;
        this.f53390A = textView;
        this.f53391B = olcToolbar;
    }
}
