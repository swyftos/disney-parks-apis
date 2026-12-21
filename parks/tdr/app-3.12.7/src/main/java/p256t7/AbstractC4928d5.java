package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.d5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentEntryRequestTimeSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4928d5 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f53303w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f53304x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RecyclerView f53305y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final OlcToolbar f53306z;

    protected AbstractC4928d5(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53303w = constraintLayout;
        this.f53304x = textView;
        this.f53305y = recyclerView;
        this.f53306z = olcToolbar;
    }

    public static AbstractC4928d5 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4928d5 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4928d5) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_time_select, null, false, obj);
    }
}
