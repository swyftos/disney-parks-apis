package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.facility.flex.f0;

/* JADX INFO: loaded from: classes12.dex */
public class MonthCellView extends ConstraintLayout {
    private TextView monthCellTextView;
    private int monthCellViewLayoutResId;

    public MonthCellView(Context context) {
        super(context);
        this.monthCellViewLayoutResId = h80.i.month_cell_view;
        f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(TextView textView, String str, k kVar, boolean z) {
        textView.setText(str);
        setVisibility(kVar.m() ? 0 : 4);
        f0.B(textView, z ? kVar.f() : kVar.e());
    }

    private Drawable d(int i, int i2, boolean z) {
        int i3 = z ? i2 : i;
        if (z) {
            i2 = -1;
        }
        return f0.u(e(i3, i2), e(i, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable e(int i, int i2) {
        GradientDrawable gradientDrawableM = f0.m(getContext(), i, i2, h80.d.calendar_month_selected_date_stroke_width);
        gradientDrawableM.setSize(getWidth(), getHeight());
        return gradientDrawableM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void f() {
        View.inflate(getContext(), this.monthCellViewLayoutResId, this);
        TextView textView = (TextView) findViewById(h80.g.month_cell_text_view);
        this.monthCellTextView = textView;
        jm0.i.c(textView, "In the monthCellViewLayoutResId you need to include a TextView with id = month_cell_text_view");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void g(String str, String str2, boolean z, k kVar, boolean z2) {
        setImportantForAccessibility((!kVar.i() || kVar.j()) ? 2 : 1);
        if (kVar.j()) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            com.disney.wdpro.support.accessibility.d dVarM = new com.disney.wdpro.support.accessibility.d(getContext()).m(str);
            if (z) {
                dVarM.m(kVar.d());
            }
            dVarM.m(kVar.a()).m(kVar.b()).m(str2);
            com.disney.wdpro.support.calendar.d.b(dVarM, kVar.k(), z2);
            setContentDescription(dVarM.toString());
        }
        setFocusable(kVar.i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i(k kVar, boolean z) {
        setVisibility(kVar.m() ? 0 : 4);
        if (com.disney.wdpro.support.calendar.d.c(getContext(), kVar.c())) {
            setBackground(d(kVar.c(), com.disney.wdpro.support.calendar.d.c(getContext(), kVar.g()) ? kVar.g() : -1, kVar.l()));
        } else {
            setBackground(androidx.core.content.a.getDrawable(getContext(), kVar.c()));
        }
        if (kVar.j()) {
            return;
        }
        setSelected(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(String str, String str2, String str3, boolean z, k kVar, boolean z2) {
        i(kVar, z2);
        c(this.monthCellTextView, str, kVar, z2);
        g(str2, str3, z, kVar, z2);
        if (kVar.j()) {
            return;
        }
        setFocusable(kVar.i());
        setClickable(kVar.h());
    }

    public MonthCellView(Context context, int i) {
        super(context);
        this.monthCellViewLayoutResId = i;
        f();
    }
}
