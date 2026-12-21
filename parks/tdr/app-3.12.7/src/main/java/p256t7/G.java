package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.fragment.app.FragmentContainerView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: ActivityGoodsBarcodeScanBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class G extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f52093w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FragmentContainerView f52094x;

    protected G(Object obj, View view, int i10, ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        super(obj, view, i10);
        this.f52093w = constraintLayout;
        this.f52094x = fragmentContainerView;
    }

    public static G D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static G E(LayoutInflater layoutInflater, Object obj) {
        return (G) ViewDataBinding.q(layoutInflater, R$layout.activity_goods_barcode_scan, null, false, obj);
    }
}
