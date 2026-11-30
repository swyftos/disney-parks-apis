package com.adobe.marketing.mobile.lifecycle;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
final class d {
    private final DateFormat a = new SimpleDateFormat("M/d/yyyy", Locale.US);
    private final Map<String, String> b = new HashMap();
    private final ld.j c;
    private final ld.v d;
    private final long e;

    d(ld.j jVar, ld.v vVar, long j) {
        this.c = jVar;
        this.d = vVar;
        this.e = j;
        if (vVar == null) {
            ld.t.a("Lifecycle", "LifecycleMetricsBuilder", "%s (Data Store), while creating LifecycleExtension Metrics Builder.", "Unexpected Null Value");
        }
        if (jVar == null) {
            ld.t.a("Lifecycle", "LifecycleMetricsBuilder", "%s (Device Info Services), while creating LifecycleExtension Metrics Builder", "Unexpected Null Value");
        }
    }

    private int h(long j, long j2) {
        long j3 = a.b;
        if (j < j3 || j2 < j3) {
            ld.t.a("Lifecycle", "LifecycleMetricsBuilder", "Invalid timestamp - startTimestampInSeconds (%d), endTimestampInSeconds (%d)", Long.valueOf(j), Long.valueOf(j2));
            return -1;
        }
        Calendar calendarI = i(j);
        Calendar calendarI2 = i(j2);
        int i = calendarI2.get(1) - calendarI.get(1);
        int i2 = calendarI2.get(6) - calendarI.get(6);
        int i3 = calendarI2.get(1);
        if (i == 0) {
            return i2;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        int i4 = 0;
        for (int i5 = calendarI.get(1); i5 < i3; i5++) {
            i4 = gregorianCalendar.isLeapYear(i5) ? i4 + 366 : i4 + 365;
        }
        return i2 + i4;
    }

    private Calendar i(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(TimeUnit.SECONDS.toMillis(j));
        return calendar;
    }

    private String j() {
        ld.j jVar = this.c;
        if (jVar == null) {
            return null;
        }
        String strA = jVar.a();
        String strE = this.c.e();
        String strU = this.c.u();
        return String.format("%s%s%s", strA, !ae.m.a(strE) ? String.format(" %s", strE) : "", ae.m.a(strU) ? "" : String.format(" (%s)", strU));
    }

    private String k() {
        ld.j jVar = this.c;
        if (jVar == null) {
            return null;
        }
        ld.j.b bVarJ = jVar.j();
        if (bVarJ != null) {
            return String.format(Locale.US, "%dx%d", Integer.valueOf(bVarJ.b()), Integer.valueOf(bVarJ.a()));
        }
        ld.t.a("Lifecycle", "LifecycleMetricsBuilder", "Failed to get resolution %s for DisplayInformation", "Unexpected Null Value");
        return null;
    }

    private String l(long j) {
        String str;
        synchronized (this.a) {
            str = this.a.format(Long.valueOf(TimeUnit.SECONDS.toMillis(j)));
        }
        return str;
    }

    d a() {
        ld.t.e("Lifecycle", "LifecycleMetricsBuilder", "Adding core data to lifecycle data map", new Object[0]);
        ld.j jVar = this.c;
        if (jVar != null) {
            String strB = jVar.b();
            if (!ae.m.a(strB)) {
                this.b.put("devicename", strB);
            }
            String strR = this.c.r();
            if (!ae.m.a(strR)) {
                this.b.put("carriername", strR);
            }
            String strJ = j();
            if (!ae.m.a(strJ)) {
                this.b.put("appid", strJ);
            }
            String str = this.c.p() + " " + this.c.q();
            if (!ae.m.a(str)) {
                this.b.put("osversion", str);
            }
            String strK = k();
            if (!ae.m.a(strK)) {
                this.b.put("resolution", strK);
            }
            String strC = h.c(this.c.n());
            if (!ae.m.a(strC)) {
                this.b.put("locale", strC);
            }
            String strC2 = h.c(this.c.f());
            if (!ae.m.a(strC2)) {
                this.b.put("systemlocale", strC2);
            }
            String strH = this.c.h();
            if (!ae.m.a(strH)) {
                this.b.put("runmode", strH);
            }
        }
        return this;
    }

    d b(boolean z) {
        ld.t.e("Lifecycle", "LifecycleMetricsBuilder", "Adding crash data to lifecycle data map", new Object[0]);
        if (z) {
            this.b.put("crashevent", "CrashEvent");
        }
        return this;
    }

    d c() {
        int i;
        ld.t.e("Lifecycle", "LifecycleMetricsBuilder", "Adding generic data to the lifecycle data map", new Object[0]);
        ld.v vVar = this.d;
        if (vVar != null && (i = vVar.getInt("Launches", -1)) != -1) {
            this.b.put("launches", Integer.toString(i));
        }
        Calendar calendarI = i(this.e);
        this.b.put("dayofweek", Integer.toString(calendarI.get(7)));
        this.b.put("hourofday", Integer.toString(calendarI.get(11)));
        this.b.put("launchevent", "LaunchEvent");
        return this;
    }

    d d() {
        ld.t.e("Lifecycle", "LifecycleMetricsBuilder", "Adding install data to lifecycle data map", new Object[0]);
        this.b.put("dailyenguserevent", "DailyEngUserEvent");
        this.b.put("monthlyenguserevent", "MonthlyEngUserEvent");
        this.b.put("installevent", "InstallEvent");
        this.b.put("installdate", l(this.e));
        return this;
    }

    d e() {
        ld.t.e("Lifecycle", "LifecycleMetricsBuilder", "Adding launch data to the lifecycle data map", new Object[0]);
        ld.v vVar = this.d;
        if (vVar != null) {
            long j = vVar.getLong("LastDateUsed", 0L);
            long j2 = this.d.getLong("InstallDate", 0L);
            Calendar calendarI = i(this.e);
            Calendar calendarI2 = i(j);
            int iH = h(j, this.e);
            int iH2 = h(j2, this.e);
            if (calendarI.get(2) != calendarI2.get(2) || calendarI.get(1) != calendarI2.get(1)) {
                this.b.put("dailyenguserevent", "DailyEngUserEvent");
                this.b.put("monthlyenguserevent", "MonthlyEngUserEvent");
            } else if (calendarI.get(5) != calendarI2.get(5)) {
                this.b.put("dailyenguserevent", "DailyEngUserEvent");
            }
            if (iH >= 0) {
                this.b.put("dayssincelastuse", Integer.toString(iH));
            }
            if (iH2 >= 0) {
                this.b.put("dayssincefirstuse", Integer.toString(iH2));
            }
        }
        return this;
    }

    d f(boolean z) {
        ld.t.e("Lifecycle", "LifecycleMetricsBuilder", "Adding upgrade data to lifecycle data map", new Object[0]);
        if (z) {
            this.b.put("upgradeevent", "UpgradeEvent");
        }
        ld.v vVar = this.d;
        if (vVar != null) {
            long j = vVar.getLong("UpgradeDate", 0L);
            if (z) {
                this.d.setLong("UpgradeDate", this.e);
                this.d.setInt("LaunchesAfterUpgrade", 0);
                return this;
            }
            if (j > 0) {
                int iH = h(j, this.e);
                int i = this.d.getInt("LaunchesAfterUpgrade", 0) + 1;
                this.d.setInt("LaunchesAfterUpgrade", i);
                this.b.put("launchessinceupgrade", Integer.toString(i));
                if (iH >= 0) {
                    this.b.put("dayssincelastupgrade", Integer.toString(iH));
                }
            }
        }
        return this;
    }

    Map<String, String> g() {
        return this.b;
    }
}
