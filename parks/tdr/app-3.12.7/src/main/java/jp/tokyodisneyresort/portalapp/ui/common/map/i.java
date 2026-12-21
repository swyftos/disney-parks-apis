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
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ShopClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/i;", "", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ShopClusterItemIcon.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/i$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;", "Ljava/util/Date;", "targetDate", "", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionOperatingV5;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;Ljava/util/Date;)Ljava/util/List;", "c", "Lf8/a;", "openState", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "shop", "Ljp/tokyodisneyresort/portalapp/ui/common/map/j;", "b", "(Lf8/a;Ljp/tokyodisneyresort/portalapp/domain/data/Shop;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/ui/common/map/j;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ShopClusterItemIcon.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0364a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f43440a;

            static {
                int[] iArr = new int[L.values().length];
                try {
                    iArr[L.PREPARATION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f43440a = iArr;
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private final List<ShopConditionOperatingV5> a(ShopConditionV5 shopConditionV5, Date date) {
            W<ShopConditionOperatingV5> wJn = shopConditionV5.Jn();
            ArrayList arrayList = new ArrayList();
            for (ShopConditionOperatingV5 shopConditionOperatingV5 : wJn) {
                ShopConditionOperatingV5 shopConditionOperatingV6 = shopConditionOperatingV5;
                if (date.before(shopConditionOperatingV6.Fn()) || shopConditionOperatingV6.Mn()) {
                    if (shopConditionOperatingV6.Gn() != L.CLOSE_NOTICE) {
                        arrayList.add(shopConditionOperatingV5);
                    }
                }
            }
            return arrayList;
        }

        private final List<ShopConditionOperatingV5> c(ShopConditionV5 shopConditionV5, Date date) {
            W<ShopConditionOperatingV5> wJn = shopConditionV5.Jn();
            ArrayList arrayList = new ArrayList();
            for (ShopConditionOperatingV5 shopConditionOperatingV5 : wJn) {
                ShopConditionOperatingV5 shopConditionOperatingV6 = shopConditionOperatingV5;
                if ((!date.before(shopConditionOperatingV6.Fn()) && !shopConditionOperatingV6.Mn()) || shopConditionOperatingV6.Gn() == L.CLOSE_NOTICE) {
                    arrayList.add(shopConditionOperatingV5);
                }
            }
            return arrayList;
        }

        public final j b(OpenState openState, Shop shop, Date targetDate) {
            C4448t.f(openState, "openState");
            C4448t.f(shop, "shop");
            C4448t.f(targetDate, "targetDate");
            ShopConditionV5 shopConditionV5Hn = shop.Hn();
            if (shopConditionV5Hn == null) {
                return j.b.f43442a;
            }
            List<ShopConditionOperatingV5> listA = a(shopConditionV5Hn, targetDate);
            N parkType = N.TDR;
            Area areaAn = shop.an();
            boolean z10 = false;
            Object next = null;
            if (!(areaAn != null ? C4448t.a(areaAn.Gn(), Boolean.TRUE) : false)) {
                parkType = null;
            }
            if (parkType == null) {
                parkType = shop.getParkType();
            }
            if (!openState.d(parkType)) {
                return j.b.f43442a;
            }
            if (shopConditionV5Hn.Gn() == EnumC1455o.CANCEL) {
                return j.b.f43442a;
            }
            if (listA.isEmpty()) {
                Iterator<T> it = c(shopConditionV5Hn, targetDate).iterator();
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
                    ShopConditionOperatingV5 shopConditionOperatingV5 = (ShopConditionOperatingV5) next2;
                    if (targetDate.after(shopConditionOperatingV5.Ln()) && (shopConditionOperatingV5.Fn().after(targetDate) || shopConditionOperatingV5.Mn())) {
                        if (z11) {
                            break;
                        }
                        obj = next2;
                        z11 = true;
                    }
                }
                ShopConditionOperatingV5 shopConditionOperatingV6 = (ShopConditionOperatingV5) next;
                if (shopConditionOperatingV6 != null) {
                    return (shopConditionOperatingV6.Jn() == null || shopConditionOperatingV6.Jn() == O.SUSPEND || shopConditionOperatingV6.Jn() == O.WALK_IN) ? j.b.f43442a : j.c.f43443a;
                }
                return j.b.f43442a;
            }
            Iterator<T> it2 = listA.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    Date dateFn = ((ShopConditionOperatingV5) next).Fn();
                    do {
                        Object next3 = it2.next();
                        Date dateFn2 = ((ShopConditionOperatingV5) next3).Fn();
                        if (dateFn.compareTo(dateFn2) > 0) {
                            next = next3;
                            dateFn = dateFn2;
                        }
                    } while (it2.hasNext());
                }
            }
            ShopConditionOperatingV5 shopConditionOperatingV7 = (ShopConditionOperatingV5) next;
            if (shopConditionOperatingV7 == null) {
                com.google.firebase.crashlytics.a.a().d(new Exception(p144kotlin.jvm.internal.O.b(Companion.class).getSimpleName() + " - operating is empty."));
                return j.b.f43442a;
            }
            L lGn = shopConditionOperatingV7.Gn();
            if ((lGn == null ? -1 : C0364a.f43440a[lGn.ordinal()]) == 1) {
                return openState.b(shop.getParkType()) ? j.b.f43442a : new j.CurtainTime(shopConditionOperatingV7);
            }
            if (targetDate.after(shopConditionOperatingV7.Ln()) && (shopConditionOperatingV7.Fn().after(targetDate) || shopConditionOperatingV7.Mn())) {
                z10 = true;
            }
            if (!z10) {
                Integer numMn = shopConditionV5Hn.Mn();
                return (shopConditionV5Hn.Nn() != E0.NORMAL || numMn == null) ? j.e.f43445a : new j.StandbyTime(numMn.intValue());
            }
            if (shopConditionOperatingV7.Jn() != null && shopConditionOperatingV7.Jn() != O.SUSPEND && shopConditionOperatingV7.Jn() != O.WALK_IN) {
                return j.f.f43446a;
            }
            Integer numMn2 = shopConditionV5Hn.Mn();
            return (shopConditionV5Hn.Nn() != E0.NORMAL || numMn2 == null) ? j.e.f43445a : new j.StandbyTime(numMn2.intValue());
        }

        private Companion() {
        }
    }
}
