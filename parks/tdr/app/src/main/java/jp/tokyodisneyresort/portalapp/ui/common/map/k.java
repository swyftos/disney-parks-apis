package jp.tokyodisneyresort.portalapp.ui.common.map;

import O7.E0;
import O7.L;
import O7.N;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;

/* JADX INFO: compiled from: SnapPhotoClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/k;", "", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SnapPhotoClusterItemIcon.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/k$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoConditionV5;", "Ljava/util/Date;", "targetDate", "", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoOperatingV5;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoConditionV5;Ljava/util/Date;)Ljava/util/List;", "Lg8/a;", "openState", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "snapPhoto", "Ljp/tokyodisneyresort/portalapp/ui/common/map/l;", "b", "(Lg8/a;Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/ui/common/map/l;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SnapPhotoClusterItemIcon.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class C0096a {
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

        private final List<SnapPhotoOperatingV5> a(SnapPhotoConditionV5 snapPhotoConditionV5, Date date) {
            W wDn = snapPhotoConditionV5.dn();
            ArrayList arrayList = new ArrayList();
            for (Object obj : wDn) {
                SnapPhotoOperatingV5 snapPhotoOperatingV5 = (SnapPhotoOperatingV5) obj;
                if (date.before(snapPhotoOperatingV5.Zm()) || snapPhotoOperatingV5.en()) {
                    if (snapPhotoOperatingV5.an() != L.d) {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        }

        public final l b(g8.a openState, SnapPhoto snapPhoto, Date targetDate) {
            C1346t.f(openState, "openState");
            C1346t.f(snapPhoto, "snapPhoto");
            C1346t.f(targetDate, "targetDate");
            SnapPhotoConditionV5 snapPhotoConditionV5An = snapPhoto.an();
            if (snapPhotoConditionV5An == null) {
                return l.b.a;
            }
            List<SnapPhotoOperatingV5> listA = a(snapPhotoConditionV5An, targetDate);
            N nK6 = N.d;
            Area areaWm = snapPhoto.wm();
            Object next = null;
            if (!(areaWm != null ? C1346t.a(areaWm.an(), Boolean.TRUE) : false)) {
                nK6 = null;
            }
            if (nK6 == null) {
                nK6 = snapPhoto.K6();
            }
            if (!openState.d(nK6)) {
                return l.b.a;
            }
            if (snapPhotoConditionV5An.an() == O7.o.b) {
                return l.b.a;
            }
            if (listA.isEmpty()) {
                return l.b.a;
            }
            Iterator<T> it = listA.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Date dateZm = ((SnapPhotoOperatingV5) next).Zm();
                    do {
                        Object next2 = it.next();
                        Date dateZm2 = ((SnapPhotoOperatingV5) next2).Zm();
                        if (dateZm.compareTo(dateZm2) > 0) {
                            next = next2;
                            dateZm = dateZm2;
                        }
                    } while (it.hasNext());
                }
            }
            SnapPhotoOperatingV5 snapPhotoOperatingV5 = (SnapPhotoOperatingV5) next;
            if (snapPhotoOperatingV5 != null) {
                L lAn = snapPhotoOperatingV5.an();
                if ((lAn == null ? -1 : C0096a.a[lAn.ordinal()]) == 1) {
                    return openState.b(snapPhoto.K6()) ? l.b.a : new l.CurtainTime(snapPhotoOperatingV5);
                }
                Integer numEn = snapPhotoConditionV5An.en();
                return (snapPhotoConditionV5An.fn() != E0.b || numEn == null) ? l.d.a : new l.StandbyTime(numEn.intValue());
            }
            com.google.firebase.crashlytics.a.a().d(new Exception(O.b(Companion.class).getSimpleName() + " - operating is empty."));
            return l.b.a;
        }

        private Companion() {
        }
    }
}
