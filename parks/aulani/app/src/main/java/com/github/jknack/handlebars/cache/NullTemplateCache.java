package com.github.jknack.handlebars.cache;

import com.github.jknack.handlebars.Parser;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.io.TemplateSource;
import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public enum NullTemplateCache implements TemplateCache {
    INSTANCE;

    @Override // com.github.jknack.handlebars.cache.TemplateCache
    public void clear() {
    }

    @Override // com.github.jknack.handlebars.cache.TemplateCache
    public void evict(TemplateSource templateSource) {
    }

    @Override // com.github.jknack.handlebars.cache.TemplateCache
    public Template get(TemplateSource templateSource, Parser parser) throws IOException {
        return parser.parse(templateSource);
    }
}
