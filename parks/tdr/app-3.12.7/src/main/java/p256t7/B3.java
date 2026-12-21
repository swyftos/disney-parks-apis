package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: CustomTicketPagerBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class B3 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageView f51944w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f51945x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f51946y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f51947z;

    protected B3(Object obj, View view, int i10, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.f51944w = imageView;
        this.f51945x = textView;
        this.f51946y = textView2;
        this.f51947z = textView3;
    }

    public static B3 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static B3 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (B3) ViewDataBinding.q(layoutInflater, R$layout.custom_ticket_pager, viewGroup, z10, obj);
    }
}
