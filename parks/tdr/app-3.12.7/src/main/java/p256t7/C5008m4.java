package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import p311xa.N;

/* JADX INFO: renamed from: t7.m4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogSeatSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5008m4 extends AbstractC4999l4 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f53738D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f53739E;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ConstraintLayout f53740A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ConstraintLayout f53741B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f53742C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53739E = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.close_button, 3);
        sparseIntArray.put(R$id.description, 4);
        sparseIntArray.put(R$id.buttons_layout, 5);
    }

    public C5008m4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f53738D, f53739E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53742C;
            this.f53742C = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f53741B, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53742C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53742C = 1L;
        }
        y();
    }

    private C5008m4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (LinearLayout) objArr[5], (ImageButton) objArr[3], (RealtimeBlurView) objArr[2], (TextView) objArr[4]);
        this.f53742C = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53740A = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[1];
        this.f53741B = constraintLayout2;
        constraintLayout2.setTag(null);
        B(view);
        r();
    }
}
