package com.github.jknack.handlebars.io;

import java.io.IOException;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class StringTemplateSource extends AbstractTemplateSource {
    private final String content;
    private final String filename;
    private final long lastModified;

    public StringTemplateSource(String str, String str2) {
        this.content = (String) Validate.notNull(str2, "The content is required.", new Object[0]);
        this.filename = (String) Validate.notNull(str, "The filename is required.", new Object[0]);
        this.lastModified = str2.hashCode();
    }

    @Override // com.github.jknack.handlebars.io.TemplateSource
    public String content() throws IOException {
        return this.content;
    }

    @Override // com.github.jknack.handlebars.io.TemplateSource
    public String filename() {
        return this.filename;
    }

    @Override // com.github.jknack.handlebars.io.TemplateSource
    public long lastModified() {
        return this.lastModified;
    }
}
