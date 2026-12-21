package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.media3.ui.PlayerView;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import p311xa.N;

/* JADX INFO: renamed from: t7.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogTakeOverPalpaloozaBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5061s4 extends AbstractC5052r4 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final ViewDataBinding.i f54049J = null;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final SparseIntArray f54050K;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final FrameLayout f54051H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f54052I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54050K = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.content_container, 3);
        sparseIntArray.put(R$id.video_view, 4);
        sparseIntArray.put(R$id.close, 5);
        sparseIntArray.put(R$id.title, 6);
        sparseIntArray.put(R$id.description, 7);
        sparseIntArray.put(R$id.action, 8);
        sparseIntArray.put(R$id.overlay, 9);
        sparseIntArray.put(R$id.guideline_start, 10);
        sparseIntArray.put(R$id.guideline_end, 11);
    }

    public C5061s4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 12, f54049J, f54050K));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54052I;
            this.f54052I = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f53990x, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54052I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54052I = 1L;
        }
        y();
    }

    private C5061s4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[8], (CardView) objArr[1], (ImageView) objArr[5], (RealtimeBlurView) objArr[2], (ConstraintLayout) objArr[3], (TextView) objArr[7], (Guideline) objArr[11], (Guideline) objArr[10], (View) objArr[9], (TextView) objArr[6], (PlayerView) objArr[4]);
        this.f54052I = -1L;
        this.f53990x.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f54051H = frameLayout;
        frameLayout.setTag(null);
        B(view);
        r();
    }
}
