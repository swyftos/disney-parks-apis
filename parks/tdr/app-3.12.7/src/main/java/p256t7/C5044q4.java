package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogTakeOverBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5044q4 extends AbstractC5035p4 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final ViewDataBinding.i f53951H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final SparseIntArray f53952I;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final FrameLayout f53953F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f53954G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53952I = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.header, 3);
        sparseIntArray.put(R$id.close, 4);
        sparseIntArray.put(R$id.title, 5);
        sparseIntArray.put(R$id.description, 6);
        sparseIntArray.put(R$id.action, 7);
        sparseIntArray.put(R$id.guideline_start, 8);
        sparseIntArray.put(R$id.guideline_end, 9);
    }

    public C5044q4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 10, f53951H, f53952I));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53954G;
            this.f53954G = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f53896D, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53954G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53954G = 1L;
        }
        y();
    }

    private C5044q4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[7], (ImageView) objArr[4], (RealtimeBlurView) objArr[2], (TextView) objArr[6], (Guideline) objArr[9], (Guideline) objArr[8], (ImageView) objArr[3], (ConstraintLayout) objArr[1], (TextView) objArr[5]);
        this.f53954G = -1L;
        this.f53896D.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f53953F = frameLayout;
        frameLayout.setTag(null);
        B(view);
        r();
    }
}
