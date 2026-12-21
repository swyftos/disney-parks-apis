package com.disney.cruise.disneycruise.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.go.disney.disneycruise.onboard.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MyPlansInfoRowView extends LinearLayout {
    private TextView infoTextView;
    private TextView labelTextView;

    public MyPlansInfoRowView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MyPlansInfoRowView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R$layout.my_plans_info_row_view, this);
        this.labelTextView = (TextView) findViewById(R$id.label);
        this.infoTextView = (TextView) findViewById(R$id.info);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.MyPlansInfoRowView);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.MyPlansInfoRowView_label);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MyPlansInfoRowView_useHeavyFont, false);
        typedArrayObtainStyledAttributes.recycle();
        this.labelTextView.setText(text);
        if (z) {
            this.labelTextView.setTextAppearance(com.go.disney.disneycruise.R.style.TextAvenir_C_1_A);
            this.infoTextView.setTextAppearance(com.go.disney.disneycruise.R.style.TextAvenir_B_1_A);
        }
        setOrientation(0);
    }

    public void bind(String text) {
        if (!TextUtils.isEmpty(text)) {
            this.infoTextView.setText(text);
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }
}
