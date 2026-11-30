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
import com.disney.wdpro.facility.flex.f0;

/* JADX INFO: loaded from: classes12.dex */
public class LegendCategoryView extends LinearLayout {
    private static final String USE_CUSTOM_CONSTRUCTOR = "Use the custom constructor";
    private n80.c calendarCategoryInformation;

    public LegendCategoryView(Context context, n80.a aVar, int i) {
        super(context);
        a(aVar, i);
    }

    private void a(n80.a aVar, int i) {
        LayoutInflater.from(getContext()).inflate(h80.i.legend_category_layout, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(h80.g.side_text);
        TextView textView2 = (TextView) findViewById(h80.g.top_text);
        TextView textView3 = (TextView) findViewById(h80.g.bottom_text);
        TextView textView4 = (TextView) findViewById(h80.g.bottom_centered_text);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(h80.g.layout_legend_category);
        n80.c cVarB = aVar.b();
        this.calendarCategoryInformation = cVarB;
        String strC = cVarB.c();
        SpannableString spannableStringD = this.calendarCategoryInformation.d();
        setupBoxBackground(aVar);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 1.0f));
        switch (i) {
            case 1:
                textView.setVisibility(0);
                textView.setText(strC);
                f0.B(textView, h80.m.TWDCFont_Heavy_B1_D);
                break;
            case 2:
                textView.setVisibility(0);
                textView.setText(strC);
                f0.B(textView, h80.m.TWDCFont_Heavy_B1_D_Bold);
                break;
            case 3:
                textView.setVisibility(0);
                textView.setText(spannableStringD);
                f0.B(textView, h80.m.TWDCFont_Roman_B1_Black);
                textView2.setVisibility(0);
                textView2.setText(strC);
                break;
            case 4:
                textView3.setVisibility(0);
                if (spannableStringD == null) {
                    textView3.setText(strC);
                    f0.B(textView4, h80.m.TWDCFont_Light_C2_D_Bold);
                } else {
                    textView3.setText(spannableStringD);
                    f0.B(textView4, h80.m.TWDCFont_Heavy_B1_D_Bold);
                }
                break;
            case 5:
                textView4.setVisibility(0);
                if (spannableStringD == null) {
                    textView4.setText(strC);
                    f0.B(textView4, h80.m.TWDCFont_Light_C2_D_Bold);
                } else {
                    textView4.setText(spannableStringD);
                    f0.B(textView4, h80.m.TWDCFont_Heavy_B1_D_Bold);
                }
                break;
            case 6:
                textView.setVisibility(0);
                textView.setText(strC);
                f0.B(textView, h80.m.TWDCFont_Heavy_B1_D);
                if (spannableStringD != null) {
                    f0.B(textView3, h80.m.TWDCFont_Light_C2_D);
                    textView3.setVisibility(0);
                    textView3.setText(spannableStringD);
                }
                break;
            case 7:
                textView.setVisibility(0);
                textView.setText(Html.fromHtml(strC, 0));
                f0.B(textView, h80.m.TWDCFont_Light_B3);
                relativeLayout.setGravity(8388611);
                setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                break;
            default:
                throw new UnsupportedOperationException("The textStyleCategory is not valid");
        }
        setOrientation(0);
    }

    private void setupBoxBackground(n80.a aVar) {
        View viewFindViewById = findViewById(h80.g.box);
        int iA = aVar.a();
        if (com.disney.wdpro.support.calendar.d.c(getContext(), iA)) {
            viewFindViewById.setBackground(f0.u(f0.m(getContext(), iA, iA, h80.d.calendar_month_selected_date_stroke_width), new ColorDrawable(androidx.core.content.a.getColor(getContext(), iA))));
        } else {
            viewFindViewById.setBackgroundResource(iA);
        }
    }

    public void b(boolean z) {
        ((FrameLayout) findViewById(h80.g.box)).setSelected(z);
    }

    public n80.c getCalendarCategoryInformation() {
        return this.calendarCategoryInformation;
    }
}
