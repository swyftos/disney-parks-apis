package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import p311xa.N;

/* JADX INFO: renamed from: t7.y6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentUnlockTutorialBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5117y6 extends AbstractC5108x6 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f54400C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f54401D;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f54402B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54401D = sparseIntArray;
        sparseIntArray.put(R$id.layout_online_check_in_video, 2);
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.text_title, 4);
    }

    public C5117y6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f54400C, f54401D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54402B;
            this.f54402B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f54348y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54402B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54402B = 1L;
        }
        y();
    }

    private C5117y6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (OnlineCheckInVideoView) objArr[2], (TextView) objArr[1], (TextView) objArr[4], (OlcToolbar) objArr[3]);
        this.f54402B = -1L;
        this.f54346w.setTag(null);
        this.f54348y.setTag(null);
        B(view);
        r();
    }
}
