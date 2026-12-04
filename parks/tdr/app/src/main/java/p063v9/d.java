package p063v9;

import T7.h;
import U7.C1944r;
import U7.C1952v;
import U7.P0;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import g8.a;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p079za.k;

/* JADX INFO: compiled from: EntertainmentListItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010#\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u001fR\u001b\u0010&\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010\u001fR\u001b\u0010)\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0014\u001a\u0004\b(\u0010\u001fR*\u0010.\u001a\u00020*2\u0006\u0010+\u001a\u00020*8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"Lv9/d;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "Lg8/a;", "openState", "statusMaxLinesIntRes", "Lza/G;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Lg8/a;I)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "Lza/k;", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "getFacilityIcon", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIcon", "Landroid/widget/TextView;", "c", "getTitle", "()Landroid/widget/TextView;", "title", "d", "getSpecialMention", "specialMention", "e", "getStatus", "status", "f", "getPremierAccessStatus", "premierAccessStatus", "", "value", "g", "Z", "isShowDivider", "()Z", "setShowDivider", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class d extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final k container;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k facilityIcon;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final k specialMention;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final k status;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final k premierAccessStatus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean isShowDivider;

    public /* synthetic */ d(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(d dVar, Entertainment entertainment, View view) {
        DetailActivity.Companion companion = DetailActivity.INSTANCE;
        Context context = dVar.getContext();
        C1346t.e(context, "getContext(...)");
        q1.w(dVar, DetailActivity.Companion.b(companion, context, entertainment.getId(), h.c, false, null, false, false, n.e.b, 120, null), 1009);
    }

    private final ConstraintLayout getContainer() {
        return (ConstraintLayout) this.container.getValue();
    }

    private final FacilityIconView getFacilityIcon() {
        return (FacilityIconView) this.facilityIcon.getValue();
    }

    private final TextView getPremierAccessStatus() {
        return (TextView) this.premierAccessStatus.getValue();
    }

    private final TextView getSpecialMention() {
        return (TextView) this.specialMention.getValue();
    }

    private final TextView getStatus() {
        return (TextView) this.status.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.title.getValue();
    }

    public final void b(final Entertainment entertainment, a openState, int statusMaxLinesIntRes) {
        C1346t.f(entertainment, "entertainment");
        C1346t.f(openState, "openState");
        boolean zM = C1952v.m(entertainment, openState);
        getFacilityIcon().J(entertainment.mh(), entertainment.K6(), C1952v.i(entertainment));
        getTitle().setText(entertainment.getName());
        TextView specialMention = getSpecialMention();
        specialMention.setCompoundDrawables(null, null, null, null);
        Context context = specialMention.getContext();
        C1346t.e(context, "getContext(...)");
        specialMention.setText(C1944r.w(entertainment, context));
        if (entertainment.dn()) {
            specialMention.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_er_orange, 0, 0, 0);
            CharSequence text = specialMention.getText();
            C1346t.e(text, "getText(...)");
            if (text.length() > 0) {
                int i = R.dimen.size_4_dp;
                Context context2 = specialMention.getContext();
                C1346t.e(context2, "getContext(...)");
                specialMention.setCompoundDrawablePadding(P0.c(i, context2));
            }
        }
        specialMention.setVisibility(entertainment.mn() || entertainment.dn() ? 0 : 8);
        TextView premierAccessStatus = getPremierAccessStatus();
        Context context3 = premierAccessStatus.getContext();
        C1346t.e(context3, "getContext(...)");
        premierAccessStatus.setText(C1944r.s(entertainment, context3, zM));
        premierAccessStatus.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_dpa_orange, 0, 0, 0);
        CharSequence text2 = premierAccessStatus.getText();
        C1346t.e(text2, "getText(...)");
        if (text2.length() > 0) {
            int i2 = R.dimen.size_4_dp;
            Context context4 = premierAccessStatus.getContext();
            C1346t.e(context4, "getContext(...)");
            premierAccessStatus.setCompoundDrawablePadding(P0.c(i2, context4));
        }
        premierAccessStatus.setVisibility(entertainment.ln() && !entertainment.mn() ? 0 : 8);
        Context context5 = getContext();
        C1346t.e(context5, "getContext(...)");
        d1.j(getStatus(), C1944r.i(entertainment, context5, zM));
        getStatus().setMaxLines(getContext().getResources().getInteger(statusMaxLinesIntRes));
        setOnClickListener(new View.OnClickListener() { // from class: v9.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.c(this.a, entertainment, view);
            }
        });
    }

    public final void setShowDivider(boolean z) {
        if (this.isShowDivider == z) {
            return;
        }
        this.isShowDivider = z;
        if (z) {
            getContainer().setBackgroundResource(R.drawable.divider_line);
            return;
        }
        ConstraintLayout container = getContainer();
        int i = R.color.w1;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        container.setBackgroundColor(P0.a(i, context));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.container = C1287j.e(this, R.id.container);
        this.facilityIcon = C1287j.e(this, R.id.facility_icon);
        this.title = C1287j.e(this, R.id.title);
        this.specialMention = C1287j.e(this, R.id.special_mention);
        this.status = C1287j.e(this, R.id.status);
        this.premierAccessStatus = C1287j.e(this, R.id.premier_access_status);
        this.isShowDivider = true;
        View.inflate(context, R.layout.list_item_entertainment, this);
    }
}
