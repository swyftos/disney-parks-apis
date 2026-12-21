package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BottomSheetRouteStepDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4897a1 extends Z0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f53130E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f53131F;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final ConstraintLayout f53132C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f53133D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53131F = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.detail_image, 3);
        sparseIntArray.put(R$id.direction_image, 4);
        sparseIntArray.put(R$id.description_text, 5);
        sparseIntArray.put(R$id.floor_text, 6);
    }

    public C4897a1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, f53130E, f53131F));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53133D;
            this.f53133D = 0L;
        }
        if ((j10 & 1) != 0) {
            N.j(this.f53132C, true);
            N.h(this.f53084A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53133D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53133D = 1L;
        }
        y();
    }

    private C4897a1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[5], (ImageView) objArr[3], (ImageView) objArr[4], (TextView) objArr[6], (NestedScrollView) objArr[1], (OlcToolbar) objArr[2]);
        this.f53133D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53132C = constraintLayout;
        constraintLayout.setTag(null);
        this.f53084A.setTag(null);
        B(view);
        r();
    }
}
