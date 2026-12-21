package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentHowToUseOnlineCheckInBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5071t5 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinearLayout f54117w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f54118x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final OlcToolbar f54119y;

    protected AbstractC5071t5(Object obj, View view, int i10, LinearLayout linearLayout, TextView textView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f54117w = linearLayout;
        this.f54118x = textView;
        this.f54119y = olcToolbar;
    }

    public static AbstractC5071t5 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5071t5 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5071t5) ViewDataBinding.q(layoutInflater, R$layout.fragment_how_to_use_online_check_in, viewGroup, z10, obj);
    }
}
