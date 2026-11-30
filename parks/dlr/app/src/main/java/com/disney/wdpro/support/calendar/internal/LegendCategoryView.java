package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.secommerce.util.RecyclerViewConstants;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class LegendCategoryView extends LinearLayout {
    private static final String USE_CUSTOM_CONSTRUCTOR = "Use the custom constructor";
    private n70.c calendarCategoryInformation;

    public LegendCategoryView(Context context, n70.a aVar, int i) {
        super(context);
        a(aVar, i);
    }

    private void a(n70.a aVar, int i) {
        LayoutInflater.from(getContext()).inflate(h70.i.legend_category_layout, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(h70.g.side_text);
        TextView textView2 = (TextView) findViewById(h70.g.top_text);
        TextView textView3 = (TextView) findViewById(h70.g.bottom_text);
        TextView textView4 = (TextView) findViewById(h70.g.bottom_centered_text);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(h70.g.layout_legend_category);
        n70.c cVarB = aVar.b();
        this.calendarCategoryInformation = cVarB;
        String strD = cVarB.d();
        SpannableString spannableStringE = this.calendarCategoryInformation.e();
        setupBoxBackground(aVar);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 1.0f));
        switch (i) {
            case 1:
                textView.setVisibility(0);
                textView.setText(strD);
                e0.w(textView, h70.m.TWDCFont_Heavy_B1_D);
                break;
            case 2:
                textView.setVisibility(0);
                textView.setText(strD);
                e0.w(textView, h70.m.TWDCFont_Heavy_B1_D_Bold);
                break;
            case 3:
                textView.setVisibility(0);
                textView.setText(spannableStringE);
                e0.w(textView, h70.m.TWDCFont_Roman_B1_Black);
                textView2.setVisibility(0);
                textView2.setText(strD);
                break;
            case 4:
                textView3.setVisibility(0);
                if (spannableStringE == null) {
                    textView3.setText(strD);
                    e0.w(textView4, h70.m.TWDCFont_Light_C2_D_Bold);
                } else {
                    textView3.setText(spannableStringE);
                    e0.w(textView4, h70.m.TWDCFont_Heavy_B1_D_Bold);
                }
                break;
            case 5:
                textView4.setVisibility(0);
                if (spannableStringE == null) {
                    textView4.setText(strD);
                    e0.w(textView4, h70.m.TWDCFont_Light_C2_D_Bold);
                } else {
                    textView4.setText(spannableStringE);
                    e0.w(textView4, h70.m.TWDCFont_Heavy_B1_D_Bold);
                }
                break;
            case RecyclerViewConstants.IMPORTANT_DETAILS_ITEM /* 6 */:
                textView.setVisibility(0);
                textView.setText(strD);
                e0.w(textView, h70.m.TWDCFont_Heavy_B1_D);
                if (spannableStringE != null) {
                    e0.w(textView3, h70.m.TWDCFont_Light_C2_D);
                    textView3.setVisibility(0);
                    textView3.setText(spannableStringE);
                }
                break;
            case RecyclerViewConstants.CALENDAR_ITEM /* 7 */:
                textView.setVisibility(0);
                textView.setText(Html.fromHtml(strD, 0));
                e0.w(textView, h70.m.TWDCFont_Light_B3);
                relativeLayout.setGravity(8388611);
                setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                break;
            default:
                throw new UnsupportedOperationException("The textStyleCategory is not valid");
        }
        setOrientation(0);
    }

    private void setupBoxBackground(n70.a aVar) {
        View viewFindViewById = findViewById(h70.g.box);
        int iA = aVar.a();
        if (com.disney.wdpro.support.calendar.d.c(getContext(), iA)) {
            viewFindViewById.setBackground(e0.p(e0.i(getContext(), iA, iA, h70.d.calendar_month_selected_date_stroke_width), new ColorDrawable(androidx.core.content.a.getColor(getContext(), iA))));
        } else {
            viewFindViewById.setBackgroundResource(iA);
        }
    }

    public void b(boolean z) {
        ((FrameLayout) findViewById(h70.g.box)).setSelected(z);
    }

    public n70.c getCalendarCategoryInformation() {
        return this.calendarCategoryInformation;
    }
}
