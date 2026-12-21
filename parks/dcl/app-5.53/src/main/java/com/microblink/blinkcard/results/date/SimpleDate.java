package com.microblink.blinkcard.results.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SimpleDate {
    private final int IlIllIlIIl;
    private final int IllIIIllII;
    private final int llIIlIlIIl;

    public SimpleDate(int i, int i2, int i3) {
        this.llIIlIlIIl = i;
        this.IlIllIlIIl = i2;
        this.IllIIIllII = i3;
    }

    public static SimpleDate parseFromString(String str, String str2) {
        java.util.Date date;
        try {
            date = new SimpleDateFormat(str2, Locale.US).parse(str);
        } catch (ParseException unused) {
            date = null;
        }
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return new SimpleDate(calendar.get(5), calendar.get(2) + 1, calendar.get(1));
    }

    public int getDay() {
        return this.llIIlIlIIl;
    }

    public int getMonth() {
        return this.IlIllIlIIl;
    }

    public int getYear() {
        return this.IllIIIllII;
    }

    public String toString() {
        return String.format(Locale.US, "%02d.%02d.%d.", Integer.valueOf(this.llIIlIlIIl), Integer.valueOf(this.IlIllIlIIl), Integer.valueOf(this.IllIIIllII));
    }
}
