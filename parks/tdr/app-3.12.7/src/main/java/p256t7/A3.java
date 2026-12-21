package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import p311xa.N;

/* JADX INFO: compiled from: CustomTicketDetailNoticeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class A3 extends AbstractC5122z3 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f51913A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f51914B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final LinearLayout f51915y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f51916z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51914B = sparseIntArray;
        sparseIntArray.put(R$id.button_move_to_front, 2);
    }

    public A3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 3, f51913A, f51914B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f51916z;
            this.f51916z = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f54423x, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51916z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51916z = 1L;
        }
        y();
    }

    private A3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[2], (WebView) objArr[1]);
        this.f51916z = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f51915y = linearLayout;
        linearLayout.setTag(null);
        this.f54423x.setTag(null);
        C(viewArr);
        r();
    }
}
