package jp.tokyodisneyresort.portalapp.ui.common.map;

import O7.L;
import O7.N;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntertainmentClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/c;", "", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1090c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EntertainmentClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0005*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\u000f*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/c$a;", "", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "Ljava/util/Date;", "targetDate", "a", "(Ljava/util/List;Ljava/util/Date;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;)Ljava/util/List;", "", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;Ljava/util/Date;)Z", "f", "Lg8/a;", "openState", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "Ljp/tokyodisneyresort/portalapp/ui/common/map/d;", "c", "(Lg8/a;Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/ui/common/map/d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        private final List<EntertainmentOperatingV7> a(List<? extends EntertainmentOperatingV7> list, Date date) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                EntertainmentOperatingV7 entertainmentOperatingV7 = (EntertainmentOperatingV7) obj;
                if ((entertainmentOperatingV7.Zm() != null && date.before(entertainmentOperatingV7.Zm())) || entertainmentOperatingV7.jn()) {
                    if (entertainmentOperatingV7.bn() != L.d) {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        }

        private final List<EntertainmentOperatingV7> b(EntertainmentConditionV7 entertainmentConditionV7) {
            W wCn = entertainmentConditionV7.cn();
            ArrayList arrayList = new ArrayList();
            for (Object obj : wCn) {
                EntertainmentOperatingV7 entertainmentOperatingV7 = (EntertainmentOperatingV7) obj;
                if (entertainmentOperatingV7.Zm() != null || entertainmentOperatingV7.jn()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        private final EntertainmentOperatingV7 d(EntertainmentConditionV7 entertainmentConditionV7, Date date) {
            Object obj;
            W wCn = entertainmentConditionV7.cn();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : wCn) {
                EntertainmentOperatingV7 entertainmentOperatingV7 = (EntertainmentOperatingV7) obj2;
                if (entertainmentOperatingV7.in().after(date) && entertainmentOperatingV7.bn() != L.d) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    Date dateIn = ((EntertainmentOperatingV7) next).in();
                    do {
                        Object next2 = it.next();
                        Date dateIn2 = ((EntertainmentOperatingV7) next2).in();
                        if (dateIn.compareTo(dateIn2) > 0) {
                            next = next2;
                            dateIn = dateIn2;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            return (EntertainmentOperatingV7) obj;
        }

        private final boolean e(EntertainmentConditionV7 entertainmentConditionV7, Date date) {
            Date dateZm;
            W<EntertainmentOperatingV7> wCn = entertainmentConditionV7.cn();
            if (wCn != null && wCn.isEmpty()) {
                return false;
            }
            for (EntertainmentOperatingV7 entertainmentOperatingV7 : wCn) {
                if (entertainmentOperatingV7.Zm() != null || entertainmentOperatingV7.jn()) {
                    if (entertainmentOperatingV7.jn() || ((dateZm = entertainmentOperatingV7.Zm()) != null && dateZm.after(date))) {
                        if (entertainmentOperatingV7.bn() != L.d) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        private final boolean f(EntertainmentConditionV7 entertainmentConditionV7, Date date) {
            W<EntertainmentOperatingV7> wCn = entertainmentConditionV7.cn();
            if (wCn != null && wCn.isEmpty()) {
                return false;
            }
            for (EntertainmentOperatingV7 entertainmentOperatingV7 : wCn) {
                if (entertainmentOperatingV7.Zm() == null && !entertainmentOperatingV7.jn() && entertainmentOperatingV7.in().after(date) && entertainmentOperatingV7.bn() != L.d) {
                    return true;
                }
            }
            return false;
        }

        public final AbstractC1091d c(g8.a openState, Entertainment entertainment, Date targetDate) {
            C1346t.f(openState, "openState");
            C1346t.f(entertainment, "entertainment");
            C1346t.f(targetDate, "targetDate");
            EntertainmentConditionV7 entertainmentConditionV7An = entertainment.an();
            if (entertainmentConditionV7An == null) {
                return AbstractC1091d.b.a;
            }
            List<EntertainmentOperatingV7> listB = b(entertainmentConditionV7An);
            N nK6 = N.d;
            Area areaWm = entertainment.wm();
            Object next = null;
            if (!(areaWm != null ? C1346t.a(areaWm.an(), Boolean.TRUE) : false)) {
                nK6 = null;
            }
            if (nK6 == null) {
                nK6 = entertainment.K6();
            }
            boolean zE = !listB.isEmpty() ? e(entertainmentConditionV7An, targetDate) : f(entertainmentConditionV7An, targetDate);
            if (!openState.d(nK6)) {
                return AbstractC1091d.b.a;
            }
            if (entertainmentConditionV7An.Zm() == O7.o.b) {
                return AbstractC1091d.b.a;
            }
            if (entertainment.mn()) {
                return zE ? AbstractC1091d.C0091d.a : AbstractC1091d.b.a;
            }
            EntertainmentConditionV7 entertainmentConditionV7An2 = entertainment.an();
            if ((entertainmentConditionV7An2 != null ? entertainmentConditionV7An2.Zm() : null) == O7.o.d) {
                return zE ? AbstractC1091d.c.a : AbstractC1091d.b.a;
            }
            if (listB.isEmpty()) {
                EntertainmentOperatingV7 entertainmentOperatingV7D = d(entertainmentConditionV7An, targetDate);
                return entertainmentOperatingV7D == null ? AbstractC1091d.b.a : new AbstractC1091d.CurtainTime(entertainmentOperatingV7D);
            }
            List<EntertainmentOperatingV7> listA = a(listB, targetDate);
            if (listA.isEmpty()) {
                return AbstractC1091d.b.a;
            }
            Iterator<T> it = listA.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Date dateIn = ((EntertainmentOperatingV7) next).in();
                    do {
                        Object next2 = it.next();
                        Date dateIn2 = ((EntertainmentOperatingV7) next2).in();
                        if (dateIn.compareTo(dateIn2) > 0) {
                            next = next2;
                            dateIn = dateIn2;
                        }
                    } while (it.hasNext());
                }
            }
            EntertainmentOperatingV7 entertainmentOperatingV7 = (EntertainmentOperatingV7) next;
            if (entertainmentOperatingV7 != null) {
                return new AbstractC1091d.CurtainTime(entertainmentOperatingV7);
            }
            com.google.firebase.crashlytics.a.a().d(new Exception(O.b(Companion.class).getSimpleName() + " - operating is empty."));
            return AbstractC1091d.b.a;
        }

        private Companion() {
        }
    }
}
