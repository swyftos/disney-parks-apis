package com.disney.cruise.disneycruise.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.wdpro.R$dimen;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class HomeToolbarView extends RelativeLayout {
    private ChatIconView chatIconView;
    private TextView deckPlansIconView;
    private OnButtonClickListener listener;
    private TextView textViewDaySelect;

    public interface OnButtonClickListener {
        void onChatButtonClick();

        void onDaySelectButtonClick();

        void onDeckPlansButtonClick();
    }

    public HomeToolbarView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public HomeToolbarView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R$layout.view_home_toolbar, this);
        findViewById(R$id.deck_plans_button).setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.widget.HomeToolbarView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (HomeToolbarView.this.listener != null) {
                    HomeToolbarView.this.listener.onDeckPlansButtonClick();
                }
            }
        });
        findViewById(R$id.day_select_button).setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.widget.HomeToolbarView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (HomeToolbarView.this.listener != null) {
                    HomeToolbarView.this.listener.onDaySelectButtonClick();
                }
            }
        });
        findViewById(R$id.chat_button).setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.widget.HomeToolbarView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (HomeToolbarView.this.listener != null) {
                    HomeToolbarView.this.listener.onChatButtonClick();
                }
            }
        });
        this.textViewDaySelect = (TextView) findViewById(R$id.day_icon_text);
        this.chatIconView = (ChatIconView) findViewById(R$id.chat_button);
        this.deckPlansIconView = (TextView) findViewById(R$id.deck_plans_button);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.margin_normal);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(com.disney.cruise.disneycruise.R$dimen.snowball_header_height);
        setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        setMinimumHeight(dimensionPixelSize2);
    }

    public TextView getDeckPlansButton() {
        return this.deckPlansIconView;
    }

    public void setDaySelectText(String daySelectText) {
        this.textViewDaySelect.setText(daySelectText);
        this.textViewDaySelect.setContentDescription(getContext().getString(R$string.home_toolbar_accessibility_day_selected, daySelectText));
    }

    public void toggleChatIconClickable(boolean clickable) {
        this.chatIconView.setClickable(clickable);
    }

    public void setChatIconCounter(int msgCount) {
        this.chatIconView.setCounter(msgCount);
    }

    public void setOnButtonClickListener(OnButtonClickListener listener) {
        this.listener = listener;
    }
}
