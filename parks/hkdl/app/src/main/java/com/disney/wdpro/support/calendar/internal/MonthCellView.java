package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class MonthCellView extends ConstraintLayout {
    private TextView monthCellTextView;
    private int monthCellViewLayoutResId;

    public MonthCellView(Context context) {
        super(context);
        this.monthCellViewLayoutResId = j70.i.month_cell_view;
        m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void f(TextView textView, String str, h hVar, boolean z) {
        textView.setText(str);
        setVisibility(hVar.m() ? 0 : 4);
        b0.w(textView, z ? hVar.f() : hVar.e());
    }

    private Drawable g(int i, int i2, boolean z) {
        int i3 = z ? i2 : i;
        if (z) {
            i2 = -1;
        }
        return b0.p(k(i3, i2), k(i, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable k(int i, int i2) {
        GradientDrawable gradientDrawableI = b0.i(getContext(), i, i2, j70.d.calendar_month_selected_date_stroke_width);
        gradientDrawableI.setSize(getWidth(), getHeight());
        return gradientDrawableI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void m() {
        View.inflate(getContext(), this.monthCellViewLayoutResId, this);
        TextView textView = (TextView) findViewById(j70.g.month_cell_text_view);
        this.monthCellTextView = textView;
        dl0.i.c(textView, "In the monthCellViewLayoutResId you need to include a TextView with id = month_cell_text_view");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void n(String str, String str2, boolean z, h hVar, boolean z2) {
        setImportantForAccessibility((!hVar.i() || hVar.j()) ? 2 : 1);
        if (hVar.j()) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            k70.d dVarL = new k70.d(getContext()).l(str);
            if (z) {
                dVarL.l(hVar.d());
            }
            dVarL.l(hVar.a()).l(hVar.b()).l(str2);
            t70.c.b(dVarL, hVar.k(), z2);
            setContentDescription(dVarL.toString());
        }
        setFocusable(hVar.i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void q(h hVar, boolean z) {
        setVisibility(hVar.m() ? 0 : 4);
        if (t70.c.c(getContext(), hVar.c())) {
            setBackground(g(hVar.c(), t70.c.c(getContext(), hVar.g()) ? hVar.g() : -1, hVar.l()));
        } else {
            setBackground(androidx.core.content.a.getDrawable(getContext(), hVar.c()));
        }
        if (hVar.j()) {
            return;
        }
        setSelected(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e(String str, String str2, String str3, boolean z, h hVar, boolean z2) {
        q(hVar, z2);
        f(this.monthCellTextView, str, hVar, z2);
        n(str2, str3, z, hVar, z2);
        if (hVar.j()) {
            return;
        }
        setFocusable(hVar.i());
        setClickable(hVar.h());
    }
}
