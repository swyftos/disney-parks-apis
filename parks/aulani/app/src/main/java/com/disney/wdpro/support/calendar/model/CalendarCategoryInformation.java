package com.disney.wdpro.support.calendar.model;

import android.text.SpannableString;
import java.util.Objects;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class CalendarCategoryInformation {
    private String accessibilityFormattedPrice;
    private String accessibilitySuffix;
    private int boxBackground;
    private String categoryName;
    private SpannableString legendFormattedPrice;
    private String priceValue;

    private CalendarCategoryInformation() {
    }

    private CalendarCategoryInformation(Builder builder) {
        this.categoryName = builder.categoryName;
        this.priceValue = builder.priceValue;
        this.legendFormattedPrice = builder.legendFormattedPrice;
        this.accessibilityFormattedPrice = builder.accessibilityFormattedPrice;
        this.accessibilitySuffix = builder.accessibilitySuffix;
        this.boxBackground = builder.boxBackground;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public String getPriceValue() {
        return this.priceValue;
    }

    public SpannableString getLegendFormattedPrice() {
        SpannableString spannableString = this.legendFormattedPrice;
        if (spannableString != null) {
            return spannableString;
        }
        if (this.priceValue != null) {
            return new SpannableString(this.priceValue);
        }
        return null;
    }

    public String getAccessibilityFormattedPrice() {
        String str = this.accessibilityFormattedPrice;
        if (str != null) {
            return str;
        }
        SpannableString legendFormattedPrice = getLegendFormattedPrice();
        if (legendFormattedPrice != null) {
            return legendFormattedPrice.toString();
        }
        return null;
    }

    public String getAccessibilitySuffix() {
        return this.accessibilitySuffix;
    }

    public int getBoxBackground() {
        return this.boxBackground;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == null || !(obj instanceof CalendarCategoryInformation)) {
            return false;
        }
        CalendarCategoryInformation calendarCategoryInformation = (CalendarCategoryInformation) obj;
        String str2 = this.categoryName;
        return (str2 == null || str2.equals(calendarCategoryInformation.categoryName)) && ((str = this.priceValue) == null || str.equals(calendarCategoryInformation.priceValue));
    }

    public int hashCode() {
        return Objects.hash(this.categoryName, this.priceValue);
    }

    public static class Builder {
        private String accessibilityFormattedPrice;
        private String accessibilitySuffix;
        private int boxBackground;
        private String categoryName;
        private SpannableString legendFormattedPrice;
        private String priceValue;

        public Builder categoryName(String categoryName) {
            this.categoryName = categoryName;
            return this;
        }

        public Builder priceValue(String priceValue) {
            this.priceValue = priceValue;
            return this;
        }

        public Builder legendFormattedPrice(SpannableString legendFormattedPrice) {
            this.legendFormattedPrice = legendFormattedPrice;
            return this;
        }

        public Builder accessibilityFormattedPrice(String accessibilityFormat) {
            this.accessibilityFormattedPrice = accessibilityFormat;
            return this;
        }

        public Builder accessibilitySuffix(String accessibilitySuffix) {
            this.accessibilitySuffix = accessibilitySuffix;
            return this;
        }

        public Builder withLegendBackground(int boxBackground) {
            this.boxBackground = boxBackground;
            return this;
        }

        public CalendarCategoryInformation build() {
            return new CalendarCategoryInformation(this);
        }
    }
}
