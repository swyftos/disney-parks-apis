package b50;

import android.view.View;
import android.widget.FrameLayout;
import com.disney.wdpro.support.calendar.DisneyCalendarView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class d implements s9.a {
    public final DisneyCalendarView dateParkCalendar;
    private final FrameLayout rootView;

    private d(FrameLayout frameLayout, DisneyCalendarView disneyCalendarView) {
        this.rootView = frameLayout;
        this.dateParkCalendar = disneyCalendarView;
    }

    public static d a(View view) {
        int i = b40.f.date_park_calendar;
        DisneyCalendarView disneyCalendarView = (DisneyCalendarView) s9.b.a(view, i);
        if (disneyCalendarView != null) {
            return new d((FrameLayout) view, disneyCalendarView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
