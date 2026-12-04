package jp.tokyodisneyresort.portalapp.ui.reservationdetails;

import U7.C1908E0;
import U7.q1;
import U7.r1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import io.realm.W;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOption;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.T2;

/* JADX INFO: compiled from: RestaurantReservationDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/z;", "Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/f;", "Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LP7/e;", "reservation", "Lza/G;", "k", "(LP7/e;)V", "Lx7/T2;", "m", "Lx7/T2;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class z extends f implements t {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final T2 binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ Restaurant a;
        final /* synthetic */ z b;

        public a(Restaurant restaurant, z zVar) {
            this.a = restaurant;
            this.b = zVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strGn;
            Restaurant restaurant = this.a;
            if (restaurant == null || (strGn = restaurant.gn()) == null) {
                return;
            }
            z zVar = this.b;
            WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
            Context context = zVar.getContext();
            C1346t.e(context, "getContext(...)");
            q1.v(zVar, WebViewActivity.Companion.b(companion, context, strGn, true, null, 8, null));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((RestaurantOption) t).N9()), Long.valueOf(((RestaurantOption) t2).N9()));
        }
    }

    public /* synthetic */ z(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.reservationdetails.f
    public void k(P7.e reservation) {
        String strZm;
        C1346t.f(reservation, "reservation");
        RestaurantReservationV2 restaurantReservationV2 = (RestaurantReservationV2) reservation;
        P7.a aVarKn = restaurantReservationV2.kn();
        if (aVarKn != null) {
            this.binding.D.setFacility(aVarKn);
            Button buttonMenu = this.binding.y;
            C1346t.e(buttonMenu, "buttonMenu");
            String strGn = aVarKn.gn();
            buttonMenu.setVisibility(strGn == null || Ua.s.i0(strGn) ? 8 : 0);
        }
        this.binding.D.setName(restaurantReservationV2.gn());
        Button buttonMap = this.binding.x;
        C1346t.e(buttonMap, "buttonMap");
        buttonMap.setVisibility(C1908E0.b(restaurantReservationV2) ? 0 : 8);
        Button buttonMenu2 = this.binding.y;
        C1346t.e(buttonMenu2, "buttonMenu");
        buttonMenu2.setOnClickListener(new a(aVarKn, this));
        Button buttonReservation = this.binding.z;
        C1346t.e(buttonReservation, "buttonReservation");
        q(this, buttonReservation, restaurantReservationV2);
        LinearLayout menuButtonContainer = this.binding.C;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        r1.b(menuButtonContainer);
        LinearLayout explanationItem = this.binding.B;
        C1346t.e(explanationItem, "explanationItem");
        e(restaurantReservationV2, explanationItem);
        Integer numZm = restaurantReservationV2.Zm();
        Integer numDn = restaurantReservationV2.dn();
        W wCn = restaurantReservationV2.cn();
        ArrayList arrayList = new ArrayList(C1321q.v(wCn, 10));
        Iterator it = wCn.iterator();
        while (it.hasNext()) {
            arrayList.add(((RealmString) it.next()).Zm());
        }
        LinearLayout explanationItem2 = this.binding.B;
        C1346t.e(explanationItem2, "explanationItem");
        g(numZm, numDn, arrayList, explanationItem2);
        String strIn = restaurantReservationV2.in();
        if (strIn != null) {
            if (strIn.length() <= 0) {
                strIn = null;
            }
            if (strIn != null) {
                LinearLayout linearLayout = this.binding.B;
                Context context = getContext();
                C1346t.e(context, "getContext(...)");
                linearLayout.addView(new ReservationExplanationItemView(context, R.string.label_reservation_detail_representative_name, strIn));
            }
        }
        Integer numPn = restaurantReservationV2.pn();
        Integer numMn = restaurantReservationV2.mn();
        LinearLayout explanationItem3 = this.binding.B;
        C1346t.e(explanationItem3, "explanationItem");
        f.i(this, numPn, numMn, 0, explanationItem3, 4, null);
        List listT0 = C1321q.T0(restaurantReservationV2.fn(), new b());
        ArrayList arrayList2 = new ArrayList(C1321q.v(listT0, 10));
        Iterator it2 = listT0.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((RestaurantOption) it2.next()).getName());
        }
        LinearLayout explanationItem4 = this.binding.B;
        C1346t.e(explanationItem4, "explanationItem");
        f(arrayList2, explanationItem4);
        if (aVarKn == null || (strZm = aVarKn.Zm()) == null) {
            return;
        }
        getGaTracker().Y("Reserve_Detail_Restaurant_", strZm);
    }

    public void q(View view, Button button, P7.e eVar) {
        t.a.a(this, view, button, eVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_reservation_restaurant_detail, this, true);
    }
}
