package com.disney.wdpro.support.calendar.model;

import com.disney.wdpro.support.R;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class CalendarCategory {
    private int boxBackground;
    private CalendarCategoryInformation calendarCategoryInformation;
    private int fontStyle;
    private boolean selectable;
    private int selectedFontStyle;
    private int selectionColor;
    private boolean selectionFilled;

    private CalendarCategory() {
    }

    private CalendarCategory(Builder builder) {
        Preconditions.checkNotNull(builder.calendarCategoryInformation);
        this.calendarCategoryInformation = builder.calendarCategoryInformation;
        this.boxBackground = builder.boxBackground;
        this.fontStyle = builder.fontStyle;
        if (this.selectedFontStyle == -1) {
            this.selectedFontStyle = builder.fontStyle;
        } else {
            this.selectedFontStyle = builder.selectedFontStyle;
        }
        this.selectable = builder.selectable;
        this.selectionColor = builder.selectionColor;
        this.selectionFilled = builder.selectionFilled;
    }

    public CalendarCategoryInformation getCalendarCategoryInformation() {
        return this.calendarCategoryInformation;
    }

    public int getBoxBackground() {
        return this.boxBackground;
    }

    public int getFontStyle() {
        return this.fontStyle;
    }

    public int getSelectedFontStyle() {
        return this.selectedFontStyle;
    }

    public boolean isSelectable() {
        return this.selectable;
    }

    public int getSelectionColor() {
        return this.selectionColor;
    }

    public boolean isSelectionFilled() {
        return this.selectionFilled;
    }

    public static final class Builder {
        private CalendarCategoryInformation calendarCategoryInformation;
        private int boxBackground = -1;
        private int fontStyle = -1;
        private int selectedFontStyle = R.style.CalendarMonthSelectedDate;
        private boolean selectable = true;
        private int selectionColor = R.color.calendar_selection_background;
        private boolean selectionFilled = false;

        public Builder boxBackground(int boxBackground) {
            this.boxBackground = boxBackground;
            return this;
        }

        public Builder fontStyle(int fontStyle) {
            this.fontStyle = fontStyle;
            return this;
        }

        public Builder selectedFontStyle(int selectedFontStyle) {
            this.selectedFontStyle = selectedFontStyle;
            return this;
        }

        public Builder selectionColor(int selectionColor) {
            this.selectionColor = selectionColor;
            return this;
        }

        public Builder selectable(boolean selectable) {
            this.selectable = selectable;
            return this;
        }

        public Builder selectionFilled(boolean selectionFilled) {
            this.selectionFilled = selectionFilled;
            return this;
        }

        public Builder calendarCategoryInformation(CalendarCategoryInformation calendarCategoryInformation) {
            this.calendarCategoryInformation = calendarCategoryInformation;
            return this;
        }

        public CalendarCategory build() {
            return new CalendarCategory(this);
        }
    }
}
