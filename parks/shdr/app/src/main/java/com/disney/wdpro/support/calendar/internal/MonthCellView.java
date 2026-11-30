package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.calendar.DisneyCalendarUtils;
import com.disney.wdpro.support.util.ViewUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
class MonthCellView extends TextView {
    public MonthCellView(Context context) {
        this(context, null);
    }

    public MonthCellView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MonthCellView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    private Drawable getColorBackground(int i, int i2, boolean z) {
        int i3 = z ? i2 : i;
        if (z) {
            i2 = -1;
        }
        return ViewUtil.makeStateListDrawable(getColorDrawable(i3, i2), getColorDrawable(i, -1));
    }

    private Drawable getColorDrawable(int i, int i2) {
        GradientDrawable drawableBox = ViewUtil.getDrawableBox(getContext(), i, i2, R.dimen.calendar_month_selected_date_stroke_width);
        drawableBox.setSize(getWidth(), getHeight());
        return drawableBox;
    }

    private void stylize(MonthCellViewStyle monthCellViewStyle, boolean z) {
        setVisibility(monthCellViewStyle.isVisible() ? 0 : 4);
        if (z) {
            ViewUtil.setTextAppearance(this, monthCellViewStyle.getSelectedFontStyle());
        } else {
            ViewUtil.setTextAppearance(this, monthCellViewStyle.getFontStyle());
        }
        if (DisneyCalendarUtils.isColorResource(getContext(), monthCellViewStyle.getBackground())) {
            setBackground(getColorBackground(monthCellViewStyle.getBackground(), DisneyCalendarUtils.isColorResource(getContext(), monthCellViewStyle.getSelectionColor()) ? monthCellViewStyle.getSelectionColor() : -1, monthCellViewStyle.isSelectionFilled()));
        } else {
            setBackground(ContextCompat.getDrawable(getContext(), monthCellViewStyle.getBackground()));
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.calendar_month_date_margin);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        if (monthCellViewStyle.isHeader()) {
            marginLayoutParams.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, getContext().getResources().getDimensionPixelSize(R.dimen.calendar_week_header_margin_bottom));
        } else {
            marginLayoutParams.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        }
        setLayoutParams(marginLayoutParams);
        setGravity(17);
    }

    public void bind(String str, String str2, MonthCellViewStyle monthCellViewStyle, boolean z) {
        setText(str);
        setImportantForAccessibility(monthCellViewStyle.isFocusable() ? 1 : 2);
        stylize(monthCellViewStyle, z);
        if (monthCellViewStyle.isHeader()) {
            return;
        }
        setSelected(z);
        if (!TextUtils.isEmpty(str2)) {
            ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
            contentDescriptionBuilder.appendWithSeparator(str2);
            if (!TextUtils.isEmpty(monthCellViewStyle.getCategoryName())) {
                contentDescriptionBuilder.appendWithSeparator(monthCellViewStyle.getCategoryName());
            }
            if (!TextUtils.isEmpty(monthCellViewStyle.getAccessibilityFormattedPrice())) {
                contentDescriptionBuilder.appendWithSeparator(monthCellViewStyle.getAccessibilityFormattedPrice());
            }
            if (!TextUtils.isEmpty(monthCellViewStyle.getAccessibilitySuffix())) {
                contentDescriptionBuilder.appendWithSeparator(monthCellViewStyle.getAccessibilitySuffix());
            }
            DisneyCalendarUtils.getDateSuffix(contentDescriptionBuilder, monthCellViewStyle.isSelectable(), z);
            setContentDescription(contentDescriptionBuilder.toString());
        }
        setFocusable(monthCellViewStyle.isFocusable());
        setClickable(monthCellViewStyle.isEnabled());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(i, i);
    }
}
