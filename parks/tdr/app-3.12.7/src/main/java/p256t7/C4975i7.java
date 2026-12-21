package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.i7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemExperienceShareRoomKeyUserBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4975i7 extends AbstractC4966h7 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f53513B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f53514C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f53515A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f53516z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53514C = sparseIntArray;
        sparseIntArray.put(R$id.image_avatar_icon, 1);
        sparseIntArray.put(R$id.text_user_name, 2);
        sparseIntArray.put(R$id.text_key_downloaded, 3);
    }

    public C4975i7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f53513B, f53514C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53515A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53515A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53515A = 1L;
        }
        y();
    }

    private C4975i7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[2]);
        this.f53515A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53516z = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
