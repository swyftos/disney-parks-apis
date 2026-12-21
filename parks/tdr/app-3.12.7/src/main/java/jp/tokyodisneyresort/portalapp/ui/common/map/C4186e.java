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
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GreetingClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/e;", "", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4186e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GreetingClusterItemIcon.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/e$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;", "Ljava/util/Date;", "targetDate", "", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingV5;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;Ljava/util/Date;)Ljava/util/List;", "c", "Lf8/a;", "openState", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "greeting", "Ljp/tokyodisneyresort/portalapp/ui/common/map/f;", "b", "(Lf8/a;Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/ui/common/map/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GreetingClusterItemIcon.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0361a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f43423a;

            static {
                int[] iArr = new int[L.values().length];
                try {
                    iArr[L.PREPARATION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f43423a = iArr;
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private final List<GreetingOperatingV5> a(GreetingConditionV5 greetingConditionV5, Date date) {
            W<GreetingOperatingV5> wLn = greetingConditionV5.Ln();
            ArrayList arrayList = new ArrayList();
            for (GreetingOperatingV5 greetingOperatingV5 : wLn) {
                GreetingOperatingV5 greetingOperatingV6 = greetingOperatingV5;
                if (date.before(greetingOperatingV6.Fn()) || greetingOperatingV6.Mn()) {
                    if (greetingOperatingV6.Gn() != L.CLOSE_NOTICE) {
                        arrayList.add(greetingOperatingV5);
                    }
                }
            }
            return arrayList;
        }

        private final List<GreetingOperatingV5> c(GreetingConditionV5 greetingConditionV5, Date date) {
            W<GreetingOperatingV5> wLn = greetingConditionV5.Ln();
            ArrayList arrayList = new ArrayList();
            for (GreetingOperatingV5 greetingOperatingV5 : wLn) {
                GreetingOperatingV5 greetingOperatingV6 = greetingOperatingV5;
                if ((!date.before(greetingOperatingV6.Fn()) && !greetingOperatingV6.Mn()) || greetingOperatingV6.Gn() == L.CLOSE_NOTICE) {
                    arrayList.add(greetingOperatingV5);
                }
            }
            return arrayList;
        }

        public final AbstractC4187f b(OpenState openState, Greeting greeting, Date targetDate) {
            C4448t.f(openState, "openState");
            C4448t.f(greeting, "greeting");
            C4448t.f(targetDate, "targetDate");
            GreetingConditionV5 greetingConditionV5Hn = greeting.Hn();
            if (greetingConditionV5Hn == null) {
                return AbstractC4187f.b.f43425a;
            }
            List<GreetingOperatingV5> listA = a(greetingConditionV5Hn, targetDate);
            N parkType = N.TDR;
            Area areaAn = greeting.an();
            boolean z10 = false;
            Object next = null;
            if (!(areaAn != null ? C4448t.a(areaAn.Gn(), Boolean.TRUE) : false)) {
                parkType = null;
            }
            if (parkType == null) {
                parkType = greeting.getParkType();
            }
            if (!openState.d(parkType)) {
                return AbstractC4187f.b.f43425a;
            }
            if (greetingConditionV5Hn.In() == EnumC1455o.CANCEL) {
                return AbstractC4187f.b.f43425a;
            }
            if (listA.isEmpty()) {
                Iterator<T> it = c(greetingConditionV5Hn, targetDate).iterator();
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
                    GreetingOperatingV5 greetingOperatingV5 = (GreetingOperatingV5) next2;
                    if (targetDate.after(greetingOperatingV5.Ln()) && (greetingOperatingV5.Fn().after(targetDate) || greetingOperatingV5.Mn())) {
                        if (z11) {
                            break;
                        }
                        obj = next2;
                        z11 = true;
                    }
                }
                GreetingOperatingV5 greetingOperatingV6 = (GreetingOperatingV5) next;
                if (greetingOperatingV6 != null) {
                    return (greetingOperatingV6.Jn() == null || greetingOperatingV6.Jn() == O.SUSPEND || greetingOperatingV6.Jn() == O.WALK_IN) ? AbstractC4187f.b.f43425a : AbstractC4187f.c.f43426a;
                }
                return AbstractC4187f.b.f43425a;
            }
            Iterator<T> it2 = listA.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    Date dateFn = ((GreetingOperatingV5) next).Fn();
                    do {
                        Object next3 = it2.next();
                        Date dateFn2 = ((GreetingOperatingV5) next3).Fn();
                        if (dateFn.compareTo(dateFn2) > 0) {
                            next = next3;
                            dateFn = dateFn2;
                        }
                    } while (it2.hasNext());
                }
            }
            GreetingOperatingV5 greetingOperatingV7 = (GreetingOperatingV5) next;
            if (greetingOperatingV7 == null) {
                com.google.firebase.crashlytics.a.a().d(new Exception(p144kotlin.jvm.internal.O.b(Companion.class).getSimpleName() + " - operating is empty."));
                return AbstractC4187f.b.f43425a;
            }
            L lGn = greetingOperatingV7.Gn();
            if ((lGn == null ? -1 : C0361a.f43423a[lGn.ordinal()]) == 1) {
                return openState.b(greeting.getParkType()) ? AbstractC4187f.b.f43425a : new AbstractC4187f.CurtainTime(greetingOperatingV7);
            }
            if (targetDate.after(greetingOperatingV7.Ln()) && (greetingOperatingV7.Fn().after(targetDate) || greetingOperatingV7.Mn())) {
                z10 = true;
            }
            if (!z10) {
                Integer numMn = greetingConditionV5Hn.Mn();
                return (greetingConditionV5Hn.Nn() != E0.NORMAL || numMn == null) ? AbstractC4187f.e.f43428a : new AbstractC4187f.StandbyTime(numMn.intValue());
            }
            if (greetingOperatingV7.Jn() != null && greetingOperatingV7.Jn() != O.SUSPEND && greetingOperatingV7.Jn() != O.WALK_IN) {
                return AbstractC4187f.C0362f.f43429a;
            }
            Integer numMn2 = greetingConditionV5Hn.Mn();
            return (greetingConditionV5Hn.Nn() != E0.NORMAL || numMn2 == null) ? AbstractC4187f.e.f43428a : new AbstractC4187f.StandbyTime(numMn2.intValue());
        }

        private Companion() {
        }
    }
}
