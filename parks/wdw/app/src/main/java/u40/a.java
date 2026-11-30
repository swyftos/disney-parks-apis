package u40;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import androidx.preference.f;
import com.disney.wdpro.park.views.preference.DatePickerPreference;
import java.util.Calendar;

/* JADX INFO: loaded from: classes22.dex */
public class a extends f {
    private DatePicker datePicker;

    public static a r0(String str) {
        a aVar = new a();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        aVar.setArguments(bundle);
        return aVar;
    }

    protected void k0(View view) {
        super.k0(view);
        Calendar calendarW0 = ((DatePickerPreference) h0()).W0();
        if (calendarW0 != null) {
            this.datePicker.updateDate(calendarW0.get(1), calendarW0.get(2), calendarW0.get(5));
        }
    }

    protected View l0(Context context) {
        DatePicker datePicker = new DatePicker(context);
        this.datePicker = datePicker;
        return datePicker;
    }

    public void m0(boolean z) {
        if (z) {
            DatePickerPreference datePickerPreference = (DatePickerPreference) h0();
            Calendar calendar = Calendar.getInstance();
            calendar.set(this.datePicker.getYear(), this.datePicker.getMonth(), this.datePicker.getDayOfMonth(), 0, 0, 0);
            if (datePickerPreference.c(calendar)) {
                datePickerPreference.X0(calendar, calendar.getTimeZone());
            }
        }
    }
}
