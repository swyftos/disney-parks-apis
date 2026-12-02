package jp.tokyodisneyresort.portalapp.ui.parkInformation;

import O7.N;
import U7.d1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.k;

/* JADX INFO: compiled from: TicketSalesView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R*\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/parkInformation/TicketSalesView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "LO7/N;", "parkType", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketSaleCondition;", "ticketSales", "Lza/G;", "a", "(LO7/N;Ljava/util/List;)V", "Landroid/widget/TextView;", "Lza/k;", "getTicketSalesMessage", "()Landroid/widget/TextView;", "ticketSalesMessage", "b", "Ljava/util/List;", "value", "c", "LO7/N;", "getParkType", "()LO7/N;", "setParkType", "(LO7/N;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class TicketSalesView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final k ticketSalesMessage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<? extends TicketSaleCondition> ticketSales;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private N parkType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketSalesView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        this.ticketSalesMessage = C1287j.e(this, R.id.text_ticket_sales);
        this.ticketSales = C1321q.k();
        this.parkType = N.b;
        View.inflate(context, R.layout.custom_sale_conditions, this);
        setOrientation(1);
    }

    private final TextView getTicketSalesMessage() {
        return (TextView) this.ticketSalesMessage.getValue();
    }

    public final void a(N parkType, List<? extends TicketSaleCondition> ticketSales) {
        Object next;
        C1346t.f(parkType, "parkType");
        C1346t.f(ticketSales, "ticketSales");
        this.ticketSales = ticketSales;
        Iterator<T> it = ticketSales.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((TicketSaleCondition) next).K6() != parkType);
        TicketSaleCondition ticketSaleCondition = (TicketSaleCondition) next;
        d1.j(getTicketSalesMessage(), ticketSaleCondition != null ? ticketSaleCondition.Zm() : null);
    }

    public final N getParkType() {
        return this.parkType;
    }

    public final void setParkType(N value) {
        C1346t.f(value, "value");
        if (this.parkType == value) {
            return;
        }
        this.parkType = value;
        a(value, this.ticketSales);
    }
}
