package jp.tokyodisneyresort.portalapp.utils;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5715e;

/* JADX INFO: compiled from: DateUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\b\u001a#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"\u0011\u0010\t\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0011\u0010\u000b\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\f"}, d2 = {"Ljava/util/Date;", "startDate", "", "days", "", "a", "(Ljava/util/Date;I)Ljava/util/List;", "b", "()Ljava/util/Date;", "dateOfFirstTime", "c", "dateOfLastTime", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class r {
    public static final List<Date> a(Date startDate, int i10) {
        C4448t.f(startDate, "startDate");
        if (i10 < 1) {
            throw new IllegalAccessException();
        }
        Pa.e eVarK = Pa.f.k(0, i10);
        ArrayList arrayList = new ArrayList(C4423q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            int iA = ((p144kotlin.collections.K) it).a();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(startDate);
            calendar.add(5, iA);
            C4448t.e(calendar, "apply(...)");
            arrayList.add(C5715e.e(calendar).getTime());
        }
        return arrayList;
    }

    public static final Date b() {
        Calendar calendar = Calendar.getInstance();
        C4448t.e(calendar, "getInstance(...)");
        Date time = C5715e.e(calendar).getTime();
        C4448t.e(time, "getTime(...)");
        return time;
    }

    public static final Date c() {
        Calendar calendar = Calendar.getInstance();
        C4448t.e(calendar, "getInstance(...)");
        Date time = C5715e.f(calendar).getTime();
        C4448t.e(time, "getTime(...)");
        return time;
    }
}
