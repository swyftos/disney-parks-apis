package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentBarcodeScanBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class D4 extends ViewDataBinding {
    public final PreviewView w;
    public final ConstraintLayout x;
    public final TextView y;
    public final OlcToolbar z;

    protected D4(Object obj, View view, int i, PreviewView previewView, ConstraintLayout constraintLayout, TextView textView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = previewView;
        this.x = constraintLayout;
        this.y = textView;
        this.z = olcToolbar;
    }

    public static D4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static D4 E(LayoutInflater layoutInflater, Object obj) {
        return (D4) ViewDataBinding.q(layoutInflater, R$layout.fragment_barcode_scan, (ViewGroup) null, false, obj);
    }
}
