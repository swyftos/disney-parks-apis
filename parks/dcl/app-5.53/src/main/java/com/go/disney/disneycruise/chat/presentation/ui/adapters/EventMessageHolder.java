package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;
import com.go.disney.disneycruise.chat.model.MessageType;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class EventMessageHolder extends RecyclerView.ViewHolder {
    private TextView eventMessageTextView;

    public EventMessageHolder(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R$layout.chat_event_view, parent, false));
        this.eventMessageTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView;
    }

    public void bind(ChatItemMessage item) {
        if (MessageType.TIME_EVENT.name().equals(item.getEventType())) {
            Date dateAddTimeToCurrentDate = OnBoardDateUtils.addTimeToCurrentDate(Duration.between(OnBoardDateUtils.getCurrentDate().toInstant(), Instant.ofEpochMilli(item.getTimeStamp())).toMillis());
            if (OnBoardDateUtils.isToday(dateAddTimeToCurrentDate)) {
                this.eventMessageTextView.setText(DateUtils.format12HourTime(dateAddTimeToCurrentDate));
                return;
            } else {
                this.eventMessageTextView.setText(DateUtils.format12HourDayTime(dateAddTimeToCurrentDate));
                return;
            }
        }
        this.eventMessageTextView.setText(item.getMessage());
    }
}
