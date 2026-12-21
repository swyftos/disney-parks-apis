package p256t7;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.qr.QRScanAreaView;

/* JADX INFO: renamed from: t7.p6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentRideShotScanBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5037p6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final View f53916A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Button f53917B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final PreviewView f53918C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ConstraintLayout f53919D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f53920E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final OlcToolbar f53921F;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final QRScanAreaView f53922w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View f53923x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final View f53924y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final View f53925z;

    protected AbstractC5037p6(Object obj, View view, int i10, QRScanAreaView qRScanAreaView, View view2, View view3, View view4, View view5, Button button, PreviewView previewView, ConstraintLayout constraintLayout, TextView textView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53922w = qRScanAreaView;
        this.f53923x = view2;
        this.f53924y = view3;
        this.f53925z = view4;
        this.f53916A = view5;
        this.f53917B = button;
        this.f53918C = previewView;
        this.f53919D = constraintLayout;
        this.f53920E = textView;
        this.f53921F = olcToolbar;
    }
}
