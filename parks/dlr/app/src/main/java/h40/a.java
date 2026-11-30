package h40;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import androidx.preference.f;
import com.disney.wdpro.park.views.preference.DatePickerPreference;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class a extends f {
    private DatePicker datePicker;

    public static a b0(String str) {
        a aVar = new a();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        aVar.setArguments(bundle);
        return aVar;
    }

    protected void T(View view) {
        super.T(view);
        Calendar calendarU0 = ((DatePickerPreference) R()).U0();
        if (calendarU0 != null) {
            this.datePicker.updateDate(calendarU0.get(1), calendarU0.get(2), calendarU0.get(5));
        }
    }

    protected View U(Context context) {
        DatePicker datePicker = new DatePicker(context);
        this.datePicker = datePicker;
        return datePicker;
    }

    public void V(boolean z) {
        if (z) {
            DatePickerPreference datePickerPreference = (DatePickerPreference) R();
            Calendar calendar = Calendar.getInstance();
            calendar.set(this.datePicker.getYear(), this.datePicker.getMonth(), this.datePicker.getDayOfMonth(), 0, 0, 0);
            if (datePickerPreference.c(calendar)) {
                datePickerPreference.V0(calendar, calendar.getTimeZone());
            }
        }
    }
}
