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
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/a;", "", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4182a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/a$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;", "Ljava/util/Date;", "targetDate", "", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;Ljava/util/Date;)Ljava/util/List;", "c", "Lf8/a;", "openState", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "attraction", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b;", "b", "(Lf8/a;Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/ui/common/map/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0358a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f43410a;

            static {
                int[] iArr = new int[L.values().length];
                try {
                    iArr[L.PREPARATION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f43410a = iArr;
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private final List<AttractionConditionOperatingV5> a(AttractionConditionV7 attractionConditionV7, Date date) {
            W<AttractionConditionOperatingV5> wKn = attractionConditionV7.Kn();
            ArrayList arrayList = new ArrayList();
            for (AttractionConditionOperatingV5 attractionConditionOperatingV5 : wKn) {
                AttractionConditionOperatingV5 attractionConditionOperatingV6 = attractionConditionOperatingV5;
                if (date.before(attractionConditionOperatingV6.Fn()) || attractionConditionOperatingV6.Mn()) {
                    if (attractionConditionOperatingV6.Gn() != L.CLOSE_NOTICE) {
                        arrayList.add(attractionConditionOperatingV5);
                    }
                }
            }
            return arrayList;
        }

        private final List<AttractionConditionOperatingV5> c(AttractionConditionV7 attractionConditionV7, Date date) {
            W<AttractionConditionOperatingV5> wKn = attractionConditionV7.Kn();
            ArrayList arrayList = new ArrayList();
            for (AttractionConditionOperatingV5 attractionConditionOperatingV5 : wKn) {
                AttractionConditionOperatingV5 attractionConditionOperatingV6 = attractionConditionOperatingV5;
                if ((!date.before(attractionConditionOperatingV6.Fn()) && !attractionConditionOperatingV6.Mn()) || attractionConditionOperatingV6.Gn() == L.CLOSE_NOTICE) {
                    arrayList.add(attractionConditionOperatingV5);
                }
            }
            return arrayList;
        }

        public final AbstractC4183b b(OpenState openState, AttractionV2 attraction, Date targetDate) {
            C4448t.f(openState, "openState");
            C4448t.f(attraction, "attraction");
            C4448t.f(targetDate, "targetDate");
            AttractionConditionV7 attractionConditionV7In = attraction.In();
            if (attractionConditionV7In == null) {
                return AbstractC4183b.C0359b.f43412a;
            }
            List<AttractionConditionOperatingV5> listA = a(attractionConditionV7In, targetDate);
            N parkType = N.TDR;
            Area areaAn = attraction.an();
            boolean z10 = false;
            Object next = null;
            if (!(areaAn != null ? C4448t.a(areaAn.Gn(), Boolean.TRUE) : false)) {
                parkType = null;
            }
            if (parkType == null) {
                parkType = attraction.getParkType();
            }
            if (!openState.d(parkType)) {
                return AbstractC4183b.C0359b.f43412a;
            }
            if (attractionConditionV7In.Hn() == EnumC1455o.CANCEL) {
                return AbstractC4183b.C0359b.f43412a;
            }
            if (listA.isEmpty()) {
                Iterator<T> it = c(attractionConditionV7In, targetDate).iterator();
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
                    AttractionConditionOperatingV5 attractionConditionOperatingV5 = (AttractionConditionOperatingV5) next2;
                    if (targetDate.after(attractionConditionOperatingV5.Ln()) && (attractionConditionOperatingV5.Fn().after(targetDate) || attractionConditionOperatingV5.Mn())) {
                        if (z11) {
                            break;
                        }
                        obj = next2;
                        z11 = true;
                    }
                }
                AttractionConditionOperatingV5 attractionConditionOperatingV6 = (AttractionConditionOperatingV5) next;
                if (attractionConditionOperatingV6 != null) {
                    return (attractionConditionOperatingV6.Jn() == null || attractionConditionOperatingV6.Jn() == O.SUSPEND || attractionConditionOperatingV6.Jn() == O.WALK_IN) ? AbstractC4183b.C0359b.f43412a : AbstractC4183b.c.f43413a;
                }
                return AbstractC4183b.C0359b.f43412a;
            }
            Iterator<T> it2 = listA.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    Date dateFn = ((AttractionConditionOperatingV5) next).Fn();
                    do {
                        Object next3 = it2.next();
                        Date dateFn2 = ((AttractionConditionOperatingV5) next3).Fn();
                        if (dateFn.compareTo(dateFn2) > 0) {
                            next = next3;
                            dateFn = dateFn2;
                        }
                    } while (it2.hasNext());
                }
            }
            AttractionConditionOperatingV5 attractionConditionOperatingV7 = (AttractionConditionOperatingV5) next;
            if (attractionConditionOperatingV7 == null) {
                com.google.firebase.crashlytics.a.a().d(new Exception(p144kotlin.jvm.internal.O.b(Companion.class).getSimpleName() + " - operating is empty."));
                return AbstractC4183b.C0359b.f43412a;
            }
            L lGn = attractionConditionOperatingV7.Gn();
            if ((lGn == null ? -1 : C0358a.f43410a[lGn.ordinal()]) == 1) {
                return openState.b(attraction.getParkType()) ? AbstractC4183b.C0359b.f43412a : new AbstractC4183b.CurtainTime(attractionConditionOperatingV7);
            }
            if (targetDate.after(attractionConditionOperatingV7.Ln()) && (attractionConditionOperatingV7.Fn().after(targetDate) || attractionConditionOperatingV7.Mn())) {
                z10 = true;
            }
            if (!z10) {
                Integer numRn = attractionConditionV7In.Rn();
                return (attractionConditionV7In.Sn() != E0.NORMAL || numRn == null) ? AbstractC4183b.e.f43415a : new AbstractC4183b.StandbyTime(numRn.intValue());
            }
            if (attractionConditionOperatingV7.Jn() != null && attractionConditionOperatingV7.Jn() != O.SUSPEND && attractionConditionOperatingV7.Jn() != O.WALK_IN) {
                return AbstractC4183b.f.f43416a;
            }
            Integer numRn2 = attractionConditionV7In.Rn();
            return (attractionConditionV7In.Sn() != E0.NORMAL || numRn2 == null) ? AbstractC4183b.e.f43415a : new AbstractC4183b.StandbyTime(numRn2.intValue());
        }

        private Companion() {
        }
    }
}
