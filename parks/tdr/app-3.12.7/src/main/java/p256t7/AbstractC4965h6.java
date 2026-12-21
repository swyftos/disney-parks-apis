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

/* JADX INFO: renamed from: t7.h6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessSelectChildSeatBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4965h6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f53472A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ImageView f53473B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final RadioGroup f53474C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f53475D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f53476E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f53477F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final OlcToolbar f53478G;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Group f53479w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f53480x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f53481y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImageView f53482z;

    protected AbstractC4965h6(Object obj, View view, int i10, Group group, TextView textView, TextView textView2, ImageView imageView, TextView textView3, ImageView imageView2, RadioGroup radioGroup, TextView textView4, TextView textView5, TextView textView6, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53479w = group;
        this.f53480x = textView;
        this.f53481y = textView2;
        this.f53482z = imageView;
        this.f53472A = textView3;
        this.f53473B = imageView2;
        this.f53474C = radioGroup;
        this.f53475D = textView4;
        this.f53476E = textView5;
        this.f53477F = textView6;
        this.f53478G = olcToolbar;
    }

    public static AbstractC4965h6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4965h6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4965h6) ViewDataBinding.q(layoutInflater, R$layout.fragment_premier_access_select_child_seat, null, false, obj);
    }
}
