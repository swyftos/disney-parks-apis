package com.disney.wdpro.park.views.preference;

import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.DialogPreference;
import com.google.common.base.o;
import com.google.common.base.s;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class DatePickerPreference extends DialogPreference {
    private Calendar date;

    public DatePickerPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Calendar U0() {
        return this.date;
    }

    public void V0(Calendar calendar, TimeZone timeZone) {
        s.t(calendar, "date == null");
        s.t(timeZone, "timeZone == null");
        if (o.a(this.date, calendar)) {
            return;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeZone(timeZone);
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0);
        this.date = calendar2;
        M();
    }
}
