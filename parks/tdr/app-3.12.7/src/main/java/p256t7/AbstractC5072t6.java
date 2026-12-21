package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.t6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentStandbyPassTicketConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5072t6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f54120A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final OlcToolbar f54121B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f54122C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final View f54123D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final LinearLayout f54124E;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f54125w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Group f54126x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final View f54127y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final LinearLayout f54128z;

    protected AbstractC5072t6(Object obj, View view, int i10, TextView textView, Group group, View view2, LinearLayout linearLayout, TextView textView2, OlcToolbar olcToolbar, TextView textView3, View view3, LinearLayout linearLayout2) {
        super(obj, view, i10);
        this.f54125w = textView;
        this.f54126x = group;
        this.f54127y = view2;
        this.f54128z = linearLayout;
        this.f54120A = textView2;
        this.f54121B = olcToolbar;
        this.f54122C = textView3;
        this.f54123D = view3;
        this.f54124E = linearLayout2;
    }

    public static AbstractC5072t6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC5072t6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC5072t6) ViewDataBinding.q(layoutInflater, R$layout.fragment_standby_pass_ticket_confirm, null, false, obj);
    }
}
