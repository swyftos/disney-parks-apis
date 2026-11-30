package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.DisneyCalendarUtils;
import com.disney.wdpro.support.calendar.model.CalendarCategory;
import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.util.ViewUtil;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class LegendCategoryView extends LinearLayout {
    private static final String USE_CUSTOM_CONSTRUCTOR = "Use the custom constructor";
    private CalendarCategoryInformation calendarCategoryInformation;

    public LegendCategoryView(Context context) {
        super(context);
        throw new UnsupportedOperationException(USE_CUSTOM_CONSTRUCTOR);
    }

    public LegendCategoryView(Context context, AttributeSet attrs) {
        super(context, attrs);
        throw new UnsupportedOperationException(USE_CUSTOM_CONSTRUCTOR);
    }

    public LegendCategoryView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        throw new UnsupportedOperationException(USE_CUSTOM_CONSTRUCTOR);
    }

    public LegendCategoryView(Context context, CalendarCategory calendarCategory, int legendStyleId) {
        super(context);
        initView(calendarCategory, legendStyleId);
    }

    public CalendarCategoryInformation getCalendarCategoryInformation() {
        return this.calendarCategoryInformation;
    }

    public void selectBox(boolean select) {
        ((FrameLayout) findViewById(R.id.box)).setSelected(select);
    }

    private void initView(CalendarCategory calendarCategory, int legendStyleId) {
        LayoutInflater.from(getContext()).inflate(R.layout.legend_category_layout, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.side_text);
        TextView textView2 = (TextView) findViewById(R.id.top_text);
        TextView textView3 = (TextView) findViewById(R.id.bottom_text);
        TextView textView4 = (TextView) findViewById(R.id.bottom_centered_text);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.layout_legend_category);
        CalendarCategoryInformation calendarCategoryInformation = calendarCategory.getCalendarCategoryInformation();
        this.calendarCategoryInformation = calendarCategoryInformation;
        String categoryName = calendarCategoryInformation.getCategoryName();
        SpannableString legendFormattedPrice = this.calendarCategoryInformation.getLegendFormattedPrice();
        setupBoxBackground(calendarCategory);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 1.0f));
        switch (legendStyleId) {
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
                if (legendFormattedPrice != null) {
                    textView3.setText(legendFormattedPrice);
                    ViewUtil.setTextAppearance(textView4, R.style.Avenir_Heavy_B1_D_Bold);
                } else {
                    textView3.setText(categoryName);
                    ViewUtil.setTextAppearance(textView4, R.style.Avenir_Roman_C2_D_Bold);
                }
                break;
            case 5:
                textView4.setVisibility(0);
                if (legendFormattedPrice != null) {
                    textView4.setText(legendFormattedPrice);
                    ViewUtil.setTextAppearance(textView4, R.style.Avenir_Heavy_B1_D_Bold);
                } else {
                    textView4.setText(categoryName);
                    ViewUtil.setTextAppearance(textView4, R.style.Avenir_Roman_C2_D_Bold);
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
            case 7:
                textView.setVisibility(0);
                textView.setText(Html.fromHtml(categoryName, 0));
                ViewUtil.setTextAppearance(textView, R.style.Avenir_Roman_B3);
                relativeLayout.setGravity(8388611);
                setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                break;
            default:
                throw new UnsupportedOperationException("The textStyleCategory is not valid");
        }
        setOrientation(0);
    }

    private void setupBoxBackground(CalendarCategory calendarCategory) {
        View viewFindViewById = findViewById(R.id.box);
        int boxBackground = calendarCategory.getBoxBackground();
        if (DisneyCalendarUtils.isColorResource(getContext(), boxBackground)) {
            viewFindViewById.setBackground(ViewUtil.makeStateListDrawable(ViewUtil.getDrawableBox(getContext(), boxBackground, boxBackground, R.dimen.calendar_month_selected_date_stroke_width), new ColorDrawable(ContextCompat.getColor(getContext(), boxBackground))));
        } else {
            viewFindViewById.setBackgroundResource(boxBackground);
        }
    }
}
