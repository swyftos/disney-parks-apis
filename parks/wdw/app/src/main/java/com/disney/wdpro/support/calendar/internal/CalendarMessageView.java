package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.facility.flex.f0;

/* JADX INFO: loaded from: classes12.dex */
class CalendarMessageView extends RelativeLayout {
    private TextView descriptionTextView;
    private TextView titleTextView;

    public CalendarMessageView(Context context) {
        super(context);
        a();
    }

    private void a() {
        RelativeLayout relativeLayout = (RelativeLayout) ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(h80.i.calendar_message_view, (ViewGroup) this, true);
        this.titleTextView = (TextView) relativeLayout.findViewById(h80.g.calendar_message_title);
        this.descriptionTextView = (TextView) relativeLayout.findViewById(h80.g.calendar_message_description);
        f0.y(getContext(), this, h80.d.calendar_month_border_width, h80.c.calendar_border_color, h80.d.button_radius);
    }

    public void b(String str) {
        this.descriptionTextView.setText(str);
    }

    public void c(String str) {
        this.titleTextView.setText(str);
    }
}
