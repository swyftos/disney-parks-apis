package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: ListItemAvatarBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class K6 extends J6 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f52319B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f52320C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f52321A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f52322z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52320C = sparseIntArray;
        sparseIntArray.put(R$id.avatar_icon_image, 1);
        sparseIntArray.put(R$id.avatar_select_image, 2);
        sparseIntArray.put(R$id.avatar_name_text, 3);
    }

    public K6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f52319B, f52320C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52321A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52321A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52321A = 1L;
        }
        y();
    }

    private K6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageView) objArr[1], (TextView) objArr[3], (ImageView) objArr[2]);
        this.f52321A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52322z = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
