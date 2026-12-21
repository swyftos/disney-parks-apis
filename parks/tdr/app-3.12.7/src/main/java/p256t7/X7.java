package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: ViewPhotoCardBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class X7 extends W7 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f53046A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f53047B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ConstraintLayout f53048y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f53049z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53047B = sparseIntArray;
        sparseIntArray.put(R$id.my_photo_image, 1);
        sparseIntArray.put(R$id.title, 2);
    }

    public X7(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 3, f53046A, f53047B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53049z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53049z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53049z = 1L;
        }
        y();
    }

    private X7(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageView) objArr[1], (TextView) objArr[2]);
        this.f53049z = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53048y = constraintLayout;
        constraintLayout.setTag(null);
        C(viewArr);
        r();
    }
}
