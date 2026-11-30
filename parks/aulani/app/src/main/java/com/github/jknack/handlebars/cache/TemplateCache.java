package com.github.jknack.handlebars.cache;

import com.github.jknack.handlebars.Parser;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.io.TemplateSource;
import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface TemplateCache {
    void clear();

    void evict(TemplateSource templateSource);

    Template get(TemplateSource templateSource, Parser parser) throws IOException;
}
