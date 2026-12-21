package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentOnlinePhotoCdLabelBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class G5 extends F5 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f52113B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f52114C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f52115A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f52116z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52114C = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 1);
        sparseIntArray.put(R$id.text_message, 2);
        sparseIntArray.put(R$id.cd_image, 3);
    }

    public G5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f52113B, f52114C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52115A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52115A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52115A = 1L;
        }
        y();
    }

    private G5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageView) objArr[3], (TextView) objArr[2], (OlcToolbar) objArr[1]);
        this.f52115A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52116z = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
