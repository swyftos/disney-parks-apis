package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.qr.QRScanAreaView;

/* JADX INFO: compiled from: ActivityFunderfulQrScanBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class D extends C {
    private static final ViewDataBinding.i C = null;
    private static final SparseIntArray D;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R$id.camera_capture_preview_view, 1);
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.message_text, 3);
        sparseIntArray.put(R$id.qr_scan_area_view, 4);
    }

    public D(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, C, D));
    }

    protected void h() {
        synchronized (this) {
            this.B = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.B = 1L;
        }
        y();
    }

    private D(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (PreviewView) objArr[1], (ConstraintLayout) objArr[0], (TextView) objArr[3], (QRScanAreaView) objArr[4], (OlcToolbar) objArr[2]);
        this.B = -1L;
        this.x.setTag(null);
        B(view);
        r();
    }
}
