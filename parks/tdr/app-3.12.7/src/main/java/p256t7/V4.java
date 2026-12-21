package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentEntryRequestPreConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class V4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ImageView f52939A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final RadioGroup f52940B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f52941C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f52942D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f52943E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f52944F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final OlcToolbar f52945G;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Group f52946w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f52947x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageView f52948y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f52949z;

    protected V4(Object obj, View view, int i10, Group group, TextView textView, ImageView imageView, TextView textView2, ImageView imageView2, RadioGroup radioGroup, TextView textView3, TextView textView4, TextView textView5, TextView textView6, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f52946w = group;
        this.f52947x = textView;
        this.f52948y = imageView;
        this.f52949z = textView2;
        this.f52939A = imageView2;
        this.f52940B = radioGroup;
        this.f52941C = textView3;
        this.f52942D = textView4;
        this.f52943E = textView5;
        this.f52944F = textView6;
        this.f52945G = olcToolbar;
    }

    public static V4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static V4 E(LayoutInflater layoutInflater, Object obj) {
        return (V4) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_pre_confirm, null, false, obj);
    }
}
