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
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ShopClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/i;", "", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ShopClusterItemIcon.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/i$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;", "Ljava/util/Date;", "targetDate", "", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionOperatingV5;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;Ljava/util/Date;)Ljava/util/List;", "c", "Lg8/a;", "openState", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "shop", "Ljp/tokyodisneyresort/portalapp/ui/common/map/j;", "b", "(Lg8/a;Ljp/tokyodisneyresort/portalapp/domain/data/Shop;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/ui/common/map/j;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ShopClusterItemIcon.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class C0095a {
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

        private final List<ShopConditionOperatingV5> a(ShopConditionV5 shopConditionV5, Date date) {
            W wDn = shopConditionV5.dn();
            ArrayList arrayList = new ArrayList();
            for (Object obj : wDn) {
                ShopConditionOperatingV5 shopConditionOperatingV5 = (ShopConditionOperatingV5) obj;
                if (date.before(shopConditionOperatingV5.Zm()) || shopConditionOperatingV5.gn()) {
                    if (shopConditionOperatingV5.an() != L.d) {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        }

        private final List<ShopConditionOperatingV5> c(ShopConditionV5 shopConditionV5, Date date) {
            W wDn = shopConditionV5.dn();
            ArrayList arrayList = new ArrayList();
            for (Object obj : wDn) {
                ShopConditionOperatingV5 shopConditionOperatingV5 = (ShopConditionOperatingV5) obj;
                if ((!date.before(shopConditionOperatingV5.Zm()) && !shopConditionOperatingV5.gn()) || shopConditionOperatingV5.an() == L.d) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final j b(g8.a openState, Shop shop, Date targetDate) {
            C1346t.f(openState, "openState");
            C1346t.f(shop, "shop");
            C1346t.f(targetDate, "targetDate");
            ShopConditionV5 shopConditionV5Bn = shop.bn();
            if (shopConditionV5Bn == null) {
                return j.b.a;
            }
            List<ShopConditionOperatingV5> listA = a(shopConditionV5Bn, targetDate);
            N nK6 = N.d;
            Area areaWm = shop.wm();
            boolean z = false;
            Object next = null;
            if (!(areaWm != null ? C1346t.a(areaWm.an(), Boolean.TRUE) : false)) {
                nK6 = null;
            }
            if (nK6 == null) {
                nK6 = shop.K6();
            }
            if (!openState.d(nK6)) {
                return j.b.a;
            }
            if (shopConditionV5Bn.an() == O7.o.b) {
                return j.b.a;
            }
            if (listA.isEmpty()) {
                Iterator<T> it = c(shopConditionV5Bn, targetDate).iterator();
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
                    ShopConditionOperatingV5 shopConditionOperatingV5 = (ShopConditionOperatingV5) next2;
                    if (targetDate.after(shopConditionOperatingV5.fn()) && (shopConditionOperatingV5.Zm().after(targetDate) || shopConditionOperatingV5.gn())) {
                        if (z2) {
                            break;
                        }
                        obj = next2;
                        z2 = true;
                    }
                }
                ShopConditionOperatingV5 shopConditionOperatingV6 = (ShopConditionOperatingV5) next;
                if (shopConditionOperatingV6 != null) {
                    return (shopConditionOperatingV6.dn() == null || shopConditionOperatingV6.dn() == O.h || shopConditionOperatingV6.dn() == O.f) ? j.b.a : j.c.a;
                }
                return j.b.a;
            }
            Iterator<T> it2 = listA.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    Date dateZm = ((ShopConditionOperatingV5) next).Zm();
                    do {
                        Object next3 = it2.next();
                        Date dateZm2 = ((ShopConditionOperatingV5) next3).Zm();
                        if (dateZm.compareTo(dateZm2) > 0) {
                            next = next3;
                            dateZm = dateZm2;
                        }
                    } while (it2.hasNext());
                }
            }
            ShopConditionOperatingV5 shopConditionOperatingV7 = (ShopConditionOperatingV5) next;
            if (shopConditionOperatingV7 == null) {
                com.google.firebase.crashlytics.a.a().d(new Exception(p032kotlin.jvm.internal.O.b(Companion.class).getSimpleName() + " - operating is empty."));
                return j.b.a;
            }
            L lAn = shopConditionOperatingV7.an();
            if ((lAn == null ? -1 : C0095a.a[lAn.ordinal()]) == 1) {
                return openState.b(shop.K6()) ? j.b.a : new j.CurtainTime(shopConditionOperatingV7);
            }
            if (targetDate.after(shopConditionOperatingV7.fn()) && (shopConditionOperatingV7.Zm().after(targetDate) || shopConditionOperatingV7.gn())) {
                z = true;
            }
            if (!z) {
                Integer numGn = shopConditionV5Bn.gn();
                return (shopConditionV5Bn.hn() != E0.b || numGn == null) ? j.e.a : new j.StandbyTime(numGn.intValue());
            }
            if (shopConditionOperatingV7.dn() != null && shopConditionOperatingV7.dn() != O.h && shopConditionOperatingV7.dn() != O.f) {
                return j.f.a;
            }
            Integer numGn2 = shopConditionV5Bn.gn();
            return (shopConditionV5Bn.hn() != E0.b || numGn2 == null) ? j.e.a : new j.StandbyTime(numGn2.intValue());
        }

        private Companion() {
        }
    }
}
