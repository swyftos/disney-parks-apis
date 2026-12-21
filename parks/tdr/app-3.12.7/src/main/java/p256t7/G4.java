package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: compiled from: FragmentContentConflictBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class G4 extends F4 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f52109B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f52110C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f52111A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f52112z;

    static {
        ViewDataBinding.i iVar = new ViewDataBinding.i(4);
        f52109B = iVar;
        iVar.a(0, new String[]{"layout_content_conflict"}, new int[]{2}, new int[]{R$layout.layout_content_conflict});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52110C = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
    }

    public G4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f52109B, f52110C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52111A;
            this.f52111A = 0L;
        }
        if ((j10 & 2) != 0) {
            N.g(this.f52084x, true);
        }
        ViewDataBinding.j(this.f52083w);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                if (this.f52111A != 0) {
                    return true;
                }
                return this.f52083w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52111A = 2L;
        }
        this.f52083w.r();
        y();
    }

    private G4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 1, (AbstractC5125z6) objArr[2], (TextView) objArr[1], (OlcToolbar) objArr[3]);
        this.f52111A = -1L;
        A(this.f52083w);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52112z = constraintLayout;
        constraintLayout.setTag(null);
        this.f52084x.setTag(null);
        B(view);
        r();
    }
}
