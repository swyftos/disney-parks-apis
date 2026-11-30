package com.github.jknack.handlebars.helper;

import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: compiled from: StringHelpers.java */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
enum NumberStyle {
    DEFAULT { // from class: com.github.jknack.handlebars.helper.NumberStyle.1
        @Override // com.github.jknack.handlebars.helper.NumberStyle
        public NumberFormat numberFormat(Locale locale) {
            return NumberFormat.getInstance(locale);
        }
    },
    INTEGER { // from class: com.github.jknack.handlebars.helper.NumberStyle.2
        @Override // com.github.jknack.handlebars.helper.NumberStyle
        public NumberFormat numberFormat(Locale locale) {
            return NumberFormat.getIntegerInstance(locale);
        }
    },
    CURRENCY { // from class: com.github.jknack.handlebars.helper.NumberStyle.3
        @Override // com.github.jknack.handlebars.helper.NumberStyle
        public NumberFormat numberFormat(Locale locale) {
            return NumberFormat.getCurrencyInstance(locale);
        }
    },
    PERCENT { // from class: com.github.jknack.handlebars.helper.NumberStyle.4
        @Override // com.github.jknack.handlebars.helper.NumberStyle
        public NumberFormat numberFormat(Locale locale) {
            return NumberFormat.getPercentInstance(locale);
        }
    };

    public abstract NumberFormat numberFormat(Locale locale);
}
