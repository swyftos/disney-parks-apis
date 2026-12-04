package p054s9;

import T7.h;
import U7.C1952v;
import U7.q1;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.b;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import m0.d;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p079za.k;

/* JADX INFO: compiled from: ServiceSpotCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0017\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0016\u0010\u0013R.\u0010 \u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Ls9/s;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "y", "Lza/k;", "getFacilityIcon", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIcon", "Landroid/widget/TextView;", "z", "getTitle", "()Landroid/widget/TextView;", "title", "A", "getReservationRequired", "reservationRequired", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "value", "B", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "getServiceSpot", "()Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "setServiceSpot", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;)V", "serviceSpot", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class s extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final k reservationRequired;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ServiceSpot serviceSpot;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final k facilityIcon;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final k title;

    public /* synthetic */ s(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void H(s sVar, Context context, View view) {
        ServiceSpot serviceSpot = sVar.serviceSpot;
        if (serviceSpot != null) {
            C1346t.d(context, "null cannot be cast to non-null type android.app.Activity");
            b bVarA = b.a((Activity) context, new d[]{new d(sVar.getFacilityIcon().getIconContainer(), "image")});
            C1346t.e(bVarA, "makeSceneTransitionAnimation(...)");
            q1.z(sVar, DetailActivity.Companion.b(DetailActivity.INSTANCE, context, serviceSpot.getId(), h.g, false, null, false, false, new n.None(0, 1, null), 120, null), bVarA);
        }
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void setServiceSpot(ServiceSpot serviceSpot) {
        if (C1346t.a(this.serviceSpot, serviceSpot)) {
            return;
        }
        this.serviceSpot = serviceSpot;
        if (serviceSpot != null) {
            getFacilityIcon().J(serviceSpot.mh(), serviceSpot.K6(), C1952v.i(serviceSpot));
            getTitle().setText(serviceSpot.getName());
            if (serviceSpot.jn()) {
                getReservationRequired().setText(getContext().getString(R.string.label_reservation_required));
            } else {
                getReservationRequired().setVisibility(8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public s(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.facilityIcon = C1287j.e(this, R.id.facility_icon);
        this.title = C1287j.e(this, R.id.title);
        this.reservationRequired = C1287j.e(this, R.id.reservation_required);
        View.inflate(context, R.layout.list_item_card_service_spot, this);
        setOnClickListener(new View.OnClickListener() { // from class: s9.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s.H(this.a, context, view);
            }
        });
    }
}
