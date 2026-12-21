package X6;

import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Date f13202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13203b;

    public g(Date date, String str) {
        this.f13202a = date;
        this.f13203b = str;
    }

    public String toString() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this.f13202a);
        return String.format(Locale.JAPANESE, "%02d:%02d.%03d %s", Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)), Integer.valueOf(calendar.get(14)), this.f13203b);
    }
}
