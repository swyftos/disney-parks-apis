package p045p9;

import T7.h;
import U7.C1952v;
import U7.P0;
import U7.V0;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import g8.a;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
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

/* JADX INFO: compiled from: ShopListItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\"R\u001b\u0010&\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\"R\u001b\u0010)\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010\"R\u001b\u0010,\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0017\u001a\u0004\b+\u0010\"R\u001b\u0010/\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0017\u001a\u0004\b.\u0010\"R*\u00103\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00067"}, d2 = {"Lp9/P;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "shop", "Lg8/a;", "openState", "categoryMaxLinesIntRes", "statusMaxLinesIntRes", "", "isSnapPhoto", "Lza/G;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;Lg8/a;IIZ)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "Lza/k;", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "getFacilityIcon", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIcon", "Landroid/widget/TextView;", "c", "getTitle", "()Landroid/widget/TextView;", "title", "d", "getCategory", "category", "e", "getSpecialMention", "specialMention", "f", "getStatusMessage", "statusMessage", "g", "getStandByTime", "standByTime", "value", "h", "Z", "isShowDivider", "()Z", "setShowDivider", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class P extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final k container;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k facilityIcon;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final k category;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final k specialMention;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final k statusMessage;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final k standByTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isShowDivider;

    public /* synthetic */ P(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(P p, Shop shop, boolean z, View view) {
        DetailActivity.Companion companion = DetailActivity.INSTANCE;
        Context context = p.getContext();
        C1346t.e(context, "getContext(...)");
        q1.w(p, DetailActivity.Companion.b(companion, context, shop.getId(), h.f, z, null, false, false, n.e.b, 112, null), 1009);
    }

    private final TextView getCategory() {
        return (TextView) this.category.getValue();
    }

    private final ConstraintLayout getContainer() {
        return (ConstraintLayout) this.container.getValue();
    }

    private final FacilityIconView getFacilityIcon() {
        return (FacilityIconView) this.facilityIcon.getValue();
    }

    private final TextView getSpecialMention() {
        return (TextView) this.specialMention.getValue();
    }

    private final TextView getStandByTime() {
        return (TextView) this.standByTime.getValue();
    }

    private final TextView getStatusMessage() {
        return (TextView) this.statusMessage.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.title.getValue();
    }

    public final void b(final Shop shop, a openState, int categoryMaxLinesIntRes, int statusMaxLinesIntRes, final boolean isSnapPhoto) {
        C1346t.f(shop, "shop");
        C1346t.f(openState, "openState");
        boolean zM = C1952v.m(shop, openState);
        getFacilityIcon().J(shop.mh(), shop.K6(), C1952v.i(shop));
        getTitle().setText(shop.getName());
        TextView category = getCategory();
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        d1.j(category, V0.e(shop, context));
        getCategory().setMaxLines(getContext().getResources().getInteger(categoryMaxLinesIntRes));
        if (isSnapPhoto) {
            TextView specialMention = getSpecialMention();
            specialMention.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_photo_spot_03, 0, 0, 0);
            Context context2 = specialMention.getContext();
            C1346t.e(context2, "getContext(...)");
            specialMention.setCompoundDrawablePadding((int) r.c(context2, 4));
            Context context3 = specialMention.getContext();
            C1346t.e(context3, "getContext(...)");
            d1.j(specialMention, V0.t(shop, context3, zM));
        } else {
            TextView specialMention2 = getSpecialMention();
            if (shop.nn() || !shop.pn()) {
                specialMention2.setCompoundDrawables(null, null, null, null);
            } else {
                specialMention2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_sbp_orange, 0, 0, 0);
                Context context4 = specialMention2.getContext();
                C1346t.e(context4, "getContext(...)");
                specialMention2.setCompoundDrawablePadding((int) r.c(context4, 4));
            }
            Context context5 = specialMention2.getContext();
            C1346t.e(context5, "getContext(...)");
            specialMention2.setText(V0.u(shop, context5, zM));
            specialMention2.setVisibility(shop.nn() || shop.pn() ? 0 : 8);
        }
        getStandByTime().setVisibility(8);
        getStatusMessage().setVisibility(8);
        d dVar = new d();
        dVar.g(getContainer());
        dVar.i(getCategory().getId(), 4, getStandByTime().getId(), 3);
        dVar.c(getContainer());
        if (zM) {
            TextView standByTime = getStandByTime();
            Context context6 = getContext();
            C1346t.e(context6, "getContext(...)");
            d1.j(standByTime, V0.k(shop, context6, true));
            getStandByTime().setMaxLines(Integer.MAX_VALUE);
            if (getStandByTime().getVisibility() != 0) {
                dVar.i(getCategory().getId(), 4, getStatusMessage().getId(), 3);
                dVar.c(getContainer());
                d1.j(getStatusMessage(), V0.m(shop, true, null, 2, null));
                getStatusMessage().setMaxLines(getContext().getResources().getInteger(statusMaxLinesIntRes));
            }
        }
        setOnClickListener(new View.OnClickListener() { // from class: p9.O
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                P.c(this.a, shop, isSnapPhoto, view);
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
    public P(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.container = C1287j.e(this, R.id.container);
        this.facilityIcon = C1287j.e(this, R.id.facility_icon);
        this.title = C1287j.e(this, R.id.title);
        this.category = C1287j.e(this, R.id.category);
        this.specialMention = C1287j.e(this, R.id.special_mention);
        this.statusMessage = C1287j.e(this, R.id.status);
        this.standByTime = C1287j.e(this, R.id.stand_by_time);
        this.isShowDivider = true;
        View.inflate(context, R.layout.list_item_shop, this);
    }
}
