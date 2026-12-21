package com.go.disney.disneycruise.onboard.content.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.squareup.picasso.Picasso;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VoyageDayView extends ConstraintLayout {
    private static final String ITEM_ACCESSIBILITY = "%s , Button, %d of %d";
    private static final String PATTERN_DISPLAY_DATE = "EEEE, MMMM d, yyyy";
    private TextView additionalInfoTextView;
    private ImageView portHeroImageView;
    private TextView portNameTextView;

    public VoyageDayView(Context context) {
        this(context, null);
    }

    public VoyageDayView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoyageDayView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R.layout.view_voyage_day, this);
        this.portHeroImageView = (ImageView) findViewById(R.id.portHeroImageView);
        this.portNameTextView = (TextView) findViewById(R.id.portNameTextView);
        this.additionalInfoTextView = (TextView) findViewById(R.id.additionalInfoTextView);
        setFocusable(true);
    }

    public final void setPortImageUrl(String url) {
        Picasso.get().load(url).placeholder(R.drawable.placeholder_world_map).into(this.portHeroImageView);
    }

    public final void setPortName(CharSequence portName) {
        this.portNameTextView.setText(portName);
    }

    public final void setAdditionalInfo(CharSequence info) {
        this.additionalInfoTextView.setText(info);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setAdditionalInfo(int day, int position, Date date) {
        String string;
        String date2 = DateUtils.formatDate(date, PATTERN_DISPLAY_DATE);
        if (OnBoardDateUtils.isToday(date)) {
            string = getContext().getString(R.string.voyageDayImageView_today_date_format, date2);
        } else {
            string = getContext().getString(R.string.voyageDayImageView_day_date_format, Integer.valueOf(day), date2);
        }
        this.additionalInfoTextView.setText(string);
        setContentDescriptionInfo(day, position, string);
    }

    private final void setContentDescriptionInfo(int day, int totalItems, String info) {
        this.additionalInfoTextView.setContentDescription(String.format(ITEM_ACCESSIBILITY, info, Integer.valueOf(day), Integer.valueOf(totalItems)));
    }
}
