package p256t7;

import android.view.View;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.qr.QRScanAreaView;

/* JADX INFO: compiled from: ActivityFunderfulQrScanBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class C extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final OlcToolbar f51960A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final PreviewView f51961w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ConstraintLayout f51962x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f51963y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final QRScanAreaView f51964z;

    protected C(Object obj, View view, int i10, PreviewView previewView, ConstraintLayout constraintLayout, TextView textView, QRScanAreaView qRScanAreaView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f51961w = previewView;
        this.f51962x = constraintLayout;
        this.f51963y = textView;
        this.f51964z = qRScanAreaView;
        this.f51960A = olcToolbar;
    }
}
