package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.d6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessPurchaseAgreementBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4929d6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ScrollView f53307A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f53308B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final OlcToolbar f53309C;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f53310w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinearLayout f53311x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CheckBox f53312y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53313z;

    protected AbstractC4929d6(Object obj, View view, int i10, TextView textView, LinearLayout linearLayout, CheckBox checkBox, TextView textView2, ScrollView scrollView, TextView textView3, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53310w = textView;
        this.f53311x = linearLayout;
        this.f53312y = checkBox;
        this.f53313z = textView2;
        this.f53307A = scrollView;
        this.f53308B = textView3;
        this.f53309C = olcToolbar;
    }

    public static AbstractC4929d6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4929d6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4929d6) ViewDataBinding.q(layoutInflater, R$layout.fragment_premier_access_purchase_agreement, null, false, obj);
    }
}
