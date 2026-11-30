package com.disney.wdpro.ticketsandpasses.ui.views;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class ReservationPenaltyMessage extends LinearLayout {
    private static final String SUFFIX_LINK = ", link";
    private TextView reservationPenaltyMessage;
    private ReservationPenaltyMessageListener reservationPenaltyMessageListener;

    public interface ReservationPenaltyMessageListener {
        void onCallReservationHotline(String str);
    }

    public ReservationPenaltyMessage(Context context) {
        this(context, null);
    }

    public void setPenaltyMessage(String str) {
        if (y.b(str)) {
            return;
        }
        this.reservationPenaltyMessage.setText(str);
    }

    public void setReservationPenaltyMessageListener(ReservationPenaltyMessageListener reservationPenaltyMessageListener) {
        this.reservationPenaltyMessageListener = reservationPenaltyMessageListener;
    }

    public ReservationPenaltyMessage(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ReservationPenaltyMessage(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(R.layout.reservation_penalty_message, this);
        TextView textView = (TextView) findViewById(R.id.ticket_and_passes_reservation_penalty_message_txt);
        this.reservationPenaltyMessage = textView;
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
