package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentBarcodeScanBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class B4 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final PreviewView f51948w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ConstraintLayout f51949x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f51950y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final OlcToolbar f51951z;

    protected B4(Object obj, View view, int i10, PreviewView previewView, ConstraintLayout constraintLayout, TextView textView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f51948w = previewView;
        this.f51949x = constraintLayout;
        this.f51950y = textView;
        this.f51951z = olcToolbar;
    }

    public static B4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static B4 E(LayoutInflater layoutInflater, Object obj) {
        return (B4) ViewDataBinding.q(layoutInflater, R$layout.fragment_barcode_scan, null, false, obj);
    }
}
