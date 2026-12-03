package p054s9;

import T7.h;
import U7.C1944r;
import U7.C1952v;
import U7.P0;
import U7.d1;
import U7.q1;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.b;
import g8.a;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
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

/* JADX INFO: compiled from: EntertainmentCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u001aR\u001b\u0010!\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u001aR\u001b\u0010$\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u001a¨\u0006%"}, d2 = {"Ls9/g;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "Lg8/a;", "openState", "Lza/G;", "H", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Lg8/a;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "y", "Lza/k;", "getFacilityIcon", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIcon", "Landroid/widget/TextView;", "z", "getTitle", "()Landroid/widget/TextView;", "title", "A", "getSpecialMention", "specialMention", "B", "getStatus", "status", "C", "getPremierAccessStatus", "premierAccessStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class g extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final k specialMention;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final k status;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final k premierAccessStatus;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final k facilityIcon;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final k title;

    public /* synthetic */ g(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void I(g gVar, Entertainment entertainment, View view) {
        Context context = gVar.getContext();
        C1346t.d(context, "null cannot be cast to non-null type android.app.Activity");
        b bVarA = b.a((Activity) context, new d[]{new d(gVar.getFacilityIcon().getIconContainer(), "image")});
        C1346t.e(bVarA, "makeSceneTransitionAnimation(...)");
        DetailActivity.Companion companion = DetailActivity.INSTANCE;
        Context context2 = gVar.getContext();
        C1346t.e(context2, "getContext(...)");
        q1.y(gVar, DetailActivity.Companion.b(companion, context2, entertainment.getId(), h.c, false, null, false, false, new n.None(0, 1, null), 120, null), 1009, bVarA);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(final Entertainment entertainment, a openState) {
        C1346t.f(entertainment, "entertainment");
        C1346t.f(openState, "openState");
        boolean zM = C1952v.m(entertainment, openState);
        getFacilityIcon().J(entertainment.mh(), entertainment.K6(), C1952v.i(entertainment));
        getTitle().setText(entertainment.getName());
        TextView specialMention = getSpecialMention();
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
        premierAccessStatus.setVisibility(!entertainment.mn() && entertainment.ln() ? 0 : 8);
        TextView status = getStatus();
        Context context5 = getContext();
        C1346t.e(context5, "getContext(...)");
        d1.j(status, C1944r.i(entertainment, context5, zM));
        setOnClickListener(new View.OnClickListener() { // from class: s9.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.I(this.a, entertainment, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.facilityIcon = C1287j.e(this, R.id.facility_icon);
        this.title = C1287j.e(this, R.id.title);
        this.specialMention = C1287j.e(this, R.id.special_mention);
        this.status = C1287j.e(this, R.id.status);
        this.premierAccessStatus = C1287j.e(this, R.id.premier_access_status);
        View.inflate(context, R.layout.list_item_card_entertainment, this);
    }
}
