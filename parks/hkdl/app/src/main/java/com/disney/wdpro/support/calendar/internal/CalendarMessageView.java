package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
class CalendarMessageView extends RelativeLayout {
    private TextView descriptionTextView;
    private TextView titleTextView;

    public CalendarMessageView(Context context) {
        super(context);
        a();
    }

    private void a() {
        RelativeLayout relativeLayout = (RelativeLayout) ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(j70.i.calendar_message_view, (ViewGroup) this, true);
        this.titleTextView = (TextView) relativeLayout.findViewById(j70.g.calendar_message_title);
        this.descriptionTextView = (TextView) relativeLayout.findViewById(j70.g.calendar_message_description);
        b0.t(getContext(), this, j70.d.calendar_month_border_width, j70.c.calendar_border_color, j70.d.button_radius);
    }

    public void b(String str) {
        this.descriptionTextView.setText(str);
    }

    public void c(String str) {
        this.titleTextView.setText(str);
    }
}
