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
import jp.tokyodisneyresort.portalapp.ui.common.CircleProgressView;
import p311xa.N;

/* JADX INFO: renamed from: t7.e4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogPhotoDownloadBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4936e4 extends AbstractC4927d4 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f53336F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f53337G;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final FrameLayout f53338C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ConstraintLayout f53339D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f53340E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53337G = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.layout_progress, 3);
        sparseIntArray.put(R$id.circle_progress, 4);
        sparseIntArray.put(R$id.image_completion, 5);
        sparseIntArray.put(R$id.text_message, 6);
        sparseIntArray.put(R$id.button_photo_download, 7);
    }

    public C4936e4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f53336F, f53337G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53340E;
            this.f53340E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f53339D, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53340E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53340E = 1L;
        }
        y();
    }

    private C4936e4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[7], (CircleProgressView) objArr[4], (RealtimeBlurView) objArr[2], (ImageView) objArr[5], (FrameLayout) objArr[3], (TextView) objArr[6]);
        this.f53340E = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f53338C = frameLayout;
        frameLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.f53339D = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
