package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar;
import p311xa.N;

/* JADX INFO: compiled from: FragmentCheckInBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class E4 extends D4 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f52051E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f52052F;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f52053D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52052F = sparseIntArray;
        sparseIntArray.put(R$id.smart_check_in_video, 3);
        sparseIntArray.put(R$id.toolbar_online_check_in_assign, 4);
        sparseIntArray.put(R$id.text_title, 5);
        sparseIntArray.put(R$id.text_message, 6);
    }

    public E4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, f52051E, f52052F));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52053D;
            this.f52053D = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f52012w, true);
            N.g(this.f52015z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52053D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52053D = 1L;
        }
        y();
    }

    private E4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[2], (ConstraintLayout) objArr[0], (OnlineCheckInVideoView) objArr[3], (TextView) objArr[1], (TextView) objArr[6], (TextView) objArr[5], (OnlineCheckInGroupToolbar) objArr[4]);
        this.f52053D = -1L;
        this.f52012w.setTag(null);
        this.f52013x.setTag(null);
        this.f52015z.setTag(null);
        B(view);
        r();
    }
}
