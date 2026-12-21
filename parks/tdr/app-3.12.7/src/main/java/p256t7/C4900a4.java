package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.a4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogOlcScrollableBlurBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4900a4 extends Z3 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final ViewDataBinding.i f53140H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final SparseIntArray f53141I;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final ConstraintLayout f53142E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final ConstraintLayout f53143F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f53144G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53141I = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.close_button, 3);
        sparseIntArray.put(R$id.space, 4);
        sparseIntArray.put(R$id.barrier, 5);
        sparseIntArray.put(R$id.title, 6);
        sparseIntArray.put(R$id.scroll_description, 7);
        sparseIntArray.put(R$id.description, 8);
        sparseIntArray.put(R$id.buttons_layout, 9);
    }

    public C4900a4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 10, f53140H, f53141I));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53144G;
            this.f53144G = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f53143F, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53144G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53144G = 1L;
        }
        y();
    }

    private C4900a4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Barrier) objArr[5], (LinearLayout) objArr[9], (ImageButton) objArr[3], (RealtimeBlurView) objArr[2], (TextView) objArr[8], (NestedScrollView) objArr[7], (Space) objArr[4], (TextView) objArr[6]);
        this.f53144G = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53142E = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[1];
        this.f53143F = constraintLayout2;
        constraintLayout2.setTag(null);
        B(view);
        r();
    }
}
