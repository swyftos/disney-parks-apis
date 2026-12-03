package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.CircleProgressView;
import ya.M;

/* JADX INFO: renamed from: x7.g4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogPhotoDownloadBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2012g4 extends AbstractC2003f4 {
    private static final ViewDataBinding.i F = null;
    private static final SparseIntArray G;
    private final FrameLayout C;
    private final ConstraintLayout D;
    private long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.layout_progress, 3);
        sparseIntArray.put(R$id.circle_progress, 4);
        sparseIntArray.put(R$id.image_completion, 5);
        sparseIntArray.put(R$id.text_message, 6);
        sparseIntArray.put(R$id.button_photo_download, 7);
    }

    public C2012g4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, F, G));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        if ((j & 1) != 0) {
            M.e(this.D, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.E = 1L;
        }
        y();
    }

    private C2012g4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[7], (CircleProgressView) objArr[4], (RealtimeBlurView) objArr[2], (ImageView) objArr[5], (FrameLayout) objArr[3], (TextView) objArr[6]);
        this.E = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.C = frameLayout;
        frameLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
