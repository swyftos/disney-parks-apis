package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.f6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessPurchaseAgreementBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2005f6 extends ViewDataBinding {
    public final ScrollView A;
    public final TextView B;
    public final OlcToolbar C;
    public final TextView w;
    public final LinearLayout x;
    public final CheckBox y;
    public final TextView z;

    protected AbstractC2005f6(Object obj, View view, int i, TextView textView, LinearLayout linearLayout, CheckBox checkBox, TextView textView2, ScrollView scrollView, TextView textView3, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = textView;
        this.x = linearLayout;
        this.y = checkBox;
        this.z = textView2;
        this.A = scrollView;
        this.B = textView3;
        this.C = olcToolbar;
    }

    public static AbstractC2005f6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2005f6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2005f6) ViewDataBinding.q(layoutInflater, R$layout.fragment_premier_access_purchase_agreement, (ViewGroup) null, false, obj);
    }
}
