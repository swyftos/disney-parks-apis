package W8;

import U7.C1911O0;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: EntryRequestTicketInfoView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u001b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"LW8/N0;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LR7/h;", "winningEntryRequest", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;", "ticket", "Lza/G;", "H", "(LR7/h;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;)V", "Landroidx/cardview/widget/CardView;", "y", "Lza/k;", "getInfoContainer", "()Landroidx/cardview/widget/CardView;", "infoContainer", "Lx7/v1;", "z", "Lx7/v1;", "binding", "W8/N0$a", "A", "LW8/N0$a;", "requestListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class N0 extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final a requestListener;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final p079za.k infoContainer;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final x7.v1 binding;

    /* JADX INFO: compiled from: EntryRequestTicketInfoView.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"W8/N0$a", "LN3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LO3/i;", "target", "", "isFirstResource", "k", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LO3/i;Z)Z", "resource", "Lx3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LO3/i;Lx3/a;Z)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements N3.h<Drawable> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean f(Drawable resource, Object model, O3.i<Drawable> target, x3.a dataSource, boolean isFirstResource) {
            C1346t.f(resource, "resource");
            C1346t.f(model, "model");
            C1346t.f(target, "target");
            C1346t.f(dataSource, "dataSource");
            ImageView showOverlayImage = N0.this.binding.F;
            C1346t.e(showOverlayImage, "showOverlayImage");
            showOverlayImage.setVisibility(0);
            return false;
        }

        public boolean k(GlideException e, Object model, O3.i<Drawable> target, boolean isFirstResource) {
            C1346t.f(target, "target");
            ImageView showOverlayImage = N0.this.binding.F;
            C1346t.e(showOverlayImage, "showOverlayImage");
            showOverlayImage.setVisibility(8);
            return false;
        }
    }

    public /* synthetic */ N0(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(R7.h winningEntryRequest, EntryRequestOfferHistoryTicketInfo ticket) {
        C1346t.f(winningEntryRequest, "winningEntryRequest");
        C1346t.f(ticket, "ticket");
        N3.i iVarK0 = new N3.i().k0(R.drawable.show_ticket_no_image);
        C1346t.e(iVarK0, "placeholder(...)");
        ImageView showBackImage = this.binding.D;
        C1346t.e(showBackImage, "showBackImage");
        U7.J.i(showBackImage, winningEntryRequest.g(), R.drawable.show_ticket_no_image, this.requestListener, iVarK0, false, 16, null);
        ImageView qrImage = this.binding.C;
        C1346t.e(qrImage, "qrImage");
        String strH9 = ticket.H9();
        N3.i iVarM = new N3.i().m(R.color.w1);
        C1346t.e(iVarM, "error(...)");
        U7.J.d(qrImage, strH9, iVarM);
        this.binding.E.setText(winningEntryRequest.m());
        Context context = getContext();
        int i = R.string.label_select_entry_request_time_format;
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        String strQ = C1911O0.q(winningEntryRequest, context2);
        Context context3 = getContext();
        C1346t.e(context3, "getContext(...)");
        String string = context.getString(i, strQ, C1911O0.n(winningEntryRequest, context3));
        C1346t.e(string, "getString(...)");
        this.binding.B.setText(string);
        String strGi = ticket.Gi();
        this.binding.A.setText((strGi == null || strGi.length() == 0) ? getContext().getString(R.string.label_fast_pass_info_nickname) : ticket.Gi());
        List<String> listN = C1321q.n(ticket.Xj(), ticket.oe());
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
        TextView ageAndTicketType = this.binding.w;
        C1346t.e(ageAndTicketType, "ageAndTicketType");
        U7.d1.j(ageAndTicketType, strV0);
        TextView ticketNumber = this.binding.G;
        C1346t.e(ticketNumber, "ticketNumber");
        U7.d1.j(ticketNumber, U7.c1.f(ticket.eh()));
    }

    public final CardView getInfoContainer() {
        return (CardView) this.infoContainer.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public N0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.infoContainer = C1287j.e(this, R.id.container);
        x7.v1 v1VarD = x7.v1.D(LayoutInflater.from(context), this, true);
        C1346t.e(v1VarD, "inflate(...)");
        this.binding = v1VarD;
        this.requestListener = new a();
    }
}
