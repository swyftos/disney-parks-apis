package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import ya.M;

/* JADX INFO: renamed from: x7.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogOlcScrollableBlurBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1976c4 extends AbstractC1967b4 {
    private static final ViewDataBinding.i H = null;
    private static final SparseIntArray I;
    private final ConstraintLayout E;
    private final ConstraintLayout F;
    private long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.close_button, 3);
        sparseIntArray.put(R$id.space, 4);
        sparseIntArray.put(R$id.barrier, 5);
        sparseIntArray.put(R$id.title, 6);
        sparseIntArray.put(R$id.scroll_description, 7);
        sparseIntArray.put(R$id.description, 8);
        sparseIntArray.put(R$id.buttons_layout, 9);
    }

    public C1976c4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 10, H, I));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.G;
            this.G = 0L;
        }
        if ((j & 1) != 0) {
            M.e(this.F, true);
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

    private C1976c4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Barrier) objArr[5], (LinearLayout) objArr[9], (ImageButton) objArr[3], (RealtimeBlurView) objArr[2], (TextView) objArr[8], (NestedScrollView) objArr[7], (Space) objArr[4], (TextView) objArr[6]);
        this.G = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[1];
        this.F = constraintLayout2;
        constraintLayout2.setTag(null);
        B(view);
        r();
    }
}
