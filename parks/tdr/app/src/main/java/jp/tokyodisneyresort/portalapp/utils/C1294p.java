package jp.tokyodisneyresort.portalapp.utils;

import U7.C1921e;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DateUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\b\u001a#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"\u0011\u0010\t\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0011\u0010\u000b\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\f"}, d2 = {"Ljava/util/Date;", "startDate", "", "days", "", "a", "(Ljava/util/Date;I)Ljava/util/List;", "b", "()Ljava/util/Date;", "dateOfFirstTime", "c", "dateOfLastTime", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1294p {
    public static final List<Date> a(Date startDate, int i) throws IllegalAccessException {
        C1346t.f(startDate, "startDate");
        if (i < 1) {
            throw new IllegalAccessException();
        }
        Pa.e eVarK = Pa.f.k(0, i);
        ArrayList arrayList = new ArrayList(C1321q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            int iA = ((p032kotlin.collections.K) it).a();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(startDate);
            calendar.add(5, iA);
            C1346t.e(calendar, "apply(...)");
            arrayList.add(C1921e.e(calendar).getTime());
        }
        return arrayList;
    }

    public static final Date b() {
        Calendar calendar = Calendar.getInstance();
        C1346t.e(calendar, "getInstance(...)");
        Date time = C1921e.e(calendar).getTime();
        C1346t.e(time, "getTime(...)");
        return time;
    }

    public static final Date c() {
        Calendar calendar = Calendar.getInstance();
        C1346t.e(calendar, "getInstance(...)");
        Date time = C1921e.f(calendar).getTime();
        C1346t.e(time, "getTime(...)");
        return time;
    }
}
