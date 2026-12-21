package p256t7;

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

/* JADX INFO: compiled from: ActivityMainBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class N extends M {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f52440F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f52441G;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f52442E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52441G = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.video, 3);
        sparseIntArray.put(R$id.animation_view, 4);
        sparseIntArray.put(R$id.park_select_image, 5);
        sparseIntArray.put(R$id.tutorial_container, 6);
        sparseIntArray.put(R$id.overlay, 7);
    }

    public N(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f52440F, f52441G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52442E;
            this.f52442E = 0L;
        }
        if ((j10 & 1) != 0) {
            p311xa.N.g(this.f52401B, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52442E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52442E = 1L;
        }
        y();
    }

    private N(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (AppearAnimationView) objArr[4], (FrameLayout) objArr[2], (View) objArr[7], (ParkSelectImageView) objArr[5], (ConstraintLayout) objArr[0], (TextView) objArr[1], (FrameLayout) objArr[6], (LoadingVideoFrameLayout) objArr[3]);
        this.f52442E = -1L;
        this.f52400A.setTag(null);
        this.f52401B.setTag(null);
        B(view);
        r();
    }
}
