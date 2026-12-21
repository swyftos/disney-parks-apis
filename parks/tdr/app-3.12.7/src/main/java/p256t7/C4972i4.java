package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import p311xa.N;

/* JADX INFO: renamed from: t7.i4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogRideShotAutoPhotoConfirmBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4972i4 extends AbstractC4963h4 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f53499F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f53500G;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final FrameLayout f53501C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ConstraintLayout f53502D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f53503E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53500G = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.photo_image, 3);
        sparseIntArray.put(R$id.title_text, 4);
        sparseIntArray.put(R$id.message_text, 5);
        sparseIntArray.put(R$id.hold_photos_button, 6);
        sparseIntArray.put(R$id.destroy_photos_button, 7);
    }

    public C4972i4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f53499F, f53500G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53503E;
            this.f53503E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f53502D, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53503E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53503E = 1L;
        }
        y();
    }

    private C4972i4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (RealtimeBlurView) objArr[2], (Button) objArr[7], (Button) objArr[6], (TextView) objArr[5], (ImageView) objArr[3], (TextView) objArr[4]);
        this.f53503E = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f53501C = frameLayout;
        frameLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.f53502D = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
