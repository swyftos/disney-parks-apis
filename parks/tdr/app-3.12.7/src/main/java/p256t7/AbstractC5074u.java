package p256t7;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFastpassCancelBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5074u extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final OlcToolbar f54132A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f54133w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f54134x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f54135y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RecyclerView f54136z;

    protected AbstractC5074u(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, TextView textView2, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f54133w = constraintLayout;
        this.f54134x = textView;
        this.f54135y = textView2;
        this.f54136z = recyclerView;
        this.f54132A = olcToolbar;
    }
}
