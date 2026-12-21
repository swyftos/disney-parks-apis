package p256t7;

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
import p311xa.N;

/* JADX INFO: compiled from: DialogOlcRealtimeBlurBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Y3 extends X3 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final ViewDataBinding.i f53062G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final SparseIntArray f53063H;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ConstraintLayout f53064D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final ConstraintLayout f53065E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f53066F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53063H = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.close_button, 3);
        sparseIntArray.put(R$id.space, 4);
        sparseIntArray.put(R$id.barrier, 5);
        sparseIntArray.put(R$id.title, 6);
        sparseIntArray.put(R$id.description, 7);
        sparseIntArray.put(R$id.buttons_layout, 8);
    }

    public Y3(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 9, f53062G, f53063H));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53066F;
            this.f53066F = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f53065E, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53066F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53066F = 1L;
        }
        y();
    }

    private Y3(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Barrier) objArr[5], (LinearLayout) objArr[8], (ImageButton) objArr[3], (RealtimeBlurView) objArr[2], (TextView) objArr[7], (Space) objArr[4], (TextView) objArr[6]);
        this.f53066F = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53064D = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[1];
        this.f53065E = constraintLayout2;
        constraintLayout2.setTag(null);
        B(view);
        r();
    }
}
