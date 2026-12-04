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
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.ShopCategory;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.ShopProduct;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p054s9.j;

/* JADX INFO: compiled from: ShopExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\b\u001a\u0019\u0010\n\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\b\u001a!\u0010\r\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u000f\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000e\u001a%\u0010\u0012\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\u0014*\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010\u001c\u001a\u0004\u0018\u00010\u0000*\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001d\u001a/\u0010 \u001a\u0004\u0018\u00010\u001f*\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b \u0010!\u001aK\u0010&\u001a\u0004\u0018\u00010%*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\"\u001a\u00020\u001f2\b\b\u0003\u0010#\u001a\u00020\u001f2\b\b\u0003\u0010$\u001a\u00020\u001f¢\u0006\u0004\b&\u0010'\u001a!\u0010(\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b(\u0010\u000e\u001a#\u0010)\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b)\u0010\u000e\"\u0015\u0010,\u001a\u00020\u000b*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u0017\u00100\u001a\u0004\u0018\u00010-*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010/\"\u0015\u00102\u001a\u00020\u000b*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b1\u0010+¨\u00063"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionOperatingV5;", "Landroid/content/Context;", "context", "", "g", "(Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionOperatingV5;Landroid/content/Context;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;Landroid/content/Context;)Ljava/lang/String;", "h", "d", "", "shouldShowCondition", "u", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;Landroid/content/Context;Z)Ljava/lang/String;", "v", "Ljava/util/Date;", "targetDate", "l", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;ZLjava/util/Date;)Ljava/lang/String;", "", "j", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;Z)Ljava/util/List;", "isExcludedStatusStandby", "y", "(Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionOperatingV5;Z)Z", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;", "isIgnoreOperatingStatus", "q", "(Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;ZLjava/util/Date;ZZ)Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionOperatingV5;", "isExcludedSearchStatusStandby", "", "w", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;ZLjava/util/Date;Z)Ljava/lang/Integer;", "statusMessageFontSize", "standbyNormalFontSize", "standbyFixedFontSize", "Landroid/text/SpannableString;", "n", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;Landroid/content/Context;ZLjava/util/Date;III)Landroid/text/SpannableString;", "t", "k", "c", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;)Z", "canMakeOnlineReservation", "LO7/y0;", "s", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;)LO7/y0;", "reservationSiteId", "p", "hasFacilityStatusMessage", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class V0 {

    /* JADX INFO: compiled from: ShopExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[D0.values().length];
            try {
                iArr[D0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[D0.c.ordinal()] = 2;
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
            int[] iArr3 = new int[E0.values().length];
            try {
                iArr3[E0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[E0.c.ordinal()] = 2;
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
            return Ba.a.d(Long.valueOf(((ShopCategory) t).N9()), Long.valueOf(((ShopCategory) t2).N9()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((ShopProduct) t).N9()), Long.valueOf(((ShopProduct) t2).N9()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((ShopConditionOperatingV5) t).fn(), ((ShopConditionOperatingV5) t2).fn());
        }
    }

    public static final boolean c(Shop shop) {
        C1346t.f(shop, "<this>");
        return shop.gn() != null;
    }

    public static final String d(Shop shop, Context context) {
        C1346t.f(shop, "<this>");
        C1346t.f(context, "context");
        String strE = e(shop, context);
        String strH = h(shop, context);
        if (s.i0(strE)) {
            return strH;
        }
        if (s.i0(strH)) {
            return strE;
        }
        return strE + context.getString(R.string.label_separator) + strH;
    }

    public static final String e(Shop shop, Context context) {
        C1346t.f(shop, "<this>");
        C1346t.f(context, "context");
        List listT0 = C1321q.T0(shop.an(), new b());
        String string = context.getString(R.string.label_separator);
        C1346t.e(string, "getString(...)");
        return C1321q.v0(listT0, string, null, null, 0, null, new l() { // from class: ya.T0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return V0.f((ShopCategory) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence f(ShopCategory shopCategory) {
        return shopCategory.getName();
    }

    public static final String g(ShopConditionOperatingV5 shopConditionOperatingV5, Context context) {
        C1346t.f(shopConditionOperatingV5, "<this>");
        C1346t.f(context, "context");
        if (shopConditionOperatingV5.gn()) {
            String string = context.getString(R.string.end_time_sunset);
            C1346t.e(string, "getString(...)");
            return string;
        }
        Date dateZm = shopConditionOperatingV5.Zm();
        String string2 = context.getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        return M.a(dateZm, string2);
    }

    public static final String h(Shop shop, Context context) {
        C1346t.f(shop, "<this>");
        C1346t.f(context, "context");
        List listT0 = C1321q.T0(shop.mn(), new c());
        String string = context.getString(R.string.label_separator);
        C1346t.e(string, "getString(...)");
        return C1321q.v0(listT0, string, null, null, 0, null, new l() { // from class: ya.U0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return V0.i((ShopProduct) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence i(ShopProduct shopProduct) {
        return shopProduct.getName();
    }

    public static final List<ShopConditionOperatingV5> j(Shop shop, boolean z) {
        W wDn;
        List<ShopConditionOperatingV5> listT0;
        C1346t.f(shop, "<this>");
        if (!z || p(shop)) {
            return C1321q.k();
        }
        ShopConditionV5 shopConditionV5Bn = shop.bn();
        return (shopConditionV5Bn == null || (wDn = shopConditionV5Bn.dn()) == null || (listT0 = C1321q.T0(wDn, new d())) == null) ? C1321q.k() : listT0;
    }

    public static final String k(Shop shop, Context context, boolean z) {
        C1346t.f(shop, "<this>");
        C1346t.f(context, "context");
        ShopConditionV5 shopConditionV5Bn = shop.bn();
        if (shopConditionV5Bn != null && !p(shop)) {
            ShopConditionOperatingV5 shopConditionOperatingV5R = r(shopConditionV5Bn, z, null, false, false, 14, null);
            if ((shopConditionOperatingV5R != null ? shopConditionOperatingV5R.an() : null) == L.c) {
                E0 e0Hn = shopConditionV5Bn.hn();
                int i = e0Hn == null ? -1 : a.c[e0Hn.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return null;
                    }
                    return context.getString(R.string.label_card_stand_by_time_fixed_at_attraction);
                }
                Integer numGn = shopConditionV5Bn.gn();
                if (numGn != null) {
                    return context.getString(R.string.label_fastpass_select_attraction_waiting_time, Integer.valueOf(numGn.intValue()));
                }
            }
        }
        return null;
    }

    public static final String l(Shop shop, boolean z, Date targetDate) {
        ShopConditionOperatingV5 shopConditionOperatingV5R;
        C1346t.f(shop, "<this>");
        C1346t.f(targetDate, "targetDate");
        if (!z) {
            return null;
        }
        if (p(shop)) {
            ShopConditionV5 shopConditionV5Bn = shop.bn();
            if (shopConditionV5Bn != null) {
                return shopConditionV5Bn.bn();
            }
            return null;
        }
        ShopConditionV5 shopConditionV5Bn2 = shop.bn();
        if (shopConditionV5Bn2 == null || (shopConditionOperatingV5R = r(shopConditionV5Bn2, z, targetDate, true, false, 8, null)) == null) {
            return null;
        }
        return shopConditionOperatingV5R.bn();
    }

    public static /* synthetic */ String m(Shop shop, boolean z, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return l(shop, z, date);
    }

    public static final SpannableString n(Shop shop, Context context, boolean z, Date targetDate, int i, int i2, int i3) {
        boolean z2;
        ShopConditionOperatingV5 shopConditionOperatingV5R;
        C1346t.f(shop, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        ShopConditionV5 shopConditionV5Bn = shop.bn();
        if (shopConditionV5Bn != null) {
            z2 = z;
            shopConditionOperatingV5R = r(shopConditionV5Bn, z2, targetDate, false, true, 4, null);
        } else {
            z2 = z;
            shopConditionOperatingV5R = null;
        }
        if (z2 && shopConditionV5Bn != null) {
            if (p(shop)) {
                return new j.StatusMessage(shopConditionV5Bn.bn(), i).a(context);
            }
            boolean z3 = z2;
            if (x(shop, z3, null, false, 6, null) != null) {
                Integer numW = w(shop, z3, targetDate, true);
                if (numW == null) {
                    return null;
                }
                String strValueOf = String.valueOf(numW.intValue());
                String string = context.getResources().getString(R.string.label_card_wait_time);
                C1346t.e(string, "getString(...)");
                return new j.StandbyNormal(strValueOf, string, i2, 0, 8, null).a(context);
            }
            if ((shopConditionOperatingV5R != null ? shopConditionOperatingV5R.an() : null) == L.c && shopConditionV5Bn.hn() == E0.c) {
                String string2 = context.getString(R.string.label_details_stand_by_time_fixed_at_venue);
                C1346t.e(string2, "getString(...)");
                return new j.StandbyFixed(string2, i3).a(context);
            }
        }
        return null;
    }

    public static /* synthetic */ SpannableString o(Shop shop, Context context, boolean z, Date date, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            date = new Date();
        }
        Date date2 = date;
        if ((i4 & 8) != 0) {
            i = R.dimen.size_13_dp;
        }
        int i5 = i;
        if ((i4 & 16) != 0) {
            i2 = R.dimen.size_16_dp;
        }
        int i6 = i2;
        if ((i4 & 32) != 0) {
            i3 = R.dimen.size_13_dp;
        }
        return n(shop, context, z, date2, i5, i6, i3);
    }

    public static final boolean p(Shop shop) {
        C1346t.f(shop, "<this>");
        ShopConditionV5 shopConditionV5Bn = shop.bn();
        String strBn = shopConditionV5Bn != null ? shopConditionV5Bn.bn() : null;
        return !(strBn == null || s.i0(strBn));
    }

    public static final ShopConditionOperatingV5 q(ShopConditionV5 shopConditionV5, boolean z, Date targetDate, boolean z2, boolean z3) {
        C1346t.f(shopConditionV5, "<this>");
        C1346t.f(targetDate, "targetDate");
        Object next = null;
        if (!z) {
            return null;
        }
        W wDn = shopConditionV5.dn();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wDn) {
            ShopConditionOperatingV5 shopConditionOperatingV5 = (ShopConditionOperatingV5) obj;
            if (shopConditionOperatingV5.Zm().after(targetDate) || (targetDate.after(shopConditionOperatingV5.fn()) && shopConditionOperatingV5.gn())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            ShopConditionOperatingV5 shopConditionOperatingV6 = (ShopConditionOperatingV5) obj2;
            if (!z2) {
                C1346t.c(shopConditionOperatingV6);
                if (y(shopConditionOperatingV6, z3)) {
                }
            }
            arrayList2.add(obj2);
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Date dateFn = ((ShopConditionOperatingV5) next).fn();
                do {
                    Object next2 = it.next();
                    Date dateFn2 = ((ShopConditionOperatingV5) next2).fn();
                    if (dateFn.compareTo(dateFn2) > 0) {
                        next = next2;
                        dateFn = dateFn2;
                    }
                } while (it.hasNext());
            }
        }
        return (ShopConditionOperatingV5) next;
    }

    public static /* synthetic */ ShopConditionOperatingV5 r(ShopConditionV5 shopConditionV5, boolean z, Date date, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        return q(shopConditionV5, z, date, z2, z3);
    }

    public static final y0 s(Shop shop) {
        C1346t.f(shop, "<this>");
        H hGn = shop.gn();
        int i = hGn == null ? -1 : a.b[hGn.ordinal()];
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

    public static final String t(Shop shop, Context context, boolean z) {
        String strAn;
        CameramanConditionV2 cameramanConditionV2Zm;
        C1346t.f(shop, "<this>");
        C1346t.f(context, "context");
        if (!z) {
            String string = context.getString(R.string.label_snap_photo_status_available);
            C1346t.c(string);
            return string;
        }
        ShopConditionV5 shopConditionV5Bn = shop.bn();
        CameramanOperatingV2 cameramanOperatingV2B = (shopConditionV5Bn == null || (cameramanConditionV2Zm = shopConditionV5Bn.Zm()) == null) ? null : C1922f.b(cameramanConditionV2Zm, z, null, 2, null);
        if (cameramanOperatingV2B != null && (strAn = cameramanOperatingV2B.an()) != null) {
            String str = s.i0(strAn) ? null : strAn;
            if (str != null) {
                return str;
            }
        }
        String string2 = context.getString(R.string.label_snap_photo_status_suspended);
        C1346t.e(string2, "getString(...)");
        return string2;
    }

    public static final String u(Shop shop, Context context, boolean z) {
        C1346t.f(shop, "<this>");
        C1346t.f(context, "context");
        if (!shop.nn()) {
            return shop.pn() ? v(shop, context, z) : "";
        }
        String string = context.getString(R.string.label_reservation_required);
        C1346t.c(string);
        return string;
    }

    public static final String v(Shop shop, Context context, boolean z) {
        C1346t.f(shop, "<this>");
        C1346t.f(context, "context");
        if (!z) {
            String string = context.getString(R.string.label_target);
            C1346t.e(string, "getString(...)");
            return string;
        }
        ShopConditionV5 shopConditionV5Bn = shop.bn();
        if (shopConditionV5Bn == null) {
            return "";
        }
        D0 d0En = shopConditionV5Bn.en();
        int i = d0En == null ? -1 : a.a[d0En.ordinal()];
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

    public static final Integer w(Shop shop, boolean z, Date targetDate, boolean z2) {
        C1346t.f(shop, "<this>");
        C1346t.f(targetDate, "targetDate");
        ShopConditionV5 shopConditionV5Bn = shop.bn();
        if (shopConditionV5Bn == null) {
            return null;
        }
        ShopConditionOperatingV5 shopConditionOperatingV5R = r(shopConditionV5Bn, z, targetDate, false, z2, 4, null);
        if ((shopConditionOperatingV5R != null ? shopConditionOperatingV5R.an() : null) == L.c && shopConditionV5Bn.hn() == E0.b) {
            return shopConditionV5Bn.gn();
        }
        return null;
    }

    public static /* synthetic */ Integer x(Shop shop, boolean z, Date date, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return w(shop, z, date, z2);
    }

    public static final boolean y(ShopConditionOperatingV5 shopConditionOperatingV5, boolean z) {
        C1346t.f(shopConditionOperatingV5, "<this>");
        return shopConditionOperatingV5.an() != L.d;
    }

    public static /* synthetic */ boolean z(ShopConditionOperatingV5 shopConditionOperatingV5, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return y(shopConditionOperatingV5, z);
    }
}
