package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.media3.ui.PlayerView;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import ya.M;

/* JADX INFO: renamed from: x7.u4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogTakeOverPalpaloozaBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2137u4 extends AbstractC2128t4 {
    private static final ViewDataBinding.i J = null;
    private static final SparseIntArray K;
    private final FrameLayout H;
    private long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.content_container, 3);
        sparseIntArray.put(R$id.video_view, 4);
        sparseIntArray.put(R$id.close, 5);
        sparseIntArray.put(R$id.title, 6);
        sparseIntArray.put(R$id.description, 7);
        sparseIntArray.put(R$id.action, 8);
        sparseIntArray.put(R$id.overlay, 9);
        sparseIntArray.put(R$id.guideline_start, 10);
        sparseIntArray.put(R$id.guideline_end, 11);
    }

    public C2137u4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 12, J, K));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.I;
            this.I = 0L;
        }
        if ((j & 1) != 0) {
            M.e(this.x, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.I = 1L;
        }
        y();
    }

    private C2137u4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[8], (CardView) objArr[1], (ImageView) objArr[5], (RealtimeBlurView) objArr[2], (ConstraintLayout) objArr[3], (TextView) objArr[7], (Guideline) objArr[11], (Guideline) objArr[10], (View) objArr[9], (TextView) objArr[6], (PlayerView) objArr[4]);
        this.I = -1L;
        this.x.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.H = frameLayout;
        frameLayout.setTag(null);
        B(view);
        r();
    }
}
