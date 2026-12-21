package com.go.disney.disneycruise.athome.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CloseHeaderView extends LinearLayout {
    private TextView headerIcon;
    private TextView headerTitle;

    public CloseHeaderView(Context context) {
        this(context, null);
    }

    public CloseHeaderView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CloseHeaderView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R.layout.close_header_layout, this);
        this.headerTitle = (TextView) findViewById(R.id.header_title);
        this.headerIcon = (TextView) findViewById(R.id.header_left_icon);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.HeaderView);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.HeaderView_android_text);
        typedArrayObtainStyledAttributes.recycle();
        setHeaderTitle(text);
    }

    public void setHeaderTitle(CharSequence title) {
        this.headerTitle.setText(title);
    }

    public void setTitleContentDescription(final String description) {
        this.headerTitle.setContentDescription(description);
    }

    public void setIconContentDescription(final String iconDescription) {
        this.headerIcon.setContentDescription(iconDescription);
    }

    public void setTitleContentDescriptionAndAnnounce(final String description) {
        if (TextUtils.isEmpty(description)) {
            return;
        }
        this.headerTitle.post(new Runnable() { // from class: com.go.disney.disneycruise.athome.views.CloseHeaderView.1
            @Override // java.lang.Runnable
            public void run() {
                CloseHeaderView.this.setTitleContentDescription(description);
                CloseHeaderView.this.headerTitle.announceForAccessibility(description);
            }
        });
    }

    public void setIconContentDescriptionAndAnnounce(final String iconDescription) {
        if (TextUtils.isEmpty(iconDescription)) {
            return;
        }
        this.headerIcon.post(new Runnable() { // from class: com.go.disney.disneycruise.athome.views.CloseHeaderView.2
            @Override // java.lang.Runnable
            public void run() {
                CloseHeaderView.this.setTitleContentDescription(iconDescription);
                CloseHeaderView.this.headerIcon.announceForAccessibility(iconDescription);
            }
        });
    }

    public void announceTitleContentDescription() {
        this.headerTitle.post(new Runnable() { // from class: com.go.disney.disneycruise.athome.views.CloseHeaderView.3
            @Override // java.lang.Runnable
            public void run() {
                CloseHeaderView.this.headerTitle.announceForAccessibility(CloseHeaderView.this.headerTitle.getContentDescription());
            }
        });
    }

    public void focusTitleInAccessibilityMode() {
        this.headerTitle.post(new Runnable() { // from class: com.go.disney.disneycruise.athome.views.CloseHeaderView.4
            @Override // java.lang.Runnable
            public void run() {
                CloseHeaderView.this.headerTitle.sendAccessibilityEvent(8);
            }
        });
    }
}
