package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.qr.QRScanAreaView;

/* JADX INFO: renamed from: x7.r6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentRideShotScanBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2112r6 extends ViewDataBinding {
    public final View A;
    public final Button B;
    public final PreviewView C;
    public final ConstraintLayout D;
    public final TextView E;
    public final OlcToolbar F;
    public final QRScanAreaView w;
    public final View x;
    public final View y;
    public final View z;

    protected AbstractC2112r6(Object obj, View view, int i, QRScanAreaView qRScanAreaView, View view2, View view3, View view4, View view5, Button button, PreviewView previewView, ConstraintLayout constraintLayout, TextView textView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = qRScanAreaView;
        this.x = view2;
        this.y = view3;
        this.z = view4;
        this.A = view5;
        this.B = button;
        this.C = previewView;
        this.D = constraintLayout;
        this.E = textView;
        this.F = olcToolbar;
    }
}
