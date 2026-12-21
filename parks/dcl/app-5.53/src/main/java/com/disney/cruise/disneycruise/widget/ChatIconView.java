package com.disney.cruise.disneycruise.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.go.disney.disneycruise.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ChatIconView extends RelativeLayout {
    private TextView chatBubbleCounter;
    private View chatBubbleEmpty;
    private View chatBubbleFull;

    public ChatIconView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ChatIconView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(getContext(), R$layout.chat_icon, this);
        this.chatBubbleEmpty = findViewById(R$id.chatIcon);
        this.chatBubbleFull = findViewById(R$id.chatFull);
        this.chatBubbleCounter = (TextView) findViewById(R$id.chatCount);
        this.chatBubbleEmpty.setVisibility(0);
        this.chatBubbleFull.setVisibility(8);
        this.chatBubbleCounter.setVisibility(8);
        this.chatBubbleCounter.setText("");
    }

    public void setCounter(int counter) {
        this.chatBubbleCounter.setText(String.valueOf(counter));
        if (counter <= 0) {
            this.chatBubbleEmpty.setVisibility(0);
            this.chatBubbleFull.setVisibility(8);
            this.chatBubbleCounter.setVisibility(8);
            return;
        }
        this.chatBubbleEmpty.setVisibility(8);
        this.chatBubbleFull.setVisibility(0);
        this.chatBubbleCounter.setVisibility(0);
        this.chatBubbleFull.setContentDescription(getContext().getString(R.string.accessibility_chat_button_logged_user, Integer.valueOf(counter)));
        this.chatBubbleCounter.setImportantForAccessibility(2);
        if (counter <= 99) {
            this.chatBubbleCounter.setText(String.valueOf(counter));
        } else {
            this.chatBubbleCounter.setText("···");
        }
    }
}
