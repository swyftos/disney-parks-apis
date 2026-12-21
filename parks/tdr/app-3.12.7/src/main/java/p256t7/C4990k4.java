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

/* JADX INFO: renamed from: t7.k4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogRideShotPhotoConfirmBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4990k4 extends AbstractC4981j4 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f53625F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f53626G;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final FrameLayout f53627C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ConstraintLayout f53628D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f53629E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53626G = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.photo_image, 3);
        sparseIntArray.put(R$id.title_text, 4);
        sparseIntArray.put(R$id.message_text, 5);
        sparseIntArray.put(R$id.ok_button, 6);
        sparseIntArray.put(R$id.cancel_button, 7);
    }

    public C4990k4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f53625F, f53626G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53629E;
            this.f53629E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f53628D, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53629E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53629E = 1L;
        }
        y();
    }

    private C4990k4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[7], (RealtimeBlurView) objArr[2], (TextView) objArr[5], (Button) objArr[6], (ImageView) objArr[3], (TextView) objArr[4]);
        this.f53629E = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f53627C = frameLayout;
        frameLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.f53628D = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
