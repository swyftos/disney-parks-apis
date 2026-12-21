package V8;

import O7.WinningEntryRequest;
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
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5067t1;

/* JADX INFO: compiled from: EntryRequestTicketInfoView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u001b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"LV8/N0;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LO7/h;", "winningEntryRequest", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;", "ticket", "Lza/G;", "I", "(LO7/h;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;)V", "Landroidx/cardview/widget/CardView;", "y", "Lza/k;", "getInfoContainer", "()Landroidx/cardview/widget/CardView;", "infoContainer", "Lt7/t1;", "z", "Lt7/t1;", "binding", "V8/N0$a", "A", "LV8/N0$a;", "requestListener", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N0 extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final a requestListener;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final p337za.k infoContainer;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5067t1 binding;

    /* JADX INFO: compiled from: EntryRequestTicketInfoView.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"V8/N0$a", "LM3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LN3/i;", "target", "", "isFirstResource", "d", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LN3/i;Z)Z", "resource", "Lw3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LN3/i;Lw3/a;Z)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements M3.h<Drawable> {
        a() {
        }

        @Override // M3.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean b(Drawable resource, Object model, N3.i<Drawable> target, p291w3.a dataSource, boolean isFirstResource) {
            C4448t.f(resource, "resource");
            C4448t.f(model, "model");
            C4448t.f(target, "target");
            C4448t.f(dataSource, "dataSource");
            ImageView showOverlayImage = N0.this.binding.f54082F;
            C4448t.e(showOverlayImage, "showOverlayImage");
            showOverlayImage.setVisibility(0);
            return false;
        }

        @Override // M3.h
        public boolean d(GlideException e10, Object model, N3.i<Drawable> target, boolean isFirstResource) {
            C4448t.f(target, "target");
            ImageView showOverlayImage = N0.this.binding.f54082F;
            C4448t.e(showOverlayImage, "showOverlayImage");
            showOverlayImage.setVisibility(8);
            return false;
        }
    }

    public /* synthetic */ N0(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void I(WinningEntryRequest winningEntryRequest, EntryRequestOfferHistoryTicketInfo ticket) {
        C4448t.f(winningEntryRequest, "winningEntryRequest");
        C4448t.f(ticket, "ticket");
        M3.i iVarK0 = new M3.i().k0(R$drawable.show_ticket_no_image);
        C4448t.e(iVarK0, "placeholder(...)");
        ImageView showBackImage = this.binding.f54080D;
        C4448t.e(showBackImage, "showBackImage");
        p311xa.K.i(showBackImage, winningEntryRequest.getImageUrl(), R$drawable.show_ticket_no_image, this.requestListener, iVarK0, false, 16, null);
        ImageView qrImage = this.binding.f54079C;
        C4448t.e(qrImage, "qrImage");
        String strO9 = ticket.O9();
        M3.i iVarM = new M3.i().m(R$color.f37733w1);
        C4448t.e(iVarM, "error(...)");
        p311xa.K.d(qrImage, strO9, iVarM);
        this.binding.f54081E.setText(winningEntryRequest.getShowName());
        Context context = getContext();
        int i10 = R$string.label_select_entry_request_time_format;
        Context context2 = getContext();
        C4448t.e(context2, "getContext(...)");
        String strQ = p311xa.Q0.q(winningEntryRequest, context2);
        Context context3 = getContext();
        C4448t.e(context3, "getContext(...)");
        String string = context.getString(i10, strQ, p311xa.Q0.n(winningEntryRequest, context3));
        C4448t.e(string, "getString(...)");
        this.binding.f54078B.setText(string);
        String strEj = ticket.ej();
        this.binding.f54077A.setText((strEj == null || strEj.length() == 0) ? getContext().getString(R$string.label_fast_pass_info_nickname) : ticket.ej());
        List<String> listN = C4423q.n(ticket.xk(), ticket.De());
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
        TextView ageAndTicketType = this.binding.f54084w;
        C4448t.e(ageAndTicketType, "ageAndTicketType");
        p311xa.f1.j(ageAndTicketType, strV0);
        TextView ticketNumber = this.binding.f54083G;
        C4448t.e(ticketNumber, "ticketNumber");
        p311xa.f1.j(ticketNumber, p311xa.e1.f(ticket.zh()));
    }

    public final CardView getInfoContainer() {
        return (CardView) this.infoContainer.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.infoContainer = C4382l.e(this, R$id.container);
        AbstractC5067t1 abstractC5067t1D = AbstractC5067t1.D(LayoutInflater.from(context), this, true);
        C4448t.e(abstractC5067t1D, "inflate(...)");
        this.binding = abstractC5067t1D;
        this.requestListener = new a();
    }
}
