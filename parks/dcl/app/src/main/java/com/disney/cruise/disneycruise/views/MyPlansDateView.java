package com.disney.cruise.disneycruise.views;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;

/* JADX INFO: loaded from: classes3.dex */
public class MyPlansDateView extends AppCompatTextView {
    public MyPlansDateView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MyPlansDateView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public void setDateInfo(final String date, final String day) {
        setText(OnBoardDateUtils.buildDisplayDateShort(date, day));
    }
}
