package com.disney.cruise.disneycruise.views;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MyPlansDateView extends AppCompatTextView {
    public MyPlansDateView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MyPlansDateView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDateInfo(final String date, final String day) {
        setText(OnBoardDateUtils.buildDisplayDateShort(date, day));
    }
}
