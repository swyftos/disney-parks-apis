package com.go.disney.disneycruise.onboard.content.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.onboard.content.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class InfoBoxView extends LinearLayout {
    private TextView descriptionTextView;
    private TextView titleTextView;

    public InfoBoxView(Context context) {
        this(context, null);
    }

    public InfoBoxView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public InfoBoxView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        LayoutInflater.from(context).inflate(R.layout.view_info_box, (ViewGroup) this, true);
        this.titleTextView = (TextView) findViewById(R.id.title_textView);
        this.descriptionTextView = (TextView) findViewById(R.id.description_textView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.InfoBoxView, defStyleAttr, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.InfoBoxView_title);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(R$styleable.InfoBoxView_description);
        typedArrayObtainStyledAttributes.recycle();
        setTitle(text);
        setDescription(text2);
        setOrientation(1);
        setFocusable(true);
    }

    public final void setTitle(CharSequence text) {
        this.titleTextView.setText(text);
        sendAccessibilityEvent(2);
    }

    public final void setDescription(CharSequence text) {
        this.descriptionTextView.setText(text);
        sendAccessibilityEvent(2);
    }
}
