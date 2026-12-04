package U7;

import Ka.l;
import O7.D0;
import O7.E0;
import O7.H;
import O7.L;
import O7.y0;
import Ua.s;
import android.content.Context;
import android.text.SpannableString;
import io.realm.W;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantPrice;
import jp.tokyodisneyresort.portalapp.domain.data.TimeDivision;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p054s9.j;
import p079za.q;

/* JADX INFO: compiled from: RestaurantExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u001a-\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u000f\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a-\u0010\u0011\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\t\u001a#\u0010\u0012\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0015\u001a\u00020\n*\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001b\u001a\u00020\n*\u00020\u001a2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a3\u0010\u001e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001d*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010!\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010 \u001a\u00020\n¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010$\u001a\u00020\u0003*\u00020\u00142\b\b\u0002\u0010#\u001a\u00020\u0003¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b&\u0010'\u001a9\u0010*\u001a\u0004\u0018\u00010\u0014*\u00020(2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010)\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u0003¢\u0006\u0004\b*\u0010+\u001a!\u0010,\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010.\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b.\u0010/\"\u0015\u00102\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b0\u00101\"\u0015\u00104\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b3\u00101\"\u0017\u00108\u001a\u0004\u0018\u000105*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b6\u00107\"\u0015\u0010:\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b9\u00101\"\u0015\u0010<\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b;\u00101¨\u0006="}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "Landroid/content/Context;", "context", "", "shouldShowCondition", "Ljava/util/Date;", "targetDate", "Landroid/text/SpannableString;", "x", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Landroid/content/Context;ZLjava/util/Date;)Landroid/text/SpannableString;", "", "i", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Landroid/content/Context;ZLjava/util/Date;)Ljava/lang/String;", "", "standbyNormalFontSize", "u", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Landroid/content/Context;ZLjava/util/Date;I)Landroid/text/SpannableString;", "g", "l", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Landroid/content/Context;Z)Landroid/text/SpannableString;", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;", "c", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;Landroid/content/Context;)Ljava/lang/String;", "", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Landroid/content/Context;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantPrice;", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantPrice;Landroid/content/Context;)Ljava/lang/String;", "Lza/q;", "z", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;ZLjava/util/Date;)Lza/q;", "separator", "m", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "isExcludedStatusStandby", "B", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;Z)Z", "f", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Z)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;", "isIgnoreOperatingStatus", "q", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;ZLjava/util/Date;ZZ)Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;", "w", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Landroid/content/Context;Z)Ljava/lang/String;", "p", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Landroid/content/Context;)Ljava/lang/String;", "D", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;)Z", "isWagon", "b", "canMakeOnlineReservation", "LO7/y0;", "s", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;)LO7/y0;", "reservationSiteId", "k", "hasFacilityStatusMessage", "t", "shouldShowMobileOrderStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class R0 {

    /* JADX INFO: compiled from: RestaurantExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[E0.values().length];
            try {
                iArr[E0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[E0.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[H.values().length];
            try {
                iArr2[H.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[H.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[H.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
            int[] iArr3 = new int[D0.values().length];
            try {
                iArr3[D0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[D0.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            c = iArr3;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            TimeDivision timeDivisionAn = ((RestaurantPrice) t).an();
            Integer numValueOf = timeDivisionAn != null ? Integer.valueOf(timeDivisionAn.Zm()) : null;
            TimeDivision timeDivisionAn2 = ((RestaurantPrice) t2).an();
            return Ba.a.d(numValueOf, timeDivisionAn2 != null ? Integer.valueOf(timeDivisionAn2.Zm()) : null);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((RestaurantCategory) t).N9()), Long.valueOf(((RestaurantCategory) t2).N9()));
        }
    }

    public static /* synthetic */ q A(Restaurant restaurant, boolean z, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return z(restaurant, z, date);
    }

    public static final boolean B(RestaurantOperatingV5 restaurantOperatingV5, boolean z) {
        C1346t.f(restaurantOperatingV5, "<this>");
        return restaurantOperatingV5.an() != L.d;
    }

    public static /* synthetic */ boolean C(RestaurantOperatingV5 restaurantOperatingV5, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return B(restaurantOperatingV5, z);
    }

    public static final boolean D(Restaurant restaurant) {
        C1346t.f(restaurant, "<this>");
        W wAn = restaurant.an();
        if (wAn != null && wAn.isEmpty()) {
            return false;
        }
        Iterator it = wAn.iterator();
        while (it.hasNext()) {
            if (((RestaurantCategory) it.next()).an()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean b(Restaurant restaurant) {
        C1346t.f(restaurant, "<this>");
        return restaurant.in() != null;
    }

    public static final String c(RestaurantOperatingV5 restaurantOperatingV5, Context context) {
        C1346t.f(restaurantOperatingV5, "<this>");
        C1346t.f(context, "context");
        if (restaurantOperatingV5.gn()) {
            String string = context.getString(R.string.end_time_sunset);
            C1346t.e(string, "getString(...)");
            return string;
        }
        Date dateZm = restaurantOperatingV5.Zm();
        String string2 = context.getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        return M.a(dateZm, string2);
    }

    public static final String d(RestaurantPrice restaurantPrice, Context context) {
        C1346t.f(restaurantPrice, "<this>");
        C1346t.f(context, "context");
        TimeDivision timeDivisionAn = restaurantPrice.an();
        String name = timeDivisionAn != null ? timeDivisionAn.getName() : null;
        Integer numZm = restaurantPrice.Zm();
        Integer numBn = restaurantPrice.bn();
        if (name == null || name.length() == 0) {
            if (numZm != null && numBn != null) {
                String string = context.getString(R.string.label_restaurant_price_from_to, numZm, numBn);
                C1346t.e(string, "getString(...)");
                return string;
            }
            if (numZm != null && numBn == null) {
                String string2 = context.getString(R.string.label_restaurant_price_from, numZm);
                C1346t.e(string2, "getString(...)");
                return string2;
            }
            if (numZm != null || numBn == null) {
                return "";
            }
            String string3 = context.getString(R.string.label_restaurant_price_to, numBn);
            C1346t.e(string3, "getString(...)");
            return string3;
        }
        if (numZm != null && numBn != null) {
            String string4 = context.getString(R.string.label_restaurant_price_time_from_to, name, numZm, numBn);
            C1346t.e(string4, "getString(...)");
            return string4;
        }
        if (numZm != null && numBn == null) {
            String string5 = context.getString(R.string.label_restaurant_price_time_from, name, numZm);
            C1346t.e(string5, "getString(...)");
            return string5;
        }
        if (numZm != null || numBn == null) {
            return "";
        }
        String string6 = context.getString(R.string.label_restaurant_price_time_to, name, numBn);
        C1346t.e(string6, "getString(...)");
        return string6;
    }

    public static final List<String> e(Restaurant restaurant, Context context) {
        C1346t.f(restaurant, "<this>");
        C1346t.f(context, "context");
        List<RestaurantPrice> listT0 = C1321q.T0(restaurant.on(), new b());
        ArrayList arrayList = new ArrayList(C1321q.v(listT0, 10));
        for (RestaurantPrice restaurantPrice : listT0) {
            C1346t.c(restaurantPrice);
            arrayList.add(d(restaurantPrice, context));
        }
        return arrayList;
    }

    public static final List<RestaurantOperatingV5> f(Restaurant restaurant, boolean z) {
        W wDn;
        C1346t.f(restaurant, "<this>");
        if (!z || restaurant.qn() || k(restaurant)) {
            return C1321q.k();
        }
        RestaurantConditionV5 restaurantConditionV5Bn = restaurant.bn();
        return (restaurantConditionV5Bn == null || (wDn = restaurantConditionV5Bn.dn()) == null) ? C1321q.k() : wDn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final SpannableString g(Restaurant restaurant, Context context, boolean z, Date targetDate) {
        Integer numJn;
        Integer numJn2;
        C1346t.f(restaurant, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        C1338k c1338k = 0;
        string = null;
        String string = null;
        if (z && !restaurant.qn() && !k(restaurant)) {
            RestaurantConditionV5 restaurantConditionV5Bn = restaurant.bn();
            RestaurantOperatingV5 restaurantOperatingV5R = restaurantConditionV5Bn != null ? r(restaurantConditionV5Bn, z, targetDate, false, true, 4, null) : null;
            if (restaurantOperatingV5R != null) {
                if (restaurantOperatingV5R.an() != L.c) {
                    restaurantOperatingV5R = null;
                }
                if (restaurantOperatingV5R != null) {
                    RestaurantConditionV5 restaurantConditionV5Bn2 = restaurant.bn();
                    E0 e0Gn = restaurantConditionV5Bn2 != null ? restaurantConditionV5Bn2.gn() : null;
                    int i = e0Gn == null ? -1 : a.a[e0Gn.ordinal()];
                    int i2 = 0;
                    if (i != 1) {
                        int i3 = 2;
                        if (i != 2) {
                            return null;
                        }
                        String string2 = context.getString(R.string.label_details_stand_by_time_fixed_at_venue);
                        C1346t.e(string2, "getString(...)");
                        return new j.StandbyFixed(string2, i2, i3, c1338k).a(context);
                    }
                    RestaurantConditionV5 restaurantConditionV5Bn3 = restaurant.bn();
                    Integer numJn3 = restaurantConditionV5Bn3 != null ? restaurantConditionV5Bn3.jn() : null;
                    RestaurantConditionV5 restaurantConditionV5Bn4 = restaurant.bn();
                    if (C1346t.a(numJn3, restaurantConditionV5Bn4 != null ? restaurantConditionV5Bn4.in() : null)) {
                        RestaurantConditionV5 restaurantConditionV5Bn5 = restaurant.bn();
                        if (restaurantConditionV5Bn5 == null || (numJn2 = restaurantConditionV5Bn5.jn()) == null) {
                            return null;
                        }
                        String strValueOf = String.valueOf(numJn2.intValue());
                        String string3 = context.getString(R.string.label_stand_by_time_suffix);
                        C1346t.e(string3, "getString(...)");
                        return new j.StandbyNormal(strValueOf, string3, R.dimen.size_13_dp, 0).a(context);
                    }
                    RestaurantConditionV5 restaurantConditionV5Bn6 = restaurant.bn();
                    if ((restaurantConditionV5Bn6 != null ? restaurantConditionV5Bn6.jn() : null) != null) {
                        RestaurantConditionV5 restaurantConditionV5Bn7 = restaurant.bn();
                        if ((restaurantConditionV5Bn7 != null ? restaurantConditionV5Bn7.in() : null) == null) {
                            RestaurantConditionV5 restaurantConditionV5Bn8 = restaurant.bn();
                            if (restaurantConditionV5Bn8 != null && (numJn = restaurantConditionV5Bn8.jn()) != null) {
                                string = numJn.toString();
                            }
                            String string4 = context.getString(R.string.label_stand_by_time_only_min_suffix);
                            C1346t.e(string4, "getString(...)");
                            return new j.StandbyNormal(string, string4, R.dimen.size_13_dp, 0).a(context);
                        }
                    }
                    RestaurantConditionV5 restaurantConditionV5Bn9 = restaurant.bn();
                    if ((restaurantConditionV5Bn9 != null ? restaurantConditionV5Bn9.jn() : null) == null) {
                        RestaurantConditionV5 restaurantConditionV5Bn10 = restaurant.bn();
                        if ((restaurantConditionV5Bn10 != null ? restaurantConditionV5Bn10.in() : null) != null) {
                            int i4 = R.string.label_stand_by_time_only_max;
                            RestaurantConditionV5 restaurantConditionV5Bn11 = restaurant.bn();
                            String string5 = context.getString(i4, restaurantConditionV5Bn11 != null ? restaurantConditionV5Bn11.in() : null);
                            String string6 = context.getString(R.string.label_stand_by_time_only_max_suffix);
                            C1346t.e(string6, "getString(...)");
                            return new j.StandbyNormal(string5, string6, R.dimen.size_13_dp, 0).a(context);
                        }
                    }
                    RestaurantConditionV5 restaurantConditionV5Bn12 = restaurant.bn();
                    if ((restaurantConditionV5Bn12 != null ? restaurantConditionV5Bn12.jn() : null) != null) {
                        RestaurantConditionV5 restaurantConditionV5Bn13 = restaurant.bn();
                        if ((restaurantConditionV5Bn13 != null ? restaurantConditionV5Bn13.in() : null) != null) {
                            int i5 = R.string.label_stand_by_time_min_max;
                            RestaurantConditionV5 restaurantConditionV5Bn14 = restaurant.bn();
                            Integer numJn4 = restaurantConditionV5Bn14 != null ? restaurantConditionV5Bn14.jn() : null;
                            RestaurantConditionV5 restaurantConditionV5Bn15 = restaurant.bn();
                            String string7 = context.getString(i5, numJn4, restaurantConditionV5Bn15 != null ? restaurantConditionV5Bn15.in() : 0);
                            String string8 = context.getString(R.string.label_stand_by_time_min_max_suffix);
                            C1346t.e(string8, "getString(...)");
                            return new j.StandbyNormal(string7, string8, R.dimen.size_13_dp, 0).a(context);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static /* synthetic */ SpannableString h(Restaurant restaurant, Context context, boolean z, Date date, int i, Object obj) {
        if ((i & 4) != 0) {
            date = new Date();
        }
        return g(restaurant, context, z, date);
    }

    public static final String i(Restaurant restaurant, Context context, boolean z, Date targetDate) {
        boolean z2;
        RestaurantOperatingV5 restaurantOperatingV5R;
        C1346t.f(restaurant, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        RestaurantConditionV5 restaurantConditionV5Bn = restaurant.bn();
        if (restaurantConditionV5Bn != null) {
            z2 = z;
            restaurantOperatingV5R = r(restaurantConditionV5Bn, z2, targetDate, false, false, 12, null);
        } else {
            z2 = z;
            restaurantOperatingV5R = null;
        }
        if (z2 && restaurantConditionV5Bn != null) {
            if (k(restaurant)) {
                return restaurantConditionV5Bn.an();
            }
            if ((restaurantOperatingV5R != null ? restaurantOperatingV5R.an() : null) == L.c && restaurantConditionV5Bn.gn() == E0.c) {
                return context.getString(R.string.label_details_stand_by_time_fixed_at_venue);
            }
        }
        return null;
    }

    public static /* synthetic */ String j(Restaurant restaurant, Context context, boolean z, Date date, int i, Object obj) {
        if ((i & 4) != 0) {
            date = new Date();
        }
        return i(restaurant, context, z, date);
    }

    public static final boolean k(Restaurant restaurant) {
        C1346t.f(restaurant, "<this>");
        RestaurantConditionV5 restaurantConditionV5Bn = restaurant.bn();
        String strAn = restaurantConditionV5Bn != null ? restaurantConditionV5Bn.an() : null;
        return !(strAn == null || s.i0(strAn));
    }

    public static final SpannableString l(Restaurant restaurant, Context context, boolean z) {
        C1346t.f(restaurant, "<this>");
        C1346t.f(context, "context");
        boolean z2 = k(restaurant) && z;
        if (!restaurant.qn() || z2) {
            return y(restaurant, context, z, null, 4, null);
        }
        return null;
    }

    public static final String m(Restaurant restaurant, final Context context, String separator) {
        C1346t.f(restaurant, "<this>");
        C1346t.f(context, "context");
        C1346t.f(separator, "separator");
        RestaurantConditionV5 restaurantConditionV5Bn = restaurant.bn();
        final String strCn = restaurantConditionV5Bn != null ? restaurantConditionV5Bn.cn() : null;
        return C1321q.v0(C1321q.T0(restaurant.an(), new c()), separator, null, null, 0, null, new l() { // from class: ya.Q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return R0.o(strCn, context, (RestaurantCategory) obj);
            }
        }, 30, null);
    }

    public static /* synthetic */ String n(Restaurant restaurant, Context context, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "\n";
        }
        return m(restaurant, context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence o(String str, Context context, RestaurantCategory restaurantCategory) {
        if (str == null || s.i0(str) || !restaurantCategory.Zm()) {
            return restaurantCategory.getName();
        }
        String string = context.getString(R.string.label_details_restaurant_menu, restaurantCategory.getName(), str);
        C1346t.c(string);
        return string;
    }

    public static final String p(Restaurant restaurant, Context context) {
        C1346t.f(restaurant, "<this>");
        C1346t.f(context, "context");
        String string = context.getString(R.string.label_mobile_order_status);
        C1346t.e(string, "getString(...)");
        return string;
    }

    public static final RestaurantOperatingV5 q(RestaurantConditionV5 restaurantConditionV5, boolean z, Date targetDate, boolean z2, boolean z3) {
        C1346t.f(restaurantConditionV5, "<this>");
        C1346t.f(targetDate, "targetDate");
        Object next = null;
        if (!z) {
            return null;
        }
        W wDn = restaurantConditionV5.dn();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wDn) {
            RestaurantOperatingV5 restaurantOperatingV5 = (RestaurantOperatingV5) obj;
            if (restaurantOperatingV5.Zm().after(targetDate) || (targetDate.after(restaurantOperatingV5.fn()) && restaurantOperatingV5.gn())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            RestaurantOperatingV5 restaurantOperatingV6 = (RestaurantOperatingV5) obj2;
            if (!z2) {
                C1346t.c(restaurantOperatingV6);
                if (B(restaurantOperatingV6, z3)) {
                }
            }
            arrayList2.add(obj2);
        }
        Iterator it = arrayList2.iterator();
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
        }
        return (RestaurantOperatingV5) next;
    }

    public static /* synthetic */ RestaurantOperatingV5 r(RestaurantConditionV5 restaurantConditionV5, boolean z, Date date, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        return q(restaurantConditionV5, z, date, z2, z3);
    }

    public static final y0 s(Restaurant restaurant) {
        C1346t.f(restaurant, "<this>");
        H hIn = restaurant.in();
        int i = hIn == null ? -1 : a.b[hIn.ordinal()];
        if (i == 1) {
            return y0.c;
        }
        if (i == 2) {
            return y0.i;
        }
        if (i != 3) {
            return null;
        }
        return y0.d;
    }

    public static final boolean t(Restaurant restaurant) {
        C1346t.f(restaurant, "<this>");
        return restaurant.hn() && !restaurant.qn();
    }

    public static final SpannableString u(Restaurant restaurant, Context context, boolean z, Date targetDate, int i) {
        Integer numJn;
        Integer numJn2;
        C1346t.f(restaurant, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        if (!z || restaurant.qn() || k(restaurant)) {
            return null;
        }
        RestaurantConditionV5 restaurantConditionV5Bn = restaurant.bn();
        RestaurantOperatingV5 restaurantOperatingV5R = restaurantConditionV5Bn != null ? r(restaurantConditionV5Bn, z, targetDate, false, true, 4, null) : null;
        if (restaurantOperatingV5R != null) {
            if (restaurantOperatingV5R.an() != L.c) {
                restaurantOperatingV5R = null;
            }
            if (restaurantOperatingV5R != null) {
                RestaurantConditionV5 restaurantConditionV5Bn2 = restaurant.bn();
                E0 e0Gn = restaurantConditionV5Bn2 != null ? restaurantConditionV5Bn2.gn() : null;
                if ((e0Gn == null ? -1 : a.a[e0Gn.ordinal()]) != 1) {
                    return null;
                }
                RestaurantConditionV5 restaurantConditionV5Bn3 = restaurant.bn();
                Integer numJn3 = restaurantConditionV5Bn3 != null ? restaurantConditionV5Bn3.jn() : null;
                RestaurantConditionV5 restaurantConditionV5Bn4 = restaurant.bn();
                if (C1346t.a(numJn3, restaurantConditionV5Bn4 != null ? restaurantConditionV5Bn4.in() : null)) {
                    RestaurantConditionV5 restaurantConditionV5Bn5 = restaurant.bn();
                    if (restaurantConditionV5Bn5 == null || (numJn2 = restaurantConditionV5Bn5.jn()) == null) {
                        return null;
                    }
                    String strValueOf = String.valueOf(numJn2.intValue());
                    String string = context.getString(R.string.label_stand_by_time_suffix);
                    C1346t.e(string, "getString(...)");
                    return new j.StandbyNormal(strValueOf, string, i, 0, 8, null).a(context);
                }
                RestaurantConditionV5 restaurantConditionV5Bn6 = restaurant.bn();
                if ((restaurantConditionV5Bn6 != null ? restaurantConditionV5Bn6.jn() : null) != null) {
                    RestaurantConditionV5 restaurantConditionV5Bn7 = restaurant.bn();
                    if ((restaurantConditionV5Bn7 != null ? restaurantConditionV5Bn7.in() : null) == null) {
                        RestaurantConditionV5 restaurantConditionV5Bn8 = restaurant.bn();
                        String string2 = (restaurantConditionV5Bn8 == null || (numJn = restaurantConditionV5Bn8.jn()) == null) ? null : numJn.toString();
                        String string3 = context.getString(R.string.label_stand_by_time_only_min_suffix);
                        C1346t.e(string3, "getString(...)");
                        return new j.StandbyNormal(string2, string3, i, 0, 8, null).a(context);
                    }
                }
                RestaurantConditionV5 restaurantConditionV5Bn9 = restaurant.bn();
                if ((restaurantConditionV5Bn9 != null ? restaurantConditionV5Bn9.jn() : null) == null) {
                    RestaurantConditionV5 restaurantConditionV5Bn10 = restaurant.bn();
                    if ((restaurantConditionV5Bn10 != null ? restaurantConditionV5Bn10.in() : null) != null) {
                        int i2 = R.string.label_stand_by_time_only_max;
                        RestaurantConditionV5 restaurantConditionV5Bn11 = restaurant.bn();
                        String string4 = context.getString(i2, restaurantConditionV5Bn11 != null ? restaurantConditionV5Bn11.in() : null);
                        String string5 = context.getString(R.string.label_stand_by_time_only_max_suffix);
                        C1346t.e(string5, "getString(...)");
                        return new j.StandbyNormal(string4, string5, i, 0, 8, null).a(context);
                    }
                }
                RestaurantConditionV5 restaurantConditionV5Bn12 = restaurant.bn();
                if ((restaurantConditionV5Bn12 != null ? restaurantConditionV5Bn12.jn() : null) != null) {
                    RestaurantConditionV5 restaurantConditionV5Bn13 = restaurant.bn();
                    if ((restaurantConditionV5Bn13 != null ? restaurantConditionV5Bn13.in() : null) != null) {
                        int i3 = R.string.label_stand_by_time_min_max;
                        RestaurantConditionV5 restaurantConditionV5Bn14 = restaurant.bn();
                        Integer numJn4 = restaurantConditionV5Bn14 != null ? restaurantConditionV5Bn14.jn() : null;
                        RestaurantConditionV5 restaurantConditionV5Bn15 = restaurant.bn();
                        String string6 = context.getString(i3, numJn4, restaurantConditionV5Bn15 != null ? restaurantConditionV5Bn15.in() : null);
                        String string7 = context.getString(R.string.label_stand_by_time_min_max_suffix);
                        C1346t.e(string7, "getString(...)");
                        return new j.StandbyNormal(string6, string7, i, 0, 8, null).a(context);
                    }
                }
                return null;
            }
        }
        return null;
    }

    public static /* synthetic */ SpannableString v(Restaurant restaurant, Context context, boolean z, Date date, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            date = new Date();
        }
        if ((i2 & 8) != 0) {
            i = R.dimen.size_16_dp;
        }
        return u(restaurant, context, z, date, i);
    }

    public static final String w(Restaurant restaurant, Context context, boolean z) {
        C1346t.f(restaurant, "<this>");
        C1346t.f(context, "context");
        if (!z) {
            String string = context.getString(R.string.label_fast_pass_coverage);
            C1346t.e(string, "getString(...)");
            return string;
        }
        RestaurantConditionV5 restaurantConditionV5Bn = restaurant.bn();
        if (restaurantConditionV5Bn == null) {
            return "";
        }
        D0 d0En = restaurantConditionV5Bn.en();
        int i = d0En == null ? -1 : a.c[d0En.ordinal()];
        if (i == -1) {
            String string2 = context.getString(R.string.label_fast_pass_coverage);
            C1346t.e(string2, "getString(...)");
            return string2;
        }
        if (i == 1) {
            String string3 = context.getString(R.string.label_fast_pass_ticketing);
            C1346t.e(string3, "getString(...)");
            return string3;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String string4 = context.getString(R.string.label_fast_pass_not_ticketing_now);
        C1346t.e(string4, "getString(...)");
        return string4;
    }

    public static final SpannableString x(Restaurant restaurant, Context context, boolean z, Date targetDate) {
        RestaurantOperatingV5 restaurantOperatingV5R;
        C1346t.f(restaurant, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        int i = 2;
        int i2 = 0;
        C1338k c1338k = null;
        if (k(restaurant) && z) {
            RestaurantConditionV5 restaurantConditionV5Bn = restaurant.bn();
            return new j.StatusMessage(restaurantConditionV5Bn != null ? restaurantConditionV5Bn.an() : null, i2, i, c1338k).a(context);
        }
        RestaurantConditionV5 restaurantConditionV5Bn2 = restaurant.bn();
        return new j.StatusMessage((restaurantConditionV5Bn2 == null || (restaurantOperatingV5R = r(restaurantConditionV5Bn2, z, targetDate, true, false, 8, null)) == null) ? null : restaurantOperatingV5R.bn(), i2, i, c1338k).a(context);
    }

    public static /* synthetic */ SpannableString y(Restaurant restaurant, Context context, boolean z, Date date, int i, Object obj) {
        if ((i & 4) != 0) {
            date = new Date();
        }
        return x(restaurant, context, z, date);
    }

    public static final q<Integer, Integer> z(Restaurant restaurant, boolean z, Date targetDate) {
        RestaurantOperatingV5 restaurantOperatingV5R;
        C1346t.f(restaurant, "<this>");
        C1346t.f(targetDate, "targetDate");
        RestaurantConditionV5 restaurantConditionV5Bn = restaurant.bn();
        return (restaurantConditionV5Bn == null || (restaurantOperatingV5R = r(restaurantConditionV5Bn, z, targetDate, false, false, 12, null)) == null || !B(restaurantOperatingV5R, true) || restaurantConditionV5Bn.gn() != E0.b) ? new q<>(null, null) : new q<>(restaurantConditionV5Bn.jn(), restaurantConditionV5Bn.in());
    }
}
