package com.github.jknack.handlebars.cache;

import com.github.jknack.handlebars.HandlebarsException;
import com.github.jknack.handlebars.Parser;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.io.ForwardingTemplateSource;
import com.github.jknack.handlebars.io.TemplateSource;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import org.apache.commons.lang3.Validate;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class HighConcurrencyTemplateCache implements TemplateCache {
    private final ConcurrentMap<TemplateSource, Future<Pair<TemplateSource, Template>>> cache;
    private final Logger logger;

    protected HighConcurrencyTemplateCache(ConcurrentMap<TemplateSource, Future<Pair<TemplateSource, Template>>> concurrentMap) {
        this.logger = LoggerFactory.getLogger(getClass());
        this.cache = (ConcurrentMap) Validate.notNull(concurrentMap, "The cache is required.", new Object[0]);
    }

    public HighConcurrencyTemplateCache() {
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
    public Template get(TemplateSource templateSource, Parser parser) throws IOException {
        Validate.notNull(templateSource, "The source is required.", new Object[0]);
        Validate.notNull(parser, "The parser is required.", new Object[0]);
        return cacheGet(templateSource(templateSource), parser);
    }

    private static ForwardingTemplateSource templateSource(final TemplateSource templateSource) {
        return new ForwardingTemplateSource(templateSource) { // from class: com.github.jknack.handlebars.cache.HighConcurrencyTemplateCache.1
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
        };
    }

    private Template cacheGet(TemplateSource templateSource, Parser parser) throws IOException {
        Template template;
        boolean z = false;
        Validate.notNull(templateSource, "The source is required.", new Object[0]);
        Validate.notNull(parser, "The parser is required.", new Object[0]);
        FutureTask<Pair<TemplateSource, Template>> futureTaskNewTask = newTask(templateSource, parser);
        while (true) {
            try {
                Future<Pair<TemplateSource, Template>> futurePutIfAbsent = this.cache.get(templateSource);
                try {
                    try {
                        if (futurePutIfAbsent == null) {
                            this.logger.debug("Loading: {}", templateSource);
                            futurePutIfAbsent = putIfAbsent(templateSource, futureTaskNewTask);
                        } else if (templateSource.lastModified() != ((TemplateSource) futurePutIfAbsent.get().getKey()).lastModified()) {
                            evict(templateSource);
                            this.logger.debug("Reloading: {}", templateSource);
                            futurePutIfAbsent = putIfAbsent(templateSource, futureTaskNewTask);
                        } else {
                            this.logger.debug("Found in cache: {}", templateSource);
                        }
                        template = (Template) futurePutIfAbsent.get().getValue();
                        break;
                    } catch (ExecutionException e) {
                        if (futurePutIfAbsent != null) {
                            this.cache.remove(templateSource, futurePutIfAbsent);
                        }
                        throw launderThrowable(templateSource, e.getCause());
                    }
                } catch (InterruptedException unused) {
                    z = true;
                } catch (CancellationException unused2) {
                    this.cache.remove(templateSource, futurePutIfAbsent);
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return template;
    }

    private FutureTask<Pair<TemplateSource, Template>> newTask(final TemplateSource templateSource, final Parser parser) {
        return new FutureTask<>(new Callable<Pair<TemplateSource, Template>>() { // from class: com.github.jknack.handlebars.cache.HighConcurrencyTemplateCache.2
            @Override // java.util.concurrent.Callable
            public Pair<TemplateSource, Template> call() throws IOException {
                TemplateSource templateSource2 = templateSource;
                return Pair.of(templateSource2, parser.parse(templateSource2));
            }
        });
    }

    private Future<Pair<TemplateSource, Template>> putIfAbsent(TemplateSource templateSource, FutureTask<Pair<TemplateSource, Template>> futureTask) {
        Future<Pair<TemplateSource, Template>> futurePutIfAbsent = this.cache.putIfAbsent(templateSource, futureTask);
        if (futurePutIfAbsent != null) {
            return futurePutIfAbsent;
        }
        futureTask.run();
        return futureTask;
    }

    private RuntimeException launderThrowable(TemplateSource templateSource, Throwable th) {
        if (th instanceof RuntimeException) {
            return (RuntimeException) th;
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return new HandlebarsException("Can't parse: " + templateSource, th);
    }
}
