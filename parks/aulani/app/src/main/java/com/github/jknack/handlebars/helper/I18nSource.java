package com.github.jknack.handlebars.helper;

import java.util.Locale;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface I18nSource {
    String[] keys(String str, Locale locale);

    String message(String str, Locale locale, Object... objArr);
}
