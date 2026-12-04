package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;

/* JADX INFO: compiled from: LayoutGuideTimeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class F6 extends ViewDataBinding {
    public final TextView A;
    public final TextView w;
    public final OperationTimeLayoutView x;
    public final TextView y;
    public final TextView z;

    protected F6(Object obj, View view, int i, TextView textView, OperationTimeLayoutView operationTimeLayoutView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.w = textView;
        this.x = operationTimeLayoutView;
        this.y = textView2;
        this.z = textView3;
        this.A = textView4;
    }

    public static F6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static F6 E(LayoutInflater layoutInflater, Object obj) {
        return (F6) ViewDataBinding.q(layoutInflater, R$layout.layout_guide_time, (ViewGroup) null, false, obj);
    }
}
