package jp.tokyodisneyresort.portalapp.ui.common.map;

import L7.E0;
import L7.EnumC1455o;
import L7.L;
import L7.N;
import L7.O;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOperatingV5;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/g;", "", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4188g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/g$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;", "Ljava/util/Date;", "targetDate", "", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;Ljava/util/Date;)Ljava/util/List;", "d", "", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;Ljava/util/Date;)Ljava/lang/Boolean;", "Lf8/a;", "openState", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h;", "c", "(Lf8/a;Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/ui/common/map/h;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0363a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f43431a;

            static {
                int[] iArr = new int[L.values().length];
                try {
                    iArr[L.PREPARATION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f43431a = iArr;
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private final List<RestaurantOperatingV5> a(RestaurantConditionV5 restaurantConditionV5, Date date) {
            W<RestaurantOperatingV5> wJn = restaurantConditionV5.Jn();
            ArrayList arrayList = new ArrayList();
            for (RestaurantOperatingV5 restaurantOperatingV5 : wJn) {
                RestaurantOperatingV5 restaurantOperatingV6 = restaurantOperatingV5;
                if (date.before(restaurantOperatingV6.Fn()) || restaurantOperatingV6.Mn()) {
                    if (restaurantOperatingV6.Gn() != L.CLOSE_NOTICE) {
                        arrayList.add(restaurantOperatingV5);
                    }
                }
            }
            return arrayList;
        }

        private final Boolean b(RestaurantConditionV5 restaurantConditionV5, Date date) {
            RestaurantOperatingV5 next;
            Iterator<RestaurantOperatingV5> it = restaurantConditionV5.Jn().iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Date dateLn = next.Ln();
                    do {
                        RestaurantOperatingV5 next2 = it.next();
                        Date dateLn2 = next2.Ln();
                        if (dateLn.compareTo(dateLn2) > 0) {
                            next = next2;
                            dateLn = dateLn2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            RestaurantOperatingV5 restaurantOperatingV5 = next;
            if (restaurantOperatingV5 != null) {
                return Boolean.valueOf(date.after(restaurantOperatingV5.Ln()));
            }
            return null;
        }

        private final List<RestaurantOperatingV5> d(RestaurantConditionV5 restaurantConditionV5, Date date) {
            W<RestaurantOperatingV5> wJn = restaurantConditionV5.Jn();
            ArrayList arrayList = new ArrayList();
            for (RestaurantOperatingV5 restaurantOperatingV5 : wJn) {
                RestaurantOperatingV5 restaurantOperatingV6 = restaurantOperatingV5;
                if ((!date.before(restaurantOperatingV6.Fn()) && !restaurantOperatingV6.Mn()) || restaurantOperatingV6.Gn() == L.CLOSE_NOTICE) {
                    arrayList.add(restaurantOperatingV5);
                }
            }
            return arrayList;
        }

        public final AbstractC4189h c(OpenState openState, Restaurant restaurant, Date targetDate) {
            C4448t.f(openState, "openState");
            C4448t.f(restaurant, "restaurant");
            C4448t.f(targetDate, "targetDate");
            RestaurantConditionV5 restaurantConditionV5Hn = restaurant.Hn();
            if (restaurantConditionV5Hn == null) {
                return AbstractC4189h.b.f43433a;
            }
            List<RestaurantOperatingV5> listA = a(restaurantConditionV5Hn, targetDate);
            N parkType = N.TDR;
            Area areaAn = restaurant.an();
            boolean z10 = false;
            Object next = null;
            if (!(areaAn != null ? C4448t.a(areaAn.Gn(), Boolean.TRUE) : false)) {
                parkType = null;
            }
            if (parkType == null) {
                parkType = restaurant.getParkType();
            }
            if (!openState.d(parkType)) {
                return AbstractC4189h.b.f43433a;
            }
            if (restaurantConditionV5Hn.Fn() == EnumC1455o.CANCEL) {
                return AbstractC4189h.b.f43433a;
            }
            if (restaurant.Wn()) {
                return (!C4448t.a(b(restaurantConditionV5Hn, targetDate), Boolean.TRUE) || listA.isEmpty()) ? AbstractC4189h.b.f43433a : AbstractC4189h.f.f43438a;
            }
            if (listA.isEmpty()) {
                Iterator<T> it = d(restaurantConditionV5Hn, targetDate).iterator();
                boolean z11 = false;
                Object obj = null;
                while (true) {
                    if (!it.hasNext()) {
                        if (!z11) {
                            break;
                        }
                        next = obj;
                        break;
                    }
                    Object next2 = it.next();
                    RestaurantOperatingV5 restaurantOperatingV5 = (RestaurantOperatingV5) next2;
                    if (targetDate.after(restaurantOperatingV5.Ln()) && (restaurantOperatingV5.Fn().after(targetDate) || restaurantOperatingV5.Mn())) {
                        if (z11) {
                            break;
                        }
                        obj = next2;
                        z11 = true;
                    }
                }
                RestaurantOperatingV5 restaurantOperatingV6 = (RestaurantOperatingV5) next;
                if (restaurantOperatingV6 != null) {
                    return (restaurantOperatingV6.Jn() == null || restaurantOperatingV6.Jn() == O.SUSPEND || restaurantOperatingV6.Jn() == O.WALK_IN) ? AbstractC4189h.b.f43433a : AbstractC4189h.c.f43434a;
                }
                return AbstractC4189h.b.f43433a;
            }
            Iterator<T> it2 = listA.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    Date dateFn = ((RestaurantOperatingV5) next).Fn();
                    do {
                        Object next3 = it2.next();
                        Date dateFn2 = ((RestaurantOperatingV5) next3).Fn();
                        if (dateFn.compareTo(dateFn2) > 0) {
                            next = next3;
                            dateFn = dateFn2;
                        }
                    } while (it2.hasNext());
                }
            }
            RestaurantOperatingV5 restaurantOperatingV7 = (RestaurantOperatingV5) next;
            if (restaurantOperatingV7 == null) {
                com.google.firebase.crashlytics.a.a().d(new Exception(p144kotlin.jvm.internal.O.b(Companion.class).getSimpleName() + " - operating is empty."));
                return AbstractC4189h.b.f43433a;
            }
            L lGn = restaurantOperatingV7.Gn();
            if ((lGn == null ? -1 : C0363a.f43431a[lGn.ordinal()]) == 1) {
                return openState.b(restaurant.getParkType()) ? AbstractC4189h.b.f43433a : new AbstractC4189h.CurtainTime(restaurantOperatingV7);
            }
            if (targetDate.after(restaurantOperatingV7.Ln()) && (restaurantOperatingV7.Fn().after(targetDate) || restaurantOperatingV7.Mn())) {
                z10 = true;
            }
            if (!z10) {
                return (restaurantConditionV5Hn.Mn() != E0.NORMAL || (restaurantConditionV5Hn.On() == null && restaurantConditionV5Hn.Pn() == null)) ? AbstractC4189h.e.f43437a : new AbstractC4189h.StandbyTime(restaurantConditionV5Hn.Pn(), restaurantConditionV5Hn.On());
            }
            if (restaurantOperatingV7.Jn() == null || restaurantOperatingV7.Jn() == O.SUSPEND || restaurantOperatingV7.Jn() == O.WALK_IN) {
                return (restaurantConditionV5Hn.Mn() != E0.NORMAL || (restaurantConditionV5Hn.On() == null && restaurantConditionV5Hn.Pn() == null)) ? AbstractC4189h.e.f43437a : new AbstractC4189h.StandbyTime(restaurantConditionV5Hn.Pn(), restaurantConditionV5Hn.On());
            }
            return AbstractC4189h.f.f43438a;
        }

        private Companion() {
        }
    }
}
