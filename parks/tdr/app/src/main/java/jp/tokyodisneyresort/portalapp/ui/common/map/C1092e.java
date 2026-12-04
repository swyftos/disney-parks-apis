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
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GreetingClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/e;", "", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1092e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GreetingClusterItemIcon.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/e$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;", "Ljava/util/Date;", "targetDate", "", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingV5;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;Ljava/util/Date;)Ljava/util/List;", "c", "Lg8/a;", "openState", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "greeting", "Ljp/tokyodisneyresort/portalapp/ui/common/map/f;", "b", "(Lg8/a;Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/ui/common/map/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GreetingClusterItemIcon.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class C0092a {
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

        private final List<GreetingOperatingV5> a(GreetingConditionV5 greetingConditionV5, Date date) {
            W wFn = greetingConditionV5.fn();
            ArrayList arrayList = new ArrayList();
            for (Object obj : wFn) {
                GreetingOperatingV5 greetingOperatingV5 = (GreetingOperatingV5) obj;
                if (date.before(greetingOperatingV5.Zm()) || greetingOperatingV5.gn()) {
                    if (greetingOperatingV5.an() != L.d) {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        }

        private final List<GreetingOperatingV5> c(GreetingConditionV5 greetingConditionV5, Date date) {
            W wFn = greetingConditionV5.fn();
            ArrayList arrayList = new ArrayList();
            for (Object obj : wFn) {
                GreetingOperatingV5 greetingOperatingV5 = (GreetingOperatingV5) obj;
                if ((!date.before(greetingOperatingV5.Zm()) && !greetingOperatingV5.gn()) || greetingOperatingV5.an() == L.d) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final AbstractC1093f b(g8.a openState, Greeting greeting, Date targetDate) {
            C1346t.f(openState, "openState");
            C1346t.f(greeting, "greeting");
            C1346t.f(targetDate, "targetDate");
            GreetingConditionV5 greetingConditionV5Bn = greeting.bn();
            if (greetingConditionV5Bn == null) {
                return AbstractC1093f.b.a;
            }
            List<GreetingOperatingV5> listA = a(greetingConditionV5Bn, targetDate);
            N nK6 = N.d;
            Area areaWm = greeting.wm();
            boolean z = false;
            Object next = null;
            if (!(areaWm != null ? C1346t.a(areaWm.an(), Boolean.TRUE) : false)) {
                nK6 = null;
            }
            if (nK6 == null) {
                nK6 = greeting.K6();
            }
            if (!openState.d(nK6)) {
                return AbstractC1093f.b.a;
            }
            if (greetingConditionV5Bn.cn() == O7.o.b) {
                return AbstractC1093f.b.a;
            }
            if (listA.isEmpty()) {
                Iterator<T> it = c(greetingConditionV5Bn, targetDate).iterator();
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
                    GreetingOperatingV5 greetingOperatingV5 = (GreetingOperatingV5) next2;
                    if (targetDate.after(greetingOperatingV5.fn()) && (greetingOperatingV5.Zm().after(targetDate) || greetingOperatingV5.gn())) {
                        if (z2) {
                            break;
                        }
                        obj = next2;
                        z2 = true;
                    }
                }
                GreetingOperatingV5 greetingOperatingV6 = (GreetingOperatingV5) next;
                if (greetingOperatingV6 != null) {
                    return (greetingOperatingV6.dn() == null || greetingOperatingV6.dn() == O.h || greetingOperatingV6.dn() == O.f) ? AbstractC1093f.b.a : AbstractC1093f.c.a;
                }
                return AbstractC1093f.b.a;
            }
            Iterator<T> it2 = listA.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    Date dateZm = ((GreetingOperatingV5) next).Zm();
                    do {
                        Object next3 = it2.next();
                        Date dateZm2 = ((GreetingOperatingV5) next3).Zm();
                        if (dateZm.compareTo(dateZm2) > 0) {
                            next = next3;
                            dateZm = dateZm2;
                        }
                    } while (it2.hasNext());
                }
            }
            GreetingOperatingV5 greetingOperatingV7 = (GreetingOperatingV5) next;
            if (greetingOperatingV7 == null) {
                com.google.firebase.crashlytics.a.a().d(new Exception(p032kotlin.jvm.internal.O.b(Companion.class).getSimpleName() + " - operating is empty."));
                return AbstractC1093f.b.a;
            }
            L lAn = greetingOperatingV7.an();
            if ((lAn == null ? -1 : C0092a.a[lAn.ordinal()]) == 1) {
                return openState.b(greeting.K6()) ? AbstractC1093f.b.a : new AbstractC1093f.CurtainTime(greetingOperatingV7);
            }
            if (targetDate.after(greetingOperatingV7.fn()) && (greetingOperatingV7.Zm().after(targetDate) || greetingOperatingV7.gn())) {
                z = true;
            }
            if (!z) {
                Integer numGn = greetingConditionV5Bn.gn();
                return (greetingConditionV5Bn.hn() != E0.b || numGn == null) ? AbstractC1093f.e.a : new AbstractC1093f.StandbyTime(numGn.intValue());
            }
            if (greetingOperatingV7.dn() != null && greetingOperatingV7.dn() != O.h && greetingOperatingV7.dn() != O.f) {
                return AbstractC1093f.C0093f.a;
            }
            Integer numGn2 = greetingConditionV5Bn.gn();
            return (greetingConditionV5Bn.hn() != E0.b || numGn2 == null) ? AbstractC1093f.e.a : new AbstractC1093f.StandbyTime(numGn2.intValue());
        }

        private Companion() {
        }
    }
}
