package com.github.jknack.handlebars.io;

import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface TemplateLoader {
    public static final String DEFAULT_PREFIX = "/";
    public static final String DEFAULT_SUFFIX = ".hbs";

    String getPrefix();

    String getSuffix();

    String resolve(String str);

    void setPrefix(String str);

    void setSuffix(String str);

    TemplateSource sourceAt(String str) throws IOException;
}
