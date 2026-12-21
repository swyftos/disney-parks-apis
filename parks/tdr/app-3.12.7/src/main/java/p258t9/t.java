package p258t9;

import Q7.h;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p246sa.n;
import p311xa.C5750w;
import p311xa.R0;
import p311xa.s1;
import p337za.k;

/* JADX INFO: compiled from: ServiceSpotListItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001c\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\u0018R.\u0010%\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010)\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lt9/t;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "Lza/k;", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "b", "getFacilityIcon", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIcon", "Landroid/widget/TextView;", "c", "getTitle", "()Landroid/widget/TextView;", "title", "d", "getReservationRequired", "reservationRequired", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "value", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "getServiceSpot", "()Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "setServiceSpot", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;)V", "serviceSpot", "", "f", "Z", "isShowDivider", "()Z", "setShowDivider", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k container;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k facilityIcon;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k title;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final k reservationRequired;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ServiceSpot serviceSpot;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isShowDivider;

    public /* synthetic */ t(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(t tVar, Context context, View view) {
        ServiceSpot serviceSpot = tVar.serviceSpot;
        if (serviceSpot != null) {
            s1.w(tVar, DetailActivity.Companion.b(DetailActivity.INSTANCE, context, serviceSpot.getId(), h.SERVICE_SPOT, false, null, false, false, n.e.f51692b, 120, null), 1009);
        }
    }

    private final ConstraintLayout getContainer() {
        return (ConstraintLayout) this.container.getValue();
    }

    private final FacilityIconView getFacilityIcon() {
        return (FacilityIconView) this.facilityIcon.getValue();
    }

    private final TextView getReservationRequired() {
        return (TextView) this.reservationRequired.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.title.getValue();
    }

    public final ServiceSpot getServiceSpot() {
        return this.serviceSpot;
    }

    public final void setServiceSpot(ServiceSpot serviceSpot) {
        if (C4448t.a(this.serviceSpot, serviceSpot)) {
            return;
        }
        this.serviceSpot = serviceSpot;
        if (serviceSpot != null) {
            getFacilityIcon().K(serviceSpot.Hh(), serviceSpot.getParkType(), C5750w.i(serviceSpot));
            getTitle().setText(serviceSpot.getName());
            getReservationRequired().setVisibility(serviceSpot.Pn() ? 0 : 8);
            getReservationRequired().setText(getContext().getString(R$string.label_reservation_required));
        }
    }

    public final void setShowDivider(boolean z10) {
        if (this.isShowDivider == z10) {
            return;
        }
        this.isShowDivider = z10;
        if (z10) {
            getContainer().setBackgroundResource(R$drawable.divider_line);
            return;
        }
        ConstraintLayout container = getContainer();
        int i10 = R$color.f37733w1;
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        container.setBackgroundColor(R0.a(i10, context));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.container = C4382l.e(this, R$id.container);
        this.facilityIcon = C4382l.e(this, R$id.facility_icon);
        this.title = C4382l.e(this, R$id.title);
        this.reservationRequired = C4382l.e(this, R$id.reservation_required);
        this.isShowDivider = true;
        View.inflate(context, R$layout.list_item_service_spot, this);
        setOnClickListener(new View.OnClickListener() { // from class: t9.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t.b(this.f54500a, context, view);
            }
        });
    }
}
