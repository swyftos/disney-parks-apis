package com.github.jknack.handlebars.io;

import java.io.IOException;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ForwardingTemplateSource extends AbstractTemplateSource {
    private final TemplateSource source;

    public ForwardingTemplateSource(TemplateSource templateSource) {
        this.source = (TemplateSource) Validate.notNull(templateSource, "The source is required.", new Object[0]);
    }

    @Override // com.github.jknack.handlebars.io.TemplateSource
    public String content() throws IOException {
        return this.source.content();
    }

    @Override // com.github.jknack.handlebars.io.TemplateSource
    public String filename() {
        return this.source.filename();
    }

    @Override // com.github.jknack.handlebars.io.TemplateSource
    public long lastModified() {
        return this.source.lastModified();
    }
}
