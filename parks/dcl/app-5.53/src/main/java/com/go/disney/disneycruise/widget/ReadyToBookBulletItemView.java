package com.go.disney.disneycruise.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ReadyToBookBulletItemView extends FrameLayout {
    private Context context;
    private TextView iconTextView;
    private TextView titleTextView;

    public ReadyToBookBulletItemView(Context context) {
        this(context, null);
    }

    public ReadyToBookBulletItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ReadyToBookBulletItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
        initView(attributeSet, i);
    }

    private void initView(AttributeSet attributeSet, int i) {
        View.inflate(this.context, R$layout.view_ready_to_book_bullet_item, this);
        this.iconTextView = (TextView) findViewById(R$id.ready_to_book_item_icon);
        this.titleTextView = (TextView) findViewById(R$id.ready_to_book_item_title);
    }

    public void setIcon(String str) {
        this.iconTextView.setText(Html.fromHtml(str));
    }

    public void setTitle(String str) {
        this.titleTextView.setText(str);
    }

    public void setIconColor(String str) {
        this.iconTextView.setTextColor(Color.parseColor(str));
    }
}
