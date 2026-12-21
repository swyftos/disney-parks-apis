package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$dimen;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.util.ViewUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
class CalendarMessageView extends RelativeLayout {
    private TextView descriptionTextView;
    private TextView titleTextView;

    public CalendarMessageView(Context context) {
        super(context);
        init();
    }

    private void init() {
        RelativeLayout relativeLayout = (RelativeLayout) ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R$layout.calendar_message_view, (ViewGroup) this, true);
        this.titleTextView = (TextView) relativeLayout.findViewById(R$id.calendar_message_title);
        this.descriptionTextView = (TextView) relativeLayout.findViewById(R$id.calendar_message_description);
        ViewUtil.setBorder(getContext(), this, R$dimen.calendar_month_border_width, R$color.calendar_border_color, R$dimen.button_radius);
    }
}
