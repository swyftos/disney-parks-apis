package com.github.jknack.handlebars.io;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class AbstractTemplateLoader implements TemplateLoader {
    private String prefix = TemplateLoader.DEFAULT_PREFIX;
    private String suffix = TemplateLoader.DEFAULT_SUFFIX;

    @Override // com.github.jknack.handlebars.io.TemplateLoader
    public String resolve(String str) {
        return this.prefix + normalize(str) + this.suffix;
    }

    protected String normalize(String str) {
        return str.toString().startsWith(TemplateLoader.DEFAULT_PREFIX) ? str.substring(1) : str;
    }

    @Override // com.github.jknack.handlebars.io.TemplateLoader
    public void setPrefix(String str) {
        String str2 = (String) Validate.notNull(str, "A view prefix is required.", new Object[0]);
        this.prefix = str2;
        if (str2.endsWith(TemplateLoader.DEFAULT_PREFIX)) {
            return;
        }
        this.prefix += TemplateLoader.DEFAULT_PREFIX;
    }

    @Override // com.github.jknack.handlebars.io.TemplateLoader
    public void setSuffix(String str) {
        this.suffix = StringUtils.defaultString(str, "");
    }

    @Override // com.github.jknack.handlebars.io.TemplateLoader
    public String getPrefix() {
        return this.prefix;
    }

    @Override // com.github.jknack.handlebars.io.TemplateLoader
    public String getSuffix() {
        return this.suffix;
    }
}
