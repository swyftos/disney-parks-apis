package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.LinkTextView;
import p311xa.N;

/* JADX INFO: compiled from: DialogBeforeLoginBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class S3 extends R3 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f52818D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f52819E;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ConstraintLayout f52820A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ConstraintLayout f52821B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f52822C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52819E = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.close_image, 3);
        sparseIntArray.put(R$id.description, 4);
        sparseIntArray.put(R$id.agree_register_button, 5);
    }

    public S3(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f52818D, f52819E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52822C;
            this.f52822C = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f52821B, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52822C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52822C = 1L;
        }
        y();
    }

    private S3(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[5], (AppCompatImageView) objArr[3], (RealtimeBlurView) objArr[2], (LinkTextView) objArr[4]);
        this.f52822C = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52820A = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[1];
        this.f52821B = constraintLayout2;
        constraintLayout2.setTag(null);
        B(view);
        r();
    }
}
