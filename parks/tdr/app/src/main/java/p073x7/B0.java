package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailBackView;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailFrontView;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailNoticeView;

/* JADX INFO: compiled from: ActivityTicketDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class B0 extends ViewDataBinding {
    public final FrameLayout w;
    public final TicketDetailBackView x;
    public final TicketDetailFrontView y;
    public final TicketDetailNoticeView z;

    protected B0(Object obj, View view, int i, FrameLayout frameLayout, TicketDetailBackView ticketDetailBackView, TicketDetailFrontView ticketDetailFrontView, TicketDetailNoticeView ticketDetailNoticeView) {
        super(obj, view, i);
        this.w = frameLayout;
        this.x = ticketDetailBackView;
        this.y = ticketDetailFrontView;
        this.z = ticketDetailNoticeView;
    }

    public static B0 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static B0 E(LayoutInflater layoutInflater, Object obj) {
        return (B0) ViewDataBinding.q(layoutInflater, R$layout.activity_ticket_detail, (ViewGroup) null, false, obj);
    }
}
