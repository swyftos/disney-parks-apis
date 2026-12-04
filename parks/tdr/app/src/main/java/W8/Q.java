package W8;

import U7.C1911O0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: EntryRequestConflictReservationView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001c\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001d"}, d2 = {"LW8/Q;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LP7/e;", "data", "Lza/G;", "setReservationData", "(LP7/e;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "y", "Lza/k;", "getFacilityIconView", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIconView", "Landroid/widget/TextView;", "z", "getTitleTextView", "()Landroid/widget/TextView;", "titleTextView", "A", "getStartTimeText", "startTimeText", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class Q extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final p079za.k startTimeText;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final p079za.k facilityIconView;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final p079za.k titleTextView;

    public /* synthetic */ Q(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final FacilityIconView getFacilityIconView() {
        return (FacilityIconView) this.facilityIconView.getValue();
    }

    private final TextView getStartTimeText() {
        return (TextView) this.startTimeText.getValue();
    }

    private final TextView getTitleTextView() {
        return (TextView) this.titleTextView.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setReservationData(P7.e data) {
        C1346t.f(data, "data");
        getFacilityIconView().J(C1911O0.N(data), C1911O0.F(data), C1911O0.C(data));
        U7.d1.j(getTitleTextView(), C1911O0.I(data));
        TextView startTimeText = getStartTimeText();
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        U7.d1.j(startTimeText, C1911O0.L(data, context, true));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Q(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.facilityIconView = C1287j.e(this, R.id.facility_icon);
        this.titleTextView = C1287j.e(this, R.id.text_title);
        this.startTimeText = C1287j.e(this, R.id.start_time);
        View.inflate(context, R.layout.custom_conflict_reservation, this);
    }
}
