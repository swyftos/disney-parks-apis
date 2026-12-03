package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.fragment.app.FragmentContainerView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: ActivityGoodsBarcodeScanBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class G extends ViewDataBinding {
    public final ConstraintLayout w;
    public final FragmentContainerView x;

    protected G(Object obj, View view, int i, ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = fragmentContainerView;
    }

    public static G D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static G E(LayoutInflater layoutInflater, Object obj) {
        return (G) ViewDataBinding.q(layoutInflater, R$layout.activity_goods_barcode_scan, (ViewGroup) null, false, obj);
    }
}
