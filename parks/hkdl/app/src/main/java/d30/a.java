package d30;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import androidx.preference.f;
import com.disney.wdpro.park.views.preference.DatePickerPreference;
import java.util.Calendar;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class a extends f {
    private DatePicker datePicker;

    public static a x2(String str) {
        a aVar = new a();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        aVar.setArguments(bundle);
        return aVar;
    }

    protected void r2(View view) {
        super.r2(view);
        Calendar calendarU0 = ((DatePickerPreference) p2()).U0();
        if (calendarU0 != null) {
            this.datePicker.updateDate(calendarU0.get(1), calendarU0.get(2), calendarU0.get(5));
        }
    }

    protected View s2(Context context) {
        DatePicker datePicker = new DatePicker(context);
        this.datePicker = datePicker;
        return datePicker;
    }

    public void t2(boolean z) {
        if (z) {
            DatePickerPreference datePickerPreference = (DatePickerPreference) p2();
            Calendar calendar = Calendar.getInstance();
            calendar.set(this.datePicker.getYear(), this.datePicker.getMonth(), this.datePicker.getDayOfMonth(), 0, 0, 0);
            if (datePickerPreference.c(calendar)) {
                datePickerPreference.V0(calendar, calendar.getTimeZone());
            }
        }
    }
}
