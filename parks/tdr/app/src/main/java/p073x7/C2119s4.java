package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import ya.M;

/* JADX INFO: renamed from: x7.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogTakeOverBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2119s4 extends AbstractC2110r4 {
    private static final ViewDataBinding.i H = null;
    private static final SparseIntArray I;
    private final FrameLayout F;
    private long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.header, 3);
        sparseIntArray.put(R$id.close, 4);
        sparseIntArray.put(R$id.title, 5);
        sparseIntArray.put(R$id.description, 6);
        sparseIntArray.put(R$id.action, 7);
        sparseIntArray.put(R$id.guideline_start, 8);
        sparseIntArray.put(R$id.guideline_end, 9);
    }

    public C2119s4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 10, H, I));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.G;
            this.G = 0L;
        }
        if ((j & 1) != 0) {
            M.e(this.D, true);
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

    private C2119s4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[7], (ImageView) objArr[4], (RealtimeBlurView) objArr[2], (TextView) objArr[6], (Guideline) objArr[9], (Guideline) objArr[8], (ImageView) objArr[3], (ConstraintLayout) objArr[1], (TextView) objArr[5]);
        this.G = -1L;
        this.D.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.F = frameLayout;
        frameLayout.setTag(null);
        B(view);
        r();
    }
}
