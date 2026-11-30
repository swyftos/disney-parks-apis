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
import j70.m;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class LegendCategoryView extends LinearLayout {
    private x70.c calendarCategoryInformation;

    public LegendCategoryView(Context context, x70.a aVar, int i) {
        super(context);
        a(aVar, i);
    }

    private void a(x70.a aVar, int i) {
        LayoutInflater.from(getContext()).inflate(j70.i.legend_category_layout, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(j70.g.side_text);
        TextView textView2 = (TextView) findViewById(j70.g.top_text);
        TextView textView3 = (TextView) findViewById(j70.g.bottom_text);
        TextView textView4 = (TextView) findViewById(j70.g.bottom_centered_text);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(j70.g.layout_legend_category);
        x70.c cVarB = aVar.b();
        this.calendarCategoryInformation = cVarB;
        String strC = cVarB.c();
        SpannableString spannableStringD = this.calendarCategoryInformation.d();
        setupBoxBackground(aVar);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 1.0f));
        switch (i) {
            case 1:
                textView.setVisibility(0);
                textView.setText(strC);
                b0.w(textView, m.TWDCFont_Heavy_B1_D);
                break;
            case 2:
                textView.setVisibility(0);
                textView.setText(strC);
                b0.w(textView, m.TWDCFont_Heavy_B1_D_Bold);
                break;
            case 3:
                textView.setVisibility(0);
                textView.setText(spannableStringD);
                b0.w(textView, m.TWDCFont_Roman_B1_Black);
                textView2.setVisibility(0);
                textView2.setText(strC);
                break;
            case 4:
                textView3.setVisibility(0);
                if (spannableStringD == null) {
                    textView3.setText(strC);
                    b0.w(textView4, m.TWDCFont_Light_C2_D_Bold);
                } else {
                    textView3.setText(spannableStringD);
                    b0.w(textView4, m.TWDCFont_Heavy_B1_D_Bold);
                }
                break;
            case 5:
                textView4.setVisibility(0);
                if (spannableStringD == null) {
                    textView4.setText(strC);
                    b0.w(textView4, m.TWDCFont_Light_C2_D_Bold);
                } else {
                    textView4.setText(spannableStringD);
                    b0.w(textView4, m.TWDCFont_Heavy_B1_D_Bold);
                }
                break;
            case 6:
                textView.setVisibility(0);
                textView.setText(strC);
                b0.w(textView, m.TWDCFont_Heavy_B1_D);
                if (spannableStringD != null) {
                    b0.w(textView3, m.TWDCFont_Light_C2_D);
                    textView3.setVisibility(0);
                    textView3.setText(spannableStringD);
                }
                break;
            case 7:
                textView.setVisibility(0);
                textView.setText(Html.fromHtml(strC, 0));
                b0.w(textView, m.TWDCFont_Light_B3);
                relativeLayout.setGravity(8388611);
                setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                break;
            default:
                throw new UnsupportedOperationException("The textStyleCategory is not valid");
        }
        setOrientation(0);
    }

    private void setupBoxBackground(x70.a aVar) {
        View viewFindViewById = findViewById(j70.g.box);
        int iA = aVar.a();
        if (t70.c.c(getContext(), iA)) {
            viewFindViewById.setBackground(b0.p(b0.i(getContext(), iA, iA, j70.d.calendar_month_selected_date_stroke_width), new ColorDrawable(androidx.core.content.a.getColor(getContext(), iA))));
        } else {
            viewFindViewById.setBackgroundResource(iA);
        }
    }

    public void b(boolean z) {
        ((FrameLayout) findViewById(j70.g.box)).setSelected(z);
    }

    public x70.c getCalendarCategoryInformation() {
        return this.calendarCategoryInformation;
    }
}
