package V8;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.id.android.Guest;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: EntryRequestConflictReservationView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001c\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001d"}, d2 = {"LV8/Q;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LM7/e;", Guest.DATA, "Lza/G;", "setReservationData", "(LM7/e;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "y", "Lza/k;", "getFacilityIconView", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIconView", "Landroid/widget/TextView;", "z", "getTitleTextView", "()Landroid/widget/TextView;", "titleTextView", "A", "getStartTimeText", "startTimeText", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Q extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final p337za.k startTimeText;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final p337za.k facilityIconView;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final p337za.k titleTextView;

    public /* synthetic */ Q(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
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

    public final void setReservationData(M7.e data) {
        C4448t.f(data, "data");
        getFacilityIconView().K(p311xa.Q0.N(data), p311xa.Q0.F(data), p311xa.Q0.C(data));
        p311xa.f1.j(getTitleTextView(), p311xa.Q0.I(data));
        TextView startTimeText = getStartTimeText();
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        p311xa.f1.j(startTimeText, p311xa.Q0.L(data, context, true));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.facilityIconView = C4382l.e(this, R$id.facility_icon);
        this.titleTextView = C4382l.e(this, R$id.text_title);
        this.startTimeText = C4382l.e(this, R$id.start_time);
        View.inflate(context, R$layout.custom_conflict_reservation, this);
    }
}
