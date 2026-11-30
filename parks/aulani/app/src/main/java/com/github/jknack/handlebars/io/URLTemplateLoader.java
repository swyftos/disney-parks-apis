package com.github.jknack.handlebars.io;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class URLTemplateLoader extends AbstractTemplateLoader {
    protected abstract URL getResource(String str) throws IOException;

    @Override // com.github.jknack.handlebars.io.TemplateLoader
    public TemplateSource sourceAt(String str) throws IOException {
        Validate.notEmpty(str, "The uri is required.", new Object[0]);
        String strResolve = resolve(normalize(str));
        URL resource = getResource(strResolve);
        if (resource == null) {
            throw new FileNotFoundException(strResolve);
        }
        return new URLTemplateSource(strResolve, resource);
    }
}
