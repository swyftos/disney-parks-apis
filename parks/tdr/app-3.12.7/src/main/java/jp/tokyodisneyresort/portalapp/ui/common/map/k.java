package jp.tokyodisneyresort.portalapp.ui.common.map;

import L7.E0;
import L7.EnumC1455o;
import L7.L;
import L7.N;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;

/* JADX INFO: compiled from: SnapPhotoClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/k;", "", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SnapPhotoClusterItemIcon.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/k$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoConditionV5;", "Ljava/util/Date;", "targetDate", "", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoOperatingV5;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoConditionV5;Ljava/util/Date;)Ljava/util/List;", "Lf8/a;", "openState", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "snapPhoto", "Ljp/tokyodisneyresort/portalapp/ui/common/map/l;", "b", "(Lf8/a;Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/ui/common/map/l;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SnapPhotoClusterItemIcon.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0365a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f43448a;

            static {
                int[] iArr = new int[L.values().length];
                try {
                    iArr[L.PREPARATION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f43448a = iArr;
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private final List<SnapPhotoOperatingV5> a(SnapPhotoConditionV5 snapPhotoConditionV5, Date date) {
            W<SnapPhotoOperatingV5> wJn = snapPhotoConditionV5.Jn();
            ArrayList arrayList = new ArrayList();
            for (SnapPhotoOperatingV5 snapPhotoOperatingV5 : wJn) {
                SnapPhotoOperatingV5 snapPhotoOperatingV6 = snapPhotoOperatingV5;
                if (date.before(snapPhotoOperatingV6.Fn()) || snapPhotoOperatingV6.Kn()) {
                    if (snapPhotoOperatingV6.Gn() != L.CLOSE_NOTICE) {
                        arrayList.add(snapPhotoOperatingV5);
                    }
                }
            }
            return arrayList;
        }

        public final l b(OpenState openState, SnapPhoto snapPhoto, Date targetDate) {
            C4448t.f(openState, "openState");
            C4448t.f(snapPhoto, "snapPhoto");
            C4448t.f(targetDate, "targetDate");
            SnapPhotoConditionV5 snapPhotoConditionV5Gn = snapPhoto.Gn();
            if (snapPhotoConditionV5Gn == null) {
                return l.b.f43450a;
            }
            List<SnapPhotoOperatingV5> listA = a(snapPhotoConditionV5Gn, targetDate);
            N parkType = N.TDR;
            Area areaAn = snapPhoto.an();
            Object next = null;
            if (!(areaAn != null ? C4448t.a(areaAn.Gn(), Boolean.TRUE) : false)) {
                parkType = null;
            }
            if (parkType == null) {
                parkType = snapPhoto.getParkType();
            }
            if (!openState.d(parkType)) {
                return l.b.f43450a;
            }
            if (snapPhotoConditionV5Gn.Gn() == EnumC1455o.CANCEL) {
                return l.b.f43450a;
            }
            if (listA.isEmpty()) {
                return l.b.f43450a;
            }
            Iterator<T> it = listA.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Date dateFn = ((SnapPhotoOperatingV5) next).Fn();
                    do {
                        Object next2 = it.next();
                        Date dateFn2 = ((SnapPhotoOperatingV5) next2).Fn();
                        if (dateFn.compareTo(dateFn2) > 0) {
                            next = next2;
                            dateFn = dateFn2;
                        }
                    } while (it.hasNext());
                }
            }
            SnapPhotoOperatingV5 snapPhotoOperatingV5 = (SnapPhotoOperatingV5) next;
            if (snapPhotoOperatingV5 != null) {
                L lGn = snapPhotoOperatingV5.Gn();
                if ((lGn == null ? -1 : C0365a.f43448a[lGn.ordinal()]) == 1) {
                    return openState.b(snapPhoto.getParkType()) ? l.b.f43450a : new l.CurtainTime(snapPhotoOperatingV5);
                }
                Integer numKn = snapPhotoConditionV5Gn.Kn();
                return (snapPhotoConditionV5Gn.Ln() != E0.NORMAL || numKn == null) ? l.d.f43452a : new l.StandbyTime(numKn.intValue());
            }
            com.google.firebase.crashlytics.a.a().d(new Exception(O.b(Companion.class).getSimpleName() + " - operating is empty."));
            return l.b.f43450a;
        }

        private Companion() {
        }
    }
}
