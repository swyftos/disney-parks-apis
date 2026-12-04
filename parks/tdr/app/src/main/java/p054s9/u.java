package p054s9;

import T7.h;
import U7.C1952v;
import U7.V0;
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
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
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

/* JADX INFO: compiled from: ShopCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010 \u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u001cR\u001b\u0010#\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010\u001cR\u001b\u0010&\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\u001cR\u001b\u0010)\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0015\u001a\u0004\b(\u0010\u001cR\u001b\u0010-\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0015\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Ls9/u;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "shop", "Lg8/a;", "openState", "", "isSnapPhoto", "Lza/G;", "H", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;Lg8/a;Z)V", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "y", "Lza/k;", "getFacilityIcon", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIcon", "Landroid/widget/TextView;", "z", "getTitle", "()Landroid/widget/TextView;", "title", "A", "getCategory", "category", "B", "getSpecialMention", "specialMention", "C", "getStatusMessage", "statusMessage", "D", "getStandByTime", "standByTime", "E", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class u extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final k category;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final k specialMention;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final k statusMessage;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final k standByTime;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final k container;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final k facilityIcon;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final k title;

    public /* synthetic */ u(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void I(u uVar, Shop shop, boolean z, View view) {
        Context context = uVar.getContext();
        C1346t.d(context, "null cannot be cast to non-null type android.app.Activity");
        b bVarA = b.a((Activity) context, new d[]{new d(uVar.getFacilityIcon().getIconContainer(), "image")});
        C1346t.e(bVarA, "makeSceneTransitionAnimation(...)");
        DetailActivity.Companion companion = DetailActivity.INSTANCE;
        Context context2 = uVar.getContext();
        C1346t.e(context2, "getContext(...)");
        q1.y(uVar, DetailActivity.Companion.b(companion, context2, shop.getId(), h.f, z, null, false, false, new n.None(0, 1, null), 112, null), 1009, bVarA);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(final Shop shop, a openState, final boolean isSnapPhoto) {
        C1346t.f(shop, "shop");
        C1346t.f(openState, "openState");
        getFacilityIcon().J(shop.mh(), shop.K6(), C1952v.i(shop));
        getTitle().setText(shop.getName());
        TextView category = getCategory();
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        d1.j(category, V0.e(shop, context));
        boolean zM = C1952v.m(shop, openState);
        getStandByTime().setVisibility(8);
        getStatusMessage().setVisibility(8);
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.g(getContainer());
        dVar.i(getCategory().getId(), 4, getStandByTime().getId(), 3);
        dVar.c(getContainer());
        boolean z = true;
        if (zM) {
            TextView standByTime = getStandByTime();
            Context context2 = getContext();
            C1346t.e(context2, "getContext(...)");
            d1.j(standByTime, V0.k(shop, context2, true));
            if (getStandByTime().getVisibility() != 0) {
                dVar.i(getCategory().getId(), 4, getStatusMessage().getId(), 3);
                dVar.c(getContainer());
                d1.j(getStatusMessage(), V0.m(shop, true, null, 2, null));
            }
        }
        if (isSnapPhoto) {
            TextView specialMention = getSpecialMention();
            specialMention.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_photo_spot_03, 0, 0, 0);
            Context context3 = specialMention.getContext();
            C1346t.e(context3, "getContext(...)");
            specialMention.setCompoundDrawablePadding((int) r.c(context3, 4));
            Context context4 = specialMention.getContext();
            C1346t.e(context4, "getContext(...)");
            d1.j(specialMention, V0.t(shop, context4, zM));
        } else {
            TextView specialMention2 = getSpecialMention();
            if (!shop.nn() && shop.pn()) {
                specialMention2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_sbp_orange, 0, 0, 0);
                Context context5 = specialMention2.getContext();
                C1346t.e(context5, "getContext(...)");
                specialMention2.setCompoundDrawablePadding((int) r.c(context5, 4));
            }
            Context context6 = specialMention2.getContext();
            C1346t.e(context6, "getContext(...)");
            specialMention2.setText(V0.u(shop, context6, zM));
            if (!shop.nn() && !shop.pn()) {
                z = false;
            }
            specialMention2.setVisibility(z ? 0 : 8);
        }
        setOnClickListener(new View.OnClickListener() { // from class: s9.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u.I(this.a, shop, isSnapPhoto, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public u(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.facilityIcon = C1287j.e(this, R.id.facility_icon);
        this.title = C1287j.e(this, R.id.title);
        this.category = C1287j.e(this, R.id.category);
        this.specialMention = C1287j.e(this, R.id.special_mention);
        this.statusMessage = C1287j.e(this, R.id.status);
        this.standByTime = C1287j.e(this, R.id.stand_by_time);
        this.container = C1287j.e(this, R.id.container);
        View.inflate(context, R.layout.list_item_card_shop, this);
    }
}
