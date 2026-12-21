package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.qr.QRScanAreaView;
import p311xa.N;

/* JADX INFO: renamed from: t7.q6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentRideShotScanBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5046q6 extends AbstractC5037p6 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final ViewDataBinding.i f53959H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final SparseIntArray f53960I;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f53961G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53960I = sparseIntArray;
        sparseIntArray.put(R$id.camera_capture_preview_view, 2);
        sparseIntArray.put(R$id.blur_top, 3);
        sparseIntArray.put(R$id.blur_start, 4);
        sparseIntArray.put(R$id.blur_end, 5);
        sparseIntArray.put(R$id.blur_bottom, 6);
        sparseIntArray.put(R$id.toolbar, 7);
        sparseIntArray.put(R$id.text_message, 8);
        sparseIntArray.put(R$id.area_view, 9);
    }

    public C5046q6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 10, f53959H, f53960I));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53961G;
            this.f53961G = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53917B, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53961G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53961G = 1L;
        }
        y();
    }

    private C5046q6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (QRScanAreaView) objArr[9], (View) objArr[6], (View) objArr[5], (View) objArr[4], (View) objArr[3], (Button) objArr[1], (PreviewView) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[8], (OlcToolbar) objArr[7]);
        this.f53961G = -1L;
        this.f53917B.setTag(null);
        this.f53919D.setTag(null);
        B(view);
        r();
    }
}
