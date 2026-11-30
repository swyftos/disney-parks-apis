package com.disney.wdpro.support.calendar.internal;

import android.text.SpannableString;
import j70.m;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class h {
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

    public static class a {
        private String accessibilityFormattedPrice;
        private String accessibilitySuffix;
        private String categoryName;
        private boolean isSelectionFilled;
        private SpannableString legendFormattedPrice;
        private String value;
        public int selectionColor = j70.c.calendar_selection_background;
        private int fontStyle = m.CalendarDate;
        private int selectedFontStyle = m.CalendarMonthSelectedDate;
        private int background = -1;
        private boolean isVisible = true;
        private boolean isSelectable = true;
        private boolean isFocusable = true;
        private boolean isHeader = false;
        private boolean isEnabled = true;

        public a A(int i) {
            this.selectedFontStyle = i;
            return this;
        }

        public a B(int i) {
            this.selectionColor = i;
            return this;
        }

        public a C(String str) {
            this.value = str;
            return this;
        }

        public a D(boolean z) {
            this.isVisible = z;
            return this;
        }

        public a o(String str) {
            this.accessibilityFormattedPrice = str;
            return this;
        }

        public a p(String str) {
            this.accessibilitySuffix = str;
            return this;
        }

        public a q(int i) {
            this.background = i;
            return this;
        }

        public h r() {
            return new h(this);
        }

        public a s(String str) {
            this.categoryName = str;
            return this;
        }

        public a t(boolean z) {
            this.isEnabled = z;
            return this;
        }

        public a u(boolean z) {
            this.isFocusable = z;
            return this;
        }

        public a v(int i) {
            this.fontStyle = i;
            return this;
        }

        public a w(boolean z) {
            this.isHeader = z;
            return this;
        }

        public a x(boolean z) {
            this.isSelectionFilled = z;
            return this;
        }

        public a y(SpannableString spannableString) {
            this.legendFormattedPrice = spannableString;
            return this;
        }

        public a z(boolean z) {
            this.isSelectable = z;
            return this;
        }
    }

    public String a() {
        return this.accessibilityFormattedPrice;
    }

    public String b() {
        return this.accessibilitySuffix;
    }

    public int c() {
        return this.background;
    }

    public String d() {
        return this.categoryName;
    }

    public int e() {
        return this.fontStyle;
    }

    public int f() {
        return this.selectedFontStyle;
    }

    public int g() {
        return this.selectionColor;
    }

    public boolean h() {
        return this.isEnabled;
    }

    public boolean i() {
        return this.isFocusable;
    }

    public boolean j() {
        return this.isHeader;
    }

    public boolean k() {
        return this.isSelectable;
    }

    public boolean l() {
        return this.isSelectionFilled;
    }

    public boolean m() {
        return this.isVisible;
    }

    private h(a aVar) {
        this.fontStyle = aVar.fontStyle;
        this.selectedFontStyle = aVar.selectedFontStyle;
        this.isVisible = aVar.isVisible;
        this.isEnabled = aVar.isEnabled;
        this.isSelectable = aVar.isSelectable;
        this.isFocusable = aVar.isFocusable;
        this.isHeader = aVar.isHeader;
        this.categoryName = aVar.categoryName;
        this.priceValue = aVar.value;
        this.legendFormattedPrice = aVar.legendFormattedPrice;
        this.accessibilityFormattedPrice = aVar.accessibilityFormattedPrice;
        this.accessibilitySuffix = aVar.accessibilitySuffix;
        this.background = aVar.background;
        this.selectionColor = aVar.selectionColor;
        this.isSelectionFilled = aVar.isSelectionFilled;
    }
}
