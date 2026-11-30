package com.disney.wdpro.support.calendar.internal;

import android.text.SpannableString;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class MonthCellViewStyle {
    private final String accessibilityFormattedPrice;
    private final String accessibilitySuffix;
    private final int background;
    private final String categoryName;
    private final int fontStyle;
    private final boolean isEnabled;
    private final boolean isFocusable;
    private final boolean isHeader;
    private final boolean isSelectable;
    private final boolean isSelectionFilled;
    private final boolean isVisible;
    private final SpannableString legendFormattedPrice;
    private final String priceValue;
    private final int selectedFontStyle;
    private final int selectionColor;

    private MonthCellViewStyle(Builder builder) {
        this.fontStyle = builder.fontStyle;
        this.selectedFontStyle = builder.selectedFontStyle;
        this.isVisible = builder.isVisible;
        this.isEnabled = builder.isEnabled;
        this.isSelectable = builder.isSelectable;
        this.isFocusable = builder.isFocusable;
        this.isHeader = builder.isHeader;
        this.categoryName = builder.categoryName;
        this.priceValue = builder.value;
        this.legendFormattedPrice = builder.legendFormattedPrice;
        this.accessibilityFormattedPrice = builder.accessibilityFormattedPrice;
        this.accessibilitySuffix = builder.accessibilitySuffix;
        this.background = builder.background;
        this.selectionColor = builder.selectionColor;
        this.isSelectionFilled = builder.isSelectionFilled;
    }

    public int getFontStyle() {
        return this.fontStyle;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public boolean isSelectable() {
        return this.isSelectable;
    }

    public boolean isFocusable() {
        return this.isFocusable;
    }

    public boolean isHeader() {
        return this.isHeader;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public String getPriceValue() {
        return this.priceValue;
    }

    public SpannableString getLegendFormattedPrice() {
        return this.legendFormattedPrice;
    }

    public String getAccessibilityFormattedPrice() {
        return this.accessibilityFormattedPrice;
    }

    public String getAccessibilitySuffix() {
        return this.accessibilitySuffix;
    }

    public int getBackground() {
        return this.background;
    }

    public int getSelectedFontStyle() {
        return this.selectedFontStyle;
    }

    public int getSelectionColor() {
        return this.selectionColor;
    }

    public boolean isSelectionFilled() {
        return this.isSelectionFilled;
    }

    public static class Builder {
        private String accessibilityFormattedPrice;
        private String accessibilitySuffix;
        private String categoryName;
        private boolean isSelectionFilled;
        private SpannableString legendFormattedPrice;
        private String value;
        public int selectionColor = R.color.calendar_selection_background;
        private int fontStyle = R.style.CalendarDate;
        private int selectedFontStyle = R.style.CalendarMonthSelectedDate;
        private int background = -1;
        private boolean isVisible = true;
        private boolean isSelectable = true;
        private boolean isFocusable = true;
        private boolean isHeader = false;
        private boolean isEnabled = true;

        public Builder background(int background) {
            this.background = background;
            return this;
        }

        public Builder fontStyle(int fontStyle) {
            this.fontStyle = fontStyle;
            return this;
        }

        public Builder selectedFontStyle(int fontStyle) {
            this.selectedFontStyle = fontStyle;
            return this;
        }

        public Builder selectionColor(int selectionColor) {
            this.selectionColor = selectionColor;
            return this;
        }

        public Builder isSelectionFilled(boolean isSelectionFilled) {
            this.isSelectionFilled = isSelectionFilled;
            return this;
        }

        public Builder visible(boolean isVisible) {
            this.isVisible = isVisible;
            return this;
        }

        public Builder enabled(boolean isEnabled) {
            this.isEnabled = isEnabled;
            return this;
        }

        public Builder selectable(boolean isSelectable) {
            this.isSelectable = isSelectable;
            return this;
        }

        public Builder focusable(boolean isFocusable) {
            this.isFocusable = isFocusable;
            return this;
        }

        public Builder header(boolean header) {
            this.isHeader = header;
            return this;
        }

        public Builder categoryName(String categoryName) {
            this.categoryName = categoryName;
            return this;
        }

        public Builder value(String value) {
            this.value = value;
            return this;
        }

        public Builder legendFormattedPrice(SpannableString legendFormattedPrice) {
            this.legendFormattedPrice = legendFormattedPrice;
            return this;
        }

        public Builder accessibilityFormattedPrice(String accessibilityFormattedPrice) {
            this.accessibilityFormattedPrice = accessibilityFormattedPrice;
            return this;
        }

        public Builder accessibilitySuffix(String accessibilitySuffix) {
            this.accessibilitySuffix = accessibilitySuffix;
            return this;
        }

        public MonthCellViewStyle build() {
            return new MonthCellViewStyle(this);
        }
    }
}
