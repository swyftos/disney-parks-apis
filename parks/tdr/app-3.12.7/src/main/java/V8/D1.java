package V8;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.L3;

/* JADX INFO: compiled from: UseTicketView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u000eR\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R*\u0010#\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010'\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R.\u0010/\u001a\u0004\u0018\u00010(2\b\u0010\u001c\u001a\u0004\u0018\u00010(8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"LV8/D1;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "nickname", "Lza/G;", "setNickname", "(Ljava/lang/String;)V", "ageDivName", "ticketName", "H", "(Ljava/lang/String;Ljava/lang/String;)V", "ticketNo", "setTicketNo", "reason", "setReason", "Lt7/L3;", "y", "Lt7/L3;", "binding", "", "value", "z", "Z", "getNeedBorderLine", "()Z", "setNeedBorderLine", "(Z)V", "needBorderLine", "A", "getNeedTicketIcon", "setNeedTicketIcon", "needTicketIcon", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "B", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "getTicket", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "setTicket", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "ticket", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D1 extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private boolean needTicketIcon;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private TicketGroupTicketV3 ticket;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final L3 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean needBorderLine;

    public /* synthetic */ D1(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void H(String ageDivName, String ticketName) {
        List<String> listN = C4423q.n(ageDivName, ticketName);
        ArrayList arrayList = new ArrayList();
        for (String str : listN) {
            if (str != null) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!Ua.s.i0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        String string = getContext().getString(R$string.label_fast_pass_age_and_ticket_separator);
        C4448t.e(string, "getString(...)");
        String strV0 = C4423q.v0(arrayList2, string, null, null, 0, null, null, 62, null);
        TextView description = this.binding.f52355x;
        C4448t.e(description, "description");
        p311xa.f1.j(description, strV0);
    }

    public final boolean getNeedBorderLine() {
        return this.needBorderLine;
    }

    public final boolean getNeedTicketIcon() {
        return this.needTicketIcon;
    }

    public final TicketGroupTicketV3 getTicket() {
        return this.ticket;
    }

    public final void setNeedBorderLine(boolean z10) {
        if (this.needBorderLine == z10) {
            return;
        }
        this.needBorderLine = z10;
        View borderTop = this.binding.f52354w;
        C4448t.e(borderTop, "borderTop");
        borderTop.setVisibility(z10 ? 0 : 8);
    }

    public final void setNeedTicketIcon(boolean z10) {
        if (this.needTicketIcon == z10) {
            return;
        }
        this.needTicketIcon = z10;
        this.binding.f52356y.setCompoundDrawables(z10 ? p001a0.f.f(getResources(), R$drawable.icon_ticket_booth_01, null) : null, null, null, null);
    }

    public final void setNickname(String nickname) {
        TextView textView = this.binding.f52356y;
        if (nickname == null || nickname.length() <= 0) {
            nickname = getContext().getString(R$string.label_fastpass_nickname_empty);
            C4448t.c(nickname);
        }
        textView.setText(nickname);
    }

    public final void setReason(String reason) {
        TextView reason2 = this.binding.f52357z;
        C4448t.e(reason2, "reason");
        p311xa.f1.j(reason2, reason);
    }

    public final void setTicket(TicketGroupTicketV3 ticketGroupTicketV3) {
        String string;
        String strZh;
        if (C4448t.a(this.ticket, ticketGroupTicketV3) || ticketGroupTicketV3 == null) {
            return;
        }
        this.ticket = ticketGroupTicketV3;
        TextView textView = this.binding.f52356y;
        TicketInfoV7 ticketInfoV7Hn = ticketGroupTicketV3.Hn();
        if (ticketInfoV7Hn == null || (string = ticketInfoV7Hn.ej()) == null) {
            string = getContext().getString(R$string.label_fastpass_nickname_empty);
            C4448t.e(string, "getString(...)");
        }
        textView.setText(string);
        TicketInfoV7 ticketInfoV7Hn2 = ticketGroupTicketV3.Hn();
        String strF = null;
        String strXk = ticketInfoV7Hn2 != null ? ticketInfoV7Hn2.xk() : null;
        TicketInfoV7 ticketInfoV7Hn3 = ticketGroupTicketV3.Hn();
        List<String> listN = C4423q.n(strXk, ticketInfoV7Hn3 != null ? ticketInfoV7Hn3.De() : null);
        ArrayList arrayList = new ArrayList();
        for (String str : listN) {
            if (str != null) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!Ua.s.i0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        String string2 = getContext().getString(R$string.label_fast_pass_age_and_ticket_separator);
        C4448t.e(string2, "getString(...)");
        String strV0 = C4423q.v0(arrayList2, string2, null, null, 0, null, null, 62, null);
        TextView description = this.binding.f52355x;
        C4448t.e(description, "description");
        p311xa.f1.j(description, strV0);
        TextView ticketNo = this.binding.f52353A;
        C4448t.e(ticketNo, "ticketNo");
        TicketInfoV7 ticketInfoV7Hn4 = ticketGroupTicketV3.Hn();
        if (ticketInfoV7Hn4 != null && (strZh = ticketInfoV7Hn4.zh()) != null) {
            strF = p311xa.e1.f(strZh);
        }
        p311xa.f1.j(ticketNo, strF);
    }

    public final void setTicketNo(String ticketNo) {
        TextView ticketNo2 = this.binding.f52353A;
        C4448t.e(ticketNo2, "ticketNo");
        p311xa.f1.j(ticketNo2, ticketNo != null ? p311xa.e1.f(ticketNo) : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D1(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        L3 l3D = L3.D(LayoutInflater.from(context), this, true);
        C4448t.e(l3D, "inflate(...)");
        this.binding = l3D;
        this.needTicketIcon = true;
    }
}
