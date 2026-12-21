package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: CustomUseTicketViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class L3 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f52353A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final View f52354w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f52355x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f52356y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f52357z;

    protected L3(Object obj, View view, int i10, View view2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.f52354w = view2;
        this.f52355x = textView;
        this.f52356y = textView2;
        this.f52357z = textView3;
        this.f52353A = textView4;
    }

    public static L3 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static L3 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (L3) ViewDataBinding.q(layoutInflater, R$layout.custom_use_ticket_view, viewGroup, z10, obj);
    }
}
