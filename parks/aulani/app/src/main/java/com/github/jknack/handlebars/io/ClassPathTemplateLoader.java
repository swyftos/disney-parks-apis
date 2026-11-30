package com.github.jknack.handlebars.io;

import java.net.URL;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ClassPathTemplateLoader extends URLTemplateLoader {
    public ClassPathTemplateLoader(String str, String str2) {
        setPrefix(str);
        setSuffix(str2);
    }

    public ClassPathTemplateLoader(String str) {
        this(str, TemplateLoader.DEFAULT_SUFFIX);
    }

    public ClassPathTemplateLoader() {
        this(TemplateLoader.DEFAULT_PREFIX);
    }

    @Override // com.github.jknack.handlebars.io.URLTemplateLoader
    protected URL getResource(String str) {
        return getClass().getResource(str);
    }
}
