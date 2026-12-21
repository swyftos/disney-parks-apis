package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import p311xa.N;

/* JADX INFO: renamed from: t7.g4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogRideShotAutoLinkConfirmationBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4954g4 extends AbstractC4945f4 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f53424F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f53425G;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final FrameLayout f53426C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ConstraintLayout f53427D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f53428E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53425G = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.title_text, 3);
        sparseIntArray.put(R$id.message_text, 4);
        sparseIntArray.put(R$id.contact_button, 5);
        sparseIntArray.put(R$id.restore_photos_button, 6);
        sparseIntArray.put(R$id.close_button, 7);
    }

    public C4954g4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f53424F, f53425G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53428E;
            this.f53428E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f53427D, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53428E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53428E = 1L;
        }
        y();
    }

    private C4954g4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[7], (Button) objArr[5], (RealtimeBlurView) objArr[2], (TextView) objArr[4], (Button) objArr[6], (TextView) objArr[3]);
        this.f53428E = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f53426C = frameLayout;
        frameLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.f53427D = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
