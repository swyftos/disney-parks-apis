package com.github.mustachejava.codes;

import com.github.mustachejava.DefaultMustacheFactory;
import com.github.mustachejava.Mustache;
import com.github.mustachejava.TemplateContext;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ExtendNameCode extends DefaultCode {
    public ExtendNameCode(TemplateContext templateContext, DefaultMustacheFactory defaultMustacheFactory, Mustache mustache, String str) {
        super(templateContext, defaultMustacheFactory, mustache, str, "$");
    }

    public String getName() {
        return this.name;
    }
}
