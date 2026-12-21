package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.media3.ui.PlayerView;
import jp.tokyodisneyresort.portalapp.R$id;
import p311xa.N;

/* JADX INFO: renamed from: t7.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomSmartCheckInVideoBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5007m3 extends AbstractC4998l3 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f53734E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f53735F;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final ConstraintLayout f53736C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f53737D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53735F = sparseIntArray;
        sparseIntArray.put(R$id.frame_layout, 3);
        sparseIntArray.put(R$id.player_view, 4);
        sparseIntArray.put(R$id.image, 5);
        sparseIntArray.put(R$id.view_loading, 6);
    }

    public C5007m3(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, f53734E, f53735F));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53737D;
            this.f53737D = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53679y, true);
            N.g(this.f53675A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53737D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53737D = 1L;
        }
        y();
    }

    private C5007m3(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FrameLayout) objArr[3], (ImageView) objArr[5], (TextView) objArr[1], (PlayerView) objArr[4], (TextView) objArr[2], (View) objArr[6]);
        this.f53737D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53736C = constraintLayout;
        constraintLayout.setTag(null);
        this.f53679y.setTag(null);
        this.f53675A.setTag(null);
        B(view);
        r();
    }
}
