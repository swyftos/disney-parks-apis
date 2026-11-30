package com.github.mustachejava.functions;

import com.github.mustachejava.TemplateFunction;
import java.util.Locale;
import java.util.ResourceBundle;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class TranslateBundleFunction implements TemplateFunction {
    private ResourceBundle res;

    public TranslateBundleFunction(String str, Locale locale) {
        this.res = ResourceBundle.getBundle(str, locale);
    }

    public String apply(String str) {
        return this.res.containsKey(str) ? this.res.getString(str) : str;
    }
}
