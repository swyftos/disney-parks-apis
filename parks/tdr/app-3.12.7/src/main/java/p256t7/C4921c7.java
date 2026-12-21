package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.c7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemExperienceShareMemberBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4921c7 extends AbstractC4912b7 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f53237A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f53238B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ConstraintLayout f53239y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f53240z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53238B = sparseIntArray;
        sparseIntArray.put(R$id.image_avatar, 1);
        sparseIntArray.put(R$id.text_surplus_number, 2);
    }

    public C4921c7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 3, f53237A, f53238B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53240z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53240z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53240z = 1L;
        }
        y();
    }

    private C4921c7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageView) objArr[1], (TextView) objArr[2]);
        this.f53240z = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53239y = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
