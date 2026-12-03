package p054s9;

import T7.h;
import U7.C1952v;
import U7.P0;
import U7.R0;
import U7.d1;
import U7.q1;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.b;
import g8.a;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.r;
import m0.d;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p079za.k;

/* JADX INFO: compiled from: RestaurantCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u001aR\u001b\u0010!\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u001aR\u001b\u0010$\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u001aR\u001b\u0010'\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010\u001aR\u001b\u0010*\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0013\u001a\u0004\b)\u0010\u001aR\u001b\u0010.\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0013\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Ls9/q;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "Lg8/a;", "openState", "Lza/G;", "H", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Lg8/a;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "y", "Lza/k;", "getFacilityIcon", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIcon", "Landroid/widget/TextView;", "z", "getSpecialNotes", "()Landroid/widget/TextView;", "specialNotes", "A", "getTitle", "title", "B", "getMenu", "menu", "C", "getStatus", "status", "D", "getMobileOrderStatus", "mobileOrderStatus", "E", "getStandByTime", "standByTime", "F", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class q extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final k title;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final k menu;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final k status;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final k mobileOrderStatus;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final k standByTime;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final k container;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final k facilityIcon;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final k specialNotes;

    public /* synthetic */ q(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void I(q qVar, Restaurant restaurant, View view) {
        Context context = qVar.getContext();
        C1346t.d(context, "null cannot be cast to non-null type android.app.Activity");
        b bVarA = b.a((Activity) context, new d[]{new d(qVar.getFacilityIcon().getIconContainer(), "image")});
        C1346t.e(bVarA, "makeSceneTransitionAnimation(...)");
        DetailActivity.Companion companion = DetailActivity.INSTANCE;
        Context context2 = qVar.getContext();
        C1346t.e(context2, "getContext(...)");
        q1.y(qVar, DetailActivity.Companion.b(companion, context2, restaurant.getId(), h.e, false, restaurant.K6(), false, false, new n.None(0, 1, null), 104, null), 1009, bVarA);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(Restaurant restaurant, a openState) {
        final Restaurant restaurant2;
        C1346t.f(restaurant, "restaurant");
        C1346t.f(openState, "openState");
        boolean zM = C1952v.m(restaurant, openState);
        getFacilityIcon().J(restaurant.mh(), restaurant.K6(), C1952v.i(restaurant));
        getTitle().setText(restaurant.getName());
        if (restaurant.qn()) {
            getSpecialNotes().setText(R.string.label_reservation_required);
            getSpecialNotes().setCompoundDrawables(null, null, null, null);
        } else if (restaurant.pn()) {
            getSpecialNotes().setText(R.string.label_target);
            TextView specialNotes = getSpecialNotes();
            int i = R.drawable.icon_ps_01;
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            specialNotes.setCompoundDrawablesWithIntrinsicBounds(P0.b(i, context), (Drawable) null, (Drawable) null, (Drawable) null);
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
        getStandByTime().setVisibility(8);
        getStatus().setVisibility(8);
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.g(getContainer());
        dVar.i(getMenu().getId(), 4, getStandByTime().getId(), 3);
        dVar.c(getContainer());
        if (zM) {
            TextView standByTime = getStandByTime();
            Context context7 = getContext();
            C1346t.e(context7, "getContext(...)");
            restaurant2 = restaurant;
            d1.j(standByTime, R0.h(restaurant2, context7, true, null, 4, null));
            if (getStandByTime().getVisibility() != 0) {
                dVar.i(getMenu().getId(), 4, getStatus().getId(), 3);
                dVar.c(getContainer());
                TextView status = getStatus();
                Context context8 = getContext();
                C1346t.e(context8, "getContext(...)");
                d1.j(status, R0.l(restaurant2, context8, true));
            }
        } else {
            restaurant2 = restaurant;
        }
        setOnClickListener(new View.OnClickListener() { // from class: s9.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.I(this.a, restaurant2, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public q(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.facilityIcon = C1287j.e(this, R.id.facility_icon);
        this.specialNotes = C1287j.e(this, R.id.special_notes);
        this.title = C1287j.e(this, R.id.title);
        this.menu = C1287j.e(this, R.id.menu);
        this.status = C1287j.e(this, R.id.status);
        this.mobileOrderStatus = C1287j.e(this, R.id.mobile_order_status_text);
        this.standByTime = C1287j.e(this, R.id.stand_by_time);
        this.container = C1287j.e(this, R.id.container);
        View.inflate(context, R.layout.list_item_card_restaurant, this);
    }
}
