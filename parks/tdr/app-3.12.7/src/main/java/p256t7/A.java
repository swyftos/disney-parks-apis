package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityFilterBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class A extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f51898w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RecyclerView f51899x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Button f51900y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final OlcToolbar f51901z;

    protected A(Object obj, View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, Button button, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f51898w = constraintLayout;
        this.f51899x = recyclerView;
        this.f51900y = button;
        this.f51901z = olcToolbar;
    }

    public static A D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static A E(LayoutInflater layoutInflater, Object obj) {
        return (A) ViewDataBinding.q(layoutInflater, R$layout.activity_filter, null, false, obj);
    }
}
