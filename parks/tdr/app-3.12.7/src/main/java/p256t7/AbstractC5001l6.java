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

/* JADX INFO: renamed from: t7.l6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessTicketConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5001l6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f53707A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f53708B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final OlcToolbar f53709C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final View f53710D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final LinearLayout f53711E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f53712F;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Group f53713w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View f53714x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final LinearLayout f53715y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53716z;

    protected AbstractC5001l6(Object obj, View view, int i10, Group group, View view2, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, OlcToolbar olcToolbar, View view3, LinearLayout linearLayout2, TextView textView4) {
        super(obj, view, i10);
        this.f53713w = group;
        this.f53714x = view2;
        this.f53715y = linearLayout;
        this.f53716z = textView;
        this.f53707A = textView2;
        this.f53708B = textView3;
        this.f53709C = olcToolbar;
        this.f53710D = view3;
        this.f53711E = linearLayout2;
        this.f53712F = textView4;
    }

    public static AbstractC5001l6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC5001l6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC5001l6) ViewDataBinding.q(layoutInflater, R$layout.fragment_premier_access_ticket_confirm, null, false, obj);
    }
}
