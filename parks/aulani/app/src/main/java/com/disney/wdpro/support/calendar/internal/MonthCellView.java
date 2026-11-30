package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.calendar.DisneyCalendarUtils;
import com.disney.wdpro.support.util.ViewUtil;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class MonthCellView extends ConstraintLayout {
    private TextView monthCellTextView;
    private int monthCellViewLayoutResId;

    public MonthCellView(Context context) {
        super(context);
        this.monthCellViewLayoutResId = R.layout.month_cell_view;
        initialize();
    }

    public MonthCellView(Context context, int monthCellViewLayoutResId) {
        super(context);
        int i = R.layout.month_cell_view;
        this.monthCellViewLayoutResId = monthCellViewLayoutResId;
        initialize();
    }

    public MonthCellView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.monthCellViewLayoutResId = R.layout.month_cell_view;
        initialize();
    }

    public MonthCellView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.monthCellViewLayoutResId = R.layout.month_cell_view;
        initialize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initialize() {
        inflate(getContext(), this.monthCellViewLayoutResId, this);
        TextView textView = (TextView) findViewById(R.id.month_cell_text_view);
        this.monthCellTextView = textView;
        Preconditions.checkNotNull(textView, "In the monthCellViewLayoutResId you need to include a TextView with id = month_cell_text_view");
    }

    public void bind(String label, String accessibilityLabel, String accessibilitySuffixLabel, boolean accessibilityCategoryNameEnabled, MonthCellViewStyle style, boolean isSelectedDate) {
        stylize(style, isSelectedDate);
        bindDayTextView(this.monthCellTextView, label, style, isSelectedDate);
        setAccessibility(accessibilityLabel, accessibilitySuffixLabel, accessibilityCategoryNameEnabled, style, isSelectedDate);
        if (style.isHeader()) {
            return;
        }
        setFocusable(style.isFocusable());
        setClickable(style.isEnabled());
    }

    private void stylize(MonthCellViewStyle style, boolean isSelectedDate) {
        setVisibility(style.isVisible() ? 0 : 4);
        if (DisneyCalendarUtils.isColorResource(getContext(), style.getBackground())) {
            setBackground(getColorBackground(style.getBackground(), DisneyCalendarUtils.isColorResource(getContext(), style.getSelectionColor()) ? style.getSelectionColor() : -1, style.isSelectionFilled()));
        } else {
            setBackground(ContextCompat.getDrawable(getContext(), style.getBackground()));
        }
        if (style.isHeader()) {
            return;
        }
        setSelected(isSelectedDate);
    }

    private void bindDayTextView(TextView dayTextView, String label, MonthCellViewStyle style, boolean isSelectedDate) {
        dayTextView.setText(label);
        setVisibility(style.isVisible() ? 0 : 4);
        ViewUtil.setTextAppearance(dayTextView, isSelectedDate ? style.getSelectedFontStyle() : style.getFontStyle());
    }

    private void setAccessibility(String accessibilityLabel, String accessibilitySuffixLabel, boolean accessibilityCategoryNameEnabled, MonthCellViewStyle style, boolean isSelectedDate) {
        setImportantForAccessibility((!style.isFocusable() || style.isHeader()) ? 2 : 1);
        if (style.isHeader()) {
            return;
        }
        if (!TextUtils.isEmpty(accessibilityLabel)) {
            ContentDescriptionBuilder contentDescriptionBuilderAppendWithSeparator = new ContentDescriptionBuilder(getContext()).appendWithSeparator(accessibilityLabel);
            if (accessibilityCategoryNameEnabled) {
                contentDescriptionBuilderAppendWithSeparator.appendWithSeparator(style.getCategoryName());
            }
            contentDescriptionBuilderAppendWithSeparator.appendWithSeparator(style.getAccessibilityFormattedPrice()).appendWithSeparator(style.getAccessibilitySuffix()).appendWithSeparator(accessibilitySuffixLabel);
            DisneyCalendarUtils.getDateSuffix(contentDescriptionBuilderAppendWithSeparator, style.isSelectable(), isSelectedDate);
            setContentDescription(contentDescriptionBuilderAppendWithSeparator.toString());
        }
        setFocusable(style.isFocusable());
    }

    private Drawable getColorBackground(int color, int selectionColor, boolean isSelectionFilled) {
        int i = isSelectionFilled ? selectionColor : color;
        if (isSelectionFilled) {
            selectionColor = -1;
        }
        return ViewUtil.makeStateListDrawable(getColorDrawable(i, selectionColor), getColorDrawable(color, -1));
    }

    private Drawable getColorDrawable(int color, int strokeColor) {
        GradientDrawable drawableBox = ViewUtil.getDrawableBox(getContext(), color, strokeColor, R.dimen.calendar_month_selected_date_stroke_width);
        drawableBox.setSize(getWidth(), getHeight());
        return drawableBox;
    }
}
