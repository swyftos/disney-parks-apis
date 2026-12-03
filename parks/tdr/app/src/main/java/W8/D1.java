package W8;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.N3;

/* JADX INFO: compiled from: UseTicketView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u000eR\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R*\u0010#\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010'\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R.\u0010/\u001a\u0004\u0018\u00010(2\b\u0010\u001c\u001a\u0004\u0018\u00010(8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"LW8/D1;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "nickname", "Lza/G;", "setNickname", "(Ljava/lang/String;)V", "ageDivName", "ticketName", "G", "(Ljava/lang/String;Ljava/lang/String;)V", "ticketNo", "setTicketNo", "reason", "setReason", "Lx7/N3;", "y", "Lx7/N3;", "binding", "", "value", "z", "Z", "getNeedBorderLine", "()Z", "setNeedBorderLine", "(Z)V", "needBorderLine", "A", "getNeedTicketIcon", "setNeedTicketIcon", "needTicketIcon", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "B", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "getTicket", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "setTicket", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "ticket", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class D1 extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean needTicketIcon;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private TicketGroupTicketV3 ticket;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final N3 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean needBorderLine;

    public /* synthetic */ D1(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G(String ageDivName, String ticketName) {
        List<String> listN = C1321q.n(ageDivName, ticketName);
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
        String string = getContext().getString(R.string.label_fast_pass_age_and_ticket_separator);
        C1346t.e(string, "getString(...)");
        String strV0 = C1321q.v0(arrayList2, string, null, null, 0, null, null, 62, null);
        TextView description = this.binding.x;
        C1346t.e(description, "description");
        U7.d1.j(description, strV0);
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

    public final void setNeedBorderLine(boolean z) {
        if (this.needBorderLine == z) {
            return;
        }
        this.needBorderLine = z;
        View borderTop = this.binding.w;
        C1346t.e(borderTop, "borderTop");
        borderTop.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setNeedTicketIcon(boolean z) {
        if (this.needTicketIcon == z) {
            return;
        }
        this.needTicketIcon = z;
        this.binding.y.setCompoundDrawables(z ? b0.f.f(getResources(), R.drawable.icon_ticket_booth_01, (Resources.Theme) null) : null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setNickname(String nickname) {
        TextView textView = this.binding.y;
        if (nickname == null || nickname.length() <= 0) {
            nickname = getContext().getString(R.string.label_fastpass_nickname_empty);
            C1346t.c(nickname);
        }
        textView.setText(nickname);
    }

    public final void setReason(String reason) {
        TextView reason2 = this.binding.z;
        C1346t.e(reason2, "reason");
        U7.d1.j(reason2, reason);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTicket(TicketGroupTicketV3 ticketGroupTicketV3) {
        String string;
        String strEh;
        if (C1346t.a(this.ticket, ticketGroupTicketV3) || ticketGroupTicketV3 == null) {
            return;
        }
        this.ticket = ticketGroupTicketV3;
        TextView textView = this.binding.y;
        TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
        if (ticketInfoV7Bn == null || (string = ticketInfoV7Bn.Gi()) == null) {
            string = getContext().getString(R.string.label_fastpass_nickname_empty);
            C1346t.e(string, "getString(...)");
        }
        textView.setText(string);
        TicketInfoV7 ticketInfoV7Bn2 = ticketGroupTicketV3.bn();
        String strF = null;
        String strXj = ticketInfoV7Bn2 != null ? ticketInfoV7Bn2.Xj() : null;
        TicketInfoV7 ticketInfoV7Bn3 = ticketGroupTicketV3.bn();
        List<String> listN = C1321q.n(strXj, ticketInfoV7Bn3 != null ? ticketInfoV7Bn3.oe() : null);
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
        String string2 = getContext().getString(R.string.label_fast_pass_age_and_ticket_separator);
        C1346t.e(string2, "getString(...)");
        String strV0 = C1321q.v0(arrayList2, string2, null, null, 0, null, null, 62, null);
        TextView description = this.binding.x;
        C1346t.e(description, "description");
        U7.d1.j(description, strV0);
        TextView ticketNo = this.binding.A;
        C1346t.e(ticketNo, "ticketNo");
        TicketInfoV7 ticketInfoV7Bn4 = ticketGroupTicketV3.bn();
        if (ticketInfoV7Bn4 != null && (strEh = ticketInfoV7Bn4.eh()) != null) {
            strF = U7.c1.f(strEh);
        }
        U7.d1.j(ticketNo, strF);
    }

    public final void setTicketNo(String ticketNo) {
        TextView ticketNo2 = this.binding.A;
        C1346t.e(ticketNo2, "ticketNo");
        U7.d1.j(ticketNo2, ticketNo != null ? U7.c1.f(ticketNo) : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public D1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        N3 n3D = N3.D(LayoutInflater.from(context), this, true);
        C1346t.e(n3D, "inflate(...)");
        this.binding = n3D;
        this.needTicketIcon = true;
    }
}
