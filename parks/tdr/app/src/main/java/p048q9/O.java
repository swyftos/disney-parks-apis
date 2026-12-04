package p048q9;

import T7.h;
import U7.C1952v;
import U7.P0;
import U7.R0;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import g8.a;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.r;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p079za.k;

/* JADX INFO: compiled from: RestaurantListItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001c\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010 R\u001b\u0010$\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010 R\u001b\u0010'\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010 R\u001b\u0010*\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0015\u001a\u0004\b)\u0010 R\u001b\u0010-\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0015\u001a\u0004\b,\u0010 R\u001b\u00100\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u0015\u001a\u0004\b/\u0010 R*\u00105\u001a\u0002012\u0006\u00102\u001a\u0002018\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u00069"}, d2 = {"Lq9/O;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "Lg8/a;", "openState", "menuMaxLinesIntRes", "statusMaxLinesIntRes", "Lza/G;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Lg8/a;II)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "Lza/k;", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "getFacilityIcon", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIcon", "Landroid/widget/TextView;", "c", "getSpecialNotes", "()Landroid/widget/TextView;", "specialNotes", "d", "getTitle", "title", "e", "getMenu", "menu", "f", "getStatus", "status", "g", "getMobileOrderStatus", "mobileOrderStatus", "h", "getStandByTime", "standByTime", "", "value", "i", "Z", "isShowDivider", "()Z", "setShowDivider", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class O extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final k container;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k facilityIcon;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k specialNotes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final k title;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final k menu;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final k status;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final k mobileOrderStatus;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final k standByTime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isShowDivider;

    public /* synthetic */ O(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(O o, Restaurant restaurant, View view) {
        DetailActivity.Companion companion = DetailActivity.INSTANCE;
        Context context = o.getContext();
        C1346t.e(context, "getContext(...)");
        q1.w(o, DetailActivity.Companion.b(companion, context, restaurant.getId(), h.e, false, restaurant.K6(), false, false, n.e.b, 104, null), 1009);
    }

    private final ConstraintLayout getContainer() {
        return (ConstraintLayout) this.container.getValue();
    }

    private final FacilityIconView getFacilityIcon() {
        return (FacilityIconView) this.facilityIcon.getValue();
    }

    private final TextView getMenu() {
        return (TextView) this.menu.getValue();
    }

    private final TextView getMobileOrderStatus() {
        return (TextView) this.mobileOrderStatus.getValue();
    }

    private final TextView getSpecialNotes() {
        return (TextView) this.specialNotes.getValue();
    }

    private final TextView getStandByTime() {
        return (TextView) this.standByTime.getValue();
    }

    private final TextView getStatus() {
        return (TextView) this.status.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.title.getValue();
    }

    public final void b(Restaurant restaurant, a openState, int menuMaxLinesIntRes, int statusMaxLinesIntRes) {
        final Restaurant restaurant2;
        C1346t.f(restaurant, "restaurant");
        C1346t.f(openState, "openState");
        boolean zM = C1952v.m(restaurant, openState);
        getFacilityIcon().J(restaurant.mh(), restaurant.K6(), C1952v.i(restaurant));
        getTitle().setText(restaurant.getName());
        if (restaurant.qn()) {
            getSpecialNotes().setText(R.string.label_reservation_required);
            getSpecialNotes().setCompoundDrawables(null, null, null, null);
            getSpecialNotes().setVisibility(0);
        } else if (restaurant.pn()) {
            getSpecialNotes().setText(R.string.label_target);
            TextView specialNotes = getSpecialNotes();
            int i = R.drawable.icon_ps_01;
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            specialNotes.setCompoundDrawablesWithIntrinsicBounds(P0.b(i, context), (Drawable) null, (Drawable) null, (Drawable) null);
            getSpecialNotes().setVisibility(0);
        } else if (restaurant.sn()) {
            TextView specialNotes2 = getSpecialNotes();
            Context context2 = getContext();
            C1346t.e(context2, "getContext(...)");
            specialNotes2.setText(R0.w(restaurant, context2, zM));
            TextView specialNotes3 = getSpecialNotes();
            int i2 = R.drawable.icon_32_sbp_orange;
            Context context3 = getContext();
            C1346t.e(context3, "getContext(...)");
            specialNotes3.setCompoundDrawablesWithIntrinsicBounds(P0.b(i2, context3), (Drawable) null, (Drawable) null, (Drawable) null);
            TextView specialNotes4 = getSpecialNotes();
            Context context4 = getContext();
            C1346t.e(context4, "getContext(...)");
            specialNotes4.setCompoundDrawablePadding((int) r.c(context4, 4));
            getSpecialNotes().setVisibility(0);
        } else {
            getSpecialNotes().setVisibility(8);
        }
        TextView mobileOrderStatus = getMobileOrderStatus();
        Context context5 = mobileOrderStatus.getContext();
        C1346t.e(context5, "getContext(...)");
        mobileOrderStatus.setText(R0.p(restaurant, context5));
        mobileOrderStatus.setVisibility(R0.t(restaurant) ? 0 : 8);
        TextView menu = getMenu();
        Context context6 = getContext();
        C1346t.e(context6, "getContext(...)");
        String string = getContext().getString(R.string.label_separator);
        C1346t.e(string, "getString(...)");
        d1.j(menu, R0.m(restaurant, context6, string));
        getMenu().setMaxLines(getContext().getResources().getInteger(menuMaxLinesIntRes));
        getStandByTime().setVisibility(8);
        getStatus().setVisibility(8);
        d dVar = new d();
        dVar.g(getContainer());
        dVar.i(getMenu().getId(), 4, getStandByTime().getId(), 3);
        dVar.c(getContainer());
        if (zM) {
            TextView standByTime = getStandByTime();
            Context context7 = getContext();
            C1346t.e(context7, "getContext(...)");
            restaurant2 = restaurant;
            d1.j(standByTime, R0.h(restaurant2, context7, true, null, 4, null));
            getStandByTime().setMaxLines(Integer.MAX_VALUE);
            if (getStandByTime().getVisibility() != 0) {
                dVar.i(getMenu().getId(), 4, getStatus().getId(), 3);
                dVar.c(getContainer());
                TextView status = getStatus();
                Context context8 = getContext();
                C1346t.e(context8, "getContext(...)");
                d1.j(status, R0.l(restaurant2, context8, true));
                getStatus().setMaxLines(getResources().getInteger(statusMaxLinesIntRes));
            }
        } else {
            restaurant2 = restaurant;
        }
        setOnClickListener(new View.OnClickListener() { // from class: q9.N
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                O.c(this.a, restaurant2, view);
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
    public O(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.container = C1287j.e(this, R.id.container);
        this.facilityIcon = C1287j.e(this, R.id.facility_icon);
        this.specialNotes = C1287j.e(this, R.id.special_notes);
        this.title = C1287j.e(this, R.id.title);
        this.menu = C1287j.e(this, R.id.menu);
        this.status = C1287j.e(this, R.id.status);
        this.mobileOrderStatus = C1287j.e(this, R.id.mobile_order_status_text);
        this.standByTime = C1287j.e(this, R.id.stand_by_time);
        this.isShowDivider = true;
        View.inflate(context, R.layout.list_item_restaurant, this);
    }
}
