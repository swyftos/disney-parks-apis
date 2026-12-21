package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: CustomFastpassTicketViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class L1 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f52340A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f52341w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f52342x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f52343y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f52344z;

    protected L1(Object obj, View view, int i10, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.f52341w = textView;
        this.f52342x = textView2;
        this.f52343y = textView3;
        this.f52344z = textView4;
        this.f52340A = textView5;
    }

    public static L1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static L1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (L1) ViewDataBinding.q(layoutInflater, R$layout.custom_fastpass_ticket_view, viewGroup, z10, obj);
    }
}
