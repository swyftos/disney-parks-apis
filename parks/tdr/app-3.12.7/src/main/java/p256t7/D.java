package p256t7;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class D extends C {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f51992C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f51993D;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f51994B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51993D = sparseIntArray;
        sparseIntArray.put(R$id.camera_capture_preview_view, 1);
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.message_text, 3);
        sparseIntArray.put(R$id.qr_scan_area_view, 4);
    }

    public D(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f51992C, f51993D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f51994B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51994B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51994B = 1L;
        }
        y();
    }

    private D(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (PreviewView) objArr[1], (ConstraintLayout) objArr[0], (TextView) objArr[3], (QRScanAreaView) objArr[4], (OlcToolbar) objArr[2]);
        this.f51994B = -1L;
        this.f51962x.setTag(null);
        B(view);
        r();
    }
}
