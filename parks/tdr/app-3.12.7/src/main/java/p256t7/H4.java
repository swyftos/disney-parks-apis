package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentContentTimeSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class H4 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f52159w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final OlcToolbar f52160x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RecyclerView f52161y;

    protected H4(Object obj, View view, int i10, TextView textView, OlcToolbar olcToolbar, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.f52159w = textView;
        this.f52160x = olcToolbar;
        this.f52161y = recyclerView;
    }

    public static H4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static H4 E(LayoutInflater layoutInflater, Object obj) {
        return (H4) ViewDataBinding.q(layoutInflater, R$layout.fragment_content_time_select, null, false, obj);
    }
}
