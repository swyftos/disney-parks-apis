package com.github.jknack.handlebars.io;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import org.apache.commons.lang3.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CompositeTemplateLoader implements TemplateLoader {
    private static final Logger logger = LoggerFactory.getLogger(CompositeTemplateLoader.class);
    private final TemplateLoader[] delegates;

    public CompositeTemplateLoader(TemplateLoader... templateLoaderArr) {
        Validate.isTrue(templateLoaderArr.length > 1, "At least two loaders are required.", new Object[0]);
        this.delegates = templateLoaderArr;
    }

    @Override // com.github.jknack.handlebars.io.TemplateLoader
    public TemplateSource sourceAt(String str) throws IOException {
        TemplateLoader[] templateLoaderArr = this.delegates;
        int length = templateLoaderArr.length;
        for (int i = 0; i < length; i++) {
            try {
                return templateLoaderArr[i].sourceAt(str);
            } catch (IOException unused) {
                logger.trace("Unable to resolve: {}, trying next loader in the chain.", str);
            }
        }
        throw new FileNotFoundException(str);
    }

    @Override // com.github.jknack.handlebars.io.TemplateLoader
    public String resolve(String str) {
        TemplateLoader[] templateLoaderArr = this.delegates;
        int length = templateLoaderArr.length;
        for (int i = 0; i < length; i++) {
            TemplateLoader templateLoader = templateLoaderArr[i];
            try {
                templateLoader.sourceAt(str);
                return templateLoader.resolve(str);
            } catch (IOException unused) {
                logger.trace("Unable to resolve: {}, trying next loader in the chain.", str);
            }
        }
        throw new IllegalStateException("Can't resolve: '" + str + "'");
    }

    @Override // com.github.jknack.handlebars.io.TemplateLoader
    public String getPrefix() {
        throw new UnsupportedOperationException();
    }

    @Override // com.github.jknack.handlebars.io.TemplateLoader
    public String getSuffix() {
        throw new UnsupportedOperationException();
    }

    @Override // com.github.jknack.handlebars.io.TemplateLoader
    public void setPrefix(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // com.github.jknack.handlebars.io.TemplateLoader
    public void setSuffix(String str) {
        throw new UnsupportedOperationException();
    }

    public Iterable<TemplateLoader> getDelegates() {
        return Arrays.asList(this.delegates);
    }
}
