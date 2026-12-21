package jp.tokyodisneyresort.portalapp.ui.common.map;

import L7.EnumC1455o;
import L7.L;
import L7.N;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntertainmentClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/c;", "", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4184c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EntertainmentClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0005*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\u000f*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/c$a;", "", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "Ljava/util/Date;", "targetDate", "a", "(Ljava/util/List;Ljava/util/Date;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;)Ljava/util/List;", "", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;Ljava/util/Date;)Z", "f", "Lf8/a;", "openState", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "Ljp/tokyodisneyresort/portalapp/ui/common/map/d;", "c", "(Lf8/a;Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/ui/common/map/d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private final List<EntertainmentOperatingV7> a(List<? extends EntertainmentOperatingV7> list, Date date) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                EntertainmentOperatingV7 entertainmentOperatingV7 = (EntertainmentOperatingV7) obj;
                if ((entertainmentOperatingV7.Fn() != null && date.before(entertainmentOperatingV7.Fn())) || entertainmentOperatingV7.Pn()) {
                    if (entertainmentOperatingV7.Hn() != L.CLOSE_NOTICE) {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        }

        private final List<EntertainmentOperatingV7> b(EntertainmentConditionV7 entertainmentConditionV7) {
            W<EntertainmentOperatingV7> wIn = entertainmentConditionV7.In();
            ArrayList arrayList = new ArrayList();
            for (EntertainmentOperatingV7 entertainmentOperatingV7 : wIn) {
                EntertainmentOperatingV7 entertainmentOperatingV8 = entertainmentOperatingV7;
                if (entertainmentOperatingV8.Fn() != null || entertainmentOperatingV8.Pn()) {
                    arrayList.add(entertainmentOperatingV7);
                }
            }
            return arrayList;
        }

        private final EntertainmentOperatingV7 d(EntertainmentConditionV7 entertainmentConditionV7, Date date) {
            Object obj;
            W<EntertainmentOperatingV7> wIn = entertainmentConditionV7.In();
            ArrayList arrayList = new ArrayList();
            for (EntertainmentOperatingV7 entertainmentOperatingV7 : wIn) {
                EntertainmentOperatingV7 entertainmentOperatingV8 = entertainmentOperatingV7;
                if (entertainmentOperatingV8.On().after(date) && entertainmentOperatingV8.Hn() != L.CLOSE_NOTICE) {
                    arrayList.add(entertainmentOperatingV7);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    Date dateOn = ((EntertainmentOperatingV7) next).On();
                    do {
                        Object next2 = it.next();
                        Date dateOn2 = ((EntertainmentOperatingV7) next2).On();
                        if (dateOn.compareTo(dateOn2) > 0) {
                            next = next2;
                            dateOn = dateOn2;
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
            Date dateFn;
            W<EntertainmentOperatingV7> wIn = entertainmentConditionV7.In();
            if (wIn != null && wIn.isEmpty()) {
                return false;
            }
            for (EntertainmentOperatingV7 entertainmentOperatingV7 : wIn) {
                if (entertainmentOperatingV7.Fn() != null || entertainmentOperatingV7.Pn()) {
                    if (entertainmentOperatingV7.Pn() || ((dateFn = entertainmentOperatingV7.Fn()) != null && dateFn.after(date))) {
                        if (entertainmentOperatingV7.Hn() != L.CLOSE_NOTICE) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        private final boolean f(EntertainmentConditionV7 entertainmentConditionV7, Date date) {
            W<EntertainmentOperatingV7> wIn = entertainmentConditionV7.In();
            if (wIn != null && wIn.isEmpty()) {
                return false;
            }
            for (EntertainmentOperatingV7 entertainmentOperatingV7 : wIn) {
                if (entertainmentOperatingV7.Fn() == null && !entertainmentOperatingV7.Pn() && entertainmentOperatingV7.On().after(date) && entertainmentOperatingV7.Hn() != L.CLOSE_NOTICE) {
                    return true;
                }
            }
            return false;
        }

        public final AbstractC4185d c(OpenState openState, Entertainment entertainment, Date targetDate) {
            C4448t.f(openState, "openState");
            C4448t.f(entertainment, "entertainment");
            C4448t.f(targetDate, "targetDate");
            EntertainmentConditionV7 entertainmentConditionV7Gn = entertainment.Gn();
            if (entertainmentConditionV7Gn == null) {
                return AbstractC4185d.b.f43419a;
            }
            List<EntertainmentOperatingV7> listB = b(entertainmentConditionV7Gn);
            N parkType = N.TDR;
            Area areaAn = entertainment.an();
            Object next = null;
            if (!(areaAn != null ? C4448t.a(areaAn.Gn(), Boolean.TRUE) : false)) {
                parkType = null;
            }
            if (parkType == null) {
                parkType = entertainment.getParkType();
            }
            boolean zE = !listB.isEmpty() ? e(entertainmentConditionV7Gn, targetDate) : f(entertainmentConditionV7Gn, targetDate);
            if (!openState.d(parkType)) {
                return AbstractC4185d.b.f43419a;
            }
            if (entertainmentConditionV7Gn.Fn() == EnumC1455o.CANCEL) {
                return AbstractC4185d.b.f43419a;
            }
            if (entertainment.Sn()) {
                return zE ? AbstractC4185d.C0360d.f43421a : AbstractC4185d.b.f43419a;
            }
            EntertainmentConditionV7 entertainmentConditionV7Gn2 = entertainment.Gn();
            if ((entertainmentConditionV7Gn2 != null ? entertainmentConditionV7Gn2.Fn() : null) == EnumC1455o.CONFIRM_SCHEDULE) {
                return zE ? AbstractC4185d.c.f43420a : AbstractC4185d.b.f43419a;
            }
            if (listB.isEmpty()) {
                EntertainmentOperatingV7 entertainmentOperatingV7D = d(entertainmentConditionV7Gn, targetDate);
                return entertainmentOperatingV7D == null ? AbstractC4185d.b.f43419a : new AbstractC4185d.CurtainTime(entertainmentOperatingV7D);
            }
            List<EntertainmentOperatingV7> listA = a(listB, targetDate);
            if (listA.isEmpty()) {
                return AbstractC4185d.b.f43419a;
            }
            Iterator<T> it = listA.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Date dateOn = ((EntertainmentOperatingV7) next).On();
                    do {
                        Object next2 = it.next();
                        Date dateOn2 = ((EntertainmentOperatingV7) next2).On();
                        if (dateOn.compareTo(dateOn2) > 0) {
                            next = next2;
                            dateOn = dateOn2;
                        }
                    } while (it.hasNext());
                }
            }
            EntertainmentOperatingV7 entertainmentOperatingV7 = (EntertainmentOperatingV7) next;
            if (entertainmentOperatingV7 != null) {
                return new AbstractC4185d.CurtainTime(entertainmentOperatingV7);
            }
            com.google.firebase.crashlytics.a.a().d(new Exception(O.b(Companion.class).getSimpleName() + " - operating is empty."));
            return AbstractC4185d.b.f43419a;
        }

        private Companion() {
        }
    }
}
