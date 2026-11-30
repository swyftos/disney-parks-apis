package com.github.jknack.handlebars.cache;

import com.github.jknack.handlebars.Parser;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.io.ForwardingTemplateSource;
import com.github.jknack.handlebars.io.TemplateSource;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.commons.lang3.Validate;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ConcurrentMapTemplateCache implements TemplateCache {
    private final ConcurrentMap<TemplateSource, Pair<TemplateSource, Template>> cache;
    private final Logger logger;

    protected ConcurrentMapTemplateCache(ConcurrentMap<TemplateSource, Pair<TemplateSource, Template>> concurrentMap) {
        this.logger = LoggerFactory.getLogger(getClass());
        this.cache = (ConcurrentMap) Validate.notNull(concurrentMap, "The cache is required.", new Object[0]);
    }

    public ConcurrentMapTemplateCache() {
        this(new ConcurrentHashMap());
    }

    @Override // com.github.jknack.handlebars.cache.TemplateCache
    public void clear() {
        this.cache.clear();
    }

    @Override // com.github.jknack.handlebars.cache.TemplateCache
    public void evict(TemplateSource templateSource) {
        this.cache.remove(templateSource);
    }

    @Override // com.github.jknack.handlebars.cache.TemplateCache
    public Template get(final TemplateSource templateSource, Parser parser) throws IOException {
        Validate.notNull(templateSource, "The source is required.", new Object[0]);
        Validate.notNull(parser, "The parser is required.", new Object[0]);
        return cacheGet(new ForwardingTemplateSource(templateSource) { // from class: com.github.jknack.handlebars.cache.ConcurrentMapTemplateCache.1
            @Override // com.github.jknack.handlebars.io.AbstractTemplateSource
            public boolean equals(Object obj) {
                if (obj instanceof TemplateSource) {
                    return templateSource.filename().equals(((TemplateSource) obj).filename());
                }
                return false;
            }

            @Override // com.github.jknack.handlebars.io.AbstractTemplateSource
            public int hashCode() {
                return templateSource.filename().hashCode();
            }
        }, parser);
    }

    private Template cacheGet(TemplateSource templateSource, Parser parser) throws IOException {
        Pair<TemplateSource, Template> pairOf = this.cache.get(templateSource);
        if (pairOf == null) {
            this.logger.debug("Loading: {}", templateSource);
            pairOf = Pair.of(templateSource, parser.parse(templateSource));
            this.cache.put(templateSource, pairOf);
        } else if (templateSource.lastModified() != ((TemplateSource) pairOf.getKey()).lastModified()) {
            evict(templateSource);
            this.logger.debug("Reloading: {}", templateSource);
            pairOf = Pair.of(templateSource, parser.parse(templateSource));
            this.cache.put(templateSource, pairOf);
        } else {
            this.logger.debug("Found in cache: {}", templateSource);
        }
        return (Template) pairOf.getValue();
    }
}
