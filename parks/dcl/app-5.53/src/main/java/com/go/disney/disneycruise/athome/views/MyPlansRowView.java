package com.go.disney.disneycruise.athome.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.athome.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class MyPlansRowView extends LinearLayout {
    private TextView infoTextView;
    private TextView labelTextView;

    public MyPlansRowView(Context context) {
        this(context, null);
    }

    public MyPlansRowView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MyPlansRowView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R.layout.my_plans_row_view, this);
        this.labelTextView = (TextView) findViewById(R.id.label);
        this.infoTextView = (TextView) findViewById(R.id.info);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.MyPlanInfoRowView);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.MyPlanInfoRowView_label);
        typedArrayObtainStyledAttributes.recycle();
        this.labelTextView.setText(text);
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
