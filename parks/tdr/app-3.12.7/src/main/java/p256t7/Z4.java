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

/* JADX INFO: compiled from: FragmentEntryRequestTicketConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class Z4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f53106A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final OlcToolbar f53107B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f53108C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final View f53109D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final LinearLayout f53110E;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f53111w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Group f53112x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final View f53113y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final LinearLayout f53114z;

    protected Z4(Object obj, View view, int i10, TextView textView, Group group, View view2, LinearLayout linearLayout, TextView textView2, OlcToolbar olcToolbar, TextView textView3, View view3, LinearLayout linearLayout2) {
        super(obj, view, i10);
        this.f53111w = textView;
        this.f53112x = group;
        this.f53113y = view2;
        this.f53114z = linearLayout;
        this.f53106A = textView2;
        this.f53107B = olcToolbar;
        this.f53108C = textView3;
        this.f53109D = view3;
        this.f53110E = linearLayout2;
    }

    public static Z4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static Z4 E(LayoutInflater layoutInflater, Object obj) {
        return (Z4) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_ticket_confirm, null, false, obj);
    }
}
