package p073x7;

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
import ya.M;

/* JADX INFO: renamed from: x7.s6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentRideShotScanBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2121s6 extends AbstractC2112r6 {
    private static final ViewDataBinding.i H = null;
    private static final SparseIntArray I;
    private long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R$id.camera_capture_preview_view, 2);
        sparseIntArray.put(R$id.blur_top, 3);
        sparseIntArray.put(R$id.blur_start, 4);
        sparseIntArray.put(R$id.blur_end, 5);
        sparseIntArray.put(R$id.blur_bottom, 6);
        sparseIntArray.put(R$id.toolbar, 7);
        sparseIntArray.put(R$id.text_message, 8);
        sparseIntArray.put(R$id.area_view, 9);
    }

    public C2121s6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 10, H, I));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.G;
            this.G = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.B, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.G = 1L;
        }
        y();
    }

    private C2121s6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (QRScanAreaView) objArr[9], (View) objArr[6], (View) objArr[5], (View) objArr[4], (View) objArr[3], (Button) objArr[1], (PreviewView) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[8], (OlcToolbar) objArr[7]);
        this.G = -1L;
        this.B.setTag(null);
        this.D.setTag(null);
        B(view);
        r();
    }
}
