package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.ui.common.PassPagerView;
import jp.tokyodisneyresort.portalapp.ui.main.ReloadButton;
import p311xa.N;

/* JADX INFO: renamed from: t7.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomTicketDetailListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5114y3 extends AbstractC5105x3 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f54390B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f54391C = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f54392A;

    public C5114y3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 4, f54390B, f54391C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54392A;
            this.f54392A = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f54313y, true);
            N.g(this.f54314z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54392A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54392A = 1L;
        }
        y();
    }

    private C5114y3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (ReloadButton) objArr[3], (PassPagerView) objArr[2], (ViewPager) objArr[0]);
        this.f54392A = -1L;
        this.f54311w.setTag(null);
        this.f54312x.setTag(null);
        this.f54313y.setTag(null);
        this.f54314z.setTag(null);
        C(viewArr);
        r();
    }
}
