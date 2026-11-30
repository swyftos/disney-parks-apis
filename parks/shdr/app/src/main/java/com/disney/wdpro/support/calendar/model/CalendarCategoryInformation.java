package com.disney.wdpro.support.calendar.model;

import android.text.SpannableString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class CalendarCategoryInformation {
    private String accessibilityFormattedPrice;
    private String accessibilitySuffix;
    private String categoryName;
    private SpannableString legendFormattedPrice;
    private String priceValue;

    public static class Builder {
        private String accessibilityFormattedPrice;
        private String accessibilitySuffix;
        private String categoryName;
        private SpannableString legendFormattedPrice;
        private String priceValue;

        public Builder accessibilityFormattedPrice(String str) {
            this.accessibilityFormattedPrice = str;
            return this;
        }

        public Builder accessibilitySuffix(String str) {
            this.accessibilitySuffix = str;
            return this;
        }

        public CalendarCategoryInformation build() {
            return new CalendarCategoryInformation(this);
        }

        public Builder categoryName(String str) {
            this.categoryName = str;
            return this;
        }

        public Builder legendFormattedPrice(SpannableString spannableString) {
            this.legendFormattedPrice = spannableString;
            return this;
        }

        public Builder priceValue(String str) {
            this.priceValue = str;
            return this;
        }
    }

    private CalendarCategoryInformation() {
    }

    private CalendarCategoryInformation(Builder builder) {
        this.categoryName = builder.categoryName;
        this.priceValue = builder.priceValue;
        this.legendFormattedPrice = builder.legendFormattedPrice;
        this.accessibilityFormattedPrice = builder.accessibilityFormattedPrice;
        this.accessibilitySuffix = builder.accessibilitySuffix;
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

    public String getCategoryName() {
        return this.categoryName;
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

    public String getPriceValue() {
        return this.priceValue;
    }
}
