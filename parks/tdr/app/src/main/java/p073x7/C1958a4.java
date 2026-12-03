package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import ya.M;

/* JADX INFO: renamed from: x7.a4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogOlcRealtimeBlurBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1958a4 extends Z3 {
    private static final ViewDataBinding.i G = null;
    private static final SparseIntArray H;
    private final ConstraintLayout D;
    private final ConstraintLayout E;
    private long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.close_button, 3);
        sparseIntArray.put(R$id.space, 4);
        sparseIntArray.put(R$id.barrier, 5);
        sparseIntArray.put(R$id.title, 6);
        sparseIntArray.put(R$id.description, 7);
        sparseIntArray.put(R$id.buttons_layout, 8);
    }

    public C1958a4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 9, G, H));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.F;
            this.F = 0L;
        }
        if ((j & 1) != 0) {
            M.e(this.E, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.F = 1L;
        }
        y();
    }

    private C1958a4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Barrier) objArr[5], (LinearLayout) objArr[8], (ImageButton) objArr[3], (RealtimeBlurView) objArr[2], (TextView) objArr[7], (Space) objArr[4], (TextView) objArr[6]);
        this.F = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[1];
        this.E = constraintLayout2;
        constraintLayout2.setTag(null);
        B(view);
        r();
    }
}
