package p063v9;

import T7.h;
import U7.C1952v;
import U7.I;
import U7.P0;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import g8.a;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p079za.k;

/* JADX INFO: compiled from: GreetingListItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010!R\u001b\u0010%\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010!R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0016\u001a\u0004\b(\u0010)R\u001b\u0010-\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0016\u001a\u0004\b,\u0010!R\u001b\u00100\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u0016\u001a\u0004\b/\u0010!R*\u00104\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00068"}, d2 = {"Lv9/f;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "greeting", "Lg8/a;", "openState", "statusMaxLinesIntRes", "", "isPhotoSnap", "Lza/G;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;Lg8/a;IZ)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "Lza/k;", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "getFacilityIcon", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIcon", "Landroid/widget/TextView;", "c", "getTitle", "()Landroid/widget/TextView;", "title", "d", "getTextSpetialTicketingStatus", "textSpetialTicketingStatus", "Landroid/widget/ImageView;", "e", "getIconSpetialTicketingStatus", "()Landroid/widget/ImageView;", "iconSpetialTicketingStatus", "f", "getOperation", "operation", "g", "getStandByTime", "standByTime", "value", "h", "Z", "isShowDivider", "()Z", "setShowDivider", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class f extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final k container;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k facilityIcon;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final k textSpetialTicketingStatus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final k iconSpetialTicketingStatus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final k operation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final k standByTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isShowDivider;

    public /* synthetic */ f(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ void c(f fVar, Greeting greeting, a aVar, int i, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        fVar.b(greeting, aVar, i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(f fVar, Greeting greeting, boolean z, View view) {
        DetailActivity.Companion companion = DetailActivity.INSTANCE;
        Context context = fVar.getContext();
        C1346t.e(context, "getContext(...)");
        q1.w(fVar, DetailActivity.Companion.b(companion, context, greeting.getId(), h.d, z, null, false, false, n.e.b, 112, null), 1025);
    }

    private final ConstraintLayout getContainer() {
        return (ConstraintLayout) this.container.getValue();
    }

    private final FacilityIconView getFacilityIcon() {
        return (FacilityIconView) this.facilityIcon.getValue();
    }

    private final ImageView getIconSpetialTicketingStatus() {
        return (ImageView) this.iconSpetialTicketingStatus.getValue();
    }

    private final TextView getOperation() {
        return (TextView) this.operation.getValue();
    }

    private final TextView getStandByTime() {
        return (TextView) this.standByTime.getValue();
    }

    private final TextView getTextSpetialTicketingStatus() {
        return (TextView) this.textSpetialTicketingStatus.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.title.getValue();
    }

    public final void b(final Greeting greeting, a openState, int statusMaxLinesIntRes, final boolean isPhotoSnap) {
        C1346t.f(greeting, "greeting");
        C1346t.f(openState, "openState");
        boolean zM = C1952v.m(greeting, openState);
        getFacilityIcon().J(greeting.mh(), greeting.K6(), C1952v.i(greeting));
        getTitle().setText(greeting.getName());
        if (isPhotoSnap) {
            TextView textSpetialTicketingStatus = getTextSpetialTicketingStatus();
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            d1.j(textSpetialTicketingStatus, I.r(greeting, context, zM));
        } else {
            TextView textSpetialTicketingStatus2 = getTextSpetialTicketingStatus();
            Context context2 = textSpetialTicketingStatus2.getContext();
            C1346t.e(context2, "getContext(...)");
            textSpetialTicketingStatus2.setText(I.s(greeting, context2, zM));
            textSpetialTicketingStatus2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_er_orange, 0, 0, 0);
            CharSequence text = textSpetialTicketingStatus2.getText();
            C1346t.e(text, "getText(...)");
            if (text.length() > 0) {
                int i = R.dimen.size_4_dp;
                Context context3 = textSpetialTicketingStatus2.getContext();
                C1346t.e(context3, "getContext(...)");
                textSpetialTicketingStatus2.setCompoundDrawablePadding(P0.c(i, context3));
            }
            textSpetialTicketingStatus2.setVisibility(greeting.cn() ? 0 : 8);
        }
        getIconSpetialTicketingStatus().setVisibility(isPhotoSnap ? 0 : 8);
        getStandByTime().setVisibility(8);
        getOperation().setVisibility(8);
        d dVar = new d();
        dVar.g(getContainer());
        dVar.i(getTextSpetialTicketingStatus().getId(), 4, getStandByTime().getId(), 3);
        dVar.c(getContainer());
        if (zM) {
            TextView standByTime = getStandByTime();
            Context context4 = getContext();
            C1346t.e(context4, "getContext(...)");
            d1.j(standByTime, I.h(greeting, context4, true));
            getStandByTime().setMaxLines(Integer.MAX_VALUE);
            if (getStandByTime().getVisibility() != 0) {
                dVar.i(getTextSpetialTicketingStatus().getId(), 4, getOperation().getId(), 3);
                dVar.c(getContainer());
                d1.j(getOperation(), I.j(greeting, true, null, 2, null));
                getOperation().setMaxLines(getResources().getInteger(statusMaxLinesIntRes));
            }
        }
        setOnClickListener(new View.OnClickListener() { // from class: v9.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.d(this.a, greeting, isPhotoSnap, view);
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
    public f(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.container = C1287j.e(this, R.id.container);
        this.facilityIcon = C1287j.e(this, R.id.facility_icon);
        this.title = C1287j.e(this, R.id.title);
        this.textSpetialTicketingStatus = C1287j.e(this, R.id.text_special_ticketing_status);
        this.iconSpetialTicketingStatus = C1287j.e(this, R.id.icon_special_ticketing_status);
        this.operation = C1287j.e(this, R.id.operation);
        this.standByTime = C1287j.e(this, R.id.stand_by_time);
        this.isShowDivider = true;
        View.inflate(context, R.layout.list_item_greeting, this);
    }
}
