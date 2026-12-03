package p004b7;

import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class g {
    public Date a;
    public String b;

    public g(Date date, String str) {
        this.a = date;
        this.b = str;
    }

    public String toString() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this.a);
        return String.format(Locale.JAPANESE, "%02d:%02d.%03d %s", Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)), Integer.valueOf(calendar.get(14)), this.b);
    }
}
