package com.github.jknack.handlebars.helper;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Locale;
import java.util.ResourceBundle;
import org.apache.commons.lang3.Validate;

/* JADX INFO: compiled from: I18nHelper.java */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class DefI18nSource implements I18nSource {
    private ResourceBundle bundle;

    public DefI18nSource(String str, Locale locale, ClassLoader classLoader) {
        this.bundle = ResourceBundle.getBundle(str, locale, classLoader);
    }

    @Override // com.github.jknack.handlebars.helper.I18nSource
    public String[] keys(String str, Locale locale) {
        Enumeration<String> keys = this.bundle.getKeys();
        ArrayList arrayList = new ArrayList();
        while (keys.hasMoreElements()) {
            arrayList.add(keys.nextElement());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // com.github.jknack.handlebars.helper.I18nSource
    public String message(String str, Locale locale, Object... objArr) {
        Validate.isTrue(this.bundle.containsKey(str), "no message found: '%s' for locale '%s'.", new Object[]{str, locale});
        String string = this.bundle.getString(str);
        return objArr.length == 0 ? string : new MessageFormat(string, locale).format(objArr);
    }
}
