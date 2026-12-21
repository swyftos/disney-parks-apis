package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentContentConflictBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class F4 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final AbstractC5125z6 f52083w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f52084x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final OlcToolbar f52085y;

    protected F4(Object obj, View view, int i10, AbstractC5125z6 abstractC5125z6, TextView textView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f52083w = abstractC5125z6;
        this.f52084x = textView;
        this.f52085y = olcToolbar;
    }

    public static F4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static F4 E(LayoutInflater layoutInflater, Object obj) {
        return (F4) ViewDataBinding.q(layoutInflater, R$layout.fragment_content_conflict, null, false, obj);
    }
}
