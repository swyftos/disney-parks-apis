package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.qr.QRScanAreaView;

/* JADX INFO: compiled from: ActivityFunderfulQrScanBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class C extends ViewDataBinding {
    public final OlcToolbar A;
    public final PreviewView w;
    public final ConstraintLayout x;
    public final TextView y;
    public final QRScanAreaView z;

    protected C(Object obj, View view, int i, PreviewView previewView, ConstraintLayout constraintLayout, TextView textView, QRScanAreaView qRScanAreaView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = previewView;
        this.x = constraintLayout;
        this.y = textView;
        this.z = qRScanAreaView;
        this.A = olcToolbar;
    }
}
