package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.u4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentAssignBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5079u4 extends AbstractC5070t4 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f54150C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f54151D;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f54152B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54151D = sparseIntArray;
        sparseIntArray.put(R$id.toolbar_online_check_in_assign, 2);
        sparseIntArray.put(R$id.text_how_to_use, 3);
        sparseIntArray.put(R$id.text_notes, 4);
    }

    public C5079u4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f54150C, f54151D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54152B;
            this.f54152B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f54113w, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54152B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54152B = 1L;
        }
        y();
    }

    private C5079u4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[1], (ConstraintLayout) objArr[0], (TextView) objArr[3], (TextView) objArr[4], (OnlineCheckInGroupToolbar) objArr[2]);
        this.f54152B = -1L;
        this.f54113w.setTag(null);
        this.f54114x.setTag(null);
        B(view);
        r();
    }
}
