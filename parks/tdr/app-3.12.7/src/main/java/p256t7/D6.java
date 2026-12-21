package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;

/* JADX INFO: compiled from: LayoutGuideTimeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class D6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f52024A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f52025w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final OperationTimeLayoutView f52026x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f52027y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f52028z;

    protected D6(Object obj, View view, int i10, TextView textView, OperationTimeLayoutView operationTimeLayoutView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.f52025w = textView;
        this.f52026x = operationTimeLayoutView;
        this.f52027y = textView2;
        this.f52028z = textView3;
        this.f52024A = textView4;
    }

    public static D6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static D6 E(LayoutInflater layoutInflater, Object obj) {
        return (D6) ViewDataBinding.q(layoutInflater, R$layout.layout_guide_time, null, false, obj);
    }
}
