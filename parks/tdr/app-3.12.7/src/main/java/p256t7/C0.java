package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailBackView;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailFrontView;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailNoticeView;
import p311xa.N;

/* JADX INFO: compiled from: ActivityTicketDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C0 extends B0 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f51965B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f51966C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f51967A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51966C = sparseIntArray;
        sparseIntArray.put(R$id.ticket_notice_view, 1);
        sparseIntArray.put(R$id.ticket_back_view, 2);
        sparseIntArray.put(R$id.ticket_front_view, 3);
    }

    public C0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f51965B, f51966C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f51967A;
            this.f51967A = 0L;
        }
        if ((j10 & 1) != 0) {
            N.j(this.f51934w, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51967A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51967A = 1L;
        }
        y();
    }

    private C0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FrameLayout) objArr[0], (TicketDetailBackView) objArr[2], (TicketDetailFrontView) objArr[3], (TicketDetailNoticeView) objArr[1]);
        this.f51967A = -1L;
        this.f51934w.setTag(null);
        B(view);
        r();
    }
}
