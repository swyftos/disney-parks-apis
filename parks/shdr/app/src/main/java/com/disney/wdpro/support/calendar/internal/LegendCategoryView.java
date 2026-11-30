package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.DisneyCalendarUtils;
import com.disney.wdpro.support.calendar.model.CalendarCategory;
import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.util.ViewUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class LegendCategoryView extends LinearLayout {
    private static final int SELECTION_STROKE_DEFAULT_COLOR = R.color.calendar_selection_background;
    private CalendarCategoryInformation calendarCategoryInformation;

    public LegendCategoryView(Context context) {
        super(context);
        throw new UnsupportedOperationException("Use the custom constructor");
    }

    public LegendCategoryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        throw new UnsupportedOperationException("Use the custom constructor");
    }

    public LegendCategoryView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        throw new UnsupportedOperationException("Use the custom constructor");
    }

    public LegendCategoryView(Context context, CalendarCategory calendarCategory, int i) {
        super(context);
        initView(calendarCategory, i);
    }

    private void initView(CalendarCategory calendarCategory, int i) {
        LayoutInflater.from(getContext()).inflate(R.layout.legend_category_layout, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.side_text);
        TextView textView2 = (TextView) findViewById(R.id.top_text);
        TextView textView3 = (TextView) findViewById(R.id.bottom_text);
        TextView textView4 = (TextView) findViewById(R.id.bottom_centered_text);
        CalendarCategoryInformation calendarCategoryInformation = calendarCategory.getCalendarCategoryInformation();
        this.calendarCategoryInformation = calendarCategoryInformation;
        String categoryName = calendarCategoryInformation.getCategoryName();
        SpannableString legendFormattedPrice = this.calendarCategoryInformation.getLegendFormattedPrice();
        setupBoxBackground(calendarCategory);
        switch (i) {
            case 1:
                textView.setVisibility(0);
                textView.setText(categoryName);
                ViewUtil.setTextAppearance(textView, R.style.Avenir_Heavy_B1_D);
                break;
            case 2:
                textView.setVisibility(0);
                textView.setText(categoryName);
                ViewUtil.setTextAppearance(textView, R.style.Avenir_Heavy_B1_D_Bold);
                break;
            case 3:
                textView.setVisibility(0);
                textView.setText(legendFormattedPrice);
                ViewUtil.setTextAppearance(textView, R.style.Avenir_Black_B1_Black);
                textView2.setVisibility(0);
                textView2.setText(categoryName);
                break;
            case 4:
                textView3.setVisibility(0);
                if (legendFormattedPrice == null) {
                    textView3.setText(categoryName);
                    ViewUtil.setTextAppearance(textView4, R.style.Avenir_Roman_C2_D_Bold);
                } else {
                    textView3.setText(legendFormattedPrice);
                    ViewUtil.setTextAppearance(textView4, R.style.Avenir_Heavy_B1_D_Bold);
                }
                break;
            case 5:
                textView4.setVisibility(0);
                if (legendFormattedPrice == null) {
                    textView4.setText(categoryName);
                    ViewUtil.setTextAppearance(textView4, R.style.Avenir_Roman_C2_D_Bold);
                } else {
                    textView4.setText(legendFormattedPrice);
                    ViewUtil.setTextAppearance(textView4, R.style.Avenir_Heavy_B1_D_Bold);
                }
                break;
            case 6:
                textView.setVisibility(0);
                textView.setText(categoryName);
                ViewUtil.setTextAppearance(textView, R.style.Avenir_Heavy_B1_D);
                if (legendFormattedPrice != null) {
                    ViewUtil.setTextAppearance(textView3, R.style.Avenir_Roman_C2_D);
                    textView3.setVisibility(0);
                    textView3.setText(legendFormattedPrice);
                }
                break;
            default:
                throw new UnsupportedOperationException("The textStyleCategory is not valid");
        }
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 1.0f));
        setOrientation(0);
    }

    private void setupBoxBackground(CalendarCategory calendarCategory) {
        View viewFindViewById = findViewById(R.id.box);
        int boxBackground = calendarCategory.getBoxBackground();
        if (DisneyCalendarUtils.isColorResource(getContext(), boxBackground)) {
            viewFindViewById.setBackground(ViewUtil.makeStateListDrawable(ViewUtil.getDrawableBox(getContext(), boxBackground, SELECTION_STROKE_DEFAULT_COLOR, R.dimen.calendar_month_selected_date_stroke_width), new ColorDrawable(ContextCompat.getColor(getContext(), boxBackground))));
        } else {
            viewFindViewById.setBackgroundResource(boxBackground);
        }
    }

    public CalendarCategoryInformation getCalendarCategoryInformation() {
        return this.calendarCategoryInformation;
    }

    public void selectBox(boolean z) {
        ((FrameLayout) findViewById(R.id.box)).setSelected(z);
    }
}
