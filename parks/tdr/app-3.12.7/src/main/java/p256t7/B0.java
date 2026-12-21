package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailBackView;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailFrontView;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailNoticeView;

/* JADX INFO: compiled from: ActivityTicketDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class B0 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FrameLayout f51934w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TicketDetailBackView f51935x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TicketDetailFrontView f51936y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TicketDetailNoticeView f51937z;

    protected B0(Object obj, View view, int i10, FrameLayout frameLayout, TicketDetailBackView ticketDetailBackView, TicketDetailFrontView ticketDetailFrontView, TicketDetailNoticeView ticketDetailNoticeView) {
        super(obj, view, i10);
        this.f51934w = frameLayout;
        this.f51935x = ticketDetailBackView;
        this.f51936y = ticketDetailFrontView;
        this.f51937z = ticketDetailNoticeView;
    }

    public static B0 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static B0 E(LayoutInflater layoutInflater, Object obj) {
        return (B0) ViewDataBinding.q(layoutInflater, R$layout.activity_ticket_detail, null, false, obj);
    }
}
