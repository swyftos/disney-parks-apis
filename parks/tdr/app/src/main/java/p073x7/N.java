package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.main.loading.LoadingVideoFrameLayout;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.AppearAnimationView;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.ParkSelectImageView;
import ya.M;

/* JADX INFO: compiled from: ActivityMainBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class N extends M {
    private static final ViewDataBinding.i F = null;
    private static final SparseIntArray G;
    private long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.video, 3);
        sparseIntArray.put(R$id.animation_view, 4);
        sparseIntArray.put(R$id.park_select_image, 5);
        sparseIntArray.put(R$id.tutorial_container, 6);
        sparseIntArray.put(R$id.overlay, 7);
    }

    public N(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, F, G));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.B, true);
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

    private N(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (AppearAnimationView) objArr[4], (FrameLayout) objArr[2], (View) objArr[7], (ParkSelectImageView) objArr[5], (ConstraintLayout) objArr[0], (TextView) objArr[1], (FrameLayout) objArr[6], (LoadingVideoFrameLayout) objArr[3]);
        this.E = -1L;
        this.A.setTag(null);
        this.B.setTag(null);
        B(view);
        r();
    }
}
