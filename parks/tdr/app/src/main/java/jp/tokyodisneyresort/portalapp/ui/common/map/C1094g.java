package jp.tokyodisneyresort.portalapp.ui.common.map;

import O7.E0;
import O7.L;
import O7.N;
import O7.O;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOperatingV5;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/g;", "", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1094g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/g$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;", "Ljava/util/Date;", "targetDate", "", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;Ljava/util/Date;)Ljava/util/List;", "d", "", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;Ljava/util/Date;)Ljava/lang/Boolean;", "Lg8/a;", "openState", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h;", "c", "(Lg8/a;Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/ui/common/map/h;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class C0094a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[L.values().length];
                try {
                    iArr[L.b.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        private final List<RestaurantOperatingV5> a(RestaurantConditionV5 restaurantConditionV5, Date date) {
            W wDn = restaurantConditionV5.dn();
            ArrayList arrayList = new ArrayList();
            for (Object obj : wDn) {
                RestaurantOperatingV5 restaurantOperatingV5 = (RestaurantOperatingV5) obj;
                if (date.before(restaurantOperatingV5.Zm()) || restaurantOperatingV5.gn()) {
                    if (restaurantOperatingV5.an() != L.d) {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        }

        private final Boolean b(RestaurantConditionV5 restaurantConditionV5, Date date) {
            Object next;
            Iterator it = restaurantConditionV5.dn().iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Date dateFn = ((RestaurantOperatingV5) next).fn();
                    do {
                        Object next2 = it.next();
                        Date dateFn2 = ((RestaurantOperatingV5) next2).fn();
                        if (dateFn.compareTo(dateFn2) > 0) {
                            next = next2;
                            dateFn = dateFn2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            RestaurantOperatingV5 restaurantOperatingV5 = (RestaurantOperatingV5) next;
            if (restaurantOperatingV5 != null) {
                return Boolean.valueOf(date.after(restaurantOperatingV5.fn()));
            }
            return null;
        }

        private final List<RestaurantOperatingV5> d(RestaurantConditionV5 restaurantConditionV5, Date date) {
            W wDn = restaurantConditionV5.dn();
            ArrayList arrayList = new ArrayList();
            for (Object obj : wDn) {
                RestaurantOperatingV5 restaurantOperatingV5 = (RestaurantOperatingV5) obj;
                if ((!date.before(restaurantOperatingV5.Zm()) && !restaurantOperatingV5.gn()) || restaurantOperatingV5.an() == L.d) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final AbstractC1095h c(g8.a openState, Restaurant restaurant, Date targetDate) {
            C1346t.f(openState, "openState");
            C1346t.f(restaurant, "restaurant");
            C1346t.f(targetDate, "targetDate");
            RestaurantConditionV5 restaurantConditionV5Bn = restaurant.bn();
            if (restaurantConditionV5Bn == null) {
                return AbstractC1095h.b.a;
            }
            List<RestaurantOperatingV5> listA = a(restaurantConditionV5Bn, targetDate);
            N nK6 = N.d;
            Area areaWm = restaurant.wm();
            boolean z = false;
            Object next = null;
            if (!(areaWm != null ? C1346t.a(areaWm.an(), Boolean.TRUE) : false)) {
                nK6 = null;
            }
            if (nK6 == null) {
                nK6 = restaurant.K6();
            }
            if (!openState.d(nK6)) {
                return AbstractC1095h.b.a;
            }
            if (restaurantConditionV5Bn.Zm() == O7.o.b) {
                return AbstractC1095h.b.a;
            }
            if (restaurant.qn()) {
                return (!C1346t.a(b(restaurantConditionV5Bn, targetDate), Boolean.TRUE) || listA.isEmpty()) ? AbstractC1095h.b.a : AbstractC1095h.f.a;
            }
            if (listA.isEmpty()) {
                Iterator<T> it = d(restaurantConditionV5Bn, targetDate).iterator();
                boolean z2 = false;
                Object obj = null;
                while (true) {
                    if (!it.hasNext()) {
                        if (!z2) {
                            break;
                        }
                        next = obj;
                        break;
                    }
                    Object next2 = it.next();
                    RestaurantOperatingV5 restaurantOperatingV5 = (RestaurantOperatingV5) next2;
                    if (targetDate.after(restaurantOperatingV5.fn()) && (restaurantOperatingV5.Zm().after(targetDate) || restaurantOperatingV5.gn())) {
                        if (z2) {
                            break;
                        }
                        obj = next2;
                        z2 = true;
                    }
                }
                RestaurantOperatingV5 restaurantOperatingV6 = (RestaurantOperatingV5) next;
                if (restaurantOperatingV6 != null) {
                    return (restaurantOperatingV6.dn() == null || restaurantOperatingV6.dn() == O.h || restaurantOperatingV6.dn() == O.f) ? AbstractC1095h.b.a : AbstractC1095h.c.a;
                }
                return AbstractC1095h.b.a;
            }
            Iterator<T> it2 = listA.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    Date dateZm = ((RestaurantOperatingV5) next).Zm();
                    do {
                        Object next3 = it2.next();
                        Date dateZm2 = ((RestaurantOperatingV5) next3).Zm();
                        if (dateZm.compareTo(dateZm2) > 0) {
                            next = next3;
                            dateZm = dateZm2;
                        }
                    } while (it2.hasNext());
                }
            }
            RestaurantOperatingV5 restaurantOperatingV7 = (RestaurantOperatingV5) next;
            if (restaurantOperatingV7 == null) {
                com.google.firebase.crashlytics.a.a().d(new Exception(p032kotlin.jvm.internal.O.b(Companion.class).getSimpleName() + " - operating is empty."));
                return AbstractC1095h.b.a;
            }
            L lAn = restaurantOperatingV7.an();
            if ((lAn == null ? -1 : C0094a.a[lAn.ordinal()]) == 1) {
                return openState.b(restaurant.K6()) ? AbstractC1095h.b.a : new AbstractC1095h.CurtainTime(restaurantOperatingV7);
            }
            if (targetDate.after(restaurantOperatingV7.fn()) && (restaurantOperatingV7.Zm().after(targetDate) || restaurantOperatingV7.gn())) {
                z = true;
            }
            if (!z) {
                return (restaurantConditionV5Bn.gn() != E0.b || (restaurantConditionV5Bn.in() == null && restaurantConditionV5Bn.jn() == null)) ? AbstractC1095h.e.a : new AbstractC1095h.StandbyTime(restaurantConditionV5Bn.jn(), restaurantConditionV5Bn.in());
            }
            if (restaurantOperatingV7.dn() == null || restaurantOperatingV7.dn() == O.h || restaurantOperatingV7.dn() == O.f) {
                return (restaurantConditionV5Bn.gn() != E0.b || (restaurantConditionV5Bn.in() == null && restaurantConditionV5Bn.jn() == null)) ? AbstractC1095h.e.a : new AbstractC1095h.StandbyTime(restaurantConditionV5Bn.jn(), restaurantConditionV5Bn.in());
            }
            return AbstractC1095h.f.a;
        }

        private Companion() {
        }
    }
}
