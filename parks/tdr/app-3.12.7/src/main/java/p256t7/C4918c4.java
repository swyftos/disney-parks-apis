package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import p311xa.N;

/* JADX INFO: renamed from: t7.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogPhotoDeliveryDestinationBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4918c4 extends AbstractC4909b4 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f53222C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f53223D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final RelativeLayout f53224A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f53225B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final FrameLayout f53226z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53223D = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.button_close, 3);
        sparseIntArray.put(R$id.recycler_view, 4);
    }

    public C4918c4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f53222C, f53223D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53225B;
            this.f53225B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f53224A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53225B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53225B = 1L;
        }
        y();
    }

    private C4918c4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[3], (RealtimeBlurView) objArr[2], (RecyclerView) objArr[4]);
        this.f53225B = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f53226z = frameLayout;
        frameLayout.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[1];
        this.f53224A = relativeLayout;
        relativeLayout.setTag(null);
        B(view);
        r();
    }
}
