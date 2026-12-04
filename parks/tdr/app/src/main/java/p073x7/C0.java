package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailBackView;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailFrontView;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailNoticeView;
import ya.M;

/* JADX INFO: compiled from: ActivityTicketDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0 extends B0 {
    private static final ViewDataBinding.i B = null;
    private static final SparseIntArray C;
    private long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R$id.ticket_notice_view, 1);
        sparseIntArray.put(R$id.ticket_back_view, 2);
        sparseIntArray.put(R$id.ticket_front_view, 3);
    }

    public C0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, B, C));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        if ((j & 1) != 0) {
            M.j(this.w, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.A = 1L;
        }
        y();
    }

    private C0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FrameLayout) objArr[0], (TicketDetailBackView) objArr[2], (TicketDetailFrontView) objArr[3], (TicketDetailNoticeView) objArr[1]);
        this.A = -1L;
        this.w.setTag(null);
        B(view);
        r();
    }
}
