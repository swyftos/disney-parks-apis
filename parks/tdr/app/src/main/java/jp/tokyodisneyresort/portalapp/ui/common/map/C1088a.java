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
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/a;", "", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1088a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/a$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;", "Ljava/util/Date;", "targetDate", "", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;Ljava/util/Date;)Ljava/util/List;", "c", "Lg8/a;", "openState", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "attraction", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b;", "b", "(Lg8/a;Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/ui/common/map/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class C0089a {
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

        private final List<AttractionConditionOperatingV5> a(AttractionConditionV7 attractionConditionV7, Date date) {
            W wEn = attractionConditionV7.en();
            ArrayList arrayList = new ArrayList();
            for (Object obj : wEn) {
                AttractionConditionOperatingV5 attractionConditionOperatingV5 = (AttractionConditionOperatingV5) obj;
                if (date.before(attractionConditionOperatingV5.Zm()) || attractionConditionOperatingV5.gn()) {
                    if (attractionConditionOperatingV5.an() != L.d) {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        }

        private final List<AttractionConditionOperatingV5> c(AttractionConditionV7 attractionConditionV7, Date date) {
            W wEn = attractionConditionV7.en();
            ArrayList arrayList = new ArrayList();
            for (Object obj : wEn) {
                AttractionConditionOperatingV5 attractionConditionOperatingV5 = (AttractionConditionOperatingV5) obj;
                if ((!date.before(attractionConditionOperatingV5.Zm()) && !attractionConditionOperatingV5.gn()) || attractionConditionOperatingV5.an() == L.d) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final AbstractC1089b b(g8.a openState, AttractionV2 attraction, Date targetDate) {
            C1346t.f(openState, "openState");
            C1346t.f(attraction, "attraction");
            C1346t.f(targetDate, "targetDate");
            AttractionConditionV7 attractionConditionV7Cn = attraction.cn();
            if (attractionConditionV7Cn == null) {
                return AbstractC1089b.C0090b.a;
            }
            List<AttractionConditionOperatingV5> listA = a(attractionConditionV7Cn, targetDate);
            N nK6 = N.d;
            Area areaWm = attraction.wm();
            boolean z = false;
            Object next = null;
            if (!(areaWm != null ? C1346t.a(areaWm.an(), Boolean.TRUE) : false)) {
                nK6 = null;
            }
            if (nK6 == null) {
                nK6 = attraction.K6();
            }
            if (!openState.d(nK6)) {
                return AbstractC1089b.C0090b.a;
            }
            if (attractionConditionV7Cn.bn() == O7.o.b) {
                return AbstractC1089b.C0090b.a;
            }
            if (listA.isEmpty()) {
                Iterator<T> it = c(attractionConditionV7Cn, targetDate).iterator();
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
                    AttractionConditionOperatingV5 attractionConditionOperatingV5 = (AttractionConditionOperatingV5) next2;
                    if (targetDate.after(attractionConditionOperatingV5.fn()) && (attractionConditionOperatingV5.Zm().after(targetDate) || attractionConditionOperatingV5.gn())) {
                        if (z2) {
                            break;
                        }
                        obj = next2;
                        z2 = true;
                    }
                }
                AttractionConditionOperatingV5 attractionConditionOperatingV6 = (AttractionConditionOperatingV5) next;
                if (attractionConditionOperatingV6 != null) {
                    return (attractionConditionOperatingV6.dn() == null || attractionConditionOperatingV6.dn() == O.h || attractionConditionOperatingV6.dn() == O.f) ? AbstractC1089b.C0090b.a : AbstractC1089b.c.a;
                }
                return AbstractC1089b.C0090b.a;
            }
            Iterator<T> it2 = listA.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    Date dateZm = ((AttractionConditionOperatingV5) next).Zm();
                    do {
                        Object next3 = it2.next();
                        Date dateZm2 = ((AttractionConditionOperatingV5) next3).Zm();
                        if (dateZm.compareTo(dateZm2) > 0) {
                            next = next3;
                            dateZm = dateZm2;
                        }
                    } while (it2.hasNext());
                }
            }
            AttractionConditionOperatingV5 attractionConditionOperatingV7 = (AttractionConditionOperatingV5) next;
            if (attractionConditionOperatingV7 == null) {
                com.google.firebase.crashlytics.a.a().d(new Exception(p032kotlin.jvm.internal.O.b(Companion.class).getSimpleName() + " - operating is empty."));
                return AbstractC1089b.C0090b.a;
            }
            L lAn = attractionConditionOperatingV7.an();
            if ((lAn == null ? -1 : C0089a.a[lAn.ordinal()]) == 1) {
                return openState.b(attraction.K6()) ? AbstractC1089b.C0090b.a : new AbstractC1089b.CurtainTime(attractionConditionOperatingV7);
            }
            if (targetDate.after(attractionConditionOperatingV7.fn()) && (attractionConditionOperatingV7.Zm().after(targetDate) || attractionConditionOperatingV7.gn())) {
                z = true;
            }
            if (!z) {
                Integer numLn = attractionConditionV7Cn.ln();
                return (attractionConditionV7Cn.mn() != E0.b || numLn == null) ? AbstractC1089b.e.a : new AbstractC1089b.StandbyTime(numLn.intValue());
            }
            if (attractionConditionOperatingV7.dn() != null && attractionConditionOperatingV7.dn() != O.h && attractionConditionOperatingV7.dn() != O.f) {
                return AbstractC1089b.f.a;
            }
            Integer numLn2 = attractionConditionV7Cn.ln();
            return (attractionConditionV7Cn.mn() != E0.b || numLn2 == null) ? AbstractC1089b.e.a : new AbstractC1089b.StandbyTime(numLn2.intValue());
        }

        private Companion() {
        }
    }
}
