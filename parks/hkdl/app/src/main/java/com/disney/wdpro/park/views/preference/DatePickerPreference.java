package com.disney.wdpro.park.views.preference;

import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.DialogPreference;
import com.google.common.base.l;
import com.google.common.base.p;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class DatePickerPreference extends DialogPreference {
    private Calendar date;

    public DatePickerPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Calendar U0() {
        return this.date;
    }

    public void V0(Calendar calendar, TimeZone timeZone) {
        p.t(calendar, "date == null");
        p.t(timeZone, "timeZone == null");
        if (l.a(this.date, calendar)) {
            return;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeZone(timeZone);
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0);
        this.date = calendar2;
        M();
    }
}
