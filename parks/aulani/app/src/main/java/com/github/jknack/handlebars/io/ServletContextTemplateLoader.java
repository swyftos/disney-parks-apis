package com.github.jknack.handlebars.io;

import java.io.IOException;
import java.net.URL;
import javax.servlet.ServletContext;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ServletContextTemplateLoader extends URLTemplateLoader {
    private final ServletContext servletContext;

    public ServletContextTemplateLoader(ServletContext servletContext, String str, String str2) {
        this.servletContext = (ServletContext) Validate.notNull(servletContext, "The servlet context is required.", new Object[0]);
        setPrefix(str);
        setSuffix(str2);
    }

    public ServletContextTemplateLoader(ServletContext servletContext, String str) {
        this(servletContext, str, TemplateLoader.DEFAULT_SUFFIX);
    }

    public ServletContextTemplateLoader(ServletContext servletContext) {
        this(servletContext, TemplateLoader.DEFAULT_PREFIX, TemplateLoader.DEFAULT_SUFFIX);
    }

    @Override // com.github.jknack.handlebars.io.URLTemplateLoader
    protected URL getResource(String str) throws IOException {
        return this.servletContext.getResource(str);
    }
}
